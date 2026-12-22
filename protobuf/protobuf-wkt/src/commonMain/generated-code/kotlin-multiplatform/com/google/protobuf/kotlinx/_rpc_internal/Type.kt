@file:OptIn(ExperimentalRpcApi::class, InternalRpcApi::class)
@file:Suppress("PropertyName", "CanBeVal", "ConstPropertyName", "LocalVariableName", "DuplicatedCode")

package com.google.protobuf.kotlinx

import kotlin.reflect.cast
import kotlinx.io.Buffer
import kotlinx.protobuf.ProtoConfig
import kotlinx.protobuf.ProtobufDecodingException
import kotlinx.protobuf.internal.InternalMessage
import kotlinx.protobuf.internal.InternalPresenceObject
import kotlinx.protobuf.internal.MsgFieldDelegate
import kotlinx.protobuf.internal.ProtoDescriptor
import kotlinx.protobuf.internal.ProtoGrpcMarshaller
import kotlinx.protobuf.internal.ProtoMessageCodec
import kotlinx.protobuf.internal.WireDecoder
import kotlinx.protobuf.internal.WireEncoder
import kotlinx.protobuf.internal.WireSize
import kotlinx.protobuf.internal.WireTag
import kotlinx.protobuf.internal.WireType
import kotlinx.rpc.internal.utils.ExperimentalRpcApi
import kotlinx.rpc.internal.utils.InternalRpcApi

@InternalRpcApi
public class TypeInternal: Type.Builder, InternalMessage(fieldsWithPresence = 1) {
    @InternalRpcApi
    internal object PresenceIndices {
        const val sourceContext: Int = 0
    }

    @InternalRpcApi
    public override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    public override val _unknownFields: Buffer = Buffer()

    internal val __nameDelegate: MsgFieldDelegate<String> = MsgFieldDelegate { "" }
    public override var name: String by __nameDelegate
    internal val __fieldsDelegate: MsgFieldDelegate<List<Field>> = MsgFieldDelegate { emptyList() }
    public override var fields: List<Field> by __fieldsDelegate
    internal val __oneofsDelegate: MsgFieldDelegate<List<String>> = MsgFieldDelegate { emptyList() }
    public override var oneofs: List<String> by __oneofsDelegate
    internal val __optionsDelegate: MsgFieldDelegate<List<Option>> = MsgFieldDelegate { emptyList() }
    public override var options: List<Option> by __optionsDelegate
    internal val __sourceContextDelegate: MsgFieldDelegate<SourceContext> = MsgFieldDelegate(PresenceIndices.sourceContext) { SourceContextInternal.DEFAULT }
    public override var sourceContext: SourceContext by __sourceContextDelegate
    public override fun clearSourceContext() {
        __sourceContextDelegate.clearField(this)
    }

    internal val __syntaxDelegate: MsgFieldDelegate<Syntax> = MsgFieldDelegate { Syntax.PROTO2 }
    public override var syntax: Syntax by __syntaxDelegate
    internal val __editionDelegate: MsgFieldDelegate<String> = MsgFieldDelegate { "" }
    public override var edition: String by __editionDelegate

    private val _owner: TypeInternal = this

    @InternalRpcApi
    public val _presence: TypePresence = object : TypePresence, InternalPresenceObject {
        public override val _message: TypeInternal get() = _owner

        public override val hasSourceContext: Boolean get() = presenceMask[PresenceIndices.sourceContext]
    }

    public override fun hashCode(): Int {
        var result = this.name.hashCode()
        result = 31 * result + this.fields.hashCode()
        result = 31 * result + this.oneofs.hashCode()
        result = 31 * result + this.options.hashCode()
        result = 31 * result + if (presenceMask[PresenceIndices.sourceContext]) this.sourceContext.hashCode() else 0
        result = 31 * result + this.syntax.hashCode()
        result = 31 * result + this.edition.hashCode()
        return result
    }

    public override fun equals(other: kotlin.Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as TypeInternal
        if (presenceMask != other.presenceMask) return false
        if (this.name != other.name) return false
        if (this.fields != other.fields) return false
        if (this.oneofs != other.oneofs) return false
        if (this.options != other.options) return false
        if (presenceMask[PresenceIndices.sourceContext] && this.sourceContext != other.sourceContext) return false
        if (this.syntax != other.syntax) return false
        return this.edition == other.edition
    }

    public override fun toString(): String {
        return asString()
    }

    public fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val nextIndentString = " ".repeat(indent + 4)
        val builder = StringBuilder()
        builder.appendLine("Type(")
        builder.appendLine("${nextIndentString}name=${this.name},")
        builder.appendLine("${nextIndentString}fields=${this.fields},")
        builder.appendLine("${nextIndentString}oneofs=${this.oneofs},")
        builder.appendLine("${nextIndentString}options=${this.options},")
        if (presenceMask[PresenceIndices.sourceContext]) {
            builder.appendLine("${nextIndentString}sourceContext=${this.sourceContext.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}sourceContext=<unset>,")
        }

