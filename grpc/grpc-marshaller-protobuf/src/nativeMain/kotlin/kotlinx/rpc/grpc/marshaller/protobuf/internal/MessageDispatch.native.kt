/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

@file:OptIn(ExperimentalForeignApi::class)

package kotlinx.rpc.grpc.marshaller.protobuf.internal

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.plus
import kotlinx.protobuf.ProtoConfig
import kotlinx.protobuf.internal.ProtoMessageCodec
import kotlinx.protobuf.internal.decodeNativeMemoryInto
import kotlinx.protobuf.internal.encodeToNativeMemory
import kotlinx.rpc.grpc.marshaller.GrpcMessageReader
import kotlinx.rpc.grpc.marshaller.GrpcMessageWriter
import kotlinx.rpc.grpc.marshaller.internal.NativeBufferMessageReader
import kotlinx.rpc.grpc.marshaller.internal.NativeBufferMessageWriter
import kotlinx.rpc.grpc.marshaller.internal.UnsafeGrpcMessageReaderOperations
import kotlinx.rpc.grpc.marshaller.internal.UnsafeGrpcMessageWriterOperations
import kotlinx.rpc.grpc.marshaller.protobuf.ProtobufEncodedMessage

private val EMPTY_BYTES: ByteArray = ByteArray(0)

internal actual fun <T : Any> ProtobufEncodedMessage<T>.encodeTo(writer: GrpcMessageWriter): Unit {
    if (writer !is NativeBufferMessageWriter) {
        encodeToCommon(writer)
        return
    }
    if (size == 0) {
        codec.encodeToArray(value, EMPTY_BYTES, 0, 0, config)
        return
    }
    UnsafeGrpcMessageWriterOperations.writeToTail(writer, size) { pointer, start, end ->
        codec.encodeToNativeMemory(value, (pointer + start)!!, end - start, config)
        end - start
    }
}

internal actual fun <T : Any> decodeMessage(
    codec: ProtoMessageCodec<T, *>,
    reader: GrpcMessageReader,
    config: ProtoConfig?,
): T {
    if (reader !is NativeBufferMessageReader) {
        return decodeMessageCommon(codec, reader, config)
    }
    if (reader.remaining == 0) {
        reader.checkOpen()
        return codec.decodeFromArray(EMPTY_BYTES, 0, 0, config)
    }
    val target = codec.newDecodeTarget()
    UnsafeGrpcMessageReaderOperations.readFromHead(reader) { pointer, start, end ->
        codec.decodeNativeMemoryInto(target, (pointer + start)!!, end - start, config)
        end - start
    }
    return codec.decodedValue(target)
}
