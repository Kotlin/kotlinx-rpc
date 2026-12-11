@file:OptIn(ExperimentalRpcApi::class, InternalRpcApi::class)
@file:Suppress("PropertyName", "CanBeVal", "ConstPropertyName", "LocalVariableName", "DuplicatedCode")

package com.google.protobuf.kotlinx

import kotlin.reflect.cast
import kotlinx.io.Buffer
import kotlinx.io.bytestring.ByteString
import kotlinx.io.bytestring.isNotEmpty
import kotlinx.protobuf.ProtoConfig
import kotlinx.protobuf.ProtobufDecodingException
import kotlinx.protobuf.internal.InternalMessage
import kotlinx.protobuf.internal.MsgFieldDelegate
import kotlinx.protobuf.internal.ProtoDescriptor
import kotlinx.protobuf.internal.ProtoGrpcMarshaller
import kotlinx.protobuf.internal.ProtoMessageCodec
import kotlinx.protobuf.internal.WireDecoder
import kotlinx.protobuf.internal.WireEncoder
import kotlinx.protobuf.internal.WireSize
import kotlinx.protobuf.internal.WireTag
import kotlinx.protobuf.internal.WireType
import kotlinx.protobuf.internal.protoToString
import kotlinx.rpc.internal.utils.ExperimentalRpcApi
import kotlinx.rpc.internal.utils.InternalRpcApi

@InternalRpcApi
public class DoubleValueInternal: DoubleValue.Builder, InternalMessage(fieldsWithPresence = 0) {
    @InternalRpcApi
    public override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    public override val _unknownFields: Buffer = Buffer()

    internal val __valueDelegate: MsgFieldDelegate<Double> = MsgFieldDelegate { 0.0 }
    public override var value: Double by __valueDelegate

    public override fun hashCode(): Int {
        var result = this.value.toBits().hashCode()
        return result
    }

    public override fun equals(other: kotlin.Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as DoubleValueInternal
        return this.value.toBits() == other.value.toBits()
    }

    public override fun toString(): String {
        return asString()
    }

