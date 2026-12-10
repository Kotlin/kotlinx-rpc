/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.time.Duration
import kotlin.time.Duration.Companion.nanoseconds
import kotlin.time.Duration.Companion.seconds

class GrpcServerShutdownSignalTest {
    @Test
    fun longerExplicitGraceDoesNotEmitAgain() = graceUpdatesTest(
        defaultGrace = 5.seconds,
        nextGrace = 20.seconds,
        expected = listOf(10.seconds),
    )

    @Test
    fun shorterDefaultGraceEmitsAfterExplicitGrace() = graceUpdatesTest(
        defaultGrace = 5.seconds,
        nextGrace = null,
        expected = listOf(10.seconds, 5.seconds),
    )

    @Test
    fun longerDefaultGraceDoesNotEmitAgain() = graceUpdatesTest(
        defaultGrace = 30.seconds,
        nextGrace = null,
        expected = listOf(10.seconds),
    )

    @Test
    fun eachCollectorUsesItsOwnDefaultGrace() = runTest {
        val signal = GrpcServerShutdownSignal()
        signal.shutdown()

        assertEquals(5.seconds, signal.gracePeriods(5.seconds).first())
        assertEquals(30.seconds, signal.gracePeriods(30.seconds).first())
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun negativeGraceIsRejectedWithoutChangingTheSignal() = runTest {
        val signal = GrpcServerShutdownSignal()
        val emissions = mutableListOf<Duration>()
        backgroundScope.launch {
            signal.gracePeriods(30.seconds).collect { emissions += it }
        }
        runCurrent()

        for (negative in listOf((-1).nanoseconds, -Duration.INFINITE)) {
            val failure = assertFailsWith<IllegalArgumentException> { signal.shutdown(negative) }
            assertContains(failure.message.orEmpty(), "gracePeriod")
            runCurrent()
            assertEquals(emptyList(), emissions)
        }

        signal.shutdown(Duration.ZERO)
        runCurrent()
        assertEquals(listOf(Duration.ZERO), emissions)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    private fun graceUpdatesTest(defaultGrace: Duration, nextGrace: Duration?, expected: List<Duration>) = runTest {
        val signal = GrpcServerShutdownSignal()
        val emissions = mutableListOf<Duration>()
        backgroundScope.launch {
            signal.gracePeriods(defaultGrace).collect { emissions += it }
        }
        runCurrent()
        assertEquals(emptyList(), emissions)

        signal.shutdown(10.seconds)
        runCurrent()
        assertEquals(listOf(10.seconds), emissions)

        signal.shutdown(nextGrace)
        runCurrent()
        assertEquals(expected, emissions)
    }
}
