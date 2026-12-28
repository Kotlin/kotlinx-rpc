/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.protoc.gen.core

import com.google.protobuf.DescriptorProtos
import com.google.protobuf.Descriptors
import com.google.protobuf.compiler.PluginProtos.CodeGeneratorRequest
import kotlinx.rpc.protoc.gen.core.model.EnumDeclaration
import kotlinx.rpc.protoc.gen.core.model.FieldDeclaration
import kotlinx.rpc.protoc.gen.core.model.FieldType
import kotlinx.rpc.protoc.gen.core.model.FileDeclaration
import kotlinx.rpc.protoc.gen.core.model.FqName
import kotlinx.rpc.protoc.gen.core.model.MessageDeclaration
import kotlinx.rpc.protoc.gen.core.model.MethodDeclaration
import kotlinx.rpc.protoc.gen.core.model.Model
import kotlinx.rpc.protoc.gen.core.model.OneOfDeclaration
import kotlinx.rpc.protoc.gen.core.model.ServiceDeclaration
import kotlinx.rpc.protoc.gen.core.model.fullNestedNameAsList
import kotlinx.rpc.protoc.gen.core.model.packageName
import kotlin.Boolean
import kotlin.contracts.ExperimentalContracts
import kotlin.contracts.contract

private val nameCache = mutableMapOf<Descriptors.GenericDescriptor, FqName>()
private val modelCache = mutableMapOf<Descriptors.GenericDescriptor, Any>()
private val enumPrefixCache = mutableMapOf<Descriptors.EnumDescriptor, String?>()
private var camelCaseNames: Boolean = true
private var exhaustiveEnums: Boolean = true

/**
 * Converts a [CodeGeneratorRequest] into the protoc plugin [Model] of the protobuf.
 *
 * @return a [Model] instance containing a list of [FileDeclaration]s that represent
 *         the converted protobuf files.
 */
fun CodeGeneratorRequest.toModel(config: Config): Model {
    camelCaseNames = config.camelCaseNames
    exhaustiveEnums = config.generateExhaustiveEnums

    nameCache.clear()
    modelCache.clear()

    val protoFileMap = protoFileList.associateBy { it.name }
    val fileDescriptors = mutableMapOf<String, Descriptors.FileDescriptor>()

    val files = fileToGenerateList
        .filter { !config.ignoreFiles.contains(it) }
        .map { protoFileMap[it]!! }
        .map { protoFile -> protoFile.toDescriptor(protoFileMap, fileDescriptors) }

    // Build a lookup from proto fully-qualified names to Kotlin FqNames.
    // This must happen after all descriptors are resolved but before model building,
    // so that comment type references can be resolved during extraction.
    // Note: fileDescriptors includes transitive dependencies because toDescriptor()
    // recursively resolves and caches all dependency descriptors into this map.
    val protoNameMap = buildProtoNameMap(fileDescriptors.values)

    val nameTable = FqNameTable(config.platform)
    initNameTable(nameTable)

    return Model(files.map { it.toModel(nameTable, protoNameMap) }, nameTable).also { model ->
        val typeNames = nameCache
            .filterKeys {
                it !is Descriptors.FieldDescriptor &&
                        it !is Descriptors.MethodDescriptor &&
                        it !is Descriptors.FileDescriptor
            }
            .values
            .filterIsInstance<FqName.Declaration>()

        model.nameTable.registerAll(typeNames)
    }
}

