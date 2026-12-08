/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.e2e

import com.google.protobuf.kotlinx.Empty
import io.grpc.testing.integration.SimpleRequest
import io.grpc.testing.integration.SimpleResponse
import io.grpc.testing.integration.TestService
import io.grpc.testing.integration.UnimplementedService
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.withContext
import kotlinx.rpc.grpc.GrpcStatusCode
import kotlinx.rpc.grpc.server.GrpcServer
import kotlinx.rpc.grpc.server.GrpcServerBuilder
import kotlinx.rpc.grpc.server.GrpcServerShutdownSignal
import kotlinx.rpc.grpc.server.testing.ScriptedTestService
import kotlinx.rpc.grpc.server.testing.ScriptedTestServiceBuilder
import kotlinx.rpc.grpc.server.testing.assertGrpcStatus
import kotlinx.rpc.grpc.server.testing.withServerClient
import kotlinx.rpc.grpc.server.testing.zeros
import kotlinx.rpc.registerService
import kotlinx.rpc.withService
import kotlin.coroutines.ContinuationInterceptor
import kotlin.coroutines.CoroutineContext
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNull
import kotlin.test.assertSame
import kotlin.test.assertTrue
import kotlin.time.Duration

class ServerDefinitionTest {
    @Test
    fun configurationBlocksCombineTheirSettings() {
        val builder = GrpcServerBuilder()
        builder.configuration { port = null }
        builder.configuration { defaultGracePeriod = Duration.ZERO }

        assertNull(builder.configuration.port)
        assertEquals(Duration.ZERO, builder.configuration.defaultGracePeriod)
    }

    @Test
    fun secondServicesBlockReplacesTheFirst() = runTest {
        GrpcServer {
            configuration { port = null }
            services { registerService<TestService> { unaryService(1) } }
            services {
                registerService<UnimplementedService> {
                    object : UnimplementedService {
                        override suspend fun unimplementedCall(message: Empty): Empty = message
                    }
                }
            }
        }.serve { server ->
            withServerClient(server.port) { client ->
                assertEquals(Empty {}, client.withService<UnimplementedService>().unimplementedCall(Empty {}))
                assertGrpcStatus(GrpcStatusCode.UNIMPLEMENTED) {
                    client.withService<TestService>().unaryCall(SimpleRequest {})
                }
            }
        }
    }

    @Test
    fun serverWithoutAServiceReturnsUnimplemented() = runTest {
        GrpcServer {
            configuration { port = null }
        }.serve { server ->
            withServerClient(server.port) { client ->
                assertGrpcStatus(GrpcStatusCode.UNIMPLEMENTED) {
                    client.withService<TestService>().unaryCall(SimpleRequest {})
                }
            }
        }
    }

    @Test
    fun lastRegistrationOfAServiceWins() = runTest {
        GrpcServer {
            configuration { port = null }
            services {
                registerService<TestService> { unaryService(1) }
                registerService<TestService> { unaryService(2) }
            }
        }.serve { server ->
            assertUnaryResponse(server.port, size = 2)
        }
    }

    @Test
    fun sequentialServesCreateOneServicePerStart() = runTest {
        var factoryCalls = 0
        val definition = GrpcServer {
            configuration { port = null }
            services { registerService<TestService> { unaryService(++factoryCalls) } }
        }
        assertEquals(0, factoryCalls)

        definition.serve { assertUnaryResponse(it.port, size = 1) }
        assertEquals(1, factoryCalls)
        definition.serve { assertUnaryResponse(it.port, size = 2) }
        assertEquals(2, factoryCalls)
    }

    @Test
    fun serveBlockAndRpcHandlerInheritCallerContext() = runTest {
        val dispatcher = Dispatchers.Default.limitedParallelism(1)
        val name = CoroutineName("gRPC server")
        val handlerContext = CompletableDeferred<CoroutineContext>()
        val definition = GrpcServer {
            configuration { port = null }
            services {
                registerService<TestService> {
                    ScriptedTestService(ScriptedTestServiceBuilder().apply {
                        unaryCall = {
                            handlerContext.complete(currentCoroutineContext())
                            SimpleResponse {}
                        }
                    })
                }
            }
        }

        withContext(dispatcher + name) {
            definition.serve { server ->
                val blockContext = currentCoroutineContext()
                assertSame(dispatcher, blockContext[ContinuationInterceptor])
                assertEquals(name, blockContext[CoroutineName])

                withServerClient(server.port) { client ->
                    client.withService<TestService>().unaryCall(SimpleRequest {})
                }
                val rpcContext = handlerContext.await()
                assertSame(dispatcher, rpcContext[ContinuationInterceptor])
                assertEquals(name, rpcContext[CoroutineName])
            }
        }
    }

    @Test
    fun concurrentServesUseSeparateEphemeralPortsAndShareASignal() = runTest {
        val definition = GrpcServer {
            configuration { port = null }
            services { registerService<TestService> { unaryService(1) } }
        }
        val signal = GrpcServerShutdownSignal()
        val ports = List(2) { CompletableDeferred<Int>() }
        val servers = ports.map { port ->
            async {
                definition.serve(signal) {
                    port.complete(it.port)
                    awaitCancellation()
                }
            }
        }

        try {
            val boundPorts = ports.map { it.await() }
            assertEquals(2, boundPorts.toSet().size)
            boundPorts.forEach {
                assertTrue(it in 1..65535)
                assertUnaryResponse(it, size = 1)
            }
        } finally {
            signal.shutdown(Duration.ZERO)
        }
        servers.forEach { it.await() }
    }

    @Test
    fun companionServePropagatesAServiceFactoryFailure() = runTest {
        val failure = assertFailsWith<FactoryFailure> {
            GrpcServer.serve {
                configuration { port = null }
                services { registerService<TestService> { throw FactoryFailure() } }
            }
        }
        assertEquals("Service factory failed", failure.message)
    }

    private suspend fun assertUnaryResponse(port: Int, size: Int) {
        withServerClient(port) { client ->
            val response = client.withService<TestService>().unaryCall(SimpleRequest {})
            assertEquals(zeros(size), response.payload)
        }
    }

    private fun unaryService(size: Int): TestService = ScriptedTestService(
        ScriptedTestServiceBuilder().apply {
            unaryCall = { SimpleResponse { payload = zeros(size) } }
        },
    )

    private class FactoryFailure : Exception("Service factory failed")
}
