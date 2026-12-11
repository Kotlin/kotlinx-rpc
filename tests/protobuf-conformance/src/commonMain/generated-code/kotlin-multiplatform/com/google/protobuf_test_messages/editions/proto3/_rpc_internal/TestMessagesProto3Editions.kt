@file:OptIn(ExperimentalRpcApi::class, InternalRpcApi::class)
@file:Suppress("PropertyName", "CanBeVal", "ConstPropertyName", "LocalVariableName", "DuplicatedCode")

package com.google.protobuf_test_messages.editions.proto3

import com.google.protobuf.kotlinx.AnyInternal
import com.google.protobuf.kotlinx.BoolValue
import com.google.protobuf.kotlinx.BoolValueInternal
import com.google.protobuf.kotlinx.BytesValue
import com.google.protobuf.kotlinx.BytesValueInternal
import com.google.protobuf.kotlinx.DoubleValue
import com.google.protobuf.kotlinx.DoubleValueInternal
import com.google.protobuf.kotlinx.Duration
import com.google.protobuf.kotlinx.DurationInternal
import com.google.protobuf.kotlinx.Empty
import com.google.protobuf.kotlinx.EmptyInternal
import com.google.protobuf.kotlinx.FieldMask
import com.google.protobuf.kotlinx.FieldMaskInternal
import com.google.protobuf.kotlinx.FloatValue
import com.google.protobuf.kotlinx.FloatValueInternal
import com.google.protobuf.kotlinx.Int32Value
import com.google.protobuf.kotlinx.Int32ValueInternal
import com.google.protobuf.kotlinx.Int64Value
import com.google.protobuf.kotlinx.Int64ValueInternal
import com.google.protobuf.kotlinx.ListValue
import com.google.protobuf.kotlinx.ListValueInternal
import com.google.protobuf.kotlinx.NullValue
import com.google.protobuf.kotlinx.StringValue
import com.google.protobuf.kotlinx.StringValueInternal
import com.google.protobuf.kotlinx.Struct
import com.google.protobuf.kotlinx.StructInternal
import com.google.protobuf.kotlinx.Timestamp
import com.google.protobuf.kotlinx.TimestampInternal
import com.google.protobuf.kotlinx.UInt32Value
import com.google.protobuf.kotlinx.UInt32ValueInternal
import com.google.protobuf.kotlinx.UInt64Value
import com.google.protobuf.kotlinx.UInt64ValueInternal
import com.google.protobuf.kotlinx.Value
import com.google.protobuf.kotlinx.ValueInternal
import com.google.protobuf.kotlinx.asInternal
import com.google.protobuf.kotlinx.copy
import com.google.protobuf.kotlinx.decodeWith
import com.google.protobuf.kotlinx.encodeWith
import com.google.protobuf.kotlinx.fromNumber
import kotlin.reflect.cast
import kotlinx.io.Buffer
import kotlinx.io.bytestring.ByteString
import kotlinx.io.bytestring.isNotEmpty
import kotlinx.protobuf.ProtoConfig
import kotlinx.protobuf.ProtobufDecodingException
import kotlinx.protobuf.internal.BooleanArrayList
import kotlinx.protobuf.internal.DoubleArrayList
import kotlinx.protobuf.internal.FloatArrayList
import kotlinx.protobuf.internal.GeneratedProtoOneOfs
import kotlinx.protobuf.internal.IntArrayList
import kotlinx.protobuf.internal.InternalMessage
import kotlinx.protobuf.internal.InternalPresenceObject
import kotlinx.protobuf.internal.LongArrayList
import kotlinx.protobuf.internal.MsgFieldDelegate
import kotlinx.protobuf.internal.ProtoDescriptor
import kotlinx.protobuf.internal.ProtoGrpcMarshaller
import kotlinx.protobuf.internal.ProtoMessageCodec
import kotlinx.protobuf.internal.UIntArrayList
import kotlinx.protobuf.internal.ULongArrayList
import kotlinx.protobuf.internal.WireDecoder
import kotlinx.protobuf.internal.WireEncoder
import kotlinx.protobuf.internal.WireSize
import kotlinx.protobuf.internal.WireTag
import kotlinx.protobuf.internal.WireType
import kotlinx.protobuf.internal.mapToIntArrayList
import kotlinx.protobuf.internal.protoToString
import kotlinx.rpc.internal.utils.ExperimentalRpcApi
import kotlinx.rpc.internal.utils.InternalRpcApi

@InternalRpcApi
@GeneratedProtoOneOfs(names = ["oneofField"])
class TestAllTypesProto3Internal: TestAllTypesProto3.Builder, InternalMessage(fieldsWithPresence = 29) {
    @InternalRpcApi
    internal object PresenceIndices {
        const val optionalNestedMessage: Int = 0
        const val optionalForeignMessage: Int = 1
        const val recursiveMessage: Int = 2
        const val oneofUint32: Int = 3
        const val oneofNestedMessage: Int = 4
        const val oneofString: Int = 5
        const val oneofBytes: Int = 6
        const val oneofBool: Int = 7
        const val oneofUint64: Int = 8
        const val oneofFloat: Int = 9
        const val oneofDouble: Int = 10
        const val oneofEnum: Int = 11
        const val oneofNullValue: Int = 12
        const val optionalBoolWrapper: Int = 13
        const val optionalInt32Wrapper: Int = 14
        const val optionalInt64Wrapper: Int = 15
        const val optionalUint32Wrapper: Int = 16
        const val optionalUint64Wrapper: Int = 17
        const val optionalFloatWrapper: Int = 18
        const val optionalDoubleWrapper: Int = 19
        const val optionalStringWrapper: Int = 20
        const val optionalBytesWrapper: Int = 21
        const val optionalDuration: Int = 22
        const val optionalTimestamp: Int = 23
        const val optionalFieldMask: Int = 24
        const val optionalStruct: Int = 25
        const val optionalAny: Int = 26
        const val optionalValue: Int = 27
        const val optionalEmpty: Int = 28
    }

    @InternalRpcApi
    override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    override val _unknownFields: Buffer = Buffer()

    private var _oneofFieldRef: Any? = null
    private var _oneofFieldNum: Long = 0L

    @InternalRpcApi
    val _oneofFieldCase: TestAllTypesProto3OneofFieldCase get() = when {
        presenceMask[PresenceIndices.oneofUint32] -> TestAllTypesProto3OneofFieldCase.ONEOF_UINT32
        presenceMask[PresenceIndices.oneofNestedMessage] -> TestAllTypesProto3OneofFieldCase.ONEOF_NESTED_MESSAGE
        presenceMask[PresenceIndices.oneofString] -> TestAllTypesProto3OneofFieldCase.ONEOF_STRING
        presenceMask[PresenceIndices.oneofBytes] -> TestAllTypesProto3OneofFieldCase.ONEOF_BYTES
        presenceMask[PresenceIndices.oneofBool] -> TestAllTypesProto3OneofFieldCase.ONEOF_BOOL
        presenceMask[PresenceIndices.oneofUint64] -> TestAllTypesProto3OneofFieldCase.ONEOF_UINT64
        presenceMask[PresenceIndices.oneofFloat] -> TestAllTypesProto3OneofFieldCase.ONEOF_FLOAT
        presenceMask[PresenceIndices.oneofDouble] -> TestAllTypesProto3OneofFieldCase.ONEOF_DOUBLE
        presenceMask[PresenceIndices.oneofEnum] -> TestAllTypesProto3OneofFieldCase.ONEOF_ENUM
        presenceMask[PresenceIndices.oneofNullValue] -> TestAllTypesProto3OneofFieldCase.ONEOF_NULL_VALUE
        else -> TestAllTypesProto3OneofFieldCase.NOT_SET
    }

    override fun clearOneofField() {
        presenceMask.clearRange(PresenceIndices.oneofUint32, PresenceIndices.oneofNullValue)
        _oneofFieldRef = null
        _oneofFieldNum = 0L
    }

    internal val __optionalInt32Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
    override var optionalInt32: Int by __optionalInt32Delegate
    internal val __optionalInt64Delegate: MsgFieldDelegate<Long> = MsgFieldDelegate { 0L }
    override var optionalInt64: Long by __optionalInt64Delegate
    internal val __optionalUint32Delegate: MsgFieldDelegate<UInt> = MsgFieldDelegate { 0u }
    override var optionalUint32: UInt by __optionalUint32Delegate
    internal val __optionalUint64Delegate: MsgFieldDelegate<ULong> = MsgFieldDelegate { 0uL }
    override var optionalUint64: ULong by __optionalUint64Delegate
    internal val __optionalSint32Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
    override var optionalSint32: Int by __optionalSint32Delegate
    internal val __optionalSint64Delegate: MsgFieldDelegate<Long> = MsgFieldDelegate { 0L }
    override var optionalSint64: Long by __optionalSint64Delegate
    internal val __optionalFixed32Delegate: MsgFieldDelegate<UInt> = MsgFieldDelegate { 0u }
    override var optionalFixed32: UInt by __optionalFixed32Delegate
    internal val __optionalFixed64Delegate: MsgFieldDelegate<ULong> = MsgFieldDelegate { 0uL }
    override var optionalFixed64: ULong by __optionalFixed64Delegate
    internal val __optionalSfixed32Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
    override var optionalSfixed32: Int by __optionalSfixed32Delegate
    internal val __optionalSfixed64Delegate: MsgFieldDelegate<Long> = MsgFieldDelegate { 0L }
    override var optionalSfixed64: Long by __optionalSfixed64Delegate
    internal val __optionalFloatDelegate: MsgFieldDelegate<Float> = MsgFieldDelegate { 0.0f }
    override var optionalFloat: Float by __optionalFloatDelegate
    internal val __optionalDoubleDelegate: MsgFieldDelegate<Double> = MsgFieldDelegate { 0.0 }
    override var optionalDouble: Double by __optionalDoubleDelegate
    internal val __optionalBoolDelegate: MsgFieldDelegate<Boolean> = MsgFieldDelegate { false }
    override var optionalBool: Boolean by __optionalBoolDelegate
    internal val __optionalStringDelegate: MsgFieldDelegate<String> = MsgFieldDelegate { "" }
    override var optionalString: String by __optionalStringDelegate
    internal val __optionalBytesDelegate: MsgFieldDelegate<ByteString> = MsgFieldDelegate { ByteString() }
    override var optionalBytes: ByteString by __optionalBytesDelegate
    internal val __optionalNestedMessageDelegate: MsgFieldDelegate<TestAllTypesProto3.NestedMessage> = MsgFieldDelegate(PresenceIndices.optionalNestedMessage) { NestedMessageInternal.DEFAULT }
    override var optionalNestedMessage: TestAllTypesProto3.NestedMessage by __optionalNestedMessageDelegate
    override fun clearOptionalNestedMessage() {
        __optionalNestedMessageDelegate.clearField(this)
    }

    internal val __optionalForeignMessageDelegate: MsgFieldDelegate<ForeignMessage> = MsgFieldDelegate(PresenceIndices.optionalForeignMessage) { ForeignMessageInternal.DEFAULT }
    override var optionalForeignMessage: ForeignMessage by __optionalForeignMessageDelegate
    override fun clearOptionalForeignMessage() {
        __optionalForeignMessageDelegate.clearField(this)
    }

    internal val __optionalNestedEnumDelegate: MsgFieldDelegate<TestAllTypesProto3.NestedEnum> = MsgFieldDelegate { TestAllTypesProto3.NestedEnum.FOO }
    override var optionalNestedEnum: TestAllTypesProto3.NestedEnum by __optionalNestedEnumDelegate
    internal val __optionalForeignEnumDelegate: MsgFieldDelegate<ForeignEnum> = MsgFieldDelegate { ForeignEnum.FOREIGN_FOO }
    override var optionalForeignEnum: ForeignEnum by __optionalForeignEnumDelegate
    internal val __optionalAliasedEnumDelegate: MsgFieldDelegate<TestAllTypesProto3.AliasedEnum> = MsgFieldDelegate { TestAllTypesProto3.AliasedEnum.ALIAS_FOO }
    override var optionalAliasedEnum: TestAllTypesProto3.AliasedEnum by __optionalAliasedEnumDelegate
    internal val __optionalStringPieceDelegate: MsgFieldDelegate<String> = MsgFieldDelegate { "" }
    override var optionalStringPiece: String by __optionalStringPieceDelegate
    internal val __optionalCordDelegate: MsgFieldDelegate<String> = MsgFieldDelegate { "" }
    override var optionalCord: String by __optionalCordDelegate
    internal val __recursiveMessageDelegate: MsgFieldDelegate<TestAllTypesProto3> = MsgFieldDelegate(PresenceIndices.recursiveMessage) { DEFAULT }
    override var recursiveMessage: TestAllTypesProto3 by __recursiveMessageDelegate
    override fun clearRecursiveMessage() {
        __recursiveMessageDelegate.clearField(this)
    }

    internal val __repeatedInt32Delegate: MsgFieldDelegate<List<Int>> = MsgFieldDelegate { emptyList() }
    override var repeatedInt32: List<Int>
        get() = __repeatedInt32Delegate.getOrNull(this) ?: emptyList()
        set(value) { __repeatedInt32Delegate.set(this, IntArrayList.copyOf(value)) }

    internal var __repeatedInt32PackedSize: Int = -1
    internal val __repeatedInt64Delegate: MsgFieldDelegate<List<Long>> = MsgFieldDelegate { emptyList() }
    override var repeatedInt64: List<Long>
        get() = __repeatedInt64Delegate.getOrNull(this) ?: emptyList()
        set(value) { __repeatedInt64Delegate.set(this, LongArrayList.copyOf(value)) }

    internal var __repeatedInt64PackedSize: Int = -1
    internal val __repeatedUint32Delegate: MsgFieldDelegate<List<UInt>> = MsgFieldDelegate { emptyList() }
    override var repeatedUint32: List<UInt>
        get() = __repeatedUint32Delegate.getOrNull(this) ?: emptyList()
        set(value) { __repeatedUint32Delegate.set(this, UIntArrayList.copyOf(value)) }

    internal var __repeatedUint32PackedSize: Int = -1
    internal val __repeatedUint64Delegate: MsgFieldDelegate<List<ULong>> = MsgFieldDelegate { emptyList() }
    override var repeatedUint64: List<ULong>
        get() = __repeatedUint64Delegate.getOrNull(this) ?: emptyList()
        set(value) { __repeatedUint64Delegate.set(this, ULongArrayList.copyOf(value)) }

    internal var __repeatedUint64PackedSize: Int = -1
    internal val __repeatedSint32Delegate: MsgFieldDelegate<List<Int>> = MsgFieldDelegate { emptyList() }
    override var repeatedSint32: List<Int>
        get() = __repeatedSint32Delegate.getOrNull(this) ?: emptyList()
        set(value) { __repeatedSint32Delegate.set(this, IntArrayList.copyOf(value)) }

    internal var __repeatedSint32PackedSize: Int = -1
    internal val __repeatedSint64Delegate: MsgFieldDelegate<List<Long>> = MsgFieldDelegate { emptyList() }
    override var repeatedSint64: List<Long>
        get() = __repeatedSint64Delegate.getOrNull(this) ?: emptyList()
        set(value) { __repeatedSint64Delegate.set(this, LongArrayList.copyOf(value)) }

    internal var __repeatedSint64PackedSize: Int = -1
    internal val __repeatedFixed32Delegate: MsgFieldDelegate<List<UInt>> = MsgFieldDelegate { emptyList() }
    override var repeatedFixed32: List<UInt>
        get() = __repeatedFixed32Delegate.getOrNull(this) ?: emptyList()
        set(value) { __repeatedFixed32Delegate.set(this, UIntArrayList.copyOf(value)) }

    internal val __repeatedFixed64Delegate: MsgFieldDelegate<List<ULong>> = MsgFieldDelegate { emptyList() }
    override var repeatedFixed64: List<ULong>
        get() = __repeatedFixed64Delegate.getOrNull(this) ?: emptyList()
        set(value) { __repeatedFixed64Delegate.set(this, ULongArrayList.copyOf(value)) }

    internal val __repeatedSfixed32Delegate: MsgFieldDelegate<List<Int>> = MsgFieldDelegate { emptyList() }
    override var repeatedSfixed32: List<Int>
        get() = __repeatedSfixed32Delegate.getOrNull(this) ?: emptyList()
        set(value) { __repeatedSfixed32Delegate.set(this, IntArrayList.copyOf(value)) }

    internal val __repeatedSfixed64Delegate: MsgFieldDelegate<List<Long>> = MsgFieldDelegate { emptyList() }
    override var repeatedSfixed64: List<Long>
        get() = __repeatedSfixed64Delegate.getOrNull(this) ?: emptyList()
        set(value) { __repeatedSfixed64Delegate.set(this, LongArrayList.copyOf(value)) }

    internal val __repeatedFloatDelegate: MsgFieldDelegate<List<Float>> = MsgFieldDelegate { emptyList() }
    override var repeatedFloat: List<Float>
        get() = __repeatedFloatDelegate.getOrNull(this) ?: emptyList()
        set(value) { __repeatedFloatDelegate.set(this, FloatArrayList.copyOf(value)) }

    internal val __repeatedDoubleDelegate: MsgFieldDelegate<List<Double>> = MsgFieldDelegate { emptyList() }
    override var repeatedDouble: List<Double>
        get() = __repeatedDoubleDelegate.getOrNull(this) ?: emptyList()
        set(value) { __repeatedDoubleDelegate.set(this, DoubleArrayList.copyOf(value)) }

    internal val __repeatedBoolDelegate: MsgFieldDelegate<List<Boolean>> = MsgFieldDelegate { emptyList() }
    override var repeatedBool: List<Boolean>
        get() = __repeatedBoolDelegate.getOrNull(this) ?: emptyList()
        set(value) { __repeatedBoolDelegate.set(this, BooleanArrayList.copyOf(value)) }

    internal val __repeatedStringDelegate: MsgFieldDelegate<List<String>> = MsgFieldDelegate { emptyList() }
    override var repeatedString: List<String> by __repeatedStringDelegate
    internal val __repeatedBytesDelegate: MsgFieldDelegate<List<ByteString>> = MsgFieldDelegate { emptyList() }
    override var repeatedBytes: List<ByteString> by __repeatedBytesDelegate
    internal val __repeatedNestedMessageDelegate: MsgFieldDelegate<List<TestAllTypesProto3.NestedMessage>> = MsgFieldDelegate { emptyList() }
    override var repeatedNestedMessage: List<TestAllTypesProto3.NestedMessage> by __repeatedNestedMessageDelegate
    internal val __repeatedForeignMessageDelegate: MsgFieldDelegate<List<ForeignMessage>> = MsgFieldDelegate { emptyList() }
    override var repeatedForeignMessage: List<ForeignMessage> by __repeatedForeignMessageDelegate
    internal val __repeatedNestedEnumDelegate: MsgFieldDelegate<List<TestAllTypesProto3.NestedEnum>> = MsgFieldDelegate { emptyList() }
    override var repeatedNestedEnum: List<TestAllTypesProto3.NestedEnum> by __repeatedNestedEnumDelegate
    internal var __repeatedNestedEnumPackedSize: Int = -1
    internal val __repeatedForeignEnumDelegate: MsgFieldDelegate<List<ForeignEnum>> = MsgFieldDelegate { emptyList() }
    override var repeatedForeignEnum: List<ForeignEnum> by __repeatedForeignEnumDelegate
    internal var __repeatedForeignEnumPackedSize: Int = -1
    internal val __repeatedStringPieceDelegate: MsgFieldDelegate<List<String>> = MsgFieldDelegate { emptyList() }
    override var repeatedStringPiece: List<String> by __repeatedStringPieceDelegate
    internal val __repeatedCordDelegate: MsgFieldDelegate<List<String>> = MsgFieldDelegate { emptyList() }
    override var repeatedCord: List<String> by __repeatedCordDelegate
    internal val __packedInt32Delegate: MsgFieldDelegate<List<Int>> = MsgFieldDelegate { emptyList() }
    override var packedInt32: List<Int>
        get() = __packedInt32Delegate.getOrNull(this) ?: emptyList()
        set(value) { __packedInt32Delegate.set(this, IntArrayList.copyOf(value)) }

    internal var __packedInt32PackedSize: Int = -1
    internal val __packedInt64Delegate: MsgFieldDelegate<List<Long>> = MsgFieldDelegate { emptyList() }
    override var packedInt64: List<Long>
        get() = __packedInt64Delegate.getOrNull(this) ?: emptyList()
        set(value) { __packedInt64Delegate.set(this, LongArrayList.copyOf(value)) }

    internal var __packedInt64PackedSize: Int = -1
    internal val __packedUint32Delegate: MsgFieldDelegate<List<UInt>> = MsgFieldDelegate { emptyList() }
    override var packedUint32: List<UInt>
        get() = __packedUint32Delegate.getOrNull(this) ?: emptyList()
        set(value) { __packedUint32Delegate.set(this, UIntArrayList.copyOf(value)) }

    internal var __packedUint32PackedSize: Int = -1
    internal val __packedUint64Delegate: MsgFieldDelegate<List<ULong>> = MsgFieldDelegate { emptyList() }
    override var packedUint64: List<ULong>
        get() = __packedUint64Delegate.getOrNull(this) ?: emptyList()
        set(value) { __packedUint64Delegate.set(this, ULongArrayList.copyOf(value)) }

    internal var __packedUint64PackedSize: Int = -1
    internal val __packedSint32Delegate: MsgFieldDelegate<List<Int>> = MsgFieldDelegate { emptyList() }
    override var packedSint32: List<Int>
        get() = __packedSint32Delegate.getOrNull(this) ?: emptyList()
        set(value) { __packedSint32Delegate.set(this, IntArrayList.copyOf(value)) }

    internal var __packedSint32PackedSize: Int = -1
    internal val __packedSint64Delegate: MsgFieldDelegate<List<Long>> = MsgFieldDelegate { emptyList() }
    override var packedSint64: List<Long>
        get() = __packedSint64Delegate.getOrNull(this) ?: emptyList()
        set(value) { __packedSint64Delegate.set(this, LongArrayList.copyOf(value)) }

    internal var __packedSint64PackedSize: Int = -1
    internal val __packedFixed32Delegate: MsgFieldDelegate<List<UInt>> = MsgFieldDelegate { emptyList() }
    override var packedFixed32: List<UInt>
        get() = __packedFixed32Delegate.getOrNull(this) ?: emptyList()
        set(value) { __packedFixed32Delegate.set(this, UIntArrayList.copyOf(value)) }

    internal val __packedFixed64Delegate: MsgFieldDelegate<List<ULong>> = MsgFieldDelegate { emptyList() }
    override var packedFixed64: List<ULong>
        get() = __packedFixed64Delegate.getOrNull(this) ?: emptyList()
        set(value) { __packedFixed64Delegate.set(this, ULongArrayList.copyOf(value)) }

    internal val __packedSfixed32Delegate: MsgFieldDelegate<List<Int>> = MsgFieldDelegate { emptyList() }
    override var packedSfixed32: List<Int>
        get() = __packedSfixed32Delegate.getOrNull(this) ?: emptyList()
        set(value) { __packedSfixed32Delegate.set(this, IntArrayList.copyOf(value)) }

    internal val __packedSfixed64Delegate: MsgFieldDelegate<List<Long>> = MsgFieldDelegate { emptyList() }
    override var packedSfixed64: List<Long>
        get() = __packedSfixed64Delegate.getOrNull(this) ?: emptyList()
        set(value) { __packedSfixed64Delegate.set(this, LongArrayList.copyOf(value)) }

    internal val __packedFloatDelegate: MsgFieldDelegate<List<Float>> = MsgFieldDelegate { emptyList() }
    override var packedFloat: List<Float>
        get() = __packedFloatDelegate.getOrNull(this) ?: emptyList()
        set(value) { __packedFloatDelegate.set(this, FloatArrayList.copyOf(value)) }

    internal val __packedDoubleDelegate: MsgFieldDelegate<List<Double>> = MsgFieldDelegate { emptyList() }
    override var packedDouble: List<Double>
        get() = __packedDoubleDelegate.getOrNull(this) ?: emptyList()
        set(value) { __packedDoubleDelegate.set(this, DoubleArrayList.copyOf(value)) }

    internal val __packedBoolDelegate: MsgFieldDelegate<List<Boolean>> = MsgFieldDelegate { emptyList() }
    override var packedBool: List<Boolean>
        get() = __packedBoolDelegate.getOrNull(this) ?: emptyList()
        set(value) { __packedBoolDelegate.set(this, BooleanArrayList.copyOf(value)) }

    internal val __packedNestedEnumDelegate: MsgFieldDelegate<List<TestAllTypesProto3.NestedEnum>> = MsgFieldDelegate { emptyList() }
    override var packedNestedEnum: List<TestAllTypesProto3.NestedEnum> by __packedNestedEnumDelegate
    internal var __packedNestedEnumPackedSize: Int = -1
    internal val __unpackedInt32Delegate: MsgFieldDelegate<List<Int>> = MsgFieldDelegate { emptyList() }
    override var unpackedInt32: List<Int>
        get() = __unpackedInt32Delegate.getOrNull(this) ?: emptyList()
        set(value) { __unpackedInt32Delegate.set(this, IntArrayList.copyOf(value)) }

    internal val __unpackedInt64Delegate: MsgFieldDelegate<List<Long>> = MsgFieldDelegate { emptyList() }
    override var unpackedInt64: List<Long>
        get() = __unpackedInt64Delegate.getOrNull(this) ?: emptyList()
        set(value) { __unpackedInt64Delegate.set(this, LongArrayList.copyOf(value)) }

    internal val __unpackedUint32Delegate: MsgFieldDelegate<List<UInt>> = MsgFieldDelegate { emptyList() }
    override var unpackedUint32: List<UInt>
        get() = __unpackedUint32Delegate.getOrNull(this) ?: emptyList()
        set(value) { __unpackedUint32Delegate.set(this, UIntArrayList.copyOf(value)) }

    internal val __unpackedUint64Delegate: MsgFieldDelegate<List<ULong>> = MsgFieldDelegate { emptyList() }
    override var unpackedUint64: List<ULong>
        get() = __unpackedUint64Delegate.getOrNull(this) ?: emptyList()
        set(value) { __unpackedUint64Delegate.set(this, ULongArrayList.copyOf(value)) }

    internal val __unpackedSint32Delegate: MsgFieldDelegate<List<Int>> = MsgFieldDelegate { emptyList() }
    override var unpackedSint32: List<Int>
        get() = __unpackedSint32Delegate.getOrNull(this) ?: emptyList()
        set(value) { __unpackedSint32Delegate.set(this, IntArrayList.copyOf(value)) }

    internal val __unpackedSint64Delegate: MsgFieldDelegate<List<Long>> = MsgFieldDelegate { emptyList() }
    override var unpackedSint64: List<Long>
        get() = __unpackedSint64Delegate.getOrNull(this) ?: emptyList()
        set(value) { __unpackedSint64Delegate.set(this, LongArrayList.copyOf(value)) }

    internal val __unpackedFixed32Delegate: MsgFieldDelegate<List<UInt>> = MsgFieldDelegate { emptyList() }
    override var unpackedFixed32: List<UInt>
        get() = __unpackedFixed32Delegate.getOrNull(this) ?: emptyList()
        set(value) { __unpackedFixed32Delegate.set(this, UIntArrayList.copyOf(value)) }

    internal val __unpackedFixed64Delegate: MsgFieldDelegate<List<ULong>> = MsgFieldDelegate { emptyList() }
    override var unpackedFixed64: List<ULong>
        get() = __unpackedFixed64Delegate.getOrNull(this) ?: emptyList()
        set(value) { __unpackedFixed64Delegate.set(this, ULongArrayList.copyOf(value)) }

    internal val __unpackedSfixed32Delegate: MsgFieldDelegate<List<Int>> = MsgFieldDelegate { emptyList() }
    override var unpackedSfixed32: List<Int>
        get() = __unpackedSfixed32Delegate.getOrNull(this) ?: emptyList()
        set(value) { __unpackedSfixed32Delegate.set(this, IntArrayList.copyOf(value)) }

    internal val __unpackedSfixed64Delegate: MsgFieldDelegate<List<Long>> = MsgFieldDelegate { emptyList() }
    override var unpackedSfixed64: List<Long>
        get() = __unpackedSfixed64Delegate.getOrNull(this) ?: emptyList()
        set(value) { __unpackedSfixed64Delegate.set(this, LongArrayList.copyOf(value)) }

    internal val __unpackedFloatDelegate: MsgFieldDelegate<List<Float>> = MsgFieldDelegate { emptyList() }
    override var unpackedFloat: List<Float>
        get() = __unpackedFloatDelegate.getOrNull(this) ?: emptyList()
        set(value) { __unpackedFloatDelegate.set(this, FloatArrayList.copyOf(value)) }

    internal val __unpackedDoubleDelegate: MsgFieldDelegate<List<Double>> = MsgFieldDelegate { emptyList() }
    override var unpackedDouble: List<Double>
        get() = __unpackedDoubleDelegate.getOrNull(this) ?: emptyList()
        set(value) { __unpackedDoubleDelegate.set(this, DoubleArrayList.copyOf(value)) }

    internal val __unpackedBoolDelegate: MsgFieldDelegate<List<Boolean>> = MsgFieldDelegate { emptyList() }
    override var unpackedBool: List<Boolean>
        get() = __unpackedBoolDelegate.getOrNull(this) ?: emptyList()
        set(value) { __unpackedBoolDelegate.set(this, BooleanArrayList.copyOf(value)) }

    internal val __unpackedNestedEnumDelegate: MsgFieldDelegate<List<TestAllTypesProto3.NestedEnum>> = MsgFieldDelegate { emptyList() }
    override var unpackedNestedEnum: List<TestAllTypesProto3.NestedEnum> by __unpackedNestedEnumDelegate
    internal val __mapInt32Int32Delegate: MsgFieldDelegate<Map<Int, Int>> = MsgFieldDelegate { emptyMap() }
    override var mapInt32Int32: Map<Int, Int> by __mapInt32Int32Delegate
    internal val __mapInt64Int64Delegate: MsgFieldDelegate<Map<Long, Long>> = MsgFieldDelegate { emptyMap() }
    override var mapInt64Int64: Map<Long, Long> by __mapInt64Int64Delegate
    internal val __mapUint32Uint32Delegate: MsgFieldDelegate<Map<UInt, UInt>> = MsgFieldDelegate { emptyMap() }
    override var mapUint32Uint32: Map<UInt, UInt> by __mapUint32Uint32Delegate
    internal val __mapUint64Uint64Delegate: MsgFieldDelegate<Map<ULong, ULong>> = MsgFieldDelegate { emptyMap() }
    override var mapUint64Uint64: Map<ULong, ULong> by __mapUint64Uint64Delegate
    internal val __mapSint32Sint32Delegate: MsgFieldDelegate<Map<Int, Int>> = MsgFieldDelegate { emptyMap() }
    override var mapSint32Sint32: Map<Int, Int> by __mapSint32Sint32Delegate
    internal val __mapSint64Sint64Delegate: MsgFieldDelegate<Map<Long, Long>> = MsgFieldDelegate { emptyMap() }
    override var mapSint64Sint64: Map<Long, Long> by __mapSint64Sint64Delegate
    internal val __mapFixed32Fixed32Delegate: MsgFieldDelegate<Map<UInt, UInt>> = MsgFieldDelegate { emptyMap() }
    override var mapFixed32Fixed32: Map<UInt, UInt> by __mapFixed32Fixed32Delegate
    internal val __mapFixed64Fixed64Delegate: MsgFieldDelegate<Map<ULong, ULong>> = MsgFieldDelegate { emptyMap() }
    override var mapFixed64Fixed64: Map<ULong, ULong> by __mapFixed64Fixed64Delegate
    internal val __mapSfixed32Sfixed32Delegate: MsgFieldDelegate<Map<Int, Int>> = MsgFieldDelegate { emptyMap() }
    override var mapSfixed32Sfixed32: Map<Int, Int> by __mapSfixed32Sfixed32Delegate
    internal val __mapSfixed64Sfixed64Delegate: MsgFieldDelegate<Map<Long, Long>> = MsgFieldDelegate { emptyMap() }
    override var mapSfixed64Sfixed64: Map<Long, Long> by __mapSfixed64Sfixed64Delegate
    internal val __mapInt32FloatDelegate: MsgFieldDelegate<Map<Int, Float>> = MsgFieldDelegate { emptyMap() }
    override var mapInt32Float: Map<Int, Float> by __mapInt32FloatDelegate
    internal val __mapInt32DoubleDelegate: MsgFieldDelegate<Map<Int, Double>> = MsgFieldDelegate { emptyMap() }
    override var mapInt32Double: Map<Int, Double> by __mapInt32DoubleDelegate
    internal val __mapBoolBoolDelegate: MsgFieldDelegate<Map<Boolean, Boolean>> = MsgFieldDelegate { emptyMap() }
    override var mapBoolBool: Map<Boolean, Boolean> by __mapBoolBoolDelegate
    internal val __mapStringStringDelegate: MsgFieldDelegate<Map<String, String>> = MsgFieldDelegate { emptyMap() }
    override var mapStringString: Map<String, String> by __mapStringStringDelegate
    internal val __mapStringBytesDelegate: MsgFieldDelegate<Map<String, ByteString>> = MsgFieldDelegate { emptyMap() }
    override var mapStringBytes: Map<String, ByteString> by __mapStringBytesDelegate
    internal val __mapStringNestedMessageDelegate: MsgFieldDelegate<Map<String, TestAllTypesProto3.NestedMessage>> = MsgFieldDelegate { emptyMap() }
    override var mapStringNestedMessage: Map<String, TestAllTypesProto3.NestedMessage> by __mapStringNestedMessageDelegate
    internal val __mapStringForeignMessageDelegate: MsgFieldDelegate<Map<String, ForeignMessage>> = MsgFieldDelegate { emptyMap() }
    override var mapStringForeignMessage: Map<String, ForeignMessage> by __mapStringForeignMessageDelegate
    internal val __mapStringNestedEnumDelegate: MsgFieldDelegate<Map<String, TestAllTypesProto3.NestedEnum>> = MsgFieldDelegate { emptyMap() }
    override var mapStringNestedEnum: Map<String, TestAllTypesProto3.NestedEnum> by __mapStringNestedEnumDelegate
    internal val __mapStringForeignEnumDelegate: MsgFieldDelegate<Map<String, ForeignEnum>> = MsgFieldDelegate { emptyMap() }
    override var mapStringForeignEnum: Map<String, ForeignEnum> by __mapStringForeignEnumDelegate
    override var oneofUint32: UInt
        get() = if (presenceMask[PresenceIndices.oneofUint32]) _oneofFieldNum.toUInt() else 0u
        set(value) { presenceMask.setExclusive(PresenceIndices.oneofUint32, PresenceIndices.oneofUint32, PresenceIndices.oneofNullValue); _oneofFieldNum = value.toLong(); _oneofFieldRef = null }

