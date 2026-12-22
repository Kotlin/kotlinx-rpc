/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.protobuf.internal

import kotlinx.protobuf.ProtoConfig
import kotlinx.rpc.grpc.marshaller.GrpcMessageReader
import kotlinx.rpc.grpc.marshaller.GrpcMessageWriter

internal actual fun <T : Any> ProtoEncodedMessage<T>.encodeTo(writer: GrpcMessageWriter): Unit = encodeToCommon(writer)

internal actual fun <T : Any> decodeFrom(
    codec: ProtoMessageCodec<T, *>,
    reader: GrpcMessageReader,
    config: ProtoConfig?,
): T = decodeFromCommon(codec, reader, config)
