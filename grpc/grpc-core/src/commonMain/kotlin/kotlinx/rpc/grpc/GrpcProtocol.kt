/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc

import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyExhaustive
import kotlinx.rpc.RpcProtocol
import kotlinx.rpc.internal.utils.DelicateRpcApi

/**
 * The protocol of gRPC services.
 *
 * Use it only through [@Grpc][kotlinx.rpc.grpc.annotations.Grpc].
 * A custom RPC annotation with `@RpcMeta(GrpcProtocol::class)` compiles,
 * but the compiler plugin doesn't generate the gRPC code for its services, so they fail at runtime.
 */
@DelicateRpcApi
@IntentionallyExhaustive(reason = ExemptionReason.API_DESIGN)
public sealed interface GrpcProtocol : RpcProtocol
