/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

@file:OptIn(ExperimentalForeignApi::class)

package kotlinx.protobuf.test

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.set

import kotlin.test.Test
import kotlin.test.assertContentEquals

class NativeCodecTest {
    @Test
    fun encodesToNativeMemory() {
        for (case in codecCases()) {
            case.checkNativeEncode { codec, message -> codec.encodeToNativeArray(message) }
        }
    }

    @Test
    fun decodesFromNativeMemory() {
        for (case in codecCases()) {
            withNativeBytes(case.bytes) { pointer ->
                case.checkNativeDecode { it.decodeFromNativeMemory(pointer, case.bytes.size) }
            }
        }
    }

    @Test
    fun decodeErrorsMatchByteArrayReader() {
        for (case in decodeErrorCases()) {
            val expected = case.decode(ReaderKind.ARRAY)
            withNativeBytes(case.bytes) { pointer ->
                val actual = case.decodeWith { codec, config ->
                    codec.decodeFromNativeMemory(pointer, case.bytes.size, config)
                }
                assertSameOutcome(expected, actual, case.name)
            }
        }
    }

    @Test
    fun unknownFieldsKeepTheirBytesAfterNativeMemoryChanges() {
        val original = unknownFieldBytes() + bytes(0x42, 0xA0, 0x9C, 0x01) + ByteArray(20_000) { it.toByte() }
        val codec = UnknownFieldsSubsetInternal.CODEC
        withNativeBytes(original) { pointer ->
            val decoded = codec.decodeFromNativeMemory(pointer, original.size)
            for (index in original.indices) pointer[index] = 0
            assertContentEquals(original, codec.encodeToByteArray(decoded))
        }
    }
}
