@file:OptIn(InternalProtobufApi::class)
@file:Suppress("unused")

package com.google.protobuf_test_messages.editions.proto3

import com.google.protobuf.kotlinx.BoolValue
import com.google.protobuf.kotlinx.BytesValue
import com.google.protobuf.kotlinx.DoubleValue
import com.google.protobuf.kotlinx.Duration
import com.google.protobuf.kotlinx.Empty
import com.google.protobuf.kotlinx.FieldMask
import com.google.protobuf.kotlinx.FloatValue
import com.google.protobuf.kotlinx.Int32Value
import com.google.protobuf.kotlinx.Int64Value
import com.google.protobuf.kotlinx.NullValue
import com.google.protobuf.kotlinx.StringValue
import com.google.protobuf.kotlinx.Struct
import com.google.protobuf.kotlinx.Timestamp
import com.google.protobuf.kotlinx.UInt32Value
import com.google.protobuf.kotlinx.UInt64Value
import com.google.protobuf.kotlinx.Value
import kotlinx.io.bytestring.ByteString
import kotlinx.protobuf.ProtoCodec
import kotlinx.protobuf.internal.GeneratedProtoDeclaration
import kotlinx.protobuf.internal.InternalForSubclassingProtobufApi
import kotlinx.protobuf.internal.InternalProtobufApi

/**
 * Returns the codec that encodes and decodes `TestAllTypesProto3` messages.
 */
