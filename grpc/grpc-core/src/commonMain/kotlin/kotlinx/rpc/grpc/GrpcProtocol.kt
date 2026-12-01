/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc

import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyExhaustive
import kotlinx.rpc.RpcProtocol

@IntentionallyExhaustive(reason = ExemptionReason.API_DESIGN) // TODO: This right?
public sealed interface GrpcProtocol : RpcProtocol
