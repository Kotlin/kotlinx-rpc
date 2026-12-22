/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

@file:OptIn(ExperimentalForeignApi::class)

package kotlinx.protobuf.internal

import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.CPointer
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.protobuf.ProtoConfig
import kotlinx.rpc.internal.utils.InternalRpcApi

@InternalRpcApi
public fun <T : Any> ProtoMessageCodec<T, *>.encodeToNativeMemory(
    value: T, pointer: CPointer<ByteVar>, size: Int, config: ProtoConfig?,
): Unit = encodeToSegments(value, NativeOutputSegments(pointer, size), size, config)

@InternalRpcApi
public fun ProtoMessageCodec<*, *>.decodeNativeMemoryInto(
    target: InternalMessage, pointer: CPointer<ByteVar>, size: Int, config: ProtoConfig?,
): Unit = decodeIntoSegments(target, NativeInputSegments(pointer, size), size, config)
