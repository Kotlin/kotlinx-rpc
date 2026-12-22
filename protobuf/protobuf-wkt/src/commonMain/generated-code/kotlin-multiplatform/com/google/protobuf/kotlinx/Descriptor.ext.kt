@file:OptIn(InternalProtobufApi::class)
@file:Suppress("unused")

package com.google.protobuf.kotlinx

import kotlinx.io.bytestring.ByteString
import kotlinx.protobuf.ProtoCodec
import kotlinx.protobuf.internal.InternalForSubclassingProtobufApi
import kotlinx.protobuf.internal.InternalProtobufApi

/**
 * Returns the codec that encodes and decodes `FileDescriptorSet` messages.
 */
public val FileDescriptorSet.Companion.codec: ProtoCodec<FileDescriptorSet> get() = FileDescriptorSetInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    file = ...
 * }
 * ```
 */
public fun FileDescriptorSet.copy(
    body: FileDescriptorSet.Builder.() -> Unit = {},
): FileDescriptorSet {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [FileDescriptorSet] instance.
 */
public val FileDescriptorSet.presence: FileDescriptorSetPresence get() = this.asInternal()._presence

/**
 * Returns the codec that encodes and decodes `FileDescriptorProto` messages.
 */
public val FileDescriptorProto.Companion.codec: ProtoCodec<FileDescriptorProto> get() = FileDescriptorProtoInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    name = ...
 * }
 * ```
 */
public fun FileDescriptorProto.copy(
    body: FileDescriptorProto.Builder.() -> Unit = {},
): FileDescriptorProto {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [FileDescriptorProto] instance.
 */
public val FileDescriptorProto.presence: FileDescriptorProtoPresence get() = this.asInternal()._presence

/**
 * Returns the value of the `name` field if present, otherwise null.
 */
public val FileDescriptorProto.nameOrNull: String? get() = if (this.presence.hasName) this.name else null

/**
 * Returns the value of the `package` field if present, otherwise null.
 */
public val FileDescriptorProto.packageOrNull: String? get() = if (this.presence.hasPackage) this.`package` else null

/**
 * Returns the value of the `options` field if present, otherwise null.
 */
public val FileDescriptorProto.optionsOrNull: FileOptions? get() = if (this.presence.hasOptions) this.options else null

/**
 * Returns the value of the `sourceCodeInfo` field if present, otherwise null.
 */
public val FileDescriptorProto.sourceCodeInfoOrNull: SourceCodeInfo? get() = if (this.presence.hasSourceCodeInfo) this.sourceCodeInfo else null

/**
 * Returns the value of the `syntax` field if present, otherwise null.
 */
public val FileDescriptorProto.syntaxOrNull: String? get() = if (this.presence.hasSyntax) this.syntax else null

/**
 * Returns the value of the `edition` field if present, otherwise null.
 */
public val FileDescriptorProto.editionOrNull: Edition? get() = if (this.presence.hasEdition) this.edition else null

/**
 * Returns the codec that encodes and decodes `DescriptorProto` messages.
 */
public val DescriptorProto.Companion.codec: ProtoCodec<DescriptorProto> get() = DescriptorProtoInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    name = ...
 * }
 * ```
 */
public fun DescriptorProto.copy(body: DescriptorProto.Builder.() -> Unit = {}): DescriptorProto {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [DescriptorProto] instance.
 */
public val DescriptorProto.presence: DescriptorProtoPresence get() = this.asInternal()._presence

/**
 * Returns the value of the `name` field if present, otherwise null.
 */
public val DescriptorProto.nameOrNull: String? get() = if (this.presence.hasName) this.name else null

/**
 * Returns the value of the `options` field if present, otherwise null.
 */
public val DescriptorProto.optionsOrNull: MessageOptions? get() = if (this.presence.hasOptions) this.options else null

/**
 * Returns the value of the `visibility` field if present, otherwise null.
 */
public val DescriptorProto.visibilityOrNull: SymbolVisibility? get() = if (this.presence.hasVisibility) this.visibility else null

/**
 * Returns the codec that encodes and decodes `ExtensionRangeOptions` messages.
 */
public val ExtensionRangeOptions.Companion.codec: ProtoCodec<ExtensionRangeOptions> get() = ExtensionRangeOptionsInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    uninterpretedOption = ...
 * }
 * ```
 */
public fun ExtensionRangeOptions.copy(
    body: ExtensionRangeOptions.Builder.() -> Unit = {},
): ExtensionRangeOptions {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [ExtensionRangeOptions] instance.
 */
public val ExtensionRangeOptions.presence: ExtensionRangeOptionsPresence get() = this.asInternal()._presence

/**
 * Returns the value of the `features` field if present, otherwise null.
 */
public val ExtensionRangeOptions.featuresOrNull: FeatureSet? get() = if (this.presence.hasFeatures) this.features else null

/**
 * Returns the value of the `verification` field if present, otherwise null.
 */
public val ExtensionRangeOptions.verificationOrNull: ExtensionRangeOptions.VerificationState? get() = if (this.presence.hasVerification) this.verification else null

/**
 * Returns the codec that encodes and decodes `FieldDescriptorProto` messages.
 */
public val FieldDescriptorProto.Companion.codec: ProtoCodec<FieldDescriptorProto> get() = FieldDescriptorProtoInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    name = ...
 * }
 * ```
 */
public fun FieldDescriptorProto.copy(
    body: FieldDescriptorProto.Builder.() -> Unit = {},
): FieldDescriptorProto {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [FieldDescriptorProto] instance.
 */
public val FieldDescriptorProto.presence: FieldDescriptorProtoPresence get() = this.asInternal()._presence

/**
 * Returns the value of the `name` field if present, otherwise null.
 */
public val FieldDescriptorProto.nameOrNull: String? get() = if (this.presence.hasName) this.name else null

/**
 * Returns the value of the `number` field if present, otherwise null.
 */
public val FieldDescriptorProto.numberOrNull: Int? get() = if (this.presence.hasNumber) this.number else null

/**
 * Returns the value of the `label` field if present, otherwise null.
 */
public val FieldDescriptorProto.labelOrNull: FieldDescriptorProto.Label? get() = if (this.presence.hasLabel) this.label else null

/**
 * Returns the value of the `type` field if present, otherwise null.
 */
public val FieldDescriptorProto.typeOrNull: FieldDescriptorProto.Type? get() = if (this.presence.hasType) this.type else null

/**
 * Returns the value of the `typeName` field if present, otherwise null.
 */
public val FieldDescriptorProto.typeNameOrNull: String? get() = if (this.presence.hasTypeName) this.typeName else null

/**
 * Returns the value of the `extendee` field if present, otherwise null.
 */
public val FieldDescriptorProto.extendeeOrNull: String? get() = if (this.presence.hasExtendee) this.extendee else null

/**
 * Returns the value of the `defaultValue` field if present, otherwise null.
 */
public val FieldDescriptorProto.defaultValueOrNull: String? get() = if (this.presence.hasDefaultValue) this.defaultValue else null

/**
 * Returns the value of the `oneofIndex` field if present, otherwise null.
 */
public val FieldDescriptorProto.oneofIndexOrNull: Int? get() = if (this.presence.hasOneofIndex) this.oneofIndex else null

/**
 * Returns the value of the `jsonName` field if present, otherwise null.
 */
public val FieldDescriptorProto.jsonNameOrNull: String? get() = if (this.presence.hasJsonName) this.jsonName else null

/**
 * Returns the value of the `options` field if present, otherwise null.
 */
public val FieldDescriptorProto.optionsOrNull: FieldOptions? get() = if (this.presence.hasOptions) this.options else null

/**
 * Returns the value of the `proto3Optional` field if present, otherwise null.
 */
public val FieldDescriptorProto.proto3OptionalOrNull: Boolean? get() = if (this.presence.hasProto3Optional) this.proto3Optional else null

/**
 * Returns the codec that encodes and decodes `OneofDescriptorProto` messages.
 */
public val OneofDescriptorProto.Companion.codec: ProtoCodec<OneofDescriptorProto> get() = OneofDescriptorProtoInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    name = ...
 * }
 * ```
 */
