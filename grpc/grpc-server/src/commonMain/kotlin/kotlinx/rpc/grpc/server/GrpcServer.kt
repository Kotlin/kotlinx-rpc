/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server

import kotlinx.coroutines.awaitCancellation
import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyWithoutEqualsHashCodeOrToString
import kotlinx.rpc.RpcServiceRegistry
import kotlinx.rpc.grpc.GrpcProtocol
import kotlinx.rpc.grpc.annotations.GrpcDsl
import kotlinx.rpc.grpc.server.internal.serveGrpcServer
import kotlinx.rpc.internal.utils.InternalForSubclassingRpcApi

/**
 * Builds a [GrpcServerDefinition] from the configuration and services in [builder].
 *
 * Call [GrpcServerDefinition.serve] to start the server. With `port = null`, the server chooses an available port
 * and exposes it through the [RunningGrpcServer] passed to the `serve` block.
 *
 * ```kotlin
 * val definition = GrpcServer {
 *     configuration {
 *         port = null
 *     }
 *     services {
 *         registerService<UserService> { UserServiceImpl() }
 *     }
 * }
 *
 * definition.serve { server ->
 *     println("Server running on port ${server.port}")
 *     awaitCancellation()
 * }
 * ```
 */
public fun GrpcServer(builder: GrpcServerBuilder.() -> Unit): GrpcServerDefinition {
    val serverBuilder = GrpcServerBuilder().apply(builder)
    return GrpcServerDefinition(serverBuilder.configuration, serverBuilder.serviceBuilder)
}

/**
 * Use [serve] to configure and run a gRPC server in a single call.
 */
public object GrpcServer {
    /**
     * Configures and starts a gRPC server in the current coroutine scope. The server starts to shut down when the
     * scope is canceled or [shutdownSignal] is triggered. `serve` waits for shutdown to finish before it returns.
     *
     * ```kotlin
     * GrpcServer.serve {
     *     configuration {
     *         port = 50051
     *         defaultGracePeriod = 30.seconds
     *     }
     *     services {
     *         registerService<UserService> { UserServiceImpl() }
     *     }
     * }
     * ```
     *
     * @param shutdownSignal Use this signal to start shutdown from outside the serving coroutine.
     * @param builder Use this block to configure the server and register its services.
     * @see GrpcServer
     * @see GrpcServerDefinition
     */
    public suspend fun serve(
        shutdownSignal: GrpcServerShutdownSignal? = null,
        builder: GrpcServerBuilder.() -> Unit
    ) {
        GrpcServer(builder).serve(shutdownSignal) {
            awaitCancellation()
        }
    }
}

/**
 * A gRPC server's configuration and services. Pass a block to [serve] to run code after the server starts.
 *
 * ## Shutdown Behavior
 *
 * The server starts to shut down when the [serve] block completes, the coroutine scope is canceled, or a shutdown
 * signal is triggered. During shutdown, the server gives active RPCs time to finish and cancels any that are still
 * active when the grace period ends. [serve] returns after shutdown is complete.
 *
 * The server uses the grace period set in `configuration { }` unless the shutdown signal supplies one of its own.
 * If another shutdown request arrives with a grace period shorter than the time left, the server uses that shorter
 * period. This applies even when the new request uses the configured default.
 *
 * ### Shutdown Signals
 * To start shutdown from outside the serving coroutine, pass a [GrpcServerShutdownSignal] to `serve` and call
 * [GrpcServerShutdownSignal.shutdown] on that signal.
 *
 * ```kotlin
 * val shutdownSignal = GrpcServerShutdownSignal()
 *
 * val serving = launch {
 *     GrpcServer.serve(shutdownSignal) {
 *         services {
 *             registerService<UserService> { UserServiceImpl() }
 *         }
 *     }
 * }
 *
 * shutdownSignal.shutdown(gracePeriod = 4.seconds)
 * serving.join()
 * ```
 */
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.API_DESIGN)
public class GrpcServerDefinition internal constructor(
    private val config: GrpcServerBaseConfiguration,
    private val serviceBuilder: RpcServiceRegistry<GrpcProtocol>.() -> Unit
) {
    /**
     * Starts the server in the current coroutine scope and calls [block] when the server is ready.
     * The server starts to shut down when the block completes, the scope is canceled, or [shutdownSignal] is triggered.
     * In each case, `serve` waits for the server to shut down before it returns.
     *
     * If the scope is canceled or the block completes, the server uses the configured `defaultGracePeriod`.
     * A later shutdown request can shorten the grace period if it specifies less time than remains.
     *
     * If startup fails, `serve` propagates the exception to the caller. If the block throws an exception, `serve`
     * propagates it after the server shuts down.
     *
     * @param shutdownSignal Use this signal to start shutdown from outside the serving coroutine. It can supply a
     * custom grace period.
     * @param block Receives a [RunningGrpcServer] once the server is ready. If shutdown starts while the block is
     * still running, `serve` cancels it and waits for it to finish before it shuts down the server.
     */
    public suspend fun serve(
        shutdownSignal: GrpcServerShutdownSignal? = null,
        block: suspend (RunningGrpcServer) -> Unit
    ) {
        serveGrpcServer(config, serviceBuilder, shutdownSignal, block)
    }
}

/**
 * A handle to the running server. Use it inside the block passed to [GrpcServerDefinition.serve].
 *
 * @property port The port the server listens on, or `-1` if it has no TCP port. The value is undefined after shutdown.
 */
@SubclassOptInRequired(InternalForSubclassingRpcApi::class)
public interface RunningGrpcServer {
    public val port: Int
}

/**
 * Collects the settings and services for a [GrpcServerDefinition]. Set options such as the port in
 * `configuration { }` and register the services in `services { }`.
 */
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.API_DESIGN)
@GrpcDsl
public class GrpcServerBuilder {
    internal var configuration: GrpcServerConfiguration = GrpcServerConfiguration()
    internal var serviceBuilder: RpcServiceRegistry<GrpcProtocol>.() -> Unit = { }

    /**
     * Configures the [GrpcServerConfiguration] of the server.
     * If it is called more than once, the settings of all calls are combined.
     */
    public fun configuration(configure: GrpcServerConfiguration.() -> Unit) {
        configuration.apply(configure)
    }

    /**
     * Registers the services of the server. A second call replaces the block of the first call.
     *
     * ```kt
     * GrpcServer.serve {
     *     services {
     *         registerService<MyService> { MyServiceImpl() }
     *         registerService<MyOtherService> { MyOtherServiceImpl() }
     *     }
     * }
     * ```
     */
    public fun services(block: (@GrpcDsl RpcServiceRegistry<GrpcProtocol>).() -> Unit) {
        serviceBuilder = block
    }
}
