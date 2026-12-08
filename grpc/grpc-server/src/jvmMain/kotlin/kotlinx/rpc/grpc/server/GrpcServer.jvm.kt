/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server

import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyWithoutEqualsHashCodeOrToString
import kotlinx.rpc.RpcServer
import kotlinx.rpc.grpc.GrpcUnsupportedSettingException
import kotlinx.rpc.grpc.annotations.GrpcDsl
import kotlinx.rpc.grpc.internal.internalError
import kotlinx.rpc.grpc.server.internal.JvmPlatformServer
import kotlinx.rpc.grpc.server.internal.RunningGrpcServerImpl
import java.net.SocketAddress

/**
 * Creates a [GrpcServer] definition from a grpc-java server builder factory.
 *
 * Use this function for an in-process server, a Unix domain socket, a custom transport,
 * or a grpc-java setting that [GrpcServerConfiguration] doesn't have.
 *
 * ```kotlin
 * val serverDef: GrpcServer = GrpcServer(builderFactory = { InProcessServerBuilder.forName("my-server") }) {
 *     services {
 *         registerService<MyService> { MyServiceImpl() }
 *     }
 * }
 *
 * serverDef.serve { server ->
 *     println("Server listening on ${server.listenAddresses}")
 *     awaitCancellation()
 * }
 * ```
 *
 * A setting from [GrpcServerJvmBuilder.configuration] replaces the value of the builder.
 * Settings omitted from [GrpcServerJvmBuilder.configuration] use the values from the builder.
 *
 * - [GrpcServerBuilderConfiguration.keepAlive]:
 *   replaces the [GrpcServerBuilderConfiguration.KeepAlive.time]
 *   and the [GrpcServerBuilderConfiguration.KeepAlive.timeout] of the builder.
 *   A value that the block doesn't set has the default of [GrpcServerBaseConfiguration.KeepAlive].
 * - [GrpcServerJvmBuilder.services]: the server also has the services of the builder.
 *   A service from [GrpcServerJvmBuilder.services] replaces a service of the builder that has the same name.
 * - [GrpcServerBuilderConfiguration.intercept]: each call runs the interceptors of the builder,
 *   then these interceptors. The interceptors of the builder run nearer to the network.
 *   A call to a service of the builder doesn't run these interceptors.
 * - Credentials: [GrpcServerJvmBuilder.configuration] has none. Set them on the builder.
 *
 * Run the server via the [GrpcServer.serve] function.
 * The server doesn't shut down an executor or an event loop group that the caller gave to the builder.
 *
 * If the builder rejects a setting from [GrpcServerJvmBuilder.configuration] with [UnsupportedOperationException],
 * [GrpcServer.serve] throws [GrpcUnsupportedSettingException].
 *
 * @param builderFactory A function that returns a new grpc-java server builder for each call to [GrpcServer.serve].
 */
public fun GrpcServer(
    builderFactory: () -> io.grpc.ServerBuilder<*>,
    define: GrpcServerJvmBuilder.() -> Unit = {},
): GrpcServer {
    val grpcServerBuilder = GrpcServerJvmBuilder(builderFactory).apply(define)
    return GrpcServer(grpcServerBuilder.configuration, grpcServerBuilder.serviceBuilder)
}

/**
 * The configuration of a [GrpcServer] on a grpc-java `ServerBuilder`.
 *
 * A setting that the configuration block doesn't set has the value of the builder, not the documented default.
 * Set the credentials on the builder. This configuration has none.
 */
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.API_DESIGN)
public class GrpcServerBuilderConfiguration internal constructor(
    internal val jvmBuilderFactory: () -> io.grpc.ServerBuilder<*>
) : GrpcServerBaseConfiguration()

/**
 * The builder DSL of a [GrpcServer] definition on a grpc-java `ServerBuilder`.
 *
 * The [configuration] allows to set [GrpcServerBuilderConfiguration].
 * To register services use the [services] DSL.
 *
 * @param builderFactory A function that returns a new grpc-java server builder each time it runs.
 */
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.API_DESIGN)
@GrpcDsl
public class GrpcServerJvmBuilder(
    builderFactory: () -> io.grpc.ServerBuilder<*>
) {
    internal val configuration: GrpcServerBuilderConfiguration = GrpcServerBuilderConfiguration(builderFactory)
    internal var serviceBuilder: RpcServer.() -> Unit = { }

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
    public fun services(block: RpcServer.() -> Unit) {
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