public fun OneofDescriptorProto.copy(
    body: OneofDescriptorProto.Builder.() -> Unit = {},
): OneofDescriptorProto {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [OneofDescriptorProto] instance.
 */
public val OneofDescriptorProto.presence: OneofDescriptorProtoPresence get() = this.asInternal()._presence

/**
 * Returns the value of the `name` field if present, otherwise null.
 */
public val OneofDescriptorProto.nameOrNull: String? get() = if (this.presence.hasName) this.name else null

/**
 * Returns the value of the `options` field if present, otherwise null.
 */
public val OneofDescriptorProto.optionsOrNull: OneofOptions? get() = if (this.presence.hasOptions) this.options else null

/**
 * Returns the codec that encodes and decodes `EnumDescriptorProto` messages.
 */
public val EnumDescriptorProto.Companion.codec: ProtoCodec<EnumDescriptorProto> get() = EnumDescriptorProtoInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    name = ...
 * }
 * ```
 */
public fun EnumDescriptorProto.copy(
    body: EnumDescriptorProto.Builder.() -> Unit = {},
): EnumDescriptorProto {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [EnumDescriptorProto] instance.
 */
public val EnumDescriptorProto.presence: EnumDescriptorProtoPresence get() = this.asInternal()._presence

/**
 * Returns the value of the `name` field if present, otherwise null.
 */
public val EnumDescriptorProto.nameOrNull: String? get() = if (this.presence.hasName) this.name else null

/**
 * Returns the value of the `options` field if present, otherwise null.
 */
public val EnumDescriptorProto.optionsOrNull: EnumOptions? get() = if (this.presence.hasOptions) this.options else null

/**
 * Returns the value of the `visibility` field if present, otherwise null.
 */
public val EnumDescriptorProto.visibilityOrNull: SymbolVisibility? get() = if (this.presence.hasVisibility) this.visibility else null

/**
 * Returns the codec that encodes and decodes `EnumValueDescriptorProto` messages.
 */
public val EnumValueDescriptorProto.Companion.codec: ProtoCodec<EnumValueDescriptorProto> get() = EnumValueDescriptorProtoInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    name = ...
 * }
 * ```
 */
public fun EnumValueDescriptorProto.copy(
    body: EnumValueDescriptorProto.Builder.() -> Unit = {},
): EnumValueDescriptorProto {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [EnumValueDescriptorProto] instance.
 */
public val EnumValueDescriptorProto.presence: EnumValueDescriptorProtoPresence get() = this.asInternal()._presence

/**
 * Returns the value of the `name` field if present, otherwise null.
 */
public val EnumValueDescriptorProto.nameOrNull: String? get() = if (this.presence.hasName) this.name else null

/**
 * Returns the value of the `number` field if present, otherwise null.
 */
public val EnumValueDescriptorProto.numberOrNull: Int? get() = if (this.presence.hasNumber) this.number else null

/**
 * Returns the value of the `options` field if present, otherwise null.
 */
public val EnumValueDescriptorProto.optionsOrNull: EnumValueOptions? get() = if (this.presence.hasOptions) this.options else null

/**
 * Returns the codec that encodes and decodes `ServiceDescriptorProto` messages.
 */
public val ServiceDescriptorProto.Companion.codec: ProtoCodec<ServiceDescriptorProto> get() = ServiceDescriptorProtoInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    name = ...
 * }
 * ```
 */
public fun ServiceDescriptorProto.copy(
    body: ServiceDescriptorProto.Builder.() -> Unit = {},
): ServiceDescriptorProto {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [ServiceDescriptorProto] instance.
 */
public val ServiceDescriptorProto.presence: ServiceDescriptorProtoPresence get() = this.asInternal()._presence

/**
 * Returns the value of the `name` field if present, otherwise null.
 */
public val ServiceDescriptorProto.nameOrNull: String? get() = if (this.presence.hasName) this.name else null

/**
 * Returns the value of the `options` field if present, otherwise null.
 */
public val ServiceDescriptorProto.optionsOrNull: ServiceOptions? get() = if (this.presence.hasOptions) this.options else null

/**
 * Returns the codec that encodes and decodes `MethodDescriptorProto` messages.
 */
public val MethodDescriptorProto.Companion.codec: ProtoCodec<MethodDescriptorProto> get() = MethodDescriptorProtoInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    name = ...
 * }
 * ```
 */
