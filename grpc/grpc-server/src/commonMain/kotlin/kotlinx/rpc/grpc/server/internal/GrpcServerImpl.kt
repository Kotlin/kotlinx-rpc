/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.internal

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.async
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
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
import kotlinx.rpc.grpc.marshaller.ThrowingGrpcMarshallerResolver
import kotlinx.rpc.grpc.marshaller.plus
import kotlinx.rpc.grpc.server.GrpcServerBaseConfiguration
import kotlinx.rpc.grpc.server.GrpcServerBuilder
import kotlinx.rpc.grpc.server.GrpcServerInterceptor
import kotlinx.rpc.grpc.server.GrpcServerServiceDefinition
import kotlinx.rpc.grpc.server.GrpcServerShutdownException
import kotlinx.rpc.grpc.server.GrpcServerShutdownSignal
import kotlinx.rpc.grpc.server.RunningGrpcServer
import kotlinx.rpc.grpc.server.serverServiceDefinition
import kotlin.coroutines.cancellation.CancellationException
import kotlin.reflect.KClass

private typealias RequestType = Any
private typealias ResponseType = Any

/**
 * Runs a gRPC server until [block] completes, the coroutine scope gets cancelled,
 * or the [shutdownSignal] is triggered.
 *
 * The function will only return after the server has been shut down and all launched coroutines are completed.
 * During shutdown, this function is not cancellable.
 *
 * Cancellation and [block] completion will trigger a shutdown with the `defaultGracePeriod`
 * defined in the [config]. If multiple shutdown triggers occur, with the more recent one
 * being shorter than the previous, the shorter grace period will be used.
 * E.g. `shutdown(10.seconds) -> delay(2.seconds) -> shutdown(0.seconds)` in some outer scope,
 * using the [shutdownSignal] will effectively result in a grace period of 2 seconds.
 *
 * If the [block] throws an exception, it will be propagated to the caller of this function (after shutdown).
 */
internal suspend fun serveGrpcServer(
    config: GrpcServerBaseConfiguration,
    serviceBuilder: RpcServer.() -> Unit,
    shutdownSignal: GrpcServerShutdownSignal?,
    block: suspend (RunningGrpcServer) -> Unit
) {
    val callerContext = currentCoroutineContext()
    callerContext.ensureActive()

    val serverContext = callerContext.minusKey(Job)
    val callHandlerJob = SupervisorJob()
    val callHandlerScope = CoroutineScope(serverContext + callHandlerJob)
    val platformServer = buildPlatformServer(config, serviceBuilder, callHandlerScope)

    // If the server start throws an exception, we don't need to clean up the
    // callHandlerScope, as it was not used yet.
    platformServer.start()

    // Start a detached coroutine scope that runs the serve block.
    val serveBlockExecution = CoroutineScope(serverContext).async {
        block(RunningGrpcServerImpl(platformServer))
    }

    val manager = ShutdownManager(
        serveBlockExecution,
        platformServer,
        config.defaultGracePeriod,
    )

    // On serve block execution completion, call shutdown only if it wasn't the
    // shutdown routine itself causing the cancellation of the serve block execution.
    serveBlockExecution.invokeOnCompletion { exception ->
        if (exception !is CancellationException || exception.cause !is GrpcServerShutdownException) {
            manager.shutdown()
        }
    }

    val shutdownCollector = CoroutineScope(Dispatchers.Default).launch {
        shutdownSignal
            ?.gracePeriods(config.defaultGracePeriod)
            ?.collect { manager.shutdown(it) }
    }

    try {
        manager.termination.await()
    } finally {
        withContext(NonCancellable) {
            if (!manager.termination.isCompleted) {
                manager.shutdown()
                manager.termination.join()
            }
            shutdownCollector.cancel()
            callHandlerJob.cancel()
            joinAll(shutdownCollector, callHandlerJob)
        }
    }
}

internal class RunningGrpcServerImpl(
    val platformServer: PlatformServer
): RunningGrpcServer {
    override val port: Int
        get() = platformServer.port
}

