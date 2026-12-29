/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.test.integration

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.rpc.RpcServiceRegistry
import kotlinx.rpc.grpc.GrpcProtocol
import kotlinx.rpc.grpc.client.GrpcClientCallScope
import kotlinx.rpc.grpc.client.GrpcClientInterceptor
import kotlinx.rpc.grpc.client.GrpcClient
import kotlinx.rpc.grpc.client.GrpcClientConfiguration
import kotlinx.rpc.grpc.client.GrpcClientCredentials
import kotlinx.rpc.grpc.server.GrpcServer
import kotlinx.rpc.grpc.server.GrpcServerConfiguration
import kotlinx.rpc.grpc.server.GrpcDefaultServerCredentials
import kotlinx.rpc.grpc.server.GrpcServerCallScope
import kotlinx.rpc.grpc.server.GrpcServerCredentials
import kotlinx.rpc.grpc.server.GrpcServerInterceptor
import kotlinx.rpc.grpc.test.useForTest
import kotlin.time.Duration

abstract class GrpcTestBase {
    private val serverMutex = Mutex()

    abstract fun RpcServiceRegistry<GrpcProtocol>.registerServices()

    fun runGrpcTest(
        serverCreds: GrpcServerCredentials = GrpcDefaultServerCredentials,
        clientCreds: GrpcClientCredentials? = null,
        overrideAuthority: String? = null,
        clientInterceptors: List<GrpcClientInterceptor> = emptyList(),
        serverInterceptors: List<GrpcServerInterceptor> = emptyList(),
        clientConfiguration: GrpcClientConfiguration.() -> Unit = {},
        serverConfiguration: GrpcServerConfiguration.() -> Unit = {},
        test: suspend (GrpcClient) -> Unit,
    ) = runBlocking {
        serverMutex.withLock {
            val grpcServer = GrpcServer {
                configuration {
                    port = 0
                    credentials = serverCreds
                    defaultGracePeriod = Duration.ZERO
                    serverInterceptors.forEach { intercept(it) }
                    serverConfiguration()
                }
                services { registerServices() }
            }

            grpcServer.serve { server ->
                GrpcClient("localhost", server.port) {
                    credentials = clientCreds ?: plaintext()
                    if (overrideAuthority != null) {
                        this.overrideAuthority = overrideAuthority
                    }
                    clientInterceptors.forEach { intercept(it) }
                    clientConfiguration()
                }.useForTest(test)
            }
        }
    }

    internal fun serverInterceptor(
        block: GrpcServerCallScope<Any, Any>.(Flow<Any>) -> Flow<Any>,
    ): List<GrpcServerInterceptor> {
        return listOf(object : GrpcServerInterceptor {
            @Suppress("UNCHECKED_CAST")
            override fun <Req, Resp> GrpcServerCallScope<Req, Resp>.intercept(
                request: Flow<Req>,
            ): Flow<Resp> {
                with(this as GrpcServerCallScope<Any, Any>) {
                    return block(request as Flow<Any>) as Flow<Resp>
                }
            }
        })
    }

    internal fun clientInterceptor(
        block: GrpcClientCallScope<Any, Any>.(Flow<Any>) -> Flow<Any>,
    ): List<GrpcClientInterceptor> {
        return listOf(object : GrpcClientInterceptor {
            @Suppress("UNCHECKED_CAST")
            override fun <Req, Resp> GrpcClientCallScope<Req, Resp>.intercept(
                request: Flow<Req>,
            ): Flow<Resp> {
                with(this as GrpcClientCallScope<Any, Any>) {
                    return block(request as Flow<Any>) as Flow<Resp>
                }
            }
        })
    }
}
