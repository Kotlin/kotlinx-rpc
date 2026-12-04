/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.internal

import kotlinx.coroutines.CancellableContinuation
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.async
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.rpc.RpcServer
import kotlinx.rpc.descriptor.RpcCallable
import kotlinx.rpc.descriptor.flowInvokator
import kotlinx.rpc.descriptor.serviceDescriptorOf
import kotlinx.rpc.descriptor.unaryInvokator
import kotlinx.rpc.grpc.annotations.Grpc
import kotlinx.rpc.grpc.descriptor.GrpcMethodDescriptor
import kotlinx.rpc.grpc.descriptor.GrpcMethodType
import kotlinx.rpc.grpc.descriptor.GrpcServiceDescriptor
import kotlinx.rpc.grpc.descriptor.methodType
import kotlinx.rpc.grpc.internal.internalCheck
import kotlinx.rpc.grpc.internal.internalCheckNotNull
import kotlinx.rpc.grpc.internal.internalError
import kotlinx.rpc.grpc.marshaller.GrpcEmptyMarshallerResolver
import kotlinx.rpc.grpc.marshaller.GrpcMarshallerConfig
import kotlinx.rpc.grpc.marshaller.GrpcMarshallerResolver
import kotlinx.rpc.grpc.marshaller.ThrowingGrpcMarshallerResolver
import kotlinx.rpc.grpc.marshaller.plus
import kotlinx.rpc.grpc.server.GrpcServer
import kotlinx.rpc.grpc.server.GrpcServerBuilder
import kotlinx.rpc.grpc.server.GrpcServerConfiguration
import kotlinx.rpc.grpc.server.GrpcServerInterceptor
import kotlinx.rpc.grpc.server.GrpcServerServiceDefinition
import kotlinx.rpc.grpc.server.GrpcServerShutdownException
import kotlinx.rpc.grpc.server.GrpcServerShutdownSignal
import kotlinx.rpc.grpc.server.RunningGrpcServer
import kotlinx.rpc.grpc.server.serverServiceDefinition
import kotlinx.rpc.internal.utils.InternalRpcApi
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.coroutines.cancellation.CancellationException
import kotlin.coroutines.resumeWithException
import kotlin.reflect.KClass
import kotlin.time.Duration

private typealias RequestType = Any
private typealias ResponseType = Any
private const val EPHEMERAL_PORT_ADDR = 0

internal suspend fun serveGrpcServer(
    serverBuilder: GrpcServerBuilder,
    shutdownSignal: GrpcServerShutdownSignal,
    block: suspend (RunningGrpcServer) -> Unit
) {
    // Start the server and suspend.
    // The server must invoke the continuation when it terminates.
    suspendCancellableCoroutine { continuation ->
        val grpcServer = serverBuilder
            .build(shutdownSignal, block, continuation)
            // TODO: Check whether we should start the server on construction instead.
            .also { server ->
                server.start()
            }
        continuation.invokeOnCancellation {
            grpcServer.shutdown()
        }
    }
}


private fun GrpcServerBuilder.build(
    shutdownSignal: GrpcServerShutdownSignal,
    serveBlock: suspend (RunningGrpcServer) -> Unit,
    continuation: CancellableContinuation<Unit>
): GrpcServerImpl {
    val config = configuration ?: GrpcServerConfiguration()
    val serverBuilder = ServerBuilder(
        port = config.port ?: EPHEMERAL_PORT_ADDR,
        credentials = config.credentials
    ).applyConfig(config)

    // TODO(KXRPC-735): Register build-time services in the primary registry.
    val handlerRegistry = ServiceHandlerRegistry(config.fallbackHandlerRegistry)
    serverBuilder.fallbackHandlerRegistry(handlerRegistry)

    return GrpcServerImpl(
        platformServer = PlatformServer(serverBuilder),
        interceptors = config.interceptors,
        messageMarshallerResolver = config.messageMarshallerResolver,
        marshallerConfig = config.marshallerConfig,
        handlerRegistry = handlerRegistry,
        shutdownSignal = shutdownSignal,
        serveBlock = serveBlock,
        serveContinuation = continuation,
        defaultGracePeriod = config.defaultGracePeriod
    ).apply(serviceBuilder)
}