public fun MethodDescriptorProto.copy(
    body: MethodDescriptorProto.Builder.() -> Unit = {},
): MethodDescriptorProto {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [MethodDescriptorProto] instance.
 */
public val MethodDescriptorProto.presence: MethodDescriptorProtoPresence get() = this.asInternal()._presence

/**
 * Returns the value of the `name` field if present, otherwise null.
 */
public val MethodDescriptorProto.nameOrNull: String? get() = if (this.presence.hasName) this.name else null

/**
 * Returns the value of the `inputType` field if present, otherwise null.
 */
public val MethodDescriptorProto.inputTypeOrNull: String? get() = if (this.presence.hasInputType) this.inputType else null

/**
 * Returns the value of the `outputType` field if present, otherwise null.
 */
public val MethodDescriptorProto.outputTypeOrNull: String? get() = if (this.presence.hasOutputType) this.outputType else null

/**
 * Returns the value of the `options` field if present, otherwise null.
 */
public val MethodDescriptorProto.optionsOrNull: MethodOptions? get() = if (this.presence.hasOptions) this.options else null

/**
 * Returns the value of the `clientStreaming` field if present, otherwise null.
 */
public val MethodDescriptorProto.clientStreamingOrNull: Boolean? get() = if (this.presence.hasClientStreaming) this.clientStreaming else null

/**
 * Returns the value of the `serverStreaming` field if present, otherwise null.
 */
public val MethodDescriptorProto.serverStreamingOrNull: Boolean? get() = if (this.presence.hasServerStreaming) this.serverStreaming else null

/**
 * Returns the codec that encodes and decodes `FileOptions` messages.
 */
public val FileOptions.Companion.codec: ProtoCodec<FileOptions> get() = FileOptionsInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    javaPackage = ...
 * }
 * ```
 */
public fun FileOptions.copy(body: FileOptions.Builder.() -> Unit = {}): FileOptions {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [FileOptions] instance.
 */
public val FileOptions.presence: FileOptionsPresence get() = this.asInternal()._presence

/**
 * Returns the value of the `javaPackage` field if present, otherwise null.
 */
public val FileOptions.javaPackageOrNull: String? get() = if (this.presence.hasJavaPackage) this.javaPackage else null

/**
 * Returns the value of the `javaOuterClassname` field if present, otherwise null.
 */
public val FileOptions.javaOuterClassnameOrNull: String? get() = if (this.presence.hasJavaOuterClassname) this.javaOuterClassname else null

/**
 * Returns the value of the `javaMultipleFiles` field if present, otherwise null.
 */
public val FileOptions.javaMultipleFilesOrNull: Boolean? get() = if (this.presence.hasJavaMultipleFiles) this.javaMultipleFiles else null

/**
 * Returns the value of the `javaGenerateEqualsAndHash` field if present, otherwise null.
 */
public val FileOptions.javaGenerateEqualsAndHashOrNull: Boolean? get() = if (this.presence.hasJavaGenerateEqualsAndHash) this.javaGenerateEqualsAndHash else null

/**
 * Returns the value of the `javaStringCheckUtf8` field if present, otherwise null.
 */
public val FileOptions.javaStringCheckUtf8OrNull: Boolean? get() = if (this.presence.hasJavaStringCheckUtf8) this.javaStringCheckUtf8 else null

/**
 * Returns the value of the `optimizeFor` field if present, otherwise null.
 */
public val FileOptions.optimizeForOrNull: FileOptions.OptimizeMode? get() = if (this.presence.hasOptimizeFor) this.optimizeFor else null

/**
 * Returns the value of the `goPackage` field if present, otherwise null.
 */
public val FileOptions.goPackageOrNull: String? get() = if (this.presence.hasGoPackage) this.goPackage else null

/**
 * Returns the value of the `ccGenericServices` field if present, otherwise null.
 */
public val FileOptions.ccGenericServicesOrNull: Boolean? get() = if (this.presence.hasCcGenericServices) this.ccGenericServices else null

/**
 * Returns the value of the `javaGenericServices` field if present, otherwise null.
 */
public val FileOptions.javaGenericServicesOrNull: Boolean? get() = if (this.presence.hasJavaGenericServices) this.javaGenericServices else null

/**
 * Returns the value of the `pyGenericServices` field if present, otherwise null.
 */
public val FileOptions.pyGenericServicesOrNull: Boolean? get() = if (this.presence.hasPyGenericServices) this.pyGenericServices else null

/**
 * Returns the value of the `deprecated` field if present, otherwise null.
 */
public val FileOptions.deprecatedOrNull: Boolean? get() = if (this.presence.hasDeprecated) this.deprecated else null

/**
 * Returns the value of the `ccEnableArenas` field if present, otherwise null.
 */
public val FileOptions.ccEnableArenasOrNull: Boolean? get() = if (this.presence.hasCcEnableArenas) this.ccEnableArenas else null

/**
 * Returns the value of the `objcClassPrefix` field if present, otherwise null.
 */
public val FileOptions.objcClassPrefixOrNull: String? get() = if (this.presence.hasObjcClassPrefix) this.objcClassPrefix else null

/**
 * Returns the value of the `csharpNamespace` field if present, otherwise null.
 */
public val FileOptions.csharpNamespaceOrNull: String? get() = if (this.presence.hasCsharpNamespace) this.csharpNamespace else null

/**
 * Returns the value of the `swiftPrefix` field if present, otherwise null.
 */
public val FileOptions.swiftPrefixOrNull: String? get() = if (this.presence.hasSwiftPrefix) this.swiftPrefix else null

/**
 * Returns the value of the `phpClassPrefix` field if present, otherwise null.
 */
public val FileOptions.phpClassPrefixOrNull: String? get() = if (this.presence.hasPhpClassPrefix) this.phpClassPrefix else null

/**
 * Returns the value of the `phpNamespace` field if present, otherwise null.
 */
public val FileOptions.phpNamespaceOrNull: String? get() = if (this.presence.hasPhpNamespace) this.phpNamespace else null

/**
 * Returns the value of the `phpMetadataNamespace` field if present, otherwise null.
 */
public val FileOptions.phpMetadataNamespaceOrNull: String? get() = if (this.presence.hasPhpMetadataNamespace) this.phpMetadataNamespace else null

/**
 * Returns the value of the `rubyPackage` field if present, otherwise null.
 */
public val FileOptions.rubyPackageOrNull: String? get() = if (this.presence.hasRubyPackage) this.rubyPackage else null

/**
 * Returns the value of the `features` field if present, otherwise null.
 */
public val FileOptions.featuresOrNull: FeatureSet? get() = if (this.presence.hasFeatures) this.features else null

/**
 * Returns the codec that encodes and decodes `MessageOptions` messages.
 */
public val MessageOptions.Companion.codec: ProtoCodec<MessageOptions> get() = MessageOptionsInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    messageSetWireFormat = ...
 * }
 * ```
 */
public fun MessageOptions.copy(body: MessageOptions.Builder.() -> Unit = {}): MessageOptions {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [MessageOptions] instance.
 */
public val MessageOptions.presence: MessageOptionsPresence get() = this.asInternal()._presence

/**
 * Returns the value of the `messageSetWireFormat` field if present, otherwise null.
 */
public val MessageOptions.messageSetWireFormatOrNull: Boolean? get() = if (this.presence.hasMessageSetWireFormat) this.messageSetWireFormat else null

/**
 * Returns the value of the `noStandardDescriptorAccessor` field if present, otherwise null.
 */
public val MessageOptions.noStandardDescriptorAccessorOrNull: Boolean? get() = if (this.presence.hasNoStandardDescriptorAccessor) this.noStandardDescriptorAccessor else null

/**
 * Returns the value of the `deprecated` field if present, otherwise null.
 */
public val MessageOptions.deprecatedOrNull: Boolean? get() = if (this.presence.hasDeprecated) this.deprecated else null

/**
 * Returns the value of the `mapEntry` field if present, otherwise null.
 */
public val MessageOptions.mapEntryOrNull: Boolean? get() = if (this.presence.hasMapEntry) this.mapEntry else null

/**
 * Returns the value of the `deprecatedLegacyJsonFieldConflicts` field if present, otherwise null.
 */
public val MessageOptions.deprecatedLegacyJsonFieldConflictsOrNull: Boolean? get() = if (this.presence.hasDeprecatedLegacyJsonFieldConflicts) this.deprecatedLegacyJsonFieldConflicts else null

/**
 * Returns the value of the `features` field if present, otherwise null.
 */
public val MessageOptions.featuresOrNull: FeatureSet? get() = if (this.presence.hasFeatures) this.features else null

/**
 * Returns the codec that encodes and decodes `FieldOptions` messages.
 */
public val FieldOptions.Companion.codec: ProtoCodec<FieldOptions> get() = FieldOptionsInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    ctype = ...
 * }
 * ```
 */
public fun FieldOptions.copy(body: FieldOptions.Builder.() -> Unit = {}): FieldOptions {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [FieldOptions] instance.
 */
public val FieldOptions.presence: FieldOptionsPresence get() = this.asInternal()._presence

/**
 * Returns the value of the `ctype` field if present, otherwise null.
 */
public val FieldOptions.ctypeOrNull: FieldOptions.CType? get() = if (this.presence.hasCtype) this.ctype else null

/**
 * Returns the value of the `packed` field if present, otherwise null.
 */
public val FieldOptions.packedOrNull: Boolean? get() = if (this.presence.hasPacked) this.packed else null

/**
 * Returns the value of the `jstype` field if present, otherwise null.
 */
public val FieldOptions.jstypeOrNull: FieldOptions.JSType? get() = if (this.presence.hasJstype) this.jstype else null

/**
 * Returns the value of the `lazy` field if present, otherwise null.
 */
public val FieldOptions.lazyOrNull: Boolean? get() = if (this.presence.hasLazy) this.lazy else null

/**
 * Returns the value of the `unverifiedLazy` field if present, otherwise null.
 */
public val FieldOptions.unverifiedLazyOrNull: Boolean? get() = if (this.presence.hasUnverifiedLazy) this.unverifiedLazy else null

/**
 * Returns the value of the `deprecated` field if present, otherwise null.
 */
public val FieldOptions.deprecatedOrNull: Boolean? get() = if (this.presence.hasDeprecated) this.deprecated else null

/**
 * Returns the value of the `weak` field if present, otherwise null.
 */
public val FieldOptions.weakOrNull: Boolean? get() = if (this.presence.hasWeak) this.weak else null

/**
 * Returns the value of the `debugRedact` field if present, otherwise null.
 */
public val FieldOptions.debugRedactOrNull: Boolean? get() = if (this.presence.hasDebugRedact) this.debugRedact else null

/**
 * Returns the value of the `retention` field if present, otherwise null.
 */
public val FieldOptions.retentionOrNull: FieldOptions.OptionRetention? get() = if (this.presence.hasRetention) this.retention else null

/**
 * Returns the value of the `features` field if present, otherwise null.
 */
public val FieldOptions.featuresOrNull: FeatureSet? get() = if (this.presence.hasFeatures) this.features else null

/**
 * Returns the value of the `featureSupport` field if present, otherwise null.
 */
public val FieldOptions.featureSupportOrNull: FieldOptions.FeatureSupport? get() = if (this.presence.hasFeatureSupport) this.featureSupport else null

/**
 * Returns the codec that encodes and decodes `OneofOptions` messages.
 */
public val OneofOptions.Companion.codec: ProtoCodec<OneofOptions> get() = OneofOptionsInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    features = ...
 * }
 * ```
 */
