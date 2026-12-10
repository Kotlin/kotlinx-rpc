/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc

import kotlinx.rpc.internal.utils.DelicateRpcApi

/**
 * The type of an RPC protocol.
 *
 * Used to ensure that different RPC components are compatible with each other.
 */
@SubclassOptInRequired(DelicateRpcApi::class)
public interface RpcProtocol