/**
 * GrpcServer is an implementation of both [RpcServer] and [GrpcServer] interfaces,
 * providing the ability to host gRPC services.
 *
 * This class is not thread-safe. The only method that can be called concurrently is [shutdown].
 *
 * Start must be strictly called before any `shutdown` call.
 *
 * @param serverBuilder exposes platform-specific Server builder.
 * @param interceptors a list of interceptors that will be applied to all incoming gRPC calls
 * @param messageMarshallerResolver a custom [GrpcMarshallerResolver] that will be used to resolve message marshallers
 * @param marshallerConfig default [GrpcMarshallerConfig] that will be passed applied to all used message resolvers
 * during message serialization and deserialization.
 */
@InternalRpcApi
public class GrpcServerImpl internal constructor(
    private val platformServer: PlatformServer,
    private val interceptors: List<GrpcServerInterceptor>,
    messageMarshallerResolver: GrpcMarshallerResolver = GrpcEmptyMarshallerResolver,
    private val marshallerConfig: GrpcMarshallerConfig? = null,
    parentContext: CoroutineContext = EmptyCoroutineContext,
    private val handlerRegistry: ServiceHandlerRegistry,
    private val shutdownSignal: GrpcServerShutdownSignal,
    private val serveBlock: (suspend (RunningGrpcServer) -> Unit),
    private val serveContinuation: Continuation<Unit>,
    private val defaultGracePeriod: Duration
) : GrpcServer {
    private val internalContext = SupervisorJob(parentContext[Job])
    private val internalScope = CoroutineScope(parentContext + internalContext)

    private val messageMarshallerResolver = messageMarshallerResolver + ThrowingGrpcMarshallerResolver

    override val port: Int
        get() = platformServer.port

    // Set by start() and manages the whole shutdown process.
    private var shutdownManager: ShutdownManager? = null

    // TODO: Return Unit
    /**
     * Start the server.
     *
     * Must only be called once.
     */
    override fun start(): GrpcServerImpl {
        internalCheck(shutdownManager == null) { "Server already started" }
        platformServer.start()

        // Start a detached coroutine scope that runs the serve block and
        // triggers a server shutdown after it completes.
        val serveBlockExecution = CoroutineScope(Dispatchers.Default)
            // Start lazily to avoid shutdown before the shutdown manager is set.
            .async(start = CoroutineStart.LAZY) {
                val runningGrpcServer = object : RunningGrpcServer {
                    override val port: Int
                        get() = this@GrpcServerImpl.port
                }

                serveBlock(runningGrpcServer)
            }.also {
                it.invokeOnCompletion { exception ->
                    if (exception == null
                        || exception !is CancellationException
                        || exception.cause !is GrpcServerShutdownException
                    ) {
                        // Call shutdown only if it wasn't the shutdown routine itself causing the cancellation
                        // of the serve block execution.
                        this@GrpcServerImpl.shutdown()
                    }
                }
            }

        // Set the shutdown manager that handles ordered server shutdown.
        shutdownManager = ShutdownManager(
            serveBlockExecution,
            platformServer,
            defaultGracePeriod,
        ) { exception ->
            val result = when (exception) {
                null -> Result.success(Unit)
                else -> Result.failure(exception)
            }

            // Resume the `serve` continuation after the server shutdown
            serveContinuation.resumeWith(result)
        }

        // Start the serve block execution after we set the shutdownManager
        serveBlockExecution.start()

        return this
    }


    override fun shutdown(): GrpcServerImpl {
        val shutdownManager = internalCheckNotNull(shutdownManager) { "Server shutdown manager is not initialized" }
        shutdownManager.shutdown()
        return this
    }

    override fun <@Grpc Service : Any> registerService(
        serviceKClass: KClass<Service>,
        serviceFactory: () -> Service,
    ) {
        val service = serviceFactory()

        val definition: GrpcServerServiceDefinition = getDefinition(service, serviceKClass)
        handlerRegistry.addService(serviceKClass, definition)
    }

    override fun <Service : Any> deregisterService(serviceKClass: KClass<Service>) {
        handlerRegistry.removeService(serviceKClass)
    }

    private fun <@Grpc Service : Any> getDefinition(
        service: Service,
        serviceKClass: KClass<Service>,
    ): GrpcServerServiceDefinition {
        @Suppress("UNCHECKED_CAST")
        val descriptor = serviceDescriptorOf(serviceKClass) as? GrpcServiceDescriptor<Service>
            ?: error("Service $serviceKClass is not a gRPC service")

        val delegate = descriptor.delegate(messageMarshallerResolver, marshallerConfig)

        val methods = descriptor.callables.values.map {
            @Suppress("UNCHECKED_CAST")
            val methodDescriptor = delegate.getMethodDescriptor(it.name)
                as? GrpcMethodDescriptor<RequestType, ResponseType>
                ?: error("Expected a gRPC method descriptor")

            // TODO: support per service and per method interceptors (KRPC-222)
            it.toDefinitionOn(methodDescriptor, service, interceptors)
        }

        return serverServiceDefinition(delegate.serviceDescriptor, methods)
    }

    private fun <@Grpc Service : Any> RpcCallable<Service>.toDefinitionOn(
        descriptor: GrpcMethodDescriptor<RequestType, ResponseType>,
        service: Service,
        interceptors: List<GrpcServerInterceptor>,
    ): ServerMethodDefinition<RequestType, ResponseType> {
        return when (descriptor.methodType) {
            GrpcMethodType.UNARY -> {
                internalScope.unaryServerMethodDefinition(
                    descriptor = descriptor,
                    responseKType = returnType.kType,
                    interceptors = interceptors,
                ) { request ->
                    unaryInvokator.call(service, arrayOf(request)) as ResponseType
                }
            }

            GrpcMethodType.CLIENT_STREAMING -> {
                internalScope.clientStreamingServerMethodDefinition(
                    descriptor = descriptor,
                    responseKType = returnType.kType,
                    interceptors = interceptors,
                ) { requests ->
                    unaryInvokator.call(service, arrayOf(requests)) as ResponseType
                }
            }

            GrpcMethodType.SERVER_STREAMING -> {
                internalScope.serverStreamingServerMethodDefinition(
                    descriptor = descriptor,
                    responseKType = returnType.kType,
                    interceptors = interceptors,
                ) { request ->
                    @Suppress("UNCHECKED_CAST")
                    flowInvokator.call(service, arrayOf(request)) as Flow<ResponseType>
                }
            }

            GrpcMethodType.BIDI_STREAMING -> {
                internalScope.bidiStreamingServerMethodDefinition(
                    descriptor = descriptor,
                    responseKType = returnType.kType,
                    interceptors = interceptors,
                ) { requests ->
                    @Suppress("UNCHECKED_CAST")
                    flowInvokator.call(service, arrayOf(requests)) as Flow<ResponseType>
                }
            }

            GrpcMethodType.UNKNOWN -> {
                error("Unsupported method type ${descriptor.methodType} for ${descriptor.getFullMethodName()}")
            }
        }
    }

    // TODO: Remove
    override val isShutdown: Boolean
        get() = platformServer.isShutdown

    // TODO: Remove
    override val isTerminated: Boolean
        get() = platformServer.isTerminated

    // TODO: Remove
    override fun shutdownNow(): GrpcServerImpl {
        internalContext.cancel("Shutting down server now")
        platformServer.shutdownNow()
        return this
    }

    // TODO: Remove
    override suspend fun awaitTermination(duration: Duration): GrpcServerImpl {
        internalContext.join()
        platformServer.awaitTermination(duration)
        return this
    }
}
