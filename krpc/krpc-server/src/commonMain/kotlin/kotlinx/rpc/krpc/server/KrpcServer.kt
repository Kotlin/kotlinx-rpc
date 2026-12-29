/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.krpc.server

import kotlinx.coroutines.*
import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyOpen
import kotlinx.library.watchdog.IntentionallyWithoutEqualsHashCodeOrToString
import kotlinx.rpc.RpcServiceRegistry
import kotlinx.rpc.descriptor
import kotlinx.rpc.internal.utils.InternalRpcApi
import kotlinx.rpc.internal.utils.map.RpcInternalConcurrentHashMap
import kotlinx.rpc.krpc.KrpcConfig
import kotlinx.rpc.krpc.KrpcProtocol
import kotlinx.rpc.krpc.KrpcService
import kotlinx.rpc.krpc.KrpcTransport
import kotlinx.rpc.krpc.internal.KrpcServiceDescriptor
import kotlinx.rpc.krpc.internal.krpcDescriptor
import kotlinx.rpc.krpc.internal.*
import kotlinx.rpc.krpc.internal.logging.RpcInternalCommonLogger
import kotlinx.rpc.krpc.server.internal.KrpcServerConnector
import kotlinx.rpc.krpc.server.internal.KrpcServerService
import kotlin.concurrent.Volatile
import kotlin.reflect.KClass

/**
 * The server of the kRPC protocol.
 * Takes care of tracking requests and responses,
 * serializing data, tracking streams, processing exceptions, and other protocol responsibilities.
 * Routes resulting messages to the proper registered services.
 * Leaves out the delivery of encoded messages to the specific implementations with [KrpcTransport].
 *
 * @param config configuration provided for that specific server. Applied to all services that use this server.
 * @param transport [KrpcTransport] instance that will be used to send and receive RPC messages.
 * IMPORTANT: Must be exclusive to this server, otherwise unexpected behavior may occur.
 */
@IntentionallyOpen(reason = ExemptionReason.API_DESIGN)
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.FOR_BACKWARDS_COMPATIBILITY)
public abstract class KrpcServer(
    private val config: KrpcConfig.Server,
    transport: KrpcTransport,
) : RpcServiceRegistry<KrpcProtocol>(), KrpcEndpoint {

    /**
     * Close this server, removing all the services and stopping accepting messages.
     */
    public fun close(message: String? = null) {
        internalScope.cancel(message ?: "Server closed")
    }

    /**
     * Waits until the server is closed.
     */
    public suspend fun awaitCompletion() {
        internalScope.coroutineContext.job.join()
    }

    /*
     * #####################################################################
     * #                                                                   #
     * #                         INTERNALS AHEAD                           #
     * #                                                                   #
     * #####################################################################
     */

    @InternalRpcApi
    public val internalScope: CoroutineScope = CoroutineScope(
        transport.coroutineContext + SupervisorJob(transport.coroutineContext.job)
    )

    private val logger = RpcInternalCommonLogger.logger(this::class)

    private val connector by lazy {
        KrpcServerConnector(
            serialFormat = config.serialFormatInitializer.build(),
            transport = transport,
            config = config.connector,
        )
    }

    @InternalRpcApi
    final override val sender: KrpcMessageSender get() = connector

    @InternalRpcApi
    final override var supportedPlugins: Set<KrpcPlugin> = emptySet()
        private set

    private val rpcServices = RpcInternalConcurrentHashMap<String, KrpcServerService<*>>()

    @Volatile
    private var cancelledByClient = false

    init {
        internalScope.coroutineContext.job.invokeOnCompletion {
            if (!cancelledByClient) {
                sendCancellation(CancellationType.ENDPOINT, null, null, closeTransportAfterSending = true)
            }
        }

        internalScope.launch(CoroutineName("krpc-server-generic-protocol-messages")) {
            connector.subscribeToProtocolMessages(::handleProtocolMessage)

            connector.subscribeToGenericMessages(::handleGenericMessage)
        }
    }

    private suspend fun handleProtocolMessage(message: KrpcProtocolMessage) {
        when (message) {
            is KrpcProtocolMessage.Handshake -> {
                supportedPlugins = message.supportedPlugins
                connector.sendMessageChecked(KrpcProtocolMessage.Handshake(KrpcPlugin.ALL, connectionId = 1)) {
                    // ignore the closed connection
                }
            }

            is KrpcProtocolMessage.Failure -> {
                logger.error {
                    "Client [${message.connectionId}] failed to handle protocol message ${message.failedMessage}: " +
                            message.errorMessage
                }
            }
        }
    }

    final override fun <Service : KrpcService<Service>> registerService(
        serviceKClass: KClass<Service>,
        serviceFactory: () -> Service,
    ) {
        val descriptor = serviceKClass.krpcDescriptor

        internalScope.launch(CoroutineName("krpc-server-service-$descriptor")) {
            connector.subscribeToServiceMessages(descriptor.fqName) { message ->
                val rpcServerService = rpcServices.computeIfAbsent(descriptor.fqName) {
                    createNewServiceInstance(descriptor, serviceFactory)
                }

                rpcServerService.accept(message)
            }
        }
    }

    /**
     * Removes the service of type [Service] from the server and cancels its active calls.
     *
     * @param Service The service interface type that [registerService] got.
     * @param serviceKClass The [KClass] of [Service].
     */
    public fun <Service : KrpcService<Service>> deregisterService(serviceKClass: KClass<Service>) {
        val descriptor = serviceKClass.descriptor

        connector.unsubscribeFromServiceMessages(descriptor.fqName)
        rpcServices.remove(descriptor.fqName)?.close()
    }

    private fun <Service : KrpcService<Service>> createNewServiceInstance(
        descriptor: KrpcServiceDescriptor<Service>,
        serviceFactory: () -> Service,
    ): KrpcServerService<Service> {
        return KrpcServerService(
            service = serviceFactory(),
            descriptor = descriptor,
            config = config,
            connector = connector,
            supportedPlugins = supportedPlugins,
            serverScope = internalScope,
        )
    }

    @InternalRpcApi
    final override suspend fun handleCancellation(message: KrpcGenericMessage) {
        when (val type = message.cancellationType()) {
            CancellationType.ENDPOINT -> {
                cancelledByClient = true

                internalScope.cancel("Server cancelled by client")

                rpcServices.values.forEach { service ->
                    service.close()
                }

                rpcServices.clear()
            }

            CancellationType.REQUEST -> {
                val serviceType = message[KrpcPluginKey.CLIENT_SERVICE_ID]
                    ?: error("Expected CLIENT_SERVICE_ID for cancellation of type 'request'")

                val callId = message[KrpcPluginKey.CANCELLATION_ID]
                    ?: error("Expected CANCELLATION_ID for cancellation of type 'request'")

                rpcServices[serviceType]?.cancelRequestWithOptionalAck(callId, "Request cancelled by client")
            }

            else -> {
                logger.warn {
                    "Unsupported ${KrpcPluginKey.CANCELLATION_TYPE} $type for server, " +
                            "only 'endpoint' type may be sent by a client"
                }
            }
        }
    }
}
