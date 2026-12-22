/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.protobuf.test

import kotlinx.io.Buffer
import kotlinx.io.UnsafeIoApi
import kotlinx.io.readByteArray
import kotlinx.io.unsafe.UnsafeBufferOperations
import kotlinx.protobuf.ProtoConfig
import kotlinx.protobuf.ProtobufDecodingException
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class UnknownFieldBytesTest {
    @Test
    @OptIn(UnsafeIoApi::class)
    fun copyingUnknownFieldsPreservesInputIteration() {
        val payload = ByteArray(2048) { it.toByte() }
        val unknownBytes = bytes(0x12, 0x80, 0x10) + payload
        val input = Buffer()
        UnsafeBufferOperations.moveToTail(input, unknownBytes + bytes(0x08, 123))
        UnsafeBufferOperations.moveToTail(input, bytes(0x18, 0x81, 0x00, 0x08, 42))

        val decoded = UnknownFieldsSubsetInternal.CODEC.decodeFromSource(input)
        assertEquals(42, decoded.field1)
        assertContentEquals(unknownBytes + bytes(0x18, 0x81, 0x00), decoded.asInternal()._unknownFields.readByteArray())
        assertTrue(input.exhausted())
    }

    @Test
    fun preservesOriginalBytesFromEveryReaderKind() {
        val original = unknownFieldBytes()
        val codec = UnknownFieldsSubsetInternal.CODEC
        for (kind in ReaderKind.entries) {
            val decoded = kind.decode(codec, original)
            assertContentEquals(original, decoded.asInternal()._unknownFields.copy().readByteArray(), kind.name)
            assertContentEquals(original, codec.encodeToByteArray(decoded), kind.name)
        }
    }

    @Test
    fun discardsNonMinimalVarintsAndGroups() {
        val original = unknownFieldBytes()
        val config = ProtoConfig { discardUnknownFields = true }
        val codec = UnknownFieldsSubsetInternal.CODEC
        for (kind in ReaderKind.entries) {
            val decoded = kind.decode(codec, original, config)
            assertEquals(0L, decoded.asInternal()._unknownFields.size, kind.name)
            assertTrue(codec.encodeToByteArray(decoded).isEmpty(), kind.name)
        }
    }

    @Test
    fun malformedUnknownFieldsFailWithOrWithoutDiscard() {
        val malformed = listOf(
            bytes(0x10, 0x80),
            bytes(0x10) + ByteArray(10) { 0x80.toByte() },
            bytes(0x2D, 1, 2, 3),
            bytes(0x31, 1, 2, 3, 4, 5, 6, 7),
            bytes(0x22, 0x80, 0x01, 1, 2, 3),
            bytes(0x22, 0xFF, 0xFF, 0xFF, 0xFF, 0x0F),
            bytes(0x3B, 0x10, 1),
            bytes(0x3B, 0x44),
        )
        for (discard in listOf(false, true)) {
            val config = ProtoConfig { discardUnknownFields = discard }
            val codec = UnknownFieldsSubsetInternal.CODEC
            for (input in malformed) {
                for (kind in ReaderKind.entries) {
                    assertFailsWith<ProtobufDecodingException>(kind.name) {
                        kind.decode(codec, input, config)
                    }
                }
            }
        }
    }

    @Test
    fun largePayloadIsPreservedFromEveryReaderKind() {
        val payload = ByteArray(20_000) { it.toByte() }
        val original = bytes(0x22, 0xA0, 0x9C, 0x01) + payload
        val codec = UnknownFieldsSubsetInternal.CODEC
        for (kind in ReaderKind.entries) {
            val decoded = kind.decode(codec, original)
            assertContentEquals(original, codec.encodeToByteArray(decoded), kind.name)
        }
    }
}

/** Unknown fields with non-minimal varints, fixed-width values, and nested groups. */
internal fun unknownFieldBytes(): ByteArray = bytes(
    0x10, 0x81, 0x00,
    0x18, 0xFF, 0xFF, 0xFF, 0xFF, 0xFF, 0xFF, 0xFF, 0xFF, 0xFF, 0x01,
    0x22, 0x83, 0x00, 0x61, 0x62, 0x63,
    0x2D, 1, 2, 3, 4,
    0x31, 1, 2, 3, 4, 5, 6, 7, 8,
    0x3B, 0x08, 0x82, 0x00, 0x43, 0x4A, 0x81, 0x00, 0xFF, 0x44, 0x3C,
    0xFD, 0xFF, 0xFF, 0xFF, 0x0F, 1, 2, 3, 4,
)