    override fun clearOneofUint32() {
        if (presenceMask[PresenceIndices.oneofUint32]) clearOneofField()
    }

    override var oneofNestedMessage: TestAllTypesProto3.NestedMessage
        get() = if (presenceMask[PresenceIndices.oneofNestedMessage]) (_oneofFieldRef as TestAllTypesProto3.NestedMessage) else NestedMessageInternal.DEFAULT
        set(value) { presenceMask.setExclusive(PresenceIndices.oneofNestedMessage, PresenceIndices.oneofUint32, PresenceIndices.oneofNullValue); _oneofFieldRef = value; _oneofFieldNum = 0L }

    override fun clearOneofNestedMessage() {
        if (presenceMask[PresenceIndices.oneofNestedMessage]) clearOneofField()
    }

    override var oneofString: String
        get() = if (presenceMask[PresenceIndices.oneofString]) (_oneofFieldRef as String) else ""
        set(value) { presenceMask.setExclusive(PresenceIndices.oneofString, PresenceIndices.oneofUint32, PresenceIndices.oneofNullValue); _oneofFieldRef = value; _oneofFieldNum = 0L }

    override fun clearOneofString() {
        if (presenceMask[PresenceIndices.oneofString]) clearOneofField()
    }

    override var oneofBytes: ByteString
        get() = if (presenceMask[PresenceIndices.oneofBytes]) (_oneofFieldRef as ByteString) else ByteString()
        set(value) { presenceMask.setExclusive(PresenceIndices.oneofBytes, PresenceIndices.oneofUint32, PresenceIndices.oneofNullValue); _oneofFieldRef = value; _oneofFieldNum = 0L }

    override fun clearOneofBytes() {
        if (presenceMask[PresenceIndices.oneofBytes]) clearOneofField()
    }

    override var oneofBool: Boolean
        get() = if (presenceMask[PresenceIndices.oneofBool]) (_oneofFieldNum != 0L) else false
        set(value) { presenceMask.setExclusive(PresenceIndices.oneofBool, PresenceIndices.oneofUint32, PresenceIndices.oneofNullValue); _oneofFieldNum = if (value) 1L else 0L; _oneofFieldRef = null }

    override fun clearOneofBool() {
        if (presenceMask[PresenceIndices.oneofBool]) clearOneofField()
    }

    override var oneofUint64: ULong
        get() = if (presenceMask[PresenceIndices.oneofUint64]) _oneofFieldNum.toULong() else 0uL
        set(value) { presenceMask.setExclusive(PresenceIndices.oneofUint64, PresenceIndices.oneofUint32, PresenceIndices.oneofNullValue); _oneofFieldNum = value.toLong(); _oneofFieldRef = null }

    override fun clearOneofUint64() {
        if (presenceMask[PresenceIndices.oneofUint64]) clearOneofField()
    }

    override var oneofFloat: Float
        get() = if (presenceMask[PresenceIndices.oneofFloat]) Float.fromBits(_oneofFieldNum.toInt()) else 0.0f
        set(value) { presenceMask.setExclusive(PresenceIndices.oneofFloat, PresenceIndices.oneofUint32, PresenceIndices.oneofNullValue); _oneofFieldNum = value.toRawBits().toLong(); _oneofFieldRef = null }

    override fun clearOneofFloat() {
        if (presenceMask[PresenceIndices.oneofFloat]) clearOneofField()
    }

    override var oneofDouble: Double
        get() = if (presenceMask[PresenceIndices.oneofDouble]) Double.fromBits(_oneofFieldNum) else 0.0
        set(value) { presenceMask.setExclusive(PresenceIndices.oneofDouble, PresenceIndices.oneofUint32, PresenceIndices.oneofNullValue); _oneofFieldNum = value.toRawBits(); _oneofFieldRef = null }

    override fun clearOneofDouble() {
        if (presenceMask[PresenceIndices.oneofDouble]) clearOneofField()
    }

    override var oneofEnum: TestAllTypesProto3.NestedEnum
        get() = if (presenceMask[PresenceIndices.oneofEnum]) TestAllTypesProto3.NestedEnum.fromNumber(_oneofFieldNum.toInt()) else TestAllTypesProto3.NestedEnum.FOO
        set(value) { presenceMask.setExclusive(PresenceIndices.oneofEnum, PresenceIndices.oneofUint32, PresenceIndices.oneofNullValue); _oneofFieldNum = value.number.toLong(); _oneofFieldRef = null }

    override fun clearOneofEnum() {
        if (presenceMask[PresenceIndices.oneofEnum]) clearOneofField()
    }

    override var oneofNullValue: NullValue
        get() = if (presenceMask[PresenceIndices.oneofNullValue]) NullValue.fromNumber(_oneofFieldNum.toInt()) else NullValue.NULL_VALUE
        set(value) { presenceMask.setExclusive(PresenceIndices.oneofNullValue, PresenceIndices.oneofUint32, PresenceIndices.oneofNullValue); _oneofFieldNum = value.number.toLong(); _oneofFieldRef = null }

    override fun clearOneofNullValue() {
        if (presenceMask[PresenceIndices.oneofNullValue]) clearOneofField()
    }

    internal val __optionalBoolWrapperDelegate: MsgFieldDelegate<BoolValue> = MsgFieldDelegate(PresenceIndices.optionalBoolWrapper) { BoolValueInternal.DEFAULT }
    override var optionalBoolWrapper: BoolValue by __optionalBoolWrapperDelegate
    override fun clearOptionalBoolWrapper() {
        __optionalBoolWrapperDelegate.clearField(this)
    }

    internal val __optionalInt32WrapperDelegate: MsgFieldDelegate<Int32Value> = MsgFieldDelegate(PresenceIndices.optionalInt32Wrapper) { Int32ValueInternal.DEFAULT }
    override var optionalInt32Wrapper: Int32Value by __optionalInt32WrapperDelegate
    override fun clearOptionalInt32Wrapper() {
        __optionalInt32WrapperDelegate.clearField(this)
    }

    internal val __optionalInt64WrapperDelegate: MsgFieldDelegate<Int64Value> = MsgFieldDelegate(PresenceIndices.optionalInt64Wrapper) { Int64ValueInternal.DEFAULT }
    override var optionalInt64Wrapper: Int64Value by __optionalInt64WrapperDelegate
    override fun clearOptionalInt64Wrapper() {
        __optionalInt64WrapperDelegate.clearField(this)
    }

    internal val __optionalUint32WrapperDelegate: MsgFieldDelegate<UInt32Value> = MsgFieldDelegate(PresenceIndices.optionalUint32Wrapper) { UInt32ValueInternal.DEFAULT }
    override var optionalUint32Wrapper: UInt32Value by __optionalUint32WrapperDelegate
    override fun clearOptionalUint32Wrapper() {
        __optionalUint32WrapperDelegate.clearField(this)
    }

    internal val __optionalUint64WrapperDelegate: MsgFieldDelegate<UInt64Value> = MsgFieldDelegate(PresenceIndices.optionalUint64Wrapper) { UInt64ValueInternal.DEFAULT }
    override var optionalUint64Wrapper: UInt64Value by __optionalUint64WrapperDelegate
    override fun clearOptionalUint64Wrapper() {
        __optionalUint64WrapperDelegate.clearField(this)
    }

    internal val __optionalFloatWrapperDelegate: MsgFieldDelegate<FloatValue> = MsgFieldDelegate(PresenceIndices.optionalFloatWrapper) { FloatValueInternal.DEFAULT }
    override var optionalFloatWrapper: FloatValue by __optionalFloatWrapperDelegate
    override fun clearOptionalFloatWrapper() {
        __optionalFloatWrapperDelegate.clearField(this)
    }

    internal val __optionalDoubleWrapperDelegate: MsgFieldDelegate<DoubleValue> = MsgFieldDelegate(PresenceIndices.optionalDoubleWrapper) { DoubleValueInternal.DEFAULT }
    override var optionalDoubleWrapper: DoubleValue by __optionalDoubleWrapperDelegate
    override fun clearOptionalDoubleWrapper() {
        __optionalDoubleWrapperDelegate.clearField(this)
    }

    internal val __optionalStringWrapperDelegate: MsgFieldDelegate<StringValue> = MsgFieldDelegate(PresenceIndices.optionalStringWrapper) { StringValueInternal.DEFAULT }
    override var optionalStringWrapper: StringValue by __optionalStringWrapperDelegate
    override fun clearOptionalStringWrapper() {
        __optionalStringWrapperDelegate.clearField(this)
    }

    internal val __optionalBytesWrapperDelegate: MsgFieldDelegate<BytesValue> = MsgFieldDelegate(PresenceIndices.optionalBytesWrapper) { BytesValueInternal.DEFAULT }
    override var optionalBytesWrapper: BytesValue by __optionalBytesWrapperDelegate
    override fun clearOptionalBytesWrapper() {
        __optionalBytesWrapperDelegate.clearField(this)
    }

    internal val __repeatedBoolWrapperDelegate: MsgFieldDelegate<List<BoolValue>> = MsgFieldDelegate { emptyList() }
    override var repeatedBoolWrapper: List<BoolValue> by __repeatedBoolWrapperDelegate
    internal val __repeatedInt32WrapperDelegate: MsgFieldDelegate<List<Int32Value>> = MsgFieldDelegate { emptyList() }
    override var repeatedInt32Wrapper: List<Int32Value> by __repeatedInt32WrapperDelegate
    internal val __repeatedInt64WrapperDelegate: MsgFieldDelegate<List<Int64Value>> = MsgFieldDelegate { emptyList() }
    override var repeatedInt64Wrapper: List<Int64Value> by __repeatedInt64WrapperDelegate
    internal val __repeatedUint32WrapperDelegate: MsgFieldDelegate<List<UInt32Value>> = MsgFieldDelegate { emptyList() }
    override var repeatedUint32Wrapper: List<UInt32Value> by __repeatedUint32WrapperDelegate
    internal val __repeatedUint64WrapperDelegate: MsgFieldDelegate<List<UInt64Value>> = MsgFieldDelegate { emptyList() }
    override var repeatedUint64Wrapper: List<UInt64Value> by __repeatedUint64WrapperDelegate
    internal val __repeatedFloatWrapperDelegate: MsgFieldDelegate<List<FloatValue>> = MsgFieldDelegate { emptyList() }
    override var repeatedFloatWrapper: List<FloatValue> by __repeatedFloatWrapperDelegate
    internal val __repeatedDoubleWrapperDelegate: MsgFieldDelegate<List<DoubleValue>> = MsgFieldDelegate { emptyList() }
    override var repeatedDoubleWrapper: List<DoubleValue> by __repeatedDoubleWrapperDelegate
    internal val __repeatedStringWrapperDelegate: MsgFieldDelegate<List<StringValue>> = MsgFieldDelegate { emptyList() }
    override var repeatedStringWrapper: List<StringValue> by __repeatedStringWrapperDelegate
    internal val __repeatedBytesWrapperDelegate: MsgFieldDelegate<List<BytesValue>> = MsgFieldDelegate { emptyList() }
    override var repeatedBytesWrapper: List<BytesValue> by __repeatedBytesWrapperDelegate
    internal val __optionalDurationDelegate: MsgFieldDelegate<Duration> = MsgFieldDelegate(PresenceIndices.optionalDuration) { DurationInternal.DEFAULT }
    override var optionalDuration: Duration by __optionalDurationDelegate
    override fun clearOptionalDuration() {
        __optionalDurationDelegate.clearField(this)
    }

    internal val __optionalTimestampDelegate: MsgFieldDelegate<Timestamp> = MsgFieldDelegate(PresenceIndices.optionalTimestamp) { TimestampInternal.DEFAULT }
    override var optionalTimestamp: Timestamp by __optionalTimestampDelegate
    override fun clearOptionalTimestamp() {
        __optionalTimestampDelegate.clearField(this)
    }

    internal val __optionalFieldMaskDelegate: MsgFieldDelegate<FieldMask> = MsgFieldDelegate(PresenceIndices.optionalFieldMask) { FieldMaskInternal.DEFAULT }
    override var optionalFieldMask: FieldMask by __optionalFieldMaskDelegate
    override fun clearOptionalFieldMask() {
        __optionalFieldMaskDelegate.clearField(this)
    }

    internal val __optionalStructDelegate: MsgFieldDelegate<Struct> = MsgFieldDelegate(PresenceIndices.optionalStruct) { StructInternal.DEFAULT }
    override var optionalStruct: Struct by __optionalStructDelegate
    override fun clearOptionalStruct() {
        __optionalStructDelegate.clearField(this)
    }

    internal val __optionalAnyDelegate: MsgFieldDelegate<com.google.protobuf.kotlinx.Any> = MsgFieldDelegate(PresenceIndices.optionalAny) { AnyInternal.DEFAULT }
    override var optionalAny: com.google.protobuf.kotlinx.Any by __optionalAnyDelegate
    override fun clearOptionalAny() {
        __optionalAnyDelegate.clearField(this)
    }

    internal val __optionalValueDelegate: MsgFieldDelegate<Value> = MsgFieldDelegate(PresenceIndices.optionalValue) { ValueInternal.DEFAULT }
    override var optionalValue: Value by __optionalValueDelegate
    override fun clearOptionalValue() {
        __optionalValueDelegate.clearField(this)
    }

    internal val __optionalNullValueDelegate: MsgFieldDelegate<NullValue> = MsgFieldDelegate { NullValue.NULL_VALUE }
    override var optionalNullValue: NullValue by __optionalNullValueDelegate
    internal val __optionalEmptyDelegate: MsgFieldDelegate<Empty> = MsgFieldDelegate(PresenceIndices.optionalEmpty) { EmptyInternal.DEFAULT }
    override var optionalEmpty: Empty by __optionalEmptyDelegate
    override fun clearOptionalEmpty() {
        __optionalEmptyDelegate.clearField(this)
    }

    internal val __repeatedDurationDelegate: MsgFieldDelegate<List<Duration>> = MsgFieldDelegate { emptyList() }
    override var repeatedDuration: List<Duration> by __repeatedDurationDelegate
    internal val __repeatedTimestampDelegate: MsgFieldDelegate<List<Timestamp>> = MsgFieldDelegate { emptyList() }
    override var repeatedTimestamp: List<Timestamp> by __repeatedTimestampDelegate
    internal val __repeatedFieldmaskDelegate: MsgFieldDelegate<List<FieldMask>> = MsgFieldDelegate { emptyList() }
    override var repeatedFieldmask: List<FieldMask> by __repeatedFieldmaskDelegate
    internal val __repeatedStructDelegate: MsgFieldDelegate<List<Struct>> = MsgFieldDelegate { emptyList() }
    override var repeatedStruct: List<Struct> by __repeatedStructDelegate
    internal val __repeatedAnyDelegate: MsgFieldDelegate<List<com.google.protobuf.kotlinx.Any>> = MsgFieldDelegate { emptyList() }
    override var repeatedAny: List<com.google.protobuf.kotlinx.Any> by __repeatedAnyDelegate
    internal val __repeatedValueDelegate: MsgFieldDelegate<List<Value>> = MsgFieldDelegate { emptyList() }
    override var repeatedValue: List<Value> by __repeatedValueDelegate
    internal val __repeatedListValueDelegate: MsgFieldDelegate<List<ListValue>> = MsgFieldDelegate { emptyList() }
    override var repeatedListValue: List<ListValue> by __repeatedListValueDelegate
    internal val __repeatedEmptyDelegate: MsgFieldDelegate<List<Empty>> = MsgFieldDelegate { emptyList() }
    override var repeatedEmpty: List<Empty> by __repeatedEmptyDelegate
    internal val __fieldname1Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
    override var fieldname1: Int by __fieldname1Delegate
    internal val __fieldName2Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
    override var fieldName2: Int by __fieldName2Delegate
    internal val ___fieldName3Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
    override var _fieldName3: Int by ___fieldName3Delegate
    internal val __fieldName4_Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
    override var fieldName4_: Int by __fieldName4_Delegate
    internal val __field0name5Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
    override var field0name5: Int by __field0name5Delegate
    internal val __field0Name6Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
    override var field0Name6: Int by __field0Name6Delegate
    internal val __fieldName7Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
    override var fieldName7: Int by __fieldName7Delegate
    internal val __fieldName8Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
    override var fieldName8: Int by __fieldName8Delegate
    internal val __fieldName9Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
    override var fieldName9: Int by __fieldName9Delegate
    internal val __fieldName10Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
    override var fieldName10: Int by __fieldName10Delegate
    internal val __fieldNAME11Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
    override var fieldNAME11: Int by __fieldNAME11Delegate
    internal val __fieldName12Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
    override var fieldName12: Int by __fieldName12Delegate
    internal val ____fieldName13Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
    override var __fieldName13: Int by ____fieldName13Delegate
    internal val ____fieldName14Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
    override var __fieldName14: Int by ____fieldName14Delegate
    internal val __fieldName15Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
    override var fieldName15: Int by __fieldName15Delegate
    internal val __fieldName16Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
    override var fieldName16: Int by __fieldName16Delegate
    internal val __fieldName17__Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
    override var fieldName17__: Int by __fieldName17__Delegate
    internal val __fieldName18__Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
    override var fieldName18__: Int by __fieldName18__Delegate

    private val _owner: TestAllTypesProto3Internal = this

    @InternalRpcApi
    val _presence: TestAllTypesProto3Presence = object : TestAllTypesProto3Presence, InternalPresenceObject {
        override val _message: TestAllTypesProto3Internal get() = _owner

        override val hasOptionalNestedMessage: Boolean get() = presenceMask[PresenceIndices.optionalNestedMessage]

        override val hasOptionalForeignMessage: Boolean get() = presenceMask[PresenceIndices.optionalForeignMessage]

        override val hasRecursiveMessage: Boolean get() = presenceMask[PresenceIndices.recursiveMessage]

        override val hasOneofUint32: Boolean get() = presenceMask[PresenceIndices.oneofUint32]

        override val hasOneofNestedMessage: Boolean get() = presenceMask[PresenceIndices.oneofNestedMessage]

        override val hasOneofString: Boolean get() = presenceMask[PresenceIndices.oneofString]

        override val hasOneofBytes: Boolean get() = presenceMask[PresenceIndices.oneofBytes]

        override val hasOneofBool: Boolean get() = presenceMask[PresenceIndices.oneofBool]

        override val hasOneofUint64: Boolean get() = presenceMask[PresenceIndices.oneofUint64]

        override val hasOneofFloat: Boolean get() = presenceMask[PresenceIndices.oneofFloat]

        override val hasOneofDouble: Boolean get() = presenceMask[PresenceIndices.oneofDouble]

        override val hasOneofEnum: Boolean get() = presenceMask[PresenceIndices.oneofEnum]

        override val hasOneofNullValue: Boolean get() = presenceMask[PresenceIndices.oneofNullValue]

        override val hasOptionalBoolWrapper: Boolean get() = presenceMask[PresenceIndices.optionalBoolWrapper]

        override val hasOptionalInt32Wrapper: Boolean get() = presenceMask[PresenceIndices.optionalInt32Wrapper]

        override val hasOptionalInt64Wrapper: Boolean get() = presenceMask[PresenceIndices.optionalInt64Wrapper]

        override val hasOptionalUint32Wrapper: Boolean get() = presenceMask[PresenceIndices.optionalUint32Wrapper]

        override val hasOptionalUint64Wrapper: Boolean get() = presenceMask[PresenceIndices.optionalUint64Wrapper]

        override val hasOptionalFloatWrapper: Boolean get() = presenceMask[PresenceIndices.optionalFloatWrapper]

        override val hasOptionalDoubleWrapper: Boolean get() = presenceMask[PresenceIndices.optionalDoubleWrapper]

        override val hasOptionalStringWrapper: Boolean get() = presenceMask[PresenceIndices.optionalStringWrapper]

        override val hasOptionalBytesWrapper: Boolean get() = presenceMask[PresenceIndices.optionalBytesWrapper]

        override val hasOptionalDuration: Boolean get() = presenceMask[PresenceIndices.optionalDuration]

        override val hasOptionalTimestamp: Boolean get() = presenceMask[PresenceIndices.optionalTimestamp]

        override val hasOptionalFieldMask: Boolean get() = presenceMask[PresenceIndices.optionalFieldMask]

        override val hasOptionalStruct: Boolean get() = presenceMask[PresenceIndices.optionalStruct]

        override val hasOptionalAny: Boolean get() = presenceMask[PresenceIndices.optionalAny]

        override val hasOptionalValue: Boolean get() = presenceMask[PresenceIndices.optionalValue]

        override val hasOptionalEmpty: Boolean get() = presenceMask[PresenceIndices.optionalEmpty]
    }

