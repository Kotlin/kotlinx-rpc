/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring7

import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyOpen
import kotlinx.rpc.grpc.server.GrpcServerConfiguration

/**
 * Configures the gRPC server in a Spring application context.
 */
@IntentionallyOpen(reason = ExemptionReason.API_DESIGN)
public fun interface GrpcServerCustomizer {
    /** Applies settings to [GrpcServerConfiguration]. */
    public fun GrpcServerConfiguration.customize(): Unit
}