private fun initNameTable(nameTable: FqNameTable) {
    nameTable.registerAll(
        FqName.RpcClasses.InternalMessage,
        FqName.RpcClasses.InternalPresenceObject,
        FqName.RpcClasses.ProtoDescriptor,
        FqName.RpcClasses.ProtoExtensionDescriptor,
        FqName.RpcClasses.InternalExtensionDescriptor,
        FqName.RpcClasses.ExtensionValue,
        FqName.RpcClasses.ExtensionDecodeContext,
        FqName.RpcClasses.WireEncoder,
        FqName.RpcClasses.WireDecoder,
        FqName.RpcClasses.MsgFieldDelegate,
        FqName.RpcClasses.GrpcMarshaller,
        FqName.RpcClasses.ProtoGrpcMarshaller,
        FqName.RpcClasses.WireTag,
        FqName.RpcClasses.ProtobufException,
        FqName.RpcClasses.ProtobufDecodingException,
        FqName.RpcClasses.ProtoConfig,
        FqName.RpcClasses.GrpcMarshallerConfig,
        FqName.RpcClasses.WireSize,
        FqName.RpcClasses.WireType,
        FqName.RpcClasses.WireType_END_GROUP,
        FqName.RpcClasses.WireType_LENGTH_DELIMITED,
        FqName.RpcClasses.WireType_VARINT,
        FqName.RpcClasses.WireType_FIXED32,
        FqName.RpcClasses.WireType_START_GROUP,
        FqName.RpcClasses.WireType_FIXED64,
        FqName.RpcClasses.IntArrayList,
        FqName.RpcClasses.LongArrayList,
        FqName.RpcClasses.UIntArrayList,
        FqName.RpcClasses.ULongArrayList,
        FqName.RpcClasses.FloatArrayList,
        FqName.RpcClasses.DoubleArrayList,
        FqName.RpcClasses.BooleanArrayList,

        FqName.Annotations.ExperimentalRpcApi,
        FqName.Annotations.InternalRpcApi,
        FqName.Annotations.InternalForSubclassingRpcApi,
        FqName.Annotations.Grpc,
        FqName.Annotations.GrpcMethod,
        FqName.Annotations.GeneratedProtoMessage,
        FqName.Annotations.GeneratedProtoEnum,
        FqName.Annotations.GeneratedProtoDeclaration,
        FqName.Annotations.GeneratedProtoOneOfs,

        FqName.KotlinLibs.Flow,
        FqName.KotlinLibs.Buffer,
        FqName.KotlinLibs.Source,
        FqName.KotlinLibs.ByteString,
        FqName.KotlinLibs.JvmInline,

        // WKT types
        FqName.Wkt.Any,
        FqName.Wkt.Api,
        FqName.Wkt.Method,
        FqName.Wkt.Mixin,
        FqName.Wkt.Duration,
        FqName.Wkt.Empty,
        FqName.Wkt.FieldMask,
        FqName.Wkt.SourceContext,
        FqName.Wkt.Struct,
        FqName.Wkt.Value,
        FqName.Wkt.ListValue,
        FqName.Wkt.NullValue,
        FqName.Wkt.Timestamp,
        FqName.Wkt.Type,
        FqName.Wkt.Field,
        FqName.Wkt.Enum,
        FqName.Wkt.EnumValue,
        FqName.Wkt.Option,
        FqName.Wkt.Syntax,
        FqName.Wkt.DoubleValue,
        FqName.Wkt.FloatValue,
        FqName.Wkt.Int64Value,
        FqName.Wkt.UInt64Value,
        FqName.Wkt.Int32Value,
        FqName.Wkt.UInt32Value,
        FqName.Wkt.BoolValue,
        FqName.Wkt.StringValue,
        FqName.Wkt.BytesValue,
        FqName.Wkt.FileDescriptorSet,
        FqName.Wkt.FileDescriptorProto,
        FqName.Wkt.DescriptorProto,
        FqName.Wkt.ExtensionRangeOptions,
        FqName.Wkt.FieldDescriptorProto,
        FqName.Wkt.OneofDescriptorProto,
        FqName.Wkt.EnumDescriptorProto,
        FqName.Wkt.EnumValueDescriptorProto,
        FqName.Wkt.ServiceDescriptorProto,
        FqName.Wkt.MethodDescriptorProto,
        FqName.Wkt.FileOptions,
        FqName.Wkt.MessageOptions,
        FqName.Wkt.FieldOptions,
        FqName.Wkt.OneofOptions,
        FqName.Wkt.EnumOptions,
        FqName.Wkt.EnumValueOptions,
        FqName.Wkt.ServiceOptions,
        FqName.Wkt.MethodOptions,
        FqName.Wkt.UninterpretedOption,
        FqName.Wkt.FeatureSet,
        FqName.Wkt.FeatureSetDefaults,
        FqName.Wkt.SourceCodeInfo,
        FqName.Wkt.GeneratedCodeInfo,
        FqName.Wkt.Edition,
        FqName.Wkt.SymbolVisibility,
    )
}

