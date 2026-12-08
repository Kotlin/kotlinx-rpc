/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.e2e

import io.grpc.ForwardingServerBuilder
import io.grpc.Server
import io.grpc.ServerBuilder
import io.grpc.netty.NettyServerBuilder
import io.grpc.testing.integration.SimpleRequest
import io.grpc.testing.integration.SimpleResponse
import io.grpc.testing.integration.TestService
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.withContext
import kotlinx.rpc.grpc.GrpcStatusCode
import kotlinx.rpc.grpc.GrpcStatusException
import kotlinx.rpc.grpc.server.GrpcServer
import kotlinx.rpc.grpc.server.GrpcServerShutdownSignal
import kotlinx.rpc.grpc.server.testing.ScriptedTestService
import kotlinx.rpc.grpc.server.testing.ScriptedTestServiceBuilder
import kotlinx.rpc.grpc.server.testing.ServerCallObserver
import kotlinx.rpc.grpc.server.testing.TestServiceMethods
import kotlinx.rpc.grpc.server.testing.withServerClient
import kotlinx.rpc.grpc.statusCode
import kotlinx.rpc.registerService
import kotlinx.rpc.withService
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicInteger
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertTrue
import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds

class ServerServeLifecycleTest {
    @Test
    fun preTriggeredSignalStillStartsAndTerminatesTheServer() = runTest {
        val signal = GrpcServerShutdownSignal().apply { shutdown(Duration.ZERO) }
        val builder = ObservedServerBuilder()

        GrpcServer(builderFactory = { builder }) { }.serve(signal) { awaitCancellation() }

        assertTrue(builder.server.started.isCompleted)
        assertTrue(builder.server.terminated.isCompleted)
    }

    @Test
    fun blockReturnLetsAnActiveCallFinish() = runTest {
        val returnFromBlock = CompletableDeferred<Unit>()
        withHeldCall(serveBlock = { returnFromBlock.await() }) {
            returnFromBlock.complete(Unit)

            finishCallDuringGrace()
            serveResult.await().getOrThrow()
            assertTrue(server.terminated.isCompleted)
        }
    }

    @Test
    fun expiryOfDefaultGraceAfterBlockReturnCancelsAnActiveCall() = runTest {
        val returnFromBlock = CompletableDeferred<Unit>()
        withHeldCall(defaultGrace = 1.milliseconds, serveBlock = { returnFromBlock.await() }) {
            returnFromBlock.complete(Unit)

            server.forcefulShutdown.await()
            serveResult.await().getOrThrow()
            val close = observer.awaitCall(TestServiceMethods.UNARY_CALL).awaitClose()
            assertEquals(GrpcStatusCode.CANCELLED, close.status.statusCode)
            val failure = assertIs<GrpcStatusException>(response.await().exceptionOrNull())
            assertEquals(GrpcStatusCode.CANCELLED, failure.status.statusCode)
            assertTrue(server.terminated.isCompleted)
        }
    }

    @Test
    fun blockFailureLetsAnActiveCallFinishBeforeItPropagates() = runTest {
        val throwFromBlock = CompletableDeferred<Unit>()
        withHeldCall(serveBlock = {
            throwFromBlock.await()
            throw BlockFailure()
        }) {
            throwFromBlock.complete(Unit)

            finishCallDuringGrace()
            val failure = assertIs<BlockFailure>(serveResult.await().exceptionOrNull())
            assertEquals("Serve block failed", failure.message)
            assertTrue(server.terminated.isCompleted)
        }
    }

    @Test
    fun callerCancellationLetsAnActiveCallFinishBeforeCancelAndJoinReturns() = runTest {
        val blockCancellation = CompletableDeferred<CancellationException>()
        withHeldCall(serveBlock = { captureCancellation(blockCancellation) }) {
            coroutineScope {
                val cancelled = async(start = CoroutineStart.UNDISPATCHED) {
                    serving.cancelAndJoin()
                    server.terminated.isCompleted
                }

                assertServerShutdownCancellation(blockCancellation.await())
                finishCallDuringGrace()
                assertTrue(cancelled.await())
            }
            assertIs<CancellationException>(serveResult.await().exceptionOrNull())
        }
    }

