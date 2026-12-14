/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.protobuf.test

import kotlinx.io.Buffer
import kotlinx.io.readByteArray
import kotlinx.protobuf.ProtoConfig
import kotlinx.protobuf.internal.ProtoMessageCodec
import test.groups.WithGroups
import test.groups.WithGroupsInternal
import test.nested.NestedOuter
import test.nested.NestedOuterInternal
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals

class CodecIoMatrixTest {
    @Test
    fun encodesToEachOutput() {
        for (case in codecCases()) {
            case.checkEncode()
        }
    }

    @Test
    fun decodesFromEachInput() {
        for (case in codecCases()) {
            for (kind in ReaderKind.entries) {
                case.checkDecode(kind)
            }
        }
    }

    @Test
    fun unknownFieldsStayAfterDecoding() {
        val all = UnknownFieldsAllInternal.CODEC.encodeToByteArray(unknownFieldsAll())
        val subset = codecCases().single { it.message is UnknownFieldsSubset }
        assertContentEquals(all, subset.bytes)
    }
}

internal class CodecCase<M : Any>(
    private val codec: ProtoMessageCodec<M, *>,
    val message: M,
) {
    val bytes: ByteArray = codec.encodeToByteArray(message)

    fun checkEncode() {
        val array = ByteArray(bytes.size)
        codec.encodeToArray(message, array, 0, array.size, null)
        assertContentEquals(bytes, array, "array, $message")

        val buffer = Buffer()
        codec.encodeToBuffer(message, buffer, null)
        assertContentEquals(bytes, buffer.readByteArray(), "buffer, $message")

        val chunks = ByteArrayChunkSink(ByteArray(bytes.size))
        codec.encodeToChunks(message, chunks, null)
        assertEquals(0, chunks.remaining, "chunks, $message")
        assertContentEquals(bytes, chunks.array, "chunks, $message")
    }

    fun checkDecode(kind: ReaderKind) {
        val decoded = kind.decode(codec, bytes)
        assertEquals(message, decoded, kind.name)
        assertContentEquals(bytes, codec.encodeToByteArray(decoded), kind.name)
    }

    fun checkNativeEncode(encode: (ProtoMessageCodec<M, *>, M) -> ByteArray) {
        assertContentEquals(bytes, encode(codec, message))
    }

    fun checkNativeDecode(decode: (ProtoMessageCodec<M, *>) -> M) {
        val decoded = decode(codec)
        assertEquals(message, decoded)
        assertContentEquals(bytes, codec.encodeToByteArray(decoded))
    }
}

internal enum class ReaderKind(private val segmentSize: Int? = null) {
    ARRAY,
    BUFFER,
    BUFFER_1(1),
    BUFFER_3(3),
    BUFFER_7(7),
    BUFFER_1000(1000),
    CHUNKS;

    fun <T : Any> decode(
        codec: ProtoMessageCodec<T, *>,
        bytes: ByteArray,
        config: ProtoConfig? = null,
    ): T = when (this) {
        ARRAY -> {
            codec.decodeFromArray(bytes, 0, bytes.size, config)
        }

        CHUNKS -> {
            val source = ByteArrayChunkSource(bytes)
            val decoded = codec.decodeFromChunks(source, config)
            assertEquals(0, source.remaining, name)
            decoded
        }
        else -> {
            val buffer = segmentSize?.let { bufferOf(bytes, it) } ?: Buffer().apply { write(bytes) }
            val decoded = codec.decodeFromBuffer(buffer, config)
            assertEquals(0L, buffer.size, name)
            decoded
        }
    }
}

internal fun codecCases(): List<CodecCase<*>> = listOf(
    CodecCase(AllPrimitivesInternal.CODEC, AllPrimitives {
        int32 = -123
        int64 = Long.MAX_VALUE
        uint32 = UInt.MAX_VALUE
        uint64 = ULong.MAX_VALUE
        sint32 = -456
        sint64 = Long.MIN_VALUE
        fixed32 = UInt.MAX_VALUE
        fixed64 = ULong.MAX_VALUE
        sfixed32 = Int.MIN_VALUE
        sfixed64 = Long.MIN_VALUE
        bool = true
        float = 1.25f
        double = -42.5
        string = "codec ü 世界 🙂"
        bytes = byteArrayOf(0, 1, -1).asByteString()
        requiredString = "required"
        requiredBytes = byteArrayOf(7).asByteString()
    }),
    CodecCase(AllPrimitivesInternal.CODEC, AllPrimitives {
        bytes = ByteArray(1024 * 1024) { it.toByte() }.asByteString()
    }),
    CodecCase(RepeatedInternal.CODEC, Repeated {
        listInt32 = listOf(-1, 0, 127, Int.MAX_VALUE)
        listInt32Packed = listOf(-1, 0, 128)
        listFixed32 = listOf(1u, UInt.MAX_VALUE)
        listFixed32Packed = listOf(1u, UInt.MAX_VALUE)
        listString = listOf("one", "two")
        listMessage = listOf(Repeated.Other { a = 3 }, Repeated.Other { a = -4 })
    }),
    CodecCase(TestMapInternal.CODEC, TestMap {
        primitives = mapOf("one" to 1, "two" to 2)
        messages = mapOf(1 to PresenceCheck { requiredPresence = 7 })
    }),
    CodecCase(NestedOuterInternal.CODEC, NestedOuter {
        deep = NestedOuter.Inner.SuperInner.DuperInner.EvenMoreInner.CantBelieveItsSoInner { num = 42 }
    }),
    CodecCase(WithGroupsInternal.CODEC, WithGroups {
        firstgroup = WithGroups.FirstGroup { value = 23u }
        secondgroup = listOf(WithGroups.SecondGroup { value = "second" })
    }),
    CodecCase(
        UnknownFieldsSubsetInternal.CODEC,
        UnknownFieldsSubsetInternal.CODEC.decodeFromByteArray(
            UnknownFieldsAllInternal.CODEC.encodeToByteArray(unknownFieldsAll()),
        ),
    ),
)

/** A message with fields of each wire type that [UnknownFieldsSubset] doesn't have. */
private fun unknownFieldsAll(): UnknownFieldsAll = UnknownFieldsAll {
    field1 = 1
    intMissing = 99
    sint64Missing = -7
    fixed32Missing = 7u
    fixed64Missing = 8uL
    stringMissing = "ü"
    bytesMissing = byteArrayOf(1, 2, 3).asByteString()
    repeatedIntMissing = listOf(1, -2, 300)
    allPrimitivesMissing = AllPrimitives { int32 = 5 }
}
