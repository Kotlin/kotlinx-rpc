/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

@file:OptIn(ExperimentalForeignApi::class)

package kotlinx.protobuf.test

import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.allocArray
import kotlinx.cinterop.free
import kotlinx.cinterop.get
import kotlinx.cinterop.nativeHeap
import kotlinx.cinterop.plus
import kotlinx.cinterop.set
import kotlinx.protobuf.internal.decodeNativeMemoryInto
import kotlinx.protobuf.internal.encodeToNativeMemory
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals

class ProtoMessageCodecNativeTest {
    private val codec = AllPrimitivesInternal.CODEC

    @Test
    fun nativeMemoryRoundTrip() {
        val message = AllPrimitives {
            int32 = 42
            string = "protobuf"
        }
        val size = codec.encodedSize(message)
        val memory = nativeHeap.allocArray<ByteVar>(size + 2)

        try {
            memory[0] = 42
            memory[size + 1] = 42
            val pointer = (memory + 1)!!
            codec.encodeToNativeMemory(message, pointer, size, config = null)

            assertEquals(42.toByte(), memory[0])
            assertEquals(42.toByte(), memory[size + 1])
            assertContentEquals(codec.encodeToByteArray(message), ByteArray(size) { pointer[it] })

            val target = codec.newDecodeTarget()
            codec.decodeNativeMemoryInto(target, pointer, size, config = null)
            assertEquals(message, codec.decodedValue(target))
        } finally {
            nativeHeap.free(memory)
        }
    }

    @Test
    fun emptyMessageThroughArray() {
        val message = AllPrimitives {}
        val array = ByteArray(0)

        assertEquals(0, codec.encodedSize(message))
        codec.encodeToArray(message, array, 0, 0, config = null)
        assertEquals(message, codec.decodeFromArray(array, 0, 0, config = null))
    }
}