/**
 * Builds a map from proto fully-qualified type names to their Kotlin [FqName]s.
 * This covers all message types, enum types, and services across all resolved files
 * (including dependencies), enabling type reference resolution in proto comments.
 */
private fun buildProtoNameMap(files: Collection<Descriptors.FileDescriptor>): Map<String, FqName> {
    val result = mutableMapOf<String, FqName>()

    fun addMessage(descriptor: Descriptors.Descriptor) {
        result[descriptor.fullName] = descriptor.fqName()
        descriptor.nestedTypes.forEach { addMessage(it) }
        descriptor.enumTypes.forEach { result[it.fullName] = it.fqName() }
    }

    fun addFile(fd: Descriptors.FileDescriptor) {
        fd.messageTypes.forEach { addMessage(it) }
        fd.enumTypes.forEach { result[it.fullName] = it.fqName() }
        fd.services.forEach { result[it.fullName] = it.fqName() }
    }

    files.forEach { addFile(it) }

    return result
}

/**
 * Converts a [DescriptorProtos.FileDescriptorProto] instance to a [Descriptors.FileDescriptor],
 * resolving its dependencies.
 *
 * @param protoFileMap a map of file names to `FileDescriptorProto` objects which are available for resolution.
 * @param cache a mutable map that stores already resolved `FileDescriptor` objects by file name to prevent
 *  redundant computations.
 * @return the resolved `FileDescriptor` instance corresponding to this `FileDescriptorProto`.
 */
private fun DescriptorProtos.FileDescriptorProto.toDescriptor(
    protoFileMap: Map<String, DescriptorProtos.FileDescriptorProto>,
    cache: MutableMap<String, Descriptors.FileDescriptor>,
): Descriptors.FileDescriptor {
    if (cache.containsKey(name)) return cache[name]!!

    val dependencies = dependencyList.map { depName ->
        val depProto = protoFileMap[depName] ?: error("Missing dependency: $depName")
        depProto.toDescriptor(protoFileMap, cache)
    }.toTypedArray()

    val fileDescriptor = Descriptors.FileDescriptor.buildFrom(this, dependencies)
    cache[name] = fileDescriptor
    return fileDescriptor
}

/**
 * Returns the fully qualified name [FqName] of this descriptor, resolving it to the most specific
 * declaration or package name based on its type.
 *
 * Depending on the type of the descriptor, the fully qualified name is computed recursively,
 * using the containing type or file, and appropriately converting names.
 *
 * @return The fully qualified name represented as an instance of [FqName], specific to the descriptor's context.
 */
