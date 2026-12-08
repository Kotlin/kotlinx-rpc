/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.internal

import kotlinx.rpc.grpc.GrpcIllegalArgumentException
import kotlin.time.Duration

internal fun Duration.validateShutdownGracePeriod(name: String) {
    if (isNegative()) {
        throw GrpcIllegalArgumentException("$name must be zero or positive. The value was $this.")
    }
}