val TestAllTypesProto3.Companion.codec: ProtoCodec<TestAllTypesProto3> get() = TestAllTypesProto3Internal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    optionalInt32 = ...
 * }
 * ```
 */
fun TestAllTypesProto3.copy(body: TestAllTypesProto3.Builder.() -> Unit = {}): TestAllTypesProto3 {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [TestAllTypesProto3] instance.
 */
val TestAllTypesProto3.presence: TestAllTypesProto3Presence get() = this.asInternal()._presence

/**
 * Returns the value of the `optionalNestedMessage` field if present, otherwise null.
 */
val TestAllTypesProto3.optionalNestedMessageOrNull: TestAllTypesProto3.NestedMessage? get() = if (this.presence.hasOptionalNestedMessage) this.optionalNestedMessage else null

/**
 * Returns the value of the `optionalForeignMessage` field if present, otherwise null.
 */
val TestAllTypesProto3.optionalForeignMessageOrNull: ForeignMessage? get() = if (this.presence.hasOptionalForeignMessage) this.optionalForeignMessage else null

/**
 * Returns the value of the `recursiveMessage` field if present, otherwise null.
 */
val TestAllTypesProto3.recursiveMessageOrNull: TestAllTypesProto3? get() = if (this.presence.hasRecursiveMessage) this.recursiveMessage else null

/**
 * Returns the value of the `oneofUint32` field if present, otherwise null.
 */
val TestAllTypesProto3.oneofUint32OrNull: UInt? get() = if (this.presence.hasOneofUint32) this.oneofUint32 else null

/**
 * Returns the value of the `oneofNestedMessage` field if present, otherwise null.
 */
val TestAllTypesProto3.oneofNestedMessageOrNull: TestAllTypesProto3.NestedMessage? get() = if (this.presence.hasOneofNestedMessage) this.oneofNestedMessage else null

/**
 * Returns the value of the `oneofString` field if present, otherwise null.
 */
val TestAllTypesProto3.oneofStringOrNull: String? get() = if (this.presence.hasOneofString) this.oneofString else null

/**
 * Returns the value of the `oneofBytes` field if present, otherwise null.
 */
val TestAllTypesProto3.oneofBytesOrNull: ByteString? get() = if (this.presence.hasOneofBytes) this.oneofBytes else null

/**
 * Returns the value of the `oneofBool` field if present, otherwise null.
 */
val TestAllTypesProto3.oneofBoolOrNull: Boolean? get() = if (this.presence.hasOneofBool) this.oneofBool else null

/**
 * Returns the value of the `oneofUint64` field if present, otherwise null.
 */
val TestAllTypesProto3.oneofUint64OrNull: ULong? get() = if (this.presence.hasOneofUint64) this.oneofUint64 else null

/**
 * Returns the value of the `oneofFloat` field if present, otherwise null.
 */
val TestAllTypesProto3.oneofFloatOrNull: Float? get() = if (this.presence.hasOneofFloat) this.oneofFloat else null

/**
 * Returns the value of the `oneofDouble` field if present, otherwise null.
 */
val TestAllTypesProto3.oneofDoubleOrNull: Double? get() = if (this.presence.hasOneofDouble) this.oneofDouble else null

/**
 * Returns the value of the `oneofEnum` field if present, otherwise null.
 */
val TestAllTypesProto3.oneofEnumOrNull: TestAllTypesProto3.NestedEnum? get() = if (this.presence.hasOneofEnum) this.oneofEnum else null

/**
 * Returns the value of the `oneofNullValue` field if present, otherwise null.
 */
val TestAllTypesProto3.oneofNullValueOrNull: NullValue? get() = if (this.presence.hasOneofNullValue) this.oneofNullValue else null

/**
 * Returns the value of the `optionalBoolWrapper` field if present, otherwise null.
 */
val TestAllTypesProto3.optionalBoolWrapperOrNull: BoolValue? get() = if (this.presence.hasOptionalBoolWrapper) this.optionalBoolWrapper else null

/**
 * Returns the value of the `optionalInt32Wrapper` field if present, otherwise null.
 */
val TestAllTypesProto3.optionalInt32WrapperOrNull: Int32Value? get() = if (this.presence.hasOptionalInt32Wrapper) this.optionalInt32Wrapper else null

/**
 * Returns the value of the `optionalInt64Wrapper` field if present, otherwise null.
 */
val TestAllTypesProto3.optionalInt64WrapperOrNull: Int64Value? get() = if (this.presence.hasOptionalInt64Wrapper) this.optionalInt64Wrapper else null

/**
 * Returns the value of the `optionalUint32Wrapper` field if present, otherwise null.
 */
val TestAllTypesProto3.optionalUint32WrapperOrNull: UInt32Value? get() = if (this.presence.hasOptionalUint32Wrapper) this.optionalUint32Wrapper else null

/**
 * Returns the value of the `optionalUint64Wrapper` field if present, otherwise null.
 */
val TestAllTypesProto3.optionalUint64WrapperOrNull: UInt64Value? get() = if (this.presence.hasOptionalUint64Wrapper) this.optionalUint64Wrapper else null

/**
 * Returns the value of the `optionalFloatWrapper` field if present, otherwise null.
 */
val TestAllTypesProto3.optionalFloatWrapperOrNull: FloatValue? get() = if (this.presence.hasOptionalFloatWrapper) this.optionalFloatWrapper else null

/**
 * Returns the value of the `optionalDoubleWrapper` field if present, otherwise null.
 */
val TestAllTypesProto3.optionalDoubleWrapperOrNull: DoubleValue? get() = if (this.presence.hasOptionalDoubleWrapper) this.optionalDoubleWrapper else null

/**
 * Returns the value of the `optionalStringWrapper` field if present, otherwise null.
 */
val TestAllTypesProto3.optionalStringWrapperOrNull: StringValue? get() = if (this.presence.hasOptionalStringWrapper) this.optionalStringWrapper else null

/**
 * Returns the value of the `optionalBytesWrapper` field if present, otherwise null.
 */
val TestAllTypesProto3.optionalBytesWrapperOrNull: BytesValue? get() = if (this.presence.hasOptionalBytesWrapper) this.optionalBytesWrapper else null

/**
 * Returns the value of the `optionalDuration` field if present, otherwise null.
 */
val TestAllTypesProto3.optionalDurationOrNull: Duration? get() = if (this.presence.hasOptionalDuration) this.optionalDuration else null

/**
 * Returns the value of the `optionalTimestamp` field if present, otherwise null.
 */
val TestAllTypesProto3.optionalTimestampOrNull: Timestamp? get() = if (this.presence.hasOptionalTimestamp) this.optionalTimestamp else null

/**
 * Returns the value of the `optionalFieldMask` field if present, otherwise null.
 */
val TestAllTypesProto3.optionalFieldMaskOrNull: FieldMask? get() = if (this.presence.hasOptionalFieldMask) this.optionalFieldMask else null

/**
 * Returns the value of the `optionalStruct` field if present, otherwise null.
 */
val TestAllTypesProto3.optionalStructOrNull: Struct? get() = if (this.presence.hasOptionalStruct) this.optionalStruct else null

/**
 * Returns the value of the `optionalAny` field if present, otherwise null.
 */
val TestAllTypesProto3.optionalAnyOrNull: com.google.protobuf.kotlinx.Any? get() = if (this.presence.hasOptionalAny) this.optionalAny else null

/**
 * Returns the value of the `optionalValue` field if present, otherwise null.
 */
val TestAllTypesProto3.optionalValueOrNull: Value? get() = if (this.presence.hasOptionalValue) this.optionalValue else null

/**
 * Returns the value of the `optionalEmpty` field if present, otherwise null.
 */
val TestAllTypesProto3.optionalEmptyOrNull: Empty? get() = if (this.presence.hasOptionalEmpty) this.optionalEmpty else null

/**
 * The active case of the `oneof_field` oneof, or [TestAllTypesProto3OneofFieldCase.NOT_SET].
 */
val TestAllTypesProto3.oneofField: TestAllTypesProto3OneofFieldCase get() = this.asInternal()._oneofFieldCase

/**
 * Exhaustive, typed dispatch on the active case of the `oneof_field` oneof.
 */
@GeneratedProtoDeclaration
inline fun <R> TestAllTypesProto3.whenOneofField(
    oneofUint32: (UInt) -> R,
    oneofNestedMessage: (TestAllTypesProto3.NestedMessage) -> R,
    oneofString: (String) -> R,
    oneofBytes: (ByteString) -> R,
    oneofBool: (Boolean) -> R,
    oneofUint64: (ULong) -> R,
    oneofFloat: (Float) -> R,
    oneofDouble: (Double) -> R,
    oneofEnum: (TestAllTypesProto3.NestedEnum) -> R,
    oneofNullValue: (NullValue) -> R,
    notSet: () -> R,
): R {
    return when (this.oneofField) {
        TestAllTypesProto3OneofFieldCase.ONEOF_UINT32 -> oneofUint32(this.oneofUint32)
        TestAllTypesProto3OneofFieldCase.ONEOF_NESTED_MESSAGE -> oneofNestedMessage(this.oneofNestedMessage)
        TestAllTypesProto3OneofFieldCase.ONEOF_STRING -> oneofString(this.oneofString)
        TestAllTypesProto3OneofFieldCase.ONEOF_BYTES -> oneofBytes(this.oneofBytes)
        TestAllTypesProto3OneofFieldCase.ONEOF_BOOL -> oneofBool(this.oneofBool)
        TestAllTypesProto3OneofFieldCase.ONEOF_UINT64 -> oneofUint64(this.oneofUint64)
        TestAllTypesProto3OneofFieldCase.ONEOF_FLOAT -> oneofFloat(this.oneofFloat)
        TestAllTypesProto3OneofFieldCase.ONEOF_DOUBLE -> oneofDouble(this.oneofDouble)
        TestAllTypesProto3OneofFieldCase.ONEOF_ENUM -> oneofEnum(this.oneofEnum)
        TestAllTypesProto3OneofFieldCase.ONEOF_NULL_VALUE -> oneofNullValue(this.oneofNullValue)
        TestAllTypesProto3OneofFieldCase.NOT_SET -> notSet()
    }
}

/**
 * Returns the codec that encodes and decodes `ForeignMessage` messages.
 */
val ForeignMessage.Companion.codec: ProtoCodec<ForeignMessage> get() = ForeignMessageInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    c = ...
 * }
 * ```
 */
