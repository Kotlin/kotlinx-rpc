/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.internal

import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull
import kotlinx.rpc.grpc.server.GrpcServerShutdownException
import kotlin.coroutines.cancellation.CancellationException
import kotlin.time.ComparableTimeMark
import kotlin.time.Duration
import kotlin.time.TimeSource

/**
 * Takes care of the whole shutdown process of the gRPC server.
 *
 * This includes cancellation of the [serveBlock], waiting for ongoing requests to finish,
 * while updating the remaining grace period on each call to [shutdown], and finally terminating the server.
 *
 * Final termination can be awaited by [termination], which will also hold any [serveBlock] and shutdown exception.
 */
internal class ShutdownManager(
    private val serveBlock: Deferred<Unit>,
    private val platformServer: PlatformServer,
    private val defaultGracePeriod: Duration,
    dispatcher: CoroutineDispatcher = Dispatchers.Default,
    private val timeSource: TimeSource.WithComparableMarks = TimeSource.Monotonic,
) {

    private val _terminationCompletable = CompletableDeferred<Unit>()
    val termination: Deferred<Unit>
        get() = _terminationCompletable


    // Holds the shortest shutdown grace period until now.
    private val shortestGrace = MutableStateFlow(Duration.INFINITE)

    // The shutdown routine is a oneshot coroutine that is triggered by the first call to [shutdown].
    // There is no way to cancel this process, as shutting down the server, is already part of the cancellation routine.
    private val shutdownRoutine = CoroutineScope(dispatcher)
        .async(start = CoroutineStart.LAZY) { executeShutdownRoutine() }
        .also { routine ->
            routine.invokeOnCompletion {
                when (val exception = serveErrorOrException(it)) {
                    null -> _terminationCompletable.complete(Unit)
                    else -> _terminationCompletable.completeExceptionally(exception)
                }
            }
        }

    fun shutdown(gracePeriod: Duration? = null) {
        val grace = gracePeriod ?: defaultGracePeriod
        shortestGrace.update { minOf(it, grace) }
        shutdownRoutine.start()
    }

    private suspend fun executeShutdownRoutine() {
        // First cancel and join the serve block, as we can only start shutdown after its scope ends.
        serveBlock.cancel(CancellationException(GrpcServerShutdownException()))
        serveBlock.join()

        val initialGrace = shortestGrace.value
        val startedAt = timeSource.markNow()
        platformServer.shutdown()

        coroutineScope {
            // Start the timer, which awaits the updating grace period and triggers the forceful
            // shutdown if the grace period has elapsed.
            val timer = launch {
                awaitUpdatingGraceDeadline(startedAt, initialGrace)
                if (!platformServer.isTerminated) {
                    platformServer.shutdownNow()
                }
            }

            try {
                platformServer.awaitTermination()
            } finally {
                timer.cancel()
            }
        }
    }

    private suspend fun awaitUpdatingGraceDeadline(
        startedAt: ComparableTimeMark,
        initialGrace: Duration,
    ) {
        var observedGrace = initialGrace
        var deadline = startedAt + initialGrace

        while (true) {
            val remaining = deadline - timeSource.markNow()
            if (remaining <= Duration.ZERO) {
                return
            }

            // Wait for the remaining grace period until a new shorter grace period is observed.
            // If non was observed within `remaining` time, we complete the await function.
            val shorterGrace = withTimeoutOrNull(remaining) {
                shortestGrace.first { it < observedGrace }
            } ?: return

            // While waiting, a shorter grace period was observed.
            // We update the deadline, if the new grace period completes before the current deadline.
            observedGrace = shorterGrace
            deadline = minOf(deadline, timeSource.markNow() + shorterGrace)
        }
    }

    /**
     * Returns the serveBlock exception, with the given shutdown error suppressed, or just the
     * given exception if the serveBlock did not fail.
     */
    @OptIn(ExperimentalCoroutinesApi::class)
    private fun serveErrorOrException(shutdownError: Throwable?): Throwable? {
        val serveError = serveBlock.getCompletionExceptionOrNull()
            // If the exception is our shutdown exception, we ignore it.
            ?.takeUnless { it is CancellationException && it.cause is GrpcServerShutdownException }
            ?: return shutdownError

        if (shutdownError != null && serveError !== shutdownError) {
            serveError.addSuppressed(shutdownError)
        }
        return serveError
    }
}