    override fun hashCode(): Int {
        var result = this.optionalInt32.hashCode()
        result = 31 * result + this.optionalInt64.hashCode()
        result = 31 * result + this.optionalUint32.hashCode()
        result = 31 * result + this.optionalUint64.hashCode()
        result = 31 * result + this.optionalSint32.hashCode()
        result = 31 * result + this.optionalSint64.hashCode()
        result = 31 * result + this.optionalFixed32.hashCode()
        result = 31 * result + this.optionalFixed64.hashCode()
        result = 31 * result + this.optionalSfixed32.hashCode()
        result = 31 * result + this.optionalSfixed64.hashCode()
        result = 31 * result + this.optionalFloat.toBits().hashCode()
        result = 31 * result + this.optionalDouble.toBits().hashCode()
        result = 31 * result + this.optionalBool.hashCode()
        result = 31 * result + this.optionalString.hashCode()
        result = 31 * result + this.optionalBytes.hashCode()
        result = 31 * result + if (presenceMask[PresenceIndices.optionalNestedMessage]) this.optionalNestedMessage.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalForeignMessage]) this.optionalForeignMessage.hashCode() else 0
        result = 31 * result + this.optionalNestedEnum.hashCode()
        result = 31 * result + this.optionalForeignEnum.hashCode()
        result = 31 * result + this.optionalAliasedEnum.hashCode()
        result = 31 * result + this.optionalStringPiece.hashCode()
        result = 31 * result + this.optionalCord.hashCode()
        result = 31 * result + if (presenceMask[PresenceIndices.recursiveMessage]) this.recursiveMessage.hashCode() else 0
        result = 31 * result + this.repeatedInt32.hashCode()
        result = 31 * result + this.repeatedInt64.hashCode()
        result = 31 * result + this.repeatedUint32.hashCode()
        result = 31 * result + this.repeatedUint64.hashCode()
        result = 31 * result + this.repeatedSint32.hashCode()
        result = 31 * result + this.repeatedSint64.hashCode()
        result = 31 * result + this.repeatedFixed32.hashCode()
        result = 31 * result + this.repeatedFixed64.hashCode()
        result = 31 * result + this.repeatedSfixed32.hashCode()
        result = 31 * result + this.repeatedSfixed64.hashCode()
        result = 31 * result + this.repeatedFloat.hashCode()
        result = 31 * result + this.repeatedDouble.hashCode()
        result = 31 * result + this.repeatedBool.hashCode()
        result = 31 * result + this.repeatedString.hashCode()
        result = 31 * result + this.repeatedBytes.hashCode()
        result = 31 * result + this.repeatedNestedMessage.hashCode()
        result = 31 * result + this.repeatedForeignMessage.hashCode()
        result = 31 * result + this.repeatedNestedEnum.hashCode()
        result = 31 * result + this.repeatedForeignEnum.hashCode()
        result = 31 * result + this.repeatedStringPiece.hashCode()
        result = 31 * result + this.repeatedCord.hashCode()
        result = 31 * result + this.packedInt32.hashCode()
        result = 31 * result + this.packedInt64.hashCode()
        result = 31 * result + this.packedUint32.hashCode()
        result = 31 * result + this.packedUint64.hashCode()
        result = 31 * result + this.packedSint32.hashCode()
        result = 31 * result + this.packedSint64.hashCode()
        result = 31 * result + this.packedFixed32.hashCode()
        result = 31 * result + this.packedFixed64.hashCode()
        result = 31 * result + this.packedSfixed32.hashCode()
        result = 31 * result + this.packedSfixed64.hashCode()
        result = 31 * result + this.packedFloat.hashCode()
        result = 31 * result + this.packedDouble.hashCode()
        result = 31 * result + this.packedBool.hashCode()
        result = 31 * result + this.packedNestedEnum.hashCode()
        result = 31 * result + this.unpackedInt32.hashCode()
        result = 31 * result + this.unpackedInt64.hashCode()
        result = 31 * result + this.unpackedUint32.hashCode()
        result = 31 * result + this.unpackedUint64.hashCode()
        result = 31 * result + this.unpackedSint32.hashCode()
        result = 31 * result + this.unpackedSint64.hashCode()
        result = 31 * result + this.unpackedFixed32.hashCode()
        result = 31 * result + this.unpackedFixed64.hashCode()
        result = 31 * result + this.unpackedSfixed32.hashCode()
        result = 31 * result + this.unpackedSfixed64.hashCode()
        result = 31 * result + this.unpackedFloat.hashCode()
        result = 31 * result + this.unpackedDouble.hashCode()
        result = 31 * result + this.unpackedBool.hashCode()
        result = 31 * result + this.unpackedNestedEnum.hashCode()
        result = 31 * result + this.mapInt32Int32.hashCode()
        result = 31 * result + this.mapInt64Int64.hashCode()
        result = 31 * result + this.mapUint32Uint32.hashCode()
        result = 31 * result + this.mapUint64Uint64.hashCode()
        result = 31 * result + this.mapSint32Sint32.hashCode()
        result = 31 * result + this.mapSint64Sint64.hashCode()
        result = 31 * result + this.mapFixed32Fixed32.hashCode()
        result = 31 * result + this.mapFixed64Fixed64.hashCode()
        result = 31 * result + this.mapSfixed32Sfixed32.hashCode()
        result = 31 * result + this.mapSfixed64Sfixed64.hashCode()
        result = 31 * result + this.mapInt32Float.hashCode()
        result = 31 * result + this.mapInt32Double.hashCode()
        result = 31 * result + this.mapBoolBool.hashCode()
        result = 31 * result + this.mapStringString.hashCode()
        result = 31 * result + this.mapStringBytes.hashCode()
        result = 31 * result + this.mapStringNestedMessage.hashCode()
        result = 31 * result + this.mapStringForeignMessage.hashCode()
        result = 31 * result + this.mapStringNestedEnum.hashCode()
        result = 31 * result + this.mapStringForeignEnum.hashCode()
        result = 31 * result + when {
            presenceMask[PresenceIndices.oneofUint32] -> 111 * 31 + this.oneofUint32.hashCode()
            presenceMask[PresenceIndices.oneofNestedMessage] -> 112 * 31 + this.oneofNestedMessage.hashCode()
            presenceMask[PresenceIndices.oneofString] -> 113 * 31 + this.oneofString.hashCode()
            presenceMask[PresenceIndices.oneofBytes] -> 114 * 31 + this.oneofBytes.hashCode()
            presenceMask[PresenceIndices.oneofBool] -> 115 * 31 + this.oneofBool.hashCode()
            presenceMask[PresenceIndices.oneofUint64] -> 116 * 31 + this.oneofUint64.hashCode()
            presenceMask[PresenceIndices.oneofFloat] -> 117 * 31 + this.oneofFloat.toBits().hashCode()
            presenceMask[PresenceIndices.oneofDouble] -> 118 * 31 + this.oneofDouble.toBits().hashCode()
            presenceMask[PresenceIndices.oneofEnum] -> 119 * 31 + this.oneofEnum.hashCode()
            presenceMask[PresenceIndices.oneofNullValue] -> 120 * 31 + this.oneofNullValue.hashCode()
            else -> 0
        }

        result = 31 * result + if (presenceMask[PresenceIndices.optionalBoolWrapper]) this.optionalBoolWrapper.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalInt32Wrapper]) this.optionalInt32Wrapper.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalInt64Wrapper]) this.optionalInt64Wrapper.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalUint32Wrapper]) this.optionalUint32Wrapper.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalUint64Wrapper]) this.optionalUint64Wrapper.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalFloatWrapper]) this.optionalFloatWrapper.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalDoubleWrapper]) this.optionalDoubleWrapper.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalStringWrapper]) this.optionalStringWrapper.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalBytesWrapper]) this.optionalBytesWrapper.hashCode() else 0
        result = 31 * result + this.repeatedBoolWrapper.hashCode()
        result = 31 * result + this.repeatedInt32Wrapper.hashCode()
        result = 31 * result + this.repeatedInt64Wrapper.hashCode()
        result = 31 * result + this.repeatedUint32Wrapper.hashCode()
        result = 31 * result + this.repeatedUint64Wrapper.hashCode()
        result = 31 * result + this.repeatedFloatWrapper.hashCode()
        result = 31 * result + this.repeatedDoubleWrapper.hashCode()
        result = 31 * result + this.repeatedStringWrapper.hashCode()
        result = 31 * result + this.repeatedBytesWrapper.hashCode()
        result = 31 * result + if (presenceMask[PresenceIndices.optionalDuration]) this.optionalDuration.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalTimestamp]) this.optionalTimestamp.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalFieldMask]) this.optionalFieldMask.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalStruct]) this.optionalStruct.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalAny]) this.optionalAny.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalValue]) this.optionalValue.hashCode() else 0
        result = 31 * result + this.optionalNullValue.hashCode()
        result = 31 * result + if (presenceMask[PresenceIndices.optionalEmpty]) this.optionalEmpty.hashCode() else 0
        result = 31 * result + this.repeatedDuration.hashCode()
        result = 31 * result + this.repeatedTimestamp.hashCode()
        result = 31 * result + this.repeatedFieldmask.hashCode()
        result = 31 * result + this.repeatedStruct.hashCode()
        result = 31 * result + this.repeatedAny.hashCode()
        result = 31 * result + this.repeatedValue.hashCode()
        result = 31 * result + this.repeatedListValue.hashCode()
        result = 31 * result + this.repeatedEmpty.hashCode()
        result = 31 * result + this.fieldname1.hashCode()
        result = 31 * result + this.fieldName2.hashCode()
        result = 31 * result + this._fieldName3.hashCode()
        result = 31 * result + this.fieldName4_.hashCode()
        result = 31 * result + this.field0name5.hashCode()
        result = 31 * result + this.field0Name6.hashCode()
        result = 31 * result + this.fieldName7.hashCode()
        result = 31 * result + this.fieldName8.hashCode()
        result = 31 * result + this.fieldName9.hashCode()
        result = 31 * result + this.fieldName10.hashCode()
        result = 31 * result + this.fieldNAME11.hashCode()
        result = 31 * result + this.fieldName12.hashCode()
        result = 31 * result + this.__fieldName13.hashCode()
        result = 31 * result + this.__fieldName14.hashCode()
        result = 31 * result + this.fieldName15.hashCode()
        result = 31 * result + this.fieldName16.hashCode()
        result = 31 * result + this.fieldName17__.hashCode()
        result = 31 * result + this.fieldName18__.hashCode()
        return result
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as TestAllTypesProto3Internal
        if (presenceMask != other.presenceMask) return false
        if (this.optionalInt32 != other.optionalInt32) return false
        if (this.optionalInt64 != other.optionalInt64) return false
        if (this.optionalUint32 != other.optionalUint32) return false
        if (this.optionalUint64 != other.optionalUint64) return false
        if (this.optionalSint32 != other.optionalSint32) return false
        if (this.optionalSint64 != other.optionalSint64) return false
        if (this.optionalFixed32 != other.optionalFixed32) return false
        if (this.optionalFixed64 != other.optionalFixed64) return false
        if (this.optionalSfixed32 != other.optionalSfixed32) return false
        if (this.optionalSfixed64 != other.optionalSfixed64) return false
        if (this.optionalFloat.toBits() != other.optionalFloat.toBits()) return false
        if (this.optionalDouble.toBits() != other.optionalDouble.toBits()) return false
        if (this.optionalBool != other.optionalBool) return false
        if (this.optionalString != other.optionalString) return false
        if (this.optionalBytes != other.optionalBytes) return false
        if (presenceMask[PresenceIndices.optionalNestedMessage] && this.optionalNestedMessage != other.optionalNestedMessage) return false
        if (presenceMask[PresenceIndices.optionalForeignMessage] && this.optionalForeignMessage != other.optionalForeignMessage) return false
        if (this.optionalNestedEnum != other.optionalNestedEnum) return false
        if (this.optionalForeignEnum != other.optionalForeignEnum) return false
        if (this.optionalAliasedEnum != other.optionalAliasedEnum) return false
        if (this.optionalStringPiece != other.optionalStringPiece) return false
        if (this.optionalCord != other.optionalCord) return false
        if (presenceMask[PresenceIndices.recursiveMessage] && this.recursiveMessage != other.recursiveMessage) return false
        if (this.repeatedInt32 != other.repeatedInt32) return false
        if (this.repeatedInt64 != other.repeatedInt64) return false
        if (this.repeatedUint32 != other.repeatedUint32) return false
        if (this.repeatedUint64 != other.repeatedUint64) return false
        if (this.repeatedSint32 != other.repeatedSint32) return false
        if (this.repeatedSint64 != other.repeatedSint64) return false
        if (this.repeatedFixed32 != other.repeatedFixed32) return false
        if (this.repeatedFixed64 != other.repeatedFixed64) return false
        if (this.repeatedSfixed32 != other.repeatedSfixed32) return false
        if (this.repeatedSfixed64 != other.repeatedSfixed64) return false
        if (this.repeatedFloat != other.repeatedFloat) return false
        if (this.repeatedDouble != other.repeatedDouble) return false
        if (this.repeatedBool != other.repeatedBool) return false
        if (this.repeatedString != other.repeatedString) return false
        if (this.repeatedBytes != other.repeatedBytes) return false
        if (this.repeatedNestedMessage != other.repeatedNestedMessage) return false
        if (this.repeatedForeignMessage != other.repeatedForeignMessage) return false
        if (this.repeatedNestedEnum != other.repeatedNestedEnum) return false
        if (this.repeatedForeignEnum != other.repeatedForeignEnum) return false
        if (this.repeatedStringPiece != other.repeatedStringPiece) return false
        if (this.repeatedCord != other.repeatedCord) return false
        if (this.packedInt32 != other.packedInt32) return false
        if (this.packedInt64 != other.packedInt64) return false
        if (this.packedUint32 != other.packedUint32) return false
        if (this.packedUint64 != other.packedUint64) return false
        if (this.packedSint32 != other.packedSint32) return false
        if (this.packedSint64 != other.packedSint64) return false
        if (this.packedFixed32 != other.packedFixed32) return false
        if (this.packedFixed64 != other.packedFixed64) return false
        if (this.packedSfixed32 != other.packedSfixed32) return false
        if (this.packedSfixed64 != other.packedSfixed64) return false
        if (this.packedFloat != other.packedFloat) return false
        if (this.packedDouble != other.packedDouble) return false
        if (this.packedBool != other.packedBool) return false
        if (this.packedNestedEnum != other.packedNestedEnum) return false
        if (this.unpackedInt32 != other.unpackedInt32) return false
        if (this.unpackedInt64 != other.unpackedInt64) return false
        if (this.unpackedUint32 != other.unpackedUint32) return false
        if (this.unpackedUint64 != other.unpackedUint64) return false
        if (this.unpackedSint32 != other.unpackedSint32) return false
        if (this.unpackedSint64 != other.unpackedSint64) return false
        if (this.unpackedFixed32 != other.unpackedFixed32) return false
        if (this.unpackedFixed64 != other.unpackedFixed64) return false
        if (this.unpackedSfixed32 != other.unpackedSfixed32) return false
        if (this.unpackedSfixed64 != other.unpackedSfixed64) return false
        if (this.unpackedFloat != other.unpackedFloat) return false
        if (this.unpackedDouble != other.unpackedDouble) return false
        if (this.unpackedBool != other.unpackedBool) return false
        if (this.unpackedNestedEnum != other.unpackedNestedEnum) return false
        if (this.mapInt32Int32 != other.mapInt32Int32) return false
        if (this.mapInt64Int64 != other.mapInt64Int64) return false
        if (this.mapUint32Uint32 != other.mapUint32Uint32) return false
        if (this.mapUint64Uint64 != other.mapUint64Uint64) return false
        if (this.mapSint32Sint32 != other.mapSint32Sint32) return false
        if (this.mapSint64Sint64 != other.mapSint64Sint64) return false
        if (this.mapFixed32Fixed32 != other.mapFixed32Fixed32) return false
        if (this.mapFixed64Fixed64 != other.mapFixed64Fixed64) return false
        if (this.mapSfixed32Sfixed32 != other.mapSfixed32Sfixed32) return false
        if (this.mapSfixed64Sfixed64 != other.mapSfixed64Sfixed64) return false
        if (this.mapInt32Float != other.mapInt32Float) return false
        if (this.mapInt32Double != other.mapInt32Double) return false
        if (this.mapBoolBool != other.mapBoolBool) return false
        if (this.mapStringString != other.mapStringString) return false
        if (this.mapStringBytes != other.mapStringBytes) return false
        if (this.mapStringNestedMessage != other.mapStringNestedMessage) return false
        if (this.mapStringForeignMessage != other.mapStringForeignMessage) return false
        if (this.mapStringNestedEnum != other.mapStringNestedEnum) return false
        if (this.mapStringForeignEnum != other.mapStringForeignEnum) return false
        if (presenceMask[PresenceIndices.oneofUint32] && this.oneofUint32 != other.oneofUint32) return false
        if (presenceMask[PresenceIndices.oneofNestedMessage] && this.oneofNestedMessage != other.oneofNestedMessage) return false
        if (presenceMask[PresenceIndices.oneofString] && this.oneofString != other.oneofString) return false
        if (presenceMask[PresenceIndices.oneofBytes] && this.oneofBytes != other.oneofBytes) return false
        if (presenceMask[PresenceIndices.oneofBool] && this.oneofBool != other.oneofBool) return false
        if (presenceMask[PresenceIndices.oneofUint64] && this.oneofUint64 != other.oneofUint64) return false
        if (presenceMask[PresenceIndices.oneofFloat] && this.oneofFloat.toBits() != other.oneofFloat.toBits()) return false
        if (presenceMask[PresenceIndices.oneofDouble] && this.oneofDouble.toBits() != other.oneofDouble.toBits()) return false
        if (presenceMask[PresenceIndices.oneofEnum] && this.oneofEnum != other.oneofEnum) return false
        if (presenceMask[PresenceIndices.oneofNullValue] && this.oneofNullValue != other.oneofNullValue) return false
        if (presenceMask[PresenceIndices.optionalBoolWrapper] && this.optionalBoolWrapper != other.optionalBoolWrapper) return false
        if (presenceMask[PresenceIndices.optionalInt32Wrapper] && this.optionalInt32Wrapper != other.optionalInt32Wrapper) return false
        if (presenceMask[PresenceIndices.optionalInt64Wrapper] && this.optionalInt64Wrapper != other.optionalInt64Wrapper) return false
        if (presenceMask[PresenceIndices.optionalUint32Wrapper] && this.optionalUint32Wrapper != other.optionalUint32Wrapper) return false
        if (presenceMask[PresenceIndices.optionalUint64Wrapper] && this.optionalUint64Wrapper != other.optionalUint64Wrapper) return false
        if (presenceMask[PresenceIndices.optionalFloatWrapper] && this.optionalFloatWrapper != other.optionalFloatWrapper) return false
        if (presenceMask[PresenceIndices.optionalDoubleWrapper] && this.optionalDoubleWrapper != other.optionalDoubleWrapper) return false
        if (presenceMask[PresenceIndices.optionalStringWrapper] && this.optionalStringWrapper != other.optionalStringWrapper) return false
        if (presenceMask[PresenceIndices.optionalBytesWrapper] && this.optionalBytesWrapper != other.optionalBytesWrapper) return false
        if (this.repeatedBoolWrapper != other.repeatedBoolWrapper) return false
        if (this.repeatedInt32Wrapper != other.repeatedInt32Wrapper) return false
        if (this.repeatedInt64Wrapper != other.repeatedInt64Wrapper) return false
        if (this.repeatedUint32Wrapper != other.repeatedUint32Wrapper) return false
        if (this.repeatedUint64Wrapper != other.repeatedUint64Wrapper) return false
        if (this.repeatedFloatWrapper != other.repeatedFloatWrapper) return false
        if (this.repeatedDoubleWrapper != other.repeatedDoubleWrapper) return false
        if (this.repeatedStringWrapper != other.repeatedStringWrapper) return false
        if (this.repeatedBytesWrapper != other.repeatedBytesWrapper) return false
        if (presenceMask[PresenceIndices.optionalDuration] && this.optionalDuration != other.optionalDuration) return false
        if (presenceMask[PresenceIndices.optionalTimestamp] && this.optionalTimestamp != other.optionalTimestamp) return false
        if (presenceMask[PresenceIndices.optionalFieldMask] && this.optionalFieldMask != other.optionalFieldMask) return false
        if (presenceMask[PresenceIndices.optionalStruct] && this.optionalStruct != other.optionalStruct) return false
        if (presenceMask[PresenceIndices.optionalAny] && this.optionalAny != other.optionalAny) return false
        if (presenceMask[PresenceIndices.optionalValue] && this.optionalValue != other.optionalValue) return false
        if (this.optionalNullValue != other.optionalNullValue) return false
        if (presenceMask[PresenceIndices.optionalEmpty] && this.optionalEmpty != other.optionalEmpty) return false
        if (this.repeatedDuration != other.repeatedDuration) return false
        if (this.repeatedTimestamp != other.repeatedTimestamp) return false
        if (this.repeatedFieldmask != other.repeatedFieldmask) return false
        if (this.repeatedStruct != other.repeatedStruct) return false
        if (this.repeatedAny != other.repeatedAny) return false
        if (this.repeatedValue != other.repeatedValue) return false
        if (this.repeatedListValue != other.repeatedListValue) return false
        if (this.repeatedEmpty != other.repeatedEmpty) return false
        if (this.fieldname1 != other.fieldname1) return false
        if (this.fieldName2 != other.fieldName2) return false
        if (this._fieldName3 != other._fieldName3) return false
        if (this.fieldName4_ != other.fieldName4_) return false
        if (this.field0name5 != other.field0name5) return false
        if (this.field0Name6 != other.field0Name6) return false
        if (this.fieldName7 != other.fieldName7) return false
        if (this.fieldName8 != other.fieldName8) return false
        if (this.fieldName9 != other.fieldName9) return false
        if (this.fieldName10 != other.fieldName10) return false
        if (this.fieldNAME11 != other.fieldNAME11) return false
        if (this.fieldName12 != other.fieldName12) return false
        if (this.__fieldName13 != other.__fieldName13) return false
        if (this.__fieldName14 != other.__fieldName14) return false
        if (this.fieldName15 != other.fieldName15) return false
        if (this.fieldName16 != other.fieldName16) return false
        if (this.fieldName17__ != other.fieldName17__) return false
        return this.fieldName18__ == other.fieldName18__
    }

    override fun toString(): String {
        return asString()
    }

    fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val nextIndentString = " ".repeat(indent + 4)
        val builder = StringBuilder()
        builder.appendLine("TestAllTypesProto3(")
        builder.appendLine("${nextIndentString}optionalInt32=${this.optionalInt32},")
        builder.appendLine("${nextIndentString}optionalInt64=${this.optionalInt64},")
        builder.appendLine("${nextIndentString}optionalUint32=${this.optionalUint32},")
        builder.appendLine("${nextIndentString}optionalUint64=${this.optionalUint64},")
        builder.appendLine("${nextIndentString}optionalSint32=${this.optionalSint32},")
        builder.appendLine("${nextIndentString}optionalSint64=${this.optionalSint64},")
        builder.appendLine("${nextIndentString}optionalFixed32=${this.optionalFixed32},")
        builder.appendLine("${nextIndentString}optionalFixed64=${this.optionalFixed64},")
        builder.appendLine("${nextIndentString}optionalSfixed32=${this.optionalSfixed32},")
        builder.appendLine("${nextIndentString}optionalSfixed64=${this.optionalSfixed64},")
        builder.appendLine("${nextIndentString}optionalFloat=${this.optionalFloat},")
        builder.appendLine("${nextIndentString}optionalDouble=${this.optionalDouble},")
        builder.appendLine("${nextIndentString}optionalBool=${this.optionalBool},")
        builder.appendLine("${nextIndentString}optionalString=${this.optionalString},")
        builder.appendLine("${nextIndentString}optionalBytes=${this.optionalBytes.protoToString()},")
        if (presenceMask[PresenceIndices.optionalNestedMessage]) {
            builder.appendLine("${nextIndentString}optionalNestedMessage=${this.optionalNestedMessage.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}optionalNestedMessage=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalForeignMessage]) {
            builder.appendLine("${nextIndentString}optionalForeignMessage=${this.optionalForeignMessage.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}optionalForeignMessage=<unset>,")
        }

        builder.appendLine("${nextIndentString}optionalNestedEnum=${this.optionalNestedEnum},")
        builder.appendLine("${nextIndentString}optionalForeignEnum=${this.optionalForeignEnum},")
        builder.appendLine("${nextIndentString}optionalAliasedEnum=${this.optionalAliasedEnum},")
        builder.appendLine("${nextIndentString}optionalStringPiece=${this.optionalStringPiece},")
        builder.appendLine("${nextIndentString}optionalCord=${this.optionalCord},")
        if (presenceMask[PresenceIndices.recursiveMessage]) {
            builder.appendLine("${nextIndentString}recursiveMessage=${this.recursiveMessage.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}recursiveMessage=<unset>,")
        }

        builder.appendLine("${nextIndentString}repeatedInt32=${this.repeatedInt32},")
        builder.appendLine("${nextIndentString}repeatedInt64=${this.repeatedInt64},")
        builder.appendLine("${nextIndentString}repeatedUint32=${this.repeatedUint32},")
        builder.appendLine("${nextIndentString}repeatedUint64=${this.repeatedUint64},")
        builder.appendLine("${nextIndentString}repeatedSint32=${this.repeatedSint32},")
        builder.appendLine("${nextIndentString}repeatedSint64=${this.repeatedSint64},")
        builder.appendLine("${nextIndentString}repeatedFixed32=${this.repeatedFixed32},")
        builder.appendLine("${nextIndentString}repeatedFixed64=${this.repeatedFixed64},")
        builder.appendLine("${nextIndentString}repeatedSfixed32=${this.repeatedSfixed32},")
        builder.appendLine("${nextIndentString}repeatedSfixed64=${this.repeatedSfixed64},")
        builder.appendLine("${nextIndentString}repeatedFloat=${this.repeatedFloat},")
        builder.appendLine("${nextIndentString}repeatedDouble=${this.repeatedDouble},")
        builder.appendLine("${nextIndentString}repeatedBool=${this.repeatedBool},")
        builder.appendLine("${nextIndentString}repeatedString=${this.repeatedString},")
        builder.appendLine("${nextIndentString}repeatedBytes=${this.repeatedBytes},")
        builder.appendLine("${nextIndentString}repeatedNestedMessage=${this.repeatedNestedMessage},")
        builder.appendLine("${nextIndentString}repeatedForeignMessage=${this.repeatedForeignMessage},")
        builder.appendLine("${nextIndentString}repeatedNestedEnum=${this.repeatedNestedEnum},")
        builder.appendLine("${nextIndentString}repeatedForeignEnum=${this.repeatedForeignEnum},")
        builder.appendLine("${nextIndentString}repeatedStringPiece=${this.repeatedStringPiece},")
        builder.appendLine("${nextIndentString}repeatedCord=${this.repeatedCord},")
        builder.appendLine("${nextIndentString}packedInt32=${this.packedInt32},")
        builder.appendLine("${nextIndentString}packedInt64=${this.packedInt64},")
        builder.appendLine("${nextIndentString}packedUint32=${this.packedUint32},")
        builder.appendLine("${nextIndentString}packedUint64=${this.packedUint64},")
        builder.appendLine("${nextIndentString}packedSint32=${this.packedSint32},")
        builder.appendLine("${nextIndentString}packedSint64=${this.packedSint64},")
        builder.appendLine("${nextIndentString}packedFixed32=${this.packedFixed32},")
        builder.appendLine("${nextIndentString}packedFixed64=${this.packedFixed64},")
        builder.appendLine("${nextIndentString}packedSfixed32=${this.packedSfixed32},")
        builder.appendLine("${nextIndentString}packedSfixed64=${this.packedSfixed64},")
        builder.appendLine("${nextIndentString}packedFloat=${this.packedFloat},")
        builder.appendLine("${nextIndentString}packedDouble=${this.packedDouble},")
        builder.appendLine("${nextIndentString}packedBool=${this.packedBool},")
        builder.appendLine("${nextIndentString}packedNestedEnum=${this.packedNestedEnum},")
        builder.appendLine("${nextIndentString}unpackedInt32=${this.unpackedInt32},")
        builder.appendLine("${nextIndentString}unpackedInt64=${this.unpackedInt64},")
        builder.appendLine("${nextIndentString}unpackedUint32=${this.unpackedUint32},")
        builder.appendLine("${nextIndentString}unpackedUint64=${this.unpackedUint64},")
        builder.appendLine("${nextIndentString}unpackedSint32=${this.unpackedSint32},")
        builder.appendLine("${nextIndentString}unpackedSint64=${this.unpackedSint64},")
        builder.appendLine("${nextIndentString}unpackedFixed32=${this.unpackedFixed32},")
        builder.appendLine("${nextIndentString}unpackedFixed64=${this.unpackedFixed64},")
        builder.appendLine("${nextIndentString}unpackedSfixed32=${this.unpackedSfixed32},")
        builder.appendLine("${nextIndentString}unpackedSfixed64=${this.unpackedSfixed64},")
        builder.appendLine("${nextIndentString}unpackedFloat=${this.unpackedFloat},")
        builder.appendLine("${nextIndentString}unpackedDouble=${this.unpackedDouble},")
        builder.appendLine("${nextIndentString}unpackedBool=${this.unpackedBool},")
        builder.appendLine("${nextIndentString}unpackedNestedEnum=${this.unpackedNestedEnum},")
        builder.appendLine("${nextIndentString}mapInt32Int32=${this.mapInt32Int32},")
        builder.appendLine("${nextIndentString}mapInt64Int64=${this.mapInt64Int64},")
        builder.appendLine("${nextIndentString}mapUint32Uint32=${this.mapUint32Uint32},")
        builder.appendLine("${nextIndentString}mapUint64Uint64=${this.mapUint64Uint64},")
        builder.appendLine("${nextIndentString}mapSint32Sint32=${this.mapSint32Sint32},")
        builder.appendLine("${nextIndentString}mapSint64Sint64=${this.mapSint64Sint64},")
        builder.appendLine("${nextIndentString}mapFixed32Fixed32=${this.mapFixed32Fixed32},")
        builder.appendLine("${nextIndentString}mapFixed64Fixed64=${this.mapFixed64Fixed64},")
        builder.appendLine("${nextIndentString}mapSfixed32Sfixed32=${this.mapSfixed32Sfixed32},")
        builder.appendLine("${nextIndentString}mapSfixed64Sfixed64=${this.mapSfixed64Sfixed64},")
        builder.appendLine("${nextIndentString}mapInt32Float=${this.mapInt32Float},")
        builder.appendLine("${nextIndentString}mapInt32Double=${this.mapInt32Double},")
        builder.appendLine("${nextIndentString}mapBoolBool=${this.mapBoolBool},")
        builder.appendLine("${nextIndentString}mapStringString=${this.mapStringString},")
        builder.appendLine("${nextIndentString}mapStringBytes=${this.mapStringBytes},")
        builder.appendLine("${nextIndentString}mapStringNestedMessage=${this.mapStringNestedMessage},")
        builder.appendLine("${nextIndentString}mapStringForeignMessage=${this.mapStringForeignMessage},")
        builder.appendLine("${nextIndentString}mapStringNestedEnum=${this.mapStringNestedEnum},")
        builder.appendLine("${nextIndentString}mapStringForeignEnum=${this.mapStringForeignEnum},")
        if (presenceMask[PresenceIndices.oneofUint32]) {
            builder.appendLine("${nextIndentString}oneofUint32=${this.oneofUint32},")
        }

        if (presenceMask[PresenceIndices.oneofNestedMessage]) {
            builder.appendLine("${nextIndentString}oneofNestedMessage=${this.oneofNestedMessage.asInternal().asString(indent = indent + 4)},")
        }

        if (presenceMask[PresenceIndices.oneofString]) {
            builder.appendLine("${nextIndentString}oneofString=${this.oneofString},")
        }

        if (presenceMask[PresenceIndices.oneofBytes]) {
            builder.appendLine("${nextIndentString}oneofBytes=${this.oneofBytes.protoToString()},")
        }

        if (presenceMask[PresenceIndices.oneofBool]) {
            builder.appendLine("${nextIndentString}oneofBool=${this.oneofBool},")
        }

        if (presenceMask[PresenceIndices.oneofUint64]) {
            builder.appendLine("${nextIndentString}oneofUint64=${this.oneofUint64},")
        }

        if (presenceMask[PresenceIndices.oneofFloat]) {
            builder.appendLine("${nextIndentString}oneofFloat=${this.oneofFloat},")
        }

        if (presenceMask[PresenceIndices.oneofDouble]) {
            builder.appendLine("${nextIndentString}oneofDouble=${this.oneofDouble},")
        }

        if (presenceMask[PresenceIndices.oneofEnum]) {
            builder.appendLine("${nextIndentString}oneofEnum=${this.oneofEnum},")
        }

        if (presenceMask[PresenceIndices.oneofNullValue]) {
            builder.appendLine("${nextIndentString}oneofNullValue=${this.oneofNullValue},")
        }

        if (presenceMask[PresenceIndices.optionalBoolWrapper]) {
            builder.appendLine("${nextIndentString}optionalBoolWrapper=${this.optionalBoolWrapper.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}optionalBoolWrapper=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalInt32Wrapper]) {
            builder.appendLine("${nextIndentString}optionalInt32Wrapper=${this.optionalInt32Wrapper.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}optionalInt32Wrapper=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalInt64Wrapper]) {
            builder.appendLine("${nextIndentString}optionalInt64Wrapper=${this.optionalInt64Wrapper.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}optionalInt64Wrapper=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalUint32Wrapper]) {
            builder.appendLine("${nextIndentString}optionalUint32Wrapper=${this.optionalUint32Wrapper.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}optionalUint32Wrapper=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalUint64Wrapper]) {
            builder.appendLine("${nextIndentString}optionalUint64Wrapper=${this.optionalUint64Wrapper.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}optionalUint64Wrapper=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalFloatWrapper]) {
            builder.appendLine("${nextIndentString}optionalFloatWrapper=${this.optionalFloatWrapper.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}optionalFloatWrapper=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalDoubleWrapper]) {
            builder.appendLine("${nextIndentString}optionalDoubleWrapper=${this.optionalDoubleWrapper.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}optionalDoubleWrapper=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalStringWrapper]) {
            builder.appendLine("${nextIndentString}optionalStringWrapper=${this.optionalStringWrapper.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}optionalStringWrapper=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalBytesWrapper]) {
            builder.appendLine("${nextIndentString}optionalBytesWrapper=${this.optionalBytesWrapper.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}optionalBytesWrapper=<unset>,")
        }

        builder.appendLine("${nextIndentString}repeatedBoolWrapper=${this.repeatedBoolWrapper},")
        builder.appendLine("${nextIndentString}repeatedInt32Wrapper=${this.repeatedInt32Wrapper},")
        builder.appendLine("${nextIndentString}repeatedInt64Wrapper=${this.repeatedInt64Wrapper},")
        builder.appendLine("${nextIndentString}repeatedUint32Wrapper=${this.repeatedUint32Wrapper},")
        builder.appendLine("${nextIndentString}repeatedUint64Wrapper=${this.repeatedUint64Wrapper},")
        builder.appendLine("${nextIndentString}repeatedFloatWrapper=${this.repeatedFloatWrapper},")
        builder.appendLine("${nextIndentString}repeatedDoubleWrapper=${this.repeatedDoubleWrapper},")
        builder.appendLine("${nextIndentString}repeatedStringWrapper=${this.repeatedStringWrapper},")
        builder.appendLine("${nextIndentString}repeatedBytesWrapper=${this.repeatedBytesWrapper},")
        if (presenceMask[PresenceIndices.optionalDuration]) {
            builder.appendLine("${nextIndentString}optionalDuration=${this.optionalDuration.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}optionalDuration=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalTimestamp]) {
            builder.appendLine("${nextIndentString}optionalTimestamp=${this.optionalTimestamp.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}optionalTimestamp=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalFieldMask]) {
            builder.appendLine("${nextIndentString}optionalFieldMask=${this.optionalFieldMask.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}optionalFieldMask=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalStruct]) {
            builder.appendLine("${nextIndentString}optionalStruct=${this.optionalStruct.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}optionalStruct=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalAny]) {
            builder.appendLine("${nextIndentString}optionalAny=${this.optionalAny.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}optionalAny=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalValue]) {
            builder.appendLine("${nextIndentString}optionalValue=${this.optionalValue.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}optionalValue=<unset>,")
        }

        builder.appendLine("${nextIndentString}optionalNullValue=${this.optionalNullValue},")
        if (presenceMask[PresenceIndices.optionalEmpty]) {
            builder.appendLine("${nextIndentString}optionalEmpty=${this.optionalEmpty.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}optionalEmpty=<unset>,")
        }

        builder.appendLine("${nextIndentString}repeatedDuration=${this.repeatedDuration},")
        builder.appendLine("${nextIndentString}repeatedTimestamp=${this.repeatedTimestamp},")
        builder.appendLine("${nextIndentString}repeatedFieldmask=${this.repeatedFieldmask},")
        builder.appendLine("${nextIndentString}repeatedStruct=${this.repeatedStruct},")
        builder.appendLine("${nextIndentString}repeatedAny=${this.repeatedAny},")
        builder.appendLine("${nextIndentString}repeatedValue=${this.repeatedValue},")
        builder.appendLine("${nextIndentString}repeatedListValue=${this.repeatedListValue},")
        builder.appendLine("${nextIndentString}repeatedEmpty=${this.repeatedEmpty},")
        builder.appendLine("${nextIndentString}fieldname1=${this.fieldname1},")
        builder.appendLine("${nextIndentString}fieldName2=${this.fieldName2},")
        builder.appendLine("${nextIndentString}_fieldName3=${this._fieldName3},")
        builder.appendLine("${nextIndentString}fieldName4_=${this.fieldName4_},")
        builder.appendLine("${nextIndentString}field0name5=${this.field0name5},")
        builder.appendLine("${nextIndentString}field0Name6=${this.field0Name6},")
        builder.appendLine("${nextIndentString}fieldName7=${this.fieldName7},")
        builder.appendLine("${nextIndentString}fieldName8=${this.fieldName8},")
        builder.appendLine("${nextIndentString}fieldName9=${this.fieldName9},")
        builder.appendLine("${nextIndentString}fieldName10=${this.fieldName10},")
        builder.appendLine("${nextIndentString}fieldNAME11=${this.fieldNAME11},")
        builder.appendLine("${nextIndentString}fieldName12=${this.fieldName12},")
        builder.appendLine("${nextIndentString}__fieldName13=${this.__fieldName13},")
        builder.appendLine("${nextIndentString}__fieldName14=${this.__fieldName14},")
        builder.appendLine("${nextIndentString}fieldName15=${this.fieldName15},")
        builder.appendLine("${nextIndentString}fieldName16=${this.fieldName16},")
        builder.appendLine("${nextIndentString}fieldName17__=${this.fieldName17__},")
        builder.appendLine("${nextIndentString}fieldName18__=${this.fieldName18__},")
        builder.append("${indentString})")
        return builder.toString()
    }

    override fun copyInternal(): TestAllTypesProto3Internal {
        return copyInternal { }
    }

    @InternalRpcApi
    fun copyInternal(body: TestAllTypesProto3Internal.() -> Unit): TestAllTypesProto3Internal {
        val copy = TestAllTypesProto3Internal()
        copy.optionalInt32 = this.optionalInt32
        copy.optionalInt64 = this.optionalInt64
        copy.optionalUint32 = this.optionalUint32
        copy.optionalUint64 = this.optionalUint64
        copy.optionalSint32 = this.optionalSint32
        copy.optionalSint64 = this.optionalSint64
        copy.optionalFixed32 = this.optionalFixed32
        copy.optionalFixed64 = this.optionalFixed64
        copy.optionalSfixed32 = this.optionalSfixed32
        copy.optionalSfixed64 = this.optionalSfixed64
        copy.optionalFloat = this.optionalFloat
        copy.optionalDouble = this.optionalDouble
        copy.optionalBool = this.optionalBool
        copy.optionalString = this.optionalString
        copy.optionalBytes = this.optionalBytes
        if (presenceMask[PresenceIndices.optionalNestedMessage]) {
            copy.optionalNestedMessage = this.optionalNestedMessage.copy()
        }

        if (presenceMask[PresenceIndices.optionalForeignMessage]) {
            copy.optionalForeignMessage = this.optionalForeignMessage.copy()
        }

        copy.optionalNestedEnum = this.optionalNestedEnum
        copy.optionalForeignEnum = this.optionalForeignEnum
        copy.optionalAliasedEnum = this.optionalAliasedEnum
        copy.optionalStringPiece = this.optionalStringPiece
        copy.optionalCord = this.optionalCord
        if (presenceMask[PresenceIndices.recursiveMessage]) {
            copy.recursiveMessage = this.recursiveMessage.copy()
        }

        copy.repeatedInt32 = this.repeatedInt32
        copy.repeatedInt64 = this.repeatedInt64
        copy.repeatedUint32 = this.repeatedUint32
        copy.repeatedUint64 = this.repeatedUint64
        copy.repeatedSint32 = this.repeatedSint32
        copy.repeatedSint64 = this.repeatedSint64
        copy.repeatedFixed32 = this.repeatedFixed32
        copy.repeatedFixed64 = this.repeatedFixed64
        copy.repeatedSfixed32 = this.repeatedSfixed32
        copy.repeatedSfixed64 = this.repeatedSfixed64
        copy.repeatedFloat = this.repeatedFloat
        copy.repeatedDouble = this.repeatedDouble
        copy.repeatedBool = this.repeatedBool
        copy.repeatedString = this.repeatedString.map { it }
        copy.repeatedBytes = this.repeatedBytes.map { it }
        copy.repeatedNestedMessage = this.repeatedNestedMessage.map { it.copy() }
        copy.repeatedForeignMessage = this.repeatedForeignMessage.map { it.copy() }
        copy.repeatedNestedEnum = this.repeatedNestedEnum.map { it }
        copy.repeatedForeignEnum = this.repeatedForeignEnum.map { it }
        copy.repeatedStringPiece = this.repeatedStringPiece.map { it }
        copy.repeatedCord = this.repeatedCord.map { it }
        copy.packedInt32 = this.packedInt32
        copy.packedInt64 = this.packedInt64
        copy.packedUint32 = this.packedUint32
        copy.packedUint64 = this.packedUint64
        copy.packedSint32 = this.packedSint32
        copy.packedSint64 = this.packedSint64
        copy.packedFixed32 = this.packedFixed32
        copy.packedFixed64 = this.packedFixed64
        copy.packedSfixed32 = this.packedSfixed32
        copy.packedSfixed64 = this.packedSfixed64
        copy.packedFloat = this.packedFloat
        copy.packedDouble = this.packedDouble
        copy.packedBool = this.packedBool
        copy.packedNestedEnum = this.packedNestedEnum.map { it }
        copy.unpackedInt32 = this.unpackedInt32
        copy.unpackedInt64 = this.unpackedInt64
        copy.unpackedUint32 = this.unpackedUint32
        copy.unpackedUint64 = this.unpackedUint64
        copy.unpackedSint32 = this.unpackedSint32
        copy.unpackedSint64 = this.unpackedSint64
        copy.unpackedFixed32 = this.unpackedFixed32
        copy.unpackedFixed64 = this.unpackedFixed64
        copy.unpackedSfixed32 = this.unpackedSfixed32
        copy.unpackedSfixed64 = this.unpackedSfixed64
        copy.unpackedFloat = this.unpackedFloat
        copy.unpackedDouble = this.unpackedDouble
        copy.unpackedBool = this.unpackedBool
        copy.unpackedNestedEnum = this.unpackedNestedEnum.map { it }
        copy.mapInt32Int32 = this.mapInt32Int32.mapValues { it.value }
        copy.mapInt64Int64 = this.mapInt64Int64.mapValues { it.value }
        copy.mapUint32Uint32 = this.mapUint32Uint32.mapValues { it.value }
        copy.mapUint64Uint64 = this.mapUint64Uint64.mapValues { it.value }
        copy.mapSint32Sint32 = this.mapSint32Sint32.mapValues { it.value }
        copy.mapSint64Sint64 = this.mapSint64Sint64.mapValues { it.value }
        copy.mapFixed32Fixed32 = this.mapFixed32Fixed32.mapValues { it.value }
        copy.mapFixed64Fixed64 = this.mapFixed64Fixed64.mapValues { it.value }
        copy.mapSfixed32Sfixed32 = this.mapSfixed32Sfixed32.mapValues { it.value }
        copy.mapSfixed64Sfixed64 = this.mapSfixed64Sfixed64.mapValues { it.value }
        copy.mapInt32Float = this.mapInt32Float.mapValues { it.value }
        copy.mapInt32Double = this.mapInt32Double.mapValues { it.value }
        copy.mapBoolBool = this.mapBoolBool.mapValues { it.value }
        copy.mapStringString = this.mapStringString.mapValues { it.value }
        copy.mapStringBytes = this.mapStringBytes.mapValues { it.value }
        copy.mapStringNestedMessage = this.mapStringNestedMessage.mapValues { it.value.copy() }
        copy.mapStringForeignMessage = this.mapStringForeignMessage.mapValues { it.value.copy() }
        copy.mapStringNestedEnum = this.mapStringNestedEnum.mapValues { it.value }
        copy.mapStringForeignEnum = this.mapStringForeignEnum.mapValues { it.value }
        if (presenceMask[PresenceIndices.oneofUint32]) {
            copy.oneofUint32 = this.oneofUint32
        }

        if (presenceMask[PresenceIndices.oneofNestedMessage]) {
            copy.oneofNestedMessage = this.oneofNestedMessage.copy()
        }

        if (presenceMask[PresenceIndices.oneofString]) {
            copy.oneofString = this.oneofString
        }

        if (presenceMask[PresenceIndices.oneofBytes]) {
            copy.oneofBytes = this.oneofBytes
        }

        if (presenceMask[PresenceIndices.oneofBool]) {
            copy.oneofBool = this.oneofBool
        }

        if (presenceMask[PresenceIndices.oneofUint64]) {
            copy.oneofUint64 = this.oneofUint64
        }

        if (presenceMask[PresenceIndices.oneofFloat]) {
            copy.oneofFloat = this.oneofFloat
        }

        if (presenceMask[PresenceIndices.oneofDouble]) {
            copy.oneofDouble = this.oneofDouble
        }

        if (presenceMask[PresenceIndices.oneofEnum]) {
            copy.oneofEnum = this.oneofEnum
        }

        if (presenceMask[PresenceIndices.oneofNullValue]) {
            copy.oneofNullValue = this.oneofNullValue
        }

        if (presenceMask[PresenceIndices.optionalBoolWrapper]) {
            copy.optionalBoolWrapper = this.optionalBoolWrapper.copy()
        }

        if (presenceMask[PresenceIndices.optionalInt32Wrapper]) {
            copy.optionalInt32Wrapper = this.optionalInt32Wrapper.copy()
        }

        if (presenceMask[PresenceIndices.optionalInt64Wrapper]) {
            copy.optionalInt64Wrapper = this.optionalInt64Wrapper.copy()
        }

        if (presenceMask[PresenceIndices.optionalUint32Wrapper]) {
            copy.optionalUint32Wrapper = this.optionalUint32Wrapper.copy()
        }

        if (presenceMask[PresenceIndices.optionalUint64Wrapper]) {
            copy.optionalUint64Wrapper = this.optionalUint64Wrapper.copy()
        }

        if (presenceMask[PresenceIndices.optionalFloatWrapper]) {
            copy.optionalFloatWrapper = this.optionalFloatWrapper.copy()
        }

        if (presenceMask[PresenceIndices.optionalDoubleWrapper]) {
            copy.optionalDoubleWrapper = this.optionalDoubleWrapper.copy()
        }

        if (presenceMask[PresenceIndices.optionalStringWrapper]) {
            copy.optionalStringWrapper = this.optionalStringWrapper.copy()
        }

        if (presenceMask[PresenceIndices.optionalBytesWrapper]) {
            copy.optionalBytesWrapper = this.optionalBytesWrapper.copy()
        }

        copy.repeatedBoolWrapper = this.repeatedBoolWrapper.map { it.copy() }
        copy.repeatedInt32Wrapper = this.repeatedInt32Wrapper.map { it.copy() }
        copy.repeatedInt64Wrapper = this.repeatedInt64Wrapper.map { it.copy() }
        copy.repeatedUint32Wrapper = this.repeatedUint32Wrapper.map { it.copy() }
        copy.repeatedUint64Wrapper = this.repeatedUint64Wrapper.map { it.copy() }
        copy.repeatedFloatWrapper = this.repeatedFloatWrapper.map { it.copy() }
        copy.repeatedDoubleWrapper = this.repeatedDoubleWrapper.map { it.copy() }
        copy.repeatedStringWrapper = this.repeatedStringWrapper.map { it.copy() }
        copy.repeatedBytesWrapper = this.repeatedBytesWrapper.map { it.copy() }
        if (presenceMask[PresenceIndices.optionalDuration]) {
            copy.optionalDuration = this.optionalDuration.copy()
        }

        if (presenceMask[PresenceIndices.optionalTimestamp]) {
            copy.optionalTimestamp = this.optionalTimestamp.copy()
        }

        if (presenceMask[PresenceIndices.optionalFieldMask]) {
            copy.optionalFieldMask = this.optionalFieldMask.copy()
        }

        if (presenceMask[PresenceIndices.optionalStruct]) {
            copy.optionalStruct = this.optionalStruct.copy()
        }

        if (presenceMask[PresenceIndices.optionalAny]) {
            copy.optionalAny = this.optionalAny.copy()
        }

        if (presenceMask[PresenceIndices.optionalValue]) {
            copy.optionalValue = this.optionalValue.copy()
        }

        copy.optionalNullValue = this.optionalNullValue
        if (presenceMask[PresenceIndices.optionalEmpty]) {
            copy.optionalEmpty = this.optionalEmpty.copy()
        }

        copy.repeatedDuration = this.repeatedDuration.map { it.copy() }
        copy.repeatedTimestamp = this.repeatedTimestamp.map { it.copy() }
        copy.repeatedFieldmask = this.repeatedFieldmask.map { it.copy() }
        copy.repeatedStruct = this.repeatedStruct.map { it.copy() }
        copy.repeatedAny = this.repeatedAny.map { it.copy() }
        copy.repeatedValue = this.repeatedValue.map { it.copy() }
        copy.repeatedListValue = this.repeatedListValue.map { it.copy() }
        copy.repeatedEmpty = this.repeatedEmpty.map { it.copy() }
        copy.fieldname1 = this.fieldname1
        copy.fieldName2 = this.fieldName2
        copy._fieldName3 = this._fieldName3
        copy.fieldName4_ = this.fieldName4_
        copy.field0name5 = this.field0name5
        copy.field0Name6 = this.field0Name6
        copy.fieldName7 = this.fieldName7
        copy.fieldName8 = this.fieldName8
        copy.fieldName9 = this.fieldName9
        copy.fieldName10 = this.fieldName10
        copy.fieldNAME11 = this.fieldNAME11
        copy.fieldName12 = this.fieldName12
        copy.__fieldName13 = this.__fieldName13
        copy.__fieldName14 = this.__fieldName14
        copy.fieldName15 = this.fieldName15
        copy.fieldName16 = this.fieldName16
        copy.fieldName17__ = this.fieldName17__
        copy.fieldName18__ = this.fieldName18__
        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    class NestedMessageInternal: TestAllTypesProto3.NestedMessage.Builder, InternalMessage(fieldsWithPresence = 1) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val corecursive: Int = 0
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __aDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
        override var a: Int by __aDelegate
        internal val __corecursiveDelegate: MsgFieldDelegate<TestAllTypesProto3> = MsgFieldDelegate(PresenceIndices.corecursive) { TestAllTypesProto3Internal.DEFAULT }
        override var corecursive: TestAllTypesProto3 by __corecursiveDelegate

        override fun clearCorecursive() {
            __corecursiveDelegate.clearField(this)
        }

        private val _owner: NestedMessageInternal = this

        @InternalRpcApi
        val _presence: TestAllTypesProto3Presence.NestedMessage = object : TestAllTypesProto3Presence.NestedMessage, InternalPresenceObject {
            override val _message: NestedMessageInternal get() = _owner

            override val hasCorecursive: Boolean get() = presenceMask[PresenceIndices.corecursive]
        }

        override fun hashCode(): Int {
            var result = this.a.hashCode()
            result = 31 * result + if (presenceMask[PresenceIndices.corecursive]) this.corecursive.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as NestedMessageInternal
            if (presenceMask != other.presenceMask) return false
            if (this.a != other.a) return false
            return !presenceMask[PresenceIndices.corecursive] || this.corecursive == other.corecursive
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto3.NestedMessage(")
            builder.appendLine("${nextIndentString}a=${this.a},")
            if (presenceMask[PresenceIndices.corecursive]) {
                builder.appendLine("${nextIndentString}corecursive=${this.corecursive.asInternal().asString(indent = indent + 4)},")
            } else {
                builder.appendLine("${nextIndentString}corecursive=<unset>,")
            }

            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): NestedMessageInternal {
            return copyInternal { }
        }

        @InternalRpcApi
        fun copyInternal(body: NestedMessageInternal.() -> Unit): NestedMessageInternal {
            val copy = NestedMessageInternal()
            copy.a = this.a
            if (presenceMask[PresenceIndices.corecursive]) {
                copy.corecursive = this.corecursive.copy()
            }

            copy.apply(body)
            this._unknownFields.copyTo(copy._unknownFields)
            return copy
        }

        @InternalRpcApi
        object CODEC: ProtoMessageCodec<TestAllTypesProto3.NestedMessage, NestedMessageInternal>() {
            override fun asInternal(
                value: TestAllTypesProto3.NestedMessage,
            ): NestedMessageInternal {
                return value.asInternal()
            }

            override fun newInternal(): NestedMessageInternal {
                return NestedMessageInternal()
            }

            override fun encodeWith(
                message: NestedMessageInternal,
                encoder: WireEncoder,
                config: ProtoConfig?,
            ) {
                message.encodeWith(encoder, config)
            }

            override fun decodeWith(
                message: NestedMessageInternal,
                decoder: WireDecoder,
                config: ProtoConfig?,
            ) {
                NestedMessageInternal.decodeWith(message, decoder, config)
            }
        }

        @InternalRpcApi
        object MARSHALLER: ProtoGrpcMarshaller<TestAllTypesProto3.NestedMessage>(CODEC)

        @InternalRpcApi
        object DESCRIPTOR: ProtoDescriptor<TestAllTypesProto3.NestedMessage> {
            override val fullName: String = "protobuf_test_messages.editions.proto3.TestAllTypesProto3.NestedMessage"

            override val codec: ProtoMessageCodec<TestAllTypesProto3.NestedMessage, *> get() = CODEC
        }

        @InternalRpcApi
        companion object {
            val DEFAULT: TestAllTypesProto3.NestedMessage by lazy { NestedMessageInternal() }
        }
    }

    @InternalRpcApi
    class MapInt32Int32EntryInternal: InternalMessage(fieldsWithPresence = 0) {
        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
        var key: Int by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
        var value: Int by __valueDelegate

        override fun hashCode(): Int {
            var result = this.key.hashCode()
            result = 31 * result + this.value.hashCode()
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapInt32Int32EntryInternal
            if (this.key != other.key) return false
            return this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto3.MapInt32Int32Entry(")
            builder.appendLine("${nextIndentString}key=${this.key},")
            builder.appendLine("${nextIndentString}value=${this.value},")
            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): MapInt32Int32EntryInternal {
            return this
        }

        @InternalRpcApi
        companion object
    }

    @InternalRpcApi
    class MapInt64Int64EntryInternal: InternalMessage(fieldsWithPresence = 0) {
        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<Long> = MsgFieldDelegate { 0L }
        var key: Long by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<Long> = MsgFieldDelegate { 0L }
        var value: Long by __valueDelegate

        override fun hashCode(): Int {
            var result = this.key.hashCode()
            result = 31 * result + this.value.hashCode()
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapInt64Int64EntryInternal
            if (this.key != other.key) return false
            return this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto3.MapInt64Int64Entry(")
            builder.appendLine("${nextIndentString}key=${this.key},")
            builder.appendLine("${nextIndentString}value=${this.value},")
            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): MapInt64Int64EntryInternal {
            return this
        }

        @InternalRpcApi
        companion object
    }

    @InternalRpcApi
    class MapUint32Uint32EntryInternal: InternalMessage(fieldsWithPresence = 0) {
        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<UInt> = MsgFieldDelegate { 0u }
        var key: UInt by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<UInt> = MsgFieldDelegate { 0u }
        var value: UInt by __valueDelegate

        override fun hashCode(): Int {
            var result = this.key.hashCode()
            result = 31 * result + this.value.hashCode()
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapUint32Uint32EntryInternal
            if (this.key != other.key) return false
            return this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto3.MapUint32Uint32Entry(")
            builder.appendLine("${nextIndentString}key=${this.key},")
            builder.appendLine("${nextIndentString}value=${this.value},")
            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): MapUint32Uint32EntryInternal {
            return this
        }

        @InternalRpcApi
        companion object
    }

    @InternalRpcApi
    class MapUint64Uint64EntryInternal: InternalMessage(fieldsWithPresence = 0) {
        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<ULong> = MsgFieldDelegate { 0uL }
        var key: ULong by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<ULong> = MsgFieldDelegate { 0uL }
        var value: ULong by __valueDelegate

        override fun hashCode(): Int {
            var result = this.key.hashCode()
            result = 31 * result + this.value.hashCode()
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapUint64Uint64EntryInternal
            if (this.key != other.key) return false
            return this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto3.MapUint64Uint64Entry(")
            builder.appendLine("${nextIndentString}key=${this.key},")
            builder.appendLine("${nextIndentString}value=${this.value},")
            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): MapUint64Uint64EntryInternal {
            return this
        }

        @InternalRpcApi
        companion object
    }

    @InternalRpcApi
    class MapSint32Sint32EntryInternal: InternalMessage(fieldsWithPresence = 0) {
        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
        var key: Int by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
        var value: Int by __valueDelegate

        override fun hashCode(): Int {
            var result = this.key.hashCode()
            result = 31 * result + this.value.hashCode()
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapSint32Sint32EntryInternal
            if (this.key != other.key) return false
            return this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto3.MapSint32Sint32Entry(")
            builder.appendLine("${nextIndentString}key=${this.key},")
            builder.appendLine("${nextIndentString}value=${this.value},")
            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): MapSint32Sint32EntryInternal {
            return this
        }

        @InternalRpcApi
        companion object
    }

    @InternalRpcApi
    class MapSint64Sint64EntryInternal: InternalMessage(fieldsWithPresence = 0) {
        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<Long> = MsgFieldDelegate { 0L }
        var key: Long by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<Long> = MsgFieldDelegate { 0L }
        var value: Long by __valueDelegate

        override fun hashCode(): Int {
            var result = this.key.hashCode()
            result = 31 * result + this.value.hashCode()
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapSint64Sint64EntryInternal
            if (this.key != other.key) return false
            return this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto3.MapSint64Sint64Entry(")
            builder.appendLine("${nextIndentString}key=${this.key},")
            builder.appendLine("${nextIndentString}value=${this.value},")
            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): MapSint64Sint64EntryInternal {
            return this
        }

        @InternalRpcApi
        companion object
    }

    @InternalRpcApi
    class MapFixed32Fixed32EntryInternal: InternalMessage(fieldsWithPresence = 0) {
        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<UInt> = MsgFieldDelegate { 0u }
        var key: UInt by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<UInt> = MsgFieldDelegate { 0u }
        var value: UInt by __valueDelegate

        override fun hashCode(): Int {
            var result = this.key.hashCode()
            result = 31 * result + this.value.hashCode()
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapFixed32Fixed32EntryInternal
            if (this.key != other.key) return false
            return this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto3.MapFixed32Fixed32Entry(")
            builder.appendLine("${nextIndentString}key=${this.key},")
            builder.appendLine("${nextIndentString}value=${this.value},")
            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): MapFixed32Fixed32EntryInternal {
            return this
        }

        @InternalRpcApi
        companion object
    }

    @InternalRpcApi
    class MapFixed64Fixed64EntryInternal: InternalMessage(fieldsWithPresence = 0) {
        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<ULong> = MsgFieldDelegate { 0uL }
        var key: ULong by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<ULong> = MsgFieldDelegate { 0uL }
        var value: ULong by __valueDelegate

        override fun hashCode(): Int {
            var result = this.key.hashCode()
            result = 31 * result + this.value.hashCode()
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapFixed64Fixed64EntryInternal
            if (this.key != other.key) return false
            return this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto3.MapFixed64Fixed64Entry(")
            builder.appendLine("${nextIndentString}key=${this.key},")
            builder.appendLine("${nextIndentString}value=${this.value},")
            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): MapFixed64Fixed64EntryInternal {
            return this
        }

        @InternalRpcApi
        companion object
    }

    @InternalRpcApi
    class MapSfixed32Sfixed32EntryInternal: InternalMessage(fieldsWithPresence = 0) {
        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
        var key: Int by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
        var value: Int by __valueDelegate

        override fun hashCode(): Int {
            var result = this.key.hashCode()
            result = 31 * result + this.value.hashCode()
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapSfixed32Sfixed32EntryInternal
            if (this.key != other.key) return false
            return this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto3.MapSfixed32Sfixed32Entry(")
            builder.appendLine("${nextIndentString}key=${this.key},")
            builder.appendLine("${nextIndentString}value=${this.value},")
            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): MapSfixed32Sfixed32EntryInternal {
            return this
        }

        @InternalRpcApi
        companion object
    }

    @InternalRpcApi
    class MapSfixed64Sfixed64EntryInternal: InternalMessage(fieldsWithPresence = 0) {
        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<Long> = MsgFieldDelegate { 0L }
        var key: Long by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<Long> = MsgFieldDelegate { 0L }
        var value: Long by __valueDelegate

        override fun hashCode(): Int {
            var result = this.key.hashCode()
            result = 31 * result + this.value.hashCode()
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapSfixed64Sfixed64EntryInternal
            if (this.key != other.key) return false
            return this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto3.MapSfixed64Sfixed64Entry(")
            builder.appendLine("${nextIndentString}key=${this.key},")
            builder.appendLine("${nextIndentString}value=${this.value},")
            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): MapSfixed64Sfixed64EntryInternal {
            return this
        }

        @InternalRpcApi
        companion object
    }

    @InternalRpcApi
    class MapInt32FloatEntryInternal: InternalMessage(fieldsWithPresence = 0) {
        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
        var key: Int by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<Float> = MsgFieldDelegate { 0.0f }
        var value: Float by __valueDelegate

        override fun hashCode(): Int {
            var result = this.key.hashCode()
            result = 31 * result + this.value.toBits().hashCode()
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapInt32FloatEntryInternal
            if (this.key != other.key) return false
            return this.value.toBits() == other.value.toBits()
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto3.MapInt32FloatEntry(")
            builder.appendLine("${nextIndentString}key=${this.key},")
            builder.appendLine("${nextIndentString}value=${this.value},")
            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): MapInt32FloatEntryInternal {
            return this
        }

        @InternalRpcApi
        companion object
    }

    @InternalRpcApi
    class MapInt32DoubleEntryInternal: InternalMessage(fieldsWithPresence = 0) {
        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
        var key: Int by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<Double> = MsgFieldDelegate { 0.0 }
        var value: Double by __valueDelegate

        override fun hashCode(): Int {
            var result = this.key.hashCode()
            result = 31 * result + this.value.toBits().hashCode()
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapInt32DoubleEntryInternal
            if (this.key != other.key) return false
            return this.value.toBits() == other.value.toBits()
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto3.MapInt32DoubleEntry(")
            builder.appendLine("${nextIndentString}key=${this.key},")
            builder.appendLine("${nextIndentString}value=${this.value},")
            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): MapInt32DoubleEntryInternal {
            return this
        }

        @InternalRpcApi
        companion object
    }

    @InternalRpcApi
    class MapBoolBoolEntryInternal: InternalMessage(fieldsWithPresence = 0) {
        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<Boolean> = MsgFieldDelegate { false }
        var key: Boolean by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<Boolean> = MsgFieldDelegate { false }
        var value: Boolean by __valueDelegate

        override fun hashCode(): Int {
            var result = this.key.hashCode()
            result = 31 * result + this.value.hashCode()
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapBoolBoolEntryInternal
            if (this.key != other.key) return false
            return this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto3.MapBoolBoolEntry(")
            builder.appendLine("${nextIndentString}key=${this.key},")
            builder.appendLine("${nextIndentString}value=${this.value},")
            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): MapBoolBoolEntryInternal {
            return this
        }

        @InternalRpcApi
        companion object
    }

    @InternalRpcApi
    class MapStringStringEntryInternal: InternalMessage(fieldsWithPresence = 0) {
        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<String> = MsgFieldDelegate { "" }
        var key: String by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<String> = MsgFieldDelegate { "" }
        var value: String by __valueDelegate

        override fun hashCode(): Int {
            var result = this.key.hashCode()
            result = 31 * result + this.value.hashCode()
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapStringStringEntryInternal
            if (this.key != other.key) return false
            return this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto3.MapStringStringEntry(")
            builder.appendLine("${nextIndentString}key=${this.key},")
            builder.appendLine("${nextIndentString}value=${this.value},")
            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): MapStringStringEntryInternal {
            return this
        }

        @InternalRpcApi
        companion object
    }

    @InternalRpcApi
    class MapStringBytesEntryInternal: InternalMessage(fieldsWithPresence = 0) {
        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<String> = MsgFieldDelegate { "" }
        var key: String by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<ByteString> = MsgFieldDelegate { ByteString() }
        var value: ByteString by __valueDelegate

        override fun hashCode(): Int {
            var result = this.key.hashCode()
            result = 31 * result + this.value.hashCode()
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapStringBytesEntryInternal
            if (this.key != other.key) return false
            return this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto3.MapStringBytesEntry(")
            builder.appendLine("${nextIndentString}key=${this.key},")
            builder.appendLine("${nextIndentString}value=${this.value.protoToString()},")
            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): MapStringBytesEntryInternal {
            return this
        }

        @InternalRpcApi
        companion object
    }

    @InternalRpcApi
    class MapStringNestedMessageEntryInternal: InternalMessage(fieldsWithPresence = 1) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val value: Int = 0
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<String> = MsgFieldDelegate { "" }
        var key: String by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<TestAllTypesProto3.NestedMessage> = MsgFieldDelegate(PresenceIndices.value) { NestedMessageInternal.DEFAULT }
        var value: TestAllTypesProto3.NestedMessage by __valueDelegate

        override fun hashCode(): Int {
            var result = this.key.hashCode()
            result = 31 * result + if (presenceMask[PresenceIndices.value]) this.value.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapStringNestedMessageEntryInternal
            if (presenceMask != other.presenceMask) return false
            if (this.key != other.key) return false
            return !presenceMask[PresenceIndices.value] || this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto3.MapStringNestedMessageEntry(")
            builder.appendLine("${nextIndentString}key=${this.key},")
            if (presenceMask[PresenceIndices.value]) {
                builder.appendLine("${nextIndentString}value=${this.value.asInternal().asString(indent = indent + 4)},")
            } else {
                builder.appendLine("${nextIndentString}value=<unset>,")
            }

            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): MapStringNestedMessageEntryInternal {
            return this
        }

        @InternalRpcApi
        companion object
    }

    @InternalRpcApi
    class MapStringForeignMessageEntryInternal: InternalMessage(fieldsWithPresence = 1) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val value: Int = 0
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<String> = MsgFieldDelegate { "" }
        var key: String by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<ForeignMessage> = MsgFieldDelegate(PresenceIndices.value) { ForeignMessageInternal.DEFAULT }
        var value: ForeignMessage by __valueDelegate

        override fun hashCode(): Int {
            var result = this.key.hashCode()
            result = 31 * result + if (presenceMask[PresenceIndices.value]) this.value.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapStringForeignMessageEntryInternal
            if (presenceMask != other.presenceMask) return false
            if (this.key != other.key) return false
            return !presenceMask[PresenceIndices.value] || this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto3.MapStringForeignMessageEntry(")
            builder.appendLine("${nextIndentString}key=${this.key},")
            if (presenceMask[PresenceIndices.value]) {
                builder.appendLine("${nextIndentString}value=${this.value.asInternal().asString(indent = indent + 4)},")
            } else {
                builder.appendLine("${nextIndentString}value=<unset>,")
            }

            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): MapStringForeignMessageEntryInternal {
            return this
        }

        @InternalRpcApi
        companion object
    }

    @InternalRpcApi
    class MapStringNestedEnumEntryInternal: InternalMessage(fieldsWithPresence = 0) {
        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<String> = MsgFieldDelegate { "" }
        var key: String by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<TestAllTypesProto3.NestedEnum> = MsgFieldDelegate { TestAllTypesProto3.NestedEnum.FOO }
        var value: TestAllTypesProto3.NestedEnum by __valueDelegate

        override fun hashCode(): Int {
            var result = this.key.hashCode()
            result = 31 * result + this.value.hashCode()
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapStringNestedEnumEntryInternal
            if (this.key != other.key) return false
            return this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto3.MapStringNestedEnumEntry(")
            builder.appendLine("${nextIndentString}key=${this.key},")
            builder.appendLine("${nextIndentString}value=${this.value},")
            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): MapStringNestedEnumEntryInternal {
            return this
        }

        @InternalRpcApi
        companion object
    }

    @InternalRpcApi
    class MapStringForeignEnumEntryInternal: InternalMessage(fieldsWithPresence = 0) {
        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<String> = MsgFieldDelegate { "" }
        var key: String by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<ForeignEnum> = MsgFieldDelegate { ForeignEnum.FOREIGN_FOO }
        var value: ForeignEnum by __valueDelegate

        override fun hashCode(): Int {
            var result = this.key.hashCode()
            result = 31 * result + this.value.hashCode()
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapStringForeignEnumEntryInternal
            if (this.key != other.key) return false
            return this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto3.MapStringForeignEnumEntry(")
            builder.appendLine("${nextIndentString}key=${this.key},")
            builder.appendLine("${nextIndentString}value=${this.value},")
            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): MapStringForeignEnumEntryInternal {
            return this
        }

        @InternalRpcApi
        companion object
    }

    @InternalRpcApi
    object CODEC: ProtoMessageCodec<TestAllTypesProto3, TestAllTypesProto3Internal>() {
        override fun asInternal(value: TestAllTypesProto3): TestAllTypesProto3Internal {
            return value.asInternal()
        }

        override fun newInternal(): TestAllTypesProto3Internal {
            return TestAllTypesProto3Internal()
        }

        override fun encodeWith(
            message: TestAllTypesProto3Internal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        override fun decodeWith(
            message: TestAllTypesProto3Internal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            TestAllTypesProto3Internal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    object MARSHALLER: ProtoGrpcMarshaller<TestAllTypesProto3>(CODEC)

    @InternalRpcApi
    object DESCRIPTOR: ProtoDescriptor<TestAllTypesProto3> {
        override val fullName: String = "protobuf_test_messages.editions.proto3.TestAllTypesProto3"

        override val codec: ProtoMessageCodec<TestAllTypesProto3, *> get() = CODEC
    }

    @InternalRpcApi
    companion object {
        val DEFAULT: TestAllTypesProto3 by lazy { TestAllTypesProto3Internal() }
    }
}

@InternalRpcApi
class ForeignMessageInternal: ForeignMessage.Builder, InternalMessage(fieldsWithPresence = 0) {
    @InternalRpcApi
    override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    override val _unknownFields: Buffer = Buffer()

    internal val __cDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
    override var c: Int by __cDelegate

    override fun hashCode(): Int {
        var result = this.c.hashCode()
        return result
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as ForeignMessageInternal
        return this.c == other.c
    }

    override fun toString(): String {
        return asString()
    }

    fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val nextIndentString = " ".repeat(indent + 4)
        val builder = StringBuilder()
        builder.appendLine("ForeignMessage(")
        builder.appendLine("${nextIndentString}c=${this.c},")
        builder.append("${indentString})")
        return builder.toString()
    }

    override fun copyInternal(): ForeignMessageInternal {
        return copyInternal { }
    }

    @InternalRpcApi
    fun copyInternal(body: ForeignMessageInternal.() -> Unit): ForeignMessageInternal {
        val copy = ForeignMessageInternal()
        copy.c = this.c
        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    object CODEC: ProtoMessageCodec<ForeignMessage, ForeignMessageInternal>() {
        override fun asInternal(value: ForeignMessage): ForeignMessageInternal {
            return value.asInternal()
        }

        override fun newInternal(): ForeignMessageInternal {
            return ForeignMessageInternal()
        }

        override fun encodeWith(
            message: ForeignMessageInternal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        override fun decodeWith(
            message: ForeignMessageInternal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            ForeignMessageInternal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    object MARSHALLER: ProtoGrpcMarshaller<ForeignMessage>(CODEC)

    @InternalRpcApi
    object DESCRIPTOR: ProtoDescriptor<ForeignMessage> {
        override val fullName: String = "protobuf_test_messages.editions.proto3.ForeignMessage"

        override val codec: ProtoMessageCodec<ForeignMessage, *> get() = CODEC
    }

    @InternalRpcApi
    companion object {
        val DEFAULT: ForeignMessage by lazy { ForeignMessageInternal() }
    }
}

@InternalRpcApi
class NullHypothesisProto3Internal: NullHypothesisProto3.Builder, InternalMessage(fieldsWithPresence = 0) {
    @InternalRpcApi
    override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    override val _unknownFields: Buffer = Buffer()

    override fun hashCode(): Int {
        var result = this::class.hashCode()
        return result
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as NullHypothesisProto3Internal
        return true
    }

    override fun toString(): String {
        return asString()
    }

    fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val builder = StringBuilder()
        builder.appendLine("NullHypothesisProto3(")
        builder.append("${indentString})")
        return builder.toString()
    }

    override fun copyInternal(): NullHypothesisProto3Internal {
        return copyInternal { }
    }

    @InternalRpcApi
    fun copyInternal(body: NullHypothesisProto3Internal.() -> Unit): NullHypothesisProto3Internal {
        val copy = NullHypothesisProto3Internal()
        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    object CODEC: ProtoMessageCodec<NullHypothesisProto3, NullHypothesisProto3Internal>() {
        override fun asInternal(value: NullHypothesisProto3): NullHypothesisProto3Internal {
            return value.asInternal()
        }

        override fun newInternal(): NullHypothesisProto3Internal {
            return NullHypothesisProto3Internal()
        }

        override fun encodeWith(
            message: NullHypothesisProto3Internal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        override fun decodeWith(
            message: NullHypothesisProto3Internal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            NullHypothesisProto3Internal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    object MARSHALLER: ProtoGrpcMarshaller<NullHypothesisProto3>(CODEC)

    @InternalRpcApi
    object DESCRIPTOR: ProtoDescriptor<NullHypothesisProto3> {
        override val fullName: String = "protobuf_test_messages.editions.proto3.NullHypothesisProto3"

        override val codec: ProtoMessageCodec<NullHypothesisProto3, *> get() = CODEC
    }

    @InternalRpcApi
    companion object {
        val DEFAULT: NullHypothesisProto3 by lazy { NullHypothesisProto3Internal() }
    }
}

@InternalRpcApi
class EnumOnlyProto3Internal: EnumOnlyProto3.Builder, InternalMessage(fieldsWithPresence = 0) {
    @InternalRpcApi
    override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    override val _unknownFields: Buffer = Buffer()

    override fun hashCode(): Int {
        var result = this::class.hashCode()
        return result
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as EnumOnlyProto3Internal
        return true
    }

    override fun toString(): String {
        return asString()
    }

    fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val builder = StringBuilder()
        builder.appendLine("EnumOnlyProto3(")
        builder.append("${indentString})")
        return builder.toString()
    }

    override fun copyInternal(): EnumOnlyProto3Internal {
        return copyInternal { }
    }

    @InternalRpcApi
    fun copyInternal(body: EnumOnlyProto3Internal.() -> Unit): EnumOnlyProto3Internal {
        val copy = EnumOnlyProto3Internal()
        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    object CODEC: ProtoMessageCodec<EnumOnlyProto3, EnumOnlyProto3Internal>() {
        override fun asInternal(value: EnumOnlyProto3): EnumOnlyProto3Internal {
            return value.asInternal()
        }

        override fun newInternal(): EnumOnlyProto3Internal {
            return EnumOnlyProto3Internal()
        }

        override fun encodeWith(
            message: EnumOnlyProto3Internal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        override fun decodeWith(
            message: EnumOnlyProto3Internal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            EnumOnlyProto3Internal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    object MARSHALLER: ProtoGrpcMarshaller<EnumOnlyProto3>(CODEC)

    @InternalRpcApi
    object DESCRIPTOR: ProtoDescriptor<EnumOnlyProto3> {
        override val fullName: String = "protobuf_test_messages.editions.proto3.EnumOnlyProto3"

        override val codec: ProtoMessageCodec<EnumOnlyProto3, *> get() = CODEC
    }

    @InternalRpcApi
    companion object {
        val DEFAULT: EnumOnlyProto3 by lazy { EnumOnlyProto3Internal() }
    }
}

private object TestAllTypesProto3InternalTags {
    const val OPTIONAL_INT32: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val OPTIONAL_INT64: Int = (2 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val OPTIONAL_UINT32: Int = (3 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val OPTIONAL_UINT64: Int = (4 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val OPTIONAL_SINT32: Int = (5 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val OPTIONAL_SINT64: Int = (6 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val OPTIONAL_FIXED32: Int = (7 shl WireTag.TYPE_BITS) or WireType.FIXED32
    const val OPTIONAL_FIXED64: Int = (8 shl WireTag.TYPE_BITS) or WireType.FIXED64
    const val OPTIONAL_SFIXED32: Int = (9 shl WireTag.TYPE_BITS) or WireType.FIXED32
    const val OPTIONAL_SFIXED64: Int = (10 shl WireTag.TYPE_BITS) or WireType.FIXED64
    const val OPTIONAL_FLOAT: Int = (11 shl WireTag.TYPE_BITS) or WireType.FIXED32
    const val OPTIONAL_DOUBLE: Int = (12 shl WireTag.TYPE_BITS) or WireType.FIXED64
    const val OPTIONAL_BOOL: Int = (13 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val OPTIONAL_STRING: Int = (14 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val OPTIONAL_BYTES: Int = (15 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val OPTIONAL_NESTED_MESSAGE: Int = (18 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val OPTIONAL_FOREIGN_MESSAGE: Int = (19 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val OPTIONAL_NESTED_ENUM: Int = (21 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val OPTIONAL_FOREIGN_ENUM: Int = (22 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val OPTIONAL_ALIASED_ENUM: Int = (23 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val OPTIONAL_STRING_PIECE: Int = (24 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val OPTIONAL_CORD: Int = (25 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val RECURSIVE_MESSAGE: Int = (27 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_INT32: Int = (31 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val REPEATED_INT32_PACKED: Int = (31 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_INT64: Int = (32 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val REPEATED_INT64_PACKED: Int = (32 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_UINT32: Int = (33 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val REPEATED_UINT32_PACKED: Int = (33 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_UINT64: Int = (34 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val REPEATED_UINT64_PACKED: Int = (34 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_SINT32: Int = (35 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val REPEATED_SINT32_PACKED: Int = (35 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_SINT64: Int = (36 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val REPEATED_SINT64_PACKED: Int = (36 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_FIXED32: Int = (37 shl WireTag.TYPE_BITS) or WireType.FIXED32
    const val REPEATED_FIXED32_PACKED: Int = (37 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_FIXED64: Int = (38 shl WireTag.TYPE_BITS) or WireType.FIXED64
    const val REPEATED_FIXED64_PACKED: Int = (38 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_SFIXED32: Int = (39 shl WireTag.TYPE_BITS) or WireType.FIXED32
    const val REPEATED_SFIXED32_PACKED: Int = (39 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_SFIXED64: Int = (40 shl WireTag.TYPE_BITS) or WireType.FIXED64
    const val REPEATED_SFIXED64_PACKED: Int = (40 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_FLOAT: Int = (41 shl WireTag.TYPE_BITS) or WireType.FIXED32
    const val REPEATED_FLOAT_PACKED: Int = (41 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_DOUBLE: Int = (42 shl WireTag.TYPE_BITS) or WireType.FIXED64
    const val REPEATED_DOUBLE_PACKED: Int = (42 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_BOOL: Int = (43 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val REPEATED_BOOL_PACKED: Int = (43 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_STRING: Int = (44 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_BYTES: Int = (45 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_NESTED_MESSAGE: Int = (48 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_FOREIGN_MESSAGE: Int = (49 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_NESTED_ENUM: Int = (51 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val REPEATED_NESTED_ENUM_PACKED: Int = (51 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_FOREIGN_ENUM: Int = (52 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val REPEATED_FOREIGN_ENUM_PACKED: Int = (52 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_STRING_PIECE: Int = (54 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_CORD: Int = (55 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val PACKED_INT32: Int = (75 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val PACKED_INT32_PACKED: Int = (75 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val PACKED_INT64: Int = (76 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val PACKED_INT64_PACKED: Int = (76 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val PACKED_UINT32: Int = (77 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val PACKED_UINT32_PACKED: Int = (77 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val PACKED_UINT64: Int = (78 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val PACKED_UINT64_PACKED: Int = (78 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val PACKED_SINT32: Int = (79 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val PACKED_SINT32_PACKED: Int = (79 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val PACKED_SINT64: Int = (80 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val PACKED_SINT64_PACKED: Int = (80 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val PACKED_FIXED32: Int = (81 shl WireTag.TYPE_BITS) or WireType.FIXED32
    const val PACKED_FIXED32_PACKED: Int = (81 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val PACKED_FIXED64: Int = (82 shl WireTag.TYPE_BITS) or WireType.FIXED64
    const val PACKED_FIXED64_PACKED: Int = (82 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val PACKED_SFIXED32: Int = (83 shl WireTag.TYPE_BITS) or WireType.FIXED32
    const val PACKED_SFIXED32_PACKED: Int = (83 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val PACKED_SFIXED64: Int = (84 shl WireTag.TYPE_BITS) or WireType.FIXED64
    const val PACKED_SFIXED64_PACKED: Int = (84 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val PACKED_FLOAT: Int = (85 shl WireTag.TYPE_BITS) or WireType.FIXED32
    const val PACKED_FLOAT_PACKED: Int = (85 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val PACKED_DOUBLE: Int = (86 shl WireTag.TYPE_BITS) or WireType.FIXED64
    const val PACKED_DOUBLE_PACKED: Int = (86 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val PACKED_BOOL: Int = (87 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val PACKED_BOOL_PACKED: Int = (87 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val PACKED_NESTED_ENUM: Int = (88 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val PACKED_NESTED_ENUM_PACKED: Int = (88 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val UNPACKED_INT32: Int = (89 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val UNPACKED_INT32_PACKED: Int = (89 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val UNPACKED_INT64: Int = (90 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val UNPACKED_INT64_PACKED: Int = (90 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val UNPACKED_UINT32: Int = (91 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val UNPACKED_UINT32_PACKED: Int = (91 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val UNPACKED_UINT64: Int = (92 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val UNPACKED_UINT64_PACKED: Int = (92 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val UNPACKED_SINT32: Int = (93 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val UNPACKED_SINT32_PACKED: Int = (93 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val UNPACKED_SINT64: Int = (94 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val UNPACKED_SINT64_PACKED: Int = (94 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val UNPACKED_FIXED32: Int = (95 shl WireTag.TYPE_BITS) or WireType.FIXED32
    const val UNPACKED_FIXED32_PACKED: Int = (95 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val UNPACKED_FIXED64: Int = (96 shl WireTag.TYPE_BITS) or WireType.FIXED64
    const val UNPACKED_FIXED64_PACKED: Int = (96 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val UNPACKED_SFIXED32: Int = (97 shl WireTag.TYPE_BITS) or WireType.FIXED32
    const val UNPACKED_SFIXED32_PACKED: Int = (97 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val UNPACKED_SFIXED64: Int = (98 shl WireTag.TYPE_BITS) or WireType.FIXED64
    const val UNPACKED_SFIXED64_PACKED: Int = (98 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val UNPACKED_FLOAT: Int = (99 shl WireTag.TYPE_BITS) or WireType.FIXED32
    const val UNPACKED_FLOAT_PACKED: Int = (99 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val UNPACKED_DOUBLE: Int = (100 shl WireTag.TYPE_BITS) or WireType.FIXED64
    const val UNPACKED_DOUBLE_PACKED: Int = (100 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val UNPACKED_BOOL: Int = (101 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val UNPACKED_BOOL_PACKED: Int = (101 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val UNPACKED_NESTED_ENUM: Int = (102 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val UNPACKED_NESTED_ENUM_PACKED: Int = (102 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val MAP_INT32_INT32: Int = (56 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val MAP_INT64_INT64: Int = (57 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val MAP_UINT32_UINT32: Int = (58 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val MAP_UINT64_UINT64: Int = (59 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val MAP_SINT32_SINT32: Int = (60 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val MAP_SINT64_SINT64: Int = (61 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val MAP_FIXED32_FIXED32: Int = (62 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val MAP_FIXED64_FIXED64: Int = (63 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val MAP_SFIXED32_SFIXED32: Int = (64 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val MAP_SFIXED64_SFIXED64: Int = (65 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val MAP_INT32_FLOAT: Int = (66 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val MAP_INT32_DOUBLE: Int = (67 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val MAP_BOOL_BOOL: Int = (68 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val MAP_STRING_STRING: Int = (69 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val MAP_STRING_BYTES: Int = (70 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val MAP_STRING_NESTED_MESSAGE: Int = (71 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val MAP_STRING_FOREIGN_MESSAGE: Int = (72 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val MAP_STRING_NESTED_ENUM: Int = (73 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val MAP_STRING_FOREIGN_ENUM: Int = (74 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val ONEOF_UINT32: Int = (111 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val ONEOF_NESTED_MESSAGE: Int = (112 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val ONEOF_STRING: Int = (113 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val ONEOF_BYTES: Int = (114 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val ONEOF_BOOL: Int = (115 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val ONEOF_UINT64: Int = (116 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val ONEOF_FLOAT: Int = (117 shl WireTag.TYPE_BITS) or WireType.FIXED32
    const val ONEOF_DOUBLE: Int = (118 shl WireTag.TYPE_BITS) or WireType.FIXED64
    const val ONEOF_ENUM: Int = (119 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val ONEOF_NULL_VALUE: Int = (120 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val OPTIONAL_BOOL_WRAPPER: Int = (201 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val OPTIONAL_INT32_WRAPPER: Int = (202 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val OPTIONAL_INT64_WRAPPER: Int = (203 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val OPTIONAL_UINT32_WRAPPER: Int = (204 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val OPTIONAL_UINT64_WRAPPER: Int = (205 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val OPTIONAL_FLOAT_WRAPPER: Int = (206 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val OPTIONAL_DOUBLE_WRAPPER: Int = (207 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val OPTIONAL_STRING_WRAPPER: Int = (208 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val OPTIONAL_BYTES_WRAPPER: Int = (209 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_BOOL_WRAPPER: Int = (211 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_INT32_WRAPPER: Int = (212 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_INT64_WRAPPER: Int = (213 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_UINT32_WRAPPER: Int = (214 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_UINT64_WRAPPER: Int = (215 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_FLOAT_WRAPPER: Int = (216 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_DOUBLE_WRAPPER: Int = (217 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_STRING_WRAPPER: Int = (218 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_BYTES_WRAPPER: Int = (219 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val OPTIONAL_DURATION: Int = (301 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val OPTIONAL_TIMESTAMP: Int = (302 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val OPTIONAL_FIELD_MASK: Int = (303 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val OPTIONAL_STRUCT: Int = (304 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val OPTIONAL_ANY: Int = (305 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val OPTIONAL_VALUE: Int = (306 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val OPTIONAL_NULL_VALUE: Int = (307 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val OPTIONAL_EMPTY: Int = (308 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_DURATION: Int = (311 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_TIMESTAMP: Int = (312 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_FIELDMASK: Int = (313 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_STRUCT: Int = (324 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_ANY: Int = (315 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_VALUE: Int = (316 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_LIST_VALUE: Int = (317 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REPEATED_EMPTY: Int = (318 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val FIELDNAME1: Int = (401 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val FIELD_NAME2: Int = (402 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val _FIELD_NAME3: Int = (403 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val FIELD__NAME4_: Int = (404 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val FIELD0NAME5: Int = (405 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val FIELD_0_NAME6: Int = (406 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val FIELDNAME7: Int = (407 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val FIELDNAME8: Int = (408 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val FIELD_NAME9: Int = (409 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val FIELD_NAME10: Int = (410 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val FIELD_NAME11: Int = (411 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val FIELD_NAME12: Int = (412 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val __FIELD_NAME13: Int = (413 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val __FIELD_NAME14: Int = (414 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val FIELD__NAME15: Int = (415 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val FIELD__NAME16: Int = (416 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val FIELD_NAME17__: Int = (417 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val FIELD_NAME18__: Int = (418 shl WireTag.TYPE_BITS) or WireType.VARINT
    object NestedMessageInternalTags {
        const val A: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
        const val CORECURSIVE: Int = (2 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    }

    object MapInt32Int32EntryInternalTags {
        const val KEY: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
        const val VALUE: Int = (2 shl WireTag.TYPE_BITS) or WireType.VARINT
    }

    object MapInt64Int64EntryInternalTags {
        const val KEY: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
        const val VALUE: Int = (2 shl WireTag.TYPE_BITS) or WireType.VARINT
    }

    object MapUint32Uint32EntryInternalTags {
        const val KEY: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
        const val VALUE: Int = (2 shl WireTag.TYPE_BITS) or WireType.VARINT
    }

    object MapUint64Uint64EntryInternalTags {
        const val KEY: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
        const val VALUE: Int = (2 shl WireTag.TYPE_BITS) or WireType.VARINT
    }

    object MapSint32Sint32EntryInternalTags {
        const val KEY: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
        const val VALUE: Int = (2 shl WireTag.TYPE_BITS) or WireType.VARINT
    }

    object MapSint64Sint64EntryInternalTags {
        const val KEY: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
        const val VALUE: Int = (2 shl WireTag.TYPE_BITS) or WireType.VARINT
    }

    object MapFixed32Fixed32EntryInternalTags {
        const val KEY: Int = (1 shl WireTag.TYPE_BITS) or WireType.FIXED32
        const val VALUE: Int = (2 shl WireTag.TYPE_BITS) or WireType.FIXED32
    }

    object MapFixed64Fixed64EntryInternalTags {
        const val KEY: Int = (1 shl WireTag.TYPE_BITS) or WireType.FIXED64
        const val VALUE: Int = (2 shl WireTag.TYPE_BITS) or WireType.FIXED64
    }

    object MapSfixed32Sfixed32EntryInternalTags {
        const val KEY: Int = (1 shl WireTag.TYPE_BITS) or WireType.FIXED32
        const val VALUE: Int = (2 shl WireTag.TYPE_BITS) or WireType.FIXED32
    }

    object MapSfixed64Sfixed64EntryInternalTags {
        const val KEY: Int = (1 shl WireTag.TYPE_BITS) or WireType.FIXED64
        const val VALUE: Int = (2 shl WireTag.TYPE_BITS) or WireType.FIXED64
    }

    object MapInt32FloatEntryInternalTags {
        const val KEY: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
        const val VALUE: Int = (2 shl WireTag.TYPE_BITS) or WireType.FIXED32
    }

    object MapInt32DoubleEntryInternalTags {
        const val KEY: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
        const val VALUE: Int = (2 shl WireTag.TYPE_BITS) or WireType.FIXED64
    }

    object MapBoolBoolEntryInternalTags {
        const val KEY: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
        const val VALUE: Int = (2 shl WireTag.TYPE_BITS) or WireType.VARINT
    }

    object MapStringStringEntryInternalTags {
        const val KEY: Int = (1 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
        const val VALUE: Int = (2 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    }

    object MapStringBytesEntryInternalTags {
        const val KEY: Int = (1 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
        const val VALUE: Int = (2 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    }

    object MapStringNestedMessageEntryInternalTags {
        const val KEY: Int = (1 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
        const val VALUE: Int = (2 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    }

    object MapStringForeignMessageEntryInternalTags {
        const val KEY: Int = (1 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
        const val VALUE: Int = (2 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    }

    object MapStringNestedEnumEntryInternalTags {
        const val KEY: Int = (1 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
        const val VALUE: Int = (2 shl WireTag.TYPE_BITS) or WireType.VARINT
    }

    object MapStringForeignEnumEntryInternalTags {
        const val KEY: Int = (1 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
        const val VALUE: Int = (2 shl WireTag.TYPE_BITS) or WireType.VARINT
    }
}

private object ForeignMessageInternalTags {
    const val C: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
}

private object NullHypothesisProto3InternalTags

private object EnumOnlyProto3InternalTags

@InternalRpcApi
fun TestAllTypesProto3Internal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (this.optionalInt32 != 0) {
        encoder.writeInt32(fieldNr = 1, value = this.optionalInt32)
    }

    if (this.optionalInt64 != 0L) {
        encoder.writeInt64(fieldNr = 2, value = this.optionalInt64)
    }

    if (this.optionalUint32 != 0u) {
        encoder.writeUInt32(fieldNr = 3, value = this.optionalUint32)
    }

    if (this.optionalUint64 != 0uL) {
        encoder.writeUInt64(fieldNr = 4, value = this.optionalUint64)
    }

    if (this.optionalSint32 != 0) {
        encoder.writeSInt32(fieldNr = 5, value = this.optionalSint32)
    }

    if (this.optionalSint64 != 0L) {
        encoder.writeSInt64(fieldNr = 6, value = this.optionalSint64)
    }

    if (this.optionalFixed32 != 0u) {
        encoder.writeFixed32(fieldNr = 7, value = this.optionalFixed32)
    }

    if (this.optionalFixed64 != 0uL) {
        encoder.writeFixed64(fieldNr = 8, value = this.optionalFixed64)
    }

    if (this.optionalSfixed32 != 0) {
        encoder.writeSFixed32(fieldNr = 9, value = this.optionalSfixed32)
    }

    if (this.optionalSfixed64 != 0L) {
        encoder.writeSFixed64(fieldNr = 10, value = this.optionalSfixed64)
    }

    if (this.optionalFloat != 0.0f) {
        encoder.writeFloat(fieldNr = 11, value = this.optionalFloat)
    }

    if (this.optionalDouble != 0.0) {
        encoder.writeDouble(fieldNr = 12, value = this.optionalDouble)
    }

    if (this.optionalBool) {
        encoder.writeBool(fieldNr = 13, value = this.optionalBool)
    }

    if (this.optionalString.isNotEmpty()) {
        encoder.writeString(fieldNr = 14, value = this.optionalString)
    }

    if (this.optionalBytes.isNotEmpty()) {
        encoder.writeBytes(fieldNr = 15, value = this.optionalBytes)
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalNestedMessage]) {
        encoder.writeMessage(fieldNr = 18, value = this.optionalNestedMessage.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalForeignMessage]) {
        encoder.writeMessage(fieldNr = 19, value = this.optionalForeignMessage.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (this.optionalNestedEnum != TestAllTypesProto3.NestedEnum.FOO) {
        encoder.writeEnum(fieldNr = 21, value = this.optionalNestedEnum.number)
    }

    if (this.optionalForeignEnum != ForeignEnum.FOREIGN_FOO) {
        encoder.writeEnum(fieldNr = 22, value = this.optionalForeignEnum.number)
    }

    if (this.optionalAliasedEnum != TestAllTypesProto3.AliasedEnum.ALIAS_FOO) {
        encoder.writeEnum(fieldNr = 23, value = this.optionalAliasedEnum.number)
    }

    if (this.optionalStringPiece.isNotEmpty()) {
        encoder.writeString(fieldNr = 24, value = this.optionalStringPiece)
    }

    if (this.optionalCord.isNotEmpty()) {
        encoder.writeString(fieldNr = 25, value = this.optionalCord)
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.recursiveMessage]) {
        encoder.writeMessage(fieldNr = 27, value = this.recursiveMessage.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (this.repeatedInt32.isNotEmpty()) {
        if (__repeatedInt32PackedSize < 0) { __repeatedInt32PackedSize = WireSize.packedInt32(this.repeatedInt32 as IntArrayList) }
        encoder.writePackedInt32(fieldNr = 31, value = this.repeatedInt32 as IntArrayList, fieldSize = __repeatedInt32PackedSize)
    }

    if (this.repeatedInt64.isNotEmpty()) {
        if (__repeatedInt64PackedSize < 0) { __repeatedInt64PackedSize = WireSize.packedInt64(this.repeatedInt64 as LongArrayList) }
        encoder.writePackedInt64(fieldNr = 32, value = this.repeatedInt64 as LongArrayList, fieldSize = __repeatedInt64PackedSize)
    }

    if (this.repeatedUint32.isNotEmpty()) {
        if (__repeatedUint32PackedSize < 0) { __repeatedUint32PackedSize = WireSize.packedUInt32(this.repeatedUint32 as UIntArrayList) }
        encoder.writePackedUInt32(fieldNr = 33, value = this.repeatedUint32 as UIntArrayList, fieldSize = __repeatedUint32PackedSize)
    }

    if (this.repeatedUint64.isNotEmpty()) {
        if (__repeatedUint64PackedSize < 0) { __repeatedUint64PackedSize = WireSize.packedUInt64(this.repeatedUint64 as ULongArrayList) }
        encoder.writePackedUInt64(fieldNr = 34, value = this.repeatedUint64 as ULongArrayList, fieldSize = __repeatedUint64PackedSize)
    }

    if (this.repeatedSint32.isNotEmpty()) {
        if (__repeatedSint32PackedSize < 0) { __repeatedSint32PackedSize = WireSize.packedSInt32(this.repeatedSint32 as IntArrayList) }
        encoder.writePackedSInt32(fieldNr = 35, value = this.repeatedSint32 as IntArrayList, fieldSize = __repeatedSint32PackedSize)
    }

    if (this.repeatedSint64.isNotEmpty()) {
        if (__repeatedSint64PackedSize < 0) { __repeatedSint64PackedSize = WireSize.packedSInt64(this.repeatedSint64 as LongArrayList) }
        encoder.writePackedSInt64(fieldNr = 36, value = this.repeatedSint64 as LongArrayList, fieldSize = __repeatedSint64PackedSize)
    }

    if (this.repeatedFixed32.isNotEmpty()) {
        encoder.writePackedFixed32(fieldNr = 37, value = this.repeatedFixed32 as UIntArrayList)
    }

    if (this.repeatedFixed64.isNotEmpty()) {
        encoder.writePackedFixed64(fieldNr = 38, value = this.repeatedFixed64 as ULongArrayList)
    }

    if (this.repeatedSfixed32.isNotEmpty()) {
        encoder.writePackedSFixed32(fieldNr = 39, value = this.repeatedSfixed32 as IntArrayList)
    }

    if (this.repeatedSfixed64.isNotEmpty()) {
        encoder.writePackedSFixed64(fieldNr = 40, value = this.repeatedSfixed64 as LongArrayList)
    }

    if (this.repeatedFloat.isNotEmpty()) {
        encoder.writePackedFloat(fieldNr = 41, value = this.repeatedFloat as FloatArrayList)
    }

    if (this.repeatedDouble.isNotEmpty()) {
        encoder.writePackedDouble(fieldNr = 42, value = this.repeatedDouble as DoubleArrayList)
    }

    if (this.repeatedBool.isNotEmpty()) {
        encoder.writePackedBool(fieldNr = 43, value = this.repeatedBool as BooleanArrayList)
    }

    if (this.repeatedString.isNotEmpty()) {
        this.repeatedString.forEach {
            encoder.writeString(44, it)
        }
    }

    if (this.repeatedBytes.isNotEmpty()) {
        this.repeatedBytes.forEach {
            encoder.writeBytes(45, it)
        }
    }

    if (this.repeatedNestedMessage.isNotEmpty()) {
        this.repeatedNestedMessage.forEach {
            encoder.writeMessage(fieldNr = 48, value = it.asInternal()) { encoder -> encodeWith(encoder, config) }
        }
    }

    if (this.repeatedForeignMessage.isNotEmpty()) {
        this.repeatedForeignMessage.forEach {
            encoder.writeMessage(fieldNr = 49, value = it.asInternal()) { encoder -> encodeWith(encoder, config) }
        }
    }

    if (this.repeatedNestedEnum.isNotEmpty()) {
        if (__repeatedNestedEnumPackedSize < 0) { __repeatedNestedEnumPackedSize = WireSize.packedEnum(this.repeatedNestedEnum.mapToIntArrayList { it.number }) }
        encoder.writePackedEnum(fieldNr = 51, value = this.repeatedNestedEnum.mapToIntArrayList { it.number }, fieldSize = __repeatedNestedEnumPackedSize)
    }

    if (this.repeatedForeignEnum.isNotEmpty()) {
        if (__repeatedForeignEnumPackedSize < 0) { __repeatedForeignEnumPackedSize = WireSize.packedEnum(this.repeatedForeignEnum.mapToIntArrayList { it.number }) }
        encoder.writePackedEnum(fieldNr = 52, value = this.repeatedForeignEnum.mapToIntArrayList { it.number }, fieldSize = __repeatedForeignEnumPackedSize)
    }

    if (this.repeatedStringPiece.isNotEmpty()) {
        this.repeatedStringPiece.forEach {
            encoder.writeString(54, it)
        }
    }

    if (this.repeatedCord.isNotEmpty()) {
        this.repeatedCord.forEach {
            encoder.writeString(55, it)
        }
    }

    if (this.packedInt32.isNotEmpty()) {
        if (__packedInt32PackedSize < 0) { __packedInt32PackedSize = WireSize.packedInt32(this.packedInt32 as IntArrayList) }
        encoder.writePackedInt32(fieldNr = 75, value = this.packedInt32 as IntArrayList, fieldSize = __packedInt32PackedSize)
    }

    if (this.packedInt64.isNotEmpty()) {
        if (__packedInt64PackedSize < 0) { __packedInt64PackedSize = WireSize.packedInt64(this.packedInt64 as LongArrayList) }
        encoder.writePackedInt64(fieldNr = 76, value = this.packedInt64 as LongArrayList, fieldSize = __packedInt64PackedSize)
    }

    if (this.packedUint32.isNotEmpty()) {
        if (__packedUint32PackedSize < 0) { __packedUint32PackedSize = WireSize.packedUInt32(this.packedUint32 as UIntArrayList) }
        encoder.writePackedUInt32(fieldNr = 77, value = this.packedUint32 as UIntArrayList, fieldSize = __packedUint32PackedSize)
    }

    if (this.packedUint64.isNotEmpty()) {
        if (__packedUint64PackedSize < 0) { __packedUint64PackedSize = WireSize.packedUInt64(this.packedUint64 as ULongArrayList) }
        encoder.writePackedUInt64(fieldNr = 78, value = this.packedUint64 as ULongArrayList, fieldSize = __packedUint64PackedSize)
    }

    if (this.packedSint32.isNotEmpty()) {
        if (__packedSint32PackedSize < 0) { __packedSint32PackedSize = WireSize.packedSInt32(this.packedSint32 as IntArrayList) }
        encoder.writePackedSInt32(fieldNr = 79, value = this.packedSint32 as IntArrayList, fieldSize = __packedSint32PackedSize)
    }

    if (this.packedSint64.isNotEmpty()) {
        if (__packedSint64PackedSize < 0) { __packedSint64PackedSize = WireSize.packedSInt64(this.packedSint64 as LongArrayList) }
        encoder.writePackedSInt64(fieldNr = 80, value = this.packedSint64 as LongArrayList, fieldSize = __packedSint64PackedSize)
    }

    if (this.packedFixed32.isNotEmpty()) {
        encoder.writePackedFixed32(fieldNr = 81, value = this.packedFixed32 as UIntArrayList)
    }

    if (this.packedFixed64.isNotEmpty()) {
        encoder.writePackedFixed64(fieldNr = 82, value = this.packedFixed64 as ULongArrayList)
    }

    if (this.packedSfixed32.isNotEmpty()) {
        encoder.writePackedSFixed32(fieldNr = 83, value = this.packedSfixed32 as IntArrayList)
    }

    if (this.packedSfixed64.isNotEmpty()) {
        encoder.writePackedSFixed64(fieldNr = 84, value = this.packedSfixed64 as LongArrayList)
    }

    if (this.packedFloat.isNotEmpty()) {
        encoder.writePackedFloat(fieldNr = 85, value = this.packedFloat as FloatArrayList)
    }

    if (this.packedDouble.isNotEmpty()) {
        encoder.writePackedDouble(fieldNr = 86, value = this.packedDouble as DoubleArrayList)
    }

    if (this.packedBool.isNotEmpty()) {
        encoder.writePackedBool(fieldNr = 87, value = this.packedBool as BooleanArrayList)
    }

    if (this.packedNestedEnum.isNotEmpty()) {
        if (__packedNestedEnumPackedSize < 0) { __packedNestedEnumPackedSize = WireSize.packedEnum(this.packedNestedEnum.mapToIntArrayList { it.number }) }
        encoder.writePackedEnum(fieldNr = 88, value = this.packedNestedEnum.mapToIntArrayList { it.number }, fieldSize = __packedNestedEnumPackedSize)
    }

    if (this.unpackedInt32.isNotEmpty()) {
        (this.unpackedInt32 as IntArrayList).forEachInt {
            encoder.writeInt32(89, it)
        }
    }

    if (this.unpackedInt64.isNotEmpty()) {
        (this.unpackedInt64 as LongArrayList).forEachLong {
            encoder.writeInt64(90, it)
        }
    }

    if (this.unpackedUint32.isNotEmpty()) {
        (this.unpackedUint32 as UIntArrayList).forEachUInt {
            encoder.writeUInt32(91, it)
        }
    }

    if (this.unpackedUint64.isNotEmpty()) {
        (this.unpackedUint64 as ULongArrayList).forEachULong {
            encoder.writeUInt64(92, it)
        }
    }

    if (this.unpackedSint32.isNotEmpty()) {
        (this.unpackedSint32 as IntArrayList).forEachInt {
            encoder.writeSInt32(93, it)
        }
    }

    if (this.unpackedSint64.isNotEmpty()) {
        (this.unpackedSint64 as LongArrayList).forEachLong {
            encoder.writeSInt64(94, it)
        }
    }

    if (this.unpackedFixed32.isNotEmpty()) {
        (this.unpackedFixed32 as UIntArrayList).forEachUInt {
            encoder.writeFixed32(95, it)
        }
    }

    if (this.unpackedFixed64.isNotEmpty()) {
        (this.unpackedFixed64 as ULongArrayList).forEachULong {
            encoder.writeFixed64(96, it)
        }
    }

    if (this.unpackedSfixed32.isNotEmpty()) {
        (this.unpackedSfixed32 as IntArrayList).forEachInt {
            encoder.writeSFixed32(97, it)
        }
    }

    if (this.unpackedSfixed64.isNotEmpty()) {
        (this.unpackedSfixed64 as LongArrayList).forEachLong {
            encoder.writeSFixed64(98, it)
        }
    }

    if (this.unpackedFloat.isNotEmpty()) {
        (this.unpackedFloat as FloatArrayList).forEachFloat {
            encoder.writeFloat(99, it)
        }
    }

    if (this.unpackedDouble.isNotEmpty()) {
        (this.unpackedDouble as DoubleArrayList).forEachDouble {
            encoder.writeDouble(100, it)
        }
    }

    if (this.unpackedBool.isNotEmpty()) {
        (this.unpackedBool as BooleanArrayList).forEachBoolean {
            encoder.writeBool(101, it)
        }
    }

    if (this.unpackedNestedEnum.isNotEmpty()) {
        this.unpackedNestedEnum.forEach {
            encoder.writeEnum(102, it.number)
        }
    }

    if (this.mapInt32Int32.isNotEmpty()) {
        this.mapInt32Int32.forEach { kEntry ->
            TestAllTypesProto3Internal.MapInt32Int32EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            .also { entry ->
                encoder.writeMessage(fieldNr = 56, value = entry.asInternal()) { encoder -> encodeWith(encoder, config) }
            }
        }
    }

    if (this.mapInt64Int64.isNotEmpty()) {
        this.mapInt64Int64.forEach { kEntry ->
            TestAllTypesProto3Internal.MapInt64Int64EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            .also { entry ->
                encoder.writeMessage(fieldNr = 57, value = entry.asInternal()) { encoder -> encodeWith(encoder, config) }
            }
        }
    }

    if (this.mapUint32Uint32.isNotEmpty()) {
        this.mapUint32Uint32.forEach { kEntry ->
            TestAllTypesProto3Internal.MapUint32Uint32EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            .also { entry ->
                encoder.writeMessage(fieldNr = 58, value = entry.asInternal()) { encoder -> encodeWith(encoder, config) }
            }
        }
    }

    if (this.mapUint64Uint64.isNotEmpty()) {
        this.mapUint64Uint64.forEach { kEntry ->
            TestAllTypesProto3Internal.MapUint64Uint64EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            .also { entry ->
                encoder.writeMessage(fieldNr = 59, value = entry.asInternal()) { encoder -> encodeWith(encoder, config) }
            }
        }
    }

    if (this.mapSint32Sint32.isNotEmpty()) {
        this.mapSint32Sint32.forEach { kEntry ->
            TestAllTypesProto3Internal.MapSint32Sint32EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            .also { entry ->
                encoder.writeMessage(fieldNr = 60, value = entry.asInternal()) { encoder -> encodeWith(encoder, config) }
            }
        }
    }

    if (this.mapSint64Sint64.isNotEmpty()) {
        this.mapSint64Sint64.forEach { kEntry ->
            TestAllTypesProto3Internal.MapSint64Sint64EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            .also { entry ->
                encoder.writeMessage(fieldNr = 61, value = entry.asInternal()) { encoder -> encodeWith(encoder, config) }
            }
        }
    }

    if (this.mapFixed32Fixed32.isNotEmpty()) {
        this.mapFixed32Fixed32.forEach { kEntry ->
            TestAllTypesProto3Internal.MapFixed32Fixed32EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            .also { entry ->
                encoder.writeMessage(fieldNr = 62, value = entry.asInternal()) { encoder -> encodeWith(encoder, config) }
            }
        }
    }

    if (this.mapFixed64Fixed64.isNotEmpty()) {
        this.mapFixed64Fixed64.forEach { kEntry ->
            TestAllTypesProto3Internal.MapFixed64Fixed64EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            .also { entry ->
                encoder.writeMessage(fieldNr = 63, value = entry.asInternal()) { encoder -> encodeWith(encoder, config) }
            }
        }
    }

    if (this.mapSfixed32Sfixed32.isNotEmpty()) {
        this.mapSfixed32Sfixed32.forEach { kEntry ->
            TestAllTypesProto3Internal.MapSfixed32Sfixed32EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            .also { entry ->
                encoder.writeMessage(fieldNr = 64, value = entry.asInternal()) { encoder -> encodeWith(encoder, config) }
            }
        }
    }

    if (this.mapSfixed64Sfixed64.isNotEmpty()) {
        this.mapSfixed64Sfixed64.forEach { kEntry ->
            TestAllTypesProto3Internal.MapSfixed64Sfixed64EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            .also { entry ->
                encoder.writeMessage(fieldNr = 65, value = entry.asInternal()) { encoder -> encodeWith(encoder, config) }
            }
        }
    }

    if (this.mapInt32Float.isNotEmpty()) {
        this.mapInt32Float.forEach { kEntry ->
            TestAllTypesProto3Internal.MapInt32FloatEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            .also { entry ->
                encoder.writeMessage(fieldNr = 66, value = entry.asInternal()) { encoder -> encodeWith(encoder, config) }
            }
        }
    }

    if (this.mapInt32Double.isNotEmpty()) {
        this.mapInt32Double.forEach { kEntry ->
            TestAllTypesProto3Internal.MapInt32DoubleEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            .also { entry ->
                encoder.writeMessage(fieldNr = 67, value = entry.asInternal()) { encoder -> encodeWith(encoder, config) }
            }
        }
    }

    if (this.mapBoolBool.isNotEmpty()) {
        this.mapBoolBool.forEach { kEntry ->
            TestAllTypesProto3Internal.MapBoolBoolEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            .also { entry ->
                encoder.writeMessage(fieldNr = 68, value = entry.asInternal()) { encoder -> encodeWith(encoder, config) }
            }
        }
    }

    if (this.mapStringString.isNotEmpty()) {
        this.mapStringString.forEach { kEntry ->
            TestAllTypesProto3Internal.MapStringStringEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            .also { entry ->
                encoder.writeMessage(fieldNr = 69, value = entry.asInternal()) { encoder -> encodeWith(encoder, config) }
            }
        }
    }

    if (this.mapStringBytes.isNotEmpty()) {
        this.mapStringBytes.forEach { kEntry ->
            TestAllTypesProto3Internal.MapStringBytesEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            .also { entry ->
                encoder.writeMessage(fieldNr = 70, value = entry.asInternal()) { encoder -> encodeWith(encoder, config) }
            }
        }
    }

    if (this.mapStringNestedMessage.isNotEmpty()) {
        this.mapStringNestedMessage.forEach { kEntry ->
            TestAllTypesProto3Internal.MapStringNestedMessageEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            .also { entry ->
                encoder.writeMessage(fieldNr = 71, value = entry.asInternal()) { encoder -> encodeWith(encoder, config) }
            }
        }
    }

    if (this.mapStringForeignMessage.isNotEmpty()) {
        this.mapStringForeignMessage.forEach { kEntry ->
            TestAllTypesProto3Internal.MapStringForeignMessageEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            .also { entry ->
                encoder.writeMessage(fieldNr = 72, value = entry.asInternal()) { encoder -> encodeWith(encoder, config) }
            }
        }
    }

    if (this.mapStringNestedEnum.isNotEmpty()) {
        this.mapStringNestedEnum.forEach { kEntry ->
            TestAllTypesProto3Internal.MapStringNestedEnumEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            .also { entry ->
                encoder.writeMessage(fieldNr = 73, value = entry.asInternal()) { encoder -> encodeWith(encoder, config) }
            }
        }
    }

    if (this.mapStringForeignEnum.isNotEmpty()) {
        this.mapStringForeignEnum.forEach { kEntry ->
            TestAllTypesProto3Internal.MapStringForeignEnumEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            .also { entry ->
                encoder.writeMessage(fieldNr = 74, value = entry.asInternal()) { encoder -> encodeWith(encoder, config) }
            }
        }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.oneofUint32]) {
        encoder.writeUInt32(fieldNr = 111, value = this.oneofUint32)
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.oneofNestedMessage]) {
        encoder.writeMessage(fieldNr = 112, value = this.oneofNestedMessage.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.oneofString]) {
        encoder.writeString(fieldNr = 113, value = this.oneofString)
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.oneofBytes]) {
        encoder.writeBytes(fieldNr = 114, value = this.oneofBytes)
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.oneofBool]) {
        encoder.writeBool(fieldNr = 115, value = this.oneofBool)
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.oneofUint64]) {
        encoder.writeUInt64(fieldNr = 116, value = this.oneofUint64)
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.oneofFloat]) {
        encoder.writeFloat(fieldNr = 117, value = this.oneofFloat)
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.oneofDouble]) {
        encoder.writeDouble(fieldNr = 118, value = this.oneofDouble)
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.oneofEnum]) {
        encoder.writeEnum(fieldNr = 119, value = this.oneofEnum.number)
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.oneofNullValue]) {
        encoder.writeEnum(fieldNr = 120, value = this.oneofNullValue.number)
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalBoolWrapper]) {
        encoder.writeMessage(fieldNr = 201, value = this.optionalBoolWrapper.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalInt32Wrapper]) {
        encoder.writeMessage(fieldNr = 202, value = this.optionalInt32Wrapper.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalInt64Wrapper]) {
        encoder.writeMessage(fieldNr = 203, value = this.optionalInt64Wrapper.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalUint32Wrapper]) {
        encoder.writeMessage(fieldNr = 204, value = this.optionalUint32Wrapper.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalUint64Wrapper]) {
        encoder.writeMessage(fieldNr = 205, value = this.optionalUint64Wrapper.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalFloatWrapper]) {
        encoder.writeMessage(fieldNr = 206, value = this.optionalFloatWrapper.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalDoubleWrapper]) {
        encoder.writeMessage(fieldNr = 207, value = this.optionalDoubleWrapper.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalStringWrapper]) {
        encoder.writeMessage(fieldNr = 208, value = this.optionalStringWrapper.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalBytesWrapper]) {
        encoder.writeMessage(fieldNr = 209, value = this.optionalBytesWrapper.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (this.repeatedBoolWrapper.isNotEmpty()) {
        this.repeatedBoolWrapper.forEach {
            encoder.writeMessage(fieldNr = 211, value = it.asInternal()) { encoder -> encodeWith(encoder, config) }
        }
    }

    if (this.repeatedInt32Wrapper.isNotEmpty()) {
        this.repeatedInt32Wrapper.forEach {
            encoder.writeMessage(fieldNr = 212, value = it.asInternal()) { encoder -> encodeWith(encoder, config) }
        }
    }

    if (this.repeatedInt64Wrapper.isNotEmpty()) {
        this.repeatedInt64Wrapper.forEach {
            encoder.writeMessage(fieldNr = 213, value = it.asInternal()) { encoder -> encodeWith(encoder, config) }
        }
    }

    if (this.repeatedUint32Wrapper.isNotEmpty()) {
        this.repeatedUint32Wrapper.forEach {
            encoder.writeMessage(fieldNr = 214, value = it.asInternal()) { encoder -> encodeWith(encoder, config) }
        }
    }

    if (this.repeatedUint64Wrapper.isNotEmpty()) {
        this.repeatedUint64Wrapper.forEach {
            encoder.writeMessage(fieldNr = 215, value = it.asInternal()) { encoder -> encodeWith(encoder, config) }
        }
    }

    if (this.repeatedFloatWrapper.isNotEmpty()) {
        this.repeatedFloatWrapper.forEach {
            encoder.writeMessage(fieldNr = 216, value = it.asInternal()) { encoder -> encodeWith(encoder, config) }
        }
    }

    if (this.repeatedDoubleWrapper.isNotEmpty()) {
        this.repeatedDoubleWrapper.forEach {
            encoder.writeMessage(fieldNr = 217, value = it.asInternal()) { encoder -> encodeWith(encoder, config) }
        }
    }

    if (this.repeatedStringWrapper.isNotEmpty()) {
        this.repeatedStringWrapper.forEach {
            encoder.writeMessage(fieldNr = 218, value = it.asInternal()) { encoder -> encodeWith(encoder, config) }
        }
    }

    if (this.repeatedBytesWrapper.isNotEmpty()) {
        this.repeatedBytesWrapper.forEach {
            encoder.writeMessage(fieldNr = 219, value = it.asInternal()) { encoder -> encodeWith(encoder, config) }
        }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalDuration]) {
        encoder.writeMessage(fieldNr = 301, value = this.optionalDuration.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalTimestamp]) {
        encoder.writeMessage(fieldNr = 302, value = this.optionalTimestamp.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalFieldMask]) {
        encoder.writeMessage(fieldNr = 303, value = this.optionalFieldMask.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalStruct]) {
        encoder.writeMessage(fieldNr = 304, value = this.optionalStruct.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalAny]) {
        encoder.writeMessage(fieldNr = 305, value = this.optionalAny.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalValue]) {
        encoder.writeMessage(fieldNr = 306, value = this.optionalValue.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (this.optionalNullValue != NullValue.NULL_VALUE) {
        encoder.writeEnum(fieldNr = 307, value = this.optionalNullValue.number)
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalEmpty]) {
        encoder.writeMessage(fieldNr = 308, value = this.optionalEmpty.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (this.repeatedDuration.isNotEmpty()) {
        this.repeatedDuration.forEach {
            encoder.writeMessage(fieldNr = 311, value = it.asInternal()) { encoder -> encodeWith(encoder, config) }
        }
    }

    if (this.repeatedTimestamp.isNotEmpty()) {
        this.repeatedTimestamp.forEach {
            encoder.writeMessage(fieldNr = 312, value = it.asInternal()) { encoder -> encodeWith(encoder, config) }
        }
    }

    if (this.repeatedFieldmask.isNotEmpty()) {
        this.repeatedFieldmask.forEach {
            encoder.writeMessage(fieldNr = 313, value = it.asInternal()) { encoder -> encodeWith(encoder, config) }
        }
    }

    if (this.repeatedStruct.isNotEmpty()) {
        this.repeatedStruct.forEach {
            encoder.writeMessage(fieldNr = 324, value = it.asInternal()) { encoder -> encodeWith(encoder, config) }
        }
    }

    if (this.repeatedAny.isNotEmpty()) {
        this.repeatedAny.forEach {
            encoder.writeMessage(fieldNr = 315, value = it.asInternal()) { encoder -> encodeWith(encoder, config) }
        }
    }

    if (this.repeatedValue.isNotEmpty()) {
        this.repeatedValue.forEach {
            encoder.writeMessage(fieldNr = 316, value = it.asInternal()) { encoder -> encodeWith(encoder, config) }
        }
    }

    if (this.repeatedListValue.isNotEmpty()) {
        this.repeatedListValue.forEach {
            encoder.writeMessage(fieldNr = 317, value = it.asInternal()) { encoder -> encodeWith(encoder, config) }
        }
    }

    if (this.repeatedEmpty.isNotEmpty()) {
        this.repeatedEmpty.forEach {
            encoder.writeMessage(fieldNr = 318, value = it.asInternal()) { encoder -> encodeWith(encoder, config) }
        }
    }

    if (this.fieldname1 != 0) {
        encoder.writeInt32(fieldNr = 401, value = this.fieldname1)
    }

    if (this.fieldName2 != 0) {
        encoder.writeInt32(fieldNr = 402, value = this.fieldName2)
    }

    if (this._fieldName3 != 0) {
        encoder.writeInt32(fieldNr = 403, value = this._fieldName3)
    }

    if (this.fieldName4_ != 0) {
        encoder.writeInt32(fieldNr = 404, value = this.fieldName4_)
    }

    if (this.field0name5 != 0) {
        encoder.writeInt32(fieldNr = 405, value = this.field0name5)
    }

    if (this.field0Name6 != 0) {
        encoder.writeInt32(fieldNr = 406, value = this.field0Name6)
    }

    if (this.fieldName7 != 0) {
        encoder.writeInt32(fieldNr = 407, value = this.fieldName7)
    }

    if (this.fieldName8 != 0) {
        encoder.writeInt32(fieldNr = 408, value = this.fieldName8)
    }

    if (this.fieldName9 != 0) {
        encoder.writeInt32(fieldNr = 409, value = this.fieldName9)
    }

    if (this.fieldName10 != 0) {
        encoder.writeInt32(fieldNr = 410, value = this.fieldName10)
    }

    if (this.fieldNAME11 != 0) {
        encoder.writeInt32(fieldNr = 411, value = this.fieldNAME11)
    }

    if (this.fieldName12 != 0) {
        encoder.writeInt32(fieldNr = 412, value = this.fieldName12)
    }

    if (this.__fieldName13 != 0) {
        encoder.writeInt32(fieldNr = 413, value = this.__fieldName13)
    }

    if (this.__fieldName14 != 0) {
        encoder.writeInt32(fieldNr = 414, value = this.__fieldName14)
    }

    if (this.fieldName15 != 0) {
        encoder.writeInt32(fieldNr = 415, value = this.fieldName15)
    }

    if (this.fieldName16 != 0) {
        encoder.writeInt32(fieldNr = 416, value = this.fieldName16)
    }

    if (this.fieldName17__ != 0) {
        encoder.writeInt32(fieldNr = 417, value = this.fieldName17__)
    }

    if (this.fieldName18__ != 0) {
        encoder.writeInt32(fieldNr = 418, value = this.fieldName18__)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllTypesProto3Internal.Companion.decodeWith(
    msg: TestAllTypesProto3Internal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto3InternalTags.OPTIONAL_INT32 -> {
                msg.optionalInt32 = decoder.readInt32()
            }
            TestAllTypesProto3InternalTags.OPTIONAL_INT64 -> {
                msg.optionalInt64 = decoder.readInt64()
            }
            TestAllTypesProto3InternalTags.OPTIONAL_UINT32 -> {
                msg.optionalUint32 = decoder.readUInt32()
            }
            TestAllTypesProto3InternalTags.OPTIONAL_UINT64 -> {
                msg.optionalUint64 = decoder.readUInt64()
            }
            TestAllTypesProto3InternalTags.OPTIONAL_SINT32 -> {
                msg.optionalSint32 = decoder.readSInt32()
            }
            TestAllTypesProto3InternalTags.OPTIONAL_SINT64 -> {
                msg.optionalSint64 = decoder.readSInt64()
            }
            TestAllTypesProto3InternalTags.OPTIONAL_FIXED32 -> {
                msg.optionalFixed32 = decoder.readFixed32()
            }
            TestAllTypesProto3InternalTags.OPTIONAL_FIXED64 -> {
                msg.optionalFixed64 = decoder.readFixed64()
            }
            TestAllTypesProto3InternalTags.OPTIONAL_SFIXED32 -> {
                msg.optionalSfixed32 = decoder.readSFixed32()
            }
            TestAllTypesProto3InternalTags.OPTIONAL_SFIXED64 -> {
                msg.optionalSfixed64 = decoder.readSFixed64()
            }
            TestAllTypesProto3InternalTags.OPTIONAL_FLOAT -> {
                msg.optionalFloat = decoder.readFloat()
            }
            TestAllTypesProto3InternalTags.OPTIONAL_DOUBLE -> {
                msg.optionalDouble = decoder.readDouble()
            }
            TestAllTypesProto3InternalTags.OPTIONAL_BOOL -> {
                msg.optionalBool = decoder.readBool()
            }
            TestAllTypesProto3InternalTags.OPTIONAL_STRING -> {
                msg.optionalString = decoder.readString()
            }
            TestAllTypesProto3InternalTags.OPTIONAL_BYTES -> {
                msg.optionalBytes = decoder.readBytes()
            }
            TestAllTypesProto3InternalTags.OPTIONAL_NESTED_MESSAGE -> {
                val target = msg.__optionalNestedMessageDelegate.getOrCreate(msg) { TestAllTypesProto3Internal.NestedMessageInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> TestAllTypesProto3Internal.NestedMessageInternal.decodeWith(msg, decoder, config) }
            }
            TestAllTypesProto3InternalTags.OPTIONAL_FOREIGN_MESSAGE -> {
                val target = msg.__optionalForeignMessageDelegate.getOrCreate(msg) { ForeignMessageInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> ForeignMessageInternal.decodeWith(msg, decoder, config) }
            }
            TestAllTypesProto3InternalTags.OPTIONAL_NESTED_ENUM -> {
                msg.optionalNestedEnum = TestAllTypesProto3.NestedEnum.fromNumber(decoder.readEnum())
            }
            TestAllTypesProto3InternalTags.OPTIONAL_FOREIGN_ENUM -> {
                msg.optionalForeignEnum = ForeignEnum.fromNumber(decoder.readEnum())
            }
            TestAllTypesProto3InternalTags.OPTIONAL_ALIASED_ENUM -> {
                msg.optionalAliasedEnum = TestAllTypesProto3.AliasedEnum.fromNumber(decoder.readEnum())
            }
            TestAllTypesProto3InternalTags.OPTIONAL_STRING_PIECE -> {
                msg.optionalStringPiece = decoder.readString()
            }
            TestAllTypesProto3InternalTags.OPTIONAL_CORD -> {
                msg.optionalCord = decoder.readString()
            }
            TestAllTypesProto3InternalTags.RECURSIVE_MESSAGE -> {
                val target = msg.__recursiveMessageDelegate.getOrCreate(msg) { TestAllTypesProto3Internal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> TestAllTypesProto3Internal.decodeWith(msg, decoder, config) }
            }
            TestAllTypesProto3InternalTags.REPEATED_INT32_PACKED -> {
                val target = msg.__repeatedInt32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                decoder.readPackedInt32(target)
            }
            TestAllTypesProto3InternalTags.REPEATED_INT32 -> {
                val target = msg.__repeatedInt32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                val elem = decoder.readInt32()
                target.addInt(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_INT64_PACKED -> {
                val target = msg.__repeatedInt64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                decoder.readPackedInt64(target)
            }
            TestAllTypesProto3InternalTags.REPEATED_INT64 -> {
                val target = msg.__repeatedInt64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                val elem = decoder.readInt64()
                target.addLong(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_UINT32_PACKED -> {
                val target = msg.__repeatedUint32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                decoder.readPackedUInt32(target)
            }
            TestAllTypesProto3InternalTags.REPEATED_UINT32 -> {
                val target = msg.__repeatedUint32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                val elem = decoder.readUInt32()
                target.addUInt(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_UINT64_PACKED -> {
                val target = msg.__repeatedUint64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                decoder.readPackedUInt64(target)
            }
            TestAllTypesProto3InternalTags.REPEATED_UINT64 -> {
                val target = msg.__repeatedUint64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                val elem = decoder.readUInt64()
                target.addULong(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_SINT32_PACKED -> {
                val target = msg.__repeatedSint32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                decoder.readPackedSInt32(target)
            }
            TestAllTypesProto3InternalTags.REPEATED_SINT32 -> {
                val target = msg.__repeatedSint32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                val elem = decoder.readSInt32()
                target.addInt(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_SINT64_PACKED -> {
                val target = msg.__repeatedSint64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                decoder.readPackedSInt64(target)
            }
            TestAllTypesProto3InternalTags.REPEATED_SINT64 -> {
                val target = msg.__repeatedSint64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                val elem = decoder.readSInt64()
                target.addLong(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_FIXED32_PACKED -> {
                val target = msg.__repeatedFixed32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                decoder.readPackedFixed32(target)
            }
            TestAllTypesProto3InternalTags.REPEATED_FIXED32 -> {
                val target = msg.__repeatedFixed32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                val elem = decoder.readFixed32()
                target.addUInt(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_FIXED64_PACKED -> {
                val target = msg.__repeatedFixed64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                decoder.readPackedFixed64(target)
            }
            TestAllTypesProto3InternalTags.REPEATED_FIXED64 -> {
                val target = msg.__repeatedFixed64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                val elem = decoder.readFixed64()
                target.addULong(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_SFIXED32_PACKED -> {
                val target = msg.__repeatedSfixed32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                decoder.readPackedSFixed32(target)
            }
            TestAllTypesProto3InternalTags.REPEATED_SFIXED32 -> {
                val target = msg.__repeatedSfixed32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                val elem = decoder.readSFixed32()
                target.addInt(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_SFIXED64_PACKED -> {
                val target = msg.__repeatedSfixed64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                decoder.readPackedSFixed64(target)
            }
            TestAllTypesProto3InternalTags.REPEATED_SFIXED64 -> {
                val target = msg.__repeatedSfixed64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                val elem = decoder.readSFixed64()
                target.addLong(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_FLOAT_PACKED -> {
                val target = msg.__repeatedFloatDelegate.getOrCreate(msg) { FloatArrayList() } as FloatArrayList
                decoder.readPackedFloat(target)
            }
            TestAllTypesProto3InternalTags.REPEATED_FLOAT -> {
                val target = msg.__repeatedFloatDelegate.getOrCreate(msg) { FloatArrayList() } as FloatArrayList
                val elem = decoder.readFloat()
                target.addFloat(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_DOUBLE_PACKED -> {
                val target = msg.__repeatedDoubleDelegate.getOrCreate(msg) { DoubleArrayList() } as DoubleArrayList
                decoder.readPackedDouble(target)
            }
            TestAllTypesProto3InternalTags.REPEATED_DOUBLE -> {
                val target = msg.__repeatedDoubleDelegate.getOrCreate(msg) { DoubleArrayList() } as DoubleArrayList
                val elem = decoder.readDouble()
                target.addDouble(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_BOOL_PACKED -> {
                val target = msg.__repeatedBoolDelegate.getOrCreate(msg) { BooleanArrayList() } as BooleanArrayList
                decoder.readPackedBool(target)
            }
            TestAllTypesProto3InternalTags.REPEATED_BOOL -> {
                val target = msg.__repeatedBoolDelegate.getOrCreate(msg) { BooleanArrayList() } as BooleanArrayList
                val elem = decoder.readBool()
                target.addBoolean(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_STRING -> {
                val target = msg.__repeatedStringDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = decoder.readString()
                target.add(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_BYTES -> {
                val target = msg.__repeatedBytesDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = decoder.readBytes()
                target.add(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_NESTED_MESSAGE -> {
                val target = msg.__repeatedNestedMessageDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = TestAllTypesProto3Internal.NestedMessageInternal()
                decoder.readMessage(elem.asInternal()) { msg, decoder -> TestAllTypesProto3Internal.NestedMessageInternal.decodeWith(msg, decoder, config) }
                target.add(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_FOREIGN_MESSAGE -> {
                val target = msg.__repeatedForeignMessageDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = ForeignMessageInternal()
                decoder.readMessage(elem.asInternal()) { msg, decoder -> ForeignMessageInternal.decodeWith(msg, decoder, config) }
                target.add(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_NESTED_ENUM_PACKED -> {
                val target = msg.__repeatedNestedEnumDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                decoder.readPackedEnum(target) { TestAllTypesProto3.NestedEnum.fromNumber(it) }
            }
            TestAllTypesProto3InternalTags.REPEATED_NESTED_ENUM -> {
                val target = msg.__repeatedNestedEnumDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = TestAllTypesProto3.NestedEnum.fromNumber(decoder.readEnum())
                target.add(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_FOREIGN_ENUM_PACKED -> {
                val target = msg.__repeatedForeignEnumDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                decoder.readPackedEnum(target) { ForeignEnum.fromNumber(it) }
            }
            TestAllTypesProto3InternalTags.REPEATED_FOREIGN_ENUM -> {
                val target = msg.__repeatedForeignEnumDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = ForeignEnum.fromNumber(decoder.readEnum())
                target.add(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_STRING_PIECE -> {
                val target = msg.__repeatedStringPieceDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = decoder.readString()
                target.add(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_CORD -> {
                val target = msg.__repeatedCordDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = decoder.readString()
                target.add(elem)
            }
            TestAllTypesProto3InternalTags.PACKED_INT32_PACKED -> {
                val target = msg.__packedInt32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                decoder.readPackedInt32(target)
            }
            TestAllTypesProto3InternalTags.PACKED_INT32 -> {
                val target = msg.__packedInt32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                val elem = decoder.readInt32()
                target.addInt(elem)
            }
            TestAllTypesProto3InternalTags.PACKED_INT64_PACKED -> {
                val target = msg.__packedInt64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                decoder.readPackedInt64(target)
            }
            TestAllTypesProto3InternalTags.PACKED_INT64 -> {
                val target = msg.__packedInt64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                val elem = decoder.readInt64()
                target.addLong(elem)
            }
            TestAllTypesProto3InternalTags.PACKED_UINT32_PACKED -> {
                val target = msg.__packedUint32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                decoder.readPackedUInt32(target)
            }
            TestAllTypesProto3InternalTags.PACKED_UINT32 -> {
                val target = msg.__packedUint32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                val elem = decoder.readUInt32()
                target.addUInt(elem)
            }
            TestAllTypesProto3InternalTags.PACKED_UINT64_PACKED -> {
                val target = msg.__packedUint64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                decoder.readPackedUInt64(target)
            }
            TestAllTypesProto3InternalTags.PACKED_UINT64 -> {
                val target = msg.__packedUint64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                val elem = decoder.readUInt64()
                target.addULong(elem)
            }
            TestAllTypesProto3InternalTags.PACKED_SINT32_PACKED -> {
                val target = msg.__packedSint32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                decoder.readPackedSInt32(target)
            }
            TestAllTypesProto3InternalTags.PACKED_SINT32 -> {
                val target = msg.__packedSint32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                val elem = decoder.readSInt32()
                target.addInt(elem)
            }
            TestAllTypesProto3InternalTags.PACKED_SINT64_PACKED -> {
                val target = msg.__packedSint64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                decoder.readPackedSInt64(target)
            }
            TestAllTypesProto3InternalTags.PACKED_SINT64 -> {
                val target = msg.__packedSint64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                val elem = decoder.readSInt64()
                target.addLong(elem)
            }
            TestAllTypesProto3InternalTags.PACKED_FIXED32_PACKED -> {
                val target = msg.__packedFixed32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                decoder.readPackedFixed32(target)
            }
            TestAllTypesProto3InternalTags.PACKED_FIXED32 -> {
                val target = msg.__packedFixed32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                val elem = decoder.readFixed32()
                target.addUInt(elem)
            }
            TestAllTypesProto3InternalTags.PACKED_FIXED64_PACKED -> {
                val target = msg.__packedFixed64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                decoder.readPackedFixed64(target)
            }
            TestAllTypesProto3InternalTags.PACKED_FIXED64 -> {
                val target = msg.__packedFixed64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                val elem = decoder.readFixed64()
                target.addULong(elem)
            }
            TestAllTypesProto3InternalTags.PACKED_SFIXED32_PACKED -> {
                val target = msg.__packedSfixed32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                decoder.readPackedSFixed32(target)
            }
            TestAllTypesProto3InternalTags.PACKED_SFIXED32 -> {
                val target = msg.__packedSfixed32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                val elem = decoder.readSFixed32()
                target.addInt(elem)
            }
            TestAllTypesProto3InternalTags.PACKED_SFIXED64_PACKED -> {
                val target = msg.__packedSfixed64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                decoder.readPackedSFixed64(target)
            }
            TestAllTypesProto3InternalTags.PACKED_SFIXED64 -> {
                val target = msg.__packedSfixed64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                val elem = decoder.readSFixed64()
                target.addLong(elem)
            }
            TestAllTypesProto3InternalTags.PACKED_FLOAT_PACKED -> {
                val target = msg.__packedFloatDelegate.getOrCreate(msg) { FloatArrayList() } as FloatArrayList
                decoder.readPackedFloat(target)
            }
            TestAllTypesProto3InternalTags.PACKED_FLOAT -> {
                val target = msg.__packedFloatDelegate.getOrCreate(msg) { FloatArrayList() } as FloatArrayList
                val elem = decoder.readFloat()
                target.addFloat(elem)
            }
            TestAllTypesProto3InternalTags.PACKED_DOUBLE_PACKED -> {
                val target = msg.__packedDoubleDelegate.getOrCreate(msg) { DoubleArrayList() } as DoubleArrayList
                decoder.readPackedDouble(target)
            }
            TestAllTypesProto3InternalTags.PACKED_DOUBLE -> {
                val target = msg.__packedDoubleDelegate.getOrCreate(msg) { DoubleArrayList() } as DoubleArrayList
                val elem = decoder.readDouble()
                target.addDouble(elem)
            }
            TestAllTypesProto3InternalTags.PACKED_BOOL_PACKED -> {
                val target = msg.__packedBoolDelegate.getOrCreate(msg) { BooleanArrayList() } as BooleanArrayList
                decoder.readPackedBool(target)
            }
            TestAllTypesProto3InternalTags.PACKED_BOOL -> {
                val target = msg.__packedBoolDelegate.getOrCreate(msg) { BooleanArrayList() } as BooleanArrayList
                val elem = decoder.readBool()
                target.addBoolean(elem)
            }
            TestAllTypesProto3InternalTags.PACKED_NESTED_ENUM_PACKED -> {
                val target = msg.__packedNestedEnumDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                decoder.readPackedEnum(target) { TestAllTypesProto3.NestedEnum.fromNumber(it) }
            }
            TestAllTypesProto3InternalTags.PACKED_NESTED_ENUM -> {
                val target = msg.__packedNestedEnumDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = TestAllTypesProto3.NestedEnum.fromNumber(decoder.readEnum())
                target.add(elem)
            }
            TestAllTypesProto3InternalTags.UNPACKED_INT32_PACKED -> {
                val target = msg.__unpackedInt32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                decoder.readPackedInt32(target)
            }
            TestAllTypesProto3InternalTags.UNPACKED_INT32 -> {
                val target = msg.__unpackedInt32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                val elem = decoder.readInt32()
                target.addInt(elem)
            }
            TestAllTypesProto3InternalTags.UNPACKED_INT64_PACKED -> {
                val target = msg.__unpackedInt64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                decoder.readPackedInt64(target)
            }
            TestAllTypesProto3InternalTags.UNPACKED_INT64 -> {
                val target = msg.__unpackedInt64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                val elem = decoder.readInt64()
                target.addLong(elem)
            }
            TestAllTypesProto3InternalTags.UNPACKED_UINT32_PACKED -> {
                val target = msg.__unpackedUint32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                decoder.readPackedUInt32(target)
            }
            TestAllTypesProto3InternalTags.UNPACKED_UINT32 -> {
                val target = msg.__unpackedUint32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                val elem = decoder.readUInt32()
                target.addUInt(elem)
            }
            TestAllTypesProto3InternalTags.UNPACKED_UINT64_PACKED -> {
                val target = msg.__unpackedUint64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                decoder.readPackedUInt64(target)
            }
            TestAllTypesProto3InternalTags.UNPACKED_UINT64 -> {
                val target = msg.__unpackedUint64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                val elem = decoder.readUInt64()
                target.addULong(elem)
            }
            TestAllTypesProto3InternalTags.UNPACKED_SINT32_PACKED -> {
                val target = msg.__unpackedSint32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                decoder.readPackedSInt32(target)
            }
            TestAllTypesProto3InternalTags.UNPACKED_SINT32 -> {
                val target = msg.__unpackedSint32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                val elem = decoder.readSInt32()
                target.addInt(elem)
            }
            TestAllTypesProto3InternalTags.UNPACKED_SINT64_PACKED -> {
                val target = msg.__unpackedSint64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                decoder.readPackedSInt64(target)
            }
            TestAllTypesProto3InternalTags.UNPACKED_SINT64 -> {
                val target = msg.__unpackedSint64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                val elem = decoder.readSInt64()
                target.addLong(elem)
            }
            TestAllTypesProto3InternalTags.UNPACKED_FIXED32_PACKED -> {
                val target = msg.__unpackedFixed32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                decoder.readPackedFixed32(target)
            }
            TestAllTypesProto3InternalTags.UNPACKED_FIXED32 -> {
                val target = msg.__unpackedFixed32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                val elem = decoder.readFixed32()
                target.addUInt(elem)
            }
            TestAllTypesProto3InternalTags.UNPACKED_FIXED64_PACKED -> {
                val target = msg.__unpackedFixed64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                decoder.readPackedFixed64(target)
            }
            TestAllTypesProto3InternalTags.UNPACKED_FIXED64 -> {
                val target = msg.__unpackedFixed64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                val elem = decoder.readFixed64()
                target.addULong(elem)
            }
            TestAllTypesProto3InternalTags.UNPACKED_SFIXED32_PACKED -> {
                val target = msg.__unpackedSfixed32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                decoder.readPackedSFixed32(target)
            }
            TestAllTypesProto3InternalTags.UNPACKED_SFIXED32 -> {
                val target = msg.__unpackedSfixed32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                val elem = decoder.readSFixed32()
                target.addInt(elem)
            }
            TestAllTypesProto3InternalTags.UNPACKED_SFIXED64_PACKED -> {
                val target = msg.__unpackedSfixed64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                decoder.readPackedSFixed64(target)
            }
            TestAllTypesProto3InternalTags.UNPACKED_SFIXED64 -> {
                val target = msg.__unpackedSfixed64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                val elem = decoder.readSFixed64()
                target.addLong(elem)
            }
            TestAllTypesProto3InternalTags.UNPACKED_FLOAT_PACKED -> {
                val target = msg.__unpackedFloatDelegate.getOrCreate(msg) { FloatArrayList() } as FloatArrayList
                decoder.readPackedFloat(target)
            }
            TestAllTypesProto3InternalTags.UNPACKED_FLOAT -> {
                val target = msg.__unpackedFloatDelegate.getOrCreate(msg) { FloatArrayList() } as FloatArrayList
                val elem = decoder.readFloat()
                target.addFloat(elem)
            }
            TestAllTypesProto3InternalTags.UNPACKED_DOUBLE_PACKED -> {
                val target = msg.__unpackedDoubleDelegate.getOrCreate(msg) { DoubleArrayList() } as DoubleArrayList
                decoder.readPackedDouble(target)
            }
            TestAllTypesProto3InternalTags.UNPACKED_DOUBLE -> {
                val target = msg.__unpackedDoubleDelegate.getOrCreate(msg) { DoubleArrayList() } as DoubleArrayList
                val elem = decoder.readDouble()
                target.addDouble(elem)
            }
            TestAllTypesProto3InternalTags.UNPACKED_BOOL_PACKED -> {
                val target = msg.__unpackedBoolDelegate.getOrCreate(msg) { BooleanArrayList() } as BooleanArrayList
                decoder.readPackedBool(target)
            }
            TestAllTypesProto3InternalTags.UNPACKED_BOOL -> {
                val target = msg.__unpackedBoolDelegate.getOrCreate(msg) { BooleanArrayList() } as BooleanArrayList
                val elem = decoder.readBool()
                target.addBoolean(elem)
            }
            TestAllTypesProto3InternalTags.UNPACKED_NESTED_ENUM_PACKED -> {
                val target = msg.__unpackedNestedEnumDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                decoder.readPackedEnum(target) { TestAllTypesProto3.NestedEnum.fromNumber(it) }
            }
            TestAllTypesProto3InternalTags.UNPACKED_NESTED_ENUM -> {
                val target = msg.__unpackedNestedEnumDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = TestAllTypesProto3.NestedEnum.fromNumber(decoder.readEnum())
                target.add(elem)
            }
            TestAllTypesProto3InternalTags.MAP_INT32_INT32 -> {
                val target = msg.__mapInt32Int32Delegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto3Internal.MapInt32Int32EntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto3Internal.MapInt32Int32EntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto3InternalTags.MAP_INT64_INT64 -> {
                val target = msg.__mapInt64Int64Delegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto3Internal.MapInt64Int64EntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto3Internal.MapInt64Int64EntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto3InternalTags.MAP_UINT32_UINT32 -> {
                val target = msg.__mapUint32Uint32Delegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto3Internal.MapUint32Uint32EntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto3Internal.MapUint32Uint32EntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto3InternalTags.MAP_UINT64_UINT64 -> {
                val target = msg.__mapUint64Uint64Delegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto3Internal.MapUint64Uint64EntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto3Internal.MapUint64Uint64EntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto3InternalTags.MAP_SINT32_SINT32 -> {
                val target = msg.__mapSint32Sint32Delegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto3Internal.MapSint32Sint32EntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto3Internal.MapSint32Sint32EntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto3InternalTags.MAP_SINT64_SINT64 -> {
                val target = msg.__mapSint64Sint64Delegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto3Internal.MapSint64Sint64EntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto3Internal.MapSint64Sint64EntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto3InternalTags.MAP_FIXED32_FIXED32 -> {
                val target = msg.__mapFixed32Fixed32Delegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto3Internal.MapFixed32Fixed32EntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto3Internal.MapFixed32Fixed32EntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto3InternalTags.MAP_FIXED64_FIXED64 -> {
                val target = msg.__mapFixed64Fixed64Delegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto3Internal.MapFixed64Fixed64EntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto3Internal.MapFixed64Fixed64EntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto3InternalTags.MAP_SFIXED32_SFIXED32 -> {
                val target = msg.__mapSfixed32Sfixed32Delegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto3Internal.MapSfixed32Sfixed32EntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto3Internal.MapSfixed32Sfixed32EntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto3InternalTags.MAP_SFIXED64_SFIXED64 -> {
                val target = msg.__mapSfixed64Sfixed64Delegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto3Internal.MapSfixed64Sfixed64EntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto3Internal.MapSfixed64Sfixed64EntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto3InternalTags.MAP_INT32_FLOAT -> {
                val target = msg.__mapInt32FloatDelegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto3Internal.MapInt32FloatEntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto3Internal.MapInt32FloatEntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto3InternalTags.MAP_INT32_DOUBLE -> {
                val target = msg.__mapInt32DoubleDelegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto3Internal.MapInt32DoubleEntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto3Internal.MapInt32DoubleEntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto3InternalTags.MAP_BOOL_BOOL -> {
                val target = msg.__mapBoolBoolDelegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto3Internal.MapBoolBoolEntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto3Internal.MapBoolBoolEntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto3InternalTags.MAP_STRING_STRING -> {
                val target = msg.__mapStringStringDelegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto3Internal.MapStringStringEntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto3Internal.MapStringStringEntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto3InternalTags.MAP_STRING_BYTES -> {
                val target = msg.__mapStringBytesDelegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto3Internal.MapStringBytesEntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto3Internal.MapStringBytesEntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto3InternalTags.MAP_STRING_NESTED_MESSAGE -> {
                val target = msg.__mapStringNestedMessageDelegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto3Internal.MapStringNestedMessageEntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto3Internal.MapStringNestedMessageEntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto3InternalTags.MAP_STRING_FOREIGN_MESSAGE -> {
                val target = msg.__mapStringForeignMessageDelegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto3Internal.MapStringForeignMessageEntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto3Internal.MapStringForeignMessageEntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto3InternalTags.MAP_STRING_NESTED_ENUM -> {
                val target = msg.__mapStringNestedEnumDelegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto3Internal.MapStringNestedEnumEntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto3Internal.MapStringNestedEnumEntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto3InternalTags.MAP_STRING_FOREIGN_ENUM -> {
                val target = msg.__mapStringForeignEnumDelegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto3Internal.MapStringForeignEnumEntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto3Internal.MapStringForeignEnumEntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto3InternalTags.ONEOF_UINT32 -> {
                msg.oneofUint32 = decoder.readUInt32()
            }
            TestAllTypesProto3InternalTags.ONEOF_NESTED_MESSAGE -> {
                val target = if (msg.presenceMask[TestAllTypesProto3Internal.PresenceIndices.oneofNestedMessage]) msg.oneofNestedMessage.asInternal() else TestAllTypesProto3Internal.NestedMessageInternal().also { msg.oneofNestedMessage = it }
                decoder.readMessage(target.asInternal()) { msg, decoder -> TestAllTypesProto3Internal.NestedMessageInternal.decodeWith(msg, decoder, config) }
            }
            TestAllTypesProto3InternalTags.ONEOF_STRING -> {
                msg.oneofString = decoder.readString()
            }
            TestAllTypesProto3InternalTags.ONEOF_BYTES -> {
                msg.oneofBytes = decoder.readBytes()
            }
            TestAllTypesProto3InternalTags.ONEOF_BOOL -> {
                msg.oneofBool = decoder.readBool()
            }
            TestAllTypesProto3InternalTags.ONEOF_UINT64 -> {
                msg.oneofUint64 = decoder.readUInt64()
            }
            TestAllTypesProto3InternalTags.ONEOF_FLOAT -> {
                msg.oneofFloat = decoder.readFloat()
            }
            TestAllTypesProto3InternalTags.ONEOF_DOUBLE -> {
                msg.oneofDouble = decoder.readDouble()
            }
            TestAllTypesProto3InternalTags.ONEOF_ENUM -> {
                msg.oneofEnum = TestAllTypesProto3.NestedEnum.fromNumber(decoder.readEnum())
            }
            TestAllTypesProto3InternalTags.ONEOF_NULL_VALUE -> {
                msg.oneofNullValue = NullValue.fromNumber(decoder.readEnum())
            }
            TestAllTypesProto3InternalTags.OPTIONAL_BOOL_WRAPPER -> {
                val target = msg.__optionalBoolWrapperDelegate.getOrCreate(msg) { BoolValueInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> BoolValueInternal.decodeWith(msg, decoder, config) }
            }
            TestAllTypesProto3InternalTags.OPTIONAL_INT32_WRAPPER -> {
                val target = msg.__optionalInt32WrapperDelegate.getOrCreate(msg) { Int32ValueInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> Int32ValueInternal.decodeWith(msg, decoder, config) }
            }
            TestAllTypesProto3InternalTags.OPTIONAL_INT64_WRAPPER -> {
                val target = msg.__optionalInt64WrapperDelegate.getOrCreate(msg) { Int64ValueInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> Int64ValueInternal.decodeWith(msg, decoder, config) }
            }
            TestAllTypesProto3InternalTags.OPTIONAL_UINT32_WRAPPER -> {
                val target = msg.__optionalUint32WrapperDelegate.getOrCreate(msg) { UInt32ValueInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> UInt32ValueInternal.decodeWith(msg, decoder, config) }
            }
            TestAllTypesProto3InternalTags.OPTIONAL_UINT64_WRAPPER -> {
                val target = msg.__optionalUint64WrapperDelegate.getOrCreate(msg) { UInt64ValueInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> UInt64ValueInternal.decodeWith(msg, decoder, config) }
            }
            TestAllTypesProto3InternalTags.OPTIONAL_FLOAT_WRAPPER -> {
                val target = msg.__optionalFloatWrapperDelegate.getOrCreate(msg) { FloatValueInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> FloatValueInternal.decodeWith(msg, decoder, config) }
            }
            TestAllTypesProto3InternalTags.OPTIONAL_DOUBLE_WRAPPER -> {
                val target = msg.__optionalDoubleWrapperDelegate.getOrCreate(msg) { DoubleValueInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> DoubleValueInternal.decodeWith(msg, decoder, config) }
            }
            TestAllTypesProto3InternalTags.OPTIONAL_STRING_WRAPPER -> {
                val target = msg.__optionalStringWrapperDelegate.getOrCreate(msg) { StringValueInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> StringValueInternal.decodeWith(msg, decoder, config) }
            }
            TestAllTypesProto3InternalTags.OPTIONAL_BYTES_WRAPPER -> {
                val target = msg.__optionalBytesWrapperDelegate.getOrCreate(msg) { BytesValueInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> BytesValueInternal.decodeWith(msg, decoder, config) }
            }
            TestAllTypesProto3InternalTags.REPEATED_BOOL_WRAPPER -> {
                val target = msg.__repeatedBoolWrapperDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = BoolValueInternal()
                decoder.readMessage(elem.asInternal()) { msg, decoder -> BoolValueInternal.decodeWith(msg, decoder, config) }
                target.add(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_INT32_WRAPPER -> {
                val target = msg.__repeatedInt32WrapperDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = Int32ValueInternal()
                decoder.readMessage(elem.asInternal()) { msg, decoder -> Int32ValueInternal.decodeWith(msg, decoder, config) }
                target.add(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_INT64_WRAPPER -> {
                val target = msg.__repeatedInt64WrapperDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = Int64ValueInternal()
                decoder.readMessage(elem.asInternal()) { msg, decoder -> Int64ValueInternal.decodeWith(msg, decoder, config) }
                target.add(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_UINT32_WRAPPER -> {
                val target = msg.__repeatedUint32WrapperDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = UInt32ValueInternal()
                decoder.readMessage(elem.asInternal()) { msg, decoder -> UInt32ValueInternal.decodeWith(msg, decoder, config) }
                target.add(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_UINT64_WRAPPER -> {
                val target = msg.__repeatedUint64WrapperDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = UInt64ValueInternal()
                decoder.readMessage(elem.asInternal()) { msg, decoder -> UInt64ValueInternal.decodeWith(msg, decoder, config) }
                target.add(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_FLOAT_WRAPPER -> {
                val target = msg.__repeatedFloatWrapperDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = FloatValueInternal()
                decoder.readMessage(elem.asInternal()) { msg, decoder -> FloatValueInternal.decodeWith(msg, decoder, config) }
                target.add(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_DOUBLE_WRAPPER -> {
                val target = msg.__repeatedDoubleWrapperDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = DoubleValueInternal()
                decoder.readMessage(elem.asInternal()) { msg, decoder -> DoubleValueInternal.decodeWith(msg, decoder, config) }
                target.add(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_STRING_WRAPPER -> {
                val target = msg.__repeatedStringWrapperDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = StringValueInternal()
                decoder.readMessage(elem.asInternal()) { msg, decoder -> StringValueInternal.decodeWith(msg, decoder, config) }
                target.add(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_BYTES_WRAPPER -> {
                val target = msg.__repeatedBytesWrapperDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = BytesValueInternal()
                decoder.readMessage(elem.asInternal()) { msg, decoder -> BytesValueInternal.decodeWith(msg, decoder, config) }
                target.add(elem)
            }
            TestAllTypesProto3InternalTags.OPTIONAL_DURATION -> {
                val target = msg.__optionalDurationDelegate.getOrCreate(msg) { DurationInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> DurationInternal.decodeWith(msg, decoder, config) }
            }
            TestAllTypesProto3InternalTags.OPTIONAL_TIMESTAMP -> {
                val target = msg.__optionalTimestampDelegate.getOrCreate(msg) { TimestampInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> TimestampInternal.decodeWith(msg, decoder, config) }
            }
            TestAllTypesProto3InternalTags.OPTIONAL_FIELD_MASK -> {
                val target = msg.__optionalFieldMaskDelegate.getOrCreate(msg) { FieldMaskInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> FieldMaskInternal.decodeWith(msg, decoder, config) }
            }
            TestAllTypesProto3InternalTags.OPTIONAL_STRUCT -> {
                val target = msg.__optionalStructDelegate.getOrCreate(msg) { StructInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> StructInternal.decodeWith(msg, decoder, config) }
            }
            TestAllTypesProto3InternalTags.OPTIONAL_ANY -> {
                val target = msg.__optionalAnyDelegate.getOrCreate(msg) { AnyInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> AnyInternal.decodeWith(msg, decoder, config) }
            }
            TestAllTypesProto3InternalTags.OPTIONAL_VALUE -> {
                val target = msg.__optionalValueDelegate.getOrCreate(msg) { ValueInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> ValueInternal.decodeWith(msg, decoder, config) }
            }
            TestAllTypesProto3InternalTags.OPTIONAL_NULL_VALUE -> {
                msg.optionalNullValue = NullValue.fromNumber(decoder.readEnum())
            }
            TestAllTypesProto3InternalTags.OPTIONAL_EMPTY -> {
                val target = msg.__optionalEmptyDelegate.getOrCreate(msg) { EmptyInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> EmptyInternal.decodeWith(msg, decoder, config) }
            }
            TestAllTypesProto3InternalTags.REPEATED_DURATION -> {
                val target = msg.__repeatedDurationDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = DurationInternal()
                decoder.readMessage(elem.asInternal()) { msg, decoder -> DurationInternal.decodeWith(msg, decoder, config) }
                target.add(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_TIMESTAMP -> {
                val target = msg.__repeatedTimestampDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = TimestampInternal()
                decoder.readMessage(elem.asInternal()) { msg, decoder -> TimestampInternal.decodeWith(msg, decoder, config) }
                target.add(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_FIELDMASK -> {
                val target = msg.__repeatedFieldmaskDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = FieldMaskInternal()
                decoder.readMessage(elem.asInternal()) { msg, decoder -> FieldMaskInternal.decodeWith(msg, decoder, config) }
                target.add(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_STRUCT -> {
                val target = msg.__repeatedStructDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = StructInternal()
                decoder.readMessage(elem.asInternal()) { msg, decoder -> StructInternal.decodeWith(msg, decoder, config) }
                target.add(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_ANY -> {
                val target = msg.__repeatedAnyDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = AnyInternal()
                decoder.readMessage(elem.asInternal()) { msg, decoder -> AnyInternal.decodeWith(msg, decoder, config) }
                target.add(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_VALUE -> {
                val target = msg.__repeatedValueDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = ValueInternal()
                decoder.readMessage(elem.asInternal()) { msg, decoder -> ValueInternal.decodeWith(msg, decoder, config) }
                target.add(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_LIST_VALUE -> {
                val target = msg.__repeatedListValueDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = ListValueInternal()
                decoder.readMessage(elem.asInternal()) { msg, decoder -> ListValueInternal.decodeWith(msg, decoder, config) }
                target.add(elem)
            }
            TestAllTypesProto3InternalTags.REPEATED_EMPTY -> {
                val target = msg.__repeatedEmptyDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = EmptyInternal()
                decoder.readMessage(elem.asInternal()) { msg, decoder -> EmptyInternal.decodeWith(msg, decoder, config) }
                target.add(elem)
            }
            TestAllTypesProto3InternalTags.FIELDNAME1 -> {
                msg.fieldname1 = decoder.readInt32()
            }
            TestAllTypesProto3InternalTags.FIELD_NAME2 -> {
                msg.fieldName2 = decoder.readInt32()
            }
            TestAllTypesProto3InternalTags._FIELD_NAME3 -> {
                msg._fieldName3 = decoder.readInt32()
            }
            TestAllTypesProto3InternalTags.FIELD__NAME4_ -> {
                msg.fieldName4_ = decoder.readInt32()
            }
            TestAllTypesProto3InternalTags.FIELD0NAME5 -> {
                msg.field0name5 = decoder.readInt32()
            }
            TestAllTypesProto3InternalTags.FIELD_0_NAME6 -> {
                msg.field0Name6 = decoder.readInt32()
            }
            TestAllTypesProto3InternalTags.FIELDNAME7 -> {
                msg.fieldName7 = decoder.readInt32()
            }
            TestAllTypesProto3InternalTags.FIELDNAME8 -> {
                msg.fieldName8 = decoder.readInt32()
            }
            TestAllTypesProto3InternalTags.FIELD_NAME9 -> {
                msg.fieldName9 = decoder.readInt32()
            }
            TestAllTypesProto3InternalTags.FIELD_NAME10 -> {
                msg.fieldName10 = decoder.readInt32()
            }
            TestAllTypesProto3InternalTags.FIELD_NAME11 -> {
                msg.fieldNAME11 = decoder.readInt32()
            }
            TestAllTypesProto3InternalTags.FIELD_NAME12 -> {
                msg.fieldName12 = decoder.readInt32()
            }
            TestAllTypesProto3InternalTags.__FIELD_NAME13 -> {
                msg.__fieldName13 = decoder.readInt32()
            }
            TestAllTypesProto3InternalTags.__FIELD_NAME14 -> {
                msg.__fieldName14 = decoder.readInt32()
            }
            TestAllTypesProto3InternalTags.FIELD__NAME15 -> {
                msg.fieldName15 = decoder.readInt32()
            }
            TestAllTypesProto3InternalTags.FIELD__NAME16 -> {
                msg.fieldName16 = decoder.readInt32()
            }
            TestAllTypesProto3InternalTags.FIELD_NAME17__ -> {
                msg.fieldName17__ = decoder.readInt32()
            }
            TestAllTypesProto3InternalTags.FIELD_NAME18__ -> {
                msg.fieldName18__ = decoder.readInt32()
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

private fun TestAllTypesProto3Internal.computeSize(): Int {
    var __result = 0
    if (this.optionalInt32 != 0) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int32(this.optionalInt32)
    }

    if (this.optionalInt64 != 0L) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.int64(this.optionalInt64)
    }

    if (this.optionalUint32 != 0u) {
        __result += WireSize.tag(3, WireType.VARINT) + WireSize.uInt32(this.optionalUint32)
    }

    if (this.optionalUint64 != 0uL) {
        __result += WireSize.tag(4, WireType.VARINT) + WireSize.uInt64(this.optionalUint64)
    }

    if (this.optionalSint32 != 0) {
        __result += WireSize.tag(5, WireType.VARINT) + WireSize.sInt32(this.optionalSint32)
    }

    if (this.optionalSint64 != 0L) {
        __result += WireSize.tag(6, WireType.VARINT) + WireSize.sInt64(this.optionalSint64)
    }

    if (this.optionalFixed32 != 0u) {
        __result += WireSize.tag(7, WireType.FIXED32) + WireSize.fixed32(this.optionalFixed32)
    }

    if (this.optionalFixed64 != 0uL) {
        __result += WireSize.tag(8, WireType.FIXED64) + WireSize.fixed64(this.optionalFixed64)
    }

    if (this.optionalSfixed32 != 0) {
        __result += WireSize.tag(9, WireType.FIXED32) + WireSize.sFixed32(this.optionalSfixed32)
    }

    if (this.optionalSfixed64 != 0L) {
        __result += WireSize.tag(10, WireType.FIXED64) + WireSize.sFixed64(this.optionalSfixed64)
    }

    if (this.optionalFloat != 0.0f) {
        __result += WireSize.tag(11, WireType.FIXED32) + WireSize.float(this.optionalFloat)
    }

    if (this.optionalDouble != 0.0) {
        __result += WireSize.tag(12, WireType.FIXED64) + WireSize.double(this.optionalDouble)
    }

    if (this.optionalBool) {
        __result += WireSize.tag(13, WireType.VARINT) + WireSize.bool(this.optionalBool)
    }

    if (this.optionalString.isNotEmpty()) {
        __result += WireSize.string(this.optionalString).let { WireSize.tag(14, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (this.optionalBytes.isNotEmpty()) {
        __result += WireSize.bytes(this.optionalBytes).let { WireSize.tag(15, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalNestedMessage]) {
        __result += this.optionalNestedMessage.asInternal()._size.let { WireSize.tag(18, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalForeignMessage]) {
        __result += this.optionalForeignMessage.asInternal()._size.let { WireSize.tag(19, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (this.optionalNestedEnum != TestAllTypesProto3.NestedEnum.FOO) {
        __result += WireSize.tag(21, WireType.VARINT) + WireSize.enum(this.optionalNestedEnum.number)
    }

    if (this.optionalForeignEnum != ForeignEnum.FOREIGN_FOO) {
        __result += WireSize.tag(22, WireType.VARINT) + WireSize.enum(this.optionalForeignEnum.number)
    }

    if (this.optionalAliasedEnum != TestAllTypesProto3.AliasedEnum.ALIAS_FOO) {
        __result += WireSize.tag(23, WireType.VARINT) + WireSize.enum(this.optionalAliasedEnum.number)
    }

    if (this.optionalStringPiece.isNotEmpty()) {
        __result += WireSize.string(this.optionalStringPiece).let { WireSize.tag(24, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (this.optionalCord.isNotEmpty()) {
        __result += WireSize.string(this.optionalCord).let { WireSize.tag(25, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.recursiveMessage]) {
        __result += this.recursiveMessage.asInternal()._size.let { WireSize.tag(27, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (this.repeatedInt32.isNotEmpty()) {
        __repeatedInt32PackedSize = WireSize.packedInt32(this.repeatedInt32 as IntArrayList)
        __result += __repeatedInt32PackedSize.let { WireSize.tag(31, WireType.VARINT) + WireSize.int32(it) + it }
    }

    if (this.repeatedInt64.isNotEmpty()) {
        __repeatedInt64PackedSize = WireSize.packedInt64(this.repeatedInt64 as LongArrayList)
        __result += __repeatedInt64PackedSize.let { WireSize.tag(32, WireType.VARINT) + WireSize.int32(it) + it }
    }

    if (this.repeatedUint32.isNotEmpty()) {
        __repeatedUint32PackedSize = WireSize.packedUInt32(this.repeatedUint32 as UIntArrayList)
        __result += __repeatedUint32PackedSize.let { WireSize.tag(33, WireType.VARINT) + WireSize.int32(it) + it }
    }

    if (this.repeatedUint64.isNotEmpty()) {
        __repeatedUint64PackedSize = WireSize.packedUInt64(this.repeatedUint64 as ULongArrayList)
        __result += __repeatedUint64PackedSize.let { WireSize.tag(34, WireType.VARINT) + WireSize.int32(it) + it }
    }

    if (this.repeatedSint32.isNotEmpty()) {
        __repeatedSint32PackedSize = WireSize.packedSInt32(this.repeatedSint32 as IntArrayList)
        __result += __repeatedSint32PackedSize.let { WireSize.tag(35, WireType.VARINT) + WireSize.int32(it) + it }
    }

    if (this.repeatedSint64.isNotEmpty()) {
        __repeatedSint64PackedSize = WireSize.packedSInt64(this.repeatedSint64 as LongArrayList)
        __result += __repeatedSint64PackedSize.let { WireSize.tag(36, WireType.VARINT) + WireSize.int32(it) + it }
    }

    if (this.repeatedFixed32.isNotEmpty()) {
        __result += WireSize.packedFixed32(this.repeatedFixed32 as UIntArrayList).let { WireSize.tag(37, WireType.FIXED32) + WireSize.int32(it) + it }
    }

    if (this.repeatedFixed64.isNotEmpty()) {
        __result += WireSize.packedFixed64(this.repeatedFixed64 as ULongArrayList).let { WireSize.tag(38, WireType.FIXED64) + WireSize.int32(it) + it }
    }

    if (this.repeatedSfixed32.isNotEmpty()) {
        __result += WireSize.packedSFixed32(this.repeatedSfixed32 as IntArrayList).let { WireSize.tag(39, WireType.FIXED32) + WireSize.int32(it) + it }
    }

    if (this.repeatedSfixed64.isNotEmpty()) {
        __result += WireSize.packedSFixed64(this.repeatedSfixed64 as LongArrayList).let { WireSize.tag(40, WireType.FIXED64) + WireSize.int32(it) + it }
    }

    if (this.repeatedFloat.isNotEmpty()) {
        __result += WireSize.packedFloat(this.repeatedFloat as FloatArrayList).let { WireSize.tag(41, WireType.FIXED32) + WireSize.int32(it) + it }
    }

    if (this.repeatedDouble.isNotEmpty()) {
        __result += WireSize.packedDouble(this.repeatedDouble as DoubleArrayList).let { WireSize.tag(42, WireType.FIXED64) + WireSize.int32(it) + it }
    }

    if (this.repeatedBool.isNotEmpty()) {
        __result += WireSize.packedBool(this.repeatedBool as BooleanArrayList).let { WireSize.tag(43, WireType.VARINT) + WireSize.int32(it) + it }
    }

    if (this.repeatedString.isNotEmpty()) {
        __result += this.repeatedString.sumOf { element -> WireSize.string(element).let { WireSize.tag(44, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    if (this.repeatedBytes.isNotEmpty()) {
        __result += this.repeatedBytes.sumOf { element -> WireSize.bytes(element).let { WireSize.tag(45, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    if (this.repeatedNestedMessage.isNotEmpty()) {
        __result += this.repeatedNestedMessage.sumOf { element -> element.asInternal()._size.let { WireSize.tag(48, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    if (this.repeatedForeignMessage.isNotEmpty()) {
        __result += this.repeatedForeignMessage.sumOf { element -> element.asInternal()._size.let { WireSize.tag(49, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    if (this.repeatedNestedEnum.isNotEmpty()) {
        __repeatedNestedEnumPackedSize = WireSize.packedEnum(this.repeatedNestedEnum.mapToIntArrayList { it.number })
        __result += __repeatedNestedEnumPackedSize.let { WireSize.tag(51, WireType.VARINT) + WireSize.int32(it) + it }
    }

    if (this.repeatedForeignEnum.isNotEmpty()) {
        __repeatedForeignEnumPackedSize = WireSize.packedEnum(this.repeatedForeignEnum.mapToIntArrayList { it.number })
        __result += __repeatedForeignEnumPackedSize.let { WireSize.tag(52, WireType.VARINT) + WireSize.int32(it) + it }
    }

    if (this.repeatedStringPiece.isNotEmpty()) {
        __result += this.repeatedStringPiece.sumOf { element -> WireSize.string(element).let { WireSize.tag(54, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    if (this.repeatedCord.isNotEmpty()) {
        __result += this.repeatedCord.sumOf { element -> WireSize.string(element).let { WireSize.tag(55, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    if (this.packedInt32.isNotEmpty()) {
        __packedInt32PackedSize = WireSize.packedInt32(this.packedInt32 as IntArrayList)
        __result += __packedInt32PackedSize.let { WireSize.tag(75, WireType.VARINT) + WireSize.int32(it) + it }
    }

    if (this.packedInt64.isNotEmpty()) {
        __packedInt64PackedSize = WireSize.packedInt64(this.packedInt64 as LongArrayList)
        __result += __packedInt64PackedSize.let { WireSize.tag(76, WireType.VARINT) + WireSize.int32(it) + it }
    }

    if (this.packedUint32.isNotEmpty()) {
        __packedUint32PackedSize = WireSize.packedUInt32(this.packedUint32 as UIntArrayList)
        __result += __packedUint32PackedSize.let { WireSize.tag(77, WireType.VARINT) + WireSize.int32(it) + it }
    }

    if (this.packedUint64.isNotEmpty()) {
        __packedUint64PackedSize = WireSize.packedUInt64(this.packedUint64 as ULongArrayList)
        __result += __packedUint64PackedSize.let { WireSize.tag(78, WireType.VARINT) + WireSize.int32(it) + it }
    }

    if (this.packedSint32.isNotEmpty()) {
        __packedSint32PackedSize = WireSize.packedSInt32(this.packedSint32 as IntArrayList)
        __result += __packedSint32PackedSize.let { WireSize.tag(79, WireType.VARINT) + WireSize.int32(it) + it }
    }

    if (this.packedSint64.isNotEmpty()) {
        __packedSint64PackedSize = WireSize.packedSInt64(this.packedSint64 as LongArrayList)
        __result += __packedSint64PackedSize.let { WireSize.tag(80, WireType.VARINT) + WireSize.int32(it) + it }
    }

    if (this.packedFixed32.isNotEmpty()) {
        __result += WireSize.packedFixed32(this.packedFixed32 as UIntArrayList).let { WireSize.tag(81, WireType.FIXED32) + WireSize.int32(it) + it }
    }

    if (this.packedFixed64.isNotEmpty()) {
        __result += WireSize.packedFixed64(this.packedFixed64 as ULongArrayList).let { WireSize.tag(82, WireType.FIXED64) + WireSize.int32(it) + it }
    }

    if (this.packedSfixed32.isNotEmpty()) {
        __result += WireSize.packedSFixed32(this.packedSfixed32 as IntArrayList).let { WireSize.tag(83, WireType.FIXED32) + WireSize.int32(it) + it }
    }

    if (this.packedSfixed64.isNotEmpty()) {
        __result += WireSize.packedSFixed64(this.packedSfixed64 as LongArrayList).let { WireSize.tag(84, WireType.FIXED64) + WireSize.int32(it) + it }
    }

    if (this.packedFloat.isNotEmpty()) {
        __result += WireSize.packedFloat(this.packedFloat as FloatArrayList).let { WireSize.tag(85, WireType.FIXED32) + WireSize.int32(it) + it }
    }

    if (this.packedDouble.isNotEmpty()) {
        __result += WireSize.packedDouble(this.packedDouble as DoubleArrayList).let { WireSize.tag(86, WireType.FIXED64) + WireSize.int32(it) + it }
    }

    if (this.packedBool.isNotEmpty()) {
        __result += WireSize.packedBool(this.packedBool as BooleanArrayList).let { WireSize.tag(87, WireType.VARINT) + WireSize.int32(it) + it }
    }

    if (this.packedNestedEnum.isNotEmpty()) {
        __packedNestedEnumPackedSize = WireSize.packedEnum(this.packedNestedEnum.mapToIntArrayList { it.number })
        __result += __packedNestedEnumPackedSize.let { WireSize.tag(88, WireType.VARINT) + WireSize.int32(it) + it }
    }

    if (this.unpackedInt32.isNotEmpty()) {
        __result += (this.unpackedInt32 as IntArrayList).sumOfInt { element -> WireSize.tag(89, WireType.VARINT) + WireSize.int32(element) }
    }

    if (this.unpackedInt64.isNotEmpty()) {
        __result += (this.unpackedInt64 as LongArrayList).sumOfLong { element -> WireSize.tag(90, WireType.VARINT) + WireSize.int64(element) }
    }

    if (this.unpackedUint32.isNotEmpty()) {
        __result += (this.unpackedUint32 as UIntArrayList).sumOfUInt { element -> WireSize.tag(91, WireType.VARINT) + WireSize.uInt32(element) }
    }

    if (this.unpackedUint64.isNotEmpty()) {
        __result += (this.unpackedUint64 as ULongArrayList).sumOfULong { element -> WireSize.tag(92, WireType.VARINT) + WireSize.uInt64(element) }
    }

    if (this.unpackedSint32.isNotEmpty()) {
        __result += (this.unpackedSint32 as IntArrayList).sumOfInt { element -> WireSize.tag(93, WireType.VARINT) + WireSize.sInt32(element) }
    }

    if (this.unpackedSint64.isNotEmpty()) {
        __result += (this.unpackedSint64 as LongArrayList).sumOfLong { element -> WireSize.tag(94, WireType.VARINT) + WireSize.sInt64(element) }
    }

    if (this.unpackedFixed32.isNotEmpty()) {
        __result += (this.unpackedFixed32 as UIntArrayList).sumOfUInt { element -> WireSize.tag(95, WireType.FIXED32) + WireSize.fixed32(element) }
    }

    if (this.unpackedFixed64.isNotEmpty()) {
        __result += (this.unpackedFixed64 as ULongArrayList).sumOfULong { element -> WireSize.tag(96, WireType.FIXED64) + WireSize.fixed64(element) }
    }

    if (this.unpackedSfixed32.isNotEmpty()) {
        __result += (this.unpackedSfixed32 as IntArrayList).sumOfInt { element -> WireSize.tag(97, WireType.FIXED32) + WireSize.sFixed32(element) }
    }

    if (this.unpackedSfixed64.isNotEmpty()) {
        __result += (this.unpackedSfixed64 as LongArrayList).sumOfLong { element -> WireSize.tag(98, WireType.FIXED64) + WireSize.sFixed64(element) }
    }

    if (this.unpackedFloat.isNotEmpty()) {
        __result += (this.unpackedFloat as FloatArrayList).sumOfFloat { element -> WireSize.tag(99, WireType.FIXED32) + WireSize.float(element) }
    }

    if (this.unpackedDouble.isNotEmpty()) {
        __result += (this.unpackedDouble as DoubleArrayList).sumOfDouble { element -> WireSize.tag(100, WireType.FIXED64) + WireSize.double(element) }
    }

    if (this.unpackedBool.isNotEmpty()) {
        __result += (this.unpackedBool as BooleanArrayList).sumOfBoolean { element -> WireSize.tag(101, WireType.VARINT) + WireSize.bool(element) }
    }

    if (this.unpackedNestedEnum.isNotEmpty()) {
        __result += this.unpackedNestedEnum.sumOf { element -> WireSize.tag(102, WireType.VARINT) + WireSize.enum(element.number) }
    }

    if (this.mapInt32Int32.isNotEmpty()) {
        __result += this.mapInt32Int32.entries.sumOf { kEntry ->
            TestAllTypesProto3Internal.MapInt32Int32EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(56, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapInt64Int64.isNotEmpty()) {
        __result += this.mapInt64Int64.entries.sumOf { kEntry ->
            TestAllTypesProto3Internal.MapInt64Int64EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(57, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapUint32Uint32.isNotEmpty()) {
        __result += this.mapUint32Uint32.entries.sumOf { kEntry ->
            TestAllTypesProto3Internal.MapUint32Uint32EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(58, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapUint64Uint64.isNotEmpty()) {
        __result += this.mapUint64Uint64.entries.sumOf { kEntry ->
            TestAllTypesProto3Internal.MapUint64Uint64EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(59, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapSint32Sint32.isNotEmpty()) {
        __result += this.mapSint32Sint32.entries.sumOf { kEntry ->
            TestAllTypesProto3Internal.MapSint32Sint32EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(60, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapSint64Sint64.isNotEmpty()) {
        __result += this.mapSint64Sint64.entries.sumOf { kEntry ->
            TestAllTypesProto3Internal.MapSint64Sint64EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(61, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapFixed32Fixed32.isNotEmpty()) {
        __result += this.mapFixed32Fixed32.entries.sumOf { kEntry ->
            TestAllTypesProto3Internal.MapFixed32Fixed32EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(62, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapFixed64Fixed64.isNotEmpty()) {
        __result += this.mapFixed64Fixed64.entries.sumOf { kEntry ->
            TestAllTypesProto3Internal.MapFixed64Fixed64EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(63, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapSfixed32Sfixed32.isNotEmpty()) {
        __result += this.mapSfixed32Sfixed32.entries.sumOf { kEntry ->
            TestAllTypesProto3Internal.MapSfixed32Sfixed32EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(64, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapSfixed64Sfixed64.isNotEmpty()) {
        __result += this.mapSfixed64Sfixed64.entries.sumOf { kEntry ->
            TestAllTypesProto3Internal.MapSfixed64Sfixed64EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(65, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapInt32Float.isNotEmpty()) {
        __result += this.mapInt32Float.entries.sumOf { kEntry ->
            TestAllTypesProto3Internal.MapInt32FloatEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(66, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapInt32Double.isNotEmpty()) {
        __result += this.mapInt32Double.entries.sumOf { kEntry ->
            TestAllTypesProto3Internal.MapInt32DoubleEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(67, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapBoolBool.isNotEmpty()) {
        __result += this.mapBoolBool.entries.sumOf { kEntry ->
            TestAllTypesProto3Internal.MapBoolBoolEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(68, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapStringString.isNotEmpty()) {
        __result += this.mapStringString.entries.sumOf { kEntry ->
            TestAllTypesProto3Internal.MapStringStringEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(69, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapStringBytes.isNotEmpty()) {
        __result += this.mapStringBytes.entries.sumOf { kEntry ->
            TestAllTypesProto3Internal.MapStringBytesEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(70, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapStringNestedMessage.isNotEmpty()) {
        __result += this.mapStringNestedMessage.entries.sumOf { kEntry ->
            TestAllTypesProto3Internal.MapStringNestedMessageEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(71, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapStringForeignMessage.isNotEmpty()) {
        __result += this.mapStringForeignMessage.entries.sumOf { kEntry ->
            TestAllTypesProto3Internal.MapStringForeignMessageEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(72, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapStringNestedEnum.isNotEmpty()) {
        __result += this.mapStringNestedEnum.entries.sumOf { kEntry ->
            TestAllTypesProto3Internal.MapStringNestedEnumEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(73, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapStringForeignEnum.isNotEmpty()) {
        __result += this.mapStringForeignEnum.entries.sumOf { kEntry ->
            TestAllTypesProto3Internal.MapStringForeignEnumEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(74, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.oneofUint32]) {
        __result += WireSize.tag(111, WireType.VARINT) + WireSize.uInt32(this.oneofUint32)
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.oneofNestedMessage]) {
        __result += this.oneofNestedMessage.asInternal()._size.let { WireSize.tag(112, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.oneofString]) {
        __result += WireSize.string(this.oneofString).let { WireSize.tag(113, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.oneofBytes]) {
        __result += WireSize.bytes(this.oneofBytes).let { WireSize.tag(114, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.oneofBool]) {
        __result += WireSize.tag(115, WireType.VARINT) + WireSize.bool(this.oneofBool)
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.oneofUint64]) {
        __result += WireSize.tag(116, WireType.VARINT) + WireSize.uInt64(this.oneofUint64)
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.oneofFloat]) {
        __result += WireSize.tag(117, WireType.FIXED32) + WireSize.float(this.oneofFloat)
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.oneofDouble]) {
        __result += WireSize.tag(118, WireType.FIXED64) + WireSize.double(this.oneofDouble)
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.oneofEnum]) {
        __result += WireSize.tag(119, WireType.VARINT) + WireSize.enum(this.oneofEnum.number)
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.oneofNullValue]) {
        __result += WireSize.tag(120, WireType.VARINT) + WireSize.enum(this.oneofNullValue.number)
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalBoolWrapper]) {
        __result += this.optionalBoolWrapper.asInternal()._size.let { WireSize.tag(201, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalInt32Wrapper]) {
        __result += this.optionalInt32Wrapper.asInternal()._size.let { WireSize.tag(202, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalInt64Wrapper]) {
        __result += this.optionalInt64Wrapper.asInternal()._size.let { WireSize.tag(203, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalUint32Wrapper]) {
        __result += this.optionalUint32Wrapper.asInternal()._size.let { WireSize.tag(204, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalUint64Wrapper]) {
        __result += this.optionalUint64Wrapper.asInternal()._size.let { WireSize.tag(205, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalFloatWrapper]) {
        __result += this.optionalFloatWrapper.asInternal()._size.let { WireSize.tag(206, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalDoubleWrapper]) {
        __result += this.optionalDoubleWrapper.asInternal()._size.let { WireSize.tag(207, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalStringWrapper]) {
        __result += this.optionalStringWrapper.asInternal()._size.let { WireSize.tag(208, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalBytesWrapper]) {
        __result += this.optionalBytesWrapper.asInternal()._size.let { WireSize.tag(209, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (this.repeatedBoolWrapper.isNotEmpty()) {
        __result += this.repeatedBoolWrapper.sumOf { element -> element.asInternal()._size.let { WireSize.tag(211, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    if (this.repeatedInt32Wrapper.isNotEmpty()) {
        __result += this.repeatedInt32Wrapper.sumOf { element -> element.asInternal()._size.let { WireSize.tag(212, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    if (this.repeatedInt64Wrapper.isNotEmpty()) {
        __result += this.repeatedInt64Wrapper.sumOf { element -> element.asInternal()._size.let { WireSize.tag(213, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    if (this.repeatedUint32Wrapper.isNotEmpty()) {
        __result += this.repeatedUint32Wrapper.sumOf { element -> element.asInternal()._size.let { WireSize.tag(214, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    if (this.repeatedUint64Wrapper.isNotEmpty()) {
        __result += this.repeatedUint64Wrapper.sumOf { element -> element.asInternal()._size.let { WireSize.tag(215, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    if (this.repeatedFloatWrapper.isNotEmpty()) {
        __result += this.repeatedFloatWrapper.sumOf { element -> element.asInternal()._size.let { WireSize.tag(216, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    if (this.repeatedDoubleWrapper.isNotEmpty()) {
        __result += this.repeatedDoubleWrapper.sumOf { element -> element.asInternal()._size.let { WireSize.tag(217, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    if (this.repeatedStringWrapper.isNotEmpty()) {
        __result += this.repeatedStringWrapper.sumOf { element -> element.asInternal()._size.let { WireSize.tag(218, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    if (this.repeatedBytesWrapper.isNotEmpty()) {
        __result += this.repeatedBytesWrapper.sumOf { element -> element.asInternal()._size.let { WireSize.tag(219, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalDuration]) {
        __result += this.optionalDuration.asInternal()._size.let { WireSize.tag(301, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalTimestamp]) {
        __result += this.optionalTimestamp.asInternal()._size.let { WireSize.tag(302, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalFieldMask]) {
        __result += this.optionalFieldMask.asInternal()._size.let { WireSize.tag(303, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalStruct]) {
        __result += this.optionalStruct.asInternal()._size.let { WireSize.tag(304, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalAny]) {
        __result += this.optionalAny.asInternal()._size.let { WireSize.tag(305, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalValue]) {
        __result += this.optionalValue.asInternal()._size.let { WireSize.tag(306, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (this.optionalNullValue != NullValue.NULL_VALUE) {
        __result += WireSize.tag(307, WireType.VARINT) + WireSize.enum(this.optionalNullValue.number)
    }

    if (presenceMask[TestAllTypesProto3Internal.PresenceIndices.optionalEmpty]) {
        __result += this.optionalEmpty.asInternal()._size.let { WireSize.tag(308, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (this.repeatedDuration.isNotEmpty()) {
        __result += this.repeatedDuration.sumOf { element -> element.asInternal()._size.let { WireSize.tag(311, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    if (this.repeatedTimestamp.isNotEmpty()) {
        __result += this.repeatedTimestamp.sumOf { element -> element.asInternal()._size.let { WireSize.tag(312, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    if (this.repeatedFieldmask.isNotEmpty()) {
        __result += this.repeatedFieldmask.sumOf { element -> element.asInternal()._size.let { WireSize.tag(313, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    if (this.repeatedStruct.isNotEmpty()) {
        __result += this.repeatedStruct.sumOf { element -> element.asInternal()._size.let { WireSize.tag(324, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    if (this.repeatedAny.isNotEmpty()) {
        __result += this.repeatedAny.sumOf { element -> element.asInternal()._size.let { WireSize.tag(315, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    if (this.repeatedValue.isNotEmpty()) {
        __result += this.repeatedValue.sumOf { element -> element.asInternal()._size.let { WireSize.tag(316, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    if (this.repeatedListValue.isNotEmpty()) {
        __result += this.repeatedListValue.sumOf { element -> element.asInternal()._size.let { WireSize.tag(317, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    if (this.repeatedEmpty.isNotEmpty()) {
        __result += this.repeatedEmpty.sumOf { element -> element.asInternal()._size.let { WireSize.tag(318, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    if (this.fieldname1 != 0) {
        __result += WireSize.tag(401, WireType.VARINT) + WireSize.int32(this.fieldname1)
    }

    if (this.fieldName2 != 0) {
        __result += WireSize.tag(402, WireType.VARINT) + WireSize.int32(this.fieldName2)
    }

    if (this._fieldName3 != 0) {
        __result += WireSize.tag(403, WireType.VARINT) + WireSize.int32(this._fieldName3)
    }

    if (this.fieldName4_ != 0) {
        __result += WireSize.tag(404, WireType.VARINT) + WireSize.int32(this.fieldName4_)
    }

    if (this.field0name5 != 0) {
        __result += WireSize.tag(405, WireType.VARINT) + WireSize.int32(this.field0name5)
    }

    if (this.field0Name6 != 0) {
        __result += WireSize.tag(406, WireType.VARINT) + WireSize.int32(this.field0Name6)
    }

    if (this.fieldName7 != 0) {
        __result += WireSize.tag(407, WireType.VARINT) + WireSize.int32(this.fieldName7)
    }

    if (this.fieldName8 != 0) {
        __result += WireSize.tag(408, WireType.VARINT) + WireSize.int32(this.fieldName8)
    }

    if (this.fieldName9 != 0) {
        __result += WireSize.tag(409, WireType.VARINT) + WireSize.int32(this.fieldName9)
    }

    if (this.fieldName10 != 0) {
        __result += WireSize.tag(410, WireType.VARINT) + WireSize.int32(this.fieldName10)
    }

    if (this.fieldNAME11 != 0) {
        __result += WireSize.tag(411, WireType.VARINT) + WireSize.int32(this.fieldNAME11)
    }

    if (this.fieldName12 != 0) {
        __result += WireSize.tag(412, WireType.VARINT) + WireSize.int32(this.fieldName12)
    }

    if (this.__fieldName13 != 0) {
        __result += WireSize.tag(413, WireType.VARINT) + WireSize.int32(this.__fieldName13)
    }

    if (this.__fieldName14 != 0) {
        __result += WireSize.tag(414, WireType.VARINT) + WireSize.int32(this.__fieldName14)
    }

    if (this.fieldName15 != 0) {
        __result += WireSize.tag(415, WireType.VARINT) + WireSize.int32(this.fieldName15)
    }

    if (this.fieldName16 != 0) {
        __result += WireSize.tag(416, WireType.VARINT) + WireSize.int32(this.fieldName16)
    }

    if (this.fieldName17__ != 0) {
        __result += WireSize.tag(417, WireType.VARINT) + WireSize.int32(this.fieldName17__)
    }

    if (this.fieldName18__ != 0) {
        __result += WireSize.tag(418, WireType.VARINT) + WireSize.int32(this.fieldName18__)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto3.asInternal(): TestAllTypesProto3Internal {
    return this as? TestAllTypesProto3Internal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun ForeignMessageInternal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (this.c != 0) {
        encoder.writeInt32(fieldNr = 1, value = this.c)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun ForeignMessageInternal.Companion.decodeWith(
    msg: ForeignMessageInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            ForeignMessageInternalTags.C -> {
                msg.c = decoder.readInt32()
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

private fun ForeignMessageInternal.computeSize(): Int {
    var __result = 0
    if (this.c != 0) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int32(this.c)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun ForeignMessage.asInternal(): ForeignMessageInternal {
    return this as? ForeignMessageInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun NullHypothesisProto3Internal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    // no fields to encode
    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun NullHypothesisProto3Internal.Companion.decodeWith(
    msg: NullHypothesisProto3Internal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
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

private fun NullHypothesisProto3Internal.computeSize(): Int {
    var __result = 0
    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun NullHypothesisProto3.asInternal(): NullHypothesisProto3Internal {
    return this as? NullHypothesisProto3Internal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun EnumOnlyProto3Internal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    // no fields to encode
    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun EnumOnlyProto3Internal.Companion.decodeWith(
    msg: EnumOnlyProto3Internal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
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

private fun EnumOnlyProto3Internal.computeSize(): Int {
    var __result = 0
    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun EnumOnlyProto3.asInternal(): EnumOnlyProto3Internal {
    return this as? EnumOnlyProto3Internal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun TestAllTypesProto3Internal.NestedMessageInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (this.a != 0) {
        encoder.writeInt32(fieldNr = 1, value = this.a)
    }

    if (presenceMask[TestAllTypesProto3Internal.NestedMessageInternal.PresenceIndices.corecursive]) {
        encoder.writeMessage(fieldNr = 2, value = this.corecursive.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllTypesProto3Internal.NestedMessageInternal.Companion.decodeWith(
    msg: TestAllTypesProto3Internal.NestedMessageInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto3InternalTags.NestedMessageInternalTags.A -> {
                msg.a = decoder.readInt32()
            }
            TestAllTypesProto3InternalTags.NestedMessageInternalTags.CORECURSIVE -> {
                val target = msg.__corecursiveDelegate.getOrCreate(msg) { TestAllTypesProto3Internal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> TestAllTypesProto3Internal.decodeWith(msg, decoder, config) }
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

private fun TestAllTypesProto3Internal.NestedMessageInternal.computeSize(): Int {
    var __result = 0
    if (this.a != 0) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int32(this.a)
    }

    if (presenceMask[TestAllTypesProto3Internal.NestedMessageInternal.PresenceIndices.corecursive]) {
        __result += this.corecursive.asInternal()._size.let { WireSize.tag(2, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto3.NestedMessage.asInternal(): TestAllTypesProto3Internal.NestedMessageInternal {
    return this as? TestAllTypesProto3Internal.NestedMessageInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapInt32Int32EntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (this.key != 0) {
        encoder.writeInt32(fieldNr = 1, value = this.key)
    }

    if (this.value != 0) {
        encoder.writeInt32(fieldNr = 2, value = this.value)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapInt32Int32EntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto3Internal.MapInt32Int32EntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto3InternalTags.MapInt32Int32EntryInternalTags.KEY -> {
                msg.key = decoder.readInt32()
            }
            TestAllTypesProto3InternalTags.MapInt32Int32EntryInternalTags.VALUE -> {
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

private fun TestAllTypesProto3Internal.MapInt32Int32EntryInternal.computeSize(): Int {
    var __result = 0
    if (this.key != 0) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int32(this.key)
    }

    if (this.value != 0) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.int32(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapInt32Int32EntryInternal.asInternal(): TestAllTypesProto3Internal.MapInt32Int32EntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapInt64Int64EntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (this.key != 0L) {
        encoder.writeInt64(fieldNr = 1, value = this.key)
    }

    if (this.value != 0L) {
        encoder.writeInt64(fieldNr = 2, value = this.value)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapInt64Int64EntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto3Internal.MapInt64Int64EntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto3InternalTags.MapInt64Int64EntryInternalTags.KEY -> {
                msg.key = decoder.readInt64()
            }
            TestAllTypesProto3InternalTags.MapInt64Int64EntryInternalTags.VALUE -> {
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

private fun TestAllTypesProto3Internal.MapInt64Int64EntryInternal.computeSize(): Int {
    var __result = 0
    if (this.key != 0L) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int64(this.key)
    }

    if (this.value != 0L) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.int64(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapInt64Int64EntryInternal.asInternal(): TestAllTypesProto3Internal.MapInt64Int64EntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapUint32Uint32EntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (this.key != 0u) {
        encoder.writeUInt32(fieldNr = 1, value = this.key)
    }

    if (this.value != 0u) {
        encoder.writeUInt32(fieldNr = 2, value = this.value)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapUint32Uint32EntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto3Internal.MapUint32Uint32EntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto3InternalTags.MapUint32Uint32EntryInternalTags.KEY -> {
                msg.key = decoder.readUInt32()
            }
            TestAllTypesProto3InternalTags.MapUint32Uint32EntryInternalTags.VALUE -> {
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

private fun TestAllTypesProto3Internal.MapUint32Uint32EntryInternal.computeSize(): Int {
    var __result = 0
    if (this.key != 0u) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.uInt32(this.key)
    }

    if (this.value != 0u) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.uInt32(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapUint32Uint32EntryInternal.asInternal(): TestAllTypesProto3Internal.MapUint32Uint32EntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapUint64Uint64EntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (this.key != 0uL) {
        encoder.writeUInt64(fieldNr = 1, value = this.key)
    }

    if (this.value != 0uL) {
        encoder.writeUInt64(fieldNr = 2, value = this.value)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapUint64Uint64EntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto3Internal.MapUint64Uint64EntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto3InternalTags.MapUint64Uint64EntryInternalTags.KEY -> {
                msg.key = decoder.readUInt64()
            }
            TestAllTypesProto3InternalTags.MapUint64Uint64EntryInternalTags.VALUE -> {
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

private fun TestAllTypesProto3Internal.MapUint64Uint64EntryInternal.computeSize(): Int {
    var __result = 0
    if (this.key != 0uL) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.uInt64(this.key)
    }

    if (this.value != 0uL) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.uInt64(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapUint64Uint64EntryInternal.asInternal(): TestAllTypesProto3Internal.MapUint64Uint64EntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapSint32Sint32EntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (this.key != 0) {
        encoder.writeSInt32(fieldNr = 1, value = this.key)
    }

    if (this.value != 0) {
        encoder.writeSInt32(fieldNr = 2, value = this.value)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapSint32Sint32EntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto3Internal.MapSint32Sint32EntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto3InternalTags.MapSint32Sint32EntryInternalTags.KEY -> {
                msg.key = decoder.readSInt32()
            }
            TestAllTypesProto3InternalTags.MapSint32Sint32EntryInternalTags.VALUE -> {
                msg.value = decoder.readSInt32()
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

private fun TestAllTypesProto3Internal.MapSint32Sint32EntryInternal.computeSize(): Int {
    var __result = 0
    if (this.key != 0) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.sInt32(this.key)
    }

    if (this.value != 0) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.sInt32(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapSint32Sint32EntryInternal.asInternal(): TestAllTypesProto3Internal.MapSint32Sint32EntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapSint64Sint64EntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (this.key != 0L) {
        encoder.writeSInt64(fieldNr = 1, value = this.key)
    }

    if (this.value != 0L) {
        encoder.writeSInt64(fieldNr = 2, value = this.value)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapSint64Sint64EntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto3Internal.MapSint64Sint64EntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto3InternalTags.MapSint64Sint64EntryInternalTags.KEY -> {
                msg.key = decoder.readSInt64()
            }
            TestAllTypesProto3InternalTags.MapSint64Sint64EntryInternalTags.VALUE -> {
                msg.value = decoder.readSInt64()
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

private fun TestAllTypesProto3Internal.MapSint64Sint64EntryInternal.computeSize(): Int {
    var __result = 0
    if (this.key != 0L) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.sInt64(this.key)
    }

    if (this.value != 0L) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.sInt64(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapSint64Sint64EntryInternal.asInternal(): TestAllTypesProto3Internal.MapSint64Sint64EntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapFixed32Fixed32EntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (this.key != 0u) {
        encoder.writeFixed32(fieldNr = 1, value = this.key)
    }

    if (this.value != 0u) {
        encoder.writeFixed32(fieldNr = 2, value = this.value)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapFixed32Fixed32EntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto3Internal.MapFixed32Fixed32EntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto3InternalTags.MapFixed32Fixed32EntryInternalTags.KEY -> {
                msg.key = decoder.readFixed32()
            }
            TestAllTypesProto3InternalTags.MapFixed32Fixed32EntryInternalTags.VALUE -> {
                msg.value = decoder.readFixed32()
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

private fun TestAllTypesProto3Internal.MapFixed32Fixed32EntryInternal.computeSize(): Int {
    var __result = 0
    if (this.key != 0u) {
        __result += WireSize.tag(1, WireType.FIXED32) + WireSize.fixed32(this.key)
    }

    if (this.value != 0u) {
        __result += WireSize.tag(2, WireType.FIXED32) + WireSize.fixed32(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapFixed32Fixed32EntryInternal.asInternal(): TestAllTypesProto3Internal.MapFixed32Fixed32EntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapFixed64Fixed64EntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (this.key != 0uL) {
        encoder.writeFixed64(fieldNr = 1, value = this.key)
    }

    if (this.value != 0uL) {
        encoder.writeFixed64(fieldNr = 2, value = this.value)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapFixed64Fixed64EntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto3Internal.MapFixed64Fixed64EntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto3InternalTags.MapFixed64Fixed64EntryInternalTags.KEY -> {
                msg.key = decoder.readFixed64()
            }
            TestAllTypesProto3InternalTags.MapFixed64Fixed64EntryInternalTags.VALUE -> {
                msg.value = decoder.readFixed64()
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

private fun TestAllTypesProto3Internal.MapFixed64Fixed64EntryInternal.computeSize(): Int {
    var __result = 0
    if (this.key != 0uL) {
        __result += WireSize.tag(1, WireType.FIXED64) + WireSize.fixed64(this.key)
    }

    if (this.value != 0uL) {
        __result += WireSize.tag(2, WireType.FIXED64) + WireSize.fixed64(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapFixed64Fixed64EntryInternal.asInternal(): TestAllTypesProto3Internal.MapFixed64Fixed64EntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapSfixed32Sfixed32EntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (this.key != 0) {
        encoder.writeSFixed32(fieldNr = 1, value = this.key)
    }

    if (this.value != 0) {
        encoder.writeSFixed32(fieldNr = 2, value = this.value)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapSfixed32Sfixed32EntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto3Internal.MapSfixed32Sfixed32EntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto3InternalTags.MapSfixed32Sfixed32EntryInternalTags.KEY -> {
                msg.key = decoder.readSFixed32()
            }
            TestAllTypesProto3InternalTags.MapSfixed32Sfixed32EntryInternalTags.VALUE -> {
                msg.value = decoder.readSFixed32()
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

private fun TestAllTypesProto3Internal.MapSfixed32Sfixed32EntryInternal.computeSize(): Int {
    var __result = 0
    if (this.key != 0) {
        __result += WireSize.tag(1, WireType.FIXED32) + WireSize.sFixed32(this.key)
    }

    if (this.value != 0) {
        __result += WireSize.tag(2, WireType.FIXED32) + WireSize.sFixed32(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapSfixed32Sfixed32EntryInternal.asInternal(): TestAllTypesProto3Internal.MapSfixed32Sfixed32EntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapSfixed64Sfixed64EntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (this.key != 0L) {
        encoder.writeSFixed64(fieldNr = 1, value = this.key)
    }

    if (this.value != 0L) {
        encoder.writeSFixed64(fieldNr = 2, value = this.value)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapSfixed64Sfixed64EntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto3Internal.MapSfixed64Sfixed64EntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto3InternalTags.MapSfixed64Sfixed64EntryInternalTags.KEY -> {
                msg.key = decoder.readSFixed64()
            }
            TestAllTypesProto3InternalTags.MapSfixed64Sfixed64EntryInternalTags.VALUE -> {
                msg.value = decoder.readSFixed64()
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

private fun TestAllTypesProto3Internal.MapSfixed64Sfixed64EntryInternal.computeSize(): Int {
    var __result = 0
    if (this.key != 0L) {
        __result += WireSize.tag(1, WireType.FIXED64) + WireSize.sFixed64(this.key)
    }

    if (this.value != 0L) {
        __result += WireSize.tag(2, WireType.FIXED64) + WireSize.sFixed64(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapSfixed64Sfixed64EntryInternal.asInternal(): TestAllTypesProto3Internal.MapSfixed64Sfixed64EntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapInt32FloatEntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (this.key != 0) {
        encoder.writeInt32(fieldNr = 1, value = this.key)
    }

    if (this.value != 0.0f) {
        encoder.writeFloat(fieldNr = 2, value = this.value)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapInt32FloatEntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto3Internal.MapInt32FloatEntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto3InternalTags.MapInt32FloatEntryInternalTags.KEY -> {
                msg.key = decoder.readInt32()
            }
            TestAllTypesProto3InternalTags.MapInt32FloatEntryInternalTags.VALUE -> {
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

private fun TestAllTypesProto3Internal.MapInt32FloatEntryInternal.computeSize(): Int {
    var __result = 0
    if (this.key != 0) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int32(this.key)
    }

    if (this.value != 0.0f) {
        __result += WireSize.tag(2, WireType.FIXED32) + WireSize.float(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapInt32FloatEntryInternal.asInternal(): TestAllTypesProto3Internal.MapInt32FloatEntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapInt32DoubleEntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (this.key != 0) {
        encoder.writeInt32(fieldNr = 1, value = this.key)
    }

    if (this.value != 0.0) {
        encoder.writeDouble(fieldNr = 2, value = this.value)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapInt32DoubleEntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto3Internal.MapInt32DoubleEntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto3InternalTags.MapInt32DoubleEntryInternalTags.KEY -> {
                msg.key = decoder.readInt32()
            }
            TestAllTypesProto3InternalTags.MapInt32DoubleEntryInternalTags.VALUE -> {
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

private fun TestAllTypesProto3Internal.MapInt32DoubleEntryInternal.computeSize(): Int {
    var __result = 0
    if (this.key != 0) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int32(this.key)
    }

    if (this.value != 0.0) {
        __result += WireSize.tag(2, WireType.FIXED64) + WireSize.double(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapInt32DoubleEntryInternal.asInternal(): TestAllTypesProto3Internal.MapInt32DoubleEntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapBoolBoolEntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (this.key) {
        encoder.writeBool(fieldNr = 1, value = this.key)
    }

    if (this.value) {
        encoder.writeBool(fieldNr = 2, value = this.value)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapBoolBoolEntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto3Internal.MapBoolBoolEntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto3InternalTags.MapBoolBoolEntryInternalTags.KEY -> {
                msg.key = decoder.readBool()
            }
            TestAllTypesProto3InternalTags.MapBoolBoolEntryInternalTags.VALUE -> {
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

private fun TestAllTypesProto3Internal.MapBoolBoolEntryInternal.computeSize(): Int {
    var __result = 0
    if (this.key) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.bool(this.key)
    }

    if (this.value) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.bool(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapBoolBoolEntryInternal.asInternal(): TestAllTypesProto3Internal.MapBoolBoolEntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapStringStringEntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (this.key.isNotEmpty()) {
        encoder.writeString(fieldNr = 1, value = this.key)
    }

    if (this.value.isNotEmpty()) {
        encoder.writeString(fieldNr = 2, value = this.value)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapStringStringEntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto3Internal.MapStringStringEntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto3InternalTags.MapStringStringEntryInternalTags.KEY -> {
                msg.key = decoder.readString()
            }
            TestAllTypesProto3InternalTags.MapStringStringEntryInternalTags.VALUE -> {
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

private fun TestAllTypesProto3Internal.MapStringStringEntryInternal.computeSize(): Int {
    var __result = 0
    if (this.key.isNotEmpty()) {
        __result += WireSize.string(this.key).let { WireSize.tag(1, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (this.value.isNotEmpty()) {
        __result += WireSize.string(this.value).let { WireSize.tag(2, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapStringStringEntryInternal.asInternal(): TestAllTypesProto3Internal.MapStringStringEntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapStringBytesEntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (this.key.isNotEmpty()) {
        encoder.writeString(fieldNr = 1, value = this.key)
    }

    if (this.value.isNotEmpty()) {
        encoder.writeBytes(fieldNr = 2, value = this.value)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapStringBytesEntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto3Internal.MapStringBytesEntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto3InternalTags.MapStringBytesEntryInternalTags.KEY -> {
                msg.key = decoder.readString()
            }
            TestAllTypesProto3InternalTags.MapStringBytesEntryInternalTags.VALUE -> {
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

private fun TestAllTypesProto3Internal.MapStringBytesEntryInternal.computeSize(): Int {
    var __result = 0
    if (this.key.isNotEmpty()) {
        __result += WireSize.string(this.key).let { WireSize.tag(1, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (this.value.isNotEmpty()) {
        __result += WireSize.bytes(this.value).let { WireSize.tag(2, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapStringBytesEntryInternal.asInternal(): TestAllTypesProto3Internal.MapStringBytesEntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapStringNestedMessageEntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (this.key.isNotEmpty()) {
        encoder.writeString(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesProto3Internal.MapStringNestedMessageEntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesProto3Internal.MapStringNestedMessageEntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto3Internal.MapStringNestedMessageEntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto3InternalTags.MapStringNestedMessageEntryInternalTags.KEY -> {
                msg.key = decoder.readString()
            }
            TestAllTypesProto3InternalTags.MapStringNestedMessageEntryInternalTags.VALUE -> {
                val target = msg.__valueDelegate.getOrCreate(msg) { TestAllTypesProto3Internal.NestedMessageInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> TestAllTypesProto3Internal.NestedMessageInternal.decodeWith(msg, decoder, config) }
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

private fun TestAllTypesProto3Internal.MapStringNestedMessageEntryInternal.computeSize(): Int {
    var __result = 0
    if (this.key.isNotEmpty()) {
        __result += WireSize.string(this.key).let { WireSize.tag(1, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto3Internal.MapStringNestedMessageEntryInternal.PresenceIndices.value]) {
        __result += this.value.asInternal()._size.let { WireSize.tag(2, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapStringNestedMessageEntryInternal.asInternal(): TestAllTypesProto3Internal.MapStringNestedMessageEntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapStringForeignMessageEntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (this.key.isNotEmpty()) {
        encoder.writeString(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesProto3Internal.MapStringForeignMessageEntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesProto3Internal.MapStringForeignMessageEntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto3Internal.MapStringForeignMessageEntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto3InternalTags.MapStringForeignMessageEntryInternalTags.KEY -> {
                msg.key = decoder.readString()
            }
            TestAllTypesProto3InternalTags.MapStringForeignMessageEntryInternalTags.VALUE -> {
                val target = msg.__valueDelegate.getOrCreate(msg) { ForeignMessageInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> ForeignMessageInternal.decodeWith(msg, decoder, config) }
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

private fun TestAllTypesProto3Internal.MapStringForeignMessageEntryInternal.computeSize(): Int {
    var __result = 0
    if (this.key.isNotEmpty()) {
        __result += WireSize.string(this.key).let { WireSize.tag(1, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto3Internal.MapStringForeignMessageEntryInternal.PresenceIndices.value]) {
        __result += this.value.asInternal()._size.let { WireSize.tag(2, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapStringForeignMessageEntryInternal.asInternal(): TestAllTypesProto3Internal.MapStringForeignMessageEntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapStringNestedEnumEntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (this.key.isNotEmpty()) {
        encoder.writeString(fieldNr = 1, value = this.key)
    }

    if (this.value != TestAllTypesProto3.NestedEnum.FOO) {
        encoder.writeEnum(fieldNr = 2, value = this.value.number)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapStringNestedEnumEntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto3Internal.MapStringNestedEnumEntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto3InternalTags.MapStringNestedEnumEntryInternalTags.KEY -> {
                msg.key = decoder.readString()
            }
            TestAllTypesProto3InternalTags.MapStringNestedEnumEntryInternalTags.VALUE -> {
                msg.value = TestAllTypesProto3.NestedEnum.fromNumber(decoder.readEnum())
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

private fun TestAllTypesProto3Internal.MapStringNestedEnumEntryInternal.computeSize(): Int {
    var __result = 0
    if (this.key.isNotEmpty()) {
        __result += WireSize.string(this.key).let { WireSize.tag(1, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (this.value != TestAllTypesProto3.NestedEnum.FOO) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.enum(this.value.number)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapStringNestedEnumEntryInternal.asInternal(): TestAllTypesProto3Internal.MapStringNestedEnumEntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapStringForeignEnumEntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (this.key.isNotEmpty()) {
        encoder.writeString(fieldNr = 1, value = this.key)
    }

    if (this.value != ForeignEnum.FOREIGN_FOO) {
        encoder.writeEnum(fieldNr = 2, value = this.value.number)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapStringForeignEnumEntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto3Internal.MapStringForeignEnumEntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto3InternalTags.MapStringForeignEnumEntryInternalTags.KEY -> {
                msg.key = decoder.readString()
            }
            TestAllTypesProto3InternalTags.MapStringForeignEnumEntryInternalTags.VALUE -> {
                msg.value = ForeignEnum.fromNumber(decoder.readEnum())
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

private fun TestAllTypesProto3Internal.MapStringForeignEnumEntryInternal.computeSize(): Int {
    var __result = 0
    if (this.key.isNotEmpty()) {
        __result += WireSize.string(this.key).let { WireSize.tag(1, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (this.value != ForeignEnum.FOREIGN_FOO) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.enum(this.value.number)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto3Internal.MapStringForeignEnumEntryInternal.asInternal(): TestAllTypesProto3Internal.MapStringForeignEnumEntryInternal {
    return this
}

@InternalRpcApi
fun ForeignEnum.Companion.fromNumber(number: Int): ForeignEnum {
    return when (number) {
        0 -> {
            ForeignEnum.FOREIGN_FOO
        }
        1 -> {
            ForeignEnum.FOREIGN_BAR
        }
        2 -> {
            ForeignEnum.FOREIGN_BAZ
        }
        else -> {
            ForeignEnum.UNRECOGNIZED(number)
        }
    }
}

@InternalRpcApi
fun TestAllTypesProto3.NestedEnum.Companion.fromNumber(number: Int): TestAllTypesProto3.NestedEnum {
    return when (number) {
        0 -> {
            TestAllTypesProto3.NestedEnum.FOO
        }
        1 -> {
            TestAllTypesProto3.NestedEnum.BAR
        }
        2 -> {
            TestAllTypesProto3.NestedEnum.BAZ
        }
        -1 -> {
            TestAllTypesProto3.NestedEnum.NEG
        }
        else -> {
            TestAllTypesProto3.NestedEnum.UNRECOGNIZED(number)
        }
    }
}

@InternalRpcApi
fun TestAllTypesProto3.AliasedEnum.Companion.fromNumber(
    number: Int,
): TestAllTypesProto3.AliasedEnum {
    return when (number) {
        0 -> {
            TestAllTypesProto3.AliasedEnum.ALIAS_FOO
        }
        1 -> {
            TestAllTypesProto3.AliasedEnum.ALIAS_BAR
        }
        2 -> {
            TestAllTypesProto3.AliasedEnum.ALIAS_BAZ
        }
        else -> {
            TestAllTypesProto3.AliasedEnum.UNRECOGNIZED(number)
        }
    }
}

@InternalRpcApi
fun EnumOnlyProto3.Bool.Companion.fromNumber(number: Int): EnumOnlyProto3.Bool {
    return when (number) {
        0 -> {
            EnumOnlyProto3.Bool.kFalse
        }
        1 -> {
            EnumOnlyProto3.Bool.kTrue
        }
        else -> {
            EnumOnlyProto3.Bool.UNRECOGNIZED(number)
        }
    }
}
