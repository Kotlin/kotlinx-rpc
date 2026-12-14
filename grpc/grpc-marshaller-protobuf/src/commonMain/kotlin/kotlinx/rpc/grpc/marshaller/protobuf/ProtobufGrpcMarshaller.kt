/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.marshaller.protobuf

import kotlinx.protobuf.ProtoConfig
import kotlinx.protobuf.ProtobufEncodingException
import kotlinx.protobuf.internal.ProtoChunkSink
import kotlinx.protobuf.internal.ProtoMessageCodec
import kotlinx.rpc.grpc.marshaller.GrpcEncodedMessage
import kotlinx.rpc.grpc.marshaller.GrpcMarshaller
import kotlinx.rpc.grpc.marshaller.GrpcMarshallerConfig
import kotlinx.rpc.grpc.marshaller.GrpcMessageReader
import kotlinx.rpc.grpc.marshaller.GrpcMessageWriter
import kotlinx.rpc.grpc.marshaller.protobuf.internal.decodeMessage
import kotlinx.rpc.grpc.marshaller.protobuf.internal.encodeTo
import kotlinx.rpc.internal.utils.InternalRpcApi

@InternalRpcApi
public class ProtobufGrpcMarshaller<T : Any>(
    private val codec: ProtoMessageCodec<T, *>,
) : GrpcMarshaller<T> {
    public override fun prepare(value: T, config: GrpcMarshallerConfig?): GrpcEncodedMessage =
        ProtobufEncodedMessage(codec, value, codec.encodedSize(value), config.asProtoConfig())

    public override fun decode(reader: GrpcMessageReader, config: GrpcMarshallerConfig?): T =
        decodeMessage(codec, reader, config.asProtoConfig())
}

internal class ProtobufEncodedMessage<T : Any>(
    val codec: ProtoMessageCodec<T, *>,
    val value: T,
    override val size: Int,
    val config: ProtoConfig?,
) : GrpcEncodedMessage, ProtoChunkSink {
    private lateinit var writer: GrpcMessageWriter

    override val chunkSinkName: String get() = writer::class.simpleName ?: "GrpcMessageWriter"
    override val remaining: Int get() = writer.remaining

    override fun write(bytes: ByteArray, startIndex: Int, endIndex: Int): Unit =
        writer.write(bytes, startIndex, endIndex)

    override fun writeTo(writer: GrpcMessageWriter): Unit {
        if (::writer.isInitialized) {
            throw ProtobufEncodingException(
                "GrpcEncodedMessage.writeTo was called more than once on the same protobuf message. " +
                    "GrpcMarshaller.prepare must return a fresh GrpcEncodedMessage for each call. " +
                    "Do not cache or reuse encoded messages.",
            )
        }
        this.writer = writer
        if (writer.remaining != size) {
            throw ProtobufEncodingException(
                "The writer has ${writer.remaining} bytes remaining, but the protobuf message size is $size.",
            )
        }
        encodeTo(writer)
    }
}
