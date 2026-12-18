/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.marshaller.protobuf

import kotlinx.io.Buffer
import kotlinx.io.Source
import kotlinx.io.readByteArray
import kotlinx.protobuf.ProtoConfig
import kotlinx.protobuf.ProtobufDecodingException
import kotlinx.protobuf.ProtobufEncodingException
import kotlinx.rpc.grpc.marshaller.GrpcMessageReader
import kotlinx.rpc.grpc.marshaller.GrpcMessageWriter
import kotlinx.rpc.grpc.marshaller.decodeFromByteArray
import kotlinx.rpc.grpc.marshaller.encodeToByteArray
import kotlinx.rpc.grpc.marshaller.internal.AbstractGrpcMessageReader
import kotlinx.rpc.grpc.marshaller.internal.AbstractGrpcMessageWriter
import kotlinx.rpc.grpc.marshaller.internal.BufferMessageReader
import kotlinx.rpc.grpc.marshaller.internal.BufferMessageWriter
import kotlinx.rpc.grpc.marshaller.internal.ByteArrayMessageReader
import kotlinx.rpc.grpc.marshaller.internal.ByteArrayMessageWriter
import kotlinx.rpc.grpc.test.AllPrimitives
import kotlinx.rpc.grpc.test.AllPrimitivesInternal
import kotlinx.rpc.grpc.test.NestedInternal.Inner1Internal.Inner12Internal
import kotlinx.rpc.grpc.test.UnknownFieldsAll
import kotlinx.rpc.grpc.test.UnknownFieldsSubsetInternal
import kotlinx.rpc.grpc.test.codec
import kotlin.reflect.typeOf
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNotNull
import kotlin.test.assertNull

class ProtobufGrpcMarshallerTest {
    private val marshaller = ProtobufGrpcMarshaller(AllPrimitivesInternal.CODEC)
    private val message = AllPrimitives { int32 = 42 }
    private val wireBytes = byteArrayOf(0x18, 42)

    @Test
    fun byteArrayRoundTrip() {
        checkRoundTrip(message, wireBytes, ::ByteArrayMessageWriter, ::ByteArrayMessageReader)
        checkRoundTrip(AllPrimitives {}, byteArrayOf(), ::ByteArrayMessageWriter, ::ByteArrayMessageReader)
    }

    @Test
    fun bufferRoundTrip() {
        for ((value, expected) in listOf(message to wireBytes, AllPrimitives {} to byteArrayOf())) {
            val buffer = Buffer()
            val writer = BufferMessageWriter(buffer, expected.size)
            val prepared = marshaller.prepare(value)
            assertEquals(expected.size, prepared.size)
            prepared.writeTo(writer)
            assertEquals(0, writer.remaining)
            assertContentEquals(expected, buffer.copy().readByteArray())

            val reader = BufferMessageReader(buffer, expected.size)
            assertEquals(value, marshaller.decode(reader))
            assertEquals(0, reader.remaining)
            assertEquals(0L, buffer.size)
        }
    }

    @Test
    fun chunkRoundTrip() {
        checkRoundTrip(message, wireBytes, ::ChunkWriter, ::ChunkReader)
        checkRoundTrip(AllPrimitives {}, byteArrayOf(), ::ChunkWriter, ::ChunkReader)
    }

    @Test
    fun preparedMessageRejectsSecondWrite() {
        val prepared = marshaller.prepare(message)
        prepared.writeTo(ByteArrayMessageWriter(ByteArray(prepared.size)))

        val failure = assertFailsWith<ProtobufEncodingException> {
            prepared.writeTo(ByteArrayMessageWriter(ByteArray(prepared.size)))
        }
        assertEquals(
            "GrpcEncodedMessage.writeTo was called more than once on the same protobuf message. " +
                "GrpcMarshaller.prepare must return a fresh GrpcEncodedMessage for each call. " +
                "Do not cache or reuse encoded messages.",
            failure.message,
        )
    }

    @Test
    fun preparedMessageRejectsWrongRemainingSize() {
        val prepared = marshaller.prepare(message)
        val writer = ByteArrayMessageWriter(ByteArray(prepared.size))
        writer.writeByte(0)
        val failure = assertFailsWith<ProtobufEncodingException> { prepared.writeTo(writer) }
        assertEquals("The writer has 1 bytes remaining, but the protobuf message size is 2.", failure.message)
    }

