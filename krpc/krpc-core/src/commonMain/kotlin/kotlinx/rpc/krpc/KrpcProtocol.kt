/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.krpc

import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyExhaustive
import kotlinx.rpc.RpcProtocol
import kotlinx.rpc.internal.utils.DelicateRpcApi

/**
 * The protocol of kRPC services.
 *
 * Use it only through [@Krpc][kotlinx.rpc.krpc.annotations.Krpc].
 * A custom RPC annotation with `@RpcMeta(KrpcProtocol::class)` compiles,
 * but the compiler plugin doesn't generate the kRPC code for its services, so they fail at runtime.
 */
@DelicateRpcApi
@IntentionallyExhaustive(reason = ExemptionReason.API_DESIGN)
public sealed interface KrpcProtocol : RpcProtocol
