/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

// RUN_PIPELINE_TILL: BACKEND

// MODULE: main
// TOP_LEVEL_CLASS_NAMES_FOR_GENERATED_PROTOBUF_CLASSES_FILE: src/test/resources/protoNames/protoMessage.txt
// FILE: module_main_protoMessage.kt

@file:OptIn(InternalRpcApi::class, ExperimentalRpcApi::class)

package test.my_message

import kotlinx.protobuf.ProtoConfig
import kotlinx.protobuf.internal.GeneratedProtoMessage
import kotlinx.protobuf.internal.GeneratedProtoOneOfs
import kotlinx.protobuf.internal.InternalMessage
import kotlinx.protobuf.internal.ProtoDescriptor
import kotlinx.protobuf.internal.ProtoMessageCodec
import kotlinx.protobuf.internal.WireDecoder
import kotlinx.protobuf.internal.WireEncoder
import kotlinx.rpc.internal.utils.InternalRpcApi
import kotlinx.rpc.internal.utils.ExperimentalRpcApi
import kotlinx.rpc.grpc.marshaller.GrpcMarshaller
import kotlinx.rpc.grpc.marshaller.GrpcEncodedMessage
import kotlinx.rpc.grpc.marshaller.GrpcMessageReader
import kotlinx.rpc.grpc.marshaller.GrpcMarshallerConfig

// `text` and `code` are the members of the `oneof payload`
@GeneratedProtoMessage
interface MyMessage {
    val field: Int
    val optionalField: Int
    val text: String
    val code: Int
}

interface MyMessagePresence {
    val hasOptionalField: Boolean
    val hasText: Boolean
    val hasCode: Boolean
}

@GeneratedProtoOneOfs(names = ["payload"])
class MyMessageInternal : MyMessage.Builder {
    override var field: Int = 1

    override var optionalField: Int = 2

    override var text: String = ""

    override var code: Int = 0

    override fun clearOptionalField() {}

    override fun clearText() {}

    override fun clearCode() {}

    override fun clearPayload() {}

    private object PresenceIndices {
        const val optionalField = 0
        const val text = 1
        const val code = 2
    }

    object CODEC : ProtoMessageCodec<MyMessage, InternalMessage>() {
        override fun asInternal(value: MyMessage): InternalMessage = TODO()
        override fun newInternal(): InternalMessage = TODO()
        override fun encodeWith(message: InternalMessage, encoder: WireEncoder, config: ProtoConfig?): Unit = TODO()
        override fun decodeWith(message: InternalMessage, decoder: WireDecoder, config: ProtoConfig?): Unit = TODO()
    }

    object DESCRIPTOR : ProtoDescriptor<MyMessage> {
        override val fullName: String = "fullName"
        override val codec: ProtoMessageCodec<MyMessage, *> get() = CODEC
    }

    object MARSHALLER: GrpcMarshaller<MyMessage> {
        override fun prepare(value: MyMessage, config: GrpcMarshallerConfig?): GrpcEncodedMessage {
            TODO()
        }

        override fun decode(reader: GrpcMessageReader, config: GrpcMarshallerConfig?): MyMessage {
            TODO()
        }
    }
}

fun box(): String {
    val builder: MyMessage.Builder = MyMessageInternal()
    builder.clearOptionalField()
    builder.clearPayload()
    return "OK"
}
