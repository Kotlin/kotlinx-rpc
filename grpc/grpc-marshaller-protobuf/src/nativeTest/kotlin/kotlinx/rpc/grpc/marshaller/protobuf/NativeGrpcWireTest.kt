/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.marshaller.protobuf

import kotlinx.io.Buffer
import kotlinx.protobuf.ProtoConfig
import kotlinx.protobuf.ProtobufDecodingException
import kotlinx.protobuf.ProtobufEncodingException
import kotlinx.protobuf.internal.WireDecoder
import kotlinx.protobuf.internal.WireEncoder
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertFails
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class NativeGrpcWireTest {
    @Test
    fun rejectsTooSmallStorageWithoutOverflow() {
        val writer = HeapMessageWriter(2)
        try {
            assertFails { encodeTo(writer) { it.writeBytes(1, ByteArray(1024)) } }
            assertFailsWith<IllegalStateException> { writer.writeByte(0) }
        } finally {
            writer.release()
        }
    }

    @Test
    fun rejectsTooLargeStorage() {
        val writer = HeapMessageWriter(8)
        try {
            assertFailsWith<ProtobufEncodingException> { encodeTo(writer) { it.writeBool(1, true) } }
            assertFailsWith<IllegalStateException> { writer.writeByte(0) }
        } finally {
            writer.release()
        }
    }

    @Test
    fun underfilledEncodingCannotBeCompletedAfterFailure() {
        val writer = HeapMessageWriter(8)
        try {
            assertFailsWith<ProtobufEncodingException> { encodeTo(writer) { it.writeBool(1, true) } }
            assertFailsWith<IllegalStateException> { writer.write(ByteArray(6)) }
        } finally {
            writer.release()
        }
    }

    @Test
    fun failedEmptyEncodingPropagatesFailure() {
        val writer = HeapMessageWriter(0)
        try {
            assertFailsWith<IllegalArgumentException> {
                encodeTo(writer) { throw IllegalArgumentException("encode failed") }
            }
        } finally {
            writer.release()
        }
    }

    @Test
    fun encoderCannotWriteAfterScope() {
        val writer = HeapMessageWriter(2)
        var escaped: WireEncoder? = null
        try {
            encodeTo(writer) { encoder ->
                escaped = encoder
                encoder.writeBool(1, true)
            }
            assertEquals(0, writer.remaining)
            assertEquals(1, writer.scopes)
            assertContentEquals(byteArrayOf(8, 1), writer.snapshot())
            assertFailsWith<ProtobufEncodingException> { escaped!!.writeBool(2, true) }
            assertFailsWith<ProtobufEncodingException> { escaped!!.flush() }
            assertFailsWith<ProtobufEncodingException> { escaped!!.writeRawBytes(Buffer()) }
        } finally {
            writer.release()
        }
    }

    @Test
    fun blockFailureClosesEncoderAndFailsWriter() {
        val writer = HeapMessageWriter(2)
        var escaped: WireEncoder? = null
        val failure = IllegalArgumentException("encode failed")
        try {
            val caught = assertFailsWith<IllegalArgumentException> {
                encodeTo(writer) { encoder ->
                    escaped = encoder
                    throw failure
                }
            }
            assertEquals(failure, caught)
            assertFailsWith<ProtobufEncodingException> { escaped!!.writeBool(1, true) }
            assertFailsWith<IllegalStateException> { writer.writeByte(0) }
        } finally {
            writer.release()
        }
    }

    @Test
    fun decoderCannotReadAfterScope() {
        var escaped: WireDecoder? = null
        withReader(byteArrayOf(0x08, 0x01)) { reader ->
            decodeFrom(reader, ProtoConfig.DEFAULT_RECURSION_LIMIT) {
                escaped = it
                assertTrue(!it.readTag().isEnd)
            }
            assertFailsWith<ProtobufDecodingException> { escaped!!.readTag() }
        }
        withReader(byteArrayOf()) { reader ->
            reader.close()
            assertFailsWith<IllegalStateException> {
                decodeFrom(reader, ProtoConfig.DEFAULT_RECURSION_LIMIT) { it.readTag() }
            }
        }
    }

    @Test
    fun consumesWholeInput() = withReader(byteArrayOf(0x08, 0x01, 0x10, 0x02)) { reader ->
        decodeFrom(reader, ProtoConfig.DEFAULT_RECURSION_LIMIT) { decoder ->
            assertTrue(!decoder.readTag().isEnd)
            assertEquals(1, decoder.readInt32())
        }
        assertEquals(0, reader.remaining)
    }

    private inline fun <R> withReader(bytes: ByteArray, action: (HeapReader) -> R): R {
        val reader = HeapReader(bytes)
        return try { action(reader) } finally { reader.close(); reader.release() }
    }
}