    @Test
    fun callerCancellationDuringGraceStillWaitsForTheActiveCall() = runTest {
        withHeldCall {
            signal.shutdown()
            server.gracefulShutdown.await()

            serving.cancel()
            finishCallDuringGrace()

            assertIs<CancellationException>(serveResult.await().exceptionOrNull())
            assertTrue(server.terminated.isCompleted)
        }
    }

    @Test
    fun explicitInfiniteGraceOverridesAZeroDefault() = runTest {
        withHeldCall(defaultGrace = Duration.ZERO) {
            signal.shutdown(Duration.INFINITE)

            finishCallDuringGrace()
            serveResult.await().getOrThrow()
            assertFalse(server.forcefulShutdown.isCompleted)
        }
    }

    @Test
    fun zeroSignalGraceEndsInfiniteDefaultGrace() = shortenInfiniteGraceTest(firstGrace = null)

    @Test
    fun zeroSignalGraceEndsExplicitInfiniteGrace() = shortenInfiniteGraceTest(firstGrace = Duration.INFINITE)

    private fun shortenInfiniteGraceTest(firstGrace: Duration?) = runTest {
        withHeldCall {
            signal.shutdown(firstGrace)
            server.gracefulShutdown.await()
            assertFalse(response.isCompleted)

            signal.shutdown(Duration.ZERO)
            server.forcefulShutdown.await()

            serveResult.await().getOrThrow()
            assertTrue(server.terminated.isCompleted)
        }
    }

    @Test
    fun concurrentShutdownTriggersShutDownTheServerOnce() = runTest {
        val trigger = CompletableDeferred<Unit>()
        withHeldCall(serveBlock = { trigger.await() }) {
            coroutineScope {
                val signalTrigger = launch(Dispatchers.Default) {
                    trigger.await()
                    signal.shutdown(Duration.ZERO)
                }
                val cancelTrigger = launch(Dispatchers.Default) {
                    trigger.await()
                    serving.cancel()
                }
                trigger.complete(Unit)
                joinAll(signalTrigger, cancelTrigger, serving)
            }
            server.forcefulShutdown.await()
            assertEquals(1, server.gracefulShutdownCalls.get())
            assertTrue(server.terminated.isCompleted)
        }
    }

    @Test
    fun platformShutdownFailurePropagatesFromServe() = runTest {
        val builder = ObservedServerBuilder(shutdownError = PlatformFailure("Shutdown failed"))

        val failure = assertFailsWith<PlatformFailure> { GrpcServer(builderFactory = { builder }) { }.serve {} }
        assertEquals("Shutdown failed", failure.message)
    }

    @Test
    fun platformAwaitTerminationFailurePropagatesFromServe() = runTest {
        val builder = ObservedServerBuilder(terminationError = PlatformFailure("Await termination failed"))

        val failure = assertFailsWith<PlatformFailure> { GrpcServer(builderFactory = { builder }) { }.serve {} }
        assertEquals("Await termination failed", failure.message)
    }

    @Test
    fun serveWaitsForNonCancellableHandlerCleanupAfterForcefulShutdown() = runTest {
        val releaseCleanup = CompletableDeferred<Unit>()
        withHeldCall(releaseCleanup = releaseCleanup) {
            signal.shutdown(Duration.ZERO)
            server.forcefulShutdown.await()
            cleaningUp.await()
            server.terminated.await()
            assertFalse(serving.isCompleted)

            releaseCleanup.complete(Unit)
            serveResult.await().getOrThrow()
        }
    }

    private suspend fun captureCancellation(result: CompletableDeferred<CancellationException>) {
        try {
            awaitCancellation()
        } catch (failure: CancellationException) {
            result.complete(failure)
            throw failure
        }
    }

    private suspend fun HeldCall.finishCallDuringGrace() {
        server.gracefulShutdown.await()
        assertFalse(serving.isCompleted)
        assertFalse(response.isCompleted)

        releaseResponse.complete(Unit)
        assertEquals(SimpleResponse {}, response.await().getOrThrow())
    }

