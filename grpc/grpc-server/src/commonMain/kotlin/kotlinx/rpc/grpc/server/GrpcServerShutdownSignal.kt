/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.mapNotNull
import kotlinx.coroutines.flow.update
import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyWithoutEqualsHashCodeOrToString
import kotlinx.rpc.grpc.server.internal.validateShutdownGracePeriod
import kotlin.time.Duration

/**
 * Triggers a server shutdown for all gRPC servers that use this signal.
 *
 * If the signal triggers before a server starts, the server shuts down as soon as it starts.
 * [shutdown] can be called multiple times, the shortest `gracePeriod` will be used.
 */
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.API_DESIGN)
public class GrpcServerShutdownSignal {
    private data class Requests(
        val useDefault: Boolean = false,
        val shortestExplicit: Duration? = null,
    )

    private val requests = MutableStateFlow(Requests())

    /**
     * Requests shutdown with [gracePeriod].
     *
     * If [gracePeriod] is `null`, the server's default grace period will be used.
     * A grace period must be zero or positive. Use [Duration.INFINITE] to wait without a deadline.
     */
    public fun shutdown(gracePeriod: Duration? = null) {
        gracePeriod?.validateShutdownGracePeriod("gracePeriod")
        requests.update { current ->
            if (gracePeriod == null) {
                current.copy(useDefault = true)
            } else {
                current.copy(shortestExplicit = minOf(current.shortestExplicit ?: gracePeriod, gracePeriod))
            }
        }
    }

    internal fun gracePeriods(defaultGrace: Duration): Flow<Duration> {
        return requests.mapNotNull { requests ->
            if (requests.useDefault) {
                minOf(defaultGrace, requests.shortestExplicit ?: defaultGrace)
            } else {
                requests.shortestExplicit
            }
        }.distinctUntilChanged()
    }
}
