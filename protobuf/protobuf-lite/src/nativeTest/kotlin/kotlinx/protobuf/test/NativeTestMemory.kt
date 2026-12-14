/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

@file:OptIn(ExperimentalForeignApi::class)

package kotlinx.protobuf.test

import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.CPointer
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.allocArray
import kotlinx.cinterop.get
import kotlinx.cinterop.memScoped
import kotlinx.cinterop.plus
import kotlinx.cinterop.set
import kotlinx.protobuf.ProtoConfig
import kotlinx.protobuf.internal.ProtoMessageCodec
import kotlinx.protobuf.internal.decodeNativeMemoryInto
import kotlinx.protobuf.internal.encodeToNativeMemory
import kotlin.test.assertEquals

internal fun <R> withNativeBytes(bytes: ByteArray, action: (CPointer<ByteVar>) -> R): R = memScoped {
    val pointer = allocArray<ByteVar>(maxOf(bytes.size, 1))
    bytes.forEachIndexed { index, byte -> pointer[index] = byte }
    action(pointer)
}

internal fun <T : Any> ProtoMessageCodec<T, *>.encodeToNativeArray(value: T): ByteArray {
    val size = encodedSize(value)
    val guarded = ByteArray(size + 2) { GUARD }
    return withNativeBytes(guarded) { pointer ->
        encodeToNativeMemory(value, (pointer + 1)!!, size, null)
        assertEquals(GUARD, pointer[0])
        assertEquals(GUARD, pointer[size + 1])
        ByteArray(size) { pointer[it + 1] }
    }
}

internal fun <T : Any> ProtoMessageCodec<T, *>.decodeFromNativeMemory(
    pointer: CPointer<ByteVar>,
    size: Int,
    config: ProtoConfig? = null,
): T {
    val target = newDecodeTarget()
    decodeNativeMemoryInto(target, pointer, size, config)
    return decodedValue(target)
}

private const val GUARD: Byte = 0x5a
