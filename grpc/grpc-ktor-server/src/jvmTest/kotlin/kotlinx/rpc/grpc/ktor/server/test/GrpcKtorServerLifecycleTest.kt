/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.ktor.server.test

import io.grpc.ForwardingServerBuilder
import io.grpc.Server
import io.grpc.ServerBuilder
import io.grpc.ServerCredentials
import io.grpc.ServerProvider
import io.grpc.ServerRegistry
import io.grpc.netty.NettyServerBuilder
import io.ktor.server.config.MapApplicationConfig
import io.ktor.server.testing.TestApplication
import io.ktor.server.testing.runTestApplication
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.async
import kotlinx.coroutines.cancel
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import kotlinx.rpc.grpc.client.GrpcClient
import kotlinx.rpc.grpc.ktor.server.GrpcConfigKeys
import kotlinx.rpc.grpc.ktor.server.grpc
import kotlinx.rpc.grpc.server.GrpcServer
import kotlinx.rpc.registerService
import kotlinx.rpc.withService
import java.io.IOException
import java.util.concurrent.TimeUnit
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertTrue
import kotlin.test.fail
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds

class GrpcKtorServerLifecycleTest {
    @Test
    fun grpcReturnsAfterTheServerListens() = runTest {
        withServerProvider { provider ->
            runTestApplication {
                application {
                    grpc {
                        configuration { credentials = provider.credentials }
                        services { registerService<KtorTestService> { echoService() } }
                    }

                    assertTrue(provider.listeningPort.isCompleted)
                    withClient(provider.listeningPort.await()) { service ->
                        val request = Hello { message = "Hello" }
                        assertEquals(request, service.sayHello(request))
                    }
                }
                startApplication()
            }
        }
    }

    @Test
    fun configuredPortOverridesDeploymentPort() = portPrecedenceTest(
        configuredPort = 50053,
        deploymentPort = 50052,
        expectedPort = 50053,
    )

    @Test
    fun deploymentPortOverridesDefaultPort() = portPrecedenceTest(
        deploymentPort = 50052,
        expectedPort = 50052,
    )

    @Test
    fun bindFailureReachesTheCallerAndTheApplicationStaysActive() = runTest {
        GrpcServer { configuration { port = null } }.serve { occupied ->
            withApplication { app ->
                assertFailsWith<IOException> {
                    app.application.grpc { configuration { port = occupied.port } }
                }
                assertTrue(app.application.isActive)
            }
        }
    }

    @Test
    fun applicationCancellationBeforeLaunchBodyReachesTheCaller() = runTest {
        withApplication(applicationContext = StandardTestDispatcher(testScheduler)) { app ->
            val application = app.application
            val cancellation = CancellationException("Application cancelled before gRPC startup.")
            val startup = async(start = CoroutineStart.UNDISPATCHED) {
                assertFailsWith<CancellationException> {
                    application.grpc { fail("The gRPC builder ran.") }
                }
            }

            application.cancel(cancellation)

            assertEquals(cancellation.message, withTimeout(1.seconds) { startup.await() }.message)
        }
    }

    @Test
    fun cancellingTheReturnedJobAllowsAnActiveCallToFinish() = gracefulShutdownTest(stopApplication = false)

    @Test
    fun stoppingTheApplicationAllowsAnActiveCallToFinish() = gracefulShutdownTest(stopApplication = true)

    private fun gracefulShutdownTest(stopApplication: Boolean) = runTest {
        withServerProvider { provider ->
            withApplication { app ->
                val handlerEntered = CompletableDeferred<Unit>()
                val releaseHandler = CompletableDeferred<Unit>()
                val serverJob = app.application.grpc {
                    configuration {
                        credentials = provider.credentials
                        defaultGracePeriod = Duration.INFINITE
                    }
                    services {
                        registerService<KtorTestService> {
                            echoService {
                                handlerEntered.complete(Unit)
                                releaseHandler.await()
                            }
                        }
                    }
                }
                withClient(provider.listeningPort.await()) { service ->
                    coroutineScope {
                        val request = Hello { message = "In flight" }
                        val response = async { service.sayHello(request) }
                        try {
                            handlerEntered.await()
                            val stop = launch {
                                if (stopApplication) {
                                    app.stop()
                                } else {
                                    serverJob.cancel()
                                }
                            }
                            provider.shutdownStarted.await()
                            assertFalse(serverJob.isCompleted)

                            releaseHandler.complete(Unit)
                            assertEquals(request, response.await())
                            serverJob.join()
                            stop.join()
                        } finally {
                            releaseHandler.complete(Unit)
                        }
                    }
                }
            }
        }
    }