    private suspend fun withHeldCall(
        defaultGrace: Duration = Duration.INFINITE,
        serveBlock: suspend () -> Unit = { awaitCancellation() },
        releaseCleanup: CompletableDeferred<Unit>? = null,
        test: suspend HeldCall.() -> Unit,
    ) = coroutineScope {
        val enteredHandler = CompletableDeferred<Unit>()
        val releaseResponse = CompletableDeferred<Unit>()
        val cleaningUp = CompletableDeferred<Unit>()
        val handlerFinished = CompletableDeferred<Unit>()
        val port = CompletableDeferred<Int>()
        val serveResult = CompletableDeferred<Result<Unit>>()
        val signal = GrpcServerShutdownSignal()
        val builder = ObservedServerBuilder()
        val observer = ServerCallObserver()
        val definition = GrpcServer(builderFactory = { builder }) {
            configuration {
                defaultGracePeriod = defaultGrace
                intercept(observer)
            }
            services {
                registerService<TestService> {
                    ScriptedTestService(ScriptedTestServiceBuilder().apply {
                        unaryCall = {
                            try {
                                enteredHandler.complete(Unit)
                                releaseResponse.await()
                                SimpleResponse {}
                            } finally {
                                withContext(NonCancellable) {
                                    cleaningUp.complete(Unit)
                                    releaseCleanup?.await()
                                    handlerFinished.complete(Unit)
                                }
                            }
                        }
                    })
                }
            }
        }
        val serving = launch(start = CoroutineStart.UNDISPATCHED) {
            val result = runCatching {
                definition.serve(signal) {
                    port.complete(it.port)
                    serveBlock()
                }
            }
            if (releaseCleanup != null && result.isSuccess) {
                assertTrue(handlerFinished.isCompleted)
            }
            serveResult.complete(result)
        }
        try {
            withServerClient(port.await()) { client ->
                coroutineScope {
                    val response = async {
                        runCatching { client.withService<TestService>().unaryCall(SimpleRequest {}) }
                    }
                    try {
                        enteredHandler.await()
                        HeldCall(
                            serving,
                            serveResult,
                            builder.server,
                            signal,
                            observer,
                            response,
                            releaseResponse,
                            cleaningUp,
                        ).test()
                    } finally {
                        releaseResponse.complete(Unit)
                        releaseCleanup?.complete(Unit)
                    }
                }
            }
        } finally {
            signal.shutdown(Duration.ZERO)
        }
    }

    private class HeldCall(
        val serving: Job,
        val serveResult: Deferred<Result<Unit>>,
        val server: ObservedServer,
        val signal: GrpcServerShutdownSignal,
        val observer: ServerCallObserver,
        val response: Deferred<Result<SimpleResponse>>,
        val releaseResponse: CompletableDeferred<Unit>,
        val cleaningUp: Deferred<Unit>,
    )

    private class ObservedServerBuilder(
        private val shutdownError: PlatformFailure? = null,
        private val terminationError: PlatformFailure? = null,
    ) : ForwardingServerBuilder<ObservedServerBuilder>() {
        private val delegate = NettyServerBuilder.forPort(0)
        lateinit var server: ObservedServer
            private set

        override fun delegate(): ServerBuilder<*> = delegate

        override fun build(): Server =
            ObservedServer(delegate.build(), shutdownError, terminationError).also { server = it }
    }

    private class ObservedServer(
        private val delegate: Server,
        private val shutdownError: PlatformFailure?,
        private val terminationError: PlatformFailure?,
    ) : Server() {
        val gracefulShutdownCalls = AtomicInteger()
        val started = CompletableDeferred<Unit>()
        val gracefulShutdown = CompletableDeferred<Unit>()
        val forcefulShutdown = CompletableDeferred<Unit>()
        val terminated = CompletableDeferred<Unit>()

        override fun getPort(): Int = delegate.port
        override fun isShutdown(): Boolean = delegate.isShutdown
        override fun isTerminated(): Boolean = delegate.isTerminated
        override fun start(): Server = apply {
            delegate.start()
            started.complete(Unit)
        }
        override fun shutdown(): Server = apply {
            gracefulShutdownCalls.incrementAndGet()
            delegate.shutdown()
            gracefulShutdown.complete(Unit)
            shutdownError?.let { throw it }
        }

        override fun shutdownNow(): Server = apply {
            delegate.shutdownNow()
            forcefulShutdown.complete(Unit)
        }

        override fun awaitTermination() {
            delegate.awaitTermination()
            terminated.complete(Unit)
            terminationError?.let { throw it }
        }

        override fun awaitTermination(timeout: Long, unit: TimeUnit): Boolean = delegate.awaitTermination(timeout, unit)
    }

    private class BlockFailure : Exception("Serve block failed")

    private class PlatformFailure(message: String) : Exception(message)
}
