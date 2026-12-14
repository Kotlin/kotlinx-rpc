/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.marshaller.protobuf

import kotlinx.protobuf.ProtoConfig
import kotlinx.rpc.grpc.marshaller.GrpcMarshaller
import kotlinx.rpc.grpc.marshaller.GrpcMarshallerConfig
import kotlinx.rpc.internal.utils.ExperimentalRpcApi

/**
 * Returns this Protobuf configuration in the form that [GrpcMarshaller.prepare] and [GrpcMarshaller.decode] accept.
 */
@ExperimentalRpcApi
public fun ProtoConfig.asGrpcMarshallerConfig(): GrpcMarshallerConfig = ProtobufGrpcMarshallerConfig(this)

internal class ProtobufGrpcMarshallerConfig(val protoConfig: ProtoConfig) : GrpcMarshallerConfig

internal fun GrpcMarshallerConfig?.asProtoConfig(): ProtoConfig? = (this as? ProtobufGrpcMarshallerConfig)?.protoConfig