fun Descriptors.GenericDescriptor.fqName(): FqName {
    if (nameCache.containsKey(this)) {
        return nameCache[this]!!
    }

    val preserveName = KotlinKeywords.escapeIfKeyword(name)
    val upperName = if (camelCaseNames) name.simpleProtoNameToKotlin(CamelCaseFormat.UPPER_CAMEL) else preserveName
    val lowerName = if (camelCaseNames) name.simpleProtoNameToKotlin(CamelCaseFormat.LOWER_CAMEL) else preserveName

    val fqName = when (this) {
        is Descriptors.FileDescriptor -> FqName.Package.fromString(kotlinPackage())
        is Descriptors.Descriptor -> FqName.Declaration(upperName, containingType?.fqName() ?: file.fqName())
        is Descriptors.FieldDescriptor -> {
            FqName.Declaration(lowerName, containingType?.fqName() ?: file.fqName())
        }

        // the oneof is represented by its top-level `<Message><OneOf>Case` enum class,
        // with the (possibly nested) containing message names flattened: `OuterInnerKindCase`
        is Descriptors.OneofDescriptor -> {
            val container = containingType.fqName() as FqName.Declaration
            val flattenedContainer = container.fullNestedNameAsList().joinToString("")
            val caseName = if (camelCaseNames) {
                name.simpleProtoNameToKotlinRaw(CamelCaseFormat.UPPER_CAMEL)
            } else {
                name
            }
            FqName.Declaration("$flattenedContainer${caseName}Case", container.packageName())
        }
        is Descriptors.EnumDescriptor -> FqName.Declaration(upperName, containingType?.fqName() ?: file.fqName())
        is Descriptors.EnumValueDescriptor -> {
            val strippedName = type.enumValuePrefix()?.let { prefix -> name.removePrefix(prefix) } ?: name
            FqName.Declaration(KotlinKeywords.escapeIfKeyword(strippedName), type.fqName())
        }
        is Descriptors.ServiceDescriptor -> FqName.Declaration(upperName, file.fqName())
        is Descriptors.MethodDescriptor -> FqName.Declaration(lowerName, service?.fqName() ?: file.fqName())
        else -> error("Unknown generic descriptor: $this")
    }

    nameCache[this] = fqName

    return fqName
}

/**
 * Caches the `descriptor.toModel()` result in the [modelCache] to ensure that only a single object
 * per descriptor exists.
 */
private inline fun <D, reified T> D.cached(crossinline block: (D) -> T): T
        where D : Descriptors.GenericDescriptor, T : Any {
    if (modelCache.containsKey(this)) {
        return modelCache[this] as T
    }
    val declaration = block(this)
    modelCache[this] = declaration
    return declaration
}

private fun Descriptors.FileDescriptor.toModel(
    nameTable: FqNameTable,
    protoNameMap: Map<String, FqName>,
): FileDeclaration = cached {
    val resolver = ProtoTypeResolver(protoNameMap, `package`)
    val comments = Comments(extractComments(resolver), ObjectPath.empty)

    val ktPackage = FqName.Package.fromString(kotlinPackage())

    FileDeclaration(
        name = kotlinFileName(),
        packageName = ktPackage,
        dependencies = dependencies.map { it.toModel(nameTable, protoNameMap) }, // only for name resolution
        messageDeclarations = messageTypes.map {
            it.toModel(
                comments = comments + Paths.messageCommentPath + it.index,
                nameTable = nameTable,
            )
        },
        enumDeclarations = enumTypes.map { it.toModel(comments + Paths.enumCommentPath + it.index, nameTable) },
        serviceDeclarations = services.map { it.toModel(comments + Paths.serviceCommentPath + it.index, nameTable) },
        extensions = extensions.map { it.toModel(comments + Paths.extensionCommentPath + it.index, nameTable) },
        doc = listOfNotNull(
            (comments + Paths.syntaxCommentPath).get(),
            (comments + Paths.editionsCommentPath).get(),
            (comments + Paths.packageCommentPath).get()
        ),
        deprecated = options.deprecated,
        dec = this,
        internalExtensionDescriptorObject = internalExtensionDescriptorObjectName(),
    ).also {
        nameTable.register { it.internalExtensionDescriptorObject }
    }
}