    public fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val nextIndentString = " ".repeat(indent + 4)
        val builder = StringBuilder()
        builder.appendLine("DoubleValue(")
        builder.appendLine("${nextIndentString}value=${this.value},")
        builder.append("${indentString})")
        return builder.toString()
    }

    public override fun copyInternal(): DoubleValueInternal {
        return copyInternal { }
    }

    @InternalRpcApi
    public fun copyInternal(body: DoubleValueInternal.() -> Unit): DoubleValueInternal {
        val copy = DoubleValueInternal()
        copy.value = this.value
        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    public object CODEC: ProtoMessageCodec<DoubleValue, DoubleValueInternal>() {
        public override fun asInternal(value: DoubleValue): DoubleValueInternal {
            return value.asInternal()
        }

        public override fun newInternal(): DoubleValueInternal {
            return DoubleValueInternal()
        }

        public override fun encodeWith(
            message: DoubleValueInternal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        public override fun decodeWith(
            message: DoubleValueInternal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            DoubleValueInternal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    public object MARSHALLER: ProtoGrpcMarshaller<DoubleValue>(CODEC)

    @InternalRpcApi
    public object DESCRIPTOR: ProtoDescriptor<DoubleValue> {
        public override val fullName: String = "google.protobuf.DoubleValue"

        public override val codec: ProtoMessageCodec<DoubleValue, *> get() = CODEC
    }

    @InternalRpcApi
    public companion object {
        public val DEFAULT: DoubleValue by lazy { DoubleValueInternal() }
    }
}

@InternalRpcApi
public class FloatValueInternal: FloatValue.Builder, InternalMessage(fieldsWithPresence = 0) {
    @InternalRpcApi
    public override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    public override val _unknownFields: Buffer = Buffer()

    internal val __valueDelegate: MsgFieldDelegate<Float> = MsgFieldDelegate { 0.0f }
    public override var value: Float by __valueDelegate

    public override fun hashCode(): Int {
        var result = this.value.toBits().hashCode()
        return result
    }

    public override fun equals(other: kotlin.Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as FloatValueInternal
        return this.value.toBits() == other.value.toBits()
    }

    public override fun toString(): String {
        return asString()
    }

    public fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val nextIndentString = " ".repeat(indent + 4)
        val builder = StringBuilder()
        builder.appendLine("FloatValue(")
        builder.appendLine("${nextIndentString}value=${this.value},")
        builder.append("${indentString})")
        return builder.toString()
    }

    public override fun copyInternal(): FloatValueInternal {
        return copyInternal { }
    }

    @InternalRpcApi
    public fun copyInternal(body: FloatValueInternal.() -> Unit): FloatValueInternal {
        val copy = FloatValueInternal()
        copy.value = this.value
        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    public object CODEC: ProtoMessageCodec<FloatValue, FloatValueInternal>() {
        public override fun asInternal(value: FloatValue): FloatValueInternal {
            return value.asInternal()
        }

        public override fun newInternal(): FloatValueInternal {
            return FloatValueInternal()
        }

        public override fun encodeWith(
            message: FloatValueInternal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        public override fun decodeWith(
            message: FloatValueInternal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            FloatValueInternal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    public object MARSHALLER: ProtoGrpcMarshaller<FloatValue>(CODEC)

    @InternalRpcApi
    public object DESCRIPTOR: ProtoDescriptor<FloatValue> {
        public override val fullName: String = "google.protobuf.FloatValue"

        public override val codec: ProtoMessageCodec<FloatValue, *> get() = CODEC
    }

    @InternalRpcApi
    public companion object {
        public val DEFAULT: FloatValue by lazy { FloatValueInternal() }
    }
}

@InternalRpcApi
public class Int64ValueInternal: Int64Value.Builder, InternalMessage(fieldsWithPresence = 0) {
    @InternalRpcApi
    public override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    public override val _unknownFields: Buffer = Buffer()

    internal val __valueDelegate: MsgFieldDelegate<Long> = MsgFieldDelegate { 0L }
    public override var value: Long by __valueDelegate

    public override fun hashCode(): Int {
        var result = this.value.hashCode()
        return result
    }

    public override fun equals(other: kotlin.Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as Int64ValueInternal
        return this.value == other.value
    }

    public override fun toString(): String {
        return asString()
    }

    public fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val nextIndentString = " ".repeat(indent + 4)
        val builder = StringBuilder()
        builder.appendLine("Int64Value(")
        builder.appendLine("${nextIndentString}value=${this.value},")
        builder.append("${indentString})")
        return builder.toString()
    }

    public override fun copyInternal(): Int64ValueInternal {
        return copyInternal { }
    }

    @InternalRpcApi
    public fun copyInternal(body: Int64ValueInternal.() -> Unit): Int64ValueInternal {
        val copy = Int64ValueInternal()
        copy.value = this.value
        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    public object CODEC: ProtoMessageCodec<Int64Value, Int64ValueInternal>() {
        public override fun asInternal(value: Int64Value): Int64ValueInternal {
            return value.asInternal()
        }

        public override fun newInternal(): Int64ValueInternal {
            return Int64ValueInternal()
        }

        public override fun encodeWith(
            message: Int64ValueInternal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        public override fun decodeWith(
            message: Int64ValueInternal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            Int64ValueInternal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    public object MARSHALLER: ProtoGrpcMarshaller<Int64Value>(CODEC)

    @InternalRpcApi
    public object DESCRIPTOR: ProtoDescriptor<Int64Value> {
        public override val fullName: String = "google.protobuf.Int64Value"

        public override val codec: ProtoMessageCodec<Int64Value, *> get() = CODEC
    }

    @InternalRpcApi
    public companion object {
        public val DEFAULT: Int64Value by lazy { Int64ValueInternal() }
    }
}

@InternalRpcApi
public class UInt64ValueInternal: UInt64Value.Builder, InternalMessage(fieldsWithPresence = 0) {
    @InternalRpcApi
    public override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    public override val _unknownFields: Buffer = Buffer()

    internal val __valueDelegate: MsgFieldDelegate<ULong> = MsgFieldDelegate { 0uL }
    public override var value: ULong by __valueDelegate

    public override fun hashCode(): Int {
        var result = this.value.hashCode()
        return result
    }

    public override fun equals(other: kotlin.Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as UInt64ValueInternal
        return this.value == other.value
    }

    public override fun toString(): String {
        return asString()
    }

    public fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val nextIndentString = " ".repeat(indent + 4)
        val builder = StringBuilder()
        builder.appendLine("UInt64Value(")
        builder.appendLine("${nextIndentString}value=${this.value},")
        builder.append("${indentString})")
        return builder.toString()
    }

    public override fun copyInternal(): UInt64ValueInternal {
        return copyInternal { }
    }

    @InternalRpcApi
    public fun copyInternal(body: UInt64ValueInternal.() -> Unit): UInt64ValueInternal {
        val copy = UInt64ValueInternal()
        copy.value = this.value
        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    public object CODEC: ProtoMessageCodec<UInt64Value, UInt64ValueInternal>() {
        public override fun asInternal(value: UInt64Value): UInt64ValueInternal {
            return value.asInternal()
        }

        public override fun newInternal(): UInt64ValueInternal {
            return UInt64ValueInternal()
        }

        public override fun encodeWith(
            message: UInt64ValueInternal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        public override fun decodeWith(
            message: UInt64ValueInternal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            UInt64ValueInternal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    public object MARSHALLER: ProtoGrpcMarshaller<UInt64Value>(CODEC)

    @InternalRpcApi
    public object DESCRIPTOR: ProtoDescriptor<UInt64Value> {
        public override val fullName: String = "google.protobuf.UInt64Value"

        public override val codec: ProtoMessageCodec<UInt64Value, *> get() = CODEC
    }

    @InternalRpcApi
    public companion object {
        public val DEFAULT: UInt64Value by lazy { UInt64ValueInternal() }
    }
}

@InternalRpcApi
public class Int32ValueInternal: Int32Value.Builder, InternalMessage(fieldsWithPresence = 0) {
    @InternalRpcApi
    public override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    public override val _unknownFields: Buffer = Buffer()

    internal val __valueDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
    public override var value: Int by __valueDelegate

    public override fun hashCode(): Int {
        var result = this.value.hashCode()
        return result
    }

    public override fun equals(other: kotlin.Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as Int32ValueInternal
        return this.value == other.value
    }

    public override fun toString(): String {
        return asString()
    }

    public fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val nextIndentString = " ".repeat(indent + 4)
        val builder = StringBuilder()
        builder.appendLine("Int32Value(")
        builder.appendLine("${nextIndentString}value=${this.value},")
        builder.append("${indentString})")
        return builder.toString()
    }

    public override fun copyInternal(): Int32ValueInternal {
        return copyInternal { }
    }

    @InternalRpcApi
    public fun copyInternal(body: Int32ValueInternal.() -> Unit): Int32ValueInternal {
        val copy = Int32ValueInternal()
        copy.value = this.value
        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    public object CODEC: ProtoMessageCodec<Int32Value, Int32ValueInternal>() {
        public override fun asInternal(value: Int32Value): Int32ValueInternal {
            return value.asInternal()
        }

        public override fun newInternal(): Int32ValueInternal {
            return Int32ValueInternal()
        }

        public override fun encodeWith(
            message: Int32ValueInternal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        public override fun decodeWith(
            message: Int32ValueInternal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            Int32ValueInternal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    public object MARSHALLER: ProtoGrpcMarshaller<Int32Value>(CODEC)

    @InternalRpcApi
    public object DESCRIPTOR: ProtoDescriptor<Int32Value> {
        public override val fullName: String = "google.protobuf.Int32Value"

        public override val codec: ProtoMessageCodec<Int32Value, *> get() = CODEC
    }

    @InternalRpcApi
    public companion object {
        public val DEFAULT: Int32Value by lazy { Int32ValueInternal() }
    }
}

@InternalRpcApi
public class UInt32ValueInternal: UInt32Value.Builder, InternalMessage(fieldsWithPresence = 0) {
    @InternalRpcApi
    public override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    public override val _unknownFields: Buffer = Buffer()

    internal val __valueDelegate: MsgFieldDelegate<UInt> = MsgFieldDelegate { 0u }
    public override var value: UInt by __valueDelegate

    public override fun hashCode(): Int {
        var result = this.value.hashCode()
        return result
    }

    public override fun equals(other: kotlin.Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as UInt32ValueInternal
        return this.value == other.value
    }

    public override fun toString(): String {
        return asString()
    }

    public fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val nextIndentString = " ".repeat(indent + 4)
        val builder = StringBuilder()
        builder.appendLine("UInt32Value(")
        builder.appendLine("${nextIndentString}value=${this.value},")
        builder.append("${indentString})")
        return builder.toString()
    }

    public override fun copyInternal(): UInt32ValueInternal {
        return copyInternal { }
    }

    @InternalRpcApi
    public fun copyInternal(body: UInt32ValueInternal.() -> Unit): UInt32ValueInternal {
        val copy = UInt32ValueInternal()
        copy.value = this.value
        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    public object CODEC: ProtoMessageCodec<UInt32Value, UInt32ValueInternal>() {
        public override fun asInternal(value: UInt32Value): UInt32ValueInternal {
            return value.asInternal()
        }

        public override fun newInternal(): UInt32ValueInternal {
            return UInt32ValueInternal()
        }

        public override fun encodeWith(
            message: UInt32ValueInternal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        public override fun decodeWith(
            message: UInt32ValueInternal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            UInt32ValueInternal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    public object MARSHALLER: ProtoGrpcMarshaller<UInt32Value>(CODEC)

    @InternalRpcApi
    public object DESCRIPTOR: ProtoDescriptor<UInt32Value> {
        public override val fullName: String = "google.protobuf.UInt32Value"

        public override val codec: ProtoMessageCodec<UInt32Value, *> get() = CODEC
    }

    @InternalRpcApi
    public companion object {
        public val DEFAULT: UInt32Value by lazy { UInt32ValueInternal() }
    }
}

@InternalRpcApi
public class BoolValueInternal: BoolValue.Builder, InternalMessage(fieldsWithPresence = 0) {
    @InternalRpcApi
    public override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    public override val _unknownFields: Buffer = Buffer()

    internal val __valueDelegate: MsgFieldDelegate<Boolean> = MsgFieldDelegate { false }
    public override var value: Boolean by __valueDelegate

    public override fun hashCode(): Int {
        var result = this.value.hashCode()
        return result
    }

    public override fun equals(other: kotlin.Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as BoolValueInternal
        return this.value == other.value
    }

    public override fun toString(): String {
        return asString()
    }

    public fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val nextIndentString = " ".repeat(indent + 4)
        val builder = StringBuilder()
        builder.appendLine("BoolValue(")
        builder.appendLine("${nextIndentString}value=${this.value},")
        builder.append("${indentString})")
        return builder.toString()
    }

    public override fun copyInternal(): BoolValueInternal {
        return copyInternal { }
    }

    @InternalRpcApi
    public fun copyInternal(body: BoolValueInternal.() -> Unit): BoolValueInternal {
        val copy = BoolValueInternal()
        copy.value = this.value
        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    public object CODEC: ProtoMessageCodec<BoolValue, BoolValueInternal>() {
        public override fun asInternal(value: BoolValue): BoolValueInternal {
            return value.asInternal()
        }

        public override fun newInternal(): BoolValueInternal {
            return BoolValueInternal()
        }

        public override fun encodeWith(
            message: BoolValueInternal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        public override fun decodeWith(
            message: BoolValueInternal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            BoolValueInternal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    public object MARSHALLER: ProtoGrpcMarshaller<BoolValue>(CODEC)

    @InternalRpcApi
    public object DESCRIPTOR: ProtoDescriptor<BoolValue> {
        public override val fullName: String = "google.protobuf.BoolValue"

        public override val codec: ProtoMessageCodec<BoolValue, *> get() = CODEC
    }

    @InternalRpcApi
    public companion object {
        public val DEFAULT: BoolValue by lazy { BoolValueInternal() }
    }
}

@InternalRpcApi
public class StringValueInternal: StringValue.Builder, InternalMessage(fieldsWithPresence = 0) {
    @InternalRpcApi
    public override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    public override val _unknownFields: Buffer = Buffer()

    internal val __valueDelegate: MsgFieldDelegate<String> = MsgFieldDelegate { "" }
    public override var value: String by __valueDelegate

    public override fun hashCode(): Int {
        var result = this.value.hashCode()
        return result
    }

    public override fun equals(other: kotlin.Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as StringValueInternal
        return this.value == other.value
    }

    public override fun toString(): String {
        return asString()
    }

    public fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val nextIndentString = " ".repeat(indent + 4)
        val builder = StringBuilder()
        builder.appendLine("StringValue(")
        builder.appendLine("${nextIndentString}value=${this.value},")
        builder.append("${indentString})")
        return builder.toString()
    }

    public override fun copyInternal(): StringValueInternal {
        return copyInternal { }
    }

    @InternalRpcApi
    public fun copyInternal(body: StringValueInternal.() -> Unit): StringValueInternal {
        val copy = StringValueInternal()
        copy.value = this.value
        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    public object CODEC: ProtoMessageCodec<StringValue, StringValueInternal>() {
        public override fun asInternal(value: StringValue): StringValueInternal {
            return value.asInternal()
        }

        public override fun newInternal(): StringValueInternal {
            return StringValueInternal()
        }

        public override fun encodeWith(
            message: StringValueInternal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        public override fun decodeWith(
            message: StringValueInternal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            StringValueInternal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    public object MARSHALLER: ProtoGrpcMarshaller<StringValue>(CODEC)

    @InternalRpcApi
    public object DESCRIPTOR: ProtoDescriptor<StringValue> {
        public override val fullName: String = "google.protobuf.StringValue"

        public override val codec: ProtoMessageCodec<StringValue, *> get() = CODEC
    }

    @InternalRpcApi
    public companion object {
        public val DEFAULT: StringValue by lazy { StringValueInternal() }
    }
}

@InternalRpcApi
public class BytesValueInternal: BytesValue.Builder, InternalMessage(fieldsWithPresence = 0) {
    @InternalRpcApi
    public override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    public override val _unknownFields: Buffer = Buffer()

    internal val __valueDelegate: MsgFieldDelegate<ByteString> = MsgFieldDelegate { ByteString() }
    public override var value: ByteString by __valueDelegate

    public override fun hashCode(): Int {
        var result = this.value.hashCode()
        return result
    }

    public override fun equals(other: kotlin.Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as BytesValueInternal
        return this.value == other.value
    }

    public override fun toString(): String {
        return asString()
    }

    public fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val nextIndentString = " ".repeat(indent + 4)
        val builder = StringBuilder()
        builder.appendLine("BytesValue(")
        builder.appendLine("${nextIndentString}value=${this.value.protoToString()},")
        builder.append("${indentString})")
        return builder.toString()
    }

    public override fun copyInternal(): BytesValueInternal {
        return copyInternal { }
    }

    @InternalRpcApi
    public fun copyInternal(body: BytesValueInternal.() -> Unit): BytesValueInternal {
        val copy = BytesValueInternal()
        copy.value = this.value
        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    public object CODEC: ProtoMessageCodec<BytesValue, BytesValueInternal>() {
        public override fun asInternal(value: BytesValue): BytesValueInternal {
            return value.asInternal()
        }

        public override fun newInternal(): BytesValueInternal {
            return BytesValueInternal()
        }

        public override fun encodeWith(
            message: BytesValueInternal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        public override fun decodeWith(
            message: BytesValueInternal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            BytesValueInternal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    public object MARSHALLER: ProtoGrpcMarshaller<BytesValue>(CODEC)

    @InternalRpcApi
    public object DESCRIPTOR: ProtoDescriptor<BytesValue> {
        public override val fullName: String = "google.protobuf.BytesValue"

        public override val codec: ProtoMessageCodec<BytesValue, *> get() = CODEC
    }

    @InternalRpcApi
    public companion object {
        public val DEFAULT: BytesValue by lazy { BytesValueInternal() }
    }
}

private object DoubleValueInternalTags {
    const val VALUE: Int = (1 shl WireTag.TYPE_BITS) or WireType.FIXED64
}

private object FloatValueInternalTags {
    const val VALUE: Int = (1 shl WireTag.TYPE_BITS) or WireType.FIXED32
}

private object Int64ValueInternalTags {
    const val VALUE: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
}

private object UInt64ValueInternalTags {
    const val VALUE: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
}

private object Int32ValueInternalTags {
    const val VALUE: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
}

private object UInt32ValueInternalTags {
    const val VALUE: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
}

private object BoolValueInternalTags {
    const val VALUE: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
}

private object StringValueInternalTags {
    const val VALUE: Int = (1 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
}

private object BytesValueInternalTags {
    const val VALUE: Int = (1 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
}

@InternalRpcApi
public fun DoubleValueInternal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (this.value != 0.0) {
        encoder.writeDouble(fieldNr = 1, value = this.value)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
public fun DoubleValueInternal.Companion.decodeWith(
    msg: DoubleValueInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            DoubleValueInternalTags.VALUE -> {
                msg.value = decoder.readDouble()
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

private fun DoubleValueInternal.computeSize(): Int {
    var __result = 0
    if (this.value != 0.0) {
        __result += WireSize.tag(1, WireType.FIXED64) + WireSize.double(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
public fun DoubleValue.asInternal(): DoubleValueInternal {
    return this as? DoubleValueInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
public fun FloatValueInternal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (this.value != 0.0f) {
        encoder.writeFloat(fieldNr = 1, value = this.value)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
public fun FloatValueInternal.Companion.decodeWith(
    msg: FloatValueInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            FloatValueInternalTags.VALUE -> {
                msg.value = decoder.readFloat()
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

private fun FloatValueInternal.computeSize(): Int {
    var __result = 0
    if (this.value != 0.0f) {
        __result += WireSize.tag(1, WireType.FIXED32) + WireSize.float(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
public fun FloatValue.asInternal(): FloatValueInternal {
    return this as? FloatValueInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
public fun Int64ValueInternal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (this.value != 0L) {
        encoder.writeInt64(fieldNr = 1, value = this.value)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
public fun Int64ValueInternal.Companion.decodeWith(
    msg: Int64ValueInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            Int64ValueInternalTags.VALUE -> {
                msg.value = decoder.readInt64()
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

private fun Int64ValueInternal.computeSize(): Int {
    var __result = 0
    if (this.value != 0L) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int64(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
public fun Int64Value.asInternal(): Int64ValueInternal {
    return this as? Int64ValueInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
public fun UInt64ValueInternal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (this.value != 0uL) {
        encoder.writeUInt64(fieldNr = 1, value = this.value)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
public fun UInt64ValueInternal.Companion.decodeWith(
    msg: UInt64ValueInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            UInt64ValueInternalTags.VALUE -> {
                msg.value = decoder.readUInt64()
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

private fun UInt64ValueInternal.computeSize(): Int {
    var __result = 0
    if (this.value != 0uL) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.uInt64(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
public fun UInt64Value.asInternal(): UInt64ValueInternal {
    return this as? UInt64ValueInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
public fun Int32ValueInternal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (this.value != 0) {
        encoder.writeInt32(fieldNr = 1, value = this.value)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
public fun Int32ValueInternal.Companion.decodeWith(
    msg: Int32ValueInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            Int32ValueInternalTags.VALUE -> {
                msg.value = decoder.readInt32()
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

private fun Int32ValueInternal.computeSize(): Int {
    var __result = 0
    if (this.value != 0) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int32(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
public fun Int32Value.asInternal(): Int32ValueInternal {
    return this as? Int32ValueInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
public fun UInt32ValueInternal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (this.value != 0u) {
        encoder.writeUInt32(fieldNr = 1, value = this.value)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
public fun UInt32ValueInternal.Companion.decodeWith(
    msg: UInt32ValueInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            UInt32ValueInternalTags.VALUE -> {
                msg.value = decoder.readUInt32()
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

private fun UInt32ValueInternal.computeSize(): Int {
    var __result = 0
    if (this.value != 0u) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.uInt32(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
public fun UInt32Value.asInternal(): UInt32ValueInternal {
    return this as? UInt32ValueInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
public fun BoolValueInternal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (this.value) {
        encoder.writeBool(fieldNr = 1, value = this.value)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
public fun BoolValueInternal.Companion.decodeWith(
    msg: BoolValueInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            BoolValueInternalTags.VALUE -> {
                msg.value = decoder.readBool()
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

private fun BoolValueInternal.computeSize(): Int {
    var __result = 0
    if (this.value) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.bool(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
public fun BoolValue.asInternal(): BoolValueInternal {
    return this as? BoolValueInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
public fun StringValueInternal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (this.value.isNotEmpty()) {
        encoder.writeString(fieldNr = 1, value = this.value)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
public fun StringValueInternal.Companion.decodeWith(
    msg: StringValueInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            StringValueInternalTags.VALUE -> {
                msg.value = decoder.readString()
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

private fun StringValueInternal.computeSize(): Int {
    var __result = 0
    if (this.value.isNotEmpty()) {
        __result += WireSize.string(this.value).let { WireSize.tag(1, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
public fun StringValue.asInternal(): StringValueInternal {
    return this as? StringValueInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
public fun BytesValueInternal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (this.value.isNotEmpty()) {
        encoder.writeBytes(fieldNr = 1, value = this.value)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
public fun BytesValueInternal.Companion.decodeWith(
    msg: BytesValueInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            BytesValueInternalTags.VALUE -> {
                msg.value = decoder.readBytes()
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

private fun BytesValueInternal.computeSize(): Int {
    var __result = 0
    if (this.value.isNotEmpty()) {
        __result += WireSize.bytes(this.value).let { WireSize.tag(1, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
public fun BytesValue.asInternal(): BytesValueInternal {
    return this as? BytesValueInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}
