/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.protobuf.benchmark

import kotlinx.io.Buffer
import kotlinx.io.bytestring.ByteString
import kotlinx.protobuf.ProtoCodec
import kotlinx.rpc.grpc.marshaller.GrpcEncodedMessage
import kotlinx.rpc.grpc.marshaller.GrpcMarshaller
import kotlinx.rpc.grpc.marshaller.GrpcMessageReader
import kotlinx.rpc.grpc.marshaller.protobuf.ProtobufGrpcMarshaller

/**
 * One message, its codec and marshaller, and its encoded bytes.
 *
 * A benchmark can call the functions on a `BenchmarkCase<*>`.
 */
class BenchmarkCase<T : Any>(
    val codec: ProtoCodec<T>,
    private val marshaller: GrpcMarshaller<T>,
    private val message: T,
) {
    val bytes: ByteArray = codec.encodeToByteArray(message)
    private val buffer: Buffer = Buffer().apply { write(bytes) }

    fun encodeToByteArray(): ByteArray = codec.encodeToByteArray(message)

    fun encodeToBuffer(): Buffer = Buffer().also { codec.encodeToSink(message, it) }

    fun prepare(): GrpcEncodedMessage = marshaller.prepare(message)

    fun decode(reader: GrpcMessageReader): Any? = marshaller.decode(reader)

    fun decodeFromByteArray(): Any? = codec.decodeFromByteArray(bytes)

    // Buffer.copy() shares the segments of the buffer, so the copy doesn't copy the bytes.
    fun decodeFromBuffer(): Any? = codec.decodeFromSource(buffer.copy())
}

const val SCALARS = "scalars"
const val UNKNOWN_FIELDS = "unknownFields"
const val STRINGS = "strings"
const val BLOB = "blob"
const val PACKED = "packed"
const val PACKED_BOOLS = "packedBools"
const val TREE = "tree"
const val LARGE = "large"

fun benchmarkCase(name: String): BenchmarkCase<*> = when (name) {
    SCALARS -> BenchmarkCase(Scalars.codec, ProtobufGrpcMarshaller(ScalarsInternal.CODEC), scalars(1))
    UNKNOWN_FIELDS -> unknownFieldsCase()
    STRINGS -> BenchmarkCase(Strings.codec, ProtobufGrpcMarshaller(StringsInternal.CODEC), strings())
    BLOB -> BenchmarkCase(
        Blob.codec,
        ProtobufGrpcMarshaller(BlobInternal.CODEC),
        Blob { payload = byteString(64 * 1024) },
    )
    PACKED -> BenchmarkCase(Packed.codec, ProtobufGrpcMarshaller(PackedInternal.CODEC), packed(1_000))
    PACKED_BOOLS -> BenchmarkCase(PackedBools.codec, ProtobufGrpcMarshaller(PackedBoolsInternal.CODEC), packedBools())
    TREE -> BenchmarkCase(Tree.codec, ProtobufGrpcMarshaller(TreeInternal.CODEC), tree(depth = 5, width = 3))
    LARGE -> BenchmarkCase(Large.codec, ProtobufGrpcMarshaller(LargeInternal.CODEC), large())
    else -> error("Unknown benchmark case: $name")
}

private fun unknownFieldsCase(): BenchmarkCase<ScalarsSubset> {
    val subset = ScalarsSubset.codec
    val withUnknownFields = subset.decodeFromByteArray(Scalars.codec.encodeToByteArray(scalars(1)))
    return BenchmarkCase(subset, ProtobufGrpcMarshaller(ScalarsSubsetInternal.CODEC), withUnknownFields)
}

fun scalars(seed: Int): Scalars = Scalars {
    smallInt = seed
    negativeInt = -seed - 1
    largeLong = Long.MAX_VALUE - seed
    unsignedInt = UInt.MAX_VALUE - seed.toUInt()
    unsignedLong = ULong.MAX_VALUE - seed.toULong()
    zigzagInt = -1_000_000 - seed
    zigzagLong = Long.MIN_VALUE + seed
    fixedInt = 0xCAFE_BABEu + seed.toUInt()
    fixedLong = 0xDEAD_BEEF_CAFE_BABEuL + seed.toULong()
    signedFixedInt = Int.MIN_VALUE + seed
    signedFixedLong = -seed.toLong()
    ratio = seed / 3.0f
    amount = seed * 1.5e10
    flag = seed % 2 == 0
}

private fun strings(): Strings = Strings {
    ascii = List(100) { index -> "ascii-string-number-$index-".padEnd(32, 'x') }
    unicode = List(100) { index -> "Grüße, 你好, привет, 🙂 #$index" }
}

private fun packed(count: Int): Packed = Packed {
    varints = List(count) { index -> index * 1_000 }
    zigzags = List(count) { index -> -index * 1_000_000L }
    fixeds = List(count) { index -> index.toUInt() * 7u }
    doubles = List(count) { index -> index * 0.25 }
}

private fun packedBools(): PackedBools = PackedBools {
    flags = List(1_000) { index -> index % 2 == 0 }
    moreFlags = List(1_000) { index -> index % 3 == 0 }
}

private fun tree(depth: Int, width: Int): Tree = Tree {
    name = "node-$depth"
    this.depth = depth
    children = if (depth == 0) {
        emptyList()
    } else {
        List(width) { tree(depth - 1, width) }
    }
}

// About 1 MiB, so that the encoded message has many buffer segments.
private fun large(): Large = Large {
    rows = List(10_000) { index -> scalars(index) }
    names = List(1_000) { index -> "name-$index" }
    blob = byteString(256 * 1024)
}

private fun byteString(size: Int): ByteString = ByteString(ByteArray(size) { index -> (index * 31).toByte() })