private fun Descriptors.Descriptor.toModel(comments: Comments?, nameTable: FqNameTable): MessageDeclaration = cached {
    ensureCommentsPresent(fqName(), comments)

    // Presence indices are allocated in declaration order.
    // The members of one oneof get consecutive indices (in the oneof's declaration order),
    // so that setting a member can clear all sibling bits with a single range operation.
    var currPresenceIdx = 0
    val presenceIndices = mutableMapOf<Descriptors.FieldDescriptor, Int>()
    fields.forEach { field ->
        val oneOf = field.realContainingOneof
        when {
            oneOf != null -> {
                if (oneOf.fields.first() !in presenceIndices) {
                    oneOf.fields.forEach { member -> presenceIndices[member] = currPresenceIdx++ }
                }
            }

            field.hasPresence() -> presenceIndices[field] = currPresenceIdx++
        }
    }

    // all fields in declaration order, oneof members included (they are flat member properties)
    val allFields = fields.map {
        it.toModel(comments + Paths.messageFieldCommentPath + it.index, nameTable, presenceIdx = presenceIndices[it])
    }

    // get all oneof declarations that are not created from an optional in proto3 https://github.com/googleapis/api-linter/issues/1323
    // the members are resolved through the model cache, so they are the same objects as in [allFields].
    val oneOfs = oneofs
        .filter { it.fields[0].realContainingOneof != null }
        .map { it.toModel(comments, nameTable) }

    MessageDeclaration(
        name = fqName(),
        presenceMaskSize = currPresenceIdx,
        actualFields = allFields,
        oneOfDeclarations = oneOfs,
        enumDeclarations = enumTypes.map { it.toModel(comments + Paths.messageEnumCommentPath + it.index, nameTable) },
        nestedDeclarations = nestedTypes.map {
            it.toModel(
                comments = comments + Paths.messageMessageCommentPath + it.index,
                nameTable = nameTable,
            )
        },
        extensions = extensions.map { it.toModel(comments + Paths.messageExtensionCommentPath + it.index, nameTable) },
        doc = comments.get(),
        dec = this,
        deprecated = options.deprecated,
        // getting the (already cached) parent declaration.
        // it must be lazy as it is only available after full model conversion.
        parent = lazy { containingType?.toModel(null, nameTable) },
    ).also { declaration ->
        nameTable.register { declaration.companionName }
        nameTable.register { declaration.internalClassName }
        nameTable.register { declaration.builderClassName }
        nameTable.register { declaration.internalCompanionName }

        if (declaration.isUserFacing) {
            nameTable.register { declaration.defaultObjectRef }
        }

        if (declaration.isUserFacing && declaration.hasPresenceFieldsRecursive()) {
            nameTable.register { declaration.presenceInterfaceName }
        }
        if (declaration.presenceMaskSize != 0) {
            nameTable.register { declaration.presenceIndicesName }
        }

        if (declaration.isUserFacing && !declaration.isGroup) {
            nameTable.register { declaration.marshallerObjectName }
        }

        if (declaration.nonDefaultByteFields().isNotEmpty()) {
            nameTable.register { declaration.bytesDefaultsName }
        }
    }
}

@OptIn(ExperimentalContracts::class)
private fun ensureCommentsPresent(declaration: FqName, comments: Comments?) {
    contract {
        returns() implies (comments != null)
    }

    requireNotNull(comments) {
        "Comments are missing for message declaration: $declaration. " +
                "This likely because the lazy declaration value was access before the whole model was composed. " +
                "Check that you don't access lazy values during resolution."
    }
}

private fun Descriptors.FieldDescriptor.toModel(
    comments: Comments,
    nameTable: FqNameTable,
    presenceIdx: Int? = null,
): FieldDeclaration =
    cached {
        val rawName = if (camelCaseNames) {
            name.simpleProtoNameToKotlinRaw(CamelCaseFormat.LOWER_CAMEL)
        } else {
            name
        }

        FieldDeclaration(
            name = fqName().simpleName,
            rawName = rawName,
            type = modelType(nameTable),
            presenceIdx = presenceIdx,
            doc = comments.get(),
            dec = this,
            deprecated = options.deprecated,
            containingType = lazy { modelCache[containingType]!! as MessageDeclaration },
            extensionDescriptorName = extensionDescriptorName(),
            containingOneOf = lazy { realContainingOneof?.let { modelCache[it] as OneOfDeclaration } },
        ).apply {
            extensionDescriptorName?.let { nameTable.register(it) }
        }
    }