        builder.appendLine("${nextIndentString}syntax=${this.syntax},")
        builder.appendLine("${nextIndentString}edition=${this.edition},")
        builder.append("${indentString})")
        return builder.toString()
    }

    public override fun copyInternal(): TypeInternal {
        return copyInternal { }
    }

    @InternalRpcApi
    public fun copyInternal(body: TypeInternal.() -> Unit): TypeInternal {
        val copy = TypeInternal()
        copy.name = this.name
        copy.fields = this.fields.map { it.copy() }
        copy.oneofs = this.oneofs.map { it }
        copy.options = this.options.map { it.copy() }
        if (presenceMask[PresenceIndices.sourceContext]) {
            copy.sourceContext = this.sourceContext.copy()
        }

        copy.syntax = this.syntax
        copy.edition = this.edition
        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    public object CODEC: ProtoMessageCodec<Type, TypeInternal>() {
        public override fun asInternal(value: Type): TypeInternal {
            return value.asInternal()
        }

        public override fun newInternal(): TypeInternal {
            return TypeInternal()
        }

        public override fun encodeWith(
            message: TypeInternal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        public override fun decodeWith(
            message: TypeInternal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            TypeInternal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    public object MARSHALLER: ProtoGrpcMarshaller<Type>(CODEC)

    @InternalRpcApi
    public object DESCRIPTOR: ProtoDescriptor<Type> {
        public override val fullName: String = "google.protobuf.Type"

        public override val codec: ProtoMessageCodec<Type, *> get() = CODEC
    }

    @InternalRpcApi
    public companion object {
        public val DEFAULT: Type by lazy { TypeInternal() }
    }
}

@InternalRpcApi
public class FieldInternal: Field.Builder, InternalMessage(fieldsWithPresence = 0) {
    @InternalRpcApi
    public override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    public override val _unknownFields: Buffer = Buffer()

    internal val __kindDelegate: MsgFieldDelegate<Field.Kind> = MsgFieldDelegate { Field.Kind.TYPE_UNKNOWN }
    public override var kind: Field.Kind by __kindDelegate
    internal val __cardinalityDelegate: MsgFieldDelegate<Field.Cardinality> = MsgFieldDelegate { Field.Cardinality.UNKNOWN }
    public override var cardinality: Field.Cardinality by __cardinalityDelegate
    internal val __numberDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
    public override var number: Int by __numberDelegate
    internal val __nameDelegate: MsgFieldDelegate<String> = MsgFieldDelegate { "" }
    public override var name: String by __nameDelegate
    internal val __typeUrlDelegate: MsgFieldDelegate<String> = MsgFieldDelegate { "" }
    public override var typeUrl: String by __typeUrlDelegate
    internal val __oneofIndexDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
    public override var oneofIndex: Int by __oneofIndexDelegate
    internal val __packedDelegate: MsgFieldDelegate<Boolean> = MsgFieldDelegate { false }
    public override var packed: Boolean by __packedDelegate
    internal val __optionsDelegate: MsgFieldDelegate<List<Option>> = MsgFieldDelegate { emptyList() }
    public override var options: List<Option> by __optionsDelegate
    internal val __jsonNameDelegate: MsgFieldDelegate<String> = MsgFieldDelegate { "" }
    public override var jsonName: String by __jsonNameDelegate
    internal val __defaultValueDelegate: MsgFieldDelegate<String> = MsgFieldDelegate { "" }
    public override var defaultValue: String by __defaultValueDelegate

    public override fun hashCode(): Int {
        var result = this.kind.hashCode()
        result = 31 * result + this.cardinality.hashCode()
        result = 31 * result + this.number.hashCode()
        result = 31 * result + this.name.hashCode()
        result = 31 * result + this.typeUrl.hashCode()
        result = 31 * result + this.oneofIndex.hashCode()
        result = 31 * result + this.packed.hashCode()
        result = 31 * result + this.options.hashCode()
        result = 31 * result + this.jsonName.hashCode()
        result = 31 * result + this.defaultValue.hashCode()
        return result
    }

    public override fun equals(other: kotlin.Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as FieldInternal
        if (this.kind != other.kind) return false
        if (this.cardinality != other.cardinality) return false
        if (this.number != other.number) return false
        if (this.name != other.name) return false
        if (this.typeUrl != other.typeUrl) return false
        if (this.oneofIndex != other.oneofIndex) return false
        if (this.packed != other.packed) return false
        if (this.options != other.options) return false
        if (this.jsonName != other.jsonName) return false
        return this.defaultValue == other.defaultValue
    }

    public override fun toString(): String {
        return asString()
    }

    public fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val nextIndentString = " ".repeat(indent + 4)
        val builder = StringBuilder()
        builder.appendLine("Field(")
        builder.appendLine("${nextIndentString}kind=${this.kind},")
        builder.appendLine("${nextIndentString}cardinality=${this.cardinality},")
        builder.appendLine("${nextIndentString}number=${this.number},")
        builder.appendLine("${nextIndentString}name=${this.name},")
        builder.appendLine("${nextIndentString}typeUrl=${this.typeUrl},")
        builder.appendLine("${nextIndentString}oneofIndex=${this.oneofIndex},")
        builder.appendLine("${nextIndentString}packed=${this.packed},")
        builder.appendLine("${nextIndentString}options=${this.options},")
        builder.appendLine("${nextIndentString}jsonName=${this.jsonName},")
        builder.appendLine("${nextIndentString}defaultValue=${this.defaultValue},")
        builder.append("${indentString})")
        return builder.toString()
    }

    public override fun copyInternal(): FieldInternal {
        return copyInternal { }
    }

    @InternalRpcApi
    public fun copyInternal(body: FieldInternal.() -> Unit): FieldInternal {
        val copy = FieldInternal()
        copy.kind = this.kind
        copy.cardinality = this.cardinality
        copy.number = this.number
        copy.name = this.name
        copy.typeUrl = this.typeUrl
        copy.oneofIndex = this.oneofIndex
        copy.packed = this.packed
        copy.options = this.options.map { it.copy() }
        copy.jsonName = this.jsonName
        copy.defaultValue = this.defaultValue
        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    public object CODEC: ProtoMessageCodec<Field, FieldInternal>() {
        public override fun asInternal(value: Field): FieldInternal {
            return value.asInternal()
        }

        public override fun newInternal(): FieldInternal {
            return FieldInternal()
        }

        public override fun encodeWith(
            message: FieldInternal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        public override fun decodeWith(
            message: FieldInternal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            FieldInternal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    public object MARSHALLER: ProtoGrpcMarshaller<Field>(CODEC)

    @InternalRpcApi
    public object DESCRIPTOR: ProtoDescriptor<Field> {
        public override val fullName: String = "google.protobuf.Field"

        public override val codec: ProtoMessageCodec<Field, *> get() = CODEC
    }

    @InternalRpcApi
    public companion object {
        public val DEFAULT: Field by lazy { FieldInternal() }
    }
}

@InternalRpcApi
public class EnumInternal: Enum.Builder, InternalMessage(fieldsWithPresence = 1) {
    @InternalRpcApi
    internal object PresenceIndices {
        const val sourceContext: Int = 0
    }

    @InternalRpcApi
    public override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    public override val _unknownFields: Buffer = Buffer()

    internal val __nameDelegate: MsgFieldDelegate<String> = MsgFieldDelegate { "" }
    public override var name: String by __nameDelegate
    internal val __enumvalueDelegate: MsgFieldDelegate<List<EnumValue>> = MsgFieldDelegate { emptyList() }
    public override var enumvalue: List<EnumValue> by __enumvalueDelegate
    internal val __optionsDelegate: MsgFieldDelegate<List<Option>> = MsgFieldDelegate { emptyList() }
    public override var options: List<Option> by __optionsDelegate
    internal val __sourceContextDelegate: MsgFieldDelegate<SourceContext> = MsgFieldDelegate(PresenceIndices.sourceContext) { SourceContextInternal.DEFAULT }
    public override var sourceContext: SourceContext by __sourceContextDelegate
    public override fun clearSourceContext() {
        __sourceContextDelegate.clearField(this)
    }

    internal val __syntaxDelegate: MsgFieldDelegate<Syntax> = MsgFieldDelegate { Syntax.PROTO2 }
    public override var syntax: Syntax by __syntaxDelegate
    internal val __editionDelegate: MsgFieldDelegate<String> = MsgFieldDelegate { "" }
    public override var edition: String by __editionDelegate

    private val _owner: EnumInternal = this

    @InternalRpcApi
    public val _presence: EnumPresence = object : EnumPresence, InternalPresenceObject {
        public override val _message: EnumInternal get() = _owner

        public override val hasSourceContext: Boolean get() = presenceMask[PresenceIndices.sourceContext]
    }

    public override fun hashCode(): Int {
        var result = this.name.hashCode()
        result = 31 * result + this.enumvalue.hashCode()
        result = 31 * result + this.options.hashCode()
        result = 31 * result + if (presenceMask[PresenceIndices.sourceContext]) this.sourceContext.hashCode() else 0
        result = 31 * result + this.syntax.hashCode()
        result = 31 * result + this.edition.hashCode()
        return result
    }

    public override fun equals(other: kotlin.Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as EnumInternal
        if (presenceMask != other.presenceMask) return false
        if (this.name != other.name) return false
        if (this.enumvalue != other.enumvalue) return false
        if (this.options != other.options) return false
        if (presenceMask[PresenceIndices.sourceContext] && this.sourceContext != other.sourceContext) return false
        if (this.syntax != other.syntax) return false
        return this.edition == other.edition
    }

    public override fun toString(): String {
        return asString()
    }

    public fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val nextIndentString = " ".repeat(indent + 4)
        val builder = StringBuilder()
        builder.appendLine("Enum(")
        builder.appendLine("${nextIndentString}name=${this.name},")
        builder.appendLine("${nextIndentString}enumvalue=${this.enumvalue},")
        builder.appendLine("${nextIndentString}options=${this.options},")
        if (presenceMask[PresenceIndices.sourceContext]) {
            builder.appendLine("${nextIndentString}sourceContext=${this.sourceContext.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}sourceContext=<unset>,")
        }

        builder.appendLine("${nextIndentString}syntax=${this.syntax},")
        builder.appendLine("${nextIndentString}edition=${this.edition},")
        builder.append("${indentString})")
        return builder.toString()
    }

    public override fun copyInternal(): EnumInternal {
        return copyInternal { }
    }

    @InternalRpcApi
    public fun copyInternal(body: EnumInternal.() -> Unit): EnumInternal {
        val copy = EnumInternal()
        copy.name = this.name
        copy.enumvalue = this.enumvalue.map { it.copy() }
        copy.options = this.options.map { it.copy() }
        if (presenceMask[PresenceIndices.sourceContext]) {
            copy.sourceContext = this.sourceContext.copy()
        }

        copy.syntax = this.syntax
        copy.edition = this.edition
        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    public object CODEC: ProtoMessageCodec<Enum, EnumInternal>() {
        public override fun asInternal(value: Enum): EnumInternal {
            return value.asInternal()
        }

        public override fun newInternal(): EnumInternal {
            return EnumInternal()
        }

        public override fun encodeWith(
            message: EnumInternal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        public override fun decodeWith(
            message: EnumInternal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            EnumInternal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    public object MARSHALLER: ProtoGrpcMarshaller<Enum>(CODEC)

    @InternalRpcApi
    public object DESCRIPTOR: ProtoDescriptor<Enum> {
        public override val fullName: String = "google.protobuf.Enum"

        public override val codec: ProtoMessageCodec<Enum, *> get() = CODEC
    }

    @InternalRpcApi
    public companion object {
        public val DEFAULT: Enum by lazy { EnumInternal() }
    }
}

@InternalRpcApi
public class EnumValueInternal: EnumValue.Builder, InternalMessage(fieldsWithPresence = 0) {
    @InternalRpcApi
    public override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    public override val _unknownFields: Buffer = Buffer()

    internal val __nameDelegate: MsgFieldDelegate<String> = MsgFieldDelegate { "" }
    public override var name: String by __nameDelegate
    internal val __numberDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
    public override var number: Int by __numberDelegate
    internal val __optionsDelegate: MsgFieldDelegate<List<Option>> = MsgFieldDelegate { emptyList() }
    public override var options: List<Option> by __optionsDelegate

    public override fun hashCode(): Int {
        var result = this.name.hashCode()
        result = 31 * result + this.number.hashCode()
        result = 31 * result + this.options.hashCode()
        return result
    }

    public override fun equals(other: kotlin.Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as EnumValueInternal
        if (this.name != other.name) return false
        if (this.number != other.number) return false
        return this.options == other.options
    }

    public override fun toString(): String {
        return asString()
    }

    public fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val nextIndentString = " ".repeat(indent + 4)
        val builder = StringBuilder()
        builder.appendLine("EnumValue(")
        builder.appendLine("${nextIndentString}name=${this.name},")
        builder.appendLine("${nextIndentString}number=${this.number},")
        builder.appendLine("${nextIndentString}options=${this.options},")
        builder.append("${indentString})")
        return builder.toString()
    }

    public override fun copyInternal(): EnumValueInternal {
        return copyInternal { }
    }

    @InternalRpcApi
    public fun copyInternal(body: EnumValueInternal.() -> Unit): EnumValueInternal {
        val copy = EnumValueInternal()
        copy.name = this.name
        copy.number = this.number
        copy.options = this.options.map { it.copy() }
        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    public object CODEC: ProtoMessageCodec<EnumValue, EnumValueInternal>() {
        public override fun asInternal(value: EnumValue): EnumValueInternal {
            return value.asInternal()
        }

        public override fun newInternal(): EnumValueInternal {
            return EnumValueInternal()
        }

        public override fun encodeWith(
            message: EnumValueInternal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        public override fun decodeWith(
            message: EnumValueInternal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            EnumValueInternal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    public object MARSHALLER: ProtoGrpcMarshaller<EnumValue>(CODEC)

    @InternalRpcApi
    public object DESCRIPTOR: ProtoDescriptor<EnumValue> {
        public override val fullName: String = "google.protobuf.EnumValue"

        public override val codec: ProtoMessageCodec<EnumValue, *> get() = CODEC
    }

    @InternalRpcApi
    public companion object {
        public val DEFAULT: EnumValue by lazy { EnumValueInternal() }
    }
}

@InternalRpcApi
public class OptionInternal: Option.Builder, InternalMessage(fieldsWithPresence = 1) {
    @InternalRpcApi
    internal object PresenceIndices {
        const val value: Int = 0
    }

    @InternalRpcApi
    public override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    public override val _unknownFields: Buffer = Buffer()

    internal val __nameDelegate: MsgFieldDelegate<String> = MsgFieldDelegate { "" }
    public override var name: String by __nameDelegate
    internal val __valueDelegate: MsgFieldDelegate<Any> = MsgFieldDelegate(PresenceIndices.value) { AnyInternal.DEFAULT }
    public override var value: Any by __valueDelegate

    public override fun clearValue() {
        __valueDelegate.clearField(this)
    }

    private val _owner: OptionInternal = this

    @InternalRpcApi
    public val _presence: OptionPresence = object : OptionPresence, InternalPresenceObject {
        public override val _message: OptionInternal get() = _owner

        public override val hasValue: Boolean get() = presenceMask[PresenceIndices.value]
    }

    public override fun hashCode(): Int {
        var result = this.name.hashCode()
        result = 31 * result + if (presenceMask[PresenceIndices.value]) this.value.hashCode() else 0
        return result
    }

    public override fun equals(other: kotlin.Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as OptionInternal
        if (presenceMask != other.presenceMask) return false
        if (this.name != other.name) return false
        return !presenceMask[PresenceIndices.value] || this.value == other.value
    }

    public override fun toString(): String {
        return asString()
    }

    public fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val nextIndentString = " ".repeat(indent + 4)
        val builder = StringBuilder()
        builder.appendLine("Option(")
        builder.appendLine("${nextIndentString}name=${this.name},")
        if (presenceMask[PresenceIndices.value]) {
            builder.appendLine("${nextIndentString}value=${this.value.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}value=<unset>,")
        }

        builder.append("${indentString})")
        return builder.toString()
    }

    public override fun copyInternal(): OptionInternal {
        return copyInternal { }
    }

    @InternalRpcApi
    public fun copyInternal(body: OptionInternal.() -> Unit): OptionInternal {
        val copy = OptionInternal()
        copy.name = this.name
        if (presenceMask[PresenceIndices.value]) {
            copy.value = this.value.copy()
        }

        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    public object CODEC: ProtoMessageCodec<Option, OptionInternal>() {
        public override fun asInternal(value: Option): OptionInternal {
            return value.asInternal()
        }

        public override fun newInternal(): OptionInternal {
            return OptionInternal()
        }

        public override fun encodeWith(
            message: OptionInternal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        public override fun decodeWith(
            message: OptionInternal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            OptionInternal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    public object MARSHALLER: ProtoGrpcMarshaller<Option>(CODEC)

    @InternalRpcApi
    public object DESCRIPTOR: ProtoDescriptor<Option> {
        public override val fullName: String = "google.protobuf.Option"

        public override val codec: ProtoMessageCodec<Option, *> get() = CODEC
    }

    @InternalRpcApi
    public companion object {
        public val DEFAULT: Option by lazy { OptionInternal() }
    }
}

private object TypeInternalTags {
    const val NAME: Int = (1 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val FIELDS: Int = (2 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val ONEOFS: Int = (3 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val OPTIONS: Int = (4 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val SOURCE_CONTEXT: Int = (5 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val SYNTAX: Int = (6 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val EDITION: Int = (7 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
}

private object FieldInternalTags {
    const val KIND: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val CARDINALITY: Int = (2 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val NUMBER: Int = (3 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val NAME: Int = (4 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val TYPE_URL: Int = (6 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val ONEOF_INDEX: Int = (7 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val PACKED: Int = (8 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val OPTIONS: Int = (9 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val JSON_NAME: Int = (10 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val DEFAULT_VALUE: Int = (11 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
}

private object EnumInternalTags {
    const val NAME: Int = (1 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val ENUMVALUE: Int = (2 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val OPTIONS: Int = (3 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val SOURCE_CONTEXT: Int = (4 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val SYNTAX: Int = (5 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val EDITION: Int = (6 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
}

private object EnumValueInternalTags {
    const val NAME: Int = (1 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val NUMBER: Int = (2 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val OPTIONS: Int = (3 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
}

private object OptionInternalTags {
    const val NAME: Int = (1 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val VALUE: Int = (2 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
}

@InternalRpcApi
public fun TypeInternal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (this.name.isNotEmpty()) {
        encoder.writeString(fieldNr = 1, value = this.name)
    }

    if (this.fields.isNotEmpty()) {
        this.fields.forEach {
            encoder.writeMessage(fieldNr = 2, value = it.asInternal()) { encoder -> encodeWith(encoder, config) }
        }
    }

    if (this.oneofs.isNotEmpty()) {
        this.oneofs.forEach {
            encoder.writeString(3, it)
        }
    }

    if (this.options.isNotEmpty()) {
        this.options.forEach {
            encoder.writeMessage(fieldNr = 4, value = it.asInternal()) { encoder -> encodeWith(encoder, config) }
        }
    }

    if (presenceMask[TypeInternal.PresenceIndices.sourceContext]) {
        encoder.writeMessage(fieldNr = 5, value = this.sourceContext.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (this.syntax != Syntax.PROTO2) {
        encoder.writeEnum(fieldNr = 6, value = this.syntax.number)
    }

    if (this.edition.isNotEmpty()) {
        encoder.writeString(fieldNr = 7, value = this.edition)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
public fun TypeInternal.Companion.decodeWith(
    msg: TypeInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TypeInternalTags.NAME -> {
                msg.name = decoder.readString()
            }
            TypeInternalTags.FIELDS -> {
                val target = msg.__fieldsDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = FieldInternal()
                decoder.readMessage(elem.asInternal()) { msg, decoder -> FieldInternal.decodeWith(msg, decoder, config) }
                target.add(elem)
            }
            TypeInternalTags.ONEOFS -> {
                val target = msg.__oneofsDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = decoder.readString()
                target.add(elem)
            }
            TypeInternalTags.OPTIONS -> {
                val target = msg.__optionsDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = OptionInternal()
                decoder.readMessage(elem.asInternal()) { msg, decoder -> OptionInternal.decodeWith(msg, decoder, config) }
                target.add(elem)
            }
            TypeInternalTags.SOURCE_CONTEXT -> {
                val target = msg.__sourceContextDelegate.getOrCreate(msg) { SourceContextInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> SourceContextInternal.decodeWith(msg, decoder, config) }
            }
            TypeInternalTags.SYNTAX -> {
                msg.syntax = Syntax.fromNumber(decoder.readEnum())
            }
            TypeInternalTags.EDITION -> {
                msg.edition = decoder.readString()
            }
            else -> {
                if (tag.wireType == WireType.END_GROUP) {
                    throw ProtobufDecodingException("Unexpected END_GROUP tag.")
                }

                if (config?.discardUnknownFields ?: false) {
                    decoder.skipUnknownField(tag)
                } else {
                    decoder.readUnknownField(tag, msg._unknownFields)
                }
            }
        }
    }
}

private fun TypeInternal.computeSize(): Int {
    var __result = 0
    if (this.name.isNotEmpty()) {
        __result += WireSize.string(this.name).let { WireSize.tag(1, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (this.fields.isNotEmpty()) {
        __result += this.fields.sumOf { element -> element.asInternal()._size.let { WireSize.tag(2, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    if (this.oneofs.isNotEmpty()) {
        __result += this.oneofs.sumOf { element -> WireSize.string(element).let { WireSize.tag(3, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    if (this.options.isNotEmpty()) {
        __result += this.options.sumOf { element -> element.asInternal()._size.let { WireSize.tag(4, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    if (presenceMask[TypeInternal.PresenceIndices.sourceContext]) {
        __result += this.sourceContext.asInternal()._size.let { WireSize.tag(5, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (this.syntax != Syntax.PROTO2) {
        __result += WireSize.tag(6, WireType.VARINT) + WireSize.enum(this.syntax.number)
    }

    if (this.edition.isNotEmpty()) {
        __result += WireSize.string(this.edition).let { WireSize.tag(7, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
public fun Type.asInternal(): TypeInternal {
    return this as? TypeInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
public fun FieldInternal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (this.kind != Field.Kind.TYPE_UNKNOWN) {
        encoder.writeEnum(fieldNr = 1, value = this.kind.number)
    }

    if (this.cardinality != Field.Cardinality.UNKNOWN) {
        encoder.writeEnum(fieldNr = 2, value = this.cardinality.number)
    }

    if (this.number != 0) {
        encoder.writeInt32(fieldNr = 3, value = this.number)
    }

    if (this.name.isNotEmpty()) {
        encoder.writeString(fieldNr = 4, value = this.name)
    }

    if (this.typeUrl.isNotEmpty()) {
        encoder.writeString(fieldNr = 6, value = this.typeUrl)
    }

    if (this.oneofIndex != 0) {
        encoder.writeInt32(fieldNr = 7, value = this.oneofIndex)
    }

    if (this.packed) {
        encoder.writeBool(fieldNr = 8, value = this.packed)
    }

    if (this.options.isNotEmpty()) {
        this.options.forEach {
            encoder.writeMessage(fieldNr = 9, value = it.asInternal()) { encoder -> encodeWith(encoder, config) }
        }
    }

    if (this.jsonName.isNotEmpty()) {
        encoder.writeString(fieldNr = 10, value = this.jsonName)
    }

    if (this.defaultValue.isNotEmpty()) {
        encoder.writeString(fieldNr = 11, value = this.defaultValue)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
public fun FieldInternal.Companion.decodeWith(
    msg: FieldInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            FieldInternalTags.KIND -> {
                msg.kind = Field.Kind.fromNumber(decoder.readEnum())
            }
            FieldInternalTags.CARDINALITY -> {
                msg.cardinality = Field.Cardinality.fromNumber(decoder.readEnum())
            }
            FieldInternalTags.NUMBER -> {
                msg.number = decoder.readInt32()
            }
            FieldInternalTags.NAME -> {
                msg.name = decoder.readString()
            }
            FieldInternalTags.TYPE_URL -> {
                msg.typeUrl = decoder.readString()
            }
            FieldInternalTags.ONEOF_INDEX -> {
                msg.oneofIndex = decoder.readInt32()
            }
            FieldInternalTags.PACKED -> {
                msg.packed = decoder.readBool()
            }
            FieldInternalTags.OPTIONS -> {
                val target = msg.__optionsDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = OptionInternal()
                decoder.readMessage(elem.asInternal()) { msg, decoder -> OptionInternal.decodeWith(msg, decoder, config) }
                target.add(elem)
            }
            FieldInternalTags.JSON_NAME -> {
                msg.jsonName = decoder.readString()
            }
            FieldInternalTags.DEFAULT_VALUE -> {
                msg.defaultValue = decoder.readString()
            }
            else -> {
                if (tag.wireType == WireType.END_GROUP) {
                    throw ProtobufDecodingException("Unexpected END_GROUP tag.")
                }

                if (config?.discardUnknownFields ?: false) {
                    decoder.skipUnknownField(tag)
                } else {
                    decoder.readUnknownField(tag, msg._unknownFields)
                }
            }
        }
    }
}

private fun FieldInternal.computeSize(): Int {
    var __result = 0
    if (this.kind != Field.Kind.TYPE_UNKNOWN) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.enum(this.kind.number)
    }

    if (this.cardinality != Field.Cardinality.UNKNOWN) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.enum(this.cardinality.number)
    }

    if (this.number != 0) {
        __result += WireSize.tag(3, WireType.VARINT) + WireSize.int32(this.number)
    }

    if (this.name.isNotEmpty()) {
        __result += WireSize.string(this.name).let { WireSize.tag(4, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (this.typeUrl.isNotEmpty()) {
        __result += WireSize.string(this.typeUrl).let { WireSize.tag(6, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (this.oneofIndex != 0) {
        __result += WireSize.tag(7, WireType.VARINT) + WireSize.int32(this.oneofIndex)
    }

    if (this.packed) {
        __result += WireSize.tag(8, WireType.VARINT) + WireSize.bool(this.packed)
    }

    if (this.options.isNotEmpty()) {
        __result += this.options.sumOf { element -> element.asInternal()._size.let { WireSize.tag(9, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    if (this.jsonName.isNotEmpty()) {
        __result += WireSize.string(this.jsonName).let { WireSize.tag(10, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (this.defaultValue.isNotEmpty()) {
        __result += WireSize.string(this.defaultValue).let { WireSize.tag(11, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
public fun Field.asInternal(): FieldInternal {
    return this as? FieldInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
public fun EnumInternal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (this.name.isNotEmpty()) {
        encoder.writeString(fieldNr = 1, value = this.name)
    }

    if (this.enumvalue.isNotEmpty()) {
        this.enumvalue.forEach {
            encoder.writeMessage(fieldNr = 2, value = it.asInternal()) { encoder -> encodeWith(encoder, config) }
        }
    }

    if (this.options.isNotEmpty()) {
        this.options.forEach {
            encoder.writeMessage(fieldNr = 3, value = it.asInternal()) { encoder -> encodeWith(encoder, config) }
        }
    }

    if (presenceMask[EnumInternal.PresenceIndices.sourceContext]) {
        encoder.writeMessage(fieldNr = 4, value = this.sourceContext.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (this.syntax != Syntax.PROTO2) {
        encoder.writeEnum(fieldNr = 5, value = this.syntax.number)
    }

    if (this.edition.isNotEmpty()) {
        encoder.writeString(fieldNr = 6, value = this.edition)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
public fun EnumInternal.Companion.decodeWith(
    msg: EnumInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            EnumInternalTags.NAME -> {
                msg.name = decoder.readString()
            }
            EnumInternalTags.ENUMVALUE -> {
                val target = msg.__enumvalueDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = EnumValueInternal()
                decoder.readMessage(elem.asInternal()) { msg, decoder -> EnumValueInternal.decodeWith(msg, decoder, config) }
                target.add(elem)
            }
            EnumInternalTags.OPTIONS -> {
                val target = msg.__optionsDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = OptionInternal()
                decoder.readMessage(elem.asInternal()) { msg, decoder -> OptionInternal.decodeWith(msg, decoder, config) }
                target.add(elem)
            }
            EnumInternalTags.SOURCE_CONTEXT -> {
                val target = msg.__sourceContextDelegate.getOrCreate(msg) { SourceContextInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> SourceContextInternal.decodeWith(msg, decoder, config) }
            }
            EnumInternalTags.SYNTAX -> {
                msg.syntax = Syntax.fromNumber(decoder.readEnum())
            }
            EnumInternalTags.EDITION -> {
                msg.edition = decoder.readString()
            }
            else -> {
                if (tag.wireType == WireType.END_GROUP) {
                    throw ProtobufDecodingException("Unexpected END_GROUP tag.")
                }

                if (config?.discardUnknownFields ?: false) {
                    decoder.skipUnknownField(tag)
                } else {
                    decoder.readUnknownField(tag, msg._unknownFields)
                }
            }
        }
    }
}

private fun EnumInternal.computeSize(): Int {
    var __result = 0
    if (this.name.isNotEmpty()) {
        __result += WireSize.string(this.name).let { WireSize.tag(1, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (this.enumvalue.isNotEmpty()) {
        __result += this.enumvalue.sumOf { element -> element.asInternal()._size.let { WireSize.tag(2, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    if (this.options.isNotEmpty()) {
        __result += this.options.sumOf { element -> element.asInternal()._size.let { WireSize.tag(3, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    if (presenceMask[EnumInternal.PresenceIndices.sourceContext]) {
        __result += this.sourceContext.asInternal()._size.let { WireSize.tag(4, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (this.syntax != Syntax.PROTO2) {
        __result += WireSize.tag(5, WireType.VARINT) + WireSize.enum(this.syntax.number)
    }

    if (this.edition.isNotEmpty()) {
        __result += WireSize.string(this.edition).let { WireSize.tag(6, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
public fun Enum.asInternal(): EnumInternal {
    return this as? EnumInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
public fun EnumValueInternal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (this.name.isNotEmpty()) {
        encoder.writeString(fieldNr = 1, value = this.name)
    }

    if (this.number != 0) {
        encoder.writeInt32(fieldNr = 2, value = this.number)
    }

    if (this.options.isNotEmpty()) {
        this.options.forEach {
            encoder.writeMessage(fieldNr = 3, value = it.asInternal()) { encoder -> encodeWith(encoder, config) }
        }
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
public fun EnumValueInternal.Companion.decodeWith(
    msg: EnumValueInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            EnumValueInternalTags.NAME -> {
                msg.name = decoder.readString()
            }
            EnumValueInternalTags.NUMBER -> {
                msg.number = decoder.readInt32()
            }
            EnumValueInternalTags.OPTIONS -> {
                val target = msg.__optionsDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = OptionInternal()
                decoder.readMessage(elem.asInternal()) { msg, decoder -> OptionInternal.decodeWith(msg, decoder, config) }
                target.add(elem)
            }
            else -> {
                if (tag.wireType == WireType.END_GROUP) {
                    throw ProtobufDecodingException("Unexpected END_GROUP tag.")
                }

                if (config?.discardUnknownFields ?: false) {
                    decoder.skipUnknownField(tag)
                } else {
                    decoder.readUnknownField(tag, msg._unknownFields)
                }
            }
        }
    }
}

private fun EnumValueInternal.computeSize(): Int {
    var __result = 0
    if (this.name.isNotEmpty()) {
        __result += WireSize.string(this.name).let { WireSize.tag(1, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (this.number != 0) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.int32(this.number)
    }

    if (this.options.isNotEmpty()) {
        __result += this.options.sumOf { element -> element.asInternal()._size.let { WireSize.tag(3, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
public fun EnumValue.asInternal(): EnumValueInternal {
    return this as? EnumValueInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
public fun OptionInternal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (this.name.isNotEmpty()) {
        encoder.writeString(fieldNr = 1, value = this.name)
    }

    if (presenceMask[OptionInternal.PresenceIndices.value]) {
        encoder.writeMessage(fieldNr = 2, value = this.value.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
public fun OptionInternal.Companion.decodeWith(
    msg: OptionInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            OptionInternalTags.NAME -> {
                msg.name = decoder.readString()
            }
            OptionInternalTags.VALUE -> {
                val target = msg.__valueDelegate.getOrCreate(msg) { AnyInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> AnyInternal.decodeWith(msg, decoder, config) }
            }
            else -> {
                if (tag.wireType == WireType.END_GROUP) {
                    throw ProtobufDecodingException("Unexpected END_GROUP tag.")
                }

                if (config?.discardUnknownFields ?: false) {
                    decoder.skipUnknownField(tag)
                } else {
                    decoder.readUnknownField(tag, msg._unknownFields)
                }
            }
        }
    }
}

private fun OptionInternal.computeSize(): Int {
    var __result = 0
    if (this.name.isNotEmpty()) {
        __result += WireSize.string(this.name).let { WireSize.tag(1, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[OptionInternal.PresenceIndices.value]) {
        __result += this.value.asInternal()._size.let { WireSize.tag(2, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
public fun Option.asInternal(): OptionInternal {
    return this as? OptionInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
public fun Syntax.Companion.fromNumber(number: Int): Syntax {
    return when (number) {
        0 -> {
            Syntax.PROTO2
        }
        1 -> {
            Syntax.PROTO3
        }
        2 -> {
            Syntax.EDITIONS
        }
        else -> {
            Syntax.UNRECOGNIZED(number)
        }
    }
}

@InternalRpcApi
public fun Field.Kind.Companion.fromNumber(number: Int): Field.Kind {
    return when (number) {
        0 -> {
            Field.Kind.TYPE_UNKNOWN
        }
        1 -> {
            Field.Kind.TYPE_DOUBLE
        }
        2 -> {
            Field.Kind.TYPE_FLOAT
        }
        3 -> {
            Field.Kind.TYPE_INT64
        }
        4 -> {
            Field.Kind.TYPE_UINT64
        }
        5 -> {
            Field.Kind.TYPE_INT32
        }
        6 -> {
            Field.Kind.TYPE_FIXED64
        }
        7 -> {
            Field.Kind.TYPE_FIXED32
        }
        8 -> {
            Field.Kind.TYPE_BOOL
        }
        9 -> {
            Field.Kind.TYPE_STRING
        }
        10 -> {
            Field.Kind.TYPE_GROUP
        }
        11 -> {
            Field.Kind.TYPE_MESSAGE
        }
        12 -> {
            Field.Kind.TYPE_BYTES
        }
        13 -> {
            Field.Kind.TYPE_UINT32
        }
        14 -> {
            Field.Kind.TYPE_ENUM
        }
        15 -> {
            Field.Kind.TYPE_SFIXED32
        }
        16 -> {
            Field.Kind.TYPE_SFIXED64
        }
        17 -> {
            Field.Kind.TYPE_SINT32
        }
        18 -> {
            Field.Kind.TYPE_SINT64
        }
        else -> {
            Field.Kind.UNRECOGNIZED(number)
        }
    }
}

@InternalRpcApi
public fun Field.Cardinality.Companion.fromNumber(number: Int): Field.Cardinality {
    return when (number) {
        0 -> {
            Field.Cardinality.UNKNOWN
        }
        1 -> {
            Field.Cardinality.OPTIONAL
        }
        2 -> {
            Field.Cardinality.REQUIRED
        }
        3 -> {
            Field.Cardinality.REPEATED
        }
        else -> {
            Field.Cardinality.UNRECOGNIZED(number)
        }
    }
}
