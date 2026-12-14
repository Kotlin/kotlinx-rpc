/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.marshaller.protobuf

import kotlinx.protobuf.internal.protoCodecOrNull
import kotlinx.rpc.grpc.marshaller.GrpcMarshaller
import kotlinx.rpc.grpc.marshaller.GrpcMarshallerResolver
import kotlinx.rpc.internal.utils.ExperimentalRpcApi
import kotlin.reflect.KClass
import kotlin.reflect.KType

/** Resolves gRPC marshallers for generated Protobuf messages. */
@ExperimentalRpcApi
public object ProtobufGrpcMarshallerResolver : GrpcMarshallerResolver {
    /** Returns a marshaller for [kType], or `null` if the type has no Protobuf codec. */
    public override fun resolveOrNull(kType: KType): GrpcMarshaller<*>? {
        val kClass = kType.classifier as? KClass<*> ?: return null
        val codec = protoCodecOrNull(kClass) ?: return null
        return ProtobufGrpcMarshaller(codec)
    }
}