public fun OneofOptions.copy(body: OneofOptions.Builder.() -> Unit = {}): OneofOptions {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [OneofOptions] instance.
 */
public val OneofOptions.presence: OneofOptionsPresence get() = this.asInternal()._presence

/**
 * Returns the value of the `features` field if present, otherwise null.
 */
public val OneofOptions.featuresOrNull: FeatureSet? get() = if (this.presence.hasFeatures) this.features else null

/**
 * Returns the codec that encodes and decodes `EnumOptions` messages.
 */
public val EnumOptions.Companion.codec: ProtoCodec<EnumOptions> get() = EnumOptionsInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    allowAlias = ...
 * }
 * ```
 */
public fun EnumOptions.copy(body: EnumOptions.Builder.() -> Unit = {}): EnumOptions {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [EnumOptions] instance.
 */
public val EnumOptions.presence: EnumOptionsPresence get() = this.asInternal()._presence

/**
 * Returns the value of the `allowAlias` field if present, otherwise null.
 */
public val EnumOptions.allowAliasOrNull: Boolean? get() = if (this.presence.hasAllowAlias) this.allowAlias else null

/**
 * Returns the value of the `deprecated` field if present, otherwise null.
 */
public val EnumOptions.deprecatedOrNull: Boolean? get() = if (this.presence.hasDeprecated) this.deprecated else null

/**
 * Returns the value of the `deprecatedLegacyJsonFieldConflicts` field if present, otherwise null.
 */
public val EnumOptions.deprecatedLegacyJsonFieldConflictsOrNull: Boolean? get() = if (this.presence.hasDeprecatedLegacyJsonFieldConflicts) this.deprecatedLegacyJsonFieldConflicts else null

/**
 * Returns the value of the `features` field if present, otherwise null.
 */
public val EnumOptions.featuresOrNull: FeatureSet? get() = if (this.presence.hasFeatures) this.features else null

/**
 * Returns the codec that encodes and decodes `EnumValueOptions` messages.
 */
public val EnumValueOptions.Companion.codec: ProtoCodec<EnumValueOptions> get() = EnumValueOptionsInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    deprecated = ...
 * }
 * ```
 */
public fun EnumValueOptions.copy(body: EnumValueOptions.Builder.() -> Unit = {}): EnumValueOptions {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [EnumValueOptions] instance.
 */
public val EnumValueOptions.presence: EnumValueOptionsPresence get() = this.asInternal()._presence

/**
 * Returns the value of the `deprecated` field if present, otherwise null.
 */
public val EnumValueOptions.deprecatedOrNull: Boolean? get() = if (this.presence.hasDeprecated) this.deprecated else null

/**
 * Returns the value of the `features` field if present, otherwise null.
 */
public val EnumValueOptions.featuresOrNull: FeatureSet? get() = if (this.presence.hasFeatures) this.features else null

/**
 * Returns the value of the `debugRedact` field if present, otherwise null.
 */
public val EnumValueOptions.debugRedactOrNull: Boolean? get() = if (this.presence.hasDebugRedact) this.debugRedact else null

/**
 * Returns the value of the `featureSupport` field if present, otherwise null.
 */
public val EnumValueOptions.featureSupportOrNull: FieldOptions.FeatureSupport? get() = if (this.presence.hasFeatureSupport) this.featureSupport else null

/**
 * Returns the codec that encodes and decodes `ServiceOptions` messages.
 */
public val ServiceOptions.Companion.codec: ProtoCodec<ServiceOptions> get() = ServiceOptionsInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    features = ...
 * }
 * ```
 */
public fun ServiceOptions.copy(body: ServiceOptions.Builder.() -> Unit = {}): ServiceOptions {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [ServiceOptions] instance.
 */
public val ServiceOptions.presence: ServiceOptionsPresence get() = this.asInternal()._presence

/**
 * Returns the value of the `features` field if present, otherwise null.
 */
public val ServiceOptions.featuresOrNull: FeatureSet? get() = if (this.presence.hasFeatures) this.features else null

/**
 * Returns the value of the `deprecated` field if present, otherwise null.
 */
public val ServiceOptions.deprecatedOrNull: Boolean? get() = if (this.presence.hasDeprecated) this.deprecated else null

/**
 * Returns the codec that encodes and decodes `MethodOptions` messages.
 */
public val MethodOptions.Companion.codec: ProtoCodec<MethodOptions> get() = MethodOptionsInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    deprecated = ...
 * }
 * ```
 */
public fun MethodOptions.copy(body: MethodOptions.Builder.() -> Unit = {}): MethodOptions {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [MethodOptions] instance.
 */
public val MethodOptions.presence: MethodOptionsPresence get() = this.asInternal()._presence

/**
 * Returns the value of the `deprecated` field if present, otherwise null.
 */
public val MethodOptions.deprecatedOrNull: Boolean? get() = if (this.presence.hasDeprecated) this.deprecated else null

/**
 * Returns the value of the `idempotencyLevel` field if present, otherwise null.
 */
public val MethodOptions.idempotencyLevelOrNull: MethodOptions.IdempotencyLevel? get() = if (this.presence.hasIdempotencyLevel) this.idempotencyLevel else null

/**
 * Returns the value of the `features` field if present, otherwise null.
 */
public val MethodOptions.featuresOrNull: FeatureSet? get() = if (this.presence.hasFeatures) this.features else null

/**
 * Returns the codec that encodes and decodes `UninterpretedOption` messages.
 */
public val UninterpretedOption.Companion.codec: ProtoCodec<UninterpretedOption> get() = UninterpretedOptionInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    name = ...
 * }
 * ```
 */
public fun UninterpretedOption.copy(
    body: UninterpretedOption.Builder.() -> Unit = {},
): UninterpretedOption {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [UninterpretedOption] instance.
 */
public val UninterpretedOption.presence: UninterpretedOptionPresence get() = this.asInternal()._presence

/**
 * Returns the value of the `identifierValue` field if present, otherwise null.
 */
public val UninterpretedOption.identifierValueOrNull: String? get() = if (this.presence.hasIdentifierValue) this.identifierValue else null

/**
 * Returns the value of the `positiveIntValue` field if present, otherwise null.
 */
public val UninterpretedOption.positiveIntValueOrNull: ULong? get() = if (this.presence.hasPositiveIntValue) this.positiveIntValue else null

/**
 * Returns the value of the `negativeIntValue` field if present, otherwise null.
 */
public val UninterpretedOption.negativeIntValueOrNull: Long? get() = if (this.presence.hasNegativeIntValue) this.negativeIntValue else null

/**
 * Returns the value of the `doubleValue` field if present, otherwise null.
 */
public val UninterpretedOption.doubleValueOrNull: Double? get() = if (this.presence.hasDoubleValue) this.doubleValue else null

/**
 * Returns the value of the `stringValue` field if present, otherwise null.
 */
public val UninterpretedOption.stringValueOrNull: ByteString? get() = if (this.presence.hasStringValue) this.stringValue else null

/**
 * Returns the value of the `aggregateValue` field if present, otherwise null.
 */
public val UninterpretedOption.aggregateValueOrNull: String? get() = if (this.presence.hasAggregateValue) this.aggregateValue else null

/**
 * Returns the codec that encodes and decodes `FeatureSet` messages.
 */
public val FeatureSet.Companion.codec: ProtoCodec<FeatureSet> get() = FeatureSetInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    fieldPresence = ...
 * }
 * ```
 */
