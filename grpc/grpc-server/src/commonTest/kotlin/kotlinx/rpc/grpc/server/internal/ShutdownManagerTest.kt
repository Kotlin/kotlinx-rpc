/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.internal

import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.withContext
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertTrue
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds

@OptIn(ExperimentalCoroutinesApi::class)
class ShutdownManagerTest {
    @Test
    fun zeroGraceEndsAnOngoingGracePeriod() = graceUpdateTest(
        updateAt = 2.seconds,
        newGrace = Duration.ZERO,
        deadline = 2.seconds,
    )

    @Test
    fun shorterGraceStartsAtTheTimeOfTheUpdate() = graceUpdateTest(
        updateAt = 2.seconds,
        newGrace = 5.seconds,
        deadline = 7.seconds,
    )

    @Test
    fun shorterGraceCannotMoveTheDeadlineLater() = graceUpdateTest(
        updateAt = 8.seconds,
        newGrace = 5.seconds,
        deadline = 10.seconds,
    )

    @Test
    fun longerGraceCannotReplaceZeroGrace() = graceUpdateTest(
        updateAt = Duration.ZERO,
        newGrace = 10.seconds,
        deadline = Duration.ZERO,
        initialGrace = Duration.ZERO,
    )

    @Test
    fun gracefulTerminationCancelsTheTimer() = runTest {
        val server = TestPlatformServer()
        val manager = manager(server)
        manager.shutdown()
        runCurrent()
        assertEquals(1, server.gracefulShutdowns)
        assertFalse(manager.termination.isCompleted)

        server.terminated.complete(Unit)
        manager.termination.await()
        advanceUntilIdle()

        assertEquals(0, server.forcefulShutdowns)
        assertEquals(0L, testScheduler.currentTime)
    }

    @Test
    fun shorterGraceAppliesWhileTheServeBlockFinishes() = runTest {
        val finishBlock = CompletableDeferred<Unit>()
        val cleaningUp = CompletableDeferred<Unit>()
        val block = async(start = CoroutineStart.UNDISPATCHED) {
            try {
                awaitCancellation()
            } finally {
                withContext(NonCancellable) {
                    cleaningUp.complete(Unit)
                    finishBlock.await()
                }
            }
        }
        val server = TestPlatformServer()
        val manager = manager(server, block)
        manager.shutdown()
        try {
            cleaningUp.await()
            manager.shutdown(2.seconds)
            advanceTimeBy(10.seconds)
            assertEquals(0, server.gracefulShutdowns)
        } finally {
            finishBlock.complete(Unit)
        }
        runCurrent()
        assertEquals(1, server.gracefulShutdowns)
        advanceTimeBy(2.seconds)
        assertEquals(0, server.forcefulShutdowns)
        runCurrent()
        assertEquals(1, server.forcefulShutdowns)
        manager.termination.await()
    }

    @Test
    fun shutdownFailureCompletesTerminationWithTheFailure() = runTest {
        val server = TestPlatformServer(shutdownError = ShutdownFailure("Shutdown failed"))
        val manager = manager(server)

        manager.shutdown()

        val failure = assertFailsWith<ShutdownFailure> { manager.termination.await() }
        assertEquals("Shutdown failed", failure.message)
    }

    @Test
    fun awaitTerminationFailureCompletesTerminationWithTheFailure() = runTest {
        val server = TestPlatformServer(terminationError = ShutdownFailure("Await termination failed"))
        val manager = manager(server)

        manager.shutdown()

        val failure = assertFailsWith<ShutdownFailure> { manager.termination.await() }
        assertEquals("Await termination failed", failure.message)
        assertEquals(0, server.forcefulShutdowns)
    }

    @Test
    fun serveBlockFailureSuppressesTheShutdownFailure() = runTest {
        val block = CompletableDeferred<Unit>()
        block.completeExceptionally(ServeFailure("Serve block failed"))
        val server = TestPlatformServer(shutdownError = ShutdownFailure("Shutdown failed"))
        val manager = manager(server, block)

        manager.shutdown()

        val failure = assertFailsWith<ServeFailure> { manager.termination.await() }
        assertEquals("Serve block failed", failure.message)
        val suppressed = assertIs<ShutdownFailure>(failure.suppressedExceptions.single())
        assertEquals("Shutdown failed", suppressed.message)
    }

    @Test
    fun concurrentRequestsRunShutdownOnce() = runTest {
        val server = TestPlatformServer()
        val manager = manager(server)
        val trigger = CompletableDeferred<Unit>()
        val requests = listOf(null, Duration.INFINITE, Duration.ZERO).map { grace ->
            launch(Dispatchers.Default) {
                trigger.await()
                manager.shutdown(grace)
            }
        }

        trigger.complete(Unit)
        requests.joinAll()
        manager.termination.await()

        assertEquals(1, server.gracefulShutdowns)
        assertEquals(1, server.forcefulShutdowns)
        assertTrue(server.isTerminated)
    }

    private fun graceUpdateTest(
        updateAt: Duration,
        newGrace: Duration,
        deadline: Duration,
        initialGrace: Duration = 10.seconds,
    ) = runTest {
        val server = TestPlatformServer()
        val manager = manager(server)

        manager.shutdown(initialGrace)
        if (updateAt > Duration.ZERO) {
            advanceTimeBy(updateAt)
        }
        assertEquals(0, server.forcefulShutdowns)
        manager.shutdown(newGrace)

        val remaining = deadline - updateAt
        if (remaining > Duration.ZERO) {
            advanceTimeBy(remaining)
        }
        assertEquals(0, server.forcefulShutdowns)
        runCurrent()

        manager.termination.await()
        assertEquals(1, server.gracefulShutdowns)
        assertEquals(1, server.forcefulShutdowns)
        assertEquals(deadline.inWholeMilliseconds, testScheduler.currentTime)
    }

    private fun TestScope.manager(
        server: TestPlatformServer,
        block: Deferred<Unit> = CompletableDeferred(Unit),
    ): ShutdownManager = ShutdownManager(
        block,
        server,
        10.seconds,
        StandardTestDispatcher(testScheduler),
        testScheduler.timeSource,
    )

    private class TestPlatformServer(
        private val shutdownError: ShutdownFailure? = null,
        private val terminationError: ShutdownFailure? = null,
    ) : PlatformServer {
        val terminated = CompletableDeferred<Unit>()
        var gracefulShutdowns = 0
            private set
        var forcefulShutdowns = 0
            private set

        override val port: Int get() = -1
        override val isShutdown: Boolean get() = gracefulShutdowns > 0
        override val isTerminated: Boolean get() = terminated.isCompleted

        override fun start(): PlatformServer = this

        override fun shutdown(): PlatformServer {
            gracefulShutdowns++
            shutdownError?.let { throw it }
            return this
        }

        override fun shutdownNow(): PlatformServer {
            forcefulShutdowns++
            terminated.complete(Unit)
            return this
        }

        override suspend fun awaitTermination(duration: Duration): PlatformServer {
            terminationError?.let { throw it }
            terminated.await()
            return this
        }
    }

    private class ShutdownFailure(message: String) : Exception(message)

    private class ServeFailure(message: String) : Exception(message)
}