private fun buildPlatformServer(
    config: GrpcServerBaseConfiguration,
    serviceBuilder: RpcServer.() -> Unit,
    callHandlerScope: CoroutineScope,
): PlatformServer {
    val serverBuilder = ServerBuilder(config)

    val fakeServiceRegistrationServer = ServiceRegistrationServer(config, serverBuilder, callHandlerScope)
    serviceBuilder(fakeServiceRegistrationServer)

    config.fallbackHandlerRegistry?.let {
        serverBuilder.fallbackHandlerRegistry(it)
    }

    return PlatformServer(serverBuilder)
}

/**
 * Registers services to the given [serverBuilder].
 *
 * This class is an implementation of [RpcServer] to satisfy the `services { }` DSL in the
 * [GrpcServerBuilder].
 */
// TODO(KXRPC-735): Refactor the RpcServer API to a more meaningful interface.
private class ServiceRegistrationServer(
    private val config: GrpcServerBaseConfiguration,
    private val serverBuilder: ServerBuilder<*>,
    private val callHandlerScope: CoroutineScope,
) : RpcServer {

    private val messageMarshallerResolver = config.messageMarshallerResolver + ThrowingGrpcMarshallerResolver

    override fun <@Grpc Service : Any> registerService(
        serviceKClass: KClass<Service>,
        serviceFactory: () -> Service
    ) {
        val service = serviceFactory()

        val definition: GrpcServerServiceDefinition = getDefinition(service, serviceKClass)
        serverBuilder.addService(definition)
    }

    override fun <@Grpc Service : Any> deregisterService(serviceKClass: KClass<Service>) {
        // A no-op at the moment. Will be removed with KXRPC-735
    }

    private fun <@Grpc Service : Any> getDefinition(
        service: Service,
        serviceKClass: KClass<Service>,
    ): GrpcServerServiceDefinition {
        @Suppress("UNCHECKED_CAST")
        val descriptor = serviceDescriptorOf(serviceKClass) as? GrpcServiceDescriptor<Service>
            ?: error("Service $serviceKClass is not a gRPC service")

        val delegate = descriptor.delegate(
            messageMarshallerResolver,
            config.marshallerConfig
        )

        val methods = descriptor.callables.values.map {
            @Suppress("UNCHECKED_CAST")
            val methodDescriptor = delegate.getMethodDescriptor(it.name)
                as? GrpcMethodDescriptor<RequestType, ResponseType>
                ?: error("Expected a gRPC method descriptor")

            // TODO: support per service and per method interceptors (KRPC-222)
            it.toDefinitionOn(callHandlerScope, methodDescriptor, service, config.interceptors)
        }

        return serverServiceDefinition(delegate.serviceDescriptor, methods)
    }
}

private fun <@Grpc Service : Any> RpcCallable<Service>.toDefinitionOn(
    callHandlerScope: CoroutineScope,
    descriptor: GrpcMethodDescriptor<RequestType, ResponseType>,
    service: Service,
    interceptors: List<GrpcServerInterceptor>,
): ServerMethodDefinition<RequestType, ResponseType> {
    return when (descriptor.methodType) {
        GrpcMethodType.UNARY -> {
            callHandlerScope.unaryServerMethodDefinition(
                descriptor = descriptor,
                responseKType = returnType.kType,
                interceptors = interceptors,
            ) { request ->
                unaryInvokator.call(service, arrayOf(request)) as ResponseType
            }
        }

        GrpcMethodType.CLIENT_STREAMING -> {
            callHandlerScope.clientStreamingServerMethodDefinition(
                descriptor = descriptor,
                responseKType = returnType.kType,
                interceptors = interceptors,
            ) { requests ->
                unaryInvokator.call(service, arrayOf(requests)) as ResponseType
            }
        }

        GrpcMethodType.SERVER_STREAMING -> {
            callHandlerScope.serverStreamingServerMethodDefinition(
                descriptor = descriptor,
                responseKType = returnType.kType,
                interceptors = interceptors,
            ) { request ->
                @Suppress("UNCHECKED_CAST")
                flowInvokator.call(service, arrayOf(request)) as Flow<ResponseType>
            }
        }

        GrpcMethodType.BIDI_STREAMING -> {
            callHandlerScope.bidiStreamingServerMethodDefinition(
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
