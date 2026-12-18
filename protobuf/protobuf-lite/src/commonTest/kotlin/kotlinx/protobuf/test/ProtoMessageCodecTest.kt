/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.protobuf.test

import kotlinx.protobuf.ProtobufEncodingException
import kotlinx.protobuf.internal.ProtoChunkSink
import kotlinx.protobuf.internal.ProtoChunkSource
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class ProtoMessageCodecTest {
    private val codec = AllPrimitivesInternal.CODEC
    private val message = AllPrimitives { int32 = 42 }

    @Test
    fun arrayRangeWithOffset() {
        val expected = codec.encodeToByteArray(message)
        val array = ByteArray(expected.size + 2) { 42 }
        val endIndex = array.lastIndex

        codec.encodeToArray(message, array, 1, endIndex, config = null)
        assertEquals(42.toByte(), array.first())
        assertEquals(42.toByte(), array.last())
        assertContentEquals(expected, array.copyOfRange(1, endIndex))
        assertEquals(message, codec.decodeFromArray(array, 1, endIndex, config = null))
    }

    @Test
    fun arrayRangeWithWrongSizeThrowsBeforeWriting() {
        val size = codec.encodedSize(message)
        val array = ByteArray(size + 1) { 42 }

        for (rangeSize in listOf(size - 1, size + 1)) {
            assertFailsWith<ProtobufEncodingException> {
                codec.encodeToArray(message, array, 0, rangeSize, config = null)
            }
        }
        assertContentEquals(ByteArray(array.size) { 42 }, array)
    }

    @Test
    fun chunkRoundTripSpanningMultipleChunks() {
        val large = AllPrimitives { bytes = ByteArray(20_000) { it.toByte() }.asByteString() }
        val expected = codec.encodeToByteArray(large)
        val sink = ByteArrayChunkSink(ByteArray(expected.size))

        codec.encodeToChunks(large, sink, config = null)
        assertContentEquals(expected, sink.array)
        assertEquals(0, sink.remaining)

        val source = ByteArrayChunkSource(sink.array)
        assertEquals(large, codec.decodeFromChunks(source, config = null))
        assertEquals(0, source.remaining)
    }
}

internal class ByteArrayChunkSource(private val array: ByteArray) : ProtoChunkSource {
    private var position = 0

    override val chunkSourceName: String get() = "ByteArrayChunkSource"
    override val remaining: Int get() = array.size - position

    override fun readTo(bytes: ByteArray, startIndex: Int, endIndex: Int) {
        val end = position + endIndex - startIndex
        array.copyInto(bytes, startIndex, position, end)
        position = end
    }
}

internal class ByteArrayChunkSink(val array: ByteArray) : ProtoChunkSink {
    private var position = 0

    override val chunkSinkName: String get() = "ByteArrayChunkSink"
    override val remaining: Int get() = array.size - position

    override fun write(bytes: ByteArray, startIndex: Int, endIndex: Int) {
        bytes.copyInto(array, position, startIndex, endIndex)
        position += endIndex - startIndex
    }
}
