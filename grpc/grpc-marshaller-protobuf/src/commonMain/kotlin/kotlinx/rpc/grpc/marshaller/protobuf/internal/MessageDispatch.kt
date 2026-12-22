/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.marshaller.protobuf.internal

import kotlinx.protobuf.ProtoConfig
import kotlinx.protobuf.internal.ProtoChunkSource
import kotlinx.protobuf.internal.ProtoMessageCodec
import kotlinx.rpc.grpc.marshaller.GrpcMessageReader
import kotlinx.rpc.grpc.marshaller.GrpcMessageWriter
import kotlinx.rpc.grpc.marshaller.internal.BufferMessageReader
import kotlinx.rpc.grpc.marshaller.internal.BufferMessageWriter
import kotlinx.rpc.grpc.marshaller.internal.ByteArrayMessageReader
import kotlinx.rpc.grpc.marshaller.internal.ByteArrayMessageWriter
import kotlinx.rpc.grpc.marshaller.protobuf.ProtobufEncodedMessage

/**
 * Writes exactly `writer.remaining` bytes.
 * A platform can handle its own writer types and delegate all others to [encodeToCommon].
 */
internal expect fun <T : Any> ProtobufEncodedMessage<T>.encodeTo(writer: GrpcMessageWriter): Unit

/**
 * Consumes all remaining bytes of [reader].
 * A platform can handle its own reader types and delegate all others to [decodeMessageCommon].
 */
internal expect fun <T : Any> decodeMessage(
    codec: ProtoMessageCodec<T, *>,
    reader: GrpcMessageReader,
    config: ProtoConfig?,
): T

internal fun <T : Any> ProtobufEncodedMessage<T>.encodeToCommon(writer: GrpcMessageWriter): Unit {
    when (writer) {
        is ByteArrayMessageWriter -> {
            writer.writeDirect { array, start, end ->
                codec.encodeToArray(value, array, start, end, config)
            }
        }

        is BufferMessageWriter -> {
            writer.writeDirect { buffer ->
                codec.encodeToBuffer(value, buffer, config)
            }
        }

        else -> {
            codec.encodeToChunks(value, this, config)
        }
    }
}

internal fun <T : Any> decodeMessageCommon(
    codec: ProtoMessageCodec<T, *>,
    reader: GrpcMessageReader,
    config: ProtoConfig?,
): T = when (reader) {
    is ByteArrayMessageReader -> reader.readDirect { array, start, end ->
        codec.decodeFromArray(array, start, end, config)
    }

    is BufferMessageReader -> reader.readDirect { buffer -> codec.decodeFromBuffer(buffer, config) }
    else -> codec.decodeFromChunks(GrpcReaderChunkSource(reader), config)
}

private class GrpcReaderChunkSource(private val reader: GrpcMessageReader) : ProtoChunkSource {
    override val chunkSourceName: String get() = reader::class.simpleName ?: "GrpcMessageReader"
    override val remaining: Int get() = reader.remaining

    override fun readTo(bytes: ByteArray, startIndex: Int, endIndex: Int): Unit =
        reader.readTo(bytes, startIndex, endIndex)
}
