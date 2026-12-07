/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.internal

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.async
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.coroutineScope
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
import kotlinx.rpc.grpc.server.GrpcServerBuilder
import kotlinx.rpc.grpc.server.GrpcServerConfiguration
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
private const val EPHEMERAL_PORT_ADDR = 0

/**
 * Runs a gRPC server until [block] completes, the coroutine scope gets cancelled,
 * or the [shutdownSignal] is triggered.
 *
 * The function will only return after the server has been shut down.
 * During shutdown, this function is not cancellable.
 *
 * Cancellation and [block] completion will trigger a shutdown with the `defaultGracePeriod`
 * defined in the [serverBuilder]. If multiple shutdown triggers occur, with the more recent one
 * being shorter than the previous, the shorter grace period will be used.
 * E.g. `shutdown(10.sec) -> delay(2.sec) -> shutdown(0.sec)` in some outer scope, using the [shutdownSignal]
 * will effectively result in a grace period of 2 seconds.
 *
 * If the [block] throws an exception, it will be propagated to the caller of this function (after shutdown).
 */
internal suspend fun serveGrpcServer(
    serverBuilder: GrpcServerBuilder,
    shutdownSignal: GrpcServerShutdownSignal,
    block: suspend (RunningGrpcServer) -> Unit,
) {
    currentCoroutineContext().ensureActive()

    val callHandlerJob = SupervisorJob()
    val callHandlerScope = CoroutineScope(callHandlerJob)
    val (platformServer, config) = serverBuilder.buildPlatformServer(callHandlerScope)

    // If the server start throws an exception, we don't need to clean up the
    // callHandlerScope, as it was not used yet.
    platformServer.start()

    // Start a detached coroutine scope that runs the serve block.
    val serveBlockExecution = CoroutineScope(Dispatchers.Default).async {
        val runningGrpcServer = object : RunningGrpcServer {
            override val port: Int
                get() = platformServer.port
        }
        block(runningGrpcServer)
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
            .gracePeriods(config.defaultGracePeriod)
            .collect { manager.shutdown(it) }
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

// TODO: Refactor to context parameter ones we use 2.4 as language version.
private fun GrpcServerBuilder.buildPlatformServer(callHandlerScope: CoroutineScope): Pair<PlatformServer, GrpcServerConfiguration> {
    val config = configuration ?: GrpcServerConfiguration()
    val serverBuilder = ServerBuilder(
        port = config.port ?: EPHEMERAL_PORT_ADDR,
        credentials = config.credentials
    ).applyConfig(config)

    val fakeServiceRegistrationServer = ServiceRegistrationServer(config, serverBuilder, callHandlerScope)
    serviceBuilder(fakeServiceRegistrationServer)

    config.fallbackHandlerRegistry?.let {
        serverBuilder.fallbackHandlerRegistry(it)
    }

    return PlatformServer(serverBuilder) to config
}

/**
 * Registers services to the given [serverBuilder].
 *
 * This class is an implementation of [RpcServer] to satisfy the `services { }` DSL in the
 * [GrpcServerBuilder].
 */
// TODO(KXRPC-735): Refactor the RpcServer API to a more meaningful interface.
private class ServiceRegistrationServer(
    private val config: GrpcServerConfiguration,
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
        // TODO, what should we do here? At the moment deregister a service doesn't make sense.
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