    private fun portPrecedenceTest(expectedPort: Int, deploymentPort: Int, configuredPort: Int? = null) = runTest {
        withServerProvider { provider ->
            withApplication(deploymentPort) { app ->
                app.application.grpc {
                    configuration {
                        credentials = provider.credentials
                        configuredPort?.let { port = it }
                    }
                }
                assertEquals(expectedPort, provider.requestedPort.await())
            }
        }
    }

    private suspend fun withApplication(
        deploymentPort: Int? = null,
        applicationContext: CoroutineContext = EmptyCoroutineContext,
        test: suspend (TestApplication) -> Unit,
    ) {
        val app = TestApplication {
            serverConfig { parentCoroutineContext += applicationContext }
            environment {
                config = MapApplicationConfig().apply {
                    deploymentPort?.let { put(GrpcConfigKeys.grpcHostPortPath, it.toString()) }
                }
            }
        }
        try {
            app.start()
            test(app)
        } finally {
            withContext(NonCancellable) { app.stop() }
        }
    }

    private suspend fun withClient(port: Int, test: suspend (KtorTestService) -> Unit) {
        val client = GrpcClient("127.0.0.1", port) { credentials = plaintext() }
        try {
            test(client.withService<KtorTestService>())
        } finally {
            withContext(NonCancellable) {
                client.shutdownNow()
                client.awaitTermination(15.seconds)
            }
        }
    }

    private fun echoService(beforeResponse: suspend () -> Unit = {}): KtorTestService = object : KtorTestService {
        override suspend fun sayHello(message: Hello): Hello {
            beforeResponse()
            return message
        }
    }

    private suspend fun withServerProvider(test: suspend (TestServerProvider) -> Unit) {
        val registry = ServerRegistry.getDefaultRegistry()
        val provider = TestServerProvider()
        registry.register(provider)
        try {
            test(provider)
        } finally {
            registry.deregister(provider)
        }
    }

    private class TestServerProvider : ServerProvider() {
        val credentials = object : ServerCredentials() {}
        val requestedPort = CompletableDeferred<Int>()
        val listeningPort = CompletableDeferred<Int>()
        val shutdownStarted = CompletableDeferred<Unit>()

        override fun isAvailable(): Boolean = true
        override fun priority(): Int = 1
        override fun builderForPort(port: Int): ServerBuilder<*> = NettyServerBuilder.forPort(port)

        override fun newServerBuilderForPort(port: Int, creds: ServerCredentials): NewServerBuilderResult {
            if (creds !== credentials) {
                return NewServerBuilderResult.error("Unsupported test credentials")
            }
            requestedPort.complete(port)
            return NewServerBuilderResult.serverBuilder(TestServerBuilder())
        }

        private inner class TestServerBuilder : ForwardingServerBuilder<TestServerBuilder>() {
            private val delegate = NettyServerBuilder.forPort(0)

            override fun delegate(): ServerBuilder<*> = delegate

            override fun build(): Server {
                val server = delegate.build()
                return object : Server() {
                    override fun getPort(): Int = server.port
                    override fun isShutdown(): Boolean = server.isShutdown
                    override fun isTerminated(): Boolean = server.isTerminated
                    override fun awaitTermination() = server.awaitTermination()
                    override fun awaitTermination(timeout: Long, unit: TimeUnit): Boolean =
                        server.awaitTermination(timeout, unit)

                    override fun start(): Server = apply {
                        server.start()
                        listeningPort.complete(server.port)
                    }

                    override fun shutdown(): Server = apply {
                        server.shutdown()
                        shutdownStarted.complete(Unit)
                    }

                    override fun shutdownNow(): Server = apply { server.shutdownNow() }
                }
            }
        }
    }
}
