/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.marshaller.protobuf.internal

import kotlinx.protobuf.ProtoConfig
import kotlinx.protobuf.internal.ProtoMessageCodec
import kotlinx.rpc.grpc.marshaller.GrpcMessageReader
import kotlinx.rpc.grpc.marshaller.GrpcMessageWriter
import kotlinx.rpc.grpc.marshaller.protobuf.ProtobufEncodedMessage

internal actual fun <T : Any> ProtobufEncodedMessage<T>.encodeTo(writer: GrpcMessageWriter): Unit =
    encodeToCommon(writer)

internal actual fun <T : Any> decodeMessage(
    codec: ProtoMessageCodec<T, *>,
    reader: GrpcMessageReader,
    config: ProtoConfig?,
): T = decodeMessageCommon(codec, reader, config)
