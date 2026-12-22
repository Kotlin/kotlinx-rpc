/*
 * Copyright 2023-2024 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc

import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyOpen

/**
 * Marker interface for an RPC service.
 */
@IntentionallyOpen(reason = ExemptionReason.FOR_DEPRECATION)
@Deprecated(
    "Use of RemoteService is deprecated. Use the @Krpc or @Grpc annotation.",
    level = DeprecationLevel.ERROR
)
public interface RemoteService
