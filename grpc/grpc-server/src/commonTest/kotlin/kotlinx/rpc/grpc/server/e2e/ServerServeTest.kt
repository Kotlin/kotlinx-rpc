/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.e2e

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.cancel
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.withTimeout
import kotlinx.rpc.grpc.server.GrpcServer
import kotlinx.rpc.grpc.server.GrpcServerDefinition
import kotlinx.rpc.grpc.server.GrpcServerShutdownException
import kotlinx.rpc.grpc.server.GrpcServerShutdownSignal
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertTrue
import kotlin.test.fail
import kotlin.time.Duration

class ServerServeTest {
    @Test
    fun blockCanCatchSignalCancellationAndReturn() = runTest {
        val running = CompletableDeferred<Unit>()
        val signal = GrpcServerShutdownSignal()
        val serving = async(start = CoroutineStart.UNDISPATCHED) {
            ephemeralServer().serve(signal) {
                running.complete(Unit)
                try {
                    awaitCancellation()
                } catch (failure: CancellationException) {
                    assertServerShutdownCancellation(failure)
                }
            }
        }

        running.await()
        signal.shutdown()

        serving.await()
    }

    @Suppress("detekt.ThrowingExceptionFromFinally")
    @Test
    fun blockFailureInFinallyReplacesSignalCancellation() = runTest {
        val running = CompletableDeferred<Unit>()
        val signal = GrpcServerShutdownSignal()
        val serving = async(start = CoroutineStart.UNDISPATCHED) {
            assertFailsWith<BlockFailure> {
                ephemeralServer().serve(signal) {
                    try {
                        running.complete(Unit)
                        awaitCancellation()
                    } finally {
                        throw BlockFailure()
                    }
                }
            }
        }

        running.await()
        signal.shutdown()

        assertEquals("Serve block failed", serving.await().message)
    }

    @Test
    fun blockTimeoutPropagatesWithoutCancellingTheCaller() = runTest {
        assertFailsWith<TimeoutCancellationException> {
            ephemeralServer().serve {
                withTimeout(Duration.ZERO) { fail("The timed-out block ran") }
            }
        }

        assertTrue(isActive)
    }

    @Test
    fun alreadyCancelledCallerSkipsStartup() = runTest {
        var servicesConfigured = false
        val definition = GrpcServer {
            configuration { port = null }
            services { servicesConfigured = true }
        }
        val cancelled = CompletableDeferred<Unit>()

        val caller = launch {
            cancel()
            assertFailsWith<CancellationException> {
                definition.serve { fail("The serve block ran after cancellation") }
            }
            cancelled.complete(Unit)
        }

        caller.join()
        assertTrue(cancelled.isCompleted)
        assertFalse(servicesConfigured)
    }

    @Test
    fun signalRemainsTriggeredAfterTheFirstServerStops() = runTest {
        val signal = GrpcServerShutdownSignal()
        val definition = ephemeralServer()
        val running = CompletableDeferred<Unit>()
        val first = async {
            definition.serve(signal) {
                running.complete(Unit)
                awaitCancellation()
            }
        }
        running.await()
        signal.shutdown(Duration.ZERO)
        first.await()

        definition.serve(signal) { awaitCancellation() }
    }

    @Test
    fun serveStopsOnSignal() = runTest {
        val signal = GrpcServerShutdownSignal()
        val serving = async(start = CoroutineStart.UNDISPATCHED) {
            GrpcServer.serve(signal) { configuration { port = null } }
        }

        assertFalse(serving.isCompleted)
        signal.shutdown()
        serving.await()
    }

    @Test
    fun serveStopsOnCallerCancellation() = runTest {
        val serving = launch(start = CoroutineStart.UNDISPATCHED) {
            GrpcServer.serve { configuration { port = null } }
        }

        assertTrue(serving.isActive)
        serving.cancelAndJoin()

        assertTrue(serving.isCancelled)
    }

    private fun ephemeralServer(): GrpcServerDefinition = GrpcServer {
        configuration { port = null }
    }

    private class BlockFailure : Exception("Serve block failed")
}

internal fun assertServerShutdownCancellation(failure: CancellationException) {
    val cause = generateSequence(failure.cause) { it.cause }.firstOrNull { it !is CancellationException }
    assertIs<GrpcServerShutdownException>(cause)
}
