/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

// RUN_PIPELINE_TILL: FRONTEND

// MODULE: main
// WITHOUT_PROTOBUF_GRPC_MARSHALLER
// FILE: service.kt

import kotlinx.coroutines.flow.Flow
import kotlinx.rpc.grpc.annotations.Grpc
import test.compiler.plugin.SimpleMessage

@Grpc
interface MissingProtobufGrpcMarshallerService {
    <!MISSING_PROTOBUF_GRPC_MARSHALLER!>suspend fun request(value: SimpleMessage): String<!>

    <!MISSING_PROTOBUF_GRPC_MARSHALLER!>suspend fun response(): SimpleMessage<!>

    <!MISSING_PROTOBUF_GRPC_MARSHALLER!>suspend fun streamRequest(values: Flow<SimpleMessage>): String<!>

    <!MISSING_PROTOBUF_GRPC_MARSHALLER!>fun streamResponse(): Flow<SimpleMessage><!>

    suspend fun regular(value: String): String
}

/* GENERATED_FIR_TAGS: functionDeclaration, interfaceDeclaration, suspend */
