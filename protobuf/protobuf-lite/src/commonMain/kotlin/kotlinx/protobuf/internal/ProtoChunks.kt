/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.protobuf.internal

import kotlinx.rpc.internal.utils.InternalRpcApi

@InternalRpcApi
public interface ProtoChunkSource {
    public val chunkSourceName: String
    public val remaining: Int
    public fun readTo(bytes: ByteArray, startIndex: Int, endIndex: Int)
}

@InternalRpcApi
public interface ProtoChunkSink {
    public val chunkSinkName: String
    public val remaining: Int
    public fun write(bytes: ByteArray, startIndex: Int, endIndex: Int)
}