public fun FeatureSet.copy(body: FeatureSet.Builder.() -> Unit = {}): FeatureSet {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [FeatureSet] instance.
 */
public val FeatureSet.presence: FeatureSetPresence get() = this.asInternal()._presence

/**
 * Returns the value of the `fieldPresence` field if present, otherwise null.
 */
public val FeatureSet.fieldPresenceOrNull: FeatureSet.FieldPresence? get() = if (this.presence.hasFieldPresence) this.fieldPresence else null

/**
 * Returns the value of the `enumType` field if present, otherwise null.
 */
public val FeatureSet.enumTypeOrNull: FeatureSet.EnumType? get() = if (this.presence.hasEnumType) this.enumType else null

/**
 * Returns the value of the `repeatedFieldEncoding` field if present, otherwise null.
 */
public val FeatureSet.repeatedFieldEncodingOrNull: FeatureSet.RepeatedFieldEncoding? get() = if (this.presence.hasRepeatedFieldEncoding) this.repeatedFieldEncoding else null

/**
 * Returns the value of the `utf8Validation` field if present, otherwise null.
 */
public val FeatureSet.utf8ValidationOrNull: FeatureSet.Utf8Validation? get() = if (this.presence.hasUtf8Validation) this.utf8Validation else null

/**
 * Returns the value of the `messageEncoding` field if present, otherwise null.
 */
public val FeatureSet.messageEncodingOrNull: FeatureSet.MessageEncoding? get() = if (this.presence.hasMessageEncoding) this.messageEncoding else null

/**
 * Returns the value of the `jsonFormat` field if present, otherwise null.
 */
public val FeatureSet.jsonFormatOrNull: FeatureSet.JsonFormat? get() = if (this.presence.hasJsonFormat) this.jsonFormat else null

/**
 * Returns the value of the `enforceNamingStyle` field if present, otherwise null.
 */
public val FeatureSet.enforceNamingStyleOrNull: FeatureSet.EnforceNamingStyle? get() = if (this.presence.hasEnforceNamingStyle) this.enforceNamingStyle else null

/**
 * Returns the value of the `defaultSymbolVisibility` field if present, otherwise null.
 */
public val FeatureSet.defaultSymbolVisibilityOrNull: FeatureSet.VisibilityFeature.DefaultSymbolVisibility? get() = if (this.presence.hasDefaultSymbolVisibility) this.defaultSymbolVisibility else null

/**
 * Returns the value of the `enforceProtoLimits` field if present, otherwise null.
 */
public val FeatureSet.enforceProtoLimitsOrNull: FeatureSet.ProtoLimitsFeature.EnforceProtoLimits? get() = if (this.presence.hasEnforceProtoLimits) this.enforceProtoLimits else null

/**
 * Returns the codec that encodes and decodes `FeatureSetDefaults` messages.
 */
public val FeatureSetDefaults.Companion.codec: ProtoCodec<FeatureSetDefaults> get() = FeatureSetDefaultsInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    defaults = ...
 * }
 * ```
 */
public fun FeatureSetDefaults.copy(
    body: FeatureSetDefaults.Builder.() -> Unit = {},
): FeatureSetDefaults {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [FeatureSetDefaults] instance.
 */
public val FeatureSetDefaults.presence: FeatureSetDefaultsPresence get() = this.asInternal()._presence

/**
 * Returns the value of the `minimumEdition` field if present, otherwise null.
 */
public val FeatureSetDefaults.minimumEditionOrNull: Edition? get() = if (this.presence.hasMinimumEdition) this.minimumEdition else null

/**
 * Returns the value of the `maximumEdition` field if present, otherwise null.
 */
public val FeatureSetDefaults.maximumEditionOrNull: Edition? get() = if (this.presence.hasMaximumEdition) this.maximumEdition else null

/**
 * Returns the codec that encodes and decodes `SourceCodeInfo` messages.
 */
public val SourceCodeInfo.Companion.codec: ProtoCodec<SourceCodeInfo> get() = SourceCodeInfoInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    location = ...
 * }
 * ```
 */
public fun SourceCodeInfo.copy(body: SourceCodeInfo.Builder.() -> Unit = {}): SourceCodeInfo {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [SourceCodeInfo] instance.
 */
public val SourceCodeInfo.presence: SourceCodeInfoPresence get() = this.asInternal()._presence

/**
 * Returns the codec that encodes and decodes `GeneratedCodeInfo` messages.
 */
public val GeneratedCodeInfo.Companion.codec: ProtoCodec<GeneratedCodeInfo> get() = GeneratedCodeInfoInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    annotation = ...
 * }
 * ```
 */
public fun GeneratedCodeInfo.copy(
    body: GeneratedCodeInfo.Builder.() -> Unit = {},
): GeneratedCodeInfo {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the codec that encodes and decodes `ExtensionRange` messages.
 */
public val DescriptorProto.ExtensionRange.Companion.codec: ProtoCodec<DescriptorProto.ExtensionRange> get() = DescriptorProtoInternal.ExtensionRangeInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    start = ...
 * }
 * ```
 */
public fun DescriptorProto.ExtensionRange.copy(
    body: DescriptorProto.ExtensionRange.Builder.() -> Unit = {},
): DescriptorProto.ExtensionRange {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [DescriptorProto.ExtensionRange] instance.
 */
public val DescriptorProto.ExtensionRange.presence: DescriptorProtoPresence.ExtensionRange get() = this.asInternal()._presence

/**
 * Returns the value of the `start` field if present, otherwise null.
 */
public val DescriptorProto.ExtensionRange.startOrNull: Int? get() = if (this.presence.hasStart) this.start else null

/**
 * Returns the value of the `end` field if present, otherwise null.
 */
public val DescriptorProto.ExtensionRange.endOrNull: Int? get() = if (this.presence.hasEnd) this.end else null

/**
 * Returns the value of the `options` field if present, otherwise null.
 */
public val DescriptorProto.ExtensionRange.optionsOrNull: ExtensionRangeOptions? get() = if (this.presence.hasOptions) this.options else null

/**
 * Returns the codec that encodes and decodes `ReservedRange` messages.
 */
public val DescriptorProto.ReservedRange.Companion.codec: ProtoCodec<DescriptorProto.ReservedRange> get() = DescriptorProtoInternal.ReservedRangeInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    start = ...
 * }
 * ```
 */
public fun DescriptorProto.ReservedRange.copy(
    body: DescriptorProto.ReservedRange.Builder.() -> Unit = {},
): DescriptorProto.ReservedRange {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [DescriptorProto.ReservedRange] instance.
 */
public val DescriptorProto.ReservedRange.presence: DescriptorProtoPresence.ReservedRange get() = this.asInternal()._presence

/**
 * Returns the value of the `start` field if present, otherwise null.
 */
public val DescriptorProto.ReservedRange.startOrNull: Int? get() = if (this.presence.hasStart) this.start else null

/**
 * Returns the value of the `end` field if present, otherwise null.
 */
public val DescriptorProto.ReservedRange.endOrNull: Int? get() = if (this.presence.hasEnd) this.end else null

/**
 * Returns the codec that encodes and decodes `Declaration` messages.
 */
public val ExtensionRangeOptions.Declaration.Companion.codec: ProtoCodec<ExtensionRangeOptions.Declaration> get() = ExtensionRangeOptionsInternal.DeclarationInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    number = ...
 * }
 * ```
 */
