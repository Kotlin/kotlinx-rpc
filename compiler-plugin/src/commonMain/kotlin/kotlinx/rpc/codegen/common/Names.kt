/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.codegen.common

import org.jetbrains.kotlin.name.ClassId
import org.jetbrains.kotlin.name.FqName
import org.jetbrains.kotlin.name.Name

object RpcClassId {
    val rpcMetaAnnotation = ClassId(FqName("kotlinx.rpc.annotations"), Name.identifier("RpcMeta"))
    val krpcAnnotation = ClassId(FqName("kotlinx.rpc.krpc.annotations"), Name.identifier("Krpc"))

    val grpcAnnotation = ClassId(FqName("kotlinx.rpc.grpc.annotations"), Name.identifier("Grpc"))
    val grpcMethodAnnotation = ClassId(FqName("kotlinx.rpc.grpc.annotations"), Name.identifier("Grpc.Method"))
    val withGrpcMarshallerAnnotation = ClassId(FqName("kotlinx.rpc.grpc.marshaller"), Name.identifier("WithGrpcMarshaller"))
    val grpcMarshaller = ClassId(FqName("kotlinx.rpc.grpc.marshaller"), Name.identifier("GrpcMarshaller"))
    val hasGrpcMarshaller = ClassId(FqName("kotlinx.rpc.grpc.marshaller"), Name.identifier("HasGrpcMarshaller"))

    val serializableAnnotation = ClassId(FqName("kotlinx.serialization"), Name.identifier("Serializable"))
    val serializationTransient = ClassId.topLevel(FqName("kotlinx.serialization.Transient"))

    val flow = ClassId(FqName("kotlinx.coroutines.flow"), Name.identifier("Flow"))
    val sharedFlow = ClassId(FqName("kotlinx.coroutines.flow"), Name.identifier("SharedFlow"))
    val stateFlow = ClassId(FqName("kotlinx.coroutines.flow"), Name.identifier("StateFlow"))

    val rpcService = ClassId(FqName("kotlinx.rpc"), Name.identifier("RpcService"))
    val rpcServiceDescriptor = ClassId(FqName("kotlinx.rpc.descriptor"), Name.identifier("RpcServiceDescriptor"))

    val rpcUnaryResponseCaller = ClassId(FqName("kotlinx.rpc"), Name.identifier("RpcUnaryResponseCaller"))
    val rpcFlowResponseCaller = ClassId(FqName("kotlinx.rpc"), Name.identifier("RpcFlowResponseCaller"))

    val rpcServiceStubFactory = ClassId(FqName("kotlinx.rpc"), Name.identifier("RpcServiceStubFactory"))
}

object RpcNames {
    val SERVICE_STUB_NAME: Name = Name.identifier("\$rpcServiceStub")

    val SERVICE_DESCRIPTOR_PROPERTY_NAME: Name = Name.identifier("descriptor")
    val SERVICE_FACTORY_PROPERTY_NAME: Name = Name.identifier("factory")

    val RPC_META_PROTOCOL_CLASS: Name = Name.identifier("protocolClass")
}

object ProtoClassId {
    internal const val INTERNAL_PACKAGE = "kotlinx.protobuf.internal"
    private val packageName = FqName(INTERNAL_PACKAGE)

    val protoMessageAnnotation = ClassId(packageName, Name.identifier("GeneratedProtoMessage"))
    val generatedProto = ClassId(FqName("kotlinx.protobuf"), Name.identifier("GeneratedProto"))
    val protoEnumAnnotation = ClassId(packageName, Name.identifier("GeneratedProtoEnum"))
    val protoOneOfCaseAnnotation = ClassId(packageName, Name.identifier("GeneratedProtoOneOfCase"))
    val protoOneOfsAnnotation = ClassId(packageName, Name.identifier("GeneratedProtoOneOfs"))
    val protoDescriptor = ClassId(packageName, Name.identifier("ProtoDescriptor"))
    val ClassId.builderClassId: ClassId get() = createNestedClassId(ProtoNames.MESSAGE_BUILDER_NAME)
}

object ProtoNames {
    val MESSAGE_BUILDER_NAME = Name.identifier("Builder")

    fun internalName(messageName: String): String {
        return messageName + "Internal"
    }

    fun presenceInterfaceName(messageName: String): String {
        return messageName + "Presence"
    }

    /** The `names` argument of the `GeneratedProtoOneOfs` annotation. */
    val ONE_OFS_NAMES_ARGUMENT = Name.identifier("names")
    val EXHAUSTIVE_ARGUMENT = Name.identifier("exhaustive")
    val UNRECOGNIZED_NAME = Name.identifier("UNRECOGNIZED")
    val ELSE_NAME = Name.identifier("Else")
    val NUMBER_NAME = Name.identifier("number")
    val ENTRIES_NAME = Name.identifier("entries")

    fun clearFunctionName(fieldOrOneOfName: String): Name {
        return Name.identifier("clear${fieldOrOneOfName.replaceFirstChar { it.uppercase() }}")
    }

    val DESCRIPTOR_NAME = Name.identifier("DESCRIPTOR")
    val MARSHALLER_NAME = Name.identifier("MARSHALLER")
    val INVOKE_NAME = Name.identifier("invoke")
    val INVOKE_ARG_NAME = Name.identifier("body")
    val INTERNAL_CHECK_REQUIRED_FIELDS_NAME = Name.identifier("checkRequiredFields")
}