private fun Descriptors.OneofDescriptor.toModel(
    parentComments: Comments,
    nameTable: FqNameTable,
): OneOfDeclaration = cached {
    val rawName = if (camelCaseNames) name.simpleProtoNameToKotlinRaw(CamelCaseFormat.LOWER_CAMEL) else name

    OneOfDeclaration(
        name = KotlinKeywords.escapeIfKeyword(rawName),
        rawName = rawName,
        caseTypeName = fqName() as FqName.Declaration,
        // members must already be in the model cache (with their presence index), see Descriptor.toModel
        variants = fields.map { it.toModel(parentComments + Paths.messageFieldCommentPath + it.index, nameTable) },
        doc = (parentComments + Paths.messageOneOfCommentPath + index).get(),
        dec = this,
        containingType = lazy { modelCache[containingType]!! as MessageDeclaration },
    ).also { declaration ->
        nameTable.register { declaration.caseTypeName }
    }
}

private fun Descriptors.EnumDescriptor.toModel(comments: Comments?, nameTable: FqNameTable): EnumDeclaration = cached {
    ensureCommentsPresent(fqName(), comments)

    val entriesMap = mutableMapOf<Int, EnumDeclaration.Entry>()
    val aliases = mutableListOf<EnumDeclaration.Alias>()

    values.forEach { value ->
        if (entriesMap.containsKey(value.number)) {
            val original = entriesMap.getValue(value.number)
            aliases.add(value.toAliasModel(comments + Paths.enumValueCommentPath + value.index, original))
        } else {
            entriesMap[value.number] = value.toModel(comments + Paths.enumValueCommentPath + value.index)
        }
    }

    if (!options.allowAlias && aliases.isNotEmpty()) {
        error("Enum $fullName can't have aliases in current proto config: ${aliases.joinToString { it.name.simpleName }}")
    }

    EnumDeclaration(
        name = fqName(),
        originalEntries = entriesMap.values.toList(),
        aliases = aliases,
        doc = comments.get(),
        dec = this,
        deprecated = options.deprecated,
    ).also { declaration ->
        nameTable.register { declaration.companionName }
    }
}

private fun Descriptors.EnumValueDescriptor.toModel(comments: Comments): EnumDeclaration.Entry = cached {
    EnumDeclaration.Entry(
        name = fqName(),
        doc = comments.get(),
        dec = this,
        deprecated = options.deprecated,
    )
}

// no caching, as it would conflict with .toModel
private fun Descriptors.EnumValueDescriptor.toAliasModel(
    enumComments: Comments,
    original: EnumDeclaration.Entry,
): EnumDeclaration.Alias = cached {
    EnumDeclaration.Alias(
        name = fqName(),
        original = original,
        doc = enumComments.get(),
        dec = this,
        deprecated = options.deprecated,
    )
}

private fun Descriptors.ServiceDescriptor.toModel(comments: Comments, nameTable: FqNameTable): ServiceDeclaration =
    cached {
        ServiceDeclaration(
            name = fqName(),
            methods = methods.map { it.toModel(comments + Paths.serviceMethodCommentPath + it.index, nameTable) },
            dec = this,
            doc = comments.get(),
            deprecated = options.deprecated,
        )
    }

private fun Descriptors.MethodDescriptor.toModel(comments: Comments, nameTable: FqNameTable): MethodDeclaration =
    cached {
        MethodDeclaration(
            name = fqName().simpleName,
            inputType = lazy { inputType.toModel(null, nameTable) },
            outputType = lazy { outputType.toModel(null, nameTable) },
            dec = this,
            doc = comments.get(),
            deprecated = options.deprecated,
        )
    }

//// Type Conversion Extension ////

