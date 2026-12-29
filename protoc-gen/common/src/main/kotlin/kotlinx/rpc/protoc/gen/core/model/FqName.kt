/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.protoc.gen.core.model

sealed interface FqName {
    val simpleName: String
    val parent: FqName

    data class Declaration(
        override val simpleName: String,
        override val parent: FqName,
    ) : FqName {
        override fun toString(): String {
            return fullName()
        }
    }

    // can only be top level
    data class TopLevelExtensionFunctionOrProperty(
        override val simpleName: String,
        override val parent: Package,
    ) : FqName {
        override fun toString(): String {
            return fullName()
        }
    }

    class Package private constructor(
        override val simpleName: String,
        parent: Package? = null,
    ) : FqName {
        override val parent: FqName = parent ?: this

        override fun equals(other: Any?): Boolean {
            return other is Package && other.simpleName == simpleName && (simpleName == "" || other.parent == parent)
        }

        override fun hashCode(): Int {
            if (simpleName.isEmpty()) {
                return simpleName.hashCode()
            }

            return parent.hashCode() * 31 + simpleName.hashCode()
        }

        override fun toString(): String {
            return fullName()
        }

        companion object {
            val Root = Package("")

            fun fromString(name: String): Package {
                return if (name.isEmpty()) {
                    Root
                } else {
                    Package(name.substringAfterLast(".", name), fromString(name.substringBeforeLast('.', "")))
                }
            }
        }
    }

    object Implicits {
        val Unit = fq("kotlin", "Unit")
        val Any = fq("kotlin", "Any")
        val String = fq("kotlin", "String")
        val Int = fq("kotlin", "Int")
        val Long = fq("kotlin", "Long")
        val Float = fq("kotlin", "Float")
        val Double = fq("kotlin", "Double")
        val Boolean = fq("kotlin", "Boolean")
        val List = fq("kotlin.collections", "List")
        val MutableList = fq("kotlin.collections", "MutableList")
        val Map = fq("kotlin.collections", "Map")
        val MutableMap = fq("kotlin.collections", "MutableMap")
        val Deprecated = fq("kotlin", "Deprecated")
        val DeprecationLevel = fq("kotlin", "DeprecationLevel")
        val OptIn = fq("kotlin", "OptIn")
        val SubclassOptInRequired = fqDec("kotlin", "SubclassOptInRequired")
        val Suppress = fq("kotlin", "Suppress")
    }

    object Annotations {
        val ExperimentalRpcApi = fqDec("kotlinx.rpc.internal.utils", "ExperimentalRpcApi")
        val InternalRpcApi = fqDec("kotlinx.rpc.internal.utils", "InternalRpcApi")
        val InternalForSubclassingRpcApi = fqDec("kotlinx.rpc.internal.utils", "InternalForSubclassingRpcApi")
        val Grpc = fqDec("kotlinx.rpc.grpc.annotations", "Grpc")
        val GrpcMethod = fqDec("kotlinx.rpc.grpc.annotations", "Grpc.Method")
        val GeneratedProtoMessage = fqDec("kotlinx.protobuf.internal", "GeneratedProtoMessage")
        val GeneratedProtoEnum = fqDec("kotlinx.protobuf.internal", "GeneratedProtoEnum")
        val GeneratedProtoOneOfCase = fqDec("kotlinx.protobuf.internal", "GeneratedProtoOneOfCase")
        val GeneratedProtoDeclaration = fqDec("kotlinx.protobuf.internal", "GeneratedProtoDeclaration")
        val GeneratedProtoOneOfs = fqDec("kotlinx.protobuf.internal", "GeneratedProtoOneOfs")
    }

