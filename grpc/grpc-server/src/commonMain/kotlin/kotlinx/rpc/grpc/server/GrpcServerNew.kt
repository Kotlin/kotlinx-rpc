/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server

import kotlinx.coroutines.awaitCancellation
import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyWithoutEqualsHashCodeOrToString
import kotlinx.rpc.RpcServer
import kotlinx.rpc.grpc.server.internal.serveGrpcServer
import kotlinx.rpc.internal.utils.InternalForSubclassingRpcApi

@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.API_DESIGN)
public class GrpcServerBuilder {
    internal var configuration: GrpcServerConfiguration? = null
    internal var serviceBuilder: RpcServer.() -> Unit = { }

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

@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.API_DESIGN)
public class GrpcServerNew private constructor(
    private val builder: GrpcServerBuilder
) {

    public constructor(builder: GrpcServerBuilder.() -> Unit)
        : this(GrpcServerBuilder().apply(builder))

    public suspend fun serve(
        shutdownSignal: GrpcServerShutdownSignal = GrpcServerShutdownSignal(),
        block: suspend (RunningGrpcServer) -> Unit
    ) {
        serveGrpcServer(builder, shutdownSignal, block)
    }

    public companion object {
        public suspend fun serve(
            shutdownSignal: GrpcServerShutdownSignal = GrpcServerShutdownSignal(),
            configure: GrpcServerBuilder.() -> Unit
        ) {
            val grpcServer = GrpcServerNew(configure)
            grpcServer.serve(shutdownSignal) {
                awaitCancellation()
            }
        }
    }
}

@SubclassOptInRequired(InternalForSubclassingRpcApi::class)
public interface RunningGrpcServer {
    public val port: Int
}