    @Test
    fun chunkFailureNamesTheWriter() {
        val prepared = marshaller.prepare(message)
        val failure = assertFailsWith<ProtobufEncodingException> {
            prepared.writeTo(NonConsumingWriter(prepared.size))
        }
        assertEquals(
            "NonConsumingWriter reports 2 remaining bytes after write took 2 of 2 bytes. " +
                "Make write reduce remaining by the number of bytes that it writes.",
            failure.message,
        )
    }

    @Test
    fun operationConfigDiscardsUnknownFields() {
        val bytes = unknownFieldsBytes()
        val subset = ProtobufGrpcMarshaller(UnknownFieldsSubsetInternal.CODEC)
        val discard = ProtoConfig { discardUnknownFields = true }

        assertContentEquals(bytes, subset.encodeToByteArray(subset.decodeFromByteArray(bytes)))
        val decoded = subset.decodeFromByteArray(bytes, discard)
        assertContentEquals(byteArrayOf(8, 1), subset.encodeToByteArray(decoded))
    }

    @Test
    fun operationConfigLimitsRecursion() {
        val nested = ProtobufGrpcMarshaller(Inner12Internal.CODEC)
        val bytes = byteArrayOf(0x0a, 2, 0x0a, 0)
        val limit = ProtoConfig { recursionLimit = 1 }

        assertContentEquals(bytes, nested.encodeToByteArray(nested.decodeFromByteArray(bytes)))
        assertFailsWith<ProtobufDecodingException> { nested.decodeFromByteArray(bytes, limit) }
    }

    @Test
    fun unrelatedConfigUsesCodecDefaults() {
        val bytes = unknownFieldsBytes()
        val subset = ProtobufGrpcMarshaller(UnknownFieldsSubsetInternal.CODEC)
        val unrelated = Any()

        assertContentEquals(bytes, subset.encodeToByteArray(subset.decodeFromByteArray(bytes, unrelated)))
    }

    @Test
    fun resolvesOnlyGeneratedMessageTypes() {
        val type = typeOf<AllPrimitives>()
        val resolved = assertNotNull(ProtobufGrpcMarshallerResolver.resolveOrNull(type))
        assertEquals(message, resolved.decodeFromByteArray(wireBytes))
        assertNull(ProtobufGrpcMarshallerResolver.resolveOrNull(typeOf<String>()))
    }

    private fun unknownFieldsBytes(): ByteArray = UnknownFieldsAll.codec.encodeToByteArray(
        UnknownFieldsAll {
            field1 = 1
            intMissing = 99
        },
    )

    private fun checkRoundTrip(
        value: AllPrimitives,
        expected: ByteArray,
        createWriter: (ByteArray) -> GrpcMessageWriter,
        createReader: (ByteArray) -> GrpcMessageReader,
    ) {
        val bytes = ByteArray(expected.size)
        val writer = createWriter(bytes)
        val prepared = marshaller.prepare(value)
        assertEquals(expected.size, prepared.size)
        prepared.writeTo(writer)
        assertEquals(0, writer.remaining)
        assertContentEquals(expected, bytes)

        val reader = createReader(bytes)
        assertEquals(value, marshaller.decode(reader))
        assertEquals(0, reader.remaining)
    }
}

/** A reader that isn't a reader type of the gRPC runtime, so the adapter reads it through its public API. */
private class ChunkReader(private val bytes: ByteArray) : AbstractGrpcMessageReader(bytes.size) {
    override fun readByte(): Byte = recordRead(1) { bytes[size - remaining] }

    override fun readTo(bytes: ByteArray, startIndex: Int, endIndex: Int) {
        val count = endIndex - startIndex
        recordRead(count) {
            val position = size - remaining
            this.bytes.copyInto(bytes, startIndex, position, position + count)
        }
    }

    override fun asSource(): Source = recordRead(remaining) {
        val position = size - remaining
        Buffer().apply { write(bytes, position) }
    }
}

/** A writer that isn't a writer type of the gRPC runtime, so the adapter writes to it through its public API. */
private open class ChunkWriter(private val bytes: ByteArray) : AbstractGrpcMessageWriter(bytes.size) {
    override fun writeByte(byte: Byte) {
        recordWrite(1) { bytes[written] = byte }
    }

    override fun write(bytes: ByteArray, startIndex: Int, endIndex: Int) {
        val count = checkedWriteRangeSize(bytes, startIndex, endIndex)
        recordWrite(count) { bytes.copyInto(this.bytes, written, startIndex, endIndex) }
    }
}

private class NonConsumingWriter(size: Int) : ChunkWriter(ByteArray(size)) {
    override fun write(bytes: ByteArray, startIndex: Int, endIndex: Int) = Unit
}