    object RpcClasses {
        val InternalMessage = fqDec("kotlinx.protobuf.internal", "InternalMessage")
        val InternalPresenceObject = fqDec("kotlinx.protobuf.internal", "InternalPresenceObject")
        val ProtoDescriptor = fqDec("kotlinx.protobuf.internal", "ProtoDescriptor")
        val ProtoExtensionDescriptor = fqDec("kotlinx.protobuf", "ProtoExtensionDescriptor")
        val InternalExtensionDescriptor = fqDec("kotlinx.protobuf.internal", "InternalExtensionDescriptor")
        val ExtensionValue = fqDec("kotlinx.protobuf.internal", "ExtensionValue")
        val ExtensionDecodeContext = fqDec("kotlinx.protobuf.internal", "ExtensionDecodeContext")
        val WireEncoder = fqDec("kotlinx.protobuf.internal", "WireEncoder")
        val WireDecoder = fqDec("kotlinx.protobuf.internal", "WireDecoder")
        val MsgFieldDelegate = fqDec("kotlinx.protobuf.internal", "MsgFieldDelegate")
        val GrpcMarshaller = fqDec("kotlinx.rpc.grpc.marshaller", "GrpcMarshaller")
        val ProtoGrpcMarshaller = fqDec("kotlinx.protobuf.internal", "ProtoGrpcMarshaller")
        val WireTag = fqDec("kotlinx.protobuf.internal", "WireTag")
        val ProtobufException = fqDec("kotlinx.protobuf", "ProtobufException")
        val ProtobufDecodingException = fqDec("kotlinx.protobuf", "ProtobufDecodingException")
        val GrpcMarshallerConfig = fqDec("kotlinx.rpc.grpc.marshaller", "GrpcMarshallerConfig")
        val ProtoConfig = fqDec("kotlinx.protobuf", "ProtoConfig")
        val WireSize = fqDec("kotlinx.protobuf.internal", "WireSize")
        val WireType = fqDec("kotlinx.protobuf.internal", "WireType")
        val IntArrayList = fqDec("kotlinx.protobuf.internal", "IntArrayList")
        val LongArrayList = fqDec("kotlinx.protobuf.internal", "LongArrayList")
        val UIntArrayList = fqDec("kotlinx.protobuf.internal", "UIntArrayList")
        val ULongArrayList = fqDec("kotlinx.protobuf.internal", "ULongArrayList")
        val FloatArrayList = fqDec("kotlinx.protobuf.internal", "FloatArrayList")
        val DoubleArrayList = fqDec("kotlinx.protobuf.internal", "DoubleArrayList")
        val BooleanArrayList = fqDec("kotlinx.protobuf.internal", "BooleanArrayList")
        val WireType_END_GROUP = WireType.nested("END_GROUP")
        val WireType_LENGTH_DELIMITED = WireType.nested("LENGTH_DELIMITED")
        val WireType_VARINT = WireType.nested("VARINT")
        val WireType_FIXED32 = WireType.nested("FIXED32")
        val WireType_START_GROUP = WireType.nested("START_GROUP")
        val WireType_FIXED64 = WireType.nested("FIXED64")
    }

    object Wkt {
        const val PACKAGE_NAME = "com.google.protobuf.kotlinx"

        // any.proto
        val Any = fqDec(PACKAGE_NAME, "Any")

        // api.proto
        val Api = fqDec(PACKAGE_NAME, "Api")
        val Method = fqDec(PACKAGE_NAME, "Method")
        val Mixin = fqDec(PACKAGE_NAME, "Mixin")

        // duration.proto
        val Duration = fqDec(PACKAGE_NAME, "Duration")

        // empty.proto
        val Empty = fqDec(PACKAGE_NAME, "Empty")

        // field_mask.proto
        val FieldMask = fqDec(PACKAGE_NAME, "FieldMask")

        // source_context.proto
        val SourceContext = fqDec(PACKAGE_NAME, "SourceContext")

        // struct.proto
        val Struct = fqDec(PACKAGE_NAME, "Struct")
        val Value = fqDec(PACKAGE_NAME, "Value")
        val ListValue = fqDec(PACKAGE_NAME, "ListValue")
        val NullValue = fqDec(PACKAGE_NAME, "NullValue")

        // timestamp.proto
        val Timestamp = fqDec(PACKAGE_NAME, "Timestamp")

        // type.proto
        val Type = fqDec(PACKAGE_NAME, "Type")
        val Field = fqDec(PACKAGE_NAME, "Field")
        val Enum = fqDec(PACKAGE_NAME, "Enum")
        val EnumValue = fqDec(PACKAGE_NAME, "EnumValue")
        val Option = fqDec(PACKAGE_NAME, "Option")
        val Syntax = fqDec(PACKAGE_NAME, "Syntax")

        // wrappers.proto
        val DoubleValue = fqDec(PACKAGE_NAME, "DoubleValue")
        val FloatValue = fqDec(PACKAGE_NAME, "FloatValue")
        val Int64Value = fqDec(PACKAGE_NAME, "Int64Value")
        val UInt64Value = fqDec(PACKAGE_NAME, "UInt64Value")
        val Int32Value = fqDec(PACKAGE_NAME, "Int32Value")
        val UInt32Value = fqDec(PACKAGE_NAME, "UInt32Value")
        val BoolValue = fqDec(PACKAGE_NAME, "BoolValue")
        val StringValue = fqDec(PACKAGE_NAME, "StringValue")
        val BytesValue = fqDec(PACKAGE_NAME, "BytesValue")

