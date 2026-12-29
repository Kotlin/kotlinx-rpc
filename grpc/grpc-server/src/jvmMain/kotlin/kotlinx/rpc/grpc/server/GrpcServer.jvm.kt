/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server

import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyWithoutEqualsHashCodeOrToString
import kotlinx.rpc.RpcServiceRegistry
import kotlinx.rpc.grpc.GrpcProtocol
import kotlinx.rpc.grpc.GrpcUnsupportedSettingException
import kotlinx.rpc.grpc.annotations.GrpcDsl
import kotlinx.rpc.grpc.internal.internalError
import kotlinx.rpc.grpc.server.internal.JvmPlatformServer
import kotlinx.rpc.grpc.server.internal.RunningGrpcServerImpl
import java.net.SocketAddress

/**
 * Builds a [GrpcServerDefinition] that uses a grpc-java server builder. Use this overload for an in-process server,
 * a Unix domain socket, a custom transport, or a setting outside [GrpcServerConfiguration]. Each call to
 * [GrpcServerDefinition.serve] invokes [builderFactory] to get a new builder.
 *
 * ```kotlin
 * val definition = GrpcServer(builderFactory = { InProcessServerBuilder.forName("my-server") }) {
 *     services {
 *         registerService<MyService> { MyServiceImpl() }
 *     }
 * }
 *
 * definition.serve { server ->
 *     println("Server listening on ${server.listenAddresses}")
 *     awaitCancellation()
 * }
 * ```
 *
 * The server uses the values from [GrpcServerJvmBuilder.configuration] and falls back to the builder's values
 * for omitted settings. Keepalive, services, and interceptors have additional rules.
 *
 * - A call to [GrpcServerBuilderConfiguration.keepAlive] replaces the builder's
 *   [keepalive time][GrpcServerBuilderConfiguration.KeepAlive.time] and
 *   [keepalive timeout][GrpcServerBuilderConfiguration.KeepAlive.timeout].
 *   Omitted values take their defaults from [GrpcServerBaseConfiguration.KeepAlive].
 * - The server includes services from both the builder and [GrpcServerJvmBuilder.services]. If two services have
 *   the same name, the registration from [GrpcServerJvmBuilder.services] takes precedence.
 * - The interceptors on the builder run first, nearer to the network. For services registered through
 *   [GrpcServerJvmBuilder.services], the interceptors from [GrpcServerBuilderConfiguration.intercept] run next.
 * - Set credentials directly on the grpc-java builder.
 *
 * The caller must shut down any executor or event loop group supplied to the builder.
 *
 * If the builder rejects a setting from [GrpcServerJvmBuilder.configuration] with [UnsupportedOperationException],
 * [GrpcServerDefinition.serve] throws [GrpcUnsupportedSettingException].
 *
 * @param builderFactory Supply a factory that creates a new grpc-java server builder each time it runs.
 */
public fun GrpcServer(
    builderFactory: () -> io.grpc.ServerBuilder<*>,
    define: GrpcServerJvmBuilder.() -> Unit,
): GrpcServerDefinition {
    val grpcServerBuilder = GrpcServerJvmBuilder(builderFactory).apply(define)
    return GrpcServerDefinition(grpcServerBuilder.configuration, grpcServerBuilder.serviceBuilder)
}

/**
 * Settings that override the values on a grpc-java `ServerBuilder`. The server uses the builder's value for
 * settings omitted from the configuration block. Set credentials directly on the grpc-java builder.
 */
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.API_DESIGN)
public class GrpcServerBuilderConfiguration internal constructor(
    internal val jvmBuilderFactory: () -> io.grpc.ServerBuilder<*>
) : GrpcServerBaseConfiguration()

/**
 * Collects the settings and services for a [GrpcServerDefinition] that uses a grpc-java `ServerBuilder`.
 * Set options on the builder in `configuration { }` and register the services in `services { }`.
 *
 * @param builderFactory Supply a factory that creates a new grpc-java server builder each time it runs.
 */
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.API_DESIGN)
@GrpcDsl
public class GrpcServerJvmBuilder(
    builderFactory: () -> io.grpc.ServerBuilder<*>
) {
    internal val configuration: GrpcServerBuilderConfiguration = GrpcServerBuilderConfiguration(builderFactory)
    internal var serviceBuilder: RpcServiceRegistry<GrpcProtocol>.() -> Unit = { }

    /**
     * Configures the [GrpcServerBuilderConfiguration] of the server.
     * If it is called more than once, the settings of all calls are combined.
     */
    public fun configuration(configure: GrpcServerBuilderConfiguration.() -> Unit) {
        configuration.apply(configure)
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
    public fun services(block: (@GrpcDsl RpcServiceRegistry<GrpcProtocol>).() -> Unit) {
        serviceBuilder = block
    }
}

/**
 * The addresses that the server listens on.
 *
 * Use this property for a server without a TCP port, where [RunningGrpcServer.port] returns `-1`.
 * The type of address depends on the transport. A TCP address is a [java.net.InetSocketAddress].
 *
 * The list is empty after the server terminates, and for a grpc-java server that doesn't report its addresses.
 */
public val RunningGrpcServer.listenAddresses: List<SocketAddress>
    get() {
        val platformServer = (this as? RunningGrpcServerImpl)?.platformServer as? JvmPlatformServer
            ?: internalError("Unknown RunningGrpcServer implementation: ${this::class}")

        return try {
            platformServer.server.listenSockets
        } catch (_: IllegalStateException) {
            // grpc-java has no other way to check that the server is started and not terminated.
            emptyList()
        } catch (_: UnsupportedOperationException) {
            // `io.grpc.Server.getListenSockets` throws this exception unless the server class overrides it.
            emptyList()
        }
    }