public fun ExtensionRangeOptions.Declaration.copy(
    body: ExtensionRangeOptions.Declaration.Builder.() -> Unit = {},
): ExtensionRangeOptions.Declaration {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [ExtensionRangeOptions.Declaration] instance.
 */
public val ExtensionRangeOptions.Declaration.presence: ExtensionRangeOptionsPresence.Declaration get() = this.asInternal()._presence

/**
 * Returns the value of the `number` field if present, otherwise null.
 */
public val ExtensionRangeOptions.Declaration.numberOrNull: Int? get() = if (this.presence.hasNumber) this.number else null

/**
 * Returns the value of the `fullName` field if present, otherwise null.
 */
public val ExtensionRangeOptions.Declaration.fullNameOrNull: String? get() = if (this.presence.hasFullName) this.fullName else null

/**
 * Returns the value of the `type` field if present, otherwise null.
 */
public val ExtensionRangeOptions.Declaration.typeOrNull: String? get() = if (this.presence.hasType) this.type else null

/**
 * Returns the value of the `reserved` field if present, otherwise null.
 */
public val ExtensionRangeOptions.Declaration.reservedOrNull: Boolean? get() = if (this.presence.hasReserved) this.reserved else null

/**
 * Returns the value of the `repeated` field if present, otherwise null.
 */
public val ExtensionRangeOptions.Declaration.repeatedOrNull: Boolean? get() = if (this.presence.hasRepeated) this.repeated else null

/**
 * Returns the codec that encodes and decodes `EnumReservedRange` messages.
 */
public val EnumDescriptorProto.EnumReservedRange.Companion.codec: ProtoCodec<EnumDescriptorProto.EnumReservedRange> get() = EnumDescriptorProtoInternal.EnumReservedRangeInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    start = ...
 * }
 * ```
 */
public fun EnumDescriptorProto.EnumReservedRange.copy(
    body: EnumDescriptorProto.EnumReservedRange.Builder.() -> Unit = {},
): EnumDescriptorProto.EnumReservedRange {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [EnumDescriptorProto.EnumReservedRange] instance.
 */
public val EnumDescriptorProto.EnumReservedRange.presence: EnumDescriptorProtoPresence.EnumReservedRange get() = this.asInternal()._presence

/**
 * Returns the value of the `start` field if present, otherwise null.
 */
public val EnumDescriptorProto.EnumReservedRange.startOrNull: Int? get() = if (this.presence.hasStart) this.start else null

/**
 * Returns the value of the `end` field if present, otherwise null.
 */
public val EnumDescriptorProto.EnumReservedRange.endOrNull: Int? get() = if (this.presence.hasEnd) this.end else null

/**
 * Returns the codec that encodes and decodes `EditionDefault` messages.
 */
public val FieldOptions.EditionDefault.Companion.codec: ProtoCodec<FieldOptions.EditionDefault> get() = FieldOptionsInternal.EditionDefaultInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    edition = ...
 * }
 * ```
 */
public fun FieldOptions.EditionDefault.copy(
    body: FieldOptions.EditionDefault.Builder.() -> Unit = {},
): FieldOptions.EditionDefault {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [FieldOptions.EditionDefault] instance.
 */
public val FieldOptions.EditionDefault.presence: FieldOptionsPresence.EditionDefault get() = this.asInternal()._presence

/**
 * Returns the value of the `edition` field if present, otherwise null.
 */
public val FieldOptions.EditionDefault.editionOrNull: Edition? get() = if (this.presence.hasEdition) this.edition else null

/**
 * Returns the value of the `value` field if present, otherwise null.
 */
public val FieldOptions.EditionDefault.valueOrNull: String? get() = if (this.presence.hasValue) this.value else null

/**
 * Returns the codec that encodes and decodes `FeatureSupport` messages.
 */
public val FieldOptions.FeatureSupport.Companion.codec: ProtoCodec<FieldOptions.FeatureSupport> get() = FieldOptionsInternal.FeatureSupportInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    editionIntroduced = ...
 * }
 * ```
 */
public fun FieldOptions.FeatureSupport.copy(
    body: FieldOptions.FeatureSupport.Builder.() -> Unit = {},
): FieldOptions.FeatureSupport {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [FieldOptions.FeatureSupport] instance.
 */
public val FieldOptions.FeatureSupport.presence: FieldOptionsPresence.FeatureSupport get() = this.asInternal()._presence

/**
 * Returns the value of the `editionIntroduced` field if present, otherwise null.
 */
public val FieldOptions.FeatureSupport.editionIntroducedOrNull: Edition? get() = if (this.presence.hasEditionIntroduced) this.editionIntroduced else null

/**
 * Returns the value of the `editionDeprecated` field if present, otherwise null.
 */
public val FieldOptions.FeatureSupport.editionDeprecatedOrNull: Edition? get() = if (this.presence.hasEditionDeprecated) this.editionDeprecated else null

/**
 * Returns the value of the `deprecationWarning` field if present, otherwise null.
 */
public val FieldOptions.FeatureSupport.deprecationWarningOrNull: String? get() = if (this.presence.hasDeprecationWarning) this.deprecationWarning else null

/**
 * Returns the value of the `editionRemoved` field if present, otherwise null.
 */
public val FieldOptions.FeatureSupport.editionRemovedOrNull: Edition? get() = if (this.presence.hasEditionRemoved) this.editionRemoved else null

/**
 * Returns the value of the `removalError` field if present, otherwise null.
 */
public val FieldOptions.FeatureSupport.removalErrorOrNull: String? get() = if (this.presence.hasRemovalError) this.removalError else null

/**
 * Returns the codec that encodes and decodes `NamePart` messages.
 */
public val UninterpretedOption.NamePart.Companion.codec: ProtoCodec<UninterpretedOption.NamePart> get() = UninterpretedOptionInternal.NamePartInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    namePart = ...
 * }
 * ```
 */