private fun Descriptors.FieldDescriptor.modelType(nameTable: FqNameTable): FieldType {
    @Suppress("WHEN_SUBJECT_CAN_BE_NULL_IN_JAVA") // can't
    val baseType = when (type) {
        Descriptors.FieldDescriptor.Type.DOUBLE -> FieldType.IntegralType.DOUBLE
        Descriptors.FieldDescriptor.Type.FLOAT -> FieldType.IntegralType.FLOAT
        Descriptors.FieldDescriptor.Type.INT64 -> FieldType.IntegralType.INT64
        Descriptors.FieldDescriptor.Type.UINT64 -> FieldType.IntegralType.UINT64
        Descriptors.FieldDescriptor.Type.INT32 -> FieldType.IntegralType.INT32
        Descriptors.FieldDescriptor.Type.FIXED64 -> FieldType.IntegralType.FIXED64
        Descriptors.FieldDescriptor.Type.FIXED32 -> FieldType.IntegralType.FIXED32
        Descriptors.FieldDescriptor.Type.BOOL -> FieldType.IntegralType.BOOL
        Descriptors.FieldDescriptor.Type.STRING -> FieldType.IntegralType.STRING
        Descriptors.FieldDescriptor.Type.BYTES -> FieldType.IntegralType.BYTES
        Descriptors.FieldDescriptor.Type.UINT32 -> FieldType.IntegralType.UINT32
        Descriptors.FieldDescriptor.Type.SFIXED32 -> FieldType.IntegralType.SFIXED32
        Descriptors.FieldDescriptor.Type.SFIXED64 -> FieldType.IntegralType.SFIXED64
        Descriptors.FieldDescriptor.Type.SINT32 -> FieldType.IntegralType.SINT32
        Descriptors.FieldDescriptor.Type.SINT64 -> FieldType.IntegralType.SINT64
        Descriptors.FieldDescriptor.Type.ENUM -> FieldType.Enum(lazy { enumType.toModel(null, nameTable) })
        Descriptors.FieldDescriptor.Type.MESSAGE -> FieldType.Message(lazy { messageType!!.toModel(null, nameTable) })
        Descriptors.FieldDescriptor.Type.GROUP -> FieldType.Message(lazy { messageType!!.toModel(null, nameTable) })
    }

    if (isMapField) {
        val keyType = messageType.findFieldByName("key").modelType(nameTable)
        val valType = messageType.findFieldByName("value").modelType(nameTable)
        val mapEntryDec = lazy { messageType.toModel(null, nameTable) }
        val mapEntry = FieldType.Map.Entry(mapEntryDec, keyType, valType)
        return FieldType.Map(mapEntry)
    }

    if (isRepeated) {
        return FieldType.List(baseType)
    }

    return baseType
}

//// Utility Extensions ////

private fun Descriptors.FileDescriptor.kotlinFileName(): String {
    return "${protoFileNameToKotlinName()}.kt"
}

private fun Descriptors.FileDescriptor.kotlinPackage(): String {
    val requestedPackage = if (options.hasJavaPackage()) {
        options.javaPackage
    } else {
        `package`
    }

    if (requestedPackage == "com.google.protobuf") {
        return FqName.Wkt.PACKAGE_NAME
    }

    return requestedPackage
}

private fun Descriptors.FileDescriptor.protoFileNameToKotlinName(): String {
    return name.removeSuffix(".proto").fullProtoNameToKotlin(CamelCaseFormat.UPPER_CAMEL)
}

private fun Descriptors.FileDescriptor.internalExtensionDescriptorObjectName(): FqName.Declaration {
    val ktPackage = FqName.Package.fromString(kotlinPackage())
    return FqName.Declaration(
        simpleName = protoFileNameToKotlinName() + "KtExtensions",
        parent = ktPackage,
    )
}

private fun Descriptors.FieldDescriptor.extensionDescriptorName(): FqName.Declaration? {
    if (!isExtension) return null

    var parent: FqName = file.internalExtensionDescriptorObjectName()
    val scopeChain = generateSequence(extensionScope) { it.containingType }.toList().asReversed()
    scopeChain.forEach { scope ->
        parent = FqName.Declaration(scope.fqName().simpleName, parent)
    }

    return FqName.Declaration(fqName().simpleName, parent)
}

