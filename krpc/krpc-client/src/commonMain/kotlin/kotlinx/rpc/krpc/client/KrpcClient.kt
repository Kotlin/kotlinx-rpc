/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.krpc.client

import kotlinx.atomicfu.atomic
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.FlowCollector
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.job
import kotlinx.coroutines.launch
import kotlinx.coroutines.supervisorScope
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyOpen
import kotlinx.library.watchdog.IntentionallyWithoutEqualsHashCodeOrToString
import kotlinx.rpc.RpcCall
import kotlinx.rpc.RpcClient
import kotlinx.rpc.RpcFlowResponseCaller
import kotlinx.rpc.RpcServiceStubFactory
import kotlinx.rpc.RpcUnaryResponseCaller
import kotlinx.rpc.descriptor.RpcInvoker
import kotlinx.rpc.descriptor.RpcMethodDescriptor
import kotlinx.rpc.internal.utils.InternalRpcApi
import kotlinx.rpc.internal.utils.getOrNull
import kotlinx.rpc.internal.utils.map.RpcInternalConcurrentHashMap
import kotlinx.rpc.krpc.KrpcConfig
import kotlinx.rpc.krpc.KrpcProtocol
import kotlinx.rpc.krpc.KrpcService
import kotlinx.rpc.krpc.KrpcTransport
import kotlinx.rpc.krpc.client.internal.ClientStreamContext
import kotlinx.rpc.krpc.client.internal.ClientStreamSerializer
import kotlinx.rpc.krpc.client.internal.KrpcClientConnector
import kotlinx.rpc.krpc.client.internal.StreamCall
import kotlinx.rpc.krpc.internal.KrpcCallableSerializers
import kotlinx.rpc.krpc.internal.KrpcServiceDescriptor
import kotlinx.rpc.krpc.internal.*
import kotlinx.rpc.krpc.internal.logging.RpcInternalCommonLogger
import kotlinx.serialization.BinaryFormat
import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerialFormat
import kotlinx.serialization.StringFormat
import kotlinx.serialization.modules.SerializersModule
import kotlin.concurrent.Volatile
import kotlin.properties.Delegates

/**
 * Represents an initialized [KrpcClient] that wraps a predefined [config] and [transport] parameters.
 *
 * @param config configuration provided for that specific client. Applied to all services that use this client.
 * See [KrpcClient.initializeConfig].
 * @param transport [KrpcTransport] instance that will be used to send and receive RPC messages.
 * See [KrpcClient.initializeTransport].
 */
@IntentionallyOpen(reason = ExemptionReason.API_DESIGN)
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.FOR_BACKWARDS_COMPATIBILITY)
public abstract class InitializedKrpcClient(
    private val config: KrpcConfig.Client,
    private val transport: KrpcTransport,
) : KrpcClient() {
    final override suspend fun initializeTransport(): KrpcTransport {
        return transport
    }

    final override fun initializeConfig(): KrpcConfig.Client {
        return config
    }
}

/**
 * kRPC implementation of the [RpcClient].
 * Takes care of tracking requests and responses,
 * serializing data, tracking streams, processing exceptions, and other protocol responsibilities.
 * Leaves out the delivery of encoded messages to the specific implementations with [KrpcTransport].
 */
@IntentionallyOpen(reason = ExemptionReason.API_DESIGN)
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.FOR_BACKWARDS_COMPATIBILITY)
public abstract class KrpcClient : RpcClient<KrpcProtocol>() {
    /**
     * Called once to provide [KrpcTransport] for this client.
     *
     * IMPORTANT: The provided instance must be exclusive to this client, otherwise unexpected behavior may occur.
     */
    protected abstract suspend fun initializeTransport(): KrpcTransport

    /**
     * Called once to provide [KrpcConfig.Client] for this client.
     * Called only after [initializeTransport].
     *
     * Configuration is applied to all services that use this client.
     */
    protected abstract fun initializeConfig(): KrpcConfig.Client

    private val impl: KrpcClientImpl = KrpcClientImpl(
        initializeTransport = { initializeTransport() },
        initializeConfig = { initializeConfig() },
        logger = RpcInternalCommonLogger.logger(this::class),
    )