        // descriptor.proto
        val FileDescriptorSet = fqDec(PACKAGE_NAME, "FileDescriptorSet")
        val FileDescriptorProto = fqDec(PACKAGE_NAME, "FileDescriptorProto")
        val DescriptorProto = fqDec(PACKAGE_NAME, "DescriptorProto")
        val ExtensionRangeOptions = fqDec(PACKAGE_NAME, "ExtensionRangeOptions")
        val FieldDescriptorProto = fqDec(PACKAGE_NAME, "FieldDescriptorProto")
        val OneofDescriptorProto = fqDec(PACKAGE_NAME, "OneofDescriptorProto")
        val EnumDescriptorProto = fqDec(PACKAGE_NAME, "EnumDescriptorProto")
        val EnumValueDescriptorProto = fqDec(PACKAGE_NAME, "EnumValueDescriptorProto")
        val ServiceDescriptorProto = fqDec(PACKAGE_NAME, "ServiceDescriptorProto")
        val MethodDescriptorProto = fqDec(PACKAGE_NAME, "MethodDescriptorProto")
        val FileOptions = fqDec(PACKAGE_NAME, "FileOptions")
        val MessageOptions = fqDec(PACKAGE_NAME, "MessageOptions")
        val FieldOptions = fqDec(PACKAGE_NAME, "FieldOptions")
        val OneofOptions = fqDec(PACKAGE_NAME, "OneofOptions")
        val EnumOptions = fqDec(PACKAGE_NAME, "EnumOptions")
        val EnumValueOptions = fqDec(PACKAGE_NAME, "EnumValueOptions")
        val ServiceOptions = fqDec(PACKAGE_NAME, "ServiceOptions")
        val MethodOptions = fqDec(PACKAGE_NAME, "MethodOptions")
        val UninterpretedOption = fqDec(PACKAGE_NAME, "UninterpretedOption")
        val FeatureSet = fqDec(PACKAGE_NAME, "FeatureSet")
        val FeatureSetDefaults = fqDec(PACKAGE_NAME, "FeatureSetDefaults")
        val SourceCodeInfo = fqDec(PACKAGE_NAME, "SourceCodeInfo")
        val GeneratedCodeInfo = fqDec(PACKAGE_NAME, "GeneratedCodeInfo")
        val Edition = fqDec(PACKAGE_NAME, "Edition")
        val SymbolVisibility = fqDec(PACKAGE_NAME, "SymbolVisibility")
    }

    object KotlinLibs {
        val Buffer = fqDec("kotlinx.io", "Buffer")
        val Source = fqDec("kotlinx.io", "Source")
        val ByteString = fqDec("kotlinx.io.bytestring", "ByteString")
        val Flow = fqDec("kotlinx.coroutines.flow", "Flow")
        val JvmInline = fqDec("kotlin.jvm", "JvmInline")
    }

    object TopLevelFP {
        val protoToString = fqFuncOrProp("kotlinx.protobuf.internal", "protoToString")
        val mapToIntArrayList = fqFuncOrProp("kotlinx.protobuf.internal", "mapToIntArrayList")
        val checkForPlatformEncodeException = fqFuncOrProp("kotlinx.protobuf.internal", "checkForPlatformEncodeException")
        val checkForPlatformDecodeException = fqFuncOrProp("kotlinx.protobuf.internal", "checkForPlatformDecodeException")
        val byteStringIsNotEmpty = fqFuncOrProp("kotlinx.io.bytestring", "isNotEmpty")
        val cast = fqFuncOrProp("kotlin.reflect", "cast")
    }
}

fun FqName.nested(name: String): FqName.Declaration = FqName.Declaration(name, this)

fun FqName.suffixed(suffix: String): FqName.Declaration = FqName.Declaration("$simpleName$suffix", parent)

fun FqName.fullName(classSuffix: String = ""): String {
    val parentName = parent
    val name = if (this is FqName.Declaration) "$simpleName$classSuffix" else simpleName
    return when {
        parentName == this -> name
        else -> {
            val fullParentName = parentName.fullName(classSuffix)
            if (fullParentName.isEmpty()) {
                name
            } else {
                "$fullParentName.$name"
            }
        }
    }
}

fun FqName.packageName(): FqName.Package {
    return when (this) {
        is FqName.Package -> this
        is FqName.TopLevelExtensionFunctionOrProperty -> parent
        is FqName.Declaration -> parent.packageName()
    }
}

fun FqName.Package.importPath(entity: String): String =
    if (this == FqName.Package.Root) entity else "${fullName()}.$entity"

fun FqName.topLevelFP(name: String): FqName.TopLevelExtensionFunctionOrProperty =
    FqName.TopLevelExtensionFunctionOrProperty(name, packageName())

internal fun FqName.fullNestedNameAsList(): List<String> {
    return when (val parentName = parent) {
        is FqName.Package -> listOf(simpleName)
        this -> listOf(simpleName)
        else -> {
            val fullParentName = parentName.fullNestedNameAsList()
            if (fullParentName.isEmpty()) {
                listOf(simpleName)
            } else {
                fullParentName + simpleName
            }
        }
    }
}

internal fun String.asParentsAndSimpleName(): Pair<List<String>, String> =
    split(".").takeIf { it.size > 1 }?.run { dropLast(1) to last() }
        ?: (emptyList<String>() to this)

fun fq(packages: String): FqName.Package {
    return FqName.Package.fromString(packages)
}

fun fqFuncOrProp(packages: String, name: String): FqName.TopLevelExtensionFunctionOrProperty {
    return FqName.TopLevelExtensionFunctionOrProperty(name, fq(packages))
}

fun fq(packages: String, classes: String): FqName {
    return classFq(classes.split(".").filter { it.isNotBlank() }, packages)
}

fun fqDec(packages: String, classes: String): FqName.Declaration {
    require(classes.isNotBlank()) { "Classes name must not be blank" }

    return fq(packages, classes) as FqName.Declaration
}

private fun classFq(parts: List<String>, packages: String): FqName {
    if (parts.isEmpty()) {
        return FqName.Package.fromString(packages)
    }

    return FqName.Declaration(parts.last(), classFq(parts.dropLast(1), packages))
}