private enum class CamelCaseFormat {
    UPPER_CAMEL,
    LOWER_CAMEL,
}

private fun String.fullProtoNameToKotlin(camelCaseFormat: CamelCaseFormat): String {
    val lastDelimiterIndex = indexOfLast { it == '.' || it == '/' }
    val protoName = if (lastDelimiterIndex != -1) substring(lastDelimiterIndex + 1) else this
    return protoName.simpleProtoNameToKotlin(camelCaseFormat)
}

private fun String.snakeToCamelCase(camelCaseFormat: CamelCaseFormat): String {
    val leadingUnderscores = takeWhile { it == '_' }
    val trailingUnderscores = takeLastWhile { it == '_' }
    val name = trim('_')
    val hasSeparators = name.any { it == '_' || it == '-' }
    val words = name.split('_', '-').filter { it.isNotEmpty() }
    if (words.isEmpty()) return this

    val camelCasedName = words.mapIndexed { index, word ->
        val format = if (index == 0) camelCaseFormat else CamelCaseFormat.UPPER_CAMEL
        val normalizedWord = if (index == 0 && hasSeparators) word.lowercase() else word
        normalizedWord.replaceFirstChar { firstChar ->
            when (format) {
                CamelCaseFormat.UPPER_CAMEL -> firstChar.uppercase()
                CamelCaseFormat.LOWER_CAMEL -> firstChar.lowercase()
            }
        }
    }.joinToString(separator = "")

    return leadingUnderscores + camelCasedName + trailingUnderscores
}

private fun String.simpleProtoNameToKotlinRaw(camelCaseFormat: CamelCaseFormat): String {
    return snakeToCamelCase(camelCaseFormat)
}

private fun String.simpleProtoNameToKotlin(camelCaseFormat: CamelCaseFormat): String {
    return KotlinKeywords.escapeIfKeyword(simpleProtoNameToKotlinRaw(camelCaseFormat))
}

private val camelToSnakeRegex1 = "([a-z0-9])([A-Z])".toRegex()
private val camelToSnakeRegex2 = "([A-Z]+)([A-Z][a-z])".toRegex()

/**
 * Converts a PascalCase or camelCase string to UPPER_SNAKE_CASE.
 *
 * Examples: `Cardinality` → `CARDINALITY`, `FieldKind` → `FIELD_KIND`, `MyHTTPRequest` → `MY_HTTP_REQUEST`.
 */
internal fun String.camelToUpperSnakeCase(): String {
    return replace(camelToSnakeRegex1, "$1_$2")
        .replace(camelToSnakeRegex2, "$1_$2")
        .uppercase()
}

/**
 * Detects a common prefix that can be stripped from all enum value names.
 *
 * Protobuf convention prefixes enum values with the UPPER_SNAKE_CASE version
 * of the enum type name (e.g., `CARDINALITY_UNKNOWN` for enum `Cardinality`).
 * This prefix is redundant in Kotlin where values are scoped by the enclosing type.
 *
 * Returns the prefix (including trailing underscore) if ALL values share it
 * and stripping is safe, or `null` otherwise.
 *
 * With `generateExhaustiveEnums=false`, values keep the prefix,
 * because one new value without it renames all existing entries.
 */
private fun Descriptors.EnumDescriptor.enumValuePrefix(): String? {
    if (!exhaustiveEnums) return null

    return enumPrefixCache.getOrPut(this) {
        val prefix = "${name.camelToUpperSnakeCase()}_"

        val allValid = values.all { value ->
            if (!value.name.startsWith(prefix)) return@all false
            val stripped = value.name.removePrefix(prefix)
            stripped.isNotEmpty()
                && stripped[0].isLetter()
                && stripped != "UNRECOGNIZED"
        }

        if (allValid) prefix else null
    }
}