fun ForeignMessage.copy(body: ForeignMessage.Builder.() -> Unit = {}): ForeignMessage {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the codec that encodes and decodes `NullHypothesisProto3` messages.
 */
val NullHypothesisProto3.Companion.codec: ProtoCodec<NullHypothesisProto3> get() = NullHypothesisProto3Internal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy()
 * ```
 */
fun NullHypothesisProto3.copy(
    body: NullHypothesisProto3.Builder.() -> Unit = {},
): NullHypothesisProto3 {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the codec that encodes and decodes `EnumOnlyProto3` messages.
 */
val EnumOnlyProto3.Companion.codec: ProtoCodec<EnumOnlyProto3> get() = EnumOnlyProto3Internal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy()
 * ```
 */
fun EnumOnlyProto3.copy(body: EnumOnlyProto3.Builder.() -> Unit = {}): EnumOnlyProto3 {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the codec that encodes and decodes `NestedMessage` messages.
 */
val TestAllTypesProto3.NestedMessage.Companion.codec: ProtoCodec<TestAllTypesProto3.NestedMessage> get() = TestAllTypesProto3Internal.NestedMessageInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    a = ...
 * }
 * ```
 */
fun TestAllTypesProto3.NestedMessage.copy(
    body: TestAllTypesProto3.NestedMessage.Builder.() -> Unit = {},
): TestAllTypesProto3.NestedMessage {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [TestAllTypesProto3.NestedMessage] instance.
 */
val TestAllTypesProto3.NestedMessage.presence: TestAllTypesProto3Presence.NestedMessage get() = this.asInternal()._presence

/**
 * Returns the value of the `corecursive` field if present, otherwise null.
 */
val TestAllTypesProto3.NestedMessage.corecursiveOrNull: TestAllTypesProto3? get() = if (this.presence.hasCorecursive) this.corecursive else null

/**
 * Interface providing field-presence information for [TestAllTypesProto3] messages.
 * Retrieve it via the [TestAllTypesProto3.presence] extension property.
 */
@SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
interface TestAllTypesProto3Presence {
    val hasOptionalNestedMessage: Boolean

    val hasOptionalForeignMessage: Boolean

    val hasRecursiveMessage: Boolean

    val hasOneofUint32: Boolean

    val hasOneofNestedMessage: Boolean

    val hasOneofString: Boolean

    val hasOneofBytes: Boolean

    val hasOneofBool: Boolean

    val hasOneofUint64: Boolean

    val hasOneofFloat: Boolean

    val hasOneofDouble: Boolean

    val hasOneofEnum: Boolean

    val hasOneofNullValue: Boolean

    val hasOptionalBoolWrapper: Boolean

    val hasOptionalInt32Wrapper: Boolean

    val hasOptionalInt64Wrapper: Boolean

    val hasOptionalUint32Wrapper: Boolean

    val hasOptionalUint64Wrapper: Boolean

    val hasOptionalFloatWrapper: Boolean

    val hasOptionalDoubleWrapper: Boolean

    val hasOptionalStringWrapper: Boolean

    val hasOptionalBytesWrapper: Boolean

    val hasOptionalDuration: Boolean

    val hasOptionalTimestamp: Boolean

    val hasOptionalFieldMask: Boolean

    val hasOptionalStruct: Boolean

    val hasOptionalAny: Boolean

    val hasOptionalValue: Boolean

    val hasOptionalEmpty: Boolean

    /**
     * Interface providing field-presence information for [TestAllTypesProto3.NestedMessage] messages.
     * Retrieve it via the [TestAllTypesProto3.NestedMessage.presence] extension property.
     */
    @SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
    interface NestedMessage {
        val hasCorecursive: Boolean
    }
}

/**
 * Cases of the `oneof_field` oneof of [TestAllTypesProto3].
 * Retrieve the active case via the [TestAllTypesProto3.oneofField] extension property.
 */
@GeneratedProtoDeclaration
enum class TestAllTypesProto3OneofFieldCase {
    ONEOF_UINT32,
    ONEOF_NESTED_MESSAGE,
    ONEOF_STRING,
    ONEOF_BYTES,
    ONEOF_BOOL,
    ONEOF_UINT64,
    ONEOF_FLOAT,
    ONEOF_DOUBLE,
    ONEOF_ENUM,
    ONEOF_NULL_VALUE,
    NOT_SET,
}
