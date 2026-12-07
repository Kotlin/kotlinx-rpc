/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server

import kotlinx.coroutines.awaitCancellation
import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyWithoutEqualsHashCodeOrToString
import kotlinx.rpc.RpcServer
import kotlinx.rpc.grpc.annotations.GrpcDsl
import kotlinx.rpc.grpc.server.internal.serveGrpcServer
import kotlinx.rpc.internal.utils.InternalForSubclassingRpcApi

/**
 * A gRPC server definition to start a new gRPC server in a coroutine scoped manner.
 *
 * ```kotlin
 * val serverDef = GrpcServer {
 *     configuration {
 *         port = 5051
 *         defaultGracePeriod = 30.seconds
 *     }
 *     services {
 *         registerService<UserService> { UserServiceImpl() }
 *     }
 * }
 *
 * serverDef.serve { server ->
 *     println("Server running on port ${server.port}")
 *     awaitCancellation()
 * }
 * ```
 *
 * The companion object `GrpcServer.server { }` function, provides a convenience function to serve a gRPC server in the current scope and awaiting the
 * scope cancellation.
 * ```koltin
 * // Starts a gRPC server and awaits scope cancellation
 * GrpcServer.serve {
 *     configuration {
 *         port = 5051
 *         defaultGracePeriod = 30.seconds
 *     }
 *     services {
 *         registerService<UserService> { UserServiceImpl() }
 *     }
 * }
 * ```
 *
 * ## Shutdown Behavior
 *
 * A gRPC server shuts down in the following cases:
 * - Its coroutine scope is getting canceled
 * - The `serve { server -> }` function block completes
 * - A registered [GrpcServerShutdownSignal] triggers
 *
 * If one of the above events occurs, the gRPC server initializes shutdown after which
 * the `serve { }` function returns. Scope cancellation and `serve` block completion uses the
 * default grace period, configured in the `configuration { }` block.
 * A shutdown signal may provide a custom grace period.
 * The grace period defines the time the server waits for all active RPCs to complete before shutting down.
 * After the grace period expires, all ongoing RPCs are canceled.
 *
 * A shutdown can be triggered multiple times. If a new shutdown trigger defines a grace period that is
 * shorter than the remaining grace period of the ongoing shutdown, the new grace period is used.
 * E.g. `shutdown(10.sec) -> delay(2.sec) -> shutdown(0.sec)` will effectively result in a grace period of 2 seconds.
 * This is also the case for default grace period, i.e. if a trigger with the default grace period is shorter
 * than the remaining one of the ongoing shutdown, it will use the default grace period.
 *
 * ### Shutdown Signals
 * [GrpcServerShutdownSignal]s allow to trigger the server shutdown from outside the coroutine scope and
 * takes a grace period as argument to overwrite the default one.
 *
 * ```kotlin
 * val shutdownSignal = GrpcServerShutdownSignal()
 * launch {
 *     // After 1 minute, it triggers a server shutdown with a 4 seconds grace period.
 *     delay(1.minutes)
 *     shutdownSignal.shutdown(gracePeriod = 4.seconds)
 * }
 * GrpcServerDefinition.serve(shutdownSignal) {
 *     services {
 *         registerService<UserService> { UserServiceImpl() }
 *     }
 * }
 * ```
 */
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.API_DESIGN)
public class GrpcServerDefinition internal constructor(
    private val config: GrpcServerBaseConfiguration,
    private val serviceBuilder: RpcServer.() -> Unit
) {

    /**
     * Constructs a gRPC server definition which can be used to start a new gRPC server in a coroutine scoped manner.
     *
     * ```kotlin
     * val serverDef = GrpcServer {
     *     configuration {
     *         port = 5051
     *         defaultGracePeriod = 30.seconds
     *     }
     *     services {
     *         registerService<UserService> { UserServiceImpl() }
     *     }
     * }
     *
     * serverDef.serve { server ->
     *     println("Server running on port ${server.port}")
     *     awaitCancellation()
     * }
     * ```
     *
     * @param builder The builder lambda to define the gRPC server configuration and services,
     * such as port, credentials, interceptors and marshallers.
     */
    public constructor(builder: GrpcServerBuilder.() -> Unit)
        : this(GrpcServerBuilder().apply(builder))

    private constructor(builder: GrpcServerBuilder): this(
        config =builder.configuration ?: GrpcServerConfiguration(),
        serviceBuilder = builder.serviceBuilder
    )

    /**
     * Runs a gRPC server, based on the [GrpcServerDefinition] definition, until [block] completes,
     * the coroutine scope gets canceled, or the [shutdownSignal] is triggered.
     *
     * The function only completes after the server has been shut down.
     *
     * Cancellation and [block] completion will trigger a shutdown with the `defaultGracePeriod`
     * defined in the [GrpcServerDefinition]. If multiple shutdown triggers occur, with the more recent one
     * being shorter than the previous, the shorter grace period will be used.
     * E.g. `shutdown(10.sec) -> delay(2.sec) -> shutdown(0.sec)` will effectively result
     * in a grace period of 2 seconds.
     *
     * @param shutdownSignal Allows to trigger a server shutdown with custom grace period.
     * @param block The block to execute when the server is running. It provides a [RunningGrpcServer] instance that
     * exposes API on a running server, such as the port. The server will only shut down after this block completes.
     * When a shutdown is triggered, the block will be canceled and awaited before continuing with the actual shutdown.
     */
    public suspend fun serve(
        shutdownSignal: GrpcServerShutdownSignal? = null,
        block: suspend (RunningGrpcServer) -> Unit
    ) {
        serveGrpcServer(config, serviceBuilder, shutdownSignal, block)
    }

    public companion object {
        /**
         * Runs a gRPC server and waits for the coroutine scope to be canceled or the [shutdownSignal] to be triggered.
         *
         * @param shutdownSignal Allows to trigger a server shutdown with custom grace period.
         * @param builder The block to build the server definition with configuration like port, credentials,
         * interceptors and service registration.
         */
        public suspend fun serve(
            shutdownSignal: GrpcServerShutdownSignal? = null,
            builder: GrpcServerBuilder.() -> Unit
        ) {
            val grpcServer = GrpcServerDefinition(builder)
            grpcServer.serve(shutdownSignal) {
                awaitCancellation()
            }
        }
    }
}

/**
 * Represents a running gRPC server.
 *
 * @property port The port number the server is listening on.
 *      This can return `-1` if there is no actual port or the result otherwise doesn't make sense.
 */
@SubclassOptInRequired(InternalForSubclassingRpcApi::class)
public interface RunningGrpcServer {
    public val port: Int
}

/**
 * The builder DSL of a [GrpcServerDefinition] definition.
 *
 * Contains the [configuration] DSL to set the [GrpcServerConfiguration] and the [services]
 * block for service registration.
 */
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.API_DESIGN)
@GrpcDsl
public class GrpcServerBuilder {
    internal var configuration: GrpcServerConfiguration? = null
    internal var serviceBuilder: RpcServer.() -> Unit = { }

    /**
     * Allows to set the [GrpcServerConfiguration] of the server.
     */
    public fun configuration(configure: GrpcServerConfiguration.() -> Unit) {
        configuration = GrpcServerConfiguration().apply(configure)
    }

    /**
     * Registers the services of the server. A second call replaces the block of the first call.
     *
     * ```kt
     * GrpcServer {
     *     services {
     *         registerService<MyService> { MyServiceImpl() }
     *         registerService<MyOtherService> { MyOtherServiceImpl() }
     *     }
     * }
     * ```
     */
    public fun services(block: RpcServer.() -> Unit) {
        serviceBuilder = block
    }
}