public fun UninterpretedOption.NamePart.copy(
    body: UninterpretedOption.NamePart.Builder.() -> Unit = {},
): UninterpretedOption.NamePart {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [UninterpretedOption.NamePart] instance.
 */
public val UninterpretedOption.NamePart.presence: UninterpretedOptionPresence.NamePart get() = this.asInternal()._presence

/**
 * Returns the codec that encodes and decodes `VisibilityFeature` messages.
 */
public val FeatureSet.VisibilityFeature.Companion.codec: ProtoCodec<FeatureSet.VisibilityFeature> get() = FeatureSetInternal.VisibilityFeatureInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy()
 * ```
 */
public fun FeatureSet.VisibilityFeature.copy(
    body: FeatureSet.VisibilityFeature.Builder.() -> Unit = {},
): FeatureSet.VisibilityFeature {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the codec that encodes and decodes `ProtoLimitsFeature` messages.
 */
public val FeatureSet.ProtoLimitsFeature.Companion.codec: ProtoCodec<FeatureSet.ProtoLimitsFeature> get() = FeatureSetInternal.ProtoLimitsFeatureInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy()
 * ```
 */
public fun FeatureSet.ProtoLimitsFeature.copy(
    body: FeatureSet.ProtoLimitsFeature.Builder.() -> Unit = {},
): FeatureSet.ProtoLimitsFeature {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the codec that encodes and decodes `FeatureSetEditionDefault` messages.
 */
public val FeatureSetDefaults.FeatureSetEditionDefault.Companion.codec: ProtoCodec<FeatureSetDefaults.FeatureSetEditionDefault> get() = FeatureSetDefaultsInternal.FeatureSetEditionDefaultInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    edition = ...
 * }
 * ```
 */
public fun FeatureSetDefaults.FeatureSetEditionDefault.copy(
    body: FeatureSetDefaults.FeatureSetEditionDefault.Builder.() -> Unit = {},
): FeatureSetDefaults.FeatureSetEditionDefault {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [FeatureSetDefaults.FeatureSetEditionDefault] instance.
 */
public val FeatureSetDefaults.FeatureSetEditionDefault.presence: FeatureSetDefaultsPresence.FeatureSetEditionDefault get() = this.asInternal()._presence

/**
 * Returns the value of the `edition` field if present, otherwise null.
 */
public val FeatureSetDefaults.FeatureSetEditionDefault.editionOrNull: Edition? get() = if (this.presence.hasEdition) this.edition else null

/**
 * Returns the value of the `overridableFeatures` field if present, otherwise null.
 */
public val FeatureSetDefaults.FeatureSetEditionDefault.overridableFeaturesOrNull: FeatureSet? get() = if (this.presence.hasOverridableFeatures) this.overridableFeatures else null

/**
 * Returns the value of the `fixedFeatures` field if present, otherwise null.
 */
public val FeatureSetDefaults.FeatureSetEditionDefault.fixedFeaturesOrNull: FeatureSet? get() = if (this.presence.hasFixedFeatures) this.fixedFeatures else null

/**
 * Returns the codec that encodes and decodes `Location` messages.
 */
public val SourceCodeInfo.Location.Companion.codec: ProtoCodec<SourceCodeInfo.Location> get() = SourceCodeInfoInternal.LocationInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    path = ...
 * }
 * ```
 */
public fun SourceCodeInfo.Location.copy(
    body: SourceCodeInfo.Location.Builder.() -> Unit = {},
): SourceCodeInfo.Location {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [SourceCodeInfo.Location] instance.
 */
public val SourceCodeInfo.Location.presence: SourceCodeInfoPresence.Location get() = this.asInternal()._presence

/**
 * Returns the value of the `leadingComments` field if present, otherwise null.
 */
public val SourceCodeInfo.Location.leadingCommentsOrNull: String? get() = if (this.presence.hasLeadingComments) this.leadingComments else null

/**
 * Returns the value of the `trailingComments` field if present, otherwise null.
 */
public val SourceCodeInfo.Location.trailingCommentsOrNull: String? get() = if (this.presence.hasTrailingComments) this.trailingComments else null

/**
 * Returns the codec that encodes and decodes `Annotation` messages.
 */
public val GeneratedCodeInfo.Annotation.Companion.codec: ProtoCodec<GeneratedCodeInfo.Annotation> get() = GeneratedCodeInfoInternal.AnnotationInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    path = ...
 * }
 * ```
 */
public fun GeneratedCodeInfo.Annotation.copy(
    body: GeneratedCodeInfo.Annotation.Builder.() -> Unit = {},
): GeneratedCodeInfo.Annotation {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [GeneratedCodeInfo.Annotation] instance.
 */
public val GeneratedCodeInfo.Annotation.presence: GeneratedCodeInfoPresence.Annotation get() = this.asInternal()._presence

/**
 * Returns the value of the `sourceFile` field if present, otherwise null.
 */
public val GeneratedCodeInfo.Annotation.sourceFileOrNull: String? get() = if (this.presence.hasSourceFile) this.sourceFile else null

/**
 * Returns the value of the `begin` field if present, otherwise null.
 */
public val GeneratedCodeInfo.Annotation.beginOrNull: Int? get() = if (this.presence.hasBegin) this.begin else null

/**
 * Returns the value of the `end` field if present, otherwise null.
 */
public val GeneratedCodeInfo.Annotation.endOrNull: Int? get() = if (this.presence.hasEnd) this.end else null

/**
 * Returns the value of the `semantic` field if present, otherwise null.
 */
public val GeneratedCodeInfo.Annotation.semanticOrNull: GeneratedCodeInfo.Annotation.Semantic? get() = if (this.presence.hasSemantic) this.semantic else null

@SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
public interface FileDescriptorSetPresence

/**
 * Interface providing field-presence information for [FileDescriptorProto] messages.
 * Retrieve it via the [FileDescriptorProto.presence] extension property.
 */
@SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
public interface FileDescriptorProtoPresence {
    public val hasName: Boolean

    public val hasPackage: Boolean

    public val hasOptions: Boolean

    public val hasSourceCodeInfo: Boolean

    public val hasSyntax: Boolean

    public val hasEdition: Boolean
}

/**
 * Interface providing field-presence information for [DescriptorProto] messages.
 * Retrieve it via the [DescriptorProto.presence] extension property.
 */
@SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
public interface DescriptorProtoPresence {
    public val hasName: Boolean

    public val hasOptions: Boolean

    public val hasVisibility: Boolean

    /**
     * Interface providing field-presence information for [DescriptorProto.ExtensionRange] messages.
     * Retrieve it via the [DescriptorProto.ExtensionRange.presence] extension property.
     */
    @SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
    public interface ExtensionRange {
        public val hasStart: Boolean

        public val hasEnd: Boolean

        public val hasOptions: Boolean
    }

    /**
     * Interface providing field-presence information for [DescriptorProto.ReservedRange] messages.
     * Retrieve it via the [DescriptorProto.ReservedRange.presence] extension property.
     */
    @SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
    public interface ReservedRange {
        public val hasStart: Boolean

        public val hasEnd: Boolean
    }
}

/**
 * Interface providing field-presence information for [ExtensionRangeOptions] messages.
 * Retrieve it via the [ExtensionRangeOptions.presence] extension property.
 */
@SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
public interface ExtensionRangeOptionsPresence {
    public val hasFeatures: Boolean

    public val hasVerification: Boolean

    /**
     * Interface providing field-presence information for [ExtensionRangeOptions.Declaration] messages.
     * Retrieve it via the [ExtensionRangeOptions.Declaration.presence] extension property.
     */
    @SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
    public interface Declaration {
        public val hasNumber: Boolean

        public val hasFullName: Boolean

        public val hasType: Boolean

        public val hasReserved: Boolean

        public val hasRepeated: Boolean
    }
}

/**
 * Interface providing field-presence information for [FieldDescriptorProto] messages.
 * Retrieve it via the [FieldDescriptorProto.presence] extension property.
 */
@SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
public interface FieldDescriptorProtoPresence {
    public val hasName: Boolean

    public val hasNumber: Boolean

    public val hasLabel: Boolean

    public val hasType: Boolean

    public val hasTypeName: Boolean

    public val hasExtendee: Boolean

    public val hasDefaultValue: Boolean

    public val hasOneofIndex: Boolean

    public val hasJsonName: Boolean

    public val hasOptions: Boolean

    public val hasProto3Optional: Boolean
}

/**
 * Interface providing field-presence information for [OneofDescriptorProto] messages.
 * Retrieve it via the [OneofDescriptorProto.presence] extension property.
 */
@SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
public interface OneofDescriptorProtoPresence {
    public val hasName: Boolean

    public val hasOptions: Boolean
}

/**
 * Interface providing field-presence information for [EnumDescriptorProto] messages.
 * Retrieve it via the [EnumDescriptorProto.presence] extension property.
 */
@SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
public interface EnumDescriptorProtoPresence {
    public val hasName: Boolean

    public val hasOptions: Boolean

    public val hasVisibility: Boolean

    /**
     * Interface providing field-presence information for [EnumDescriptorProto.EnumReservedRange] messages.
     * Retrieve it via the [EnumDescriptorProto.EnumReservedRange.presence] extension property.
     */
    @SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
    public interface EnumReservedRange {
        public val hasStart: Boolean

        public val hasEnd: Boolean
    }
}

/**
 * Interface providing field-presence information for [EnumValueDescriptorProto] messages.
 * Retrieve it via the [EnumValueDescriptorProto.presence] extension property.
 */
@SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
public interface EnumValueDescriptorProtoPresence {
    public val hasName: Boolean

    public val hasNumber: Boolean

    public val hasOptions: Boolean
}

/**
 * Interface providing field-presence information for [ServiceDescriptorProto] messages.
 * Retrieve it via the [ServiceDescriptorProto.presence] extension property.
 */
@SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
public interface ServiceDescriptorProtoPresence {
    public val hasName: Boolean

    public val hasOptions: Boolean
}

/**
 * Interface providing field-presence information for [MethodDescriptorProto] messages.
 * Retrieve it via the [MethodDescriptorProto.presence] extension property.
 */
@SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
public interface MethodDescriptorProtoPresence {
    public val hasName: Boolean

    public val hasInputType: Boolean

    public val hasOutputType: Boolean

    public val hasOptions: Boolean

    public val hasClientStreaming: Boolean

    public val hasServerStreaming: Boolean
}

/**
 * Interface providing field-presence information for [FileOptions] messages.
 * Retrieve it via the [FileOptions.presence] extension property.
 */
@SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
public interface FileOptionsPresence {
    public val hasJavaPackage: Boolean

    public val hasJavaOuterClassname: Boolean

    public val hasJavaMultipleFiles: Boolean

    public val hasJavaGenerateEqualsAndHash: Boolean

    public val hasJavaStringCheckUtf8: Boolean

    public val hasOptimizeFor: Boolean

    public val hasGoPackage: Boolean

    public val hasCcGenericServices: Boolean

    public val hasJavaGenericServices: Boolean

    public val hasPyGenericServices: Boolean

    public val hasDeprecated: Boolean

    public val hasCcEnableArenas: Boolean

    public val hasObjcClassPrefix: Boolean

    public val hasCsharpNamespace: Boolean

    public val hasSwiftPrefix: Boolean

    public val hasPhpClassPrefix: Boolean

    public val hasPhpNamespace: Boolean

    public val hasPhpMetadataNamespace: Boolean

    public val hasRubyPackage: Boolean

    public val hasFeatures: Boolean
}

/**
 * Interface providing field-presence information for [MessageOptions] messages.
 * Retrieve it via the [MessageOptions.presence] extension property.
 */
@SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
public interface MessageOptionsPresence {
    public val hasMessageSetWireFormat: Boolean

    public val hasNoStandardDescriptorAccessor: Boolean

    public val hasDeprecated: Boolean

    public val hasMapEntry: Boolean

    public val hasDeprecatedLegacyJsonFieldConflicts: Boolean

    public val hasFeatures: Boolean
}

/**
 * Interface providing field-presence information for [FieldOptions] messages.
 * Retrieve it via the [FieldOptions.presence] extension property.
 */
@SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
public interface FieldOptionsPresence {
    public val hasCtype: Boolean

    public val hasPacked: Boolean

    public val hasJstype: Boolean

    public val hasLazy: Boolean

    public val hasUnverifiedLazy: Boolean

    public val hasDeprecated: Boolean

    public val hasWeak: Boolean

    public val hasDebugRedact: Boolean

    public val hasRetention: Boolean

    public val hasFeatures: Boolean

    public val hasFeatureSupport: Boolean

    /**
     * Interface providing field-presence information for [FieldOptions.EditionDefault] messages.
     * Retrieve it via the [FieldOptions.EditionDefault.presence] extension property.
     */
    @SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
    public interface EditionDefault {
        public val hasEdition: Boolean

        public val hasValue: Boolean
    }

    /**
     * Interface providing field-presence information for [FieldOptions.FeatureSupport] messages.
     * Retrieve it via the [FieldOptions.FeatureSupport.presence] extension property.
     */
    @SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
    public interface FeatureSupport {
        public val hasEditionIntroduced: Boolean

        public val hasEditionDeprecated: Boolean

        public val hasDeprecationWarning: Boolean

        public val hasEditionRemoved: Boolean

        public val hasRemovalError: Boolean
    }
}

/**
 * Interface providing field-presence information for [OneofOptions] messages.
 * Retrieve it via the [OneofOptions.presence] extension property.
 */
@SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
public interface OneofOptionsPresence {
    public val hasFeatures: Boolean
}

/**
 * Interface providing field-presence information for [EnumOptions] messages.
 * Retrieve it via the [EnumOptions.presence] extension property.
 */
@SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
public interface EnumOptionsPresence {
    public val hasAllowAlias: Boolean

    public val hasDeprecated: Boolean

    public val hasDeprecatedLegacyJsonFieldConflicts: Boolean

    public val hasFeatures: Boolean
}

/**
 * Interface providing field-presence information for [EnumValueOptions] messages.
 * Retrieve it via the [EnumValueOptions.presence] extension property.
 */
@SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
public interface EnumValueOptionsPresence {
    public val hasDeprecated: Boolean

    public val hasFeatures: Boolean

    public val hasDebugRedact: Boolean

    public val hasFeatureSupport: Boolean
}

/**
 * Interface providing field-presence information for [ServiceOptions] messages.
 * Retrieve it via the [ServiceOptions.presence] extension property.
 */
@SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
public interface ServiceOptionsPresence {
    public val hasFeatures: Boolean

    public val hasDeprecated: Boolean
}

/**
 * Interface providing field-presence information for [MethodOptions] messages.
 * Retrieve it via the [MethodOptions.presence] extension property.
 */
@SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
public interface MethodOptionsPresence {
    public val hasDeprecated: Boolean

    public val hasIdempotencyLevel: Boolean

    public val hasFeatures: Boolean
}

/**
 * Interface providing field-presence information for [UninterpretedOption] messages.
 * Retrieve it via the [UninterpretedOption.presence] extension property.
 */
@SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
public interface UninterpretedOptionPresence {
    public val hasIdentifierValue: Boolean

    public val hasPositiveIntValue: Boolean

    public val hasNegativeIntValue: Boolean

    public val hasDoubleValue: Boolean

    public val hasStringValue: Boolean

    public val hasAggregateValue: Boolean

    /**
     * Interface providing field-presence information for [UninterpretedOption.NamePart] messages.
     * Retrieve it via the [UninterpretedOption.NamePart.presence] extension property.
     */
    @SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
    public interface NamePart {
        public val hasNamePart: Boolean

        public val hasIsExtension: Boolean
    }
}

/**
 * Interface providing field-presence information for [FeatureSet] messages.
 * Retrieve it via the [FeatureSet.presence] extension property.
 */
@SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
public interface FeatureSetPresence {
    public val hasFieldPresence: Boolean

    public val hasEnumType: Boolean

    public val hasRepeatedFieldEncoding: Boolean

    public val hasUtf8Validation: Boolean

    public val hasMessageEncoding: Boolean

    public val hasJsonFormat: Boolean

    public val hasEnforceNamingStyle: Boolean

    public val hasDefaultSymbolVisibility: Boolean

    public val hasEnforceProtoLimits: Boolean
}

/**
 * Interface providing field-presence information for [FeatureSetDefaults] messages.
 * Retrieve it via the [FeatureSetDefaults.presence] extension property.
 */
@SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
public interface FeatureSetDefaultsPresence {
    public val hasMinimumEdition: Boolean

    public val hasMaximumEdition: Boolean

    /**
     * Interface providing field-presence information for [FeatureSetDefaults.FeatureSetEditionDefault] messages.
     * Retrieve it via the [FeatureSetDefaults.FeatureSetEditionDefault.presence] extension property.
     */
    @SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
    public interface FeatureSetEditionDefault {
        public val hasEdition: Boolean

        public val hasOverridableFeatures: Boolean

        public val hasFixedFeatures: Boolean
    }
}

@SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
public interface SourceCodeInfoPresence {
    /**
     * Interface providing field-presence information for [SourceCodeInfo.Location] messages.
     * Retrieve it via the [SourceCodeInfo.Location.presence] extension property.
     */
    @SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
    public interface Location {
        public val hasLeadingComments: Boolean

        public val hasTrailingComments: Boolean
    }
}

@SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
public interface GeneratedCodeInfoPresence {
    /**
     * Interface providing field-presence information for [GeneratedCodeInfo.Annotation] messages.
     * Retrieve it via the [GeneratedCodeInfo.Annotation.presence] extension property.
     */
    @SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
    public interface Annotation {
        public val hasSourceFile: Boolean

        public val hasBegin: Boolean

        public val hasEnd: Boolean

        public val hasSemantic: Boolean
    }
}