    /**
     * Close this client, removing all the services and stopping accepting messages.
     */
    public fun close(message: String? = null) {
        impl.close(message)
    }

    /**
     * Waits until the client is closed.
     */
    public suspend fun awaitCompletion() {
        impl.awaitCompletion()
    }

    @InternalRpcApi
    public val internalScope: CoroutineScope
        get() = impl.internalScope

    @InternalRpcApi
    public val supportedPlugins: Set<KrpcPlugin>
        get() = impl.supportedPlugins

    @InternalRpcApi
    final override fun <T : KrpcService<T>> createStub(
        factory: RpcServiceStubFactory<KrpcProtocol, T>,
        serviceId: Long,
    ): T = when (factory) {
        is RpcServiceStubFactory.UnaryResponse<KrpcProtocol, T> -> factory.create(serviceId, impl)
        is RpcServiceStubFactory.FlowResponse<KrpcProtocol, T> -> factory.create(serviceId, impl)
        is RpcServiceStubFactory.EitherResponse<KrpcProtocol, T> -> factory.create(serviceId, impl)
    }
}

internal class KrpcClientImpl(
    private val initializeTransport: suspend () -> KrpcTransport,
    private val initializeConfig: () -> KrpcConfig.Client,
    private val logger: RpcInternalCommonLogger,
) : KrpcEndpoint, RpcFlowResponseCaller<KrpcProtocol>, RpcUnaryResponseCaller<KrpcProtocol> {
    private var isTransportReady: Boolean = false
    private var transport: KrpcTransport by Delegates.notNull()

    private val config: KrpcConfig.Client by lazy {
        initializeConfig()
    }

    @Volatile
    private var clientCancelled = false

    @Volatile
    private var clientCancelledByServer = false

    fun close(message: String?) {
        if (!isTransportReady) {
            return
        }

        internalScope.cancel(message ?: "Client closed")
    }

    suspend fun awaitCompletion() {
        if (!isTransportReady) {
            return
        }

        internalScope.coroutineContext.job.join()
    }

    private fun checkTransportReadiness() {
        if (!isTransportReady) {
            error(
                "Internal error, please contact developers for the support. " +
                        "Transport is not initialized, first scope access must come from an RPC request."
            )
        }
    }

    val internalScope: CoroutineScope by lazy {
        checkTransportReadiness()

        val context = SupervisorJob(transport.coroutineContext.job)

        context.job.invokeOnCompletion {
            try {
                if (!clientCancelled && !clientCancelledByServer) {
                    sendCancellation(CancellationType.ENDPOINT, null, null, closeTransportAfterSending = true)
                }

                clientCancelled = true
            } catch (_ : Exception) {
                // ignore, we are already cancelled
            } finally {
                requestChannels.values.forEach {
                    val cause = CancellationException("Client cancelled")
                    it.close(cause)
                    it.cancel(cause)
                }

                requestChannels.clear()

                // The connection may close before the handshake completes (e.g. the server fails
                // during route setup). In that case nothing else will ever complete this deferred,
                // so any call awaiting the handshake would dangle forever. Fail it explicitly.
                if (!serverSupportedPlugins.isCompleted) {
                    serverSupportedPlugins.completeExceptionally(
                        CancellationException("Connection closed before the kRPC handshake completed")
                    )
                }
            }
        }

        CoroutineScope(context)
    }

    // we make a child here, so we can send cancellation messages before closing the connection
    private val connector by lazy {
        checkTransportReadiness()

        KrpcClientConnector(config.serialFormatInitializer.build(), transport, config.connector)
    }

    private var connectionId: Long? = null

    override val sender: KrpcMessageSender
        get() = connector

    private val callCounter = atomic(0L)

    private val serverSupportedPlugins: CompletableDeferred<Set<KrpcPlugin>> = CompletableDeferred()

    private val requestChannels = RpcInternalConcurrentHashMap<String, Channel<Result<Any?>>>()

    override val supportedPlugins: Set<KrpcPlugin>
        get() = serverSupportedPlugins.getOrNull() ?: emptySet()

    // callId to serviceTypeString
    private val cancellingRequests = RpcInternalConcurrentHashMap<String, String>()

    private val transportInitializationLock = Mutex()

    private suspend fun initializeAndAwaitHandshakeCompletion() {
        if (!isTransportReady) {
            transportInitializationLock.withLock {
                if (isTransportReady) {
                    return@withLock
                }

                transport = initializeTransport()
                isTransportReady = true

                internalScope // access scope to initialize it

                connector.subscribeToGenericMessages(::handleGenericMessage)
                connector.subscribeToProtocolMessages(::handleProtocolMessage)

                connector.sendMessageChecked(KrpcProtocolMessage.Handshake(KrpcPlugin.ALL)) {
                    // ignore, we are already cancelled and have a cause
                }
            }
        }

        serverSupportedPlugins.await()
    }

    private fun handleProtocolMessage(message: KrpcProtocolMessage) {
        when (message) {
            is KrpcProtocolMessage.Handshake -> {
                connectionId = message.connectionId

                serverSupportedPlugins.complete(message.supportedPlugins)
            }

            is KrpcProtocolMessage.Failure -> {
                logger.error {
                    "Server [${message.connectionId}] failed to process protocol message ${message.failedMessage}: " +
                            message.errorMessage
                }

                if (!serverSupportedPlugins.isCompleted) {
                    serverSupportedPlugins.completeExceptionally(
                        IllegalStateException("Server failed to process protocol message: ${message.failedMessage}")
                    )
                }
            }
        }
    }

    override suspend fun <Service : KrpcService<Service>, T> callWithUnaryResponse(
        call: RpcCall<KrpcProtocol, Service>,
    ): T {
        return callWithFlowResponse<Service, T>(call).first()
    }

    override fun <Service : KrpcService<Service>, T> callWithFlowResponse(
        call: RpcCall<KrpcProtocol, Service>,
    ): Flow<T> {
        return flow {
            if (clientCancelled) {
                error("RpcClient was cancelled")
            }

            initializeAndAwaitHandshakeCompletion()

            val id = callCounter.incrementAndGet()
            val callable = call.descriptor.methods[call.callableName]
                ?: error("Unexpected callable '${call.callableName}' for ${call.descriptor.fqName} service")

            val serializers = (call.descriptor as KrpcServiceDescriptor<*>).serializers[callable.name]

            val callId = "$connectionId:${callable.name}:$id"

            val channel = Channel<Result<T>>()

            try {
                @Suppress("UNCHECKED_CAST")
                requestChannels[callId] = channel as Channel<Result<Any?>>
                if (clientCancelled) {
                    requestChannels.remove(callId)
                    error("RpcClient was cancelled")
                }

                val request = serializeRequest(
                    callId = callId,
                    call = call,
                    callable = callable,
                    serializers = serializers,
                    serialFormat = serialFormat,
                    pluginParams = mapOf(KrpcPluginKey.NON_SUSPENDING_SERVER_FLOW_MARKER to ""),
                )

                connector.subscribeToCallResponse(call.descriptor.fqName, callId) { message ->
                    if (cancellingRequests.containsKey(callId)) {
                        return@subscribeToCallResponse
                    }

                    handleStreamingMessage(message, channel, callable, serializers)
                }

                connector.sendMessage(request)

                coroutineScope {
                    val clientStreamsJob = launch(CoroutineName("client-stream-root-${call.serviceId}-$callId")) {
                        supervisorScope {
                            clientStreamContext.streams[callId].orEmpty().forEach {
                                launch(CoroutineName("client-stream-${call.serviceId}-$callId-${it.streamId}")) {
                                    handleOutgoingStream(it, serialFormat, call.descriptor.fqName)
                                }
                            }
                        }
                    }

                    try {
                        consumeAndEmitServerMessages(channel)
                    } finally {
                        clientStreamsJob.cancelAndJoin()
                        clientStreamContext.streams.remove(callId)
                    }
                }
            } catch (e: CancellationException) {
                if (!clientCancelled) {
                    cancellingRequests[callId] = call.descriptor.fqName

                    sendCancellation(CancellationType.REQUEST, call.descriptor.fqName, callId)

                    connector.unsubscribeFromMessages(call.descriptor.fqName, callId)
                    cancellingRequests.remove(callId)
                }

                throw e
            } finally {
                channel.close()
                channel.cancel()
                requestChannels.remove(callId)
                connector.unsubscribeFromMessages(call.descriptor.fqName, callId)
            }
        }
    }

    private suspend fun <T> FlowCollector<T>.consumeAndEmitServerMessages(channel: Channel<Result<T>>) {
        while (true) {
            val element = channel.receiveCatching()
            if (element.isClosed) {
                val ex = element.exceptionOrNull() ?: break
                throw ex
            }

            if (!element.isFailure) {
                val result = element.getOrThrow()
                result.fold(
                    onSuccess = { value ->
                        emit(value)
                    },
                    onFailure = { throwable ->
                        throw throwable
                    }
                )
            }
        }
    }

    private suspend fun <T> handleStreamingMessage(
        message: KrpcCallMessage,
        channel: Channel<Result<T>>,
        callable: RpcMethodDescriptor<KrpcProtocol, *>,
        serializers: KrpcCallableSerializers?,
    ) {
        when (message) {
            is KrpcCallMessage.CallData -> {
                error("Unexpected message")
            }

            is KrpcCallMessage.CallException -> {
                val cause = message.cause.deserialize()
                channel.close(cause)
                channel.cancel(CancellationException("Call failed", cause))
            }

            is KrpcCallMessage.CallSuccess, is KrpcCallMessage.StreamMessage -> {
                val value = runCatching {
                    val serializerResult = serializers?.returnType
                        ?: serialFormat.serializersModule.buildContextual(callable.returnType.kType)
                    decodeMessageData(serialFormat, serializerResult, message)
                }

                @Suppress("UNCHECKED_CAST")
                channel.send(value as Result<T>)
            }

            is KrpcCallMessage.StreamFinished -> {
                channel.close()
            }

            is KrpcCallMessage.StreamCancel -> {
                val cause = message.cause.deserialize()
                channel.close(cause)
                channel.cancel(CancellationException("Stream cancelled", cause))
            }
        }
    }

    override suspend fun handleCancellation(message: KrpcGenericMessage) {
        when (val type = message.cancellationType()) {
            CancellationType.ENDPOINT -> {
                clientCancelledByServer = true
                internalScope.cancel("Closing client after server cancellation") // we cancel this client
            }

            else -> {
                logger.warn {
                    "Unsupported ${KrpcPluginKey.CANCELLATION_TYPE} $type for client, " +
                            "only 'endpoint' type may be sent by a server"
                }
            }
        }
    }

    private fun serializeRequest(
        callId: String,
        call: RpcCall<KrpcProtocol, *>,
        callable: RpcMethodDescriptor<KrpcProtocol, *>,
        serializers: KrpcCallableSerializers?,
        serialFormat: SerialFormat,
        pluginParams: Map<KrpcPluginKey, String> = emptyMap(),
    ): KrpcCallMessage {
        val parametersSerializer = CallableParametersSerializer(callable, serializers, serialFormat.serializersModule)

        return when (serialFormat) {
            is StringFormat -> {
                val stringValue = clientStreamContext.scoped(callId, call.serviceId) {
                    serialFormat.encodeToString(parametersSerializer, call.arguments)
                }

                KrpcCallMessage.CallDataString(
                    callId = callId,
                    serviceType = call.descriptor.fqName,
                    callableName = call.callableName,
                    callType = callable.toMessageCallType(),
                    data = stringValue,
                    connectionId = connectionId,
                    serviceId = call.serviceId,
                    pluginParams = pluginParams,
                )
            }

            is BinaryFormat -> {
                val binaryValue = clientStreamContext.scoped(callId, call.serviceId) {
                    serialFormat.encodeToByteArray(parametersSerializer, call.arguments)
                }

                KrpcCallMessage.CallDataBinary(
                    callId = callId,
                    serviceType = call.descriptor.fqName,
                    callableName = call.callableName,
                    callType = callable.toMessageCallType(),
                    data = binaryValue,
                    connectionId = connectionId,
                    serviceId = call.serviceId,
                    pluginParams = pluginParams,
                )
            }

            else -> {
                unsupportedSerialFormatError(serialFormat)
            }
        }
    }

    private suspend fun handleOutgoingStream(
        outgoingStream: StreamCall,
        serialFormat: SerialFormat,
        serviceTypeString: String,
    ) {
        var failure: Throwable? = null
        try {
            collectAndSendOutgoingStream(
                serialFormat = serialFormat,
                flow = outgoingStream.stream,
                outgoingStream = outgoingStream,
                serviceTypeString = serviceTypeString,
            )
        } catch (e: CancellationException) {
            internalScope.ensureActive()

            failure = e

            // stop the flow and its coroutine, other flows are not affected
            throw e
        } catch (cause: Throwable) {
            failure = cause

            throw cause
        } finally {
            if (failure != null) {
                val serializedReason = serializeException(failure)
                val message = KrpcCallMessage.StreamCancel(
                    callId = outgoingStream.callId,
                    serviceType = serviceTypeString,
                    streamId = outgoingStream.streamId,
                    cause = serializedReason,
                    connectionId = outgoingStream.connectionId,
                    serviceId = outgoingStream.serviceId,
                )
                connector.sendMessageChecked(message) {
                    // ignore, we are already cancelled and have a cause
                }
            }
        }

        val message = KrpcCallMessage.StreamFinished(
            callId = outgoingStream.callId,
            serviceType = serviceTypeString,
            streamId = outgoingStream.streamId,
            connectionId = outgoingStream.connectionId,
            serviceId = outgoingStream.serviceId,
        )

        sender.sendMessage(message)
    }

    private suspend fun collectAndSendOutgoingStream(
        serialFormat: SerialFormat,
        flow: Flow<*>,
        serviceTypeString: String,
        outgoingStream: StreamCall,
    ) {
        flow.collect {
            val message = when (serialFormat) {
                is StringFormat -> {
                    val stringData = serialFormat.encodeToString(outgoingStream.elementSerializer, it)
                    KrpcCallMessage.StreamMessageString(
                        callId = outgoingStream.callId,
                        serviceType = serviceTypeString,
                        streamId = outgoingStream.streamId,
                        data = stringData,
                        connectionId = outgoingStream.connectionId,
                        serviceId = outgoingStream.serviceId,
                    )
                }

                is BinaryFormat -> {
                    val binaryData = serialFormat.encodeToByteArray(outgoingStream.elementSerializer, it)
                    KrpcCallMessage.StreamMessageBinary(
                        callId = outgoingStream.callId,
                        serviceType = serviceTypeString,
                        streamId = outgoingStream.streamId,
                        data = binaryData,
                        connectionId = outgoingStream.connectionId,
                        serviceId = outgoingStream.serviceId,
                    )
                }

                else -> {
                    unsupportedSerialFormatError(serialFormat)
                }
            }

            sender.sendMessageChecked(message) { e ->
                throw CancellationException("Request cancelled", e)
            }
        }
    }

    private val clientStreamContext: ClientStreamContext = ClientStreamContext(connectionId = connectionId)

    private val serialFormat: SerialFormat by lazy {
        val module = SerializersModule {
            contextual(Flow::class) {
                @Suppress("UNCHECKED_CAST")
                ClientStreamSerializer(clientStreamContext, it.first() as KSerializer<Any?>)
            }
        }

        config.serialFormatInitializer.applySerializersModuleAndBuild(module)
    }

    @Suppress("SameReturnValue")
    private fun RpcMethodDescriptor<KrpcProtocol, *>.toMessageCallType(): KrpcCallMessage.CallType {
        return when (invoker) {
            is RpcInvoker.FlowResponse -> KrpcCallMessage.CallType.Method
            is RpcInvoker.UnaryResponse -> KrpcCallMessage.CallType.Method
        }
    }
}
