/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.marshaller.protobuf

import kotlinx.protobuf.ProtoConfig
import kotlinx.protobuf.internal.InternalMessage
import kotlinx.protobuf.internal.ProtoMessageCodec
import kotlinx.protobuf.internal.WireDecoder
import kotlinx.protobuf.internal.WireEncoder
import kotlinx.rpc.grpc.marshaller.protobuf.internal.decodeMessage
import kotlinx.rpc.grpc.test.AllPrimitivesInternal
import kotlinx.rpc.grpc.marshaller.GrpcMessageReader
import kotlinx.rpc.grpc.marshaller.GrpcMessageWriter

internal fun encodeTo(writer: GrpcMessageWriter, block: (WireEncoder) -> Unit) {
    val codec = WireTestCodec(encode = block)
    val message = codec.newDecodeTarget()
    ProtobufEncodedMessage(codec, message, writer.remaining, null).writeTo(writer)
}

internal fun decodeFrom(reader: GrpcMessageReader, recursionLimit: Int, block: (WireDecoder) -> Unit) {
    val codec = WireTestCodec(decode = block)
    decodeMessage(codec, reader, ProtoConfig { this.recursionLimit = recursionLimit })
}

private class WireTestCodec(
    private val encode: (WireEncoder) -> Unit = {},
    private val decode: (WireDecoder) -> Unit = {},
) : ProtoMessageCodec<InternalMessage, InternalMessage>() {
    override fun asInternal(value: InternalMessage): InternalMessage = value
    override fun newInternal(): InternalMessage = AllPrimitivesInternal()
    override fun encodeWith(message: InternalMessage, encoder: WireEncoder, config: ProtoConfig?): Unit =
        encode(encoder)

    override fun decodeWith(message: InternalMessage, decoder: WireDecoder, config: ProtoConfig?): Unit =
        decode(decoder)
}
