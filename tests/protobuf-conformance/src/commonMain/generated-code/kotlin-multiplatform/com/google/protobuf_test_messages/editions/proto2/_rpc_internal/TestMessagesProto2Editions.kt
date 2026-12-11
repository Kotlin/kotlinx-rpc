@file:OptIn(ExperimentalRpcApi::class, InternalRpcApi::class)
@file:Suppress("PropertyName", "CanBeVal", "ConstPropertyName", "LocalVariableName", "DuplicatedCode")

package com.google.protobuf_test_messages.editions.proto2

import kotlin.reflect.cast
import kotlinx.io.Buffer
import kotlinx.io.bytestring.ByteString
import kotlinx.protobuf.ProtoConfig
import kotlinx.protobuf.ProtobufDecodingException
import kotlinx.protobuf.ProtobufException
import kotlinx.protobuf.internal.BooleanArrayList
import kotlinx.protobuf.internal.DoubleArrayList
import kotlinx.protobuf.internal.ExtensionValue
import kotlinx.protobuf.internal.FloatArrayList
import kotlinx.protobuf.internal.GeneratedProtoOneOfs
import kotlinx.protobuf.internal.IntArrayList
import kotlinx.protobuf.internal.InternalExtensionDescriptor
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
class TestAllTypesProto2Internal: TestAllTypesProto2.Builder, InternalMessage(fieldsWithPresence = 67) {
    @InternalRpcApi
    internal object PresenceIndices {
        const val optionalInt32: Int = 0
        const val optionalInt64: Int = 1
        const val optionalUint32: Int = 2
        const val optionalUint64: Int = 3
        const val optionalSint32: Int = 4
        const val optionalSint64: Int = 5
        const val optionalFixed32: Int = 6
        const val optionalFixed64: Int = 7
        const val optionalSfixed32: Int = 8
        const val optionalSfixed64: Int = 9
        const val optionalFloat: Int = 10
        const val optionalDouble: Int = 11
        const val optionalBool: Int = 12
        const val optionalString: Int = 13
        const val optionalBytes: Int = 14
        const val optionalNestedMessage: Int = 15
        const val optionalForeignMessage: Int = 16
        const val optionalNestedEnum: Int = 17
        const val optionalForeignEnum: Int = 18
        const val optionalStringPiece: Int = 19
        const val optionalCord: Int = 20
        const val recursiveMessage: Int = 21
        const val oneofUint32: Int = 22
        const val oneofNestedMessage: Int = 23
        const val oneofString: Int = 24
        const val oneofBytes: Int = 25
        const val oneofBool: Int = 26
        const val oneofUint64: Int = 27
        const val oneofFloat: Int = 28
        const val oneofDouble: Int = 29
        const val oneofEnum: Int = 30
        const val data: Int = 31
        const val multiwordgroupfield: Int = 32
        const val defaultInt32: Int = 33
        const val defaultInt64: Int = 34
        const val defaultUint32: Int = 35
        const val defaultUint64: Int = 36
        const val defaultSint32: Int = 37
        const val defaultSint64: Int = 38
        const val defaultFixed32: Int = 39
        const val defaultFixed64: Int = 40
        const val defaultSfixed32: Int = 41
        const val defaultSfixed64: Int = 42
        const val defaultFloat: Int = 43
        const val defaultDouble: Int = 44
        const val defaultBool: Int = 45
        const val defaultString: Int = 46
        const val defaultBytes: Int = 47
        const val fieldname1: Int = 48
        const val fieldName2: Int = 49
        const val _fieldName3: Int = 50
        const val fieldName4_: Int = 51
        const val field0name5: Int = 52
        const val field0Name6: Int = 53
        const val fieldName7: Int = 54
        const val fieldName8: Int = 55
        const val fieldName9: Int = 56
        const val fieldName10: Int = 57
        const val fieldNAME11: Int = 58
        const val fieldName12: Int = 59
        const val __fieldName13: Int = 60
        const val __fieldName14: Int = 61
        const val fieldName15: Int = 62
        const val fieldName16: Int = 63
        const val fieldName17__: Int = 64
        const val fieldName18__: Int = 65
        const val messageSetCorrect: Int = 66
    }

    private object BytesDefaults {
        val defaultBytes: ByteString = ByteString(0x6A, 0x6F, 0x73, 0x68, 0x75, 0x61)
    }

    @InternalRpcApi
    override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    override val _unknownFields: Buffer = Buffer()

    private var _oneofFieldRef: Any? = null
    private var _oneofFieldNum: Long = 0L

    @InternalRpcApi
    val _oneofFieldCase: TestAllTypesProto2OneofFieldCase get() = when {
        presenceMask[PresenceIndices.oneofUint32] -> TestAllTypesProto2OneofFieldCase.ONEOF_UINT32
        presenceMask[PresenceIndices.oneofNestedMessage] -> TestAllTypesProto2OneofFieldCase.ONEOF_NESTED_MESSAGE
        presenceMask[PresenceIndices.oneofString] -> TestAllTypesProto2OneofFieldCase.ONEOF_STRING
        presenceMask[PresenceIndices.oneofBytes] -> TestAllTypesProto2OneofFieldCase.ONEOF_BYTES
        presenceMask[PresenceIndices.oneofBool] -> TestAllTypesProto2OneofFieldCase.ONEOF_BOOL
        presenceMask[PresenceIndices.oneofUint64] -> TestAllTypesProto2OneofFieldCase.ONEOF_UINT64
        presenceMask[PresenceIndices.oneofFloat] -> TestAllTypesProto2OneofFieldCase.ONEOF_FLOAT
        presenceMask[PresenceIndices.oneofDouble] -> TestAllTypesProto2OneofFieldCase.ONEOF_DOUBLE
        presenceMask[PresenceIndices.oneofEnum] -> TestAllTypesProto2OneofFieldCase.ONEOF_ENUM
        else -> TestAllTypesProto2OneofFieldCase.NOT_SET
    }

    override fun clearOneofField() {
        presenceMask.clearRange(PresenceIndices.oneofUint32, PresenceIndices.oneofEnum)
        _oneofFieldRef = null
        _oneofFieldNum = 0L
    }

    internal val __optionalInt32Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.optionalInt32) { 0 }
    override var optionalInt32: Int by __optionalInt32Delegate
    override fun clearOptionalInt32() {
        __optionalInt32Delegate.clearField(this)
    }

    internal val __optionalInt64Delegate: MsgFieldDelegate<Long> = MsgFieldDelegate(PresenceIndices.optionalInt64) { 0L }
    override var optionalInt64: Long by __optionalInt64Delegate
    override fun clearOptionalInt64() {
        __optionalInt64Delegate.clearField(this)
    }

    internal val __optionalUint32Delegate: MsgFieldDelegate<UInt> = MsgFieldDelegate(PresenceIndices.optionalUint32) { 0u }
    override var optionalUint32: UInt by __optionalUint32Delegate
    override fun clearOptionalUint32() {
        __optionalUint32Delegate.clearField(this)
    }

    internal val __optionalUint64Delegate: MsgFieldDelegate<ULong> = MsgFieldDelegate(PresenceIndices.optionalUint64) { 0uL }
    override var optionalUint64: ULong by __optionalUint64Delegate
    override fun clearOptionalUint64() {
        __optionalUint64Delegate.clearField(this)
    }

    internal val __optionalSint32Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.optionalSint32) { 0 }
    override var optionalSint32: Int by __optionalSint32Delegate
    override fun clearOptionalSint32() {
        __optionalSint32Delegate.clearField(this)
    }

    internal val __optionalSint64Delegate: MsgFieldDelegate<Long> = MsgFieldDelegate(PresenceIndices.optionalSint64) { 0L }
    override var optionalSint64: Long by __optionalSint64Delegate
    override fun clearOptionalSint64() {
        __optionalSint64Delegate.clearField(this)
    }

    internal val __optionalFixed32Delegate: MsgFieldDelegate<UInt> = MsgFieldDelegate(PresenceIndices.optionalFixed32) { 0u }
    override var optionalFixed32: UInt by __optionalFixed32Delegate
    override fun clearOptionalFixed32() {
        __optionalFixed32Delegate.clearField(this)
    }

    internal val __optionalFixed64Delegate: MsgFieldDelegate<ULong> = MsgFieldDelegate(PresenceIndices.optionalFixed64) { 0uL }
    override var optionalFixed64: ULong by __optionalFixed64Delegate
    override fun clearOptionalFixed64() {
        __optionalFixed64Delegate.clearField(this)
    }

    internal val __optionalSfixed32Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.optionalSfixed32) { 0 }
    override var optionalSfixed32: Int by __optionalSfixed32Delegate
    override fun clearOptionalSfixed32() {
        __optionalSfixed32Delegate.clearField(this)
    }

    internal val __optionalSfixed64Delegate: MsgFieldDelegate<Long> = MsgFieldDelegate(PresenceIndices.optionalSfixed64) { 0L }
    override var optionalSfixed64: Long by __optionalSfixed64Delegate
    override fun clearOptionalSfixed64() {
        __optionalSfixed64Delegate.clearField(this)
    }

    internal val __optionalFloatDelegate: MsgFieldDelegate<Float> = MsgFieldDelegate(PresenceIndices.optionalFloat) { 0.0f }
    override var optionalFloat: Float by __optionalFloatDelegate
    override fun clearOptionalFloat() {
        __optionalFloatDelegate.clearField(this)
    }

    internal val __optionalDoubleDelegate: MsgFieldDelegate<Double> = MsgFieldDelegate(PresenceIndices.optionalDouble) { 0.0 }
    override var optionalDouble: Double by __optionalDoubleDelegate
    override fun clearOptionalDouble() {
        __optionalDoubleDelegate.clearField(this)
    }

    internal val __optionalBoolDelegate: MsgFieldDelegate<Boolean> = MsgFieldDelegate(PresenceIndices.optionalBool) { false }
    override var optionalBool: Boolean by __optionalBoolDelegate
    override fun clearOptionalBool() {
        __optionalBoolDelegate.clearField(this)
    }

    internal val __optionalStringDelegate: MsgFieldDelegate<String> = MsgFieldDelegate(PresenceIndices.optionalString) { "" }
    override var optionalString: String by __optionalStringDelegate
    override fun clearOptionalString() {
        __optionalStringDelegate.clearField(this)
    }

    internal val __optionalBytesDelegate: MsgFieldDelegate<ByteString> = MsgFieldDelegate(PresenceIndices.optionalBytes) { ByteString() }
    override var optionalBytes: ByteString by __optionalBytesDelegate
    override fun clearOptionalBytes() {
        __optionalBytesDelegate.clearField(this)
    }

    internal val __optionalNestedMessageDelegate: MsgFieldDelegate<TestAllTypesProto2.NestedMessage> = MsgFieldDelegate(PresenceIndices.optionalNestedMessage) { NestedMessageInternal.DEFAULT }
    override var optionalNestedMessage: TestAllTypesProto2.NestedMessage by __optionalNestedMessageDelegate
    override fun clearOptionalNestedMessage() {
        __optionalNestedMessageDelegate.clearField(this)
    }

    internal val __optionalForeignMessageDelegate: MsgFieldDelegate<ForeignMessageProto2> = MsgFieldDelegate(PresenceIndices.optionalForeignMessage) { ForeignMessageProto2Internal.DEFAULT }
    override var optionalForeignMessage: ForeignMessageProto2 by __optionalForeignMessageDelegate
    override fun clearOptionalForeignMessage() {
        __optionalForeignMessageDelegate.clearField(this)
    }

    internal val __optionalNestedEnumDelegate: MsgFieldDelegate<TestAllTypesProto2.NestedEnum> = MsgFieldDelegate(PresenceIndices.optionalNestedEnum) { TestAllTypesProto2.NestedEnum.FOO }
    override var optionalNestedEnum: TestAllTypesProto2.NestedEnum by __optionalNestedEnumDelegate
    override fun clearOptionalNestedEnum() {
        __optionalNestedEnumDelegate.clearField(this)
    }

    internal val __optionalForeignEnumDelegate: MsgFieldDelegate<ForeignEnumProto2> = MsgFieldDelegate(PresenceIndices.optionalForeignEnum) { ForeignEnumProto2.FOREIGN_FOO }
    override var optionalForeignEnum: ForeignEnumProto2 by __optionalForeignEnumDelegate
    override fun clearOptionalForeignEnum() {
        __optionalForeignEnumDelegate.clearField(this)
    }

    internal val __optionalStringPieceDelegate: MsgFieldDelegate<String> = MsgFieldDelegate(PresenceIndices.optionalStringPiece) { "" }
    override var optionalStringPiece: String by __optionalStringPieceDelegate
    override fun clearOptionalStringPiece() {
        __optionalStringPieceDelegate.clearField(this)
    }

    internal val __optionalCordDelegate: MsgFieldDelegate<String> = MsgFieldDelegate(PresenceIndices.optionalCord) { "" }
    override var optionalCord: String by __optionalCordDelegate
    override fun clearOptionalCord() {
        __optionalCordDelegate.clearField(this)
    }

    internal val __recursiveMessageDelegate: MsgFieldDelegate<TestAllTypesProto2> = MsgFieldDelegate(PresenceIndices.recursiveMessage) { DEFAULT }
    override var recursiveMessage: TestAllTypesProto2 by __recursiveMessageDelegate
    override fun clearRecursiveMessage() {
        __recursiveMessageDelegate.clearField(this)
    }

    internal val __repeatedInt32Delegate: MsgFieldDelegate<List<Int>> = MsgFieldDelegate { emptyList() }
    override var repeatedInt32: List<Int>
        get() = __repeatedInt32Delegate.getOrNull(this) ?: emptyList()
        set(value) { __repeatedInt32Delegate.set(this, IntArrayList.copyOf(value)) }

    internal val __repeatedInt64Delegate: MsgFieldDelegate<List<Long>> = MsgFieldDelegate { emptyList() }
    override var repeatedInt64: List<Long>
        get() = __repeatedInt64Delegate.getOrNull(this) ?: emptyList()
        set(value) { __repeatedInt64Delegate.set(this, LongArrayList.copyOf(value)) }

    internal val __repeatedUint32Delegate: MsgFieldDelegate<List<UInt>> = MsgFieldDelegate { emptyList() }
    override var repeatedUint32: List<UInt>
        get() = __repeatedUint32Delegate.getOrNull(this) ?: emptyList()
        set(value) { __repeatedUint32Delegate.set(this, UIntArrayList.copyOf(value)) }

    internal val __repeatedUint64Delegate: MsgFieldDelegate<List<ULong>> = MsgFieldDelegate { emptyList() }
    override var repeatedUint64: List<ULong>
        get() = __repeatedUint64Delegate.getOrNull(this) ?: emptyList()
        set(value) { __repeatedUint64Delegate.set(this, ULongArrayList.copyOf(value)) }

    internal val __repeatedSint32Delegate: MsgFieldDelegate<List<Int>> = MsgFieldDelegate { emptyList() }
    override var repeatedSint32: List<Int>
        get() = __repeatedSint32Delegate.getOrNull(this) ?: emptyList()
        set(value) { __repeatedSint32Delegate.set(this, IntArrayList.copyOf(value)) }

    internal val __repeatedSint64Delegate: MsgFieldDelegate<List<Long>> = MsgFieldDelegate { emptyList() }
    override var repeatedSint64: List<Long>
        get() = __repeatedSint64Delegate.getOrNull(this) ?: emptyList()
        set(value) { __repeatedSint64Delegate.set(this, LongArrayList.copyOf(value)) }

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
    internal val __repeatedNestedMessageDelegate: MsgFieldDelegate<List<TestAllTypesProto2.NestedMessage>> = MsgFieldDelegate { emptyList() }
    override var repeatedNestedMessage: List<TestAllTypesProto2.NestedMessage> by __repeatedNestedMessageDelegate
    internal val __repeatedForeignMessageDelegate: MsgFieldDelegate<List<ForeignMessageProto2>> = MsgFieldDelegate { emptyList() }
    override var repeatedForeignMessage: List<ForeignMessageProto2> by __repeatedForeignMessageDelegate
    internal val __repeatedNestedEnumDelegate: MsgFieldDelegate<List<TestAllTypesProto2.NestedEnum>> = MsgFieldDelegate { emptyList() }
    override var repeatedNestedEnum: List<TestAllTypesProto2.NestedEnum> by __repeatedNestedEnumDelegate
    internal val __repeatedForeignEnumDelegate: MsgFieldDelegate<List<ForeignEnumProto2>> = MsgFieldDelegate { emptyList() }
    override var repeatedForeignEnum: List<ForeignEnumProto2> by __repeatedForeignEnumDelegate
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

    internal val __packedNestedEnumDelegate: MsgFieldDelegate<List<TestAllTypesProto2.NestedEnum>> = MsgFieldDelegate { emptyList() }
    override var packedNestedEnum: List<TestAllTypesProto2.NestedEnum> by __packedNestedEnumDelegate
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

    internal val __unpackedNestedEnumDelegate: MsgFieldDelegate<List<TestAllTypesProto2.NestedEnum>> = MsgFieldDelegate { emptyList() }
    override var unpackedNestedEnum: List<TestAllTypesProto2.NestedEnum> by __unpackedNestedEnumDelegate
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
    internal val __mapInt32BoolDelegate: MsgFieldDelegate<Map<Int, Boolean>> = MsgFieldDelegate { emptyMap() }
    override var mapInt32Bool: Map<Int, Boolean> by __mapInt32BoolDelegate
    internal val __mapInt32FloatDelegate: MsgFieldDelegate<Map<Int, Float>> = MsgFieldDelegate { emptyMap() }
    override var mapInt32Float: Map<Int, Float> by __mapInt32FloatDelegate
    internal val __mapInt32DoubleDelegate: MsgFieldDelegate<Map<Int, Double>> = MsgFieldDelegate { emptyMap() }
    override var mapInt32Double: Map<Int, Double> by __mapInt32DoubleDelegate
    internal val __mapInt32NestedMessageDelegate: MsgFieldDelegate<Map<Int, TestAllTypesProto2.NestedMessage>> = MsgFieldDelegate { emptyMap() }
    override var mapInt32NestedMessage: Map<Int, TestAllTypesProto2.NestedMessage> by __mapInt32NestedMessageDelegate
    internal val __mapBoolBoolDelegate: MsgFieldDelegate<Map<Boolean, Boolean>> = MsgFieldDelegate { emptyMap() }
    override var mapBoolBool: Map<Boolean, Boolean> by __mapBoolBoolDelegate
    internal val __mapStringStringDelegate: MsgFieldDelegate<Map<String, String>> = MsgFieldDelegate { emptyMap() }
    override var mapStringString: Map<String, String> by __mapStringStringDelegate
    internal val __mapStringBytesDelegate: MsgFieldDelegate<Map<String, ByteString>> = MsgFieldDelegate { emptyMap() }
    override var mapStringBytes: Map<String, ByteString> by __mapStringBytesDelegate
    internal val __mapStringNestedMessageDelegate: MsgFieldDelegate<Map<String, TestAllTypesProto2.NestedMessage>> = MsgFieldDelegate { emptyMap() }
    override var mapStringNestedMessage: Map<String, TestAllTypesProto2.NestedMessage> by __mapStringNestedMessageDelegate
    internal val __mapStringForeignMessageDelegate: MsgFieldDelegate<Map<String, ForeignMessageProto2>> = MsgFieldDelegate { emptyMap() }
    override var mapStringForeignMessage: Map<String, ForeignMessageProto2> by __mapStringForeignMessageDelegate
    internal val __mapStringNestedEnumDelegate: MsgFieldDelegate<Map<String, TestAllTypesProto2.NestedEnum>> = MsgFieldDelegate { emptyMap() }
    override var mapStringNestedEnum: Map<String, TestAllTypesProto2.NestedEnum> by __mapStringNestedEnumDelegate
    internal val __mapStringForeignEnumDelegate: MsgFieldDelegate<Map<String, ForeignEnumProto2>> = MsgFieldDelegate { emptyMap() }
    override var mapStringForeignEnum: Map<String, ForeignEnumProto2> by __mapStringForeignEnumDelegate
    override var oneofUint32: UInt
        get() = if (presenceMask[PresenceIndices.oneofUint32]) _oneofFieldNum.toUInt() else 0u
        set(value) { presenceMask.setExclusive(PresenceIndices.oneofUint32, PresenceIndices.oneofUint32, PresenceIndices.oneofEnum); _oneofFieldNum = value.toLong(); _oneofFieldRef = null }

    override fun clearOneofUint32() {
        if (presenceMask[PresenceIndices.oneofUint32]) clearOneofField()
    }

    override var oneofNestedMessage: TestAllTypesProto2.NestedMessage
        get() = if (presenceMask[PresenceIndices.oneofNestedMessage]) (_oneofFieldRef as TestAllTypesProto2.NestedMessage) else NestedMessageInternal.DEFAULT
        set(value) { presenceMask.setExclusive(PresenceIndices.oneofNestedMessage, PresenceIndices.oneofUint32, PresenceIndices.oneofEnum); _oneofFieldRef = value; _oneofFieldNum = 0L }

    override fun clearOneofNestedMessage() {
        if (presenceMask[PresenceIndices.oneofNestedMessage]) clearOneofField()
    }

    override var oneofString: String
        get() = if (presenceMask[PresenceIndices.oneofString]) (_oneofFieldRef as String) else ""
        set(value) { presenceMask.setExclusive(PresenceIndices.oneofString, PresenceIndices.oneofUint32, PresenceIndices.oneofEnum); _oneofFieldRef = value; _oneofFieldNum = 0L }

    override fun clearOneofString() {
        if (presenceMask[PresenceIndices.oneofString]) clearOneofField()
    }

    override var oneofBytes: ByteString
        get() = if (presenceMask[PresenceIndices.oneofBytes]) (_oneofFieldRef as ByteString) else ByteString()
        set(value) { presenceMask.setExclusive(PresenceIndices.oneofBytes, PresenceIndices.oneofUint32, PresenceIndices.oneofEnum); _oneofFieldRef = value; _oneofFieldNum = 0L }

    override fun clearOneofBytes() {
        if (presenceMask[PresenceIndices.oneofBytes]) clearOneofField()
    }

    override var oneofBool: Boolean
        get() = if (presenceMask[PresenceIndices.oneofBool]) (_oneofFieldNum != 0L) else false
        set(value) { presenceMask.setExclusive(PresenceIndices.oneofBool, PresenceIndices.oneofUint32, PresenceIndices.oneofEnum); _oneofFieldNum = if (value) 1L else 0L; _oneofFieldRef = null }

    override fun clearOneofBool() {
        if (presenceMask[PresenceIndices.oneofBool]) clearOneofField()
    }

    override var oneofUint64: ULong
        get() = if (presenceMask[PresenceIndices.oneofUint64]) _oneofFieldNum.toULong() else 0uL
        set(value) { presenceMask.setExclusive(PresenceIndices.oneofUint64, PresenceIndices.oneofUint32, PresenceIndices.oneofEnum); _oneofFieldNum = value.toLong(); _oneofFieldRef = null }

    override fun clearOneofUint64() {
        if (presenceMask[PresenceIndices.oneofUint64]) clearOneofField()
    }

    override var oneofFloat: Float
        get() = if (presenceMask[PresenceIndices.oneofFloat]) Float.fromBits(_oneofFieldNum.toInt()) else 0.0f
        set(value) { presenceMask.setExclusive(PresenceIndices.oneofFloat, PresenceIndices.oneofUint32, PresenceIndices.oneofEnum); _oneofFieldNum = value.toRawBits().toLong(); _oneofFieldRef = null }

    override fun clearOneofFloat() {
        if (presenceMask[PresenceIndices.oneofFloat]) clearOneofField()
    }

    override var oneofDouble: Double
        get() = if (presenceMask[PresenceIndices.oneofDouble]) Double.fromBits(_oneofFieldNum) else 0.0
        set(value) { presenceMask.setExclusive(PresenceIndices.oneofDouble, PresenceIndices.oneofUint32, PresenceIndices.oneofEnum); _oneofFieldNum = value.toRawBits(); _oneofFieldRef = null }

    override fun clearOneofDouble() {
        if (presenceMask[PresenceIndices.oneofDouble]) clearOneofField()
    }

    override var oneofEnum: TestAllTypesProto2.NestedEnum
        get() = if (presenceMask[PresenceIndices.oneofEnum]) TestAllTypesProto2.NestedEnum.fromNumber(_oneofFieldNum.toInt()) else TestAllTypesProto2.NestedEnum.FOO
        set(value) { presenceMask.setExclusive(PresenceIndices.oneofEnum, PresenceIndices.oneofUint32, PresenceIndices.oneofEnum); _oneofFieldNum = value.number.toLong(); _oneofFieldRef = null }

    override fun clearOneofEnum() {
        if (presenceMask[PresenceIndices.oneofEnum]) clearOneofField()
    }

    internal val __dataDelegate: MsgFieldDelegate<TestAllTypesProto2.Data> = MsgFieldDelegate(PresenceIndices.data) { DataInternal.DEFAULT }
    override var data: TestAllTypesProto2.Data by __dataDelegate
    override fun clearData() {
        __dataDelegate.clearField(this)
    }

    internal val __multiwordgroupfieldDelegate: MsgFieldDelegate<TestAllTypesProto2.MultiWordGroupField> = MsgFieldDelegate(PresenceIndices.multiwordgroupfield) { MultiWordGroupFieldInternal.DEFAULT }
    override var multiwordgroupfield: TestAllTypesProto2.MultiWordGroupField by __multiwordgroupfieldDelegate
    override fun clearMultiwordgroupfield() {
        __multiwordgroupfieldDelegate.clearField(this)
    }

    internal val __defaultInt32Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.defaultInt32) { -123456789 }
    override var defaultInt32: Int by __defaultInt32Delegate
    override fun clearDefaultInt32() {
        __defaultInt32Delegate.clearField(this)
    }

    internal val __defaultInt64Delegate: MsgFieldDelegate<Long> = MsgFieldDelegate(PresenceIndices.defaultInt64) { -9123456789123456789L }
    override var defaultInt64: Long by __defaultInt64Delegate
    override fun clearDefaultInt64() {
        __defaultInt64Delegate.clearField(this)
    }

    internal val __defaultUint32Delegate: MsgFieldDelegate<UInt> = MsgFieldDelegate(PresenceIndices.defaultUint32) { 2123456789u }
    override var defaultUint32: UInt by __defaultUint32Delegate
    override fun clearDefaultUint32() {
        __defaultUint32Delegate.clearField(this)
    }

    internal val __defaultUint64Delegate: MsgFieldDelegate<ULong> = MsgFieldDelegate(PresenceIndices.defaultUint64) { 10123456789123456789uL }
    override var defaultUint64: ULong by __defaultUint64Delegate
    override fun clearDefaultUint64() {
        __defaultUint64Delegate.clearField(this)
    }

    internal val __defaultSint32Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.defaultSint32) { -123456789 }
    override var defaultSint32: Int by __defaultSint32Delegate
    override fun clearDefaultSint32() {
        __defaultSint32Delegate.clearField(this)
    }

    internal val __defaultSint64Delegate: MsgFieldDelegate<Long> = MsgFieldDelegate(PresenceIndices.defaultSint64) { -9123456789123456789L }
    override var defaultSint64: Long by __defaultSint64Delegate
    override fun clearDefaultSint64() {
        __defaultSint64Delegate.clearField(this)
    }

    internal val __defaultFixed32Delegate: MsgFieldDelegate<UInt> = MsgFieldDelegate(PresenceIndices.defaultFixed32) { 2123456789u }
    override var defaultFixed32: UInt by __defaultFixed32Delegate
    override fun clearDefaultFixed32() {
        __defaultFixed32Delegate.clearField(this)
    }

    internal val __defaultFixed64Delegate: MsgFieldDelegate<ULong> = MsgFieldDelegate(PresenceIndices.defaultFixed64) { 10123456789123456789uL }
    override var defaultFixed64: ULong by __defaultFixed64Delegate
    override fun clearDefaultFixed64() {
        __defaultFixed64Delegate.clearField(this)
    }

    internal val __defaultSfixed32Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.defaultSfixed32) { -123456789 }
    override var defaultSfixed32: Int by __defaultSfixed32Delegate
    override fun clearDefaultSfixed32() {
        __defaultSfixed32Delegate.clearField(this)
    }

    internal val __defaultSfixed64Delegate: MsgFieldDelegate<Long> = MsgFieldDelegate(PresenceIndices.defaultSfixed64) { -9123456789123456789L }
    override var defaultSfixed64: Long by __defaultSfixed64Delegate
    override fun clearDefaultSfixed64() {
        __defaultSfixed64Delegate.clearField(this)
    }

    internal val __defaultFloatDelegate: MsgFieldDelegate<Float> = MsgFieldDelegate(PresenceIndices.defaultFloat) { Float.fromBits(0x50061C46) }
    override var defaultFloat: Float by __defaultFloatDelegate
    override fun clearDefaultFloat() {
        __defaultFloatDelegate.clearField(this)
    }

    internal val __defaultDoubleDelegate: MsgFieldDelegate<Double> = MsgFieldDelegate(PresenceIndices.defaultDouble) { Double.fromBits(0x44ADA56A4B0835C0L) }
    override var defaultDouble: Double by __defaultDoubleDelegate
    override fun clearDefaultDouble() {
        __defaultDoubleDelegate.clearField(this)
    }

    internal val __defaultBoolDelegate: MsgFieldDelegate<Boolean> = MsgFieldDelegate(PresenceIndices.defaultBool) { true }
    override var defaultBool: Boolean by __defaultBoolDelegate
    override fun clearDefaultBool() {
        __defaultBoolDelegate.clearField(this)
    }

    internal val __defaultStringDelegate: MsgFieldDelegate<String> = MsgFieldDelegate(PresenceIndices.defaultString) { "Rosebud" }
    override var defaultString: String by __defaultStringDelegate
    override fun clearDefaultString() {
        __defaultStringDelegate.clearField(this)
    }

    internal val __defaultBytesDelegate: MsgFieldDelegate<ByteString> = MsgFieldDelegate(PresenceIndices.defaultBytes) { BytesDefaults.defaultBytes }
    override var defaultBytes: ByteString by __defaultBytesDelegate
    override fun clearDefaultBytes() {
        __defaultBytesDelegate.clearField(this)
    }

    internal val __fieldname1Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.fieldname1) { 0 }
    override var fieldname1: Int by __fieldname1Delegate
    override fun clearFieldname1() {
        __fieldname1Delegate.clearField(this)
    }

    internal val __fieldName2Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.fieldName2) { 0 }
    override var fieldName2: Int by __fieldName2Delegate
    override fun clearFieldName2() {
        __fieldName2Delegate.clearField(this)
    }

    internal val ___fieldName3Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices._fieldName3) { 0 }
    override var _fieldName3: Int by ___fieldName3Delegate
    override fun clear_fieldName3() {
        ___fieldName3Delegate.clearField(this)
    }

    internal val __fieldName4_Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.fieldName4_) { 0 }
    override var fieldName4_: Int by __fieldName4_Delegate
    override fun clearFieldName4_() {
        __fieldName4_Delegate.clearField(this)
    }

    internal val __field0name5Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.field0name5) { 0 }
    override var field0name5: Int by __field0name5Delegate
    override fun clearField0name5() {
        __field0name5Delegate.clearField(this)
    }

    internal val __field0Name6Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.field0Name6) { 0 }
    override var field0Name6: Int by __field0Name6Delegate
    override fun clearField0Name6() {
        __field0Name6Delegate.clearField(this)
    }

    internal val __fieldName7Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.fieldName7) { 0 }
    override var fieldName7: Int by __fieldName7Delegate
    override fun clearFieldName7() {
        __fieldName7Delegate.clearField(this)
    }

    internal val __fieldName8Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.fieldName8) { 0 }
    override var fieldName8: Int by __fieldName8Delegate
    override fun clearFieldName8() {
        __fieldName8Delegate.clearField(this)
    }

    internal val __fieldName9Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.fieldName9) { 0 }
    override var fieldName9: Int by __fieldName9Delegate
    override fun clearFieldName9() {
        __fieldName9Delegate.clearField(this)
    }

    internal val __fieldName10Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.fieldName10) { 0 }
    override var fieldName10: Int by __fieldName10Delegate
    override fun clearFieldName10() {
        __fieldName10Delegate.clearField(this)
    }

    internal val __fieldNAME11Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.fieldNAME11) { 0 }
    override var fieldNAME11: Int by __fieldNAME11Delegate
    override fun clearFieldNAME11() {
        __fieldNAME11Delegate.clearField(this)
    }

    internal val __fieldName12Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.fieldName12) { 0 }
    override var fieldName12: Int by __fieldName12Delegate
    override fun clearFieldName12() {
        __fieldName12Delegate.clearField(this)
    }

    internal val ____fieldName13Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.__fieldName13) { 0 }
    override var __fieldName13: Int by ____fieldName13Delegate
    override fun clear__fieldName13() {
        ____fieldName13Delegate.clearField(this)
    }

    internal val ____fieldName14Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.__fieldName14) { 0 }
    override var __fieldName14: Int by ____fieldName14Delegate
    override fun clear__fieldName14() {
        ____fieldName14Delegate.clearField(this)
    }

    internal val __fieldName15Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.fieldName15) { 0 }
    override var fieldName15: Int by __fieldName15Delegate
    override fun clearFieldName15() {
        __fieldName15Delegate.clearField(this)
    }

    internal val __fieldName16Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.fieldName16) { 0 }
    override var fieldName16: Int by __fieldName16Delegate
    override fun clearFieldName16() {
        __fieldName16Delegate.clearField(this)
    }

    internal val __fieldName17__Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.fieldName17__) { 0 }
    override var fieldName17__: Int by __fieldName17__Delegate
    override fun clearFieldName17__() {
        __fieldName17__Delegate.clearField(this)
    }

    internal val __fieldName18__Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.fieldName18__) { 0 }
    override var fieldName18__: Int by __fieldName18__Delegate
    override fun clearFieldName18__() {
        __fieldName18__Delegate.clearField(this)
    }

    internal val __messageSetCorrectDelegate: MsgFieldDelegate<TestAllTypesProto2.MessageSetCorrect> = MsgFieldDelegate(PresenceIndices.messageSetCorrect) { MessageSetCorrectInternal.DEFAULT }
    override var messageSetCorrect: TestAllTypesProto2.MessageSetCorrect by __messageSetCorrectDelegate

    override fun clearMessageSetCorrect() {
        __messageSetCorrectDelegate.clearField(this)
    }

    private val _owner: TestAllTypesProto2Internal = this

    @InternalRpcApi
    val _presence: TestAllTypesProto2Presence = object : TestAllTypesProto2Presence, InternalPresenceObject {
        override val _message: TestAllTypesProto2Internal get() = _owner

        override val hasOptionalInt32: Boolean get() = presenceMask[PresenceIndices.optionalInt32]

        override val hasOptionalInt64: Boolean get() = presenceMask[PresenceIndices.optionalInt64]

        override val hasOptionalUint32: Boolean get() = presenceMask[PresenceIndices.optionalUint32]

        override val hasOptionalUint64: Boolean get() = presenceMask[PresenceIndices.optionalUint64]

        override val hasOptionalSint32: Boolean get() = presenceMask[PresenceIndices.optionalSint32]

        override val hasOptionalSint64: Boolean get() = presenceMask[PresenceIndices.optionalSint64]

        override val hasOptionalFixed32: Boolean get() = presenceMask[PresenceIndices.optionalFixed32]

        override val hasOptionalFixed64: Boolean get() = presenceMask[PresenceIndices.optionalFixed64]

        override val hasOptionalSfixed32: Boolean get() = presenceMask[PresenceIndices.optionalSfixed32]

        override val hasOptionalSfixed64: Boolean get() = presenceMask[PresenceIndices.optionalSfixed64]

        override val hasOptionalFloat: Boolean get() = presenceMask[PresenceIndices.optionalFloat]

        override val hasOptionalDouble: Boolean get() = presenceMask[PresenceIndices.optionalDouble]

        override val hasOptionalBool: Boolean get() = presenceMask[PresenceIndices.optionalBool]

        override val hasOptionalString: Boolean get() = presenceMask[PresenceIndices.optionalString]

        override val hasOptionalBytes: Boolean get() = presenceMask[PresenceIndices.optionalBytes]

        override val hasOptionalNestedMessage: Boolean get() = presenceMask[PresenceIndices.optionalNestedMessage]

        override val hasOptionalForeignMessage: Boolean get() = presenceMask[PresenceIndices.optionalForeignMessage]

        override val hasOptionalNestedEnum: Boolean get() = presenceMask[PresenceIndices.optionalNestedEnum]

        override val hasOptionalForeignEnum: Boolean get() = presenceMask[PresenceIndices.optionalForeignEnum]

        override val hasOptionalStringPiece: Boolean get() = presenceMask[PresenceIndices.optionalStringPiece]

        override val hasOptionalCord: Boolean get() = presenceMask[PresenceIndices.optionalCord]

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

        override val hasData: Boolean get() = presenceMask[PresenceIndices.data]

        override val hasMultiwordgroupfield: Boolean get() = presenceMask[PresenceIndices.multiwordgroupfield]

        override val hasDefaultInt32: Boolean get() = presenceMask[PresenceIndices.defaultInt32]

        override val hasDefaultInt64: Boolean get() = presenceMask[PresenceIndices.defaultInt64]

        override val hasDefaultUint32: Boolean get() = presenceMask[PresenceIndices.defaultUint32]

        override val hasDefaultUint64: Boolean get() = presenceMask[PresenceIndices.defaultUint64]

        override val hasDefaultSint32: Boolean get() = presenceMask[PresenceIndices.defaultSint32]

        override val hasDefaultSint64: Boolean get() = presenceMask[PresenceIndices.defaultSint64]

        override val hasDefaultFixed32: Boolean get() = presenceMask[PresenceIndices.defaultFixed32]

        override val hasDefaultFixed64: Boolean get() = presenceMask[PresenceIndices.defaultFixed64]

        override val hasDefaultSfixed32: Boolean get() = presenceMask[PresenceIndices.defaultSfixed32]

        override val hasDefaultSfixed64: Boolean get() = presenceMask[PresenceIndices.defaultSfixed64]

        override val hasDefaultFloat: Boolean get() = presenceMask[PresenceIndices.defaultFloat]

        override val hasDefaultDouble: Boolean get() = presenceMask[PresenceIndices.defaultDouble]

        override val hasDefaultBool: Boolean get() = presenceMask[PresenceIndices.defaultBool]

        override val hasDefaultString: Boolean get() = presenceMask[PresenceIndices.defaultString]

        override val hasDefaultBytes: Boolean get() = presenceMask[PresenceIndices.defaultBytes]

        override val hasFieldname1: Boolean get() = presenceMask[PresenceIndices.fieldname1]

        override val hasFieldName2: Boolean get() = presenceMask[PresenceIndices.fieldName2]

        override val has_fieldName3: Boolean get() = presenceMask[PresenceIndices._fieldName3]

        override val hasFieldName4_: Boolean get() = presenceMask[PresenceIndices.fieldName4_]

        override val hasField0name5: Boolean get() = presenceMask[PresenceIndices.field0name5]

        override val hasField0Name6: Boolean get() = presenceMask[PresenceIndices.field0Name6]

        override val hasFieldName7: Boolean get() = presenceMask[PresenceIndices.fieldName7]

        override val hasFieldName8: Boolean get() = presenceMask[PresenceIndices.fieldName8]

        override val hasFieldName9: Boolean get() = presenceMask[PresenceIndices.fieldName9]

        override val hasFieldName10: Boolean get() = presenceMask[PresenceIndices.fieldName10]

        override val hasFieldNAME11: Boolean get() = presenceMask[PresenceIndices.fieldNAME11]

        override val hasFieldName12: Boolean get() = presenceMask[PresenceIndices.fieldName12]

        override val has__fieldName13: Boolean get() = presenceMask[PresenceIndices.__fieldName13]

        override val has__fieldName14: Boolean get() = presenceMask[PresenceIndices.__fieldName14]

        override val hasFieldName15: Boolean get() = presenceMask[PresenceIndices.fieldName15]

        override val hasFieldName16: Boolean get() = presenceMask[PresenceIndices.fieldName16]

        override val hasFieldName17__: Boolean get() = presenceMask[PresenceIndices.fieldName17__]

        override val hasFieldName18__: Boolean get() = presenceMask[PresenceIndices.fieldName18__]

        override val hasMessageSetCorrect: Boolean get() = presenceMask[PresenceIndices.messageSetCorrect]
    }

    override fun hashCode(): Int {
        var result = if (presenceMask[PresenceIndices.optionalInt32]) this.optionalInt32.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalInt64]) this.optionalInt64.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalUint32]) this.optionalUint32.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalUint64]) this.optionalUint64.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalSint32]) this.optionalSint32.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalSint64]) this.optionalSint64.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalFixed32]) this.optionalFixed32.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalFixed64]) this.optionalFixed64.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalSfixed32]) this.optionalSfixed32.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalSfixed64]) this.optionalSfixed64.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalFloat]) this.optionalFloat.toBits().hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalDouble]) this.optionalDouble.toBits().hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalBool]) this.optionalBool.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalString]) this.optionalString.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalBytes]) this.optionalBytes.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalNestedMessage]) this.optionalNestedMessage.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalForeignMessage]) this.optionalForeignMessage.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalNestedEnum]) this.optionalNestedEnum.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalForeignEnum]) this.optionalForeignEnum.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalStringPiece]) this.optionalStringPiece.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalCord]) this.optionalCord.hashCode() else 0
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
        result = 31 * result + this.mapInt32Bool.hashCode()
        result = 31 * result + this.mapInt32Float.hashCode()
        result = 31 * result + this.mapInt32Double.hashCode()
        result = 31 * result + this.mapInt32NestedMessage.hashCode()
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
            else -> 0
        }

        result = 31 * result + if (presenceMask[PresenceIndices.data]) this.data.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.multiwordgroupfield]) this.multiwordgroupfield.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.defaultInt32]) this.defaultInt32.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.defaultInt64]) this.defaultInt64.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.defaultUint32]) this.defaultUint32.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.defaultUint64]) this.defaultUint64.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.defaultSint32]) this.defaultSint32.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.defaultSint64]) this.defaultSint64.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.defaultFixed32]) this.defaultFixed32.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.defaultFixed64]) this.defaultFixed64.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.defaultSfixed32]) this.defaultSfixed32.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.defaultSfixed64]) this.defaultSfixed64.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.defaultFloat]) this.defaultFloat.toBits().hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.defaultDouble]) this.defaultDouble.toBits().hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.defaultBool]) this.defaultBool.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.defaultString]) this.defaultString.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.defaultBytes]) this.defaultBytes.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.fieldname1]) this.fieldname1.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.fieldName2]) this.fieldName2.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices._fieldName3]) this._fieldName3.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.fieldName4_]) this.fieldName4_.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.field0name5]) this.field0name5.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.field0Name6]) this.field0Name6.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.fieldName7]) this.fieldName7.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.fieldName8]) this.fieldName8.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.fieldName9]) this.fieldName9.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.fieldName10]) this.fieldName10.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.fieldNAME11]) this.fieldNAME11.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.fieldName12]) this.fieldName12.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.__fieldName13]) this.__fieldName13.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.__fieldName14]) this.__fieldName14.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.fieldName15]) this.fieldName15.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.fieldName16]) this.fieldName16.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.fieldName17__]) this.fieldName17__.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.fieldName18__]) this.fieldName18__.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.messageSetCorrect]) this.messageSetCorrect.hashCode() else 0
        result = 31 * result + extensionsHashCode()
        return result
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as TestAllTypesProto2Internal
        if (presenceMask != other.presenceMask) return false
        if (presenceMask[PresenceIndices.optionalInt32] && this.optionalInt32 != other.optionalInt32) return false
        if (presenceMask[PresenceIndices.optionalInt64] && this.optionalInt64 != other.optionalInt64) return false
        if (presenceMask[PresenceIndices.optionalUint32] && this.optionalUint32 != other.optionalUint32) return false
        if (presenceMask[PresenceIndices.optionalUint64] && this.optionalUint64 != other.optionalUint64) return false
        if (presenceMask[PresenceIndices.optionalSint32] && this.optionalSint32 != other.optionalSint32) return false
        if (presenceMask[PresenceIndices.optionalSint64] && this.optionalSint64 != other.optionalSint64) return false
        if (presenceMask[PresenceIndices.optionalFixed32] && this.optionalFixed32 != other.optionalFixed32) return false
        if (presenceMask[PresenceIndices.optionalFixed64] && this.optionalFixed64 != other.optionalFixed64) return false
        if (presenceMask[PresenceIndices.optionalSfixed32] && this.optionalSfixed32 != other.optionalSfixed32) return false
        if (presenceMask[PresenceIndices.optionalSfixed64] && this.optionalSfixed64 != other.optionalSfixed64) return false
        if (presenceMask[PresenceIndices.optionalFloat] && this.optionalFloat.toBits() != other.optionalFloat.toBits()) return false
        if (presenceMask[PresenceIndices.optionalDouble] && this.optionalDouble.toBits() != other.optionalDouble.toBits()) return false
        if (presenceMask[PresenceIndices.optionalBool] && this.optionalBool != other.optionalBool) return false
        if (presenceMask[PresenceIndices.optionalString] && this.optionalString != other.optionalString) return false
        if (presenceMask[PresenceIndices.optionalBytes] && this.optionalBytes != other.optionalBytes) return false
        if (presenceMask[PresenceIndices.optionalNestedMessage] && this.optionalNestedMessage != other.optionalNestedMessage) return false
        if (presenceMask[PresenceIndices.optionalForeignMessage] && this.optionalForeignMessage != other.optionalForeignMessage) return false
        if (presenceMask[PresenceIndices.optionalNestedEnum] && this.optionalNestedEnum != other.optionalNestedEnum) return false
        if (presenceMask[PresenceIndices.optionalForeignEnum] && this.optionalForeignEnum != other.optionalForeignEnum) return false
        if (presenceMask[PresenceIndices.optionalStringPiece] && this.optionalStringPiece != other.optionalStringPiece) return false
        if (presenceMask[PresenceIndices.optionalCord] && this.optionalCord != other.optionalCord) return false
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
        if (this.mapInt32Bool != other.mapInt32Bool) return false
        if (this.mapInt32Float != other.mapInt32Float) return false
        if (this.mapInt32Double != other.mapInt32Double) return false
        if (this.mapInt32NestedMessage != other.mapInt32NestedMessage) return false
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
        if (presenceMask[PresenceIndices.data] && this.data != other.data) return false
        if (presenceMask[PresenceIndices.multiwordgroupfield] && this.multiwordgroupfield != other.multiwordgroupfield) return false
        if (presenceMask[PresenceIndices.defaultInt32] && this.defaultInt32 != other.defaultInt32) return false
        if (presenceMask[PresenceIndices.defaultInt64] && this.defaultInt64 != other.defaultInt64) return false
        if (presenceMask[PresenceIndices.defaultUint32] && this.defaultUint32 != other.defaultUint32) return false
        if (presenceMask[PresenceIndices.defaultUint64] && this.defaultUint64 != other.defaultUint64) return false
        if (presenceMask[PresenceIndices.defaultSint32] && this.defaultSint32 != other.defaultSint32) return false
        if (presenceMask[PresenceIndices.defaultSint64] && this.defaultSint64 != other.defaultSint64) return false
        if (presenceMask[PresenceIndices.defaultFixed32] && this.defaultFixed32 != other.defaultFixed32) return false
        if (presenceMask[PresenceIndices.defaultFixed64] && this.defaultFixed64 != other.defaultFixed64) return false
        if (presenceMask[PresenceIndices.defaultSfixed32] && this.defaultSfixed32 != other.defaultSfixed32) return false
        if (presenceMask[PresenceIndices.defaultSfixed64] && this.defaultSfixed64 != other.defaultSfixed64) return false
        if (presenceMask[PresenceIndices.defaultFloat] && this.defaultFloat.toBits() != other.defaultFloat.toBits()) return false
        if (presenceMask[PresenceIndices.defaultDouble] && this.defaultDouble.toBits() != other.defaultDouble.toBits()) return false
        if (presenceMask[PresenceIndices.defaultBool] && this.defaultBool != other.defaultBool) return false
        if (presenceMask[PresenceIndices.defaultString] && this.defaultString != other.defaultString) return false
        if (presenceMask[PresenceIndices.defaultBytes] && this.defaultBytes != other.defaultBytes) return false
        if (presenceMask[PresenceIndices.fieldname1] && this.fieldname1 != other.fieldname1) return false
        if (presenceMask[PresenceIndices.fieldName2] && this.fieldName2 != other.fieldName2) return false
        if (presenceMask[PresenceIndices._fieldName3] && this._fieldName3 != other._fieldName3) return false
        if (presenceMask[PresenceIndices.fieldName4_] && this.fieldName4_ != other.fieldName4_) return false
        if (presenceMask[PresenceIndices.field0name5] && this.field0name5 != other.field0name5) return false
        if (presenceMask[PresenceIndices.field0Name6] && this.field0Name6 != other.field0Name6) return false
        if (presenceMask[PresenceIndices.fieldName7] && this.fieldName7 != other.fieldName7) return false
        if (presenceMask[PresenceIndices.fieldName8] && this.fieldName8 != other.fieldName8) return false
        if (presenceMask[PresenceIndices.fieldName9] && this.fieldName9 != other.fieldName9) return false
        if (presenceMask[PresenceIndices.fieldName10] && this.fieldName10 != other.fieldName10) return false
        if (presenceMask[PresenceIndices.fieldNAME11] && this.fieldNAME11 != other.fieldNAME11) return false
        if (presenceMask[PresenceIndices.fieldName12] && this.fieldName12 != other.fieldName12) return false
        if (presenceMask[PresenceIndices.__fieldName13] && this.__fieldName13 != other.__fieldName13) return false
        if (presenceMask[PresenceIndices.__fieldName14] && this.__fieldName14 != other.__fieldName14) return false
        if (presenceMask[PresenceIndices.fieldName15] && this.fieldName15 != other.fieldName15) return false
        if (presenceMask[PresenceIndices.fieldName16] && this.fieldName16 != other.fieldName16) return false
        if (presenceMask[PresenceIndices.fieldName17__] && this.fieldName17__ != other.fieldName17__) return false
        if (presenceMask[PresenceIndices.fieldName18__] && this.fieldName18__ != other.fieldName18__) return false
        if (presenceMask[PresenceIndices.messageSetCorrect] && this.messageSetCorrect != other.messageSetCorrect) return false
        return extensionsEqual(other)
    }

    override fun toString(): String {
        return asString()
    }

    fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val nextIndentString = " ".repeat(indent + 4)
        val builder = StringBuilder()
        builder.appendLine("TestAllTypesProto2(")
        if (presenceMask[PresenceIndices.optionalInt32]) {
            builder.appendLine("${nextIndentString}optionalInt32=${this.optionalInt32},")
        } else {
            builder.appendLine("${nextIndentString}optionalInt32=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalInt64]) {
            builder.appendLine("${nextIndentString}optionalInt64=${this.optionalInt64},")
        } else {
            builder.appendLine("${nextIndentString}optionalInt64=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalUint32]) {
            builder.appendLine("${nextIndentString}optionalUint32=${this.optionalUint32},")
        } else {
            builder.appendLine("${nextIndentString}optionalUint32=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalUint64]) {
            builder.appendLine("${nextIndentString}optionalUint64=${this.optionalUint64},")
        } else {
            builder.appendLine("${nextIndentString}optionalUint64=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalSint32]) {
            builder.appendLine("${nextIndentString}optionalSint32=${this.optionalSint32},")
        } else {
            builder.appendLine("${nextIndentString}optionalSint32=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalSint64]) {
            builder.appendLine("${nextIndentString}optionalSint64=${this.optionalSint64},")
        } else {
            builder.appendLine("${nextIndentString}optionalSint64=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalFixed32]) {
            builder.appendLine("${nextIndentString}optionalFixed32=${this.optionalFixed32},")
        } else {
            builder.appendLine("${nextIndentString}optionalFixed32=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalFixed64]) {
            builder.appendLine("${nextIndentString}optionalFixed64=${this.optionalFixed64},")
        } else {
            builder.appendLine("${nextIndentString}optionalFixed64=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalSfixed32]) {
            builder.appendLine("${nextIndentString}optionalSfixed32=${this.optionalSfixed32},")
        } else {
            builder.appendLine("${nextIndentString}optionalSfixed32=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalSfixed64]) {
            builder.appendLine("${nextIndentString}optionalSfixed64=${this.optionalSfixed64},")
        } else {
            builder.appendLine("${nextIndentString}optionalSfixed64=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalFloat]) {
            builder.appendLine("${nextIndentString}optionalFloat=${this.optionalFloat},")
        } else {
            builder.appendLine("${nextIndentString}optionalFloat=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalDouble]) {
            builder.appendLine("${nextIndentString}optionalDouble=${this.optionalDouble},")
        } else {
            builder.appendLine("${nextIndentString}optionalDouble=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalBool]) {
            builder.appendLine("${nextIndentString}optionalBool=${this.optionalBool},")
        } else {
            builder.appendLine("${nextIndentString}optionalBool=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalString]) {
            builder.appendLine("${nextIndentString}optionalString=${this.optionalString},")
        } else {
            builder.appendLine("${nextIndentString}optionalString=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalBytes]) {
            builder.appendLine("${nextIndentString}optionalBytes=${this.optionalBytes.protoToString()},")
        } else {
            builder.appendLine("${nextIndentString}optionalBytes=<unset>,")
        }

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

        if (presenceMask[PresenceIndices.optionalNestedEnum]) {
            builder.appendLine("${nextIndentString}optionalNestedEnum=${this.optionalNestedEnum},")
        } else {
            builder.appendLine("${nextIndentString}optionalNestedEnum=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalForeignEnum]) {
            builder.appendLine("${nextIndentString}optionalForeignEnum=${this.optionalForeignEnum},")
        } else {
            builder.appendLine("${nextIndentString}optionalForeignEnum=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalStringPiece]) {
            builder.appendLine("${nextIndentString}optionalStringPiece=${this.optionalStringPiece},")
        } else {
            builder.appendLine("${nextIndentString}optionalStringPiece=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalCord]) {
            builder.appendLine("${nextIndentString}optionalCord=${this.optionalCord},")
        } else {
            builder.appendLine("${nextIndentString}optionalCord=<unset>,")
        }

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
        builder.appendLine("${nextIndentString}mapInt32Bool=${this.mapInt32Bool},")
        builder.appendLine("${nextIndentString}mapInt32Float=${this.mapInt32Float},")
        builder.appendLine("${nextIndentString}mapInt32Double=${this.mapInt32Double},")
        builder.appendLine("${nextIndentString}mapInt32NestedMessage=${this.mapInt32NestedMessage},")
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

        if (presenceMask[PresenceIndices.data]) {
            builder.appendLine("${nextIndentString}data=${this.data.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}data=<unset>,")
        }

        if (presenceMask[PresenceIndices.multiwordgroupfield]) {
            builder.appendLine("${nextIndentString}multiwordgroupfield=${this.multiwordgroupfield.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}multiwordgroupfield=<unset>,")
        }

        if (presenceMask[PresenceIndices.defaultInt32]) {
            builder.appendLine("${nextIndentString}defaultInt32=${this.defaultInt32},")
        } else {
            builder.appendLine("${nextIndentString}defaultInt32=<unset>,")
        }

        if (presenceMask[PresenceIndices.defaultInt64]) {
            builder.appendLine("${nextIndentString}defaultInt64=${this.defaultInt64},")
        } else {
            builder.appendLine("${nextIndentString}defaultInt64=<unset>,")
        }

        if (presenceMask[PresenceIndices.defaultUint32]) {
            builder.appendLine("${nextIndentString}defaultUint32=${this.defaultUint32},")
        } else {
            builder.appendLine("${nextIndentString}defaultUint32=<unset>,")
        }

        if (presenceMask[PresenceIndices.defaultUint64]) {
            builder.appendLine("${nextIndentString}defaultUint64=${this.defaultUint64},")
        } else {
            builder.appendLine("${nextIndentString}defaultUint64=<unset>,")
        }

        if (presenceMask[PresenceIndices.defaultSint32]) {
            builder.appendLine("${nextIndentString}defaultSint32=${this.defaultSint32},")
        } else {
            builder.appendLine("${nextIndentString}defaultSint32=<unset>,")
        }

        if (presenceMask[PresenceIndices.defaultSint64]) {
            builder.appendLine("${nextIndentString}defaultSint64=${this.defaultSint64},")
        } else {
            builder.appendLine("${nextIndentString}defaultSint64=<unset>,")
        }

        if (presenceMask[PresenceIndices.defaultFixed32]) {
            builder.appendLine("${nextIndentString}defaultFixed32=${this.defaultFixed32},")
        } else {
            builder.appendLine("${nextIndentString}defaultFixed32=<unset>,")
        }

        if (presenceMask[PresenceIndices.defaultFixed64]) {
            builder.appendLine("${nextIndentString}defaultFixed64=${this.defaultFixed64},")
        } else {
            builder.appendLine("${nextIndentString}defaultFixed64=<unset>,")
        }

        if (presenceMask[PresenceIndices.defaultSfixed32]) {
            builder.appendLine("${nextIndentString}defaultSfixed32=${this.defaultSfixed32},")
        } else {
            builder.appendLine("${nextIndentString}defaultSfixed32=<unset>,")
        }

        if (presenceMask[PresenceIndices.defaultSfixed64]) {
            builder.appendLine("${nextIndentString}defaultSfixed64=${this.defaultSfixed64},")
        } else {
            builder.appendLine("${nextIndentString}defaultSfixed64=<unset>,")
        }

        if (presenceMask[PresenceIndices.defaultFloat]) {
            builder.appendLine("${nextIndentString}defaultFloat=${this.defaultFloat},")
        } else {
            builder.appendLine("${nextIndentString}defaultFloat=<unset>,")
        }

        if (presenceMask[PresenceIndices.defaultDouble]) {
            builder.appendLine("${nextIndentString}defaultDouble=${this.defaultDouble},")
        } else {
            builder.appendLine("${nextIndentString}defaultDouble=<unset>,")
        }

        if (presenceMask[PresenceIndices.defaultBool]) {
            builder.appendLine("${nextIndentString}defaultBool=${this.defaultBool},")
        } else {
            builder.appendLine("${nextIndentString}defaultBool=<unset>,")
        }

        if (presenceMask[PresenceIndices.defaultString]) {
            builder.appendLine("${nextIndentString}defaultString=${this.defaultString},")
        } else {
            builder.appendLine("${nextIndentString}defaultString=<unset>,")
        }

        if (presenceMask[PresenceIndices.defaultBytes]) {
            builder.appendLine("${nextIndentString}defaultBytes=${this.defaultBytes.protoToString()},")
        } else {
            builder.appendLine("${nextIndentString}defaultBytes=<unset>,")
        }

        if (presenceMask[PresenceIndices.fieldname1]) {
            builder.appendLine("${nextIndentString}fieldname1=${this.fieldname1},")
        } else {
            builder.appendLine("${nextIndentString}fieldname1=<unset>,")
        }

        if (presenceMask[PresenceIndices.fieldName2]) {
            builder.appendLine("${nextIndentString}fieldName2=${this.fieldName2},")
        } else {
            builder.appendLine("${nextIndentString}fieldName2=<unset>,")
        }

        if (presenceMask[PresenceIndices._fieldName3]) {
            builder.appendLine("${nextIndentString}_fieldName3=${this._fieldName3},")
        } else {
            builder.appendLine("${nextIndentString}_fieldName3=<unset>,")
        }

        if (presenceMask[PresenceIndices.fieldName4_]) {
            builder.appendLine("${nextIndentString}fieldName4_=${this.fieldName4_},")
        } else {
            builder.appendLine("${nextIndentString}fieldName4_=<unset>,")
        }

        if (presenceMask[PresenceIndices.field0name5]) {
            builder.appendLine("${nextIndentString}field0name5=${this.field0name5},")
        } else {
            builder.appendLine("${nextIndentString}field0name5=<unset>,")
        }

        if (presenceMask[PresenceIndices.field0Name6]) {
            builder.appendLine("${nextIndentString}field0Name6=${this.field0Name6},")
        } else {
            builder.appendLine("${nextIndentString}field0Name6=<unset>,")
        }

        if (presenceMask[PresenceIndices.fieldName7]) {
            builder.appendLine("${nextIndentString}fieldName7=${this.fieldName7},")
        } else {
            builder.appendLine("${nextIndentString}fieldName7=<unset>,")
        }

        if (presenceMask[PresenceIndices.fieldName8]) {
            builder.appendLine("${nextIndentString}fieldName8=${this.fieldName8},")
        } else {
            builder.appendLine("${nextIndentString}fieldName8=<unset>,")
        }

        if (presenceMask[PresenceIndices.fieldName9]) {
            builder.appendLine("${nextIndentString}fieldName9=${this.fieldName9},")
        } else {
            builder.appendLine("${nextIndentString}fieldName9=<unset>,")
        }

        if (presenceMask[PresenceIndices.fieldName10]) {
            builder.appendLine("${nextIndentString}fieldName10=${this.fieldName10},")
        } else {
            builder.appendLine("${nextIndentString}fieldName10=<unset>,")
        }

        if (presenceMask[PresenceIndices.fieldNAME11]) {
            builder.appendLine("${nextIndentString}fieldNAME11=${this.fieldNAME11},")
        } else {
            builder.appendLine("${nextIndentString}fieldNAME11=<unset>,")
        }

        if (presenceMask[PresenceIndices.fieldName12]) {
            builder.appendLine("${nextIndentString}fieldName12=${this.fieldName12},")
        } else {
            builder.appendLine("${nextIndentString}fieldName12=<unset>,")
        }

        if (presenceMask[PresenceIndices.__fieldName13]) {
            builder.appendLine("${nextIndentString}__fieldName13=${this.__fieldName13},")
        } else {
            builder.appendLine("${nextIndentString}__fieldName13=<unset>,")
        }

        if (presenceMask[PresenceIndices.__fieldName14]) {
            builder.appendLine("${nextIndentString}__fieldName14=${this.__fieldName14},")
        } else {
            builder.appendLine("${nextIndentString}__fieldName14=<unset>,")
        }

        if (presenceMask[PresenceIndices.fieldName15]) {
            builder.appendLine("${nextIndentString}fieldName15=${this.fieldName15},")
        } else {
            builder.appendLine("${nextIndentString}fieldName15=<unset>,")
        }

        if (presenceMask[PresenceIndices.fieldName16]) {
            builder.appendLine("${nextIndentString}fieldName16=${this.fieldName16},")
        } else {
            builder.appendLine("${nextIndentString}fieldName16=<unset>,")
        }

        if (presenceMask[PresenceIndices.fieldName17__]) {
            builder.appendLine("${nextIndentString}fieldName17__=${this.fieldName17__},")
        } else {
            builder.appendLine("${nextIndentString}fieldName17__=<unset>,")
        }

        if (presenceMask[PresenceIndices.fieldName18__]) {
            builder.appendLine("${nextIndentString}fieldName18__=${this.fieldName18__},")
        } else {
            builder.appendLine("${nextIndentString}fieldName18__=<unset>,")
        }

        if (presenceMask[PresenceIndices.messageSetCorrect]) {
            builder.appendLine("${nextIndentString}messageSetCorrect=${this.messageSetCorrect.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}messageSetCorrect=<unset>,")
        }

        builder.appendExtensions(nextIndentString)
        builder.append("${indentString})")
        return builder.toString()
    }

    override fun copyInternal(): TestAllTypesProto2Internal {
        return copyInternal { }
    }

    @InternalRpcApi
    fun copyInternal(body: TestAllTypesProto2Internal.() -> Unit): TestAllTypesProto2Internal {
        val copy = TestAllTypesProto2Internal()
        if (presenceMask[PresenceIndices.optionalInt32]) {
            copy.optionalInt32 = this.optionalInt32
        }

        if (presenceMask[PresenceIndices.optionalInt64]) {
            copy.optionalInt64 = this.optionalInt64
        }

        if (presenceMask[PresenceIndices.optionalUint32]) {
            copy.optionalUint32 = this.optionalUint32
        }

        if (presenceMask[PresenceIndices.optionalUint64]) {
            copy.optionalUint64 = this.optionalUint64
        }

        if (presenceMask[PresenceIndices.optionalSint32]) {
            copy.optionalSint32 = this.optionalSint32
        }

        if (presenceMask[PresenceIndices.optionalSint64]) {
            copy.optionalSint64 = this.optionalSint64
        }

        if (presenceMask[PresenceIndices.optionalFixed32]) {
            copy.optionalFixed32 = this.optionalFixed32
        }

        if (presenceMask[PresenceIndices.optionalFixed64]) {
            copy.optionalFixed64 = this.optionalFixed64
        }

        if (presenceMask[PresenceIndices.optionalSfixed32]) {
            copy.optionalSfixed32 = this.optionalSfixed32
        }

        if (presenceMask[PresenceIndices.optionalSfixed64]) {
            copy.optionalSfixed64 = this.optionalSfixed64
        }

        if (presenceMask[PresenceIndices.optionalFloat]) {
            copy.optionalFloat = this.optionalFloat
        }

        if (presenceMask[PresenceIndices.optionalDouble]) {
            copy.optionalDouble = this.optionalDouble
        }

        if (presenceMask[PresenceIndices.optionalBool]) {
            copy.optionalBool = this.optionalBool
        }

        if (presenceMask[PresenceIndices.optionalString]) {
            copy.optionalString = this.optionalString
        }

        if (presenceMask[PresenceIndices.optionalBytes]) {
            copy.optionalBytes = this.optionalBytes
        }

        if (presenceMask[PresenceIndices.optionalNestedMessage]) {
            copy.optionalNestedMessage = this.optionalNestedMessage.copy()
        }

        if (presenceMask[PresenceIndices.optionalForeignMessage]) {
            copy.optionalForeignMessage = this.optionalForeignMessage.copy()
        }

        if (presenceMask[PresenceIndices.optionalNestedEnum]) {
            copy.optionalNestedEnum = this.optionalNestedEnum
        }

        if (presenceMask[PresenceIndices.optionalForeignEnum]) {
            copy.optionalForeignEnum = this.optionalForeignEnum
        }

        if (presenceMask[PresenceIndices.optionalStringPiece]) {
            copy.optionalStringPiece = this.optionalStringPiece
        }

        if (presenceMask[PresenceIndices.optionalCord]) {
            copy.optionalCord = this.optionalCord
        }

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
        copy.mapInt32Bool = this.mapInt32Bool.mapValues { it.value }
        copy.mapInt32Float = this.mapInt32Float.mapValues { it.value }
        copy.mapInt32Double = this.mapInt32Double.mapValues { it.value }
        copy.mapInt32NestedMessage = this.mapInt32NestedMessage.mapValues { it.value.copy() }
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

        if (presenceMask[PresenceIndices.data]) {
            copy.data = this.data.copy()
        }

        if (presenceMask[PresenceIndices.multiwordgroupfield]) {
            copy.multiwordgroupfield = this.multiwordgroupfield.copy()
        }

        if (presenceMask[PresenceIndices.defaultInt32]) {
            copy.defaultInt32 = this.defaultInt32
        }

        if (presenceMask[PresenceIndices.defaultInt64]) {
            copy.defaultInt64 = this.defaultInt64
        }

        if (presenceMask[PresenceIndices.defaultUint32]) {
            copy.defaultUint32 = this.defaultUint32
        }

        if (presenceMask[PresenceIndices.defaultUint64]) {
            copy.defaultUint64 = this.defaultUint64
        }

        if (presenceMask[PresenceIndices.defaultSint32]) {
            copy.defaultSint32 = this.defaultSint32
        }

        if (presenceMask[PresenceIndices.defaultSint64]) {
            copy.defaultSint64 = this.defaultSint64
        }

        if (presenceMask[PresenceIndices.defaultFixed32]) {
            copy.defaultFixed32 = this.defaultFixed32
        }

        if (presenceMask[PresenceIndices.defaultFixed64]) {
            copy.defaultFixed64 = this.defaultFixed64
        }

        if (presenceMask[PresenceIndices.defaultSfixed32]) {
            copy.defaultSfixed32 = this.defaultSfixed32
        }

        if (presenceMask[PresenceIndices.defaultSfixed64]) {
            copy.defaultSfixed64 = this.defaultSfixed64
        }

        if (presenceMask[PresenceIndices.defaultFloat]) {
            copy.defaultFloat = this.defaultFloat
        }

        if (presenceMask[PresenceIndices.defaultDouble]) {
            copy.defaultDouble = this.defaultDouble
        }

        if (presenceMask[PresenceIndices.defaultBool]) {
            copy.defaultBool = this.defaultBool
        }

        if (presenceMask[PresenceIndices.defaultString]) {
            copy.defaultString = this.defaultString
        }

        if (presenceMask[PresenceIndices.defaultBytes]) {
            copy.defaultBytes = this.defaultBytes
        }

        if (presenceMask[PresenceIndices.fieldname1]) {
            copy.fieldname1 = this.fieldname1
        }

        if (presenceMask[PresenceIndices.fieldName2]) {
            copy.fieldName2 = this.fieldName2
        }

        if (presenceMask[PresenceIndices._fieldName3]) {
            copy._fieldName3 = this._fieldName3
        }

        if (presenceMask[PresenceIndices.fieldName4_]) {
            copy.fieldName4_ = this.fieldName4_
        }

        if (presenceMask[PresenceIndices.field0name5]) {
            copy.field0name5 = this.field0name5
        }

        if (presenceMask[PresenceIndices.field0Name6]) {
            copy.field0Name6 = this.field0Name6
        }

        if (presenceMask[PresenceIndices.fieldName7]) {
            copy.fieldName7 = this.fieldName7
        }

        if (presenceMask[PresenceIndices.fieldName8]) {
            copy.fieldName8 = this.fieldName8
        }

        if (presenceMask[PresenceIndices.fieldName9]) {
            copy.fieldName9 = this.fieldName9
        }

        if (presenceMask[PresenceIndices.fieldName10]) {
            copy.fieldName10 = this.fieldName10
        }

        if (presenceMask[PresenceIndices.fieldNAME11]) {
            copy.fieldNAME11 = this.fieldNAME11
        }

        if (presenceMask[PresenceIndices.fieldName12]) {
            copy.fieldName12 = this.fieldName12
        }

        if (presenceMask[PresenceIndices.__fieldName13]) {
            copy.__fieldName13 = this.__fieldName13
        }

        if (presenceMask[PresenceIndices.__fieldName14]) {
            copy.__fieldName14 = this.__fieldName14
        }

        if (presenceMask[PresenceIndices.fieldName15]) {
            copy.fieldName15 = this.fieldName15
        }

        if (presenceMask[PresenceIndices.fieldName16]) {
            copy.fieldName16 = this.fieldName16
        }

        if (presenceMask[PresenceIndices.fieldName17__]) {
            copy.fieldName17__ = this.fieldName17__
        }

        if (presenceMask[PresenceIndices.fieldName18__]) {
            copy.fieldName18__ = this.fieldName18__
        }

        if (presenceMask[PresenceIndices.messageSetCorrect]) {
            copy.messageSetCorrect = this.messageSetCorrect.copy()
        }

        copy.copyExtensionsFrom(this)
        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    class NestedMessageInternal: TestAllTypesProto2.NestedMessage.Builder, InternalMessage(fieldsWithPresence = 2) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val a: Int = 0
            const val corecursive: Int = 1
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __aDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.a) { 0 }
        override var a: Int by __aDelegate
        override fun clearA() {
            __aDelegate.clearField(this)
        }

        internal val __corecursiveDelegate: MsgFieldDelegate<TestAllTypesProto2> = MsgFieldDelegate(PresenceIndices.corecursive) { TestAllTypesProto2Internal.DEFAULT }
        override var corecursive: TestAllTypesProto2 by __corecursiveDelegate

        override fun clearCorecursive() {
            __corecursiveDelegate.clearField(this)
        }

        private val _owner: NestedMessageInternal = this

        @InternalRpcApi
        val _presence: TestAllTypesProto2Presence.NestedMessage = object : TestAllTypesProto2Presence.NestedMessage, InternalPresenceObject {
            override val _message: NestedMessageInternal get() = _owner

            override val hasA: Boolean get() = presenceMask[PresenceIndices.a]

            override val hasCorecursive: Boolean get() = presenceMask[PresenceIndices.corecursive]
        }

        override fun hashCode(): Int {
            var result = if (presenceMask[PresenceIndices.a]) this.a.hashCode() else 0
            result = 31 * result + if (presenceMask[PresenceIndices.corecursive]) this.corecursive.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as NestedMessageInternal
            if (presenceMask != other.presenceMask) return false
            if (presenceMask[PresenceIndices.a] && this.a != other.a) return false
            return !presenceMask[PresenceIndices.corecursive] || this.corecursive == other.corecursive
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto2.NestedMessage(")
            if (presenceMask[PresenceIndices.a]) {
                builder.appendLine("${nextIndentString}a=${this.a},")
            } else {
                builder.appendLine("${nextIndentString}a=<unset>,")
            }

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
            if (presenceMask[PresenceIndices.a]) {
                copy.a = this.a
            }

            if (presenceMask[PresenceIndices.corecursive]) {
                copy.corecursive = this.corecursive.copy()
            }

            copy.apply(body)
            this._unknownFields.copyTo(copy._unknownFields)
            return copy
        }

        @InternalRpcApi
        object CODEC: ProtoMessageCodec<TestAllTypesProto2.NestedMessage, NestedMessageInternal>() {
            override fun asInternal(
                value: TestAllTypesProto2.NestedMessage,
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
        object MARSHALLER: ProtoGrpcMarshaller<TestAllTypesProto2.NestedMessage>(CODEC)

        @InternalRpcApi
        object DESCRIPTOR: ProtoDescriptor<TestAllTypesProto2.NestedMessage> {
            override val fullName: String = "protobuf_test_messages.editions.proto2.TestAllTypesProto2.NestedMessage"

            override val codec: ProtoMessageCodec<TestAllTypesProto2.NestedMessage, *> get() = CODEC
        }

        @InternalRpcApi
        companion object {
            val DEFAULT: TestAllTypesProto2.NestedMessage by lazy { NestedMessageInternal() }
        }
    }

    @InternalRpcApi
    class MapInt32Int32EntryInternal: InternalMessage(fieldsWithPresence = 2) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val key: Int = 0
            const val value: Int = 1
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.key) { 0 }
        var key: Int by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.value) { 0 }
        var value: Int by __valueDelegate

        override fun hashCode(): Int {
            var result = if (presenceMask[PresenceIndices.key]) this.key.hashCode() else 0
            result = 31 * result + if (presenceMask[PresenceIndices.value]) this.value.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapInt32Int32EntryInternal
            if (presenceMask != other.presenceMask) return false
            if (presenceMask[PresenceIndices.key] && this.key != other.key) return false
            return !presenceMask[PresenceIndices.value] || this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto2.MapInt32Int32Entry(")
            if (presenceMask[PresenceIndices.key]) {
                builder.appendLine("${nextIndentString}key=${this.key},")
            } else {
                builder.appendLine("${nextIndentString}key=<unset>,")
            }

            if (presenceMask[PresenceIndices.value]) {
                builder.appendLine("${nextIndentString}value=${this.value},")
            } else {
                builder.appendLine("${nextIndentString}value=<unset>,")
            }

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
    class MapInt64Int64EntryInternal: InternalMessage(fieldsWithPresence = 2) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val key: Int = 0
            const val value: Int = 1
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<Long> = MsgFieldDelegate(PresenceIndices.key) { 0L }
        var key: Long by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<Long> = MsgFieldDelegate(PresenceIndices.value) { 0L }
        var value: Long by __valueDelegate

        override fun hashCode(): Int {
            var result = if (presenceMask[PresenceIndices.key]) this.key.hashCode() else 0
            result = 31 * result + if (presenceMask[PresenceIndices.value]) this.value.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapInt64Int64EntryInternal
            if (presenceMask != other.presenceMask) return false
            if (presenceMask[PresenceIndices.key] && this.key != other.key) return false
            return !presenceMask[PresenceIndices.value] || this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto2.MapInt64Int64Entry(")
            if (presenceMask[PresenceIndices.key]) {
                builder.appendLine("${nextIndentString}key=${this.key},")
            } else {
                builder.appendLine("${nextIndentString}key=<unset>,")
            }

            if (presenceMask[PresenceIndices.value]) {
                builder.appendLine("${nextIndentString}value=${this.value},")
            } else {
                builder.appendLine("${nextIndentString}value=<unset>,")
            }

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
    class MapUint32Uint32EntryInternal: InternalMessage(fieldsWithPresence = 2) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val key: Int = 0
            const val value: Int = 1
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<UInt> = MsgFieldDelegate(PresenceIndices.key) { 0u }
        var key: UInt by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<UInt> = MsgFieldDelegate(PresenceIndices.value) { 0u }
        var value: UInt by __valueDelegate

        override fun hashCode(): Int {
            var result = if (presenceMask[PresenceIndices.key]) this.key.hashCode() else 0
            result = 31 * result + if (presenceMask[PresenceIndices.value]) this.value.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapUint32Uint32EntryInternal
            if (presenceMask != other.presenceMask) return false
            if (presenceMask[PresenceIndices.key] && this.key != other.key) return false
            return !presenceMask[PresenceIndices.value] || this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto2.MapUint32Uint32Entry(")
            if (presenceMask[PresenceIndices.key]) {
                builder.appendLine("${nextIndentString}key=${this.key},")
            } else {
                builder.appendLine("${nextIndentString}key=<unset>,")
            }

            if (presenceMask[PresenceIndices.value]) {
                builder.appendLine("${nextIndentString}value=${this.value},")
            } else {
                builder.appendLine("${nextIndentString}value=<unset>,")
            }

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
    class MapUint64Uint64EntryInternal: InternalMessage(fieldsWithPresence = 2) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val key: Int = 0
            const val value: Int = 1
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<ULong> = MsgFieldDelegate(PresenceIndices.key) { 0uL }
        var key: ULong by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<ULong> = MsgFieldDelegate(PresenceIndices.value) { 0uL }
        var value: ULong by __valueDelegate

        override fun hashCode(): Int {
            var result = if (presenceMask[PresenceIndices.key]) this.key.hashCode() else 0
            result = 31 * result + if (presenceMask[PresenceIndices.value]) this.value.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapUint64Uint64EntryInternal
            if (presenceMask != other.presenceMask) return false
            if (presenceMask[PresenceIndices.key] && this.key != other.key) return false
            return !presenceMask[PresenceIndices.value] || this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto2.MapUint64Uint64Entry(")
            if (presenceMask[PresenceIndices.key]) {
                builder.appendLine("${nextIndentString}key=${this.key},")
            } else {
                builder.appendLine("${nextIndentString}key=<unset>,")
            }

            if (presenceMask[PresenceIndices.value]) {
                builder.appendLine("${nextIndentString}value=${this.value},")
            } else {
                builder.appendLine("${nextIndentString}value=<unset>,")
            }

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
    class MapSint32Sint32EntryInternal: InternalMessage(fieldsWithPresence = 2) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val key: Int = 0
            const val value: Int = 1
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.key) { 0 }
        var key: Int by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.value) { 0 }
        var value: Int by __valueDelegate

        override fun hashCode(): Int {
            var result = if (presenceMask[PresenceIndices.key]) this.key.hashCode() else 0
            result = 31 * result + if (presenceMask[PresenceIndices.value]) this.value.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapSint32Sint32EntryInternal
            if (presenceMask != other.presenceMask) return false
            if (presenceMask[PresenceIndices.key] && this.key != other.key) return false
            return !presenceMask[PresenceIndices.value] || this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto2.MapSint32Sint32Entry(")
            if (presenceMask[PresenceIndices.key]) {
                builder.appendLine("${nextIndentString}key=${this.key},")
            } else {
                builder.appendLine("${nextIndentString}key=<unset>,")
            }

            if (presenceMask[PresenceIndices.value]) {
                builder.appendLine("${nextIndentString}value=${this.value},")
            } else {
                builder.appendLine("${nextIndentString}value=<unset>,")
            }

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
    class MapSint64Sint64EntryInternal: InternalMessage(fieldsWithPresence = 2) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val key: Int = 0
            const val value: Int = 1
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<Long> = MsgFieldDelegate(PresenceIndices.key) { 0L }
        var key: Long by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<Long> = MsgFieldDelegate(PresenceIndices.value) { 0L }
        var value: Long by __valueDelegate

        override fun hashCode(): Int {
            var result = if (presenceMask[PresenceIndices.key]) this.key.hashCode() else 0
            result = 31 * result + if (presenceMask[PresenceIndices.value]) this.value.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapSint64Sint64EntryInternal
            if (presenceMask != other.presenceMask) return false
            if (presenceMask[PresenceIndices.key] && this.key != other.key) return false
            return !presenceMask[PresenceIndices.value] || this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto2.MapSint64Sint64Entry(")
            if (presenceMask[PresenceIndices.key]) {
                builder.appendLine("${nextIndentString}key=${this.key},")
            } else {
                builder.appendLine("${nextIndentString}key=<unset>,")
            }

            if (presenceMask[PresenceIndices.value]) {
                builder.appendLine("${nextIndentString}value=${this.value},")
            } else {
                builder.appendLine("${nextIndentString}value=<unset>,")
            }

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
    class MapFixed32Fixed32EntryInternal: InternalMessage(fieldsWithPresence = 2) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val key: Int = 0
            const val value: Int = 1
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<UInt> = MsgFieldDelegate(PresenceIndices.key) { 0u }
        var key: UInt by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<UInt> = MsgFieldDelegate(PresenceIndices.value) { 0u }
        var value: UInt by __valueDelegate

        override fun hashCode(): Int {
            var result = if (presenceMask[PresenceIndices.key]) this.key.hashCode() else 0
            result = 31 * result + if (presenceMask[PresenceIndices.value]) this.value.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapFixed32Fixed32EntryInternal
            if (presenceMask != other.presenceMask) return false
            if (presenceMask[PresenceIndices.key] && this.key != other.key) return false
            return !presenceMask[PresenceIndices.value] || this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto2.MapFixed32Fixed32Entry(")
            if (presenceMask[PresenceIndices.key]) {
                builder.appendLine("${nextIndentString}key=${this.key},")
            } else {
                builder.appendLine("${nextIndentString}key=<unset>,")
            }

            if (presenceMask[PresenceIndices.value]) {
                builder.appendLine("${nextIndentString}value=${this.value},")
            } else {
                builder.appendLine("${nextIndentString}value=<unset>,")
            }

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
    class MapFixed64Fixed64EntryInternal: InternalMessage(fieldsWithPresence = 2) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val key: Int = 0
            const val value: Int = 1
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<ULong> = MsgFieldDelegate(PresenceIndices.key) { 0uL }
        var key: ULong by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<ULong> = MsgFieldDelegate(PresenceIndices.value) { 0uL }
        var value: ULong by __valueDelegate

        override fun hashCode(): Int {
            var result = if (presenceMask[PresenceIndices.key]) this.key.hashCode() else 0
            result = 31 * result + if (presenceMask[PresenceIndices.value]) this.value.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapFixed64Fixed64EntryInternal
            if (presenceMask != other.presenceMask) return false
            if (presenceMask[PresenceIndices.key] && this.key != other.key) return false
            return !presenceMask[PresenceIndices.value] || this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto2.MapFixed64Fixed64Entry(")
            if (presenceMask[PresenceIndices.key]) {
                builder.appendLine("${nextIndentString}key=${this.key},")
            } else {
                builder.appendLine("${nextIndentString}key=<unset>,")
            }

            if (presenceMask[PresenceIndices.value]) {
                builder.appendLine("${nextIndentString}value=${this.value},")
            } else {
                builder.appendLine("${nextIndentString}value=<unset>,")
            }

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
    class MapSfixed32Sfixed32EntryInternal: InternalMessage(fieldsWithPresence = 2) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val key: Int = 0
            const val value: Int = 1
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.key) { 0 }
        var key: Int by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.value) { 0 }
        var value: Int by __valueDelegate

        override fun hashCode(): Int {
            var result = if (presenceMask[PresenceIndices.key]) this.key.hashCode() else 0
            result = 31 * result + if (presenceMask[PresenceIndices.value]) this.value.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapSfixed32Sfixed32EntryInternal
            if (presenceMask != other.presenceMask) return false
            if (presenceMask[PresenceIndices.key] && this.key != other.key) return false
            return !presenceMask[PresenceIndices.value] || this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto2.MapSfixed32Sfixed32Entry(")
            if (presenceMask[PresenceIndices.key]) {
                builder.appendLine("${nextIndentString}key=${this.key},")
            } else {
                builder.appendLine("${nextIndentString}key=<unset>,")
            }

            if (presenceMask[PresenceIndices.value]) {
                builder.appendLine("${nextIndentString}value=${this.value},")
            } else {
                builder.appendLine("${nextIndentString}value=<unset>,")
            }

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
    class MapSfixed64Sfixed64EntryInternal: InternalMessage(fieldsWithPresence = 2) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val key: Int = 0
            const val value: Int = 1
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<Long> = MsgFieldDelegate(PresenceIndices.key) { 0L }
        var key: Long by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<Long> = MsgFieldDelegate(PresenceIndices.value) { 0L }
        var value: Long by __valueDelegate

        override fun hashCode(): Int {
            var result = if (presenceMask[PresenceIndices.key]) this.key.hashCode() else 0
            result = 31 * result + if (presenceMask[PresenceIndices.value]) this.value.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapSfixed64Sfixed64EntryInternal
            if (presenceMask != other.presenceMask) return false
            if (presenceMask[PresenceIndices.key] && this.key != other.key) return false
            return !presenceMask[PresenceIndices.value] || this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto2.MapSfixed64Sfixed64Entry(")
            if (presenceMask[PresenceIndices.key]) {
                builder.appendLine("${nextIndentString}key=${this.key},")
            } else {
                builder.appendLine("${nextIndentString}key=<unset>,")
            }

            if (presenceMask[PresenceIndices.value]) {
                builder.appendLine("${nextIndentString}value=${this.value},")
            } else {
                builder.appendLine("${nextIndentString}value=<unset>,")
            }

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
    class MapInt32BoolEntryInternal: InternalMessage(fieldsWithPresence = 2) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val key: Int = 0
            const val value: Int = 1
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.key) { 0 }
        var key: Int by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<Boolean> = MsgFieldDelegate(PresenceIndices.value) { false }
        var value: Boolean by __valueDelegate

        override fun hashCode(): Int {
            var result = if (presenceMask[PresenceIndices.key]) this.key.hashCode() else 0
            result = 31 * result + if (presenceMask[PresenceIndices.value]) this.value.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapInt32BoolEntryInternal
            if (presenceMask != other.presenceMask) return false
            if (presenceMask[PresenceIndices.key] && this.key != other.key) return false
            return !presenceMask[PresenceIndices.value] || this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto2.MapInt32BoolEntry(")
            if (presenceMask[PresenceIndices.key]) {
                builder.appendLine("${nextIndentString}key=${this.key},")
            } else {
                builder.appendLine("${nextIndentString}key=<unset>,")
            }

            if (presenceMask[PresenceIndices.value]) {
                builder.appendLine("${nextIndentString}value=${this.value},")
            } else {
                builder.appendLine("${nextIndentString}value=<unset>,")
            }

            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): MapInt32BoolEntryInternal {
            return this
        }

        @InternalRpcApi
        companion object
    }

    @InternalRpcApi
    class MapInt32FloatEntryInternal: InternalMessage(fieldsWithPresence = 2) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val key: Int = 0
            const val value: Int = 1
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.key) { 0 }
        var key: Int by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<Float> = MsgFieldDelegate(PresenceIndices.value) { 0.0f }
        var value: Float by __valueDelegate

        override fun hashCode(): Int {
            var result = if (presenceMask[PresenceIndices.key]) this.key.hashCode() else 0
            result = 31 * result + if (presenceMask[PresenceIndices.value]) this.value.toBits().hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapInt32FloatEntryInternal
            if (presenceMask != other.presenceMask) return false
            if (presenceMask[PresenceIndices.key] && this.key != other.key) return false
            return !presenceMask[PresenceIndices.value] || this.value.toBits() == other.value.toBits()
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto2.MapInt32FloatEntry(")
            if (presenceMask[PresenceIndices.key]) {
                builder.appendLine("${nextIndentString}key=${this.key},")
            } else {
                builder.appendLine("${nextIndentString}key=<unset>,")
            }

            if (presenceMask[PresenceIndices.value]) {
                builder.appendLine("${nextIndentString}value=${this.value},")
            } else {
                builder.appendLine("${nextIndentString}value=<unset>,")
            }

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
    class MapInt32DoubleEntryInternal: InternalMessage(fieldsWithPresence = 2) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val key: Int = 0
            const val value: Int = 1
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.key) { 0 }
        var key: Int by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<Double> = MsgFieldDelegate(PresenceIndices.value) { 0.0 }
        var value: Double by __valueDelegate

        override fun hashCode(): Int {
            var result = if (presenceMask[PresenceIndices.key]) this.key.hashCode() else 0
            result = 31 * result + if (presenceMask[PresenceIndices.value]) this.value.toBits().hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapInt32DoubleEntryInternal
            if (presenceMask != other.presenceMask) return false
            if (presenceMask[PresenceIndices.key] && this.key != other.key) return false
            return !presenceMask[PresenceIndices.value] || this.value.toBits() == other.value.toBits()
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto2.MapInt32DoubleEntry(")
            if (presenceMask[PresenceIndices.key]) {
                builder.appendLine("${nextIndentString}key=${this.key},")
            } else {
                builder.appendLine("${nextIndentString}key=<unset>,")
            }

            if (presenceMask[PresenceIndices.value]) {
                builder.appendLine("${nextIndentString}value=${this.value},")
            } else {
                builder.appendLine("${nextIndentString}value=<unset>,")
            }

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
    class MapInt32NestedMessageEntryInternal: InternalMessage(fieldsWithPresence = 2) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val key: Int = 0
            const val value: Int = 1
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.key) { 0 }
        var key: Int by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<TestAllTypesProto2.NestedMessage> = MsgFieldDelegate(PresenceIndices.value) { NestedMessageInternal.DEFAULT }
        var value: TestAllTypesProto2.NestedMessage by __valueDelegate

        override fun hashCode(): Int {
            var result = if (presenceMask[PresenceIndices.key]) this.key.hashCode() else 0
            result = 31 * result + if (presenceMask[PresenceIndices.value]) this.value.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapInt32NestedMessageEntryInternal
            if (presenceMask != other.presenceMask) return false
            if (presenceMask[PresenceIndices.key] && this.key != other.key) return false
            return !presenceMask[PresenceIndices.value] || this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto2.MapInt32NestedMessageEntry(")
            if (presenceMask[PresenceIndices.key]) {
                builder.appendLine("${nextIndentString}key=${this.key},")
            } else {
                builder.appendLine("${nextIndentString}key=<unset>,")
            }

            if (presenceMask[PresenceIndices.value]) {
                builder.appendLine("${nextIndentString}value=${this.value.asInternal().asString(indent = indent + 4)},")
            } else {
                builder.appendLine("${nextIndentString}value=<unset>,")
            }

            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): MapInt32NestedMessageEntryInternal {
            return this
        }

        @InternalRpcApi
        companion object
    }

    @InternalRpcApi
    class MapBoolBoolEntryInternal: InternalMessage(fieldsWithPresence = 2) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val key: Int = 0
            const val value: Int = 1
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<Boolean> = MsgFieldDelegate(PresenceIndices.key) { false }
        var key: Boolean by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<Boolean> = MsgFieldDelegate(PresenceIndices.value) { false }
        var value: Boolean by __valueDelegate

        override fun hashCode(): Int {
            var result = if (presenceMask[PresenceIndices.key]) this.key.hashCode() else 0
            result = 31 * result + if (presenceMask[PresenceIndices.value]) this.value.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapBoolBoolEntryInternal
            if (presenceMask != other.presenceMask) return false
            if (presenceMask[PresenceIndices.key] && this.key != other.key) return false
            return !presenceMask[PresenceIndices.value] || this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto2.MapBoolBoolEntry(")
            if (presenceMask[PresenceIndices.key]) {
                builder.appendLine("${nextIndentString}key=${this.key},")
            } else {
                builder.appendLine("${nextIndentString}key=<unset>,")
            }

            if (presenceMask[PresenceIndices.value]) {
                builder.appendLine("${nextIndentString}value=${this.value},")
            } else {
                builder.appendLine("${nextIndentString}value=<unset>,")
            }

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
    class MapStringStringEntryInternal: InternalMessage(fieldsWithPresence = 2) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val key: Int = 0
            const val value: Int = 1
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<String> = MsgFieldDelegate(PresenceIndices.key) { "" }
        var key: String by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<String> = MsgFieldDelegate(PresenceIndices.value) { "" }
        var value: String by __valueDelegate

        override fun hashCode(): Int {
            var result = if (presenceMask[PresenceIndices.key]) this.key.hashCode() else 0
            result = 31 * result + if (presenceMask[PresenceIndices.value]) this.value.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapStringStringEntryInternal
            if (presenceMask != other.presenceMask) return false
            if (presenceMask[PresenceIndices.key] && this.key != other.key) return false
            return !presenceMask[PresenceIndices.value] || this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto2.MapStringStringEntry(")
            if (presenceMask[PresenceIndices.key]) {
                builder.appendLine("${nextIndentString}key=${this.key},")
            } else {
                builder.appendLine("${nextIndentString}key=<unset>,")
            }

            if (presenceMask[PresenceIndices.value]) {
                builder.appendLine("${nextIndentString}value=${this.value},")
            } else {
                builder.appendLine("${nextIndentString}value=<unset>,")
            }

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
    class MapStringBytesEntryInternal: InternalMessage(fieldsWithPresence = 2) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val key: Int = 0
            const val value: Int = 1
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<String> = MsgFieldDelegate(PresenceIndices.key) { "" }
        var key: String by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<ByteString> = MsgFieldDelegate(PresenceIndices.value) { ByteString() }
        var value: ByteString by __valueDelegate

        override fun hashCode(): Int {
            var result = if (presenceMask[PresenceIndices.key]) this.key.hashCode() else 0
            result = 31 * result + if (presenceMask[PresenceIndices.value]) this.value.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapStringBytesEntryInternal
            if (presenceMask != other.presenceMask) return false
            if (presenceMask[PresenceIndices.key] && this.key != other.key) return false
            return !presenceMask[PresenceIndices.value] || this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto2.MapStringBytesEntry(")
            if (presenceMask[PresenceIndices.key]) {
                builder.appendLine("${nextIndentString}key=${this.key},")
            } else {
                builder.appendLine("${nextIndentString}key=<unset>,")
            }

            if (presenceMask[PresenceIndices.value]) {
                builder.appendLine("${nextIndentString}value=${this.value.protoToString()},")
            } else {
                builder.appendLine("${nextIndentString}value=<unset>,")
            }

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
    class MapStringNestedMessageEntryInternal: InternalMessage(fieldsWithPresence = 2) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val key: Int = 0
            const val value: Int = 1
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<String> = MsgFieldDelegate(PresenceIndices.key) { "" }
        var key: String by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<TestAllTypesProto2.NestedMessage> = MsgFieldDelegate(PresenceIndices.value) { NestedMessageInternal.DEFAULT }
        var value: TestAllTypesProto2.NestedMessage by __valueDelegate

        override fun hashCode(): Int {
            var result = if (presenceMask[PresenceIndices.key]) this.key.hashCode() else 0
            result = 31 * result + if (presenceMask[PresenceIndices.value]) this.value.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapStringNestedMessageEntryInternal
            if (presenceMask != other.presenceMask) return false
            if (presenceMask[PresenceIndices.key] && this.key != other.key) return false
            return !presenceMask[PresenceIndices.value] || this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto2.MapStringNestedMessageEntry(")
            if (presenceMask[PresenceIndices.key]) {
                builder.appendLine("${nextIndentString}key=${this.key},")
            } else {
                builder.appendLine("${nextIndentString}key=<unset>,")
            }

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
    class MapStringForeignMessageEntryInternal: InternalMessage(fieldsWithPresence = 2) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val key: Int = 0
            const val value: Int = 1
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<String> = MsgFieldDelegate(PresenceIndices.key) { "" }
        var key: String by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<ForeignMessageProto2> = MsgFieldDelegate(PresenceIndices.value) { ForeignMessageProto2Internal.DEFAULT }
        var value: ForeignMessageProto2 by __valueDelegate

        override fun hashCode(): Int {
            var result = if (presenceMask[PresenceIndices.key]) this.key.hashCode() else 0
            result = 31 * result + if (presenceMask[PresenceIndices.value]) this.value.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapStringForeignMessageEntryInternal
            if (presenceMask != other.presenceMask) return false
            if (presenceMask[PresenceIndices.key] && this.key != other.key) return false
            return !presenceMask[PresenceIndices.value] || this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto2.MapStringForeignMessageEntry(")
            if (presenceMask[PresenceIndices.key]) {
                builder.appendLine("${nextIndentString}key=${this.key},")
            } else {
                builder.appendLine("${nextIndentString}key=<unset>,")
            }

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
    class MapStringNestedEnumEntryInternal: InternalMessage(fieldsWithPresence = 2) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val key: Int = 0
            const val value: Int = 1
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<String> = MsgFieldDelegate(PresenceIndices.key) { "" }
        var key: String by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<TestAllTypesProto2.NestedEnum> = MsgFieldDelegate(PresenceIndices.value) { TestAllTypesProto2.NestedEnum.FOO }
        var value: TestAllTypesProto2.NestedEnum by __valueDelegate

        override fun hashCode(): Int {
            var result = if (presenceMask[PresenceIndices.key]) this.key.hashCode() else 0
            result = 31 * result + if (presenceMask[PresenceIndices.value]) this.value.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapStringNestedEnumEntryInternal
            if (presenceMask != other.presenceMask) return false
            if (presenceMask[PresenceIndices.key] && this.key != other.key) return false
            return !presenceMask[PresenceIndices.value] || this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto2.MapStringNestedEnumEntry(")
            if (presenceMask[PresenceIndices.key]) {
                builder.appendLine("${nextIndentString}key=${this.key},")
            } else {
                builder.appendLine("${nextIndentString}key=<unset>,")
            }

            if (presenceMask[PresenceIndices.value]) {
                builder.appendLine("${nextIndentString}value=${this.value},")
            } else {
                builder.appendLine("${nextIndentString}value=<unset>,")
            }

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
    class MapStringForeignEnumEntryInternal: InternalMessage(fieldsWithPresence = 2) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val key: Int = 0
            const val value: Int = 1
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __keyDelegate: MsgFieldDelegate<String> = MsgFieldDelegate(PresenceIndices.key) { "" }
        var key: String by __keyDelegate
        internal val __valueDelegate: MsgFieldDelegate<ForeignEnumProto2> = MsgFieldDelegate(PresenceIndices.value) { ForeignEnumProto2.FOREIGN_FOO }
        var value: ForeignEnumProto2 by __valueDelegate

        override fun hashCode(): Int {
            var result = if (presenceMask[PresenceIndices.key]) this.key.hashCode() else 0
            result = 31 * result + if (presenceMask[PresenceIndices.value]) this.value.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapStringForeignEnumEntryInternal
            if (presenceMask != other.presenceMask) return false
            if (presenceMask[PresenceIndices.key] && this.key != other.key) return false
            return !presenceMask[PresenceIndices.value] || this.value == other.value
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto2.MapStringForeignEnumEntry(")
            if (presenceMask[PresenceIndices.key]) {
                builder.appendLine("${nextIndentString}key=${this.key},")
            } else {
                builder.appendLine("${nextIndentString}key=<unset>,")
            }

            if (presenceMask[PresenceIndices.value]) {
                builder.appendLine("${nextIndentString}value=${this.value},")
            } else {
                builder.appendLine("${nextIndentString}value=<unset>,")
            }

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
    class DataInternal: TestAllTypesProto2.Data.Builder, InternalMessage(fieldsWithPresence = 2) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val groupInt32: Int = 0
            const val groupUint32: Int = 1
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __groupInt32Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.groupInt32) { 0 }
        override var groupInt32: Int by __groupInt32Delegate
        override fun clearGroupInt32() {
            __groupInt32Delegate.clearField(this)
        }

        internal val __groupUint32Delegate: MsgFieldDelegate<UInt> = MsgFieldDelegate(PresenceIndices.groupUint32) { 0u }
        override var groupUint32: UInt by __groupUint32Delegate

        override fun clearGroupUint32() {
            __groupUint32Delegate.clearField(this)
        }

        private val _owner: DataInternal = this

        @InternalRpcApi
        val _presence: TestAllTypesProto2Presence.Data = object : TestAllTypesProto2Presence.Data, InternalPresenceObject {
            override val _message: DataInternal get() = _owner

            override val hasGroupInt32: Boolean get() = presenceMask[PresenceIndices.groupInt32]

            override val hasGroupUint32: Boolean get() = presenceMask[PresenceIndices.groupUint32]
        }

        override fun hashCode(): Int {
            var result = if (presenceMask[PresenceIndices.groupInt32]) this.groupInt32.hashCode() else 0
            result = 31 * result + if (presenceMask[PresenceIndices.groupUint32]) this.groupUint32.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as DataInternal
            if (presenceMask != other.presenceMask) return false
            if (presenceMask[PresenceIndices.groupInt32] && this.groupInt32 != other.groupInt32) return false
            return !presenceMask[PresenceIndices.groupUint32] || this.groupUint32 == other.groupUint32
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto2.Data(")
            if (presenceMask[PresenceIndices.groupInt32]) {
                builder.appendLine("${nextIndentString}groupInt32=${this.groupInt32},")
            } else {
                builder.appendLine("${nextIndentString}groupInt32=<unset>,")
            }

            if (presenceMask[PresenceIndices.groupUint32]) {
                builder.appendLine("${nextIndentString}groupUint32=${this.groupUint32},")
            } else {
                builder.appendLine("${nextIndentString}groupUint32=<unset>,")
            }

            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): DataInternal {
            return copyInternal { }
        }

        @InternalRpcApi
        fun copyInternal(body: DataInternal.() -> Unit): DataInternal {
            val copy = DataInternal()
            if (presenceMask[PresenceIndices.groupInt32]) {
                copy.groupInt32 = this.groupInt32
            }

            if (presenceMask[PresenceIndices.groupUint32]) {
                copy.groupUint32 = this.groupUint32
            }

            copy.apply(body)
            this._unknownFields.copyTo(copy._unknownFields)
            return copy
        }

        @InternalRpcApi
        object CODEC: ProtoMessageCodec<TestAllTypesProto2.Data, DataInternal>() {
            override fun asInternal(value: TestAllTypesProto2.Data): DataInternal {
                return value.asInternal()
            }

            override fun newInternal(): DataInternal {
                return DataInternal()
            }

            override fun encodeWith(
                message: DataInternal,
                encoder: WireEncoder,
                config: ProtoConfig?,
            ) {
                message.encodeWith(encoder, config)
            }

            override fun decodeWith(
                message: DataInternal,
                decoder: WireDecoder,
                config: ProtoConfig?,
            ) {
                DataInternal.decodeWith(message, decoder, config, null)
            }
        }

        @InternalRpcApi
        object MARSHALLER: ProtoGrpcMarshaller<TestAllTypesProto2.Data>(CODEC)

        @InternalRpcApi
        object DESCRIPTOR: ProtoDescriptor<TestAllTypesProto2.Data> {
            override val fullName: String = "protobuf_test_messages.editions.proto2.TestAllTypesProto2.Data"

            override val codec: ProtoMessageCodec<TestAllTypesProto2.Data, *> get() = CODEC
        }

        @InternalRpcApi
        companion object {
            val DEFAULT: TestAllTypesProto2.Data by lazy { DataInternal() }
        }
    }

    @InternalRpcApi
    class MultiWordGroupFieldInternal: TestAllTypesProto2.MultiWordGroupField.Builder, InternalMessage(fieldsWithPresence = 2) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val groupInt32: Int = 0
            const val groupUint32: Int = 1
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __groupInt32Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.groupInt32) { 0 }
        override var groupInt32: Int by __groupInt32Delegate
        override fun clearGroupInt32() {
            __groupInt32Delegate.clearField(this)
        }

        internal val __groupUint32Delegate: MsgFieldDelegate<UInt> = MsgFieldDelegate(PresenceIndices.groupUint32) { 0u }
        override var groupUint32: UInt by __groupUint32Delegate

        override fun clearGroupUint32() {
            __groupUint32Delegate.clearField(this)
        }

        private val _owner: MultiWordGroupFieldInternal = this

        @InternalRpcApi
        val _presence: TestAllTypesProto2Presence.MultiWordGroupField = object : TestAllTypesProto2Presence.MultiWordGroupField, InternalPresenceObject {
            override val _message: MultiWordGroupFieldInternal get() = _owner

            override val hasGroupInt32: Boolean get() = presenceMask[PresenceIndices.groupInt32]

            override val hasGroupUint32: Boolean get() = presenceMask[PresenceIndices.groupUint32]
        }

        override fun hashCode(): Int {
            var result = if (presenceMask[PresenceIndices.groupInt32]) this.groupInt32.hashCode() else 0
            result = 31 * result + if (presenceMask[PresenceIndices.groupUint32]) this.groupUint32.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MultiWordGroupFieldInternal
            if (presenceMask != other.presenceMask) return false
            if (presenceMask[PresenceIndices.groupInt32] && this.groupInt32 != other.groupInt32) return false
            return !presenceMask[PresenceIndices.groupUint32] || this.groupUint32 == other.groupUint32
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto2.MultiWordGroupField(")
            if (presenceMask[PresenceIndices.groupInt32]) {
                builder.appendLine("${nextIndentString}groupInt32=${this.groupInt32},")
            } else {
                builder.appendLine("${nextIndentString}groupInt32=<unset>,")
            }

            if (presenceMask[PresenceIndices.groupUint32]) {
                builder.appendLine("${nextIndentString}groupUint32=${this.groupUint32},")
            } else {
                builder.appendLine("${nextIndentString}groupUint32=<unset>,")
            }

            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): MultiWordGroupFieldInternal {
            return copyInternal { }
        }

        @InternalRpcApi
        fun copyInternal(
            body: MultiWordGroupFieldInternal.() -> Unit,
        ): MultiWordGroupFieldInternal {
            val copy = MultiWordGroupFieldInternal()
            if (presenceMask[PresenceIndices.groupInt32]) {
                copy.groupInt32 = this.groupInt32
            }

            if (presenceMask[PresenceIndices.groupUint32]) {
                copy.groupUint32 = this.groupUint32
            }

            copy.apply(body)
            this._unknownFields.copyTo(copy._unknownFields)
            return copy
        }

        @InternalRpcApi
        object CODEC: ProtoMessageCodec<TestAllTypesProto2.MultiWordGroupField, MultiWordGroupFieldInternal>() {
            override fun asInternal(
                value: TestAllTypesProto2.MultiWordGroupField,
            ): MultiWordGroupFieldInternal {
                return value.asInternal()
            }

            override fun newInternal(): MultiWordGroupFieldInternal {
                return MultiWordGroupFieldInternal()
            }

            override fun encodeWith(
                message: MultiWordGroupFieldInternal,
                encoder: WireEncoder,
                config: ProtoConfig?,
            ) {
                message.encodeWith(encoder, config)
            }

            override fun decodeWith(
                message: MultiWordGroupFieldInternal,
                decoder: WireDecoder,
                config: ProtoConfig?,
            ) {
                MultiWordGroupFieldInternal.decodeWith(message, decoder, config, null)
            }
        }

        @InternalRpcApi
        object MARSHALLER: ProtoGrpcMarshaller<TestAllTypesProto2.MultiWordGroupField>(CODEC)

        @InternalRpcApi
        object DESCRIPTOR: ProtoDescriptor<TestAllTypesProto2.MultiWordGroupField> {
            override val fullName: String = "protobuf_test_messages.editions.proto2.TestAllTypesProto2.MultiWordGroupField"

            override val codec: ProtoMessageCodec<TestAllTypesProto2.MultiWordGroupField, *> get() = CODEC
        }

        @InternalRpcApi
        companion object {
            val DEFAULT: TestAllTypesProto2.MultiWordGroupField by lazy { MultiWordGroupFieldInternal() }
        }
    }

    @InternalRpcApi
    class MessageSetCorrectInternal: TestAllTypesProto2.MessageSetCorrect.Builder, InternalMessage(fieldsWithPresence = 0) {
        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        private val _owner: MessageSetCorrectInternal = this

        @InternalRpcApi
        val _presence: TestAllTypesProto2Presence.MessageSetCorrect = object : TestAllTypesProto2Presence.MessageSetCorrect, InternalPresenceObject {
            override val _message: MessageSetCorrectInternal get() = _owner
        }

        override fun hashCode(): Int {
            var result = this::class.hashCode()
            result = 31 * result + extensionsHashCode()
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MessageSetCorrectInternal
            return extensionsEqual(other)
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto2.MessageSetCorrect(")
            builder.appendExtensions(nextIndentString)
            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): MessageSetCorrectInternal {
            return copyInternal { }
        }

        @InternalRpcApi
        fun copyInternal(body: MessageSetCorrectInternal.() -> Unit): MessageSetCorrectInternal {
            val copy = MessageSetCorrectInternal()
            copy.copyExtensionsFrom(this)
            copy.apply(body)
            this._unknownFields.copyTo(copy._unknownFields)
            return copy
        }

        @InternalRpcApi
        object CODEC: ProtoMessageCodec<TestAllTypesProto2.MessageSetCorrect, MessageSetCorrectInternal>() {
            override fun asInternal(
                value: TestAllTypesProto2.MessageSetCorrect,
            ): MessageSetCorrectInternal {
                return value.asInternal()
            }

            override fun newInternal(): MessageSetCorrectInternal {
                return MessageSetCorrectInternal()
            }

            override fun encodeWith(
                message: MessageSetCorrectInternal,
                encoder: WireEncoder,
                config: ProtoConfig?,
            ) {
                message.encodeWith(encoder, config)
            }

            override fun decodeWith(
                message: MessageSetCorrectInternal,
                decoder: WireDecoder,
                config: ProtoConfig?,
            ) {
                MessageSetCorrectInternal.decodeWith(message, decoder, config)
            }
        }

        @InternalRpcApi
        object MARSHALLER: ProtoGrpcMarshaller<TestAllTypesProto2.MessageSetCorrect>(CODEC)

        @InternalRpcApi
        object DESCRIPTOR: ProtoDescriptor<TestAllTypesProto2.MessageSetCorrect> {
            override val fullName: String = "protobuf_test_messages.editions.proto2.TestAllTypesProto2.MessageSetCorrect"

            override val codec: ProtoMessageCodec<TestAllTypesProto2.MessageSetCorrect, *> get() = CODEC
        }

        @InternalRpcApi
        companion object {
            val DEFAULT: TestAllTypesProto2.MessageSetCorrect by lazy { MessageSetCorrectInternal() }
        }
    }

    @InternalRpcApi
    class MessageSetCorrectExtension1Internal: TestAllTypesProto2.MessageSetCorrectExtension1.Builder, InternalMessage(fieldsWithPresence = 1) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val str: Int = 0
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __strDelegate: MsgFieldDelegate<String> = MsgFieldDelegate(PresenceIndices.str) { "" }
        override var str: String by __strDelegate

        override fun clearStr() {
            __strDelegate.clearField(this)
        }

        private val _owner: MessageSetCorrectExtension1Internal = this

        @InternalRpcApi
        val _presence: TestAllTypesProto2Presence.MessageSetCorrectExtension1 = object : TestAllTypesProto2Presence.MessageSetCorrectExtension1, InternalPresenceObject {
            override val _message: MessageSetCorrectExtension1Internal get() = _owner

            override val hasStr: Boolean get() = presenceMask[PresenceIndices.str]
        }

        override fun hashCode(): Int {
            var result = if (presenceMask[PresenceIndices.str]) this.str.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MessageSetCorrectExtension1Internal
            if (presenceMask != other.presenceMask) return false
            return !presenceMask[PresenceIndices.str] || this.str == other.str
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto2.MessageSetCorrectExtension1(")
            if (presenceMask[PresenceIndices.str]) {
                builder.appendLine("${nextIndentString}str=${this.str},")
            } else {
                builder.appendLine("${nextIndentString}str=<unset>,")
            }

            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): MessageSetCorrectExtension1Internal {
            return copyInternal { }
        }

        @InternalRpcApi
        fun copyInternal(
            body: MessageSetCorrectExtension1Internal.() -> Unit,
        ): MessageSetCorrectExtension1Internal {
            val copy = MessageSetCorrectExtension1Internal()
            if (presenceMask[PresenceIndices.str]) {
                copy.str = this.str
            }

            copy.apply(body)
            this._unknownFields.copyTo(copy._unknownFields)
            return copy
        }

        @InternalRpcApi
        object CODEC: ProtoMessageCodec<TestAllTypesProto2.MessageSetCorrectExtension1, MessageSetCorrectExtension1Internal>() {
            override fun asInternal(
                value: TestAllTypesProto2.MessageSetCorrectExtension1,
            ): MessageSetCorrectExtension1Internal {
                return value.asInternal()
            }

            override fun newInternal(): MessageSetCorrectExtension1Internal {
                return MessageSetCorrectExtension1Internal()
            }

            override fun encodeWith(
                message: MessageSetCorrectExtension1Internal,
                encoder: WireEncoder,
                config: ProtoConfig?,
            ) {
                message.encodeWith(encoder, config)
            }

            override fun decodeWith(
                message: MessageSetCorrectExtension1Internal,
                decoder: WireDecoder,
                config: ProtoConfig?,
            ) {
                MessageSetCorrectExtension1Internal.decodeWith(message, decoder, config)
            }
        }

        @InternalRpcApi
        object MARSHALLER: ProtoGrpcMarshaller<TestAllTypesProto2.MessageSetCorrectExtension1>(CODEC)

        @InternalRpcApi
        object DESCRIPTOR: ProtoDescriptor<TestAllTypesProto2.MessageSetCorrectExtension1> {
            override val fullName: String = "protobuf_test_messages.editions.proto2.TestAllTypesProto2.MessageSetCorrectExtension1"

            override val codec: ProtoMessageCodec<TestAllTypesProto2.MessageSetCorrectExtension1, *> get() = CODEC
        }

        @InternalRpcApi
        companion object {
            val DEFAULT: TestAllTypesProto2.MessageSetCorrectExtension1 by lazy { MessageSetCorrectExtension1Internal() }
        }
    }

    @InternalRpcApi
    class MessageSetCorrectExtension2Internal: TestAllTypesProto2.MessageSetCorrectExtension2.Builder, InternalMessage(fieldsWithPresence = 2) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val i: Int = 0
            const val subMsg: Int = 1
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __iDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.i) { 0 }
        override var i: Int by __iDelegate
        override fun clearI() {
            __iDelegate.clearField(this)
        }

        internal val __subMsgDelegate: MsgFieldDelegate<TestAllTypesProto2.MessageSetCorrect> = MsgFieldDelegate(PresenceIndices.subMsg) { MessageSetCorrectInternal.DEFAULT }
        override var subMsg: TestAllTypesProto2.MessageSetCorrect by __subMsgDelegate

        override fun clearSubMsg() {
            __subMsgDelegate.clearField(this)
        }

        private val _owner: MessageSetCorrectExtension2Internal = this

        @InternalRpcApi
        val _presence: TestAllTypesProto2Presence.MessageSetCorrectExtension2 = object : TestAllTypesProto2Presence.MessageSetCorrectExtension2, InternalPresenceObject {
            override val _message: MessageSetCorrectExtension2Internal get() = _owner

            override val hasI: Boolean get() = presenceMask[PresenceIndices.i]

            override val hasSubMsg: Boolean get() = presenceMask[PresenceIndices.subMsg]
        }

        override fun hashCode(): Int {
            var result = if (presenceMask[PresenceIndices.i]) this.i.hashCode() else 0
            result = 31 * result + if (presenceMask[PresenceIndices.subMsg]) this.subMsg.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MessageSetCorrectExtension2Internal
            if (presenceMask != other.presenceMask) return false
            if (presenceMask[PresenceIndices.i] && this.i != other.i) return false
            return !presenceMask[PresenceIndices.subMsg] || this.subMsg == other.subMsg
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto2.MessageSetCorrectExtension2(")
            if (presenceMask[PresenceIndices.i]) {
                builder.appendLine("${nextIndentString}i=${this.i},")
            } else {
                builder.appendLine("${nextIndentString}i=<unset>,")
            }

            if (presenceMask[PresenceIndices.subMsg]) {
                builder.appendLine("${nextIndentString}subMsg=${this.subMsg.asInternal().asString(indent = indent + 4)},")
            } else {
                builder.appendLine("${nextIndentString}subMsg=<unset>,")
            }

            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): MessageSetCorrectExtension2Internal {
            return copyInternal { }
        }

        @InternalRpcApi
        fun copyInternal(
            body: MessageSetCorrectExtension2Internal.() -> Unit,
        ): MessageSetCorrectExtension2Internal {
            val copy = MessageSetCorrectExtension2Internal()
            if (presenceMask[PresenceIndices.i]) {
                copy.i = this.i
            }

            if (presenceMask[PresenceIndices.subMsg]) {
                copy.subMsg = this.subMsg.copy()
            }

            copy.apply(body)
            this._unknownFields.copyTo(copy._unknownFields)
            return copy
        }

        @InternalRpcApi
        object CODEC: ProtoMessageCodec<TestAllTypesProto2.MessageSetCorrectExtension2, MessageSetCorrectExtension2Internal>() {
            override fun asInternal(
                value: TestAllTypesProto2.MessageSetCorrectExtension2,
            ): MessageSetCorrectExtension2Internal {
                return value.asInternal()
            }

            override fun newInternal(): MessageSetCorrectExtension2Internal {
                return MessageSetCorrectExtension2Internal()
            }

            override fun encodeWith(
                message: MessageSetCorrectExtension2Internal,
                encoder: WireEncoder,
                config: ProtoConfig?,
            ) {
                message.encodeWith(encoder, config)
            }

            override fun decodeWith(
                message: MessageSetCorrectExtension2Internal,
                decoder: WireDecoder,
                config: ProtoConfig?,
            ) {
                MessageSetCorrectExtension2Internal.decodeWith(message, decoder, config)
            }
        }

        @InternalRpcApi
        object MARSHALLER: ProtoGrpcMarshaller<TestAllTypesProto2.MessageSetCorrectExtension2>(CODEC)

        @InternalRpcApi
        object DESCRIPTOR: ProtoDescriptor<TestAllTypesProto2.MessageSetCorrectExtension2> {
            override val fullName: String = "protobuf_test_messages.editions.proto2.TestAllTypesProto2.MessageSetCorrectExtension2"

            override val codec: ProtoMessageCodec<TestAllTypesProto2.MessageSetCorrectExtension2, *> get() = CODEC
        }

        @InternalRpcApi
        companion object {
            val DEFAULT: TestAllTypesProto2.MessageSetCorrectExtension2 by lazy { MessageSetCorrectExtension2Internal() }
        }
    }

    @InternalRpcApi
    @GeneratedProtoOneOfs(names = ["oneofField"])
    class ExtensionWithOneofInternal: TestAllTypesProto2.ExtensionWithOneof.Builder, InternalMessage(fieldsWithPresence = 2) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val a: Int = 0
            const val b: Int = 1
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        private var _oneofFieldNum: Int = 0

        @InternalRpcApi
        val _oneofFieldCase: TestAllTypesProto2ExtensionWithOneofOneofFieldCase get() = when {
            presenceMask[PresenceIndices.a] -> TestAllTypesProto2ExtensionWithOneofOneofFieldCase.A
            presenceMask[PresenceIndices.b] -> TestAllTypesProto2ExtensionWithOneofOneofFieldCase.B
            else -> TestAllTypesProto2ExtensionWithOneofOneofFieldCase.NOT_SET
        }

        override fun clearOneofField() {
            presenceMask.clearRange(PresenceIndices.a, PresenceIndices.b)
            _oneofFieldNum = 0
        }

        override var a: Int
            get() = if (presenceMask[PresenceIndices.a]) _oneofFieldNum else 0
            set(value) { presenceMask.setExclusive(PresenceIndices.a, PresenceIndices.a, PresenceIndices.b); _oneofFieldNum = value }

        override fun clearA() {
            if (presenceMask[PresenceIndices.a]) clearOneofField()
        }

        override var b: Int
            get() = if (presenceMask[PresenceIndices.b]) _oneofFieldNum else 0
            set(value) { presenceMask.setExclusive(PresenceIndices.b, PresenceIndices.a, PresenceIndices.b); _oneofFieldNum = value }

        override fun clearB() {
            if (presenceMask[PresenceIndices.b]) clearOneofField()
        }

        private val _owner: ExtensionWithOneofInternal = this

        @InternalRpcApi
        val _presence: TestAllTypesProto2Presence.ExtensionWithOneof = object : TestAllTypesProto2Presence.ExtensionWithOneof, InternalPresenceObject {
            override val _message: ExtensionWithOneofInternal get() = _owner

            override val hasA: Boolean get() = presenceMask[PresenceIndices.a]

            override val hasB: Boolean get() = presenceMask[PresenceIndices.b]
        }

        override fun hashCode(): Int {
            var result = when {
                presenceMask[PresenceIndices.a] -> 1 * 31 + this.a.hashCode()
                presenceMask[PresenceIndices.b] -> 2 * 31 + this.b.hashCode()
                else -> 0
            }

            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as ExtensionWithOneofInternal
            if (presenceMask != other.presenceMask) return false
            if (presenceMask[PresenceIndices.a] && this.a != other.a) return false
            return !presenceMask[PresenceIndices.b] || this.b == other.b
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllTypesProto2.ExtensionWithOneof(")
            if (presenceMask[PresenceIndices.a]) {
                builder.appendLine("${nextIndentString}a=${this.a},")
            }

            if (presenceMask[PresenceIndices.b]) {
                builder.appendLine("${nextIndentString}b=${this.b},")
            }

            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): ExtensionWithOneofInternal {
            return copyInternal { }
        }

        @InternalRpcApi
        fun copyInternal(body: ExtensionWithOneofInternal.() -> Unit): ExtensionWithOneofInternal {
            val copy = ExtensionWithOneofInternal()
            if (presenceMask[PresenceIndices.a]) {
                copy.a = this.a
            }

            if (presenceMask[PresenceIndices.b]) {
                copy.b = this.b
            }

            copy.apply(body)
            this._unknownFields.copyTo(copy._unknownFields)
            return copy
        }

        @InternalRpcApi
        object CODEC: ProtoMessageCodec<TestAllTypesProto2.ExtensionWithOneof, ExtensionWithOneofInternal>() {
            override fun asInternal(
                value: TestAllTypesProto2.ExtensionWithOneof,
            ): ExtensionWithOneofInternal {
                return value.asInternal()
            }

            override fun newInternal(): ExtensionWithOneofInternal {
                return ExtensionWithOneofInternal()
            }

            override fun encodeWith(
                message: ExtensionWithOneofInternal,
                encoder: WireEncoder,
                config: ProtoConfig?,
            ) {
                message.encodeWith(encoder, config)
            }

            override fun decodeWith(
                message: ExtensionWithOneofInternal,
                decoder: WireDecoder,
                config: ProtoConfig?,
            ) {
                ExtensionWithOneofInternal.decodeWith(message, decoder, config)
            }
        }

        @InternalRpcApi
        object MARSHALLER: ProtoGrpcMarshaller<TestAllTypesProto2.ExtensionWithOneof>(CODEC)

        @InternalRpcApi
        object DESCRIPTOR: ProtoDescriptor<TestAllTypesProto2.ExtensionWithOneof> {
            override val fullName: String = "protobuf_test_messages.editions.proto2.TestAllTypesProto2.ExtensionWithOneof"

            override val codec: ProtoMessageCodec<TestAllTypesProto2.ExtensionWithOneof, *> get() = CODEC
        }

        @InternalRpcApi
        companion object {
            val DEFAULT: TestAllTypesProto2.ExtensionWithOneof by lazy { ExtensionWithOneofInternal() }
        }
    }

    @InternalRpcApi
    object CODEC: ProtoMessageCodec<TestAllTypesProto2, TestAllTypesProto2Internal>() {
        override fun asInternal(value: TestAllTypesProto2): TestAllTypesProto2Internal {
            return value.asInternal()
        }

        override fun newInternal(): TestAllTypesProto2Internal {
            return TestAllTypesProto2Internal()
        }

        override fun encodeWith(
            message: TestAllTypesProto2Internal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        override fun decodeWith(
            message: TestAllTypesProto2Internal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            TestAllTypesProto2Internal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    object MARSHALLER: ProtoGrpcMarshaller<TestAllTypesProto2>(CODEC)

    @InternalRpcApi
    object DESCRIPTOR: ProtoDescriptor<TestAllTypesProto2> {
        override val fullName: String = "protobuf_test_messages.editions.proto2.TestAllTypesProto2"

        override val codec: ProtoMessageCodec<TestAllTypesProto2, *> get() = CODEC
    }

    @InternalRpcApi
    companion object {
        val DEFAULT: TestAllTypesProto2 by lazy { TestAllTypesProto2Internal() }
    }
}

@InternalRpcApi
class ForeignMessageProto2Internal: ForeignMessageProto2.Builder, InternalMessage(fieldsWithPresence = 1) {
    @InternalRpcApi
    internal object PresenceIndices {
        const val c: Int = 0
    }

    @InternalRpcApi
    override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    override val _unknownFields: Buffer = Buffer()

    internal val __cDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.c) { 0 }
    override var c: Int by __cDelegate

    override fun clearC() {
        __cDelegate.clearField(this)
    }

    private val _owner: ForeignMessageProto2Internal = this

    @InternalRpcApi
    val _presence: ForeignMessageProto2Presence = object : ForeignMessageProto2Presence, InternalPresenceObject {
        override val _message: ForeignMessageProto2Internal get() = _owner

        override val hasC: Boolean get() = presenceMask[PresenceIndices.c]
    }

    override fun hashCode(): Int {
        var result = if (presenceMask[PresenceIndices.c]) this.c.hashCode() else 0
        return result
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as ForeignMessageProto2Internal
        if (presenceMask != other.presenceMask) return false
        return !presenceMask[PresenceIndices.c] || this.c == other.c
    }

    override fun toString(): String {
        return asString()
    }

    fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val nextIndentString = " ".repeat(indent + 4)
        val builder = StringBuilder()
        builder.appendLine("ForeignMessageProto2(")
        if (presenceMask[PresenceIndices.c]) {
            builder.appendLine("${nextIndentString}c=${this.c},")
        } else {
            builder.appendLine("${nextIndentString}c=<unset>,")
        }

        builder.append("${indentString})")
        return builder.toString()
    }

    override fun copyInternal(): ForeignMessageProto2Internal {
        return copyInternal { }
    }

    @InternalRpcApi
    fun copyInternal(body: ForeignMessageProto2Internal.() -> Unit): ForeignMessageProto2Internal {
        val copy = ForeignMessageProto2Internal()
        if (presenceMask[PresenceIndices.c]) {
            copy.c = this.c
        }

        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    object CODEC: ProtoMessageCodec<ForeignMessageProto2, ForeignMessageProto2Internal>() {
        override fun asInternal(value: ForeignMessageProto2): ForeignMessageProto2Internal {
            return value.asInternal()
        }

        override fun newInternal(): ForeignMessageProto2Internal {
            return ForeignMessageProto2Internal()
        }

        override fun encodeWith(
            message: ForeignMessageProto2Internal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        override fun decodeWith(
            message: ForeignMessageProto2Internal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            ForeignMessageProto2Internal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    object MARSHALLER: ProtoGrpcMarshaller<ForeignMessageProto2>(CODEC)

    @InternalRpcApi
    object DESCRIPTOR: ProtoDescriptor<ForeignMessageProto2> {
        override val fullName: String = "protobuf_test_messages.editions.proto2.ForeignMessageProto2"

        override val codec: ProtoMessageCodec<ForeignMessageProto2, *> get() = CODEC
    }

    @InternalRpcApi
    companion object {
        val DEFAULT: ForeignMessageProto2 by lazy { ForeignMessageProto2Internal() }
    }
}

@InternalRpcApi
class GroupFieldInternal: GroupField.Builder, InternalMessage(fieldsWithPresence = 2) {
    @InternalRpcApi
    internal object PresenceIndices {
        const val groupInt32: Int = 0
        const val groupUint32: Int = 1
    }

    @InternalRpcApi
    override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    override val _unknownFields: Buffer = Buffer()

    internal val __groupInt32Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.groupInt32) { 0 }
    override var groupInt32: Int by __groupInt32Delegate
    override fun clearGroupInt32() {
        __groupInt32Delegate.clearField(this)
    }

    internal val __groupUint32Delegate: MsgFieldDelegate<UInt> = MsgFieldDelegate(PresenceIndices.groupUint32) { 0u }
    override var groupUint32: UInt by __groupUint32Delegate

    override fun clearGroupUint32() {
        __groupUint32Delegate.clearField(this)
    }

    private val _owner: GroupFieldInternal = this

    @InternalRpcApi
    val _presence: GroupFieldPresence = object : GroupFieldPresence, InternalPresenceObject {
        override val _message: GroupFieldInternal get() = _owner

        override val hasGroupInt32: Boolean get() = presenceMask[PresenceIndices.groupInt32]

        override val hasGroupUint32: Boolean get() = presenceMask[PresenceIndices.groupUint32]
    }

    override fun hashCode(): Int {
        var result = if (presenceMask[PresenceIndices.groupInt32]) this.groupInt32.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.groupUint32]) this.groupUint32.hashCode() else 0
        return result
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as GroupFieldInternal
        if (presenceMask != other.presenceMask) return false
        if (presenceMask[PresenceIndices.groupInt32] && this.groupInt32 != other.groupInt32) return false
        return !presenceMask[PresenceIndices.groupUint32] || this.groupUint32 == other.groupUint32
    }

    override fun toString(): String {
        return asString()
    }

    fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val nextIndentString = " ".repeat(indent + 4)
        val builder = StringBuilder()
        builder.appendLine("GroupField(")
        if (presenceMask[PresenceIndices.groupInt32]) {
            builder.appendLine("${nextIndentString}groupInt32=${this.groupInt32},")
        } else {
            builder.appendLine("${nextIndentString}groupInt32=<unset>,")
        }

        if (presenceMask[PresenceIndices.groupUint32]) {
            builder.appendLine("${nextIndentString}groupUint32=${this.groupUint32},")
        } else {
            builder.appendLine("${nextIndentString}groupUint32=<unset>,")
        }

        builder.append("${indentString})")
        return builder.toString()
    }

    override fun copyInternal(): GroupFieldInternal {
        return copyInternal { }
    }

    @InternalRpcApi
    fun copyInternal(body: GroupFieldInternal.() -> Unit): GroupFieldInternal {
        val copy = GroupFieldInternal()
        if (presenceMask[PresenceIndices.groupInt32]) {
            copy.groupInt32 = this.groupInt32
        }

        if (presenceMask[PresenceIndices.groupUint32]) {
            copy.groupUint32 = this.groupUint32
        }

        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    object CODEC: ProtoMessageCodec<GroupField, GroupFieldInternal>() {
        override fun asInternal(value: GroupField): GroupFieldInternal {
            return value.asInternal()
        }

        override fun newInternal(): GroupFieldInternal {
            return GroupFieldInternal()
        }

        override fun encodeWith(
            message: GroupFieldInternal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        override fun decodeWith(
            message: GroupFieldInternal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            GroupFieldInternal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    object MARSHALLER: ProtoGrpcMarshaller<GroupField>(CODEC)

    @InternalRpcApi
    object DESCRIPTOR: ProtoDescriptor<GroupField> {
        override val fullName: String = "protobuf_test_messages.editions.proto2.GroupField"

        override val codec: ProtoMessageCodec<GroupField, *> get() = CODEC
    }

    @InternalRpcApi
    companion object {
        val DEFAULT: GroupField by lazy { GroupFieldInternal() }
    }
}

@InternalRpcApi
class UnknownToTestAllTypesInternal: UnknownToTestAllTypes.Builder, InternalMessage(fieldsWithPresence = 5) {
    @InternalRpcApi
    internal object PresenceIndices {
        const val optionalInt32: Int = 0
        const val optionalString: Int = 1
        const val nestedMessage: Int = 2
        const val optionalgroup: Int = 3
        const val optionalBool: Int = 4
    }

    @InternalRpcApi
    override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    override val _unknownFields: Buffer = Buffer()

    internal val __optionalInt32Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.optionalInt32) { 0 }
    override var optionalInt32: Int by __optionalInt32Delegate
    override fun clearOptionalInt32() {
        __optionalInt32Delegate.clearField(this)
    }

    internal val __optionalStringDelegate: MsgFieldDelegate<String> = MsgFieldDelegate(PresenceIndices.optionalString) { "" }
    override var optionalString: String by __optionalStringDelegate
    override fun clearOptionalString() {
        __optionalStringDelegate.clearField(this)
    }

    internal val __nestedMessageDelegate: MsgFieldDelegate<ForeignMessageProto2> = MsgFieldDelegate(PresenceIndices.nestedMessage) { ForeignMessageProto2Internal.DEFAULT }
    override var nestedMessage: ForeignMessageProto2 by __nestedMessageDelegate
    override fun clearNestedMessage() {
        __nestedMessageDelegate.clearField(this)
    }

    internal val __optionalgroupDelegate: MsgFieldDelegate<UnknownToTestAllTypes.OptionalGroup> = MsgFieldDelegate(PresenceIndices.optionalgroup) { OptionalGroupInternal.DEFAULT }
    override var optionalgroup: UnknownToTestAllTypes.OptionalGroup by __optionalgroupDelegate
    override fun clearOptionalgroup() {
        __optionalgroupDelegate.clearField(this)
    }

    internal val __optionalBoolDelegate: MsgFieldDelegate<Boolean> = MsgFieldDelegate(PresenceIndices.optionalBool) { false }
    override var optionalBool: Boolean by __optionalBoolDelegate
    override fun clearOptionalBool() {
        __optionalBoolDelegate.clearField(this)
    }

    internal val __repeatedInt32Delegate: MsgFieldDelegate<List<Int>> = MsgFieldDelegate { emptyList() }
    override var repeatedInt32: List<Int>
        get() = __repeatedInt32Delegate.getOrNull(this) ?: emptyList()
        set(value) { __repeatedInt32Delegate.set(this, IntArrayList.copyOf(value)) }

    private val _owner: UnknownToTestAllTypesInternal = this

    @InternalRpcApi
    val _presence: UnknownToTestAllTypesPresence = object : UnknownToTestAllTypesPresence, InternalPresenceObject {
        override val _message: UnknownToTestAllTypesInternal get() = _owner

        override val hasOptionalInt32: Boolean get() = presenceMask[PresenceIndices.optionalInt32]

        override val hasOptionalString: Boolean get() = presenceMask[PresenceIndices.optionalString]

        override val hasNestedMessage: Boolean get() = presenceMask[PresenceIndices.nestedMessage]

        override val hasOptionalgroup: Boolean get() = presenceMask[PresenceIndices.optionalgroup]

        override val hasOptionalBool: Boolean get() = presenceMask[PresenceIndices.optionalBool]
    }

    override fun hashCode(): Int {
        var result = if (presenceMask[PresenceIndices.optionalInt32]) this.optionalInt32.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalString]) this.optionalString.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.nestedMessage]) this.nestedMessage.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalgroup]) this.optionalgroup.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalBool]) this.optionalBool.hashCode() else 0
        result = 31 * result + this.repeatedInt32.hashCode()
        return result
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as UnknownToTestAllTypesInternal
        if (presenceMask != other.presenceMask) return false
        if (presenceMask[PresenceIndices.optionalInt32] && this.optionalInt32 != other.optionalInt32) return false
        if (presenceMask[PresenceIndices.optionalString] && this.optionalString != other.optionalString) return false
        if (presenceMask[PresenceIndices.nestedMessage] && this.nestedMessage != other.nestedMessage) return false
        if (presenceMask[PresenceIndices.optionalgroup] && this.optionalgroup != other.optionalgroup) return false
        if (presenceMask[PresenceIndices.optionalBool] && this.optionalBool != other.optionalBool) return false
        return this.repeatedInt32 == other.repeatedInt32
    }

    override fun toString(): String {
        return asString()
    }

    fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val nextIndentString = " ".repeat(indent + 4)
        val builder = StringBuilder()
        builder.appendLine("UnknownToTestAllTypes(")
        if (presenceMask[PresenceIndices.optionalInt32]) {
            builder.appendLine("${nextIndentString}optionalInt32=${this.optionalInt32},")
        } else {
            builder.appendLine("${nextIndentString}optionalInt32=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalString]) {
            builder.appendLine("${nextIndentString}optionalString=${this.optionalString},")
        } else {
            builder.appendLine("${nextIndentString}optionalString=<unset>,")
        }

        if (presenceMask[PresenceIndices.nestedMessage]) {
            builder.appendLine("${nextIndentString}nestedMessage=${this.nestedMessage.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}nestedMessage=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalgroup]) {
            builder.appendLine("${nextIndentString}optionalgroup=${this.optionalgroup.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}optionalgroup=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalBool]) {
            builder.appendLine("${nextIndentString}optionalBool=${this.optionalBool},")
        } else {
            builder.appendLine("${nextIndentString}optionalBool=<unset>,")
        }

        builder.appendLine("${nextIndentString}repeatedInt32=${this.repeatedInt32},")
        builder.append("${indentString})")
        return builder.toString()
    }

    override fun copyInternal(): UnknownToTestAllTypesInternal {
        return copyInternal { }
    }

    @InternalRpcApi
    fun copyInternal(
        body: UnknownToTestAllTypesInternal.() -> Unit,
    ): UnknownToTestAllTypesInternal {
        val copy = UnknownToTestAllTypesInternal()
        if (presenceMask[PresenceIndices.optionalInt32]) {
            copy.optionalInt32 = this.optionalInt32
        }

        if (presenceMask[PresenceIndices.optionalString]) {
            copy.optionalString = this.optionalString
        }

        if (presenceMask[PresenceIndices.nestedMessage]) {
            copy.nestedMessage = this.nestedMessage.copy()
        }

        if (presenceMask[PresenceIndices.optionalgroup]) {
            copy.optionalgroup = this.optionalgroup.copy()
        }

        if (presenceMask[PresenceIndices.optionalBool]) {
            copy.optionalBool = this.optionalBool
        }

        copy.repeatedInt32 = this.repeatedInt32
        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    class OptionalGroupInternal: UnknownToTestAllTypes.OptionalGroup.Builder, InternalMessage(fieldsWithPresence = 1) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val a: Int = 0
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __aDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.a) { 0 }
        override var a: Int by __aDelegate

        override fun clearA() {
            __aDelegate.clearField(this)
        }

        private val _owner: OptionalGroupInternal = this

        @InternalRpcApi
        val _presence: UnknownToTestAllTypesPresence.OptionalGroup = object : UnknownToTestAllTypesPresence.OptionalGroup, InternalPresenceObject {
            override val _message: OptionalGroupInternal get() = _owner

            override val hasA: Boolean get() = presenceMask[PresenceIndices.a]
        }

        override fun hashCode(): Int {
            var result = if (presenceMask[PresenceIndices.a]) this.a.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as OptionalGroupInternal
            if (presenceMask != other.presenceMask) return false
            return !presenceMask[PresenceIndices.a] || this.a == other.a
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("UnknownToTestAllTypes.OptionalGroup(")
            if (presenceMask[PresenceIndices.a]) {
                builder.appendLine("${nextIndentString}a=${this.a},")
            } else {
                builder.appendLine("${nextIndentString}a=<unset>,")
            }

            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): OptionalGroupInternal {
            return copyInternal { }
        }

        @InternalRpcApi
        fun copyInternal(body: OptionalGroupInternal.() -> Unit): OptionalGroupInternal {
            val copy = OptionalGroupInternal()
            if (presenceMask[PresenceIndices.a]) {
                copy.a = this.a
            }

            copy.apply(body)
            this._unknownFields.copyTo(copy._unknownFields)
            return copy
        }

        @InternalRpcApi
        object CODEC: ProtoMessageCodec<UnknownToTestAllTypes.OptionalGroup, OptionalGroupInternal>() {
            override fun asInternal(
                value: UnknownToTestAllTypes.OptionalGroup,
            ): OptionalGroupInternal {
                return value.asInternal()
            }

            override fun newInternal(): OptionalGroupInternal {
                return OptionalGroupInternal()
            }

            override fun encodeWith(
                message: OptionalGroupInternal,
                encoder: WireEncoder,
                config: ProtoConfig?,
            ) {
                message.encodeWith(encoder, config)
            }

            override fun decodeWith(
                message: OptionalGroupInternal,
                decoder: WireDecoder,
                config: ProtoConfig?,
            ) {
                OptionalGroupInternal.decodeWith(message, decoder, config, null)
            }
        }

        @InternalRpcApi
        object MARSHALLER: ProtoGrpcMarshaller<UnknownToTestAllTypes.OptionalGroup>(CODEC)

        @InternalRpcApi
        object DESCRIPTOR: ProtoDescriptor<UnknownToTestAllTypes.OptionalGroup> {
            override val fullName: String = "protobuf_test_messages.editions.proto2.UnknownToTestAllTypes.OptionalGroup"

            override val codec: ProtoMessageCodec<UnknownToTestAllTypes.OptionalGroup, *> get() = CODEC
        }

        @InternalRpcApi
        companion object {
            val DEFAULT: UnknownToTestAllTypes.OptionalGroup by lazy { OptionalGroupInternal() }
        }
    }

    @InternalRpcApi
    object CODEC: ProtoMessageCodec<UnknownToTestAllTypes, UnknownToTestAllTypesInternal>() {
        override fun asInternal(value: UnknownToTestAllTypes): UnknownToTestAllTypesInternal {
            return value.asInternal()
        }

        override fun newInternal(): UnknownToTestAllTypesInternal {
            return UnknownToTestAllTypesInternal()
        }

        override fun encodeWith(
            message: UnknownToTestAllTypesInternal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        override fun decodeWith(
            message: UnknownToTestAllTypesInternal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            UnknownToTestAllTypesInternal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    object MARSHALLER: ProtoGrpcMarshaller<UnknownToTestAllTypes>(CODEC)

    @InternalRpcApi
    object DESCRIPTOR: ProtoDescriptor<UnknownToTestAllTypes> {
        override val fullName: String = "protobuf_test_messages.editions.proto2.UnknownToTestAllTypes"

        override val codec: ProtoMessageCodec<UnknownToTestAllTypes, *> get() = CODEC
    }

    @InternalRpcApi
    companion object {
        val DEFAULT: UnknownToTestAllTypes by lazy { UnknownToTestAllTypesInternal() }
    }
}

@InternalRpcApi
class NullHypothesisProto2Internal: NullHypothesisProto2.Builder, InternalMessage(fieldsWithPresence = 0) {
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
        other as NullHypothesisProto2Internal
        return true
    }

    override fun toString(): String {
        return asString()
    }

    fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val builder = StringBuilder()
        builder.appendLine("NullHypothesisProto2(")
        builder.append("${indentString})")
        return builder.toString()
    }

    override fun copyInternal(): NullHypothesisProto2Internal {
        return copyInternal { }
    }

    @InternalRpcApi
    fun copyInternal(body: NullHypothesisProto2Internal.() -> Unit): NullHypothesisProto2Internal {
        val copy = NullHypothesisProto2Internal()
        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    object CODEC: ProtoMessageCodec<NullHypothesisProto2, NullHypothesisProto2Internal>() {
        override fun asInternal(value: NullHypothesisProto2): NullHypothesisProto2Internal {
            return value.asInternal()
        }

        override fun newInternal(): NullHypothesisProto2Internal {
            return NullHypothesisProto2Internal()
        }

        override fun encodeWith(
            message: NullHypothesisProto2Internal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        override fun decodeWith(
            message: NullHypothesisProto2Internal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            NullHypothesisProto2Internal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    object MARSHALLER: ProtoGrpcMarshaller<NullHypothesisProto2>(CODEC)

    @InternalRpcApi
    object DESCRIPTOR: ProtoDescriptor<NullHypothesisProto2> {
        override val fullName: String = "protobuf_test_messages.editions.proto2.NullHypothesisProto2"

        override val codec: ProtoMessageCodec<NullHypothesisProto2, *> get() = CODEC
    }

    @InternalRpcApi
    companion object {
        val DEFAULT: NullHypothesisProto2 by lazy { NullHypothesisProto2Internal() }
    }
}

@InternalRpcApi
class EnumOnlyProto2Internal: EnumOnlyProto2.Builder, InternalMessage(fieldsWithPresence = 0) {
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
        other as EnumOnlyProto2Internal
        return true
    }

    override fun toString(): String {
        return asString()
    }

    fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val builder = StringBuilder()
        builder.appendLine("EnumOnlyProto2(")
        builder.append("${indentString})")
        return builder.toString()
    }

    override fun copyInternal(): EnumOnlyProto2Internal {
        return copyInternal { }
    }

    @InternalRpcApi
    fun copyInternal(body: EnumOnlyProto2Internal.() -> Unit): EnumOnlyProto2Internal {
        val copy = EnumOnlyProto2Internal()
        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    object CODEC: ProtoMessageCodec<EnumOnlyProto2, EnumOnlyProto2Internal>() {
        override fun asInternal(value: EnumOnlyProto2): EnumOnlyProto2Internal {
            return value.asInternal()
        }

        override fun newInternal(): EnumOnlyProto2Internal {
            return EnumOnlyProto2Internal()
        }

        override fun encodeWith(
            message: EnumOnlyProto2Internal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        override fun decodeWith(
            message: EnumOnlyProto2Internal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            EnumOnlyProto2Internal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    object MARSHALLER: ProtoGrpcMarshaller<EnumOnlyProto2>(CODEC)

    @InternalRpcApi
    object DESCRIPTOR: ProtoDescriptor<EnumOnlyProto2> {
        override val fullName: String = "protobuf_test_messages.editions.proto2.EnumOnlyProto2"

        override val codec: ProtoMessageCodec<EnumOnlyProto2, *> get() = CODEC
    }

    @InternalRpcApi
    companion object {
        val DEFAULT: EnumOnlyProto2 by lazy { EnumOnlyProto2Internal() }
    }
}

@InternalRpcApi
class OneStringProto2Internal: OneStringProto2.Builder, InternalMessage(fieldsWithPresence = 1) {
    @InternalRpcApi
    internal object PresenceIndices {
        const val data: Int = 0
    }

    @InternalRpcApi
    override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    override val _unknownFields: Buffer = Buffer()

    internal val __dataDelegate: MsgFieldDelegate<String> = MsgFieldDelegate(PresenceIndices.data) { "" }
    override var data: String by __dataDelegate

    override fun clearData() {
        __dataDelegate.clearField(this)
    }

    private val _owner: OneStringProto2Internal = this

    @InternalRpcApi
    val _presence: OneStringProto2Presence = object : OneStringProto2Presence, InternalPresenceObject {
        override val _message: OneStringProto2Internal get() = _owner

        override val hasData: Boolean get() = presenceMask[PresenceIndices.data]
    }

    override fun hashCode(): Int {
        var result = if (presenceMask[PresenceIndices.data]) this.data.hashCode() else 0
        return result
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as OneStringProto2Internal
        if (presenceMask != other.presenceMask) return false
        return !presenceMask[PresenceIndices.data] || this.data == other.data
    }

    override fun toString(): String {
        return asString()
    }

    fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val nextIndentString = " ".repeat(indent + 4)
        val builder = StringBuilder()
        builder.appendLine("OneStringProto2(")
        if (presenceMask[PresenceIndices.data]) {
            builder.appendLine("${nextIndentString}data=${this.data},")
        } else {
            builder.appendLine("${nextIndentString}data=<unset>,")
        }

        builder.append("${indentString})")
        return builder.toString()
    }

    override fun copyInternal(): OneStringProto2Internal {
        return copyInternal { }
    }

    @InternalRpcApi
    fun copyInternal(body: OneStringProto2Internal.() -> Unit): OneStringProto2Internal {
        val copy = OneStringProto2Internal()
        if (presenceMask[PresenceIndices.data]) {
            copy.data = this.data
        }

        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    object CODEC: ProtoMessageCodec<OneStringProto2, OneStringProto2Internal>() {
        override fun asInternal(value: OneStringProto2): OneStringProto2Internal {
            return value.asInternal()
        }

        override fun newInternal(): OneStringProto2Internal {
            return OneStringProto2Internal()
        }

        override fun encodeWith(
            message: OneStringProto2Internal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        override fun decodeWith(
            message: OneStringProto2Internal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            OneStringProto2Internal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    object MARSHALLER: ProtoGrpcMarshaller<OneStringProto2>(CODEC)

    @InternalRpcApi
    object DESCRIPTOR: ProtoDescriptor<OneStringProto2> {
        override val fullName: String = "protobuf_test_messages.editions.proto2.OneStringProto2"

        override val codec: ProtoMessageCodec<OneStringProto2, *> get() = CODEC
    }

    @InternalRpcApi
    companion object {
        val DEFAULT: OneStringProto2 by lazy { OneStringProto2Internal() }
    }
}

@InternalRpcApi
class ProtoWithKeywordsInternal: ProtoWithKeywords.Builder, InternalMessage(fieldsWithPresence = 2) {
    @InternalRpcApi
    internal object PresenceIndices {
        const val inline: Int = 0
        const val concept: Int = 1
    }

    @InternalRpcApi
    override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    override val _unknownFields: Buffer = Buffer()

    internal val __inlineDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.inline) { 0 }
    override var inline: Int by __inlineDelegate
    override fun clearInline() {
        __inlineDelegate.clearField(this)
    }

    internal val __conceptDelegate: MsgFieldDelegate<String> = MsgFieldDelegate(PresenceIndices.concept) { "" }
    override var concept: String by __conceptDelegate
    override fun clearConcept() {
        __conceptDelegate.clearField(this)
    }

    internal val __requiresDelegate: MsgFieldDelegate<List<String>> = MsgFieldDelegate { emptyList() }
    override var requires: List<String> by __requiresDelegate

    private val _owner: ProtoWithKeywordsInternal = this

    @InternalRpcApi
    val _presence: ProtoWithKeywordsPresence = object : ProtoWithKeywordsPresence, InternalPresenceObject {
        override val _message: ProtoWithKeywordsInternal get() = _owner

        override val hasInline: Boolean get() = presenceMask[PresenceIndices.inline]

        override val hasConcept: Boolean get() = presenceMask[PresenceIndices.concept]
    }

    override fun hashCode(): Int {
        var result = if (presenceMask[PresenceIndices.inline]) this.inline.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.concept]) this.concept.hashCode() else 0
        result = 31 * result + this.requires.hashCode()
        return result
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as ProtoWithKeywordsInternal
        if (presenceMask != other.presenceMask) return false
        if (presenceMask[PresenceIndices.inline] && this.inline != other.inline) return false
        if (presenceMask[PresenceIndices.concept] && this.concept != other.concept) return false
        return this.requires == other.requires
    }

    override fun toString(): String {
        return asString()
    }

    fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val nextIndentString = " ".repeat(indent + 4)
        val builder = StringBuilder()
        builder.appendLine("ProtoWithKeywords(")
        if (presenceMask[PresenceIndices.inline]) {
            builder.appendLine("${nextIndentString}inline=${this.inline},")
        } else {
            builder.appendLine("${nextIndentString}inline=<unset>,")
        }

        if (presenceMask[PresenceIndices.concept]) {
            builder.appendLine("${nextIndentString}concept=${this.concept},")
        } else {
            builder.appendLine("${nextIndentString}concept=<unset>,")
        }

        builder.appendLine("${nextIndentString}requires=${this.requires},")
        builder.append("${indentString})")
        return builder.toString()
    }

    override fun copyInternal(): ProtoWithKeywordsInternal {
        return copyInternal { }
    }

    @InternalRpcApi
    fun copyInternal(body: ProtoWithKeywordsInternal.() -> Unit): ProtoWithKeywordsInternal {
        val copy = ProtoWithKeywordsInternal()
        if (presenceMask[PresenceIndices.inline]) {
            copy.inline = this.inline
        }

        if (presenceMask[PresenceIndices.concept]) {
            copy.concept = this.concept
        }

        copy.requires = this.requires.map { it }
        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    object CODEC: ProtoMessageCodec<ProtoWithKeywords, ProtoWithKeywordsInternal>() {
        override fun asInternal(value: ProtoWithKeywords): ProtoWithKeywordsInternal {
            return value.asInternal()
        }

        override fun newInternal(): ProtoWithKeywordsInternal {
            return ProtoWithKeywordsInternal()
        }

        override fun encodeWith(
            message: ProtoWithKeywordsInternal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        override fun decodeWith(
            message: ProtoWithKeywordsInternal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            ProtoWithKeywordsInternal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    object MARSHALLER: ProtoGrpcMarshaller<ProtoWithKeywords>(CODEC)

    @InternalRpcApi
    object DESCRIPTOR: ProtoDescriptor<ProtoWithKeywords> {
        override val fullName: String = "protobuf_test_messages.editions.proto2.ProtoWithKeywords"

        override val codec: ProtoMessageCodec<ProtoWithKeywords, *> get() = CODEC
    }

    @InternalRpcApi
    companion object {
        val DEFAULT: ProtoWithKeywords by lazy { ProtoWithKeywordsInternal() }
    }
}

@InternalRpcApi
class TestAllRequiredTypesProto2Internal: TestAllRequiredTypesProto2.Builder, InternalMessage(fieldsWithPresence = 39) {
    @InternalRpcApi
    internal object PresenceIndices {
        const val requiredInt32: Int = 0
        const val requiredInt64: Int = 1
        const val requiredUint32: Int = 2
        const val requiredUint64: Int = 3
        const val requiredSint32: Int = 4
        const val requiredSint64: Int = 5
        const val requiredFixed32: Int = 6
        const val requiredFixed64: Int = 7
        const val requiredSfixed32: Int = 8
        const val requiredSfixed64: Int = 9
        const val requiredFloat: Int = 10
        const val requiredDouble: Int = 11
        const val requiredBool: Int = 12
        const val requiredString: Int = 13
        const val requiredBytes: Int = 14
        const val requiredNestedMessage: Int = 15
        const val requiredForeignMessage: Int = 16
        const val requiredNestedEnum: Int = 17
        const val requiredForeignEnum: Int = 18
        const val requiredStringPiece: Int = 19
        const val requiredCord: Int = 20
        const val recursiveMessage: Int = 21
        const val optionalRecursiveMessage: Int = 22
        const val data: Int = 23
        const val defaultInt32: Int = 24
        const val defaultInt64: Int = 25
        const val defaultUint32: Int = 26
        const val defaultUint64: Int = 27
        const val defaultSint32: Int = 28
        const val defaultSint64: Int = 29
        const val defaultFixed32: Int = 30
        const val defaultFixed64: Int = 31
        const val defaultSfixed32: Int = 32
        const val defaultSfixed64: Int = 33
        const val defaultFloat: Int = 34
        const val defaultDouble: Int = 35
        const val defaultBool: Int = 36
        const val defaultString: Int = 37
        const val defaultBytes: Int = 38
    }

    private object BytesDefaults {
        val defaultBytes: ByteString = ByteString(0x6A, 0x6F, 0x73, 0x68, 0x75, 0x61)
    }

    @InternalRpcApi
    override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    override val _unknownFields: Buffer = Buffer()

    internal val __requiredInt32Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.requiredInt32) { 0 }
    override var requiredInt32: Int by __requiredInt32Delegate
    override fun clearRequiredInt32() {
        __requiredInt32Delegate.clearField(this)
    }

    internal val __requiredInt64Delegate: MsgFieldDelegate<Long> = MsgFieldDelegate(PresenceIndices.requiredInt64) { 0L }
    override var requiredInt64: Long by __requiredInt64Delegate
    override fun clearRequiredInt64() {
        __requiredInt64Delegate.clearField(this)
    }

    internal val __requiredUint32Delegate: MsgFieldDelegate<UInt> = MsgFieldDelegate(PresenceIndices.requiredUint32) { 0u }
    override var requiredUint32: UInt by __requiredUint32Delegate
    override fun clearRequiredUint32() {
        __requiredUint32Delegate.clearField(this)
    }

    internal val __requiredUint64Delegate: MsgFieldDelegate<ULong> = MsgFieldDelegate(PresenceIndices.requiredUint64) { 0uL }
    override var requiredUint64: ULong by __requiredUint64Delegate
    override fun clearRequiredUint64() {
        __requiredUint64Delegate.clearField(this)
    }

    internal val __requiredSint32Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.requiredSint32) { 0 }
    override var requiredSint32: Int by __requiredSint32Delegate
    override fun clearRequiredSint32() {
        __requiredSint32Delegate.clearField(this)
    }

    internal val __requiredSint64Delegate: MsgFieldDelegate<Long> = MsgFieldDelegate(PresenceIndices.requiredSint64) { 0L }
    override var requiredSint64: Long by __requiredSint64Delegate
    override fun clearRequiredSint64() {
        __requiredSint64Delegate.clearField(this)
    }

    internal val __requiredFixed32Delegate: MsgFieldDelegate<UInt> = MsgFieldDelegate(PresenceIndices.requiredFixed32) { 0u }
    override var requiredFixed32: UInt by __requiredFixed32Delegate
    override fun clearRequiredFixed32() {
        __requiredFixed32Delegate.clearField(this)
    }

    internal val __requiredFixed64Delegate: MsgFieldDelegate<ULong> = MsgFieldDelegate(PresenceIndices.requiredFixed64) { 0uL }
    override var requiredFixed64: ULong by __requiredFixed64Delegate
    override fun clearRequiredFixed64() {
        __requiredFixed64Delegate.clearField(this)
    }

    internal val __requiredSfixed32Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.requiredSfixed32) { 0 }
    override var requiredSfixed32: Int by __requiredSfixed32Delegate
    override fun clearRequiredSfixed32() {
        __requiredSfixed32Delegate.clearField(this)
    }

    internal val __requiredSfixed64Delegate: MsgFieldDelegate<Long> = MsgFieldDelegate(PresenceIndices.requiredSfixed64) { 0L }
    override var requiredSfixed64: Long by __requiredSfixed64Delegate
    override fun clearRequiredSfixed64() {
        __requiredSfixed64Delegate.clearField(this)
    }

    internal val __requiredFloatDelegate: MsgFieldDelegate<Float> = MsgFieldDelegate(PresenceIndices.requiredFloat) { 0.0f }
    override var requiredFloat: Float by __requiredFloatDelegate
    override fun clearRequiredFloat() {
        __requiredFloatDelegate.clearField(this)
    }

    internal val __requiredDoubleDelegate: MsgFieldDelegate<Double> = MsgFieldDelegate(PresenceIndices.requiredDouble) { 0.0 }
    override var requiredDouble: Double by __requiredDoubleDelegate
    override fun clearRequiredDouble() {
        __requiredDoubleDelegate.clearField(this)
    }

    internal val __requiredBoolDelegate: MsgFieldDelegate<Boolean> = MsgFieldDelegate(PresenceIndices.requiredBool) { false }
    override var requiredBool: Boolean by __requiredBoolDelegate
    override fun clearRequiredBool() {
        __requiredBoolDelegate.clearField(this)
    }

    internal val __requiredStringDelegate: MsgFieldDelegate<String> = MsgFieldDelegate(PresenceIndices.requiredString) { "" }
    override var requiredString: String by __requiredStringDelegate
    override fun clearRequiredString() {
        __requiredStringDelegate.clearField(this)
    }

    internal val __requiredBytesDelegate: MsgFieldDelegate<ByteString> = MsgFieldDelegate(PresenceIndices.requiredBytes) { ByteString() }
    override var requiredBytes: ByteString by __requiredBytesDelegate
    override fun clearRequiredBytes() {
        __requiredBytesDelegate.clearField(this)
    }

    internal val __requiredNestedMessageDelegate: MsgFieldDelegate<TestAllRequiredTypesProto2.NestedMessage> = MsgFieldDelegate(PresenceIndices.requiredNestedMessage) { NestedMessageInternal.DEFAULT }
    override var requiredNestedMessage: TestAllRequiredTypesProto2.NestedMessage by __requiredNestedMessageDelegate
    override fun clearRequiredNestedMessage() {
        __requiredNestedMessageDelegate.clearField(this)
    }

    internal val __requiredForeignMessageDelegate: MsgFieldDelegate<ForeignMessageProto2> = MsgFieldDelegate(PresenceIndices.requiredForeignMessage) { ForeignMessageProto2Internal.DEFAULT }
    override var requiredForeignMessage: ForeignMessageProto2 by __requiredForeignMessageDelegate
    override fun clearRequiredForeignMessage() {
        __requiredForeignMessageDelegate.clearField(this)
    }

    internal val __requiredNestedEnumDelegate: MsgFieldDelegate<TestAllRequiredTypesProto2.NestedEnum> = MsgFieldDelegate(PresenceIndices.requiredNestedEnum) { TestAllRequiredTypesProto2.NestedEnum.FOO }
    override var requiredNestedEnum: TestAllRequiredTypesProto2.NestedEnum by __requiredNestedEnumDelegate
    override fun clearRequiredNestedEnum() {
        __requiredNestedEnumDelegate.clearField(this)
    }

    internal val __requiredForeignEnumDelegate: MsgFieldDelegate<ForeignEnumProto2> = MsgFieldDelegate(PresenceIndices.requiredForeignEnum) { ForeignEnumProto2.FOREIGN_FOO }
    override var requiredForeignEnum: ForeignEnumProto2 by __requiredForeignEnumDelegate
    override fun clearRequiredForeignEnum() {
        __requiredForeignEnumDelegate.clearField(this)
    }

    internal val __requiredStringPieceDelegate: MsgFieldDelegate<String> = MsgFieldDelegate(PresenceIndices.requiredStringPiece) { "" }
    override var requiredStringPiece: String by __requiredStringPieceDelegate
    override fun clearRequiredStringPiece() {
        __requiredStringPieceDelegate.clearField(this)
    }

    internal val __requiredCordDelegate: MsgFieldDelegate<String> = MsgFieldDelegate(PresenceIndices.requiredCord) { "" }
    override var requiredCord: String by __requiredCordDelegate
    override fun clearRequiredCord() {
        __requiredCordDelegate.clearField(this)
    }

    internal val __recursiveMessageDelegate: MsgFieldDelegate<TestAllRequiredTypesProto2> = MsgFieldDelegate(PresenceIndices.recursiveMessage) { DEFAULT }
    override var recursiveMessage: TestAllRequiredTypesProto2 by __recursiveMessageDelegate
    override fun clearRecursiveMessage() {
        __recursiveMessageDelegate.clearField(this)
    }

    internal val __optionalRecursiveMessageDelegate: MsgFieldDelegate<TestAllRequiredTypesProto2> = MsgFieldDelegate(PresenceIndices.optionalRecursiveMessage) { DEFAULT }
    override var optionalRecursiveMessage: TestAllRequiredTypesProto2 by __optionalRecursiveMessageDelegate
    override fun clearOptionalRecursiveMessage() {
        __optionalRecursiveMessageDelegate.clearField(this)
    }

    internal val __dataDelegate: MsgFieldDelegate<TestAllRequiredTypesProto2.Data> = MsgFieldDelegate(PresenceIndices.data) { DataInternal.DEFAULT }
    override var data: TestAllRequiredTypesProto2.Data by __dataDelegate
    override fun clearData() {
        __dataDelegate.clearField(this)
    }

    internal val __defaultInt32Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.defaultInt32) { -123456789 }
    override var defaultInt32: Int by __defaultInt32Delegate
    override fun clearDefaultInt32() {
        __defaultInt32Delegate.clearField(this)
    }

    internal val __defaultInt64Delegate: MsgFieldDelegate<Long> = MsgFieldDelegate(PresenceIndices.defaultInt64) { -9123456789123456789L }
    override var defaultInt64: Long by __defaultInt64Delegate
    override fun clearDefaultInt64() {
        __defaultInt64Delegate.clearField(this)
    }

    internal val __defaultUint32Delegate: MsgFieldDelegate<UInt> = MsgFieldDelegate(PresenceIndices.defaultUint32) { 2123456789u }
    override var defaultUint32: UInt by __defaultUint32Delegate
    override fun clearDefaultUint32() {
        __defaultUint32Delegate.clearField(this)
    }

    internal val __defaultUint64Delegate: MsgFieldDelegate<ULong> = MsgFieldDelegate(PresenceIndices.defaultUint64) { 10123456789123456789uL }
    override var defaultUint64: ULong by __defaultUint64Delegate
    override fun clearDefaultUint64() {
        __defaultUint64Delegate.clearField(this)
    }

    internal val __defaultSint32Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.defaultSint32) { -123456789 }
    override var defaultSint32: Int by __defaultSint32Delegate
    override fun clearDefaultSint32() {
        __defaultSint32Delegate.clearField(this)
    }

    internal val __defaultSint64Delegate: MsgFieldDelegate<Long> = MsgFieldDelegate(PresenceIndices.defaultSint64) { -9123456789123456789L }
    override var defaultSint64: Long by __defaultSint64Delegate
    override fun clearDefaultSint64() {
        __defaultSint64Delegate.clearField(this)
    }

    internal val __defaultFixed32Delegate: MsgFieldDelegate<UInt> = MsgFieldDelegate(PresenceIndices.defaultFixed32) { 2123456789u }
    override var defaultFixed32: UInt by __defaultFixed32Delegate
    override fun clearDefaultFixed32() {
        __defaultFixed32Delegate.clearField(this)
    }

    internal val __defaultFixed64Delegate: MsgFieldDelegate<ULong> = MsgFieldDelegate(PresenceIndices.defaultFixed64) { 10123456789123456789uL }
    override var defaultFixed64: ULong by __defaultFixed64Delegate
    override fun clearDefaultFixed64() {
        __defaultFixed64Delegate.clearField(this)
    }

    internal val __defaultSfixed32Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.defaultSfixed32) { -123456789 }
    override var defaultSfixed32: Int by __defaultSfixed32Delegate
    override fun clearDefaultSfixed32() {
        __defaultSfixed32Delegate.clearField(this)
    }

    internal val __defaultSfixed64Delegate: MsgFieldDelegate<Long> = MsgFieldDelegate(PresenceIndices.defaultSfixed64) { -9123456789123456789L }
    override var defaultSfixed64: Long by __defaultSfixed64Delegate
    override fun clearDefaultSfixed64() {
        __defaultSfixed64Delegate.clearField(this)
    }

    internal val __defaultFloatDelegate: MsgFieldDelegate<Float> = MsgFieldDelegate(PresenceIndices.defaultFloat) { Float.fromBits(0x50061C46) }
    override var defaultFloat: Float by __defaultFloatDelegate
    override fun clearDefaultFloat() {
        __defaultFloatDelegate.clearField(this)
    }

    internal val __defaultDoubleDelegate: MsgFieldDelegate<Double> = MsgFieldDelegate(PresenceIndices.defaultDouble) { Double.fromBits(0x44ADA56A4B0835C0L) }
    override var defaultDouble: Double by __defaultDoubleDelegate
    override fun clearDefaultDouble() {
        __defaultDoubleDelegate.clearField(this)
    }

    internal val __defaultBoolDelegate: MsgFieldDelegate<Boolean> = MsgFieldDelegate(PresenceIndices.defaultBool) { true }
    override var defaultBool: Boolean by __defaultBoolDelegate
    override fun clearDefaultBool() {
        __defaultBoolDelegate.clearField(this)
    }

    internal val __defaultStringDelegate: MsgFieldDelegate<String> = MsgFieldDelegate(PresenceIndices.defaultString) { "Rosebud" }
    override var defaultString: String by __defaultStringDelegate
    override fun clearDefaultString() {
        __defaultStringDelegate.clearField(this)
    }

    internal val __defaultBytesDelegate: MsgFieldDelegate<ByteString> = MsgFieldDelegate(PresenceIndices.defaultBytes) { BytesDefaults.defaultBytes }
    override var defaultBytes: ByteString by __defaultBytesDelegate

    override fun clearDefaultBytes() {
        __defaultBytesDelegate.clearField(this)
    }

    private val _owner: TestAllRequiredTypesProto2Internal = this

    @InternalRpcApi
    val _presence: TestAllRequiredTypesProto2Presence = object : TestAllRequiredTypesProto2Presence, InternalPresenceObject {
        override val _message: TestAllRequiredTypesProto2Internal get() = _owner

        override val hasRequiredInt32: Boolean get() = presenceMask[PresenceIndices.requiredInt32]

        override val hasRequiredInt64: Boolean get() = presenceMask[PresenceIndices.requiredInt64]

        override val hasRequiredUint32: Boolean get() = presenceMask[PresenceIndices.requiredUint32]

        override val hasRequiredUint64: Boolean get() = presenceMask[PresenceIndices.requiredUint64]

        override val hasRequiredSint32: Boolean get() = presenceMask[PresenceIndices.requiredSint32]

        override val hasRequiredSint64: Boolean get() = presenceMask[PresenceIndices.requiredSint64]

        override val hasRequiredFixed32: Boolean get() = presenceMask[PresenceIndices.requiredFixed32]

        override val hasRequiredFixed64: Boolean get() = presenceMask[PresenceIndices.requiredFixed64]

        override val hasRequiredSfixed32: Boolean get() = presenceMask[PresenceIndices.requiredSfixed32]

        override val hasRequiredSfixed64: Boolean get() = presenceMask[PresenceIndices.requiredSfixed64]

        override val hasRequiredFloat: Boolean get() = presenceMask[PresenceIndices.requiredFloat]

        override val hasRequiredDouble: Boolean get() = presenceMask[PresenceIndices.requiredDouble]

        override val hasRequiredBool: Boolean get() = presenceMask[PresenceIndices.requiredBool]

        override val hasRequiredString: Boolean get() = presenceMask[PresenceIndices.requiredString]

        override val hasRequiredBytes: Boolean get() = presenceMask[PresenceIndices.requiredBytes]

        override val hasRequiredNestedMessage: Boolean get() = presenceMask[PresenceIndices.requiredNestedMessage]

        override val hasRequiredForeignMessage: Boolean get() = presenceMask[PresenceIndices.requiredForeignMessage]

        override val hasRequiredNestedEnum: Boolean get() = presenceMask[PresenceIndices.requiredNestedEnum]

        override val hasRequiredForeignEnum: Boolean get() = presenceMask[PresenceIndices.requiredForeignEnum]

        override val hasRequiredStringPiece: Boolean get() = presenceMask[PresenceIndices.requiredStringPiece]

        override val hasRequiredCord: Boolean get() = presenceMask[PresenceIndices.requiredCord]

        override val hasRecursiveMessage: Boolean get() = presenceMask[PresenceIndices.recursiveMessage]

        override val hasOptionalRecursiveMessage: Boolean get() = presenceMask[PresenceIndices.optionalRecursiveMessage]

        override val hasData: Boolean get() = presenceMask[PresenceIndices.data]

        override val hasDefaultInt32: Boolean get() = presenceMask[PresenceIndices.defaultInt32]

        override val hasDefaultInt64: Boolean get() = presenceMask[PresenceIndices.defaultInt64]

        override val hasDefaultUint32: Boolean get() = presenceMask[PresenceIndices.defaultUint32]

        override val hasDefaultUint64: Boolean get() = presenceMask[PresenceIndices.defaultUint64]

        override val hasDefaultSint32: Boolean get() = presenceMask[PresenceIndices.defaultSint32]

        override val hasDefaultSint64: Boolean get() = presenceMask[PresenceIndices.defaultSint64]

        override val hasDefaultFixed32: Boolean get() = presenceMask[PresenceIndices.defaultFixed32]

        override val hasDefaultFixed64: Boolean get() = presenceMask[PresenceIndices.defaultFixed64]

        override val hasDefaultSfixed32: Boolean get() = presenceMask[PresenceIndices.defaultSfixed32]

        override val hasDefaultSfixed64: Boolean get() = presenceMask[PresenceIndices.defaultSfixed64]

        override val hasDefaultFloat: Boolean get() = presenceMask[PresenceIndices.defaultFloat]

        override val hasDefaultDouble: Boolean get() = presenceMask[PresenceIndices.defaultDouble]

        override val hasDefaultBool: Boolean get() = presenceMask[PresenceIndices.defaultBool]

        override val hasDefaultString: Boolean get() = presenceMask[PresenceIndices.defaultString]

        override val hasDefaultBytes: Boolean get() = presenceMask[PresenceIndices.defaultBytes]
    }

    override fun hashCode(): Int {
        checkRequiredFields()
        var result = if (presenceMask[PresenceIndices.requiredInt32]) this.requiredInt32.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.requiredInt64]) this.requiredInt64.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.requiredUint32]) this.requiredUint32.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.requiredUint64]) this.requiredUint64.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.requiredSint32]) this.requiredSint32.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.requiredSint64]) this.requiredSint64.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.requiredFixed32]) this.requiredFixed32.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.requiredFixed64]) this.requiredFixed64.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.requiredSfixed32]) this.requiredSfixed32.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.requiredSfixed64]) this.requiredSfixed64.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.requiredFloat]) this.requiredFloat.toBits().hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.requiredDouble]) this.requiredDouble.toBits().hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.requiredBool]) this.requiredBool.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.requiredString]) this.requiredString.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.requiredBytes]) this.requiredBytes.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.requiredNestedMessage]) this.requiredNestedMessage.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.requiredForeignMessage]) this.requiredForeignMessage.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.requiredNestedEnum]) this.requiredNestedEnum.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.requiredForeignEnum]) this.requiredForeignEnum.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.requiredStringPiece]) this.requiredStringPiece.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.requiredCord]) this.requiredCord.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.recursiveMessage]) this.recursiveMessage.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.optionalRecursiveMessage]) this.optionalRecursiveMessage.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.data]) this.data.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.defaultInt32]) this.defaultInt32.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.defaultInt64]) this.defaultInt64.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.defaultUint32]) this.defaultUint32.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.defaultUint64]) this.defaultUint64.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.defaultSint32]) this.defaultSint32.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.defaultSint64]) this.defaultSint64.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.defaultFixed32]) this.defaultFixed32.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.defaultFixed64]) this.defaultFixed64.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.defaultSfixed32]) this.defaultSfixed32.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.defaultSfixed64]) this.defaultSfixed64.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.defaultFloat]) this.defaultFloat.toBits().hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.defaultDouble]) this.defaultDouble.toBits().hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.defaultBool]) this.defaultBool.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.defaultString]) this.defaultString.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.defaultBytes]) this.defaultBytes.hashCode() else 0
        result = 31 * result + extensionsHashCode()
        return result
    }

    override fun equals(other: Any?): Boolean {
        checkRequiredFields()
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as TestAllRequiredTypesProto2Internal
        other.checkRequiredFields()
        if (presenceMask != other.presenceMask) return false
        if (presenceMask[PresenceIndices.requiredInt32] && this.requiredInt32 != other.requiredInt32) return false
        if (presenceMask[PresenceIndices.requiredInt64] && this.requiredInt64 != other.requiredInt64) return false
        if (presenceMask[PresenceIndices.requiredUint32] && this.requiredUint32 != other.requiredUint32) return false
        if (presenceMask[PresenceIndices.requiredUint64] && this.requiredUint64 != other.requiredUint64) return false
        if (presenceMask[PresenceIndices.requiredSint32] && this.requiredSint32 != other.requiredSint32) return false
        if (presenceMask[PresenceIndices.requiredSint64] && this.requiredSint64 != other.requiredSint64) return false
        if (presenceMask[PresenceIndices.requiredFixed32] && this.requiredFixed32 != other.requiredFixed32) return false
        if (presenceMask[PresenceIndices.requiredFixed64] && this.requiredFixed64 != other.requiredFixed64) return false
        if (presenceMask[PresenceIndices.requiredSfixed32] && this.requiredSfixed32 != other.requiredSfixed32) return false
        if (presenceMask[PresenceIndices.requiredSfixed64] && this.requiredSfixed64 != other.requiredSfixed64) return false
        if (presenceMask[PresenceIndices.requiredFloat] && this.requiredFloat.toBits() != other.requiredFloat.toBits()) return false
        if (presenceMask[PresenceIndices.requiredDouble] && this.requiredDouble.toBits() != other.requiredDouble.toBits()) return false
        if (presenceMask[PresenceIndices.requiredBool] && this.requiredBool != other.requiredBool) return false
        if (presenceMask[PresenceIndices.requiredString] && this.requiredString != other.requiredString) return false
        if (presenceMask[PresenceIndices.requiredBytes] && this.requiredBytes != other.requiredBytes) return false
        if (presenceMask[PresenceIndices.requiredNestedMessage] && this.requiredNestedMessage != other.requiredNestedMessage) return false
        if (presenceMask[PresenceIndices.requiredForeignMessage] && this.requiredForeignMessage != other.requiredForeignMessage) return false
        if (presenceMask[PresenceIndices.requiredNestedEnum] && this.requiredNestedEnum != other.requiredNestedEnum) return false
        if (presenceMask[PresenceIndices.requiredForeignEnum] && this.requiredForeignEnum != other.requiredForeignEnum) return false
        if (presenceMask[PresenceIndices.requiredStringPiece] && this.requiredStringPiece != other.requiredStringPiece) return false
        if (presenceMask[PresenceIndices.requiredCord] && this.requiredCord != other.requiredCord) return false
        if (presenceMask[PresenceIndices.recursiveMessage] && this.recursiveMessage != other.recursiveMessage) return false
        if (presenceMask[PresenceIndices.optionalRecursiveMessage] && this.optionalRecursiveMessage != other.optionalRecursiveMessage) return false
        if (presenceMask[PresenceIndices.data] && this.data != other.data) return false
        if (presenceMask[PresenceIndices.defaultInt32] && this.defaultInt32 != other.defaultInt32) return false
        if (presenceMask[PresenceIndices.defaultInt64] && this.defaultInt64 != other.defaultInt64) return false
        if (presenceMask[PresenceIndices.defaultUint32] && this.defaultUint32 != other.defaultUint32) return false
        if (presenceMask[PresenceIndices.defaultUint64] && this.defaultUint64 != other.defaultUint64) return false
        if (presenceMask[PresenceIndices.defaultSint32] && this.defaultSint32 != other.defaultSint32) return false
        if (presenceMask[PresenceIndices.defaultSint64] && this.defaultSint64 != other.defaultSint64) return false
        if (presenceMask[PresenceIndices.defaultFixed32] && this.defaultFixed32 != other.defaultFixed32) return false
        if (presenceMask[PresenceIndices.defaultFixed64] && this.defaultFixed64 != other.defaultFixed64) return false
        if (presenceMask[PresenceIndices.defaultSfixed32] && this.defaultSfixed32 != other.defaultSfixed32) return false
        if (presenceMask[PresenceIndices.defaultSfixed64] && this.defaultSfixed64 != other.defaultSfixed64) return false
        if (presenceMask[PresenceIndices.defaultFloat] && this.defaultFloat.toBits() != other.defaultFloat.toBits()) return false
        if (presenceMask[PresenceIndices.defaultDouble] && this.defaultDouble.toBits() != other.defaultDouble.toBits()) return false
        if (presenceMask[PresenceIndices.defaultBool] && this.defaultBool != other.defaultBool) return false
        if (presenceMask[PresenceIndices.defaultString] && this.defaultString != other.defaultString) return false
        if (presenceMask[PresenceIndices.defaultBytes] && this.defaultBytes != other.defaultBytes) return false
        return extensionsEqual(other)
    }

    override fun toString(): String {
        return asString()
    }

    fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val nextIndentString = " ".repeat(indent + 4)
        val builder = StringBuilder()
        builder.appendLine("TestAllRequiredTypesProto2(")
        if (presenceMask[PresenceIndices.requiredInt32]) {
            builder.appendLine("${nextIndentString}requiredInt32=${this.requiredInt32},")
        } else {
            builder.appendLine("${nextIndentString}requiredInt32=<unset>,")
        }

        if (presenceMask[PresenceIndices.requiredInt64]) {
            builder.appendLine("${nextIndentString}requiredInt64=${this.requiredInt64},")
        } else {
            builder.appendLine("${nextIndentString}requiredInt64=<unset>,")
        }

        if (presenceMask[PresenceIndices.requiredUint32]) {
            builder.appendLine("${nextIndentString}requiredUint32=${this.requiredUint32},")
        } else {
            builder.appendLine("${nextIndentString}requiredUint32=<unset>,")
        }

        if (presenceMask[PresenceIndices.requiredUint64]) {
            builder.appendLine("${nextIndentString}requiredUint64=${this.requiredUint64},")
        } else {
            builder.appendLine("${nextIndentString}requiredUint64=<unset>,")
        }

        if (presenceMask[PresenceIndices.requiredSint32]) {
            builder.appendLine("${nextIndentString}requiredSint32=${this.requiredSint32},")
        } else {
            builder.appendLine("${nextIndentString}requiredSint32=<unset>,")
        }

        if (presenceMask[PresenceIndices.requiredSint64]) {
            builder.appendLine("${nextIndentString}requiredSint64=${this.requiredSint64},")
        } else {
            builder.appendLine("${nextIndentString}requiredSint64=<unset>,")
        }

        if (presenceMask[PresenceIndices.requiredFixed32]) {
            builder.appendLine("${nextIndentString}requiredFixed32=${this.requiredFixed32},")
        } else {
            builder.appendLine("${nextIndentString}requiredFixed32=<unset>,")
        }

        if (presenceMask[PresenceIndices.requiredFixed64]) {
            builder.appendLine("${nextIndentString}requiredFixed64=${this.requiredFixed64},")
        } else {
            builder.appendLine("${nextIndentString}requiredFixed64=<unset>,")
        }

        if (presenceMask[PresenceIndices.requiredSfixed32]) {
            builder.appendLine("${nextIndentString}requiredSfixed32=${this.requiredSfixed32},")
        } else {
            builder.appendLine("${nextIndentString}requiredSfixed32=<unset>,")
        }

        if (presenceMask[PresenceIndices.requiredSfixed64]) {
            builder.appendLine("${nextIndentString}requiredSfixed64=${this.requiredSfixed64},")
        } else {
            builder.appendLine("${nextIndentString}requiredSfixed64=<unset>,")
        }

        if (presenceMask[PresenceIndices.requiredFloat]) {
            builder.appendLine("${nextIndentString}requiredFloat=${this.requiredFloat},")
        } else {
            builder.appendLine("${nextIndentString}requiredFloat=<unset>,")
        }

        if (presenceMask[PresenceIndices.requiredDouble]) {
            builder.appendLine("${nextIndentString}requiredDouble=${this.requiredDouble},")
        } else {
            builder.appendLine("${nextIndentString}requiredDouble=<unset>,")
        }

        if (presenceMask[PresenceIndices.requiredBool]) {
            builder.appendLine("${nextIndentString}requiredBool=${this.requiredBool},")
        } else {
            builder.appendLine("${nextIndentString}requiredBool=<unset>,")
        }

        if (presenceMask[PresenceIndices.requiredString]) {
            builder.appendLine("${nextIndentString}requiredString=${this.requiredString},")
        } else {
            builder.appendLine("${nextIndentString}requiredString=<unset>,")
        }

        if (presenceMask[PresenceIndices.requiredBytes]) {
            builder.appendLine("${nextIndentString}requiredBytes=${this.requiredBytes.protoToString()},")
        } else {
            builder.appendLine("${nextIndentString}requiredBytes=<unset>,")
        }

        if (presenceMask[PresenceIndices.requiredNestedMessage]) {
            builder.appendLine("${nextIndentString}requiredNestedMessage=${this.requiredNestedMessage.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}requiredNestedMessage=<unset>,")
        }

        if (presenceMask[PresenceIndices.requiredForeignMessage]) {
            builder.appendLine("${nextIndentString}requiredForeignMessage=${this.requiredForeignMessage.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}requiredForeignMessage=<unset>,")
        }

        if (presenceMask[PresenceIndices.requiredNestedEnum]) {
            builder.appendLine("${nextIndentString}requiredNestedEnum=${this.requiredNestedEnum},")
        } else {
            builder.appendLine("${nextIndentString}requiredNestedEnum=<unset>,")
        }

        if (presenceMask[PresenceIndices.requiredForeignEnum]) {
            builder.appendLine("${nextIndentString}requiredForeignEnum=${this.requiredForeignEnum},")
        } else {
            builder.appendLine("${nextIndentString}requiredForeignEnum=<unset>,")
        }

        if (presenceMask[PresenceIndices.requiredStringPiece]) {
            builder.appendLine("${nextIndentString}requiredStringPiece=${this.requiredStringPiece},")
        } else {
            builder.appendLine("${nextIndentString}requiredStringPiece=<unset>,")
        }

        if (presenceMask[PresenceIndices.requiredCord]) {
            builder.appendLine("${nextIndentString}requiredCord=${this.requiredCord},")
        } else {
            builder.appendLine("${nextIndentString}requiredCord=<unset>,")
        }

        if (presenceMask[PresenceIndices.recursiveMessage]) {
            builder.appendLine("${nextIndentString}recursiveMessage=${this.recursiveMessage.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}recursiveMessage=<unset>,")
        }

        if (presenceMask[PresenceIndices.optionalRecursiveMessage]) {
            builder.appendLine("${nextIndentString}optionalRecursiveMessage=${this.optionalRecursiveMessage.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}optionalRecursiveMessage=<unset>,")
        }

        if (presenceMask[PresenceIndices.data]) {
            builder.appendLine("${nextIndentString}data=${this.data.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}data=<unset>,")
        }

        if (presenceMask[PresenceIndices.defaultInt32]) {
            builder.appendLine("${nextIndentString}defaultInt32=${this.defaultInt32},")
        } else {
            builder.appendLine("${nextIndentString}defaultInt32=<unset>,")
        }

        if (presenceMask[PresenceIndices.defaultInt64]) {
            builder.appendLine("${nextIndentString}defaultInt64=${this.defaultInt64},")
        } else {
            builder.appendLine("${nextIndentString}defaultInt64=<unset>,")
        }

        if (presenceMask[PresenceIndices.defaultUint32]) {
            builder.appendLine("${nextIndentString}defaultUint32=${this.defaultUint32},")
        } else {
            builder.appendLine("${nextIndentString}defaultUint32=<unset>,")
        }

        if (presenceMask[PresenceIndices.defaultUint64]) {
            builder.appendLine("${nextIndentString}defaultUint64=${this.defaultUint64},")
        } else {
            builder.appendLine("${nextIndentString}defaultUint64=<unset>,")
        }

        if (presenceMask[PresenceIndices.defaultSint32]) {
            builder.appendLine("${nextIndentString}defaultSint32=${this.defaultSint32},")
        } else {
            builder.appendLine("${nextIndentString}defaultSint32=<unset>,")
        }

        if (presenceMask[PresenceIndices.defaultSint64]) {
            builder.appendLine("${nextIndentString}defaultSint64=${this.defaultSint64},")
        } else {
            builder.appendLine("${nextIndentString}defaultSint64=<unset>,")
        }

        if (presenceMask[PresenceIndices.defaultFixed32]) {
            builder.appendLine("${nextIndentString}defaultFixed32=${this.defaultFixed32},")
        } else {
            builder.appendLine("${nextIndentString}defaultFixed32=<unset>,")
        }

        if (presenceMask[PresenceIndices.defaultFixed64]) {
            builder.appendLine("${nextIndentString}defaultFixed64=${this.defaultFixed64},")
        } else {
            builder.appendLine("${nextIndentString}defaultFixed64=<unset>,")
        }

        if (presenceMask[PresenceIndices.defaultSfixed32]) {
            builder.appendLine("${nextIndentString}defaultSfixed32=${this.defaultSfixed32},")
        } else {
            builder.appendLine("${nextIndentString}defaultSfixed32=<unset>,")
        }

        if (presenceMask[PresenceIndices.defaultSfixed64]) {
            builder.appendLine("${nextIndentString}defaultSfixed64=${this.defaultSfixed64},")
        } else {
            builder.appendLine("${nextIndentString}defaultSfixed64=<unset>,")
        }

        if (presenceMask[PresenceIndices.defaultFloat]) {
            builder.appendLine("${nextIndentString}defaultFloat=${this.defaultFloat},")
        } else {
            builder.appendLine("${nextIndentString}defaultFloat=<unset>,")
        }

        if (presenceMask[PresenceIndices.defaultDouble]) {
            builder.appendLine("${nextIndentString}defaultDouble=${this.defaultDouble},")
        } else {
            builder.appendLine("${nextIndentString}defaultDouble=<unset>,")
        }

        if (presenceMask[PresenceIndices.defaultBool]) {
            builder.appendLine("${nextIndentString}defaultBool=${this.defaultBool},")
        } else {
            builder.appendLine("${nextIndentString}defaultBool=<unset>,")
        }

        if (presenceMask[PresenceIndices.defaultString]) {
            builder.appendLine("${nextIndentString}defaultString=${this.defaultString},")
        } else {
            builder.appendLine("${nextIndentString}defaultString=<unset>,")
        }

        if (presenceMask[PresenceIndices.defaultBytes]) {
            builder.appendLine("${nextIndentString}defaultBytes=${this.defaultBytes.protoToString()},")
        } else {
            builder.appendLine("${nextIndentString}defaultBytes=<unset>,")
        }

        builder.appendExtensions(nextIndentString)
        builder.append("${indentString})")
        return builder.toString()
    }

    override fun copyInternal(): TestAllRequiredTypesProto2Internal {
        return copyInternal { }
    }

    @InternalRpcApi
    fun copyInternal(
        body: TestAllRequiredTypesProto2Internal.() -> Unit,
    ): TestAllRequiredTypesProto2Internal {
        val copy = TestAllRequiredTypesProto2Internal()
        if (presenceMask[PresenceIndices.requiredInt32]) {
            copy.requiredInt32 = this.requiredInt32
        }

        if (presenceMask[PresenceIndices.requiredInt64]) {
            copy.requiredInt64 = this.requiredInt64
        }

        if (presenceMask[PresenceIndices.requiredUint32]) {
            copy.requiredUint32 = this.requiredUint32
        }

        if (presenceMask[PresenceIndices.requiredUint64]) {
            copy.requiredUint64 = this.requiredUint64
        }

        if (presenceMask[PresenceIndices.requiredSint32]) {
            copy.requiredSint32 = this.requiredSint32
        }

        if (presenceMask[PresenceIndices.requiredSint64]) {
            copy.requiredSint64 = this.requiredSint64
        }

        if (presenceMask[PresenceIndices.requiredFixed32]) {
            copy.requiredFixed32 = this.requiredFixed32
        }

        if (presenceMask[PresenceIndices.requiredFixed64]) {
            copy.requiredFixed64 = this.requiredFixed64
        }

        if (presenceMask[PresenceIndices.requiredSfixed32]) {
            copy.requiredSfixed32 = this.requiredSfixed32
        }

        if (presenceMask[PresenceIndices.requiredSfixed64]) {
            copy.requiredSfixed64 = this.requiredSfixed64
        }

        if (presenceMask[PresenceIndices.requiredFloat]) {
            copy.requiredFloat = this.requiredFloat
        }

        if (presenceMask[PresenceIndices.requiredDouble]) {
            copy.requiredDouble = this.requiredDouble
        }

        if (presenceMask[PresenceIndices.requiredBool]) {
            copy.requiredBool = this.requiredBool
        }

        if (presenceMask[PresenceIndices.requiredString]) {
            copy.requiredString = this.requiredString
        }

        if (presenceMask[PresenceIndices.requiredBytes]) {
            copy.requiredBytes = this.requiredBytes
        }

        if (presenceMask[PresenceIndices.requiredNestedMessage]) {
            copy.requiredNestedMessage = this.requiredNestedMessage.copy()
        }

        if (presenceMask[PresenceIndices.requiredForeignMessage]) {
            copy.requiredForeignMessage = this.requiredForeignMessage.copy()
        }

        if (presenceMask[PresenceIndices.requiredNestedEnum]) {
            copy.requiredNestedEnum = this.requiredNestedEnum
        }

        if (presenceMask[PresenceIndices.requiredForeignEnum]) {
            copy.requiredForeignEnum = this.requiredForeignEnum
        }

        if (presenceMask[PresenceIndices.requiredStringPiece]) {
            copy.requiredStringPiece = this.requiredStringPiece
        }

        if (presenceMask[PresenceIndices.requiredCord]) {
            copy.requiredCord = this.requiredCord
        }

        if (presenceMask[PresenceIndices.recursiveMessage]) {
            copy.recursiveMessage = this.recursiveMessage.copy()
        }

        if (presenceMask[PresenceIndices.optionalRecursiveMessage]) {
            copy.optionalRecursiveMessage = this.optionalRecursiveMessage.copy()
        }

        if (presenceMask[PresenceIndices.data]) {
            copy.data = this.data.copy()
        }

        if (presenceMask[PresenceIndices.defaultInt32]) {
            copy.defaultInt32 = this.defaultInt32
        }

        if (presenceMask[PresenceIndices.defaultInt64]) {
            copy.defaultInt64 = this.defaultInt64
        }

        if (presenceMask[PresenceIndices.defaultUint32]) {
            copy.defaultUint32 = this.defaultUint32
        }

        if (presenceMask[PresenceIndices.defaultUint64]) {
            copy.defaultUint64 = this.defaultUint64
        }

        if (presenceMask[PresenceIndices.defaultSint32]) {
            copy.defaultSint32 = this.defaultSint32
        }

        if (presenceMask[PresenceIndices.defaultSint64]) {
            copy.defaultSint64 = this.defaultSint64
        }

        if (presenceMask[PresenceIndices.defaultFixed32]) {
            copy.defaultFixed32 = this.defaultFixed32
        }

        if (presenceMask[PresenceIndices.defaultFixed64]) {
            copy.defaultFixed64 = this.defaultFixed64
        }

        if (presenceMask[PresenceIndices.defaultSfixed32]) {
            copy.defaultSfixed32 = this.defaultSfixed32
        }

        if (presenceMask[PresenceIndices.defaultSfixed64]) {
            copy.defaultSfixed64 = this.defaultSfixed64
        }

        if (presenceMask[PresenceIndices.defaultFloat]) {
            copy.defaultFloat = this.defaultFloat
        }

        if (presenceMask[PresenceIndices.defaultDouble]) {
            copy.defaultDouble = this.defaultDouble
        }

        if (presenceMask[PresenceIndices.defaultBool]) {
            copy.defaultBool = this.defaultBool
        }

        if (presenceMask[PresenceIndices.defaultString]) {
            copy.defaultString = this.defaultString
        }

        if (presenceMask[PresenceIndices.defaultBytes]) {
            copy.defaultBytes = this.defaultBytes
        }

        copy.copyExtensionsFrom(this)
        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    fun checkRequiredFields() {
        if (!presenceMask[PresenceIndices.requiredInt32]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "requiredInt32")
        }

        if (!presenceMask[PresenceIndices.requiredInt64]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "requiredInt64")
        }

        if (!presenceMask[PresenceIndices.requiredUint32]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "requiredUint32")
        }

        if (!presenceMask[PresenceIndices.requiredUint64]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "requiredUint64")
        }

        if (!presenceMask[PresenceIndices.requiredSint32]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "requiredSint32")
        }

        if (!presenceMask[PresenceIndices.requiredSint64]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "requiredSint64")
        }

        if (!presenceMask[PresenceIndices.requiredFixed32]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "requiredFixed32")
        }

        if (!presenceMask[PresenceIndices.requiredFixed64]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "requiredFixed64")
        }

        if (!presenceMask[PresenceIndices.requiredSfixed32]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "requiredSfixed32")
        }

        if (!presenceMask[PresenceIndices.requiredSfixed64]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "requiredSfixed64")
        }

        if (!presenceMask[PresenceIndices.requiredFloat]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "requiredFloat")
        }

        if (!presenceMask[PresenceIndices.requiredDouble]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "requiredDouble")
        }

        if (!presenceMask[PresenceIndices.requiredBool]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "requiredBool")
        }

        if (!presenceMask[PresenceIndices.requiredString]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "requiredString")
        }

        if (!presenceMask[PresenceIndices.requiredBytes]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "requiredBytes")
        }

        if (!presenceMask[PresenceIndices.requiredNestedMessage]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "requiredNestedMessage")
        }

        if (!presenceMask[PresenceIndices.requiredForeignMessage]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "requiredForeignMessage")
        }

        if (!presenceMask[PresenceIndices.requiredNestedEnum]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "requiredNestedEnum")
        }

        if (!presenceMask[PresenceIndices.requiredForeignEnum]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "requiredForeignEnum")
        }

        if (!presenceMask[PresenceIndices.requiredStringPiece]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "requiredStringPiece")
        }

        if (!presenceMask[PresenceIndices.requiredCord]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "requiredCord")
        }

        if (!presenceMask[PresenceIndices.recursiveMessage]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "recursiveMessage")
        }

        if (!presenceMask[PresenceIndices.data]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "data")
        }

        if (!presenceMask[PresenceIndices.defaultInt32]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "defaultInt32")
        }

        if (!presenceMask[PresenceIndices.defaultInt64]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "defaultInt64")
        }

        if (!presenceMask[PresenceIndices.defaultUint32]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "defaultUint32")
        }

        if (!presenceMask[PresenceIndices.defaultUint64]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "defaultUint64")
        }

        if (!presenceMask[PresenceIndices.defaultSint32]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "defaultSint32")
        }

        if (!presenceMask[PresenceIndices.defaultSint64]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "defaultSint64")
        }

        if (!presenceMask[PresenceIndices.defaultFixed32]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "defaultFixed32")
        }

        if (!presenceMask[PresenceIndices.defaultFixed64]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "defaultFixed64")
        }

        if (!presenceMask[PresenceIndices.defaultSfixed32]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "defaultSfixed32")
        }

        if (!presenceMask[PresenceIndices.defaultSfixed64]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "defaultSfixed64")
        }

        if (!presenceMask[PresenceIndices.defaultFloat]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "defaultFloat")
        }

        if (!presenceMask[PresenceIndices.defaultDouble]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "defaultDouble")
        }

        if (!presenceMask[PresenceIndices.defaultBool]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "defaultBool")
        }

        if (!presenceMask[PresenceIndices.defaultString]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "defaultString")
        }

        if (!presenceMask[PresenceIndices.defaultBytes]) {
            throw ProtobufException.missingRequiredField("TestAllRequiredTypesProto2", "defaultBytes")
        }

        if (presenceMask[15]) {
            this.requiredNestedMessage.asInternal().checkRequiredFields()
        }

        if (presenceMask[21]) {
            this.recursiveMessage.asInternal().checkRequiredFields()
        }

        if (presenceMask[22]) {
            this.optionalRecursiveMessage.asInternal().checkRequiredFields()
        }

        if (presenceMask[23]) {
            this.data.asInternal().checkRequiredFields()
        }
    }

    @InternalRpcApi
    class NestedMessageInternal: TestAllRequiredTypesProto2.NestedMessage.Builder, InternalMessage(fieldsWithPresence = 3) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val a: Int = 0
            const val corecursive: Int = 1
            const val optionalCorecursive: Int = 2
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __aDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.a) { 0 }
        override var a: Int by __aDelegate
        override fun clearA() {
            __aDelegate.clearField(this)
        }

        internal val __corecursiveDelegate: MsgFieldDelegate<TestAllRequiredTypesProto2> = MsgFieldDelegate(PresenceIndices.corecursive) { TestAllRequiredTypesProto2Internal.DEFAULT }
        override var corecursive: TestAllRequiredTypesProto2 by __corecursiveDelegate
        override fun clearCorecursive() {
            __corecursiveDelegate.clearField(this)
        }

        internal val __optionalCorecursiveDelegate: MsgFieldDelegate<TestAllRequiredTypesProto2> = MsgFieldDelegate(PresenceIndices.optionalCorecursive) { TestAllRequiredTypesProto2Internal.DEFAULT }
        override var optionalCorecursive: TestAllRequiredTypesProto2 by __optionalCorecursiveDelegate

        override fun clearOptionalCorecursive() {
            __optionalCorecursiveDelegate.clearField(this)
        }

        private val _owner: NestedMessageInternal = this

        @InternalRpcApi
        val _presence: TestAllRequiredTypesProto2Presence.NestedMessage = object : TestAllRequiredTypesProto2Presence.NestedMessage, InternalPresenceObject {
            override val _message: NestedMessageInternal get() = _owner

            override val hasA: Boolean get() = presenceMask[PresenceIndices.a]

            override val hasCorecursive: Boolean get() = presenceMask[PresenceIndices.corecursive]

            override val hasOptionalCorecursive: Boolean get() = presenceMask[PresenceIndices.optionalCorecursive]
        }

        override fun hashCode(): Int {
            checkRequiredFields()
            var result = if (presenceMask[PresenceIndices.a]) this.a.hashCode() else 0
            result = 31 * result + if (presenceMask[PresenceIndices.corecursive]) this.corecursive.hashCode() else 0
            result = 31 * result + if (presenceMask[PresenceIndices.optionalCorecursive]) this.optionalCorecursive.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            checkRequiredFields()
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as NestedMessageInternal
            other.checkRequiredFields()
            if (presenceMask != other.presenceMask) return false
            if (presenceMask[PresenceIndices.a] && this.a != other.a) return false
            if (presenceMask[PresenceIndices.corecursive] && this.corecursive != other.corecursive) return false
            return !presenceMask[PresenceIndices.optionalCorecursive] || this.optionalCorecursive == other.optionalCorecursive
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllRequiredTypesProto2.NestedMessage(")
            if (presenceMask[PresenceIndices.a]) {
                builder.appendLine("${nextIndentString}a=${this.a},")
            } else {
                builder.appendLine("${nextIndentString}a=<unset>,")
            }

            if (presenceMask[PresenceIndices.corecursive]) {
                builder.appendLine("${nextIndentString}corecursive=${this.corecursive.asInternal().asString(indent = indent + 4)},")
            } else {
                builder.appendLine("${nextIndentString}corecursive=<unset>,")
            }

            if (presenceMask[PresenceIndices.optionalCorecursive]) {
                builder.appendLine("${nextIndentString}optionalCorecursive=${this.optionalCorecursive.asInternal().asString(indent = indent + 4)},")
            } else {
                builder.appendLine("${nextIndentString}optionalCorecursive=<unset>,")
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
            if (presenceMask[PresenceIndices.a]) {
                copy.a = this.a
            }

            if (presenceMask[PresenceIndices.corecursive]) {
                copy.corecursive = this.corecursive.copy()
            }

            if (presenceMask[PresenceIndices.optionalCorecursive]) {
                copy.optionalCorecursive = this.optionalCorecursive.copy()
            }

            copy.apply(body)
            this._unknownFields.copyTo(copy._unknownFields)
            return copy
        }

        @InternalRpcApi
        fun checkRequiredFields() {
            if (!presenceMask[PresenceIndices.a]) {
                throw ProtobufException.missingRequiredField("NestedMessage", "a")
            }

            if (!presenceMask[PresenceIndices.corecursive]) {
                throw ProtobufException.missingRequiredField("NestedMessage", "corecursive")
            }

            if (presenceMask[1]) {
                this.corecursive.asInternal().checkRequiredFields()
            }

            if (presenceMask[2]) {
                this.optionalCorecursive.asInternal().checkRequiredFields()
            }
        }

        @InternalRpcApi
        object CODEC: ProtoMessageCodec<TestAllRequiredTypesProto2.NestedMessage, NestedMessageInternal>() {
            override fun asInternal(
                value: TestAllRequiredTypesProto2.NestedMessage,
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
                message.checkRequiredFields()
            }
        }

        @InternalRpcApi
        object MARSHALLER: ProtoGrpcMarshaller<TestAllRequiredTypesProto2.NestedMessage>(CODEC)

        @InternalRpcApi
        object DESCRIPTOR: ProtoDescriptor<TestAllRequiredTypesProto2.NestedMessage> {
            override val fullName: String = "protobuf_test_messages.editions.proto2.TestAllRequiredTypesProto2.NestedMessage"

            override val codec: ProtoMessageCodec<TestAllRequiredTypesProto2.NestedMessage, *> get() = CODEC
        }

        @InternalRpcApi
        companion object {
            val DEFAULT: TestAllRequiredTypesProto2.NestedMessage by lazy { NestedMessageInternal() }
        }
    }

    @InternalRpcApi
    class DataInternal: TestAllRequiredTypesProto2.Data.Builder, InternalMessage(fieldsWithPresence = 2) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val groupInt32: Int = 0
            const val groupUint32: Int = 1
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __groupInt32Delegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.groupInt32) { 0 }
        override var groupInt32: Int by __groupInt32Delegate
        override fun clearGroupInt32() {
            __groupInt32Delegate.clearField(this)
        }

        internal val __groupUint32Delegate: MsgFieldDelegate<UInt> = MsgFieldDelegate(PresenceIndices.groupUint32) { 0u }
        override var groupUint32: UInt by __groupUint32Delegate

        override fun clearGroupUint32() {
            __groupUint32Delegate.clearField(this)
        }

        private val _owner: DataInternal = this

        @InternalRpcApi
        val _presence: TestAllRequiredTypesProto2Presence.Data = object : TestAllRequiredTypesProto2Presence.Data, InternalPresenceObject {
            override val _message: DataInternal get() = _owner

            override val hasGroupInt32: Boolean get() = presenceMask[PresenceIndices.groupInt32]

            override val hasGroupUint32: Boolean get() = presenceMask[PresenceIndices.groupUint32]
        }

        override fun hashCode(): Int {
            checkRequiredFields()
            var result = if (presenceMask[PresenceIndices.groupInt32]) this.groupInt32.hashCode() else 0
            result = 31 * result + if (presenceMask[PresenceIndices.groupUint32]) this.groupUint32.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            checkRequiredFields()
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as DataInternal
            other.checkRequiredFields()
            if (presenceMask != other.presenceMask) return false
            if (presenceMask[PresenceIndices.groupInt32] && this.groupInt32 != other.groupInt32) return false
            return !presenceMask[PresenceIndices.groupUint32] || this.groupUint32 == other.groupUint32
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllRequiredTypesProto2.Data(")
            if (presenceMask[PresenceIndices.groupInt32]) {
                builder.appendLine("${nextIndentString}groupInt32=${this.groupInt32},")
            } else {
                builder.appendLine("${nextIndentString}groupInt32=<unset>,")
            }

            if (presenceMask[PresenceIndices.groupUint32]) {
                builder.appendLine("${nextIndentString}groupUint32=${this.groupUint32},")
            } else {
                builder.appendLine("${nextIndentString}groupUint32=<unset>,")
            }

            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): DataInternal {
            return copyInternal { }
        }

        @InternalRpcApi
        fun copyInternal(body: DataInternal.() -> Unit): DataInternal {
            val copy = DataInternal()
            if (presenceMask[PresenceIndices.groupInt32]) {
                copy.groupInt32 = this.groupInt32
            }

            if (presenceMask[PresenceIndices.groupUint32]) {
                copy.groupUint32 = this.groupUint32
            }

            copy.apply(body)
            this._unknownFields.copyTo(copy._unknownFields)
            return copy
        }

        @InternalRpcApi
        fun checkRequiredFields() {
            if (!presenceMask[PresenceIndices.groupInt32]) {
                throw ProtobufException.missingRequiredField("Data", "groupInt32")
            }

            if (!presenceMask[PresenceIndices.groupUint32]) {
                throw ProtobufException.missingRequiredField("Data", "groupUint32")
            }
        }

        @InternalRpcApi
        object CODEC: ProtoMessageCodec<TestAllRequiredTypesProto2.Data, DataInternal>() {
            override fun asInternal(value: TestAllRequiredTypesProto2.Data): DataInternal {
                return value.asInternal()
            }

            override fun newInternal(): DataInternal {
                return DataInternal()
            }

            override fun encodeWith(
                message: DataInternal,
                encoder: WireEncoder,
                config: ProtoConfig?,
            ) {
                message.encodeWith(encoder, config)
            }

            override fun decodeWith(
                message: DataInternal,
                decoder: WireDecoder,
                config: ProtoConfig?,
            ) {
                DataInternal.decodeWith(message, decoder, config, null)
                message.checkRequiredFields()
            }
        }

        @InternalRpcApi
        object MARSHALLER: ProtoGrpcMarshaller<TestAllRequiredTypesProto2.Data>(CODEC)

        @InternalRpcApi
        object DESCRIPTOR: ProtoDescriptor<TestAllRequiredTypesProto2.Data> {
            override val fullName: String = "protobuf_test_messages.editions.proto2.TestAllRequiredTypesProto2.Data"

            override val codec: ProtoMessageCodec<TestAllRequiredTypesProto2.Data, *> get() = CODEC
        }

        @InternalRpcApi
        companion object {
            val DEFAULT: TestAllRequiredTypesProto2.Data by lazy { DataInternal() }
        }
    }

    @InternalRpcApi
    class MessageSetCorrectInternal: TestAllRequiredTypesProto2.MessageSetCorrect.Builder, InternalMessage(fieldsWithPresence = 0) {
        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        private val _owner: MessageSetCorrectInternal = this

        @InternalRpcApi
        val _presence: TestAllRequiredTypesProto2Presence.MessageSetCorrect = object : TestAllRequiredTypesProto2Presence.MessageSetCorrect, InternalPresenceObject {
            override val _message: MessageSetCorrectInternal get() = _owner
        }

        override fun hashCode(): Int {
            var result = this::class.hashCode()
            result = 31 * result + extensionsHashCode()
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MessageSetCorrectInternal
            return extensionsEqual(other)
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllRequiredTypesProto2.MessageSetCorrect(")
            builder.appendExtensions(nextIndentString)
            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): MessageSetCorrectInternal {
            return copyInternal { }
        }

        @InternalRpcApi
        fun copyInternal(body: MessageSetCorrectInternal.() -> Unit): MessageSetCorrectInternal {
            val copy = MessageSetCorrectInternal()
            copy.copyExtensionsFrom(this)
            copy.apply(body)
            this._unknownFields.copyTo(copy._unknownFields)
            return copy
        }

        @InternalRpcApi
        object CODEC: ProtoMessageCodec<TestAllRequiredTypesProto2.MessageSetCorrect, MessageSetCorrectInternal>() {
            override fun asInternal(
                value: TestAllRequiredTypesProto2.MessageSetCorrect,
            ): MessageSetCorrectInternal {
                return value.asInternal()
            }

            override fun newInternal(): MessageSetCorrectInternal {
                return MessageSetCorrectInternal()
            }

            override fun encodeWith(
                message: MessageSetCorrectInternal,
                encoder: WireEncoder,
                config: ProtoConfig?,
            ) {
                message.encodeWith(encoder, config)
            }

            override fun decodeWith(
                message: MessageSetCorrectInternal,
                decoder: WireDecoder,
                config: ProtoConfig?,
            ) {
                MessageSetCorrectInternal.decodeWith(message, decoder, config)
            }
        }

        @InternalRpcApi
        object MARSHALLER: ProtoGrpcMarshaller<TestAllRequiredTypesProto2.MessageSetCorrect>(CODEC)

        @InternalRpcApi
        object DESCRIPTOR: ProtoDescriptor<TestAllRequiredTypesProto2.MessageSetCorrect> {
            override val fullName: String = "protobuf_test_messages.editions.proto2.TestAllRequiredTypesProto2.MessageSetCorrect"

            override val codec: ProtoMessageCodec<TestAllRequiredTypesProto2.MessageSetCorrect, *> get() = CODEC
        }

        @InternalRpcApi
        companion object {
            val DEFAULT: TestAllRequiredTypesProto2.MessageSetCorrect by lazy { MessageSetCorrectInternal() }
        }
    }

    @InternalRpcApi
    class MessageSetCorrectExtension1Internal: TestAllRequiredTypesProto2.MessageSetCorrectExtension1.Builder, InternalMessage(fieldsWithPresence = 1) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val str: Int = 0
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __strDelegate: MsgFieldDelegate<String> = MsgFieldDelegate(PresenceIndices.str) { "" }
        override var str: String by __strDelegate

        override fun clearStr() {
            __strDelegate.clearField(this)
        }

        private val _owner: MessageSetCorrectExtension1Internal = this

        @InternalRpcApi
        val _presence: TestAllRequiredTypesProto2Presence.MessageSetCorrectExtension1 = object : TestAllRequiredTypesProto2Presence.MessageSetCorrectExtension1, InternalPresenceObject {
            override val _message: MessageSetCorrectExtension1Internal get() = _owner

            override val hasStr: Boolean get() = presenceMask[PresenceIndices.str]
        }

        override fun hashCode(): Int {
            checkRequiredFields()
            var result = if (presenceMask[PresenceIndices.str]) this.str.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            checkRequiredFields()
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MessageSetCorrectExtension1Internal
            other.checkRequiredFields()
            if (presenceMask != other.presenceMask) return false
            return !presenceMask[PresenceIndices.str] || this.str == other.str
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllRequiredTypesProto2.MessageSetCorrectExtension1(")
            if (presenceMask[PresenceIndices.str]) {
                builder.appendLine("${nextIndentString}str=${this.str},")
            } else {
                builder.appendLine("${nextIndentString}str=<unset>,")
            }

            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): MessageSetCorrectExtension1Internal {
            return copyInternal { }
        }

        @InternalRpcApi
        fun copyInternal(
            body: MessageSetCorrectExtension1Internal.() -> Unit,
        ): MessageSetCorrectExtension1Internal {
            val copy = MessageSetCorrectExtension1Internal()
            if (presenceMask[PresenceIndices.str]) {
                copy.str = this.str
            }

            copy.apply(body)
            this._unknownFields.copyTo(copy._unknownFields)
            return copy
        }

        @InternalRpcApi
        fun checkRequiredFields() {
            if (!presenceMask[PresenceIndices.str]) {
                throw ProtobufException.missingRequiredField("MessageSetCorrectExtension1", "str")
            }
        }

        @InternalRpcApi
        object CODEC: ProtoMessageCodec<TestAllRequiredTypesProto2.MessageSetCorrectExtension1, MessageSetCorrectExtension1Internal>() {
            override fun asInternal(
                value: TestAllRequiredTypesProto2.MessageSetCorrectExtension1,
            ): MessageSetCorrectExtension1Internal {
                return value.asInternal()
            }

            override fun newInternal(): MessageSetCorrectExtension1Internal {
                return MessageSetCorrectExtension1Internal()
            }

            override fun encodeWith(
                message: MessageSetCorrectExtension1Internal,
                encoder: WireEncoder,
                config: ProtoConfig?,
            ) {
                message.encodeWith(encoder, config)
            }

            override fun decodeWith(
                message: MessageSetCorrectExtension1Internal,
                decoder: WireDecoder,
                config: ProtoConfig?,
            ) {
                MessageSetCorrectExtension1Internal.decodeWith(message, decoder, config)
                message.checkRequiredFields()
            }
        }

        @InternalRpcApi
        object MARSHALLER: ProtoGrpcMarshaller<TestAllRequiredTypesProto2.MessageSetCorrectExtension1>(CODEC)

        @InternalRpcApi
        object DESCRIPTOR: ProtoDescriptor<TestAllRequiredTypesProto2.MessageSetCorrectExtension1> {
            override val fullName: String = "protobuf_test_messages.editions.proto2.TestAllRequiredTypesProto2.MessageSetCorrectExtension1"

            override val codec: ProtoMessageCodec<TestAllRequiredTypesProto2.MessageSetCorrectExtension1, *> get() = CODEC
        }

        @InternalRpcApi
        companion object {
            val DEFAULT: TestAllRequiredTypesProto2.MessageSetCorrectExtension1 by lazy { MessageSetCorrectExtension1Internal() }
        }
    }

    @InternalRpcApi
    class MessageSetCorrectExtension2Internal: TestAllRequiredTypesProto2.MessageSetCorrectExtension2.Builder, InternalMessage(fieldsWithPresence = 1) {
        @InternalRpcApi
        internal object PresenceIndices {
            const val i: Int = 0
        }

        @InternalRpcApi
        override val _size: Int by lazy { computeSize() }

        @InternalRpcApi
        override val _unknownFields: Buffer = Buffer()

        internal val __iDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.i) { 0 }
        override var i: Int by __iDelegate

        override fun clearI() {
            __iDelegate.clearField(this)
        }

        private val _owner: MessageSetCorrectExtension2Internal = this

        @InternalRpcApi
        val _presence: TestAllRequiredTypesProto2Presence.MessageSetCorrectExtension2 = object : TestAllRequiredTypesProto2Presence.MessageSetCorrectExtension2, InternalPresenceObject {
            override val _message: MessageSetCorrectExtension2Internal get() = _owner

            override val hasI: Boolean get() = presenceMask[PresenceIndices.i]
        }

        override fun hashCode(): Int {
            checkRequiredFields()
            var result = if (presenceMask[PresenceIndices.i]) this.i.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            checkRequiredFields()
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MessageSetCorrectExtension2Internal
            other.checkRequiredFields()
            if (presenceMask != other.presenceMask) return false
            return !presenceMask[PresenceIndices.i] || this.i == other.i
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val nextIndentString = " ".repeat(indent + 4)
            val builder = StringBuilder()
            builder.appendLine("TestAllRequiredTypesProto2.MessageSetCorrectExtension2(")
            if (presenceMask[PresenceIndices.i]) {
                builder.appendLine("${nextIndentString}i=${this.i},")
            } else {
                builder.appendLine("${nextIndentString}i=<unset>,")
            }

            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): MessageSetCorrectExtension2Internal {
            return copyInternal { }
        }

        @InternalRpcApi
        fun copyInternal(
            body: MessageSetCorrectExtension2Internal.() -> Unit,
        ): MessageSetCorrectExtension2Internal {
            val copy = MessageSetCorrectExtension2Internal()
            if (presenceMask[PresenceIndices.i]) {
                copy.i = this.i
            }

            copy.apply(body)
            this._unknownFields.copyTo(copy._unknownFields)
            return copy
        }

        @InternalRpcApi
        fun checkRequiredFields() {
            if (!presenceMask[PresenceIndices.i]) {
                throw ProtobufException.missingRequiredField("MessageSetCorrectExtension2", "i")
            }
        }

        @InternalRpcApi
        object CODEC: ProtoMessageCodec<TestAllRequiredTypesProto2.MessageSetCorrectExtension2, MessageSetCorrectExtension2Internal>() {
            override fun asInternal(
                value: TestAllRequiredTypesProto2.MessageSetCorrectExtension2,
            ): MessageSetCorrectExtension2Internal {
                return value.asInternal()
            }

            override fun newInternal(): MessageSetCorrectExtension2Internal {
                return MessageSetCorrectExtension2Internal()
            }

            override fun encodeWith(
                message: MessageSetCorrectExtension2Internal,
                encoder: WireEncoder,
                config: ProtoConfig?,
            ) {
                message.encodeWith(encoder, config)
            }

            override fun decodeWith(
                message: MessageSetCorrectExtension2Internal,
                decoder: WireDecoder,
                config: ProtoConfig?,
            ) {
                MessageSetCorrectExtension2Internal.decodeWith(message, decoder, config)
                message.checkRequiredFields()
            }
        }

        @InternalRpcApi
        object MARSHALLER: ProtoGrpcMarshaller<TestAllRequiredTypesProto2.MessageSetCorrectExtension2>(CODEC)

        @InternalRpcApi
        object DESCRIPTOR: ProtoDescriptor<TestAllRequiredTypesProto2.MessageSetCorrectExtension2> {
            override val fullName: String = "protobuf_test_messages.editions.proto2.TestAllRequiredTypesProto2.MessageSetCorrectExtension2"

            override val codec: ProtoMessageCodec<TestAllRequiredTypesProto2.MessageSetCorrectExtension2, *> get() = CODEC
        }

        @InternalRpcApi
        companion object {
            val DEFAULT: TestAllRequiredTypesProto2.MessageSetCorrectExtension2 by lazy { MessageSetCorrectExtension2Internal() }
        }
    }

    @InternalRpcApi
    object CODEC: ProtoMessageCodec<TestAllRequiredTypesProto2, TestAllRequiredTypesProto2Internal>() {
        override fun asInternal(
            value: TestAllRequiredTypesProto2,
        ): TestAllRequiredTypesProto2Internal {
            return value.asInternal()
        }

        override fun newInternal(): TestAllRequiredTypesProto2Internal {
            return TestAllRequiredTypesProto2Internal()
        }

        override fun encodeWith(
            message: TestAllRequiredTypesProto2Internal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        override fun decodeWith(
            message: TestAllRequiredTypesProto2Internal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            TestAllRequiredTypesProto2Internal.decodeWith(message, decoder, config)
            message.checkRequiredFields()
        }
    }

    @InternalRpcApi
    object MARSHALLER: ProtoGrpcMarshaller<TestAllRequiredTypesProto2>(CODEC)

    @InternalRpcApi
    object DESCRIPTOR: ProtoDescriptor<TestAllRequiredTypesProto2> {
        override val fullName: String = "protobuf_test_messages.editions.proto2.TestAllRequiredTypesProto2"

        override val codec: ProtoMessageCodec<TestAllRequiredTypesProto2, *> get() = CODEC
    }

    @InternalRpcApi
    companion object {
        val DEFAULT: TestAllRequiredTypesProto2 by lazy { TestAllRequiredTypesProto2Internal() }
    }
}

@InternalRpcApi
@GeneratedProtoOneOfs(names = ["largeOneof"])
class TestLargeOneofInternal: TestLargeOneof.Builder, InternalMessage(fieldsWithPresence = 5) {
    @InternalRpcApi
    internal object PresenceIndices {
        const val a1: Int = 0
        const val a2: Int = 1
        const val a3: Int = 2
        const val a4: Int = 3
        const val a5: Int = 4
    }

    @InternalRpcApi
    override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    override val _unknownFields: Buffer = Buffer()

    private var _largeOneofRef: Any? = null

    @InternalRpcApi
    val _largeOneofCase: TestLargeOneofLargeOneofCase get() = when {
        presenceMask[PresenceIndices.a1] -> TestLargeOneofLargeOneofCase.A1
        presenceMask[PresenceIndices.a2] -> TestLargeOneofLargeOneofCase.A2
        presenceMask[PresenceIndices.a3] -> TestLargeOneofLargeOneofCase.A3
        presenceMask[PresenceIndices.a4] -> TestLargeOneofLargeOneofCase.A4
        presenceMask[PresenceIndices.a5] -> TestLargeOneofLargeOneofCase.A5
        else -> TestLargeOneofLargeOneofCase.NOT_SET
    }

    override fun clearLargeOneof() {
        presenceMask.clearRange(PresenceIndices.a1, PresenceIndices.a5)
        _largeOneofRef = null
    }

    override var a1: TestLargeOneof.A1
        get() = if (presenceMask[PresenceIndices.a1]) (_largeOneofRef as TestLargeOneof.A1) else A1Internal.DEFAULT
        set(value) { presenceMask.setExclusive(PresenceIndices.a1, PresenceIndices.a1, PresenceIndices.a5); _largeOneofRef = value }

    override fun clearA1() {
        if (presenceMask[PresenceIndices.a1]) clearLargeOneof()
    }

    override var a2: TestLargeOneof.A2
        get() = if (presenceMask[PresenceIndices.a2]) (_largeOneofRef as TestLargeOneof.A2) else A2Internal.DEFAULT
        set(value) { presenceMask.setExclusive(PresenceIndices.a2, PresenceIndices.a1, PresenceIndices.a5); _largeOneofRef = value }

    override fun clearA2() {
        if (presenceMask[PresenceIndices.a2]) clearLargeOneof()
    }

    override var a3: TestLargeOneof.A3
        get() = if (presenceMask[PresenceIndices.a3]) (_largeOneofRef as TestLargeOneof.A3) else A3Internal.DEFAULT
        set(value) { presenceMask.setExclusive(PresenceIndices.a3, PresenceIndices.a1, PresenceIndices.a5); _largeOneofRef = value }

    override fun clearA3() {
        if (presenceMask[PresenceIndices.a3]) clearLargeOneof()
    }

    override var a4: TestLargeOneof.A4
        get() = if (presenceMask[PresenceIndices.a4]) (_largeOneofRef as TestLargeOneof.A4) else A4Internal.DEFAULT
        set(value) { presenceMask.setExclusive(PresenceIndices.a4, PresenceIndices.a1, PresenceIndices.a5); _largeOneofRef = value }

    override fun clearA4() {
        if (presenceMask[PresenceIndices.a4]) clearLargeOneof()
    }

    override var a5: TestLargeOneof.A5
        get() = if (presenceMask[PresenceIndices.a5]) (_largeOneofRef as TestLargeOneof.A5) else A5Internal.DEFAULT
        set(value) { presenceMask.setExclusive(PresenceIndices.a5, PresenceIndices.a1, PresenceIndices.a5); _largeOneofRef = value }

    override fun clearA5() {
        if (presenceMask[PresenceIndices.a5]) clearLargeOneof()
    }

    private val _owner: TestLargeOneofInternal = this

    @InternalRpcApi
    val _presence: TestLargeOneofPresence = object : TestLargeOneofPresence, InternalPresenceObject {
        override val _message: TestLargeOneofInternal get() = _owner

        override val hasA1: Boolean get() = presenceMask[PresenceIndices.a1]

        override val hasA2: Boolean get() = presenceMask[PresenceIndices.a2]

        override val hasA3: Boolean get() = presenceMask[PresenceIndices.a3]

        override val hasA4: Boolean get() = presenceMask[PresenceIndices.a4]

        override val hasA5: Boolean get() = presenceMask[PresenceIndices.a5]
    }

    override fun hashCode(): Int {
        var result = when {
            presenceMask[PresenceIndices.a1] -> 1 * 31 + this.a1.hashCode()
            presenceMask[PresenceIndices.a2] -> 2 * 31 + this.a2.hashCode()
            presenceMask[PresenceIndices.a3] -> 3 * 31 + this.a3.hashCode()
            presenceMask[PresenceIndices.a4] -> 4 * 31 + this.a4.hashCode()
            presenceMask[PresenceIndices.a5] -> 5 * 31 + this.a5.hashCode()
            else -> 0
        }

        return result
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as TestLargeOneofInternal
        if (presenceMask != other.presenceMask) return false
        if (presenceMask[PresenceIndices.a1] && this.a1 != other.a1) return false
        if (presenceMask[PresenceIndices.a2] && this.a2 != other.a2) return false
        if (presenceMask[PresenceIndices.a3] && this.a3 != other.a3) return false
        if (presenceMask[PresenceIndices.a4] && this.a4 != other.a4) return false
        return !presenceMask[PresenceIndices.a5] || this.a5 == other.a5
    }

    override fun toString(): String {
        return asString()
    }

    fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val nextIndentString = " ".repeat(indent + 4)
        val builder = StringBuilder()
        builder.appendLine("TestLargeOneof(")
        if (presenceMask[PresenceIndices.a1]) {
            builder.appendLine("${nextIndentString}a1=${this.a1.asInternal().asString(indent = indent + 4)},")
        }

        if (presenceMask[PresenceIndices.a2]) {
            builder.appendLine("${nextIndentString}a2=${this.a2.asInternal().asString(indent = indent + 4)},")
        }

        if (presenceMask[PresenceIndices.a3]) {
            builder.appendLine("${nextIndentString}a3=${this.a3.asInternal().asString(indent = indent + 4)},")
        }

        if (presenceMask[PresenceIndices.a4]) {
            builder.appendLine("${nextIndentString}a4=${this.a4.asInternal().asString(indent = indent + 4)},")
        }

        if (presenceMask[PresenceIndices.a5]) {
            builder.appendLine("${nextIndentString}a5=${this.a5.asInternal().asString(indent = indent + 4)},")
        }

        builder.append("${indentString})")
        return builder.toString()
    }

    override fun copyInternal(): TestLargeOneofInternal {
        return copyInternal { }
    }

    @InternalRpcApi
    fun copyInternal(body: TestLargeOneofInternal.() -> Unit): TestLargeOneofInternal {
        val copy = TestLargeOneofInternal()
        if (presenceMask[PresenceIndices.a1]) {
            copy.a1 = this.a1.copy()
        }

        if (presenceMask[PresenceIndices.a2]) {
            copy.a2 = this.a2.copy()
        }

        if (presenceMask[PresenceIndices.a3]) {
            copy.a3 = this.a3.copy()
        }

        if (presenceMask[PresenceIndices.a4]) {
            copy.a4 = this.a4.copy()
        }

        if (presenceMask[PresenceIndices.a5]) {
            copy.a5 = this.a5.copy()
        }

        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    class A1Internal: TestLargeOneof.A1.Builder, InternalMessage(fieldsWithPresence = 0) {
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
            other as A1Internal
            return true
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val builder = StringBuilder()
            builder.appendLine("TestLargeOneof.A1(")
            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): A1Internal {
            return copyInternal { }
        }

        @InternalRpcApi
        fun copyInternal(body: A1Internal.() -> Unit): A1Internal {
            val copy = A1Internal()
            copy.apply(body)
            this._unknownFields.copyTo(copy._unknownFields)
            return copy
        }

        @InternalRpcApi
        object CODEC: ProtoMessageCodec<TestLargeOneof.A1, A1Internal>() {
            override fun asInternal(value: TestLargeOneof.A1): A1Internal {
                return value.asInternal()
            }

            override fun newInternal(): A1Internal {
                return A1Internal()
            }

            override fun encodeWith(
                message: A1Internal,
                encoder: WireEncoder,
                config: ProtoConfig?,
            ) {
                message.encodeWith(encoder, config)
            }

            override fun decodeWith(
                message: A1Internal,
                decoder: WireDecoder,
                config: ProtoConfig?,
            ) {
                A1Internal.decodeWith(message, decoder, config)
            }
        }

        @InternalRpcApi
        object MARSHALLER: ProtoGrpcMarshaller<TestLargeOneof.A1>(CODEC)

        @InternalRpcApi
        object DESCRIPTOR: ProtoDescriptor<TestLargeOneof.A1> {
            override val fullName: String = "protobuf_test_messages.editions.proto2.TestLargeOneof.A1"

            override val codec: ProtoMessageCodec<TestLargeOneof.A1, *> get() = CODEC
        }

        @InternalRpcApi
        companion object {
            val DEFAULT: TestLargeOneof.A1 by lazy { A1Internal() }
        }
    }

    @InternalRpcApi
    class A2Internal: TestLargeOneof.A2.Builder, InternalMessage(fieldsWithPresence = 0) {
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
            other as A2Internal
            return true
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val builder = StringBuilder()
            builder.appendLine("TestLargeOneof.A2(")
            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): A2Internal {
            return copyInternal { }
        }

        @InternalRpcApi
        fun copyInternal(body: A2Internal.() -> Unit): A2Internal {
            val copy = A2Internal()
            copy.apply(body)
            this._unknownFields.copyTo(copy._unknownFields)
            return copy
        }

        @InternalRpcApi
        object CODEC: ProtoMessageCodec<TestLargeOneof.A2, A2Internal>() {
            override fun asInternal(value: TestLargeOneof.A2): A2Internal {
                return value.asInternal()
            }

            override fun newInternal(): A2Internal {
                return A2Internal()
            }

            override fun encodeWith(
                message: A2Internal,
                encoder: WireEncoder,
                config: ProtoConfig?,
            ) {
                message.encodeWith(encoder, config)
            }

            override fun decodeWith(
                message: A2Internal,
                decoder: WireDecoder,
                config: ProtoConfig?,
            ) {
                A2Internal.decodeWith(message, decoder, config)
            }
        }

        @InternalRpcApi
        object MARSHALLER: ProtoGrpcMarshaller<TestLargeOneof.A2>(CODEC)

        @InternalRpcApi
        object DESCRIPTOR: ProtoDescriptor<TestLargeOneof.A2> {
            override val fullName: String = "protobuf_test_messages.editions.proto2.TestLargeOneof.A2"

            override val codec: ProtoMessageCodec<TestLargeOneof.A2, *> get() = CODEC
        }

        @InternalRpcApi
        companion object {
            val DEFAULT: TestLargeOneof.A2 by lazy { A2Internal() }
        }
    }

    @InternalRpcApi
    class A3Internal: TestLargeOneof.A3.Builder, InternalMessage(fieldsWithPresence = 0) {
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
            other as A3Internal
            return true
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val builder = StringBuilder()
            builder.appendLine("TestLargeOneof.A3(")
            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): A3Internal {
            return copyInternal { }
        }

        @InternalRpcApi
        fun copyInternal(body: A3Internal.() -> Unit): A3Internal {
            val copy = A3Internal()
            copy.apply(body)
            this._unknownFields.copyTo(copy._unknownFields)
            return copy
        }

        @InternalRpcApi
        object CODEC: ProtoMessageCodec<TestLargeOneof.A3, A3Internal>() {
            override fun asInternal(value: TestLargeOneof.A3): A3Internal {
                return value.asInternal()
            }

            override fun newInternal(): A3Internal {
                return A3Internal()
            }

            override fun encodeWith(
                message: A3Internal,
                encoder: WireEncoder,
                config: ProtoConfig?,
            ) {
                message.encodeWith(encoder, config)
            }

            override fun decodeWith(
                message: A3Internal,
                decoder: WireDecoder,
                config: ProtoConfig?,
            ) {
                A3Internal.decodeWith(message, decoder, config)
            }
        }

        @InternalRpcApi
        object MARSHALLER: ProtoGrpcMarshaller<TestLargeOneof.A3>(CODEC)

        @InternalRpcApi
        object DESCRIPTOR: ProtoDescriptor<TestLargeOneof.A3> {
            override val fullName: String = "protobuf_test_messages.editions.proto2.TestLargeOneof.A3"

            override val codec: ProtoMessageCodec<TestLargeOneof.A3, *> get() = CODEC
        }

        @InternalRpcApi
        companion object {
            val DEFAULT: TestLargeOneof.A3 by lazy { A3Internal() }
        }
    }

    @InternalRpcApi
    class A4Internal: TestLargeOneof.A4.Builder, InternalMessage(fieldsWithPresence = 0) {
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
            other as A4Internal
            return true
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val builder = StringBuilder()
            builder.appendLine("TestLargeOneof.A4(")
            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): A4Internal {
            return copyInternal { }
        }

        @InternalRpcApi
        fun copyInternal(body: A4Internal.() -> Unit): A4Internal {
            val copy = A4Internal()
            copy.apply(body)
            this._unknownFields.copyTo(copy._unknownFields)
            return copy
        }

        @InternalRpcApi
        object CODEC: ProtoMessageCodec<TestLargeOneof.A4, A4Internal>() {
            override fun asInternal(value: TestLargeOneof.A4): A4Internal {
                return value.asInternal()
            }

            override fun newInternal(): A4Internal {
                return A4Internal()
            }

            override fun encodeWith(
                message: A4Internal,
                encoder: WireEncoder,
                config: ProtoConfig?,
            ) {
                message.encodeWith(encoder, config)
            }

            override fun decodeWith(
                message: A4Internal,
                decoder: WireDecoder,
                config: ProtoConfig?,
            ) {
                A4Internal.decodeWith(message, decoder, config)
            }
        }

        @InternalRpcApi
        object MARSHALLER: ProtoGrpcMarshaller<TestLargeOneof.A4>(CODEC)

        @InternalRpcApi
        object DESCRIPTOR: ProtoDescriptor<TestLargeOneof.A4> {
            override val fullName: String = "protobuf_test_messages.editions.proto2.TestLargeOneof.A4"

            override val codec: ProtoMessageCodec<TestLargeOneof.A4, *> get() = CODEC
        }

        @InternalRpcApi
        companion object {
            val DEFAULT: TestLargeOneof.A4 by lazy { A4Internal() }
        }
    }

    @InternalRpcApi
    class A5Internal: TestLargeOneof.A5.Builder, InternalMessage(fieldsWithPresence = 0) {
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
            other as A5Internal
            return true
        }

        override fun toString(): String {
            return asString()
        }

        fun asString(indent: Int = 0): String {
            val indentString = " ".repeat(indent)
            val builder = StringBuilder()
            builder.appendLine("TestLargeOneof.A5(")
            builder.append("${indentString})")
            return builder.toString()
        }

        override fun copyInternal(): A5Internal {
            return copyInternal { }
        }

        @InternalRpcApi
        fun copyInternal(body: A5Internal.() -> Unit): A5Internal {
            val copy = A5Internal()
            copy.apply(body)
            this._unknownFields.copyTo(copy._unknownFields)
            return copy
        }

        @InternalRpcApi
        object CODEC: ProtoMessageCodec<TestLargeOneof.A5, A5Internal>() {
            override fun asInternal(value: TestLargeOneof.A5): A5Internal {
                return value.asInternal()
            }

            override fun newInternal(): A5Internal {
                return A5Internal()
            }

            override fun encodeWith(
                message: A5Internal,
                encoder: WireEncoder,
                config: ProtoConfig?,
            ) {
                message.encodeWith(encoder, config)
            }

            override fun decodeWith(
                message: A5Internal,
                decoder: WireDecoder,
                config: ProtoConfig?,
            ) {
                A5Internal.decodeWith(message, decoder, config)
            }
        }

        @InternalRpcApi
        object MARSHALLER: ProtoGrpcMarshaller<TestLargeOneof.A5>(CODEC)

        @InternalRpcApi
        object DESCRIPTOR: ProtoDescriptor<TestLargeOneof.A5> {
            override val fullName: String = "protobuf_test_messages.editions.proto2.TestLargeOneof.A5"

            override val codec: ProtoMessageCodec<TestLargeOneof.A5, *> get() = CODEC
        }

        @InternalRpcApi
        companion object {
            val DEFAULT: TestLargeOneof.A5 by lazy { A5Internal() }
        }
    }

    @InternalRpcApi
    object CODEC: ProtoMessageCodec<TestLargeOneof, TestLargeOneofInternal>() {
        override fun asInternal(value: TestLargeOneof): TestLargeOneofInternal {
            return value.asInternal()
        }

        override fun newInternal(): TestLargeOneofInternal {
            return TestLargeOneofInternal()
        }

        override fun encodeWith(
            message: TestLargeOneofInternal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        override fun decodeWith(
            message: TestLargeOneofInternal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            TestLargeOneofInternal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    object MARSHALLER: ProtoGrpcMarshaller<TestLargeOneof>(CODEC)

    @InternalRpcApi
    object DESCRIPTOR: ProtoDescriptor<TestLargeOneof> {
        override val fullName: String = "protobuf_test_messages.editions.proto2.TestLargeOneof"

        override val codec: ProtoMessageCodec<TestLargeOneof, *> get() = CODEC
    }

    @InternalRpcApi
    companion object {
        val DEFAULT: TestLargeOneof by lazy { TestLargeOneofInternal() }
    }
}

private object TestAllTypesProto2InternalTags {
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
    const val MAP_INT32_BOOL: Int = (104 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val MAP_INT32_FLOAT: Int = (66 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val MAP_INT32_DOUBLE: Int = (67 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val MAP_INT32_NESTED_MESSAGE: Int = (103 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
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
    const val DATA: Int = (201 shl WireTag.TYPE_BITS) or WireType.START_GROUP
    const val MULTIWORDGROUPFIELD: Int = (204 shl WireTag.TYPE_BITS) or WireType.START_GROUP
    const val DEFAULT_INT32: Int = (241 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val DEFAULT_INT64: Int = (242 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val DEFAULT_UINT32: Int = (243 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val DEFAULT_UINT64: Int = (244 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val DEFAULT_SINT32: Int = (245 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val DEFAULT_SINT64: Int = (246 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val DEFAULT_FIXED32: Int = (247 shl WireTag.TYPE_BITS) or WireType.FIXED32
    const val DEFAULT_FIXED64: Int = (248 shl WireTag.TYPE_BITS) or WireType.FIXED64
    const val DEFAULT_SFIXED32: Int = (249 shl WireTag.TYPE_BITS) or WireType.FIXED32
    const val DEFAULT_SFIXED64: Int = (250 shl WireTag.TYPE_BITS) or WireType.FIXED64
    const val DEFAULT_FLOAT: Int = (251 shl WireTag.TYPE_BITS) or WireType.FIXED32
    const val DEFAULT_DOUBLE: Int = (252 shl WireTag.TYPE_BITS) or WireType.FIXED64
    const val DEFAULT_BOOL: Int = (253 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val DEFAULT_STRING: Int = (254 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val DEFAULT_BYTES: Int = (255 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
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
    const val MESSAGE_SET_CORRECT: Int = (500 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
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

    object MapInt32BoolEntryInternalTags {
        const val KEY: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
        const val VALUE: Int = (2 shl WireTag.TYPE_BITS) or WireType.VARINT
    }

    object MapInt32FloatEntryInternalTags {
        const val KEY: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
        const val VALUE: Int = (2 shl WireTag.TYPE_BITS) or WireType.FIXED32
    }

    object MapInt32DoubleEntryInternalTags {
        const val KEY: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
        const val VALUE: Int = (2 shl WireTag.TYPE_BITS) or WireType.FIXED64
    }

    object MapInt32NestedMessageEntryInternalTags {
        const val KEY: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
        const val VALUE: Int = (2 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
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

    object DataInternalTags {
        const val GROUP_INT32: Int = (202 shl WireTag.TYPE_BITS) or WireType.VARINT
        const val GROUP_UINT32: Int = (203 shl WireTag.TYPE_BITS) or WireType.VARINT
    }

    object MultiWordGroupFieldInternalTags {
        const val GROUP_INT32: Int = (205 shl WireTag.TYPE_BITS) or WireType.VARINT
        const val GROUP_UINT32: Int = (206 shl WireTag.TYPE_BITS) or WireType.VARINT
    }

    object MessageSetCorrectInternalTags

    object MessageSetCorrectExtension1InternalTags {
        const val STR: Int = (25 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    }

    object MessageSetCorrectExtension2InternalTags {
        const val I: Int = (9 shl WireTag.TYPE_BITS) or WireType.VARINT
        const val SUB_MSG: Int = (10 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    }

    object ExtensionWithOneofInternalTags {
        const val A: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
        const val B: Int = (2 shl WireTag.TYPE_BITS) or WireType.VARINT
    }
}

private object ForeignMessageProto2InternalTags {
    const val C: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
}

private object GroupFieldInternalTags {
    const val GROUP_INT32: Int = (122 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val GROUP_UINT32: Int = (123 shl WireTag.TYPE_BITS) or WireType.VARINT
}

private object UnknownToTestAllTypesInternalTags {
    const val OPTIONAL_INT32: Int = (1001 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val OPTIONAL_STRING: Int = (1002 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val NESTED_MESSAGE: Int = (1003 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val OPTIONALGROUP: Int = (1004 shl WireTag.TYPE_BITS) or WireType.START_GROUP
    const val OPTIONAL_BOOL: Int = (1006 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val REPEATED_INT32: Int = (1011 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val REPEATED_INT32_PACKED: Int = (1011 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    object OptionalGroupInternalTags {
        const val A: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
    }
}

private object NullHypothesisProto2InternalTags

private object EnumOnlyProto2InternalTags

private object OneStringProto2InternalTags {
    const val DATA: Int = (1 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
}

private object ProtoWithKeywordsInternalTags {
    const val INLINE: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val CONCEPT: Int = (2 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REQUIRES: Int = (3 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
}

private object TestAllRequiredTypesProto2InternalTags {
    const val REQUIRED_INT32: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val REQUIRED_INT64: Int = (2 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val REQUIRED_UINT32: Int = (3 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val REQUIRED_UINT64: Int = (4 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val REQUIRED_SINT32: Int = (5 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val REQUIRED_SINT64: Int = (6 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val REQUIRED_FIXED32: Int = (7 shl WireTag.TYPE_BITS) or WireType.FIXED32
    const val REQUIRED_FIXED64: Int = (8 shl WireTag.TYPE_BITS) or WireType.FIXED64
    const val REQUIRED_SFIXED32: Int = (9 shl WireTag.TYPE_BITS) or WireType.FIXED32
    const val REQUIRED_SFIXED64: Int = (10 shl WireTag.TYPE_BITS) or WireType.FIXED64
    const val REQUIRED_FLOAT: Int = (11 shl WireTag.TYPE_BITS) or WireType.FIXED32
    const val REQUIRED_DOUBLE: Int = (12 shl WireTag.TYPE_BITS) or WireType.FIXED64
    const val REQUIRED_BOOL: Int = (13 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val REQUIRED_STRING: Int = (14 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REQUIRED_BYTES: Int = (15 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REQUIRED_NESTED_MESSAGE: Int = (18 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REQUIRED_FOREIGN_MESSAGE: Int = (19 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REQUIRED_NESTED_ENUM: Int = (21 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val REQUIRED_FOREIGN_ENUM: Int = (22 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val REQUIRED_STRING_PIECE: Int = (24 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val REQUIRED_CORD: Int = (25 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val RECURSIVE_MESSAGE: Int = (27 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val OPTIONAL_RECURSIVE_MESSAGE: Int = (28 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val DATA: Int = (201 shl WireTag.TYPE_BITS) or WireType.START_GROUP
    const val DEFAULT_INT32: Int = (241 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val DEFAULT_INT64: Int = (242 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val DEFAULT_UINT32: Int = (243 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val DEFAULT_UINT64: Int = (244 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val DEFAULT_SINT32: Int = (245 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val DEFAULT_SINT64: Int = (246 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val DEFAULT_FIXED32: Int = (247 shl WireTag.TYPE_BITS) or WireType.FIXED32
    const val DEFAULT_FIXED64: Int = (248 shl WireTag.TYPE_BITS) or WireType.FIXED64
    const val DEFAULT_SFIXED32: Int = (249 shl WireTag.TYPE_BITS) or WireType.FIXED32
    const val DEFAULT_SFIXED64: Int = (250 shl WireTag.TYPE_BITS) or WireType.FIXED64
    const val DEFAULT_FLOAT: Int = (251 shl WireTag.TYPE_BITS) or WireType.FIXED32
    const val DEFAULT_DOUBLE: Int = (252 shl WireTag.TYPE_BITS) or WireType.FIXED64
    const val DEFAULT_BOOL: Int = (253 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val DEFAULT_STRING: Int = (254 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val DEFAULT_BYTES: Int = (255 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    object NestedMessageInternalTags {
        const val A: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
        const val CORECURSIVE: Int = (2 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
        const val OPTIONAL_CORECURSIVE: Int = (3 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    }

    object DataInternalTags {
        const val GROUP_INT32: Int = (202 shl WireTag.TYPE_BITS) or WireType.VARINT
        const val GROUP_UINT32: Int = (203 shl WireTag.TYPE_BITS) or WireType.VARINT
    }

    object MessageSetCorrectInternalTags

    object MessageSetCorrectExtension1InternalTags {
        const val STR: Int = (25 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    }

    object MessageSetCorrectExtension2InternalTags {
        const val I: Int = (9 shl WireTag.TYPE_BITS) or WireType.VARINT
    }
}

private object TestLargeOneofInternalTags {
    const val A1: Int = (1 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val A2: Int = (2 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val A3: Int = (3 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val A4: Int = (4 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val A5: Int = (5 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    object A1InternalTags

    object A2InternalTags

    object A3InternalTags

    object A4InternalTags

    object A5InternalTags
}

@InternalRpcApi
fun TestAllTypesProto2Internal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalInt32]) {
        encoder.writeInt32(fieldNr = 1, value = this.optionalInt32)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalInt64]) {
        encoder.writeInt64(fieldNr = 2, value = this.optionalInt64)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalUint32]) {
        encoder.writeUInt32(fieldNr = 3, value = this.optionalUint32)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalUint64]) {
        encoder.writeUInt64(fieldNr = 4, value = this.optionalUint64)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalSint32]) {
        encoder.writeSInt32(fieldNr = 5, value = this.optionalSint32)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalSint64]) {
        encoder.writeSInt64(fieldNr = 6, value = this.optionalSint64)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalFixed32]) {
        encoder.writeFixed32(fieldNr = 7, value = this.optionalFixed32)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalFixed64]) {
        encoder.writeFixed64(fieldNr = 8, value = this.optionalFixed64)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalSfixed32]) {
        encoder.writeSFixed32(fieldNr = 9, value = this.optionalSfixed32)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalSfixed64]) {
        encoder.writeSFixed64(fieldNr = 10, value = this.optionalSfixed64)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalFloat]) {
        encoder.writeFloat(fieldNr = 11, value = this.optionalFloat)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalDouble]) {
        encoder.writeDouble(fieldNr = 12, value = this.optionalDouble)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalBool]) {
        encoder.writeBool(fieldNr = 13, value = this.optionalBool)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalString]) {
        encoder.writeString(fieldNr = 14, value = this.optionalString)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalBytes]) {
        encoder.writeBytes(fieldNr = 15, value = this.optionalBytes)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalNestedMessage]) {
        encoder.writeMessage(fieldNr = 18, value = this.optionalNestedMessage.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalForeignMessage]) {
        encoder.writeMessage(fieldNr = 19, value = this.optionalForeignMessage.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalNestedEnum]) {
        encoder.writeEnum(fieldNr = 21, value = this.optionalNestedEnum.number)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalForeignEnum]) {
        encoder.writeEnum(fieldNr = 22, value = this.optionalForeignEnum.number)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalStringPiece]) {
        encoder.writeString(fieldNr = 24, value = this.optionalStringPiece)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalCord]) {
        encoder.writeString(fieldNr = 25, value = this.optionalCord)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.recursiveMessage]) {
        encoder.writeMessage(fieldNr = 27, value = this.recursiveMessage.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (this.repeatedInt32.isNotEmpty()) {
        (this.repeatedInt32 as IntArrayList).forEachInt {
            encoder.writeInt32(31, it)
        }
    }

    if (this.repeatedInt64.isNotEmpty()) {
        (this.repeatedInt64 as LongArrayList).forEachLong {
            encoder.writeInt64(32, it)
        }
    }

    if (this.repeatedUint32.isNotEmpty()) {
        (this.repeatedUint32 as UIntArrayList).forEachUInt {
            encoder.writeUInt32(33, it)
        }
    }

    if (this.repeatedUint64.isNotEmpty()) {
        (this.repeatedUint64 as ULongArrayList).forEachULong {
            encoder.writeUInt64(34, it)
        }
    }

    if (this.repeatedSint32.isNotEmpty()) {
        (this.repeatedSint32 as IntArrayList).forEachInt {
            encoder.writeSInt32(35, it)
        }
    }

    if (this.repeatedSint64.isNotEmpty()) {
        (this.repeatedSint64 as LongArrayList).forEachLong {
            encoder.writeSInt64(36, it)
        }
    }

    if (this.repeatedFixed32.isNotEmpty()) {
        (this.repeatedFixed32 as UIntArrayList).forEachUInt {
            encoder.writeFixed32(37, it)
        }
    }

    if (this.repeatedFixed64.isNotEmpty()) {
        (this.repeatedFixed64 as ULongArrayList).forEachULong {
            encoder.writeFixed64(38, it)
        }
    }

    if (this.repeatedSfixed32.isNotEmpty()) {
        (this.repeatedSfixed32 as IntArrayList).forEachInt {
            encoder.writeSFixed32(39, it)
        }
    }

    if (this.repeatedSfixed64.isNotEmpty()) {
        (this.repeatedSfixed64 as LongArrayList).forEachLong {
            encoder.writeSFixed64(40, it)
        }
    }

    if (this.repeatedFloat.isNotEmpty()) {
        (this.repeatedFloat as FloatArrayList).forEachFloat {
            encoder.writeFloat(41, it)
        }
    }

    if (this.repeatedDouble.isNotEmpty()) {
        (this.repeatedDouble as DoubleArrayList).forEachDouble {
            encoder.writeDouble(42, it)
        }
    }

    if (this.repeatedBool.isNotEmpty()) {
        (this.repeatedBool as BooleanArrayList).forEachBoolean {
            encoder.writeBool(43, it)
        }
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
        this.repeatedNestedEnum.forEach {
            encoder.writeEnum(51, it.number)
        }
    }

    if (this.repeatedForeignEnum.isNotEmpty()) {
        this.repeatedForeignEnum.forEach {
            encoder.writeEnum(52, it.number)
        }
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
            TestAllTypesProto2Internal.MapInt32Int32EntryInternal().apply {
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
            TestAllTypesProto2Internal.MapInt64Int64EntryInternal().apply {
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
            TestAllTypesProto2Internal.MapUint32Uint32EntryInternal().apply {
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
            TestAllTypesProto2Internal.MapUint64Uint64EntryInternal().apply {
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
            TestAllTypesProto2Internal.MapSint32Sint32EntryInternal().apply {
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
            TestAllTypesProto2Internal.MapSint64Sint64EntryInternal().apply {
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
            TestAllTypesProto2Internal.MapFixed32Fixed32EntryInternal().apply {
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
            TestAllTypesProto2Internal.MapFixed64Fixed64EntryInternal().apply {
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
            TestAllTypesProto2Internal.MapSfixed32Sfixed32EntryInternal().apply {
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
            TestAllTypesProto2Internal.MapSfixed64Sfixed64EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            .also { entry ->
                encoder.writeMessage(fieldNr = 65, value = entry.asInternal()) { encoder -> encodeWith(encoder, config) }
            }
        }
    }

    if (this.mapInt32Bool.isNotEmpty()) {
        this.mapInt32Bool.forEach { kEntry ->
            TestAllTypesProto2Internal.MapInt32BoolEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            .also { entry ->
                encoder.writeMessage(fieldNr = 104, value = entry.asInternal()) { encoder -> encodeWith(encoder, config) }
            }
        }
    }

    if (this.mapInt32Float.isNotEmpty()) {
        this.mapInt32Float.forEach { kEntry ->
            TestAllTypesProto2Internal.MapInt32FloatEntryInternal().apply {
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
            TestAllTypesProto2Internal.MapInt32DoubleEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            .also { entry ->
                encoder.writeMessage(fieldNr = 67, value = entry.asInternal()) { encoder -> encodeWith(encoder, config) }
            }
        }
    }

    if (this.mapInt32NestedMessage.isNotEmpty()) {
        this.mapInt32NestedMessage.forEach { kEntry ->
            TestAllTypesProto2Internal.MapInt32NestedMessageEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            .also { entry ->
                encoder.writeMessage(fieldNr = 103, value = entry.asInternal()) { encoder -> encodeWith(encoder, config) }
            }
        }
    }

    if (this.mapBoolBool.isNotEmpty()) {
        this.mapBoolBool.forEach { kEntry ->
            TestAllTypesProto2Internal.MapBoolBoolEntryInternal().apply {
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
            TestAllTypesProto2Internal.MapStringStringEntryInternal().apply {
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
            TestAllTypesProto2Internal.MapStringBytesEntryInternal().apply {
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
            TestAllTypesProto2Internal.MapStringNestedMessageEntryInternal().apply {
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
            TestAllTypesProto2Internal.MapStringForeignMessageEntryInternal().apply {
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
            TestAllTypesProto2Internal.MapStringNestedEnumEntryInternal().apply {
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
            TestAllTypesProto2Internal.MapStringForeignEnumEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            .also { entry ->
                encoder.writeMessage(fieldNr = 74, value = entry.asInternal()) { encoder -> encodeWith(encoder, config) }
            }
        }
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.oneofUint32]) {
        encoder.writeUInt32(fieldNr = 111, value = this.oneofUint32)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.oneofNestedMessage]) {
        encoder.writeMessage(fieldNr = 112, value = this.oneofNestedMessage.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.oneofString]) {
        encoder.writeString(fieldNr = 113, value = this.oneofString)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.oneofBytes]) {
        encoder.writeBytes(fieldNr = 114, value = this.oneofBytes)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.oneofBool]) {
        encoder.writeBool(fieldNr = 115, value = this.oneofBool)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.oneofUint64]) {
        encoder.writeUInt64(fieldNr = 116, value = this.oneofUint64)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.oneofFloat]) {
        encoder.writeFloat(fieldNr = 117, value = this.oneofFloat)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.oneofDouble]) {
        encoder.writeDouble(fieldNr = 118, value = this.oneofDouble)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.oneofEnum]) {
        encoder.writeEnum(fieldNr = 119, value = this.oneofEnum.number)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.data]) {
        encoder.writeGroupMessage(fieldNr = 201, value = this.data.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.multiwordgroupfield]) {
        encoder.writeGroupMessage(fieldNr = 204, value = this.multiwordgroupfield.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.defaultInt32]) {
        encoder.writeInt32(fieldNr = 241, value = this.defaultInt32)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.defaultInt64]) {
        encoder.writeInt64(fieldNr = 242, value = this.defaultInt64)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.defaultUint32]) {
        encoder.writeUInt32(fieldNr = 243, value = this.defaultUint32)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.defaultUint64]) {
        encoder.writeUInt64(fieldNr = 244, value = this.defaultUint64)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.defaultSint32]) {
        encoder.writeSInt32(fieldNr = 245, value = this.defaultSint32)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.defaultSint64]) {
        encoder.writeSInt64(fieldNr = 246, value = this.defaultSint64)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.defaultFixed32]) {
        encoder.writeFixed32(fieldNr = 247, value = this.defaultFixed32)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.defaultFixed64]) {
        encoder.writeFixed64(fieldNr = 248, value = this.defaultFixed64)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.defaultSfixed32]) {
        encoder.writeSFixed32(fieldNr = 249, value = this.defaultSfixed32)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.defaultSfixed64]) {
        encoder.writeSFixed64(fieldNr = 250, value = this.defaultSfixed64)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.defaultFloat]) {
        encoder.writeFloat(fieldNr = 251, value = this.defaultFloat)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.defaultDouble]) {
        encoder.writeDouble(fieldNr = 252, value = this.defaultDouble)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.defaultBool]) {
        encoder.writeBool(fieldNr = 253, value = this.defaultBool)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.defaultString]) {
        encoder.writeString(fieldNr = 254, value = this.defaultString)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.defaultBytes]) {
        encoder.writeBytes(fieldNr = 255, value = this.defaultBytes)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.fieldname1]) {
        encoder.writeInt32(fieldNr = 401, value = this.fieldname1)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.fieldName2]) {
        encoder.writeInt32(fieldNr = 402, value = this.fieldName2)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices._fieldName3]) {
        encoder.writeInt32(fieldNr = 403, value = this._fieldName3)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.fieldName4_]) {
        encoder.writeInt32(fieldNr = 404, value = this.fieldName4_)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.field0name5]) {
        encoder.writeInt32(fieldNr = 405, value = this.field0name5)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.field0Name6]) {
        encoder.writeInt32(fieldNr = 406, value = this.field0Name6)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.fieldName7]) {
        encoder.writeInt32(fieldNr = 407, value = this.fieldName7)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.fieldName8]) {
        encoder.writeInt32(fieldNr = 408, value = this.fieldName8)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.fieldName9]) {
        encoder.writeInt32(fieldNr = 409, value = this.fieldName9)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.fieldName10]) {
        encoder.writeInt32(fieldNr = 410, value = this.fieldName10)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.fieldNAME11]) {
        encoder.writeInt32(fieldNr = 411, value = this.fieldNAME11)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.fieldName12]) {
        encoder.writeInt32(fieldNr = 412, value = this.fieldName12)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.__fieldName13]) {
        encoder.writeInt32(fieldNr = 413, value = this.__fieldName13)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.__fieldName14]) {
        encoder.writeInt32(fieldNr = 414, value = this.__fieldName14)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.fieldName15]) {
        encoder.writeInt32(fieldNr = 415, value = this.fieldName15)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.fieldName16]) {
        encoder.writeInt32(fieldNr = 416, value = this.fieldName16)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.fieldName17__]) {
        encoder.writeInt32(fieldNr = 417, value = this.fieldName17__)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.fieldName18__]) {
        encoder.writeInt32(fieldNr = 418, value = this.fieldName18__)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.messageSetCorrect]) {
        encoder.writeMessage(fieldNr = 500, value = this.messageSetCorrect.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllTypesProto2Internal.Companion.decodeWith(
    msg: TestAllTypesProto2Internal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    val knownExtensions = config?.extensionRegistry?.getAllExtensionsForMessage(TestAllTypesProto2::class) ?: emptyMap()
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto2InternalTags.OPTIONAL_INT32 -> {
                msg.optionalInt32 = decoder.readInt32()
            }
            TestAllTypesProto2InternalTags.OPTIONAL_INT64 -> {
                msg.optionalInt64 = decoder.readInt64()
            }
            TestAllTypesProto2InternalTags.OPTIONAL_UINT32 -> {
                msg.optionalUint32 = decoder.readUInt32()
            }
            TestAllTypesProto2InternalTags.OPTIONAL_UINT64 -> {
                msg.optionalUint64 = decoder.readUInt64()
            }
            TestAllTypesProto2InternalTags.OPTIONAL_SINT32 -> {
                msg.optionalSint32 = decoder.readSInt32()
            }
            TestAllTypesProto2InternalTags.OPTIONAL_SINT64 -> {
                msg.optionalSint64 = decoder.readSInt64()
            }
            TestAllTypesProto2InternalTags.OPTIONAL_FIXED32 -> {
                msg.optionalFixed32 = decoder.readFixed32()
            }
            TestAllTypesProto2InternalTags.OPTIONAL_FIXED64 -> {
                msg.optionalFixed64 = decoder.readFixed64()
            }
            TestAllTypesProto2InternalTags.OPTIONAL_SFIXED32 -> {
                msg.optionalSfixed32 = decoder.readSFixed32()
            }
            TestAllTypesProto2InternalTags.OPTIONAL_SFIXED64 -> {
                msg.optionalSfixed64 = decoder.readSFixed64()
            }
            TestAllTypesProto2InternalTags.OPTIONAL_FLOAT -> {
                msg.optionalFloat = decoder.readFloat()
            }
            TestAllTypesProto2InternalTags.OPTIONAL_DOUBLE -> {
                msg.optionalDouble = decoder.readDouble()
            }
            TestAllTypesProto2InternalTags.OPTIONAL_BOOL -> {
                msg.optionalBool = decoder.readBool()
            }
            TestAllTypesProto2InternalTags.OPTIONAL_STRING -> {
                msg.optionalString = decoder.readString()
            }
            TestAllTypesProto2InternalTags.OPTIONAL_BYTES -> {
                msg.optionalBytes = decoder.readBytes()
            }
            TestAllTypesProto2InternalTags.OPTIONAL_NESTED_MESSAGE -> {
                val target = msg.__optionalNestedMessageDelegate.getOrCreate(msg) { TestAllTypesProto2Internal.NestedMessageInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.NestedMessageInternal.decodeWith(msg, decoder, config) }
            }
            TestAllTypesProto2InternalTags.OPTIONAL_FOREIGN_MESSAGE -> {
                val target = msg.__optionalForeignMessageDelegate.getOrCreate(msg) { ForeignMessageProto2Internal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> ForeignMessageProto2Internal.decodeWith(msg, decoder, config) }
            }
            TestAllTypesProto2InternalTags.OPTIONAL_NESTED_ENUM -> {
                msg.optionalNestedEnum = TestAllTypesProto2.NestedEnum.fromNumber(decoder.readEnum())
            }
            TestAllTypesProto2InternalTags.OPTIONAL_FOREIGN_ENUM -> {
                msg.optionalForeignEnum = ForeignEnumProto2.fromNumber(decoder.readEnum())
            }
            TestAllTypesProto2InternalTags.OPTIONAL_STRING_PIECE -> {
                msg.optionalStringPiece = decoder.readString()
            }
            TestAllTypesProto2InternalTags.OPTIONAL_CORD -> {
                msg.optionalCord = decoder.readString()
            }
            TestAllTypesProto2InternalTags.RECURSIVE_MESSAGE -> {
                val target = msg.__recursiveMessageDelegate.getOrCreate(msg) { TestAllTypesProto2Internal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.decodeWith(msg, decoder, config) }
            }
            TestAllTypesProto2InternalTags.REPEATED_INT32_PACKED -> {
                val target = msg.__repeatedInt32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                decoder.readPackedInt32(target)
            }
            TestAllTypesProto2InternalTags.REPEATED_INT32 -> {
                val target = msg.__repeatedInt32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                val elem = decoder.readInt32()
                target.addInt(elem)
            }
            TestAllTypesProto2InternalTags.REPEATED_INT64_PACKED -> {
                val target = msg.__repeatedInt64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                decoder.readPackedInt64(target)
            }
            TestAllTypesProto2InternalTags.REPEATED_INT64 -> {
                val target = msg.__repeatedInt64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                val elem = decoder.readInt64()
                target.addLong(elem)
            }
            TestAllTypesProto2InternalTags.REPEATED_UINT32_PACKED -> {
                val target = msg.__repeatedUint32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                decoder.readPackedUInt32(target)
            }
            TestAllTypesProto2InternalTags.REPEATED_UINT32 -> {
                val target = msg.__repeatedUint32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                val elem = decoder.readUInt32()
                target.addUInt(elem)
            }
            TestAllTypesProto2InternalTags.REPEATED_UINT64_PACKED -> {
                val target = msg.__repeatedUint64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                decoder.readPackedUInt64(target)
            }
            TestAllTypesProto2InternalTags.REPEATED_UINT64 -> {
                val target = msg.__repeatedUint64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                val elem = decoder.readUInt64()
                target.addULong(elem)
            }
            TestAllTypesProto2InternalTags.REPEATED_SINT32_PACKED -> {
                val target = msg.__repeatedSint32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                decoder.readPackedSInt32(target)
            }
            TestAllTypesProto2InternalTags.REPEATED_SINT32 -> {
                val target = msg.__repeatedSint32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                val elem = decoder.readSInt32()
                target.addInt(elem)
            }
            TestAllTypesProto2InternalTags.REPEATED_SINT64_PACKED -> {
                val target = msg.__repeatedSint64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                decoder.readPackedSInt64(target)
            }
            TestAllTypesProto2InternalTags.REPEATED_SINT64 -> {
                val target = msg.__repeatedSint64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                val elem = decoder.readSInt64()
                target.addLong(elem)
            }
            TestAllTypesProto2InternalTags.REPEATED_FIXED32_PACKED -> {
                val target = msg.__repeatedFixed32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                decoder.readPackedFixed32(target)
            }
            TestAllTypesProto2InternalTags.REPEATED_FIXED32 -> {
                val target = msg.__repeatedFixed32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                val elem = decoder.readFixed32()
                target.addUInt(elem)
            }
            TestAllTypesProto2InternalTags.REPEATED_FIXED64_PACKED -> {
                val target = msg.__repeatedFixed64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                decoder.readPackedFixed64(target)
            }
            TestAllTypesProto2InternalTags.REPEATED_FIXED64 -> {
                val target = msg.__repeatedFixed64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                val elem = decoder.readFixed64()
                target.addULong(elem)
            }
            TestAllTypesProto2InternalTags.REPEATED_SFIXED32_PACKED -> {
                val target = msg.__repeatedSfixed32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                decoder.readPackedSFixed32(target)
            }
            TestAllTypesProto2InternalTags.REPEATED_SFIXED32 -> {
                val target = msg.__repeatedSfixed32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                val elem = decoder.readSFixed32()
                target.addInt(elem)
            }
            TestAllTypesProto2InternalTags.REPEATED_SFIXED64_PACKED -> {
                val target = msg.__repeatedSfixed64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                decoder.readPackedSFixed64(target)
            }
            TestAllTypesProto2InternalTags.REPEATED_SFIXED64 -> {
                val target = msg.__repeatedSfixed64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                val elem = decoder.readSFixed64()
                target.addLong(elem)
            }
            TestAllTypesProto2InternalTags.REPEATED_FLOAT_PACKED -> {
                val target = msg.__repeatedFloatDelegate.getOrCreate(msg) { FloatArrayList() } as FloatArrayList
                decoder.readPackedFloat(target)
            }
            TestAllTypesProto2InternalTags.REPEATED_FLOAT -> {
                val target = msg.__repeatedFloatDelegate.getOrCreate(msg) { FloatArrayList() } as FloatArrayList
                val elem = decoder.readFloat()
                target.addFloat(elem)
            }
            TestAllTypesProto2InternalTags.REPEATED_DOUBLE_PACKED -> {
                val target = msg.__repeatedDoubleDelegate.getOrCreate(msg) { DoubleArrayList() } as DoubleArrayList
                decoder.readPackedDouble(target)
            }
            TestAllTypesProto2InternalTags.REPEATED_DOUBLE -> {
                val target = msg.__repeatedDoubleDelegate.getOrCreate(msg) { DoubleArrayList() } as DoubleArrayList
                val elem = decoder.readDouble()
                target.addDouble(elem)
            }
            TestAllTypesProto2InternalTags.REPEATED_BOOL_PACKED -> {
                val target = msg.__repeatedBoolDelegate.getOrCreate(msg) { BooleanArrayList() } as BooleanArrayList
                decoder.readPackedBool(target)
            }
            TestAllTypesProto2InternalTags.REPEATED_BOOL -> {
                val target = msg.__repeatedBoolDelegate.getOrCreate(msg) { BooleanArrayList() } as BooleanArrayList
                val elem = decoder.readBool()
                target.addBoolean(elem)
            }
            TestAllTypesProto2InternalTags.REPEATED_STRING -> {
                val target = msg.__repeatedStringDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = decoder.readString()
                target.add(elem)
            }
            TestAllTypesProto2InternalTags.REPEATED_BYTES -> {
                val target = msg.__repeatedBytesDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = decoder.readBytes()
                target.add(elem)
            }
            TestAllTypesProto2InternalTags.REPEATED_NESTED_MESSAGE -> {
                val target = msg.__repeatedNestedMessageDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = TestAllTypesProto2Internal.NestedMessageInternal()
                decoder.readMessage(elem.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.NestedMessageInternal.decodeWith(msg, decoder, config) }
                target.add(elem)
            }
            TestAllTypesProto2InternalTags.REPEATED_FOREIGN_MESSAGE -> {
                val target = msg.__repeatedForeignMessageDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = ForeignMessageProto2Internal()
                decoder.readMessage(elem.asInternal()) { msg, decoder -> ForeignMessageProto2Internal.decodeWith(msg, decoder, config) }
                target.add(elem)
            }
            TestAllTypesProto2InternalTags.REPEATED_NESTED_ENUM_PACKED -> {
                val target = msg.__repeatedNestedEnumDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                decoder.readPackedEnum(target) { TestAllTypesProto2.NestedEnum.fromNumber(it) }
            }
            TestAllTypesProto2InternalTags.REPEATED_NESTED_ENUM -> {
                val target = msg.__repeatedNestedEnumDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = TestAllTypesProto2.NestedEnum.fromNumber(decoder.readEnum())
                target.add(elem)
            }
            TestAllTypesProto2InternalTags.REPEATED_FOREIGN_ENUM_PACKED -> {
                val target = msg.__repeatedForeignEnumDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                decoder.readPackedEnum(target) { ForeignEnumProto2.fromNumber(it) }
            }
            TestAllTypesProto2InternalTags.REPEATED_FOREIGN_ENUM -> {
                val target = msg.__repeatedForeignEnumDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = ForeignEnumProto2.fromNumber(decoder.readEnum())
                target.add(elem)
            }
            TestAllTypesProto2InternalTags.REPEATED_STRING_PIECE -> {
                val target = msg.__repeatedStringPieceDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = decoder.readString()
                target.add(elem)
            }
            TestAllTypesProto2InternalTags.REPEATED_CORD -> {
                val target = msg.__repeatedCordDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = decoder.readString()
                target.add(elem)
            }
            TestAllTypesProto2InternalTags.PACKED_INT32_PACKED -> {
                val target = msg.__packedInt32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                decoder.readPackedInt32(target)
            }
            TestAllTypesProto2InternalTags.PACKED_INT32 -> {
                val target = msg.__packedInt32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                val elem = decoder.readInt32()
                target.addInt(elem)
            }
            TestAllTypesProto2InternalTags.PACKED_INT64_PACKED -> {
                val target = msg.__packedInt64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                decoder.readPackedInt64(target)
            }
            TestAllTypesProto2InternalTags.PACKED_INT64 -> {
                val target = msg.__packedInt64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                val elem = decoder.readInt64()
                target.addLong(elem)
            }
            TestAllTypesProto2InternalTags.PACKED_UINT32_PACKED -> {
                val target = msg.__packedUint32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                decoder.readPackedUInt32(target)
            }
            TestAllTypesProto2InternalTags.PACKED_UINT32 -> {
                val target = msg.__packedUint32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                val elem = decoder.readUInt32()
                target.addUInt(elem)
            }
            TestAllTypesProto2InternalTags.PACKED_UINT64_PACKED -> {
                val target = msg.__packedUint64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                decoder.readPackedUInt64(target)
            }
            TestAllTypesProto2InternalTags.PACKED_UINT64 -> {
                val target = msg.__packedUint64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                val elem = decoder.readUInt64()
                target.addULong(elem)
            }
            TestAllTypesProto2InternalTags.PACKED_SINT32_PACKED -> {
                val target = msg.__packedSint32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                decoder.readPackedSInt32(target)
            }
            TestAllTypesProto2InternalTags.PACKED_SINT32 -> {
                val target = msg.__packedSint32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                val elem = decoder.readSInt32()
                target.addInt(elem)
            }
            TestAllTypesProto2InternalTags.PACKED_SINT64_PACKED -> {
                val target = msg.__packedSint64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                decoder.readPackedSInt64(target)
            }
            TestAllTypesProto2InternalTags.PACKED_SINT64 -> {
                val target = msg.__packedSint64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                val elem = decoder.readSInt64()
                target.addLong(elem)
            }
            TestAllTypesProto2InternalTags.PACKED_FIXED32_PACKED -> {
                val target = msg.__packedFixed32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                decoder.readPackedFixed32(target)
            }
            TestAllTypesProto2InternalTags.PACKED_FIXED32 -> {
                val target = msg.__packedFixed32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                val elem = decoder.readFixed32()
                target.addUInt(elem)
            }
            TestAllTypesProto2InternalTags.PACKED_FIXED64_PACKED -> {
                val target = msg.__packedFixed64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                decoder.readPackedFixed64(target)
            }
            TestAllTypesProto2InternalTags.PACKED_FIXED64 -> {
                val target = msg.__packedFixed64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                val elem = decoder.readFixed64()
                target.addULong(elem)
            }
            TestAllTypesProto2InternalTags.PACKED_SFIXED32_PACKED -> {
                val target = msg.__packedSfixed32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                decoder.readPackedSFixed32(target)
            }
            TestAllTypesProto2InternalTags.PACKED_SFIXED32 -> {
                val target = msg.__packedSfixed32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                val elem = decoder.readSFixed32()
                target.addInt(elem)
            }
            TestAllTypesProto2InternalTags.PACKED_SFIXED64_PACKED -> {
                val target = msg.__packedSfixed64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                decoder.readPackedSFixed64(target)
            }
            TestAllTypesProto2InternalTags.PACKED_SFIXED64 -> {
                val target = msg.__packedSfixed64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                val elem = decoder.readSFixed64()
                target.addLong(elem)
            }
            TestAllTypesProto2InternalTags.PACKED_FLOAT_PACKED -> {
                val target = msg.__packedFloatDelegate.getOrCreate(msg) { FloatArrayList() } as FloatArrayList
                decoder.readPackedFloat(target)
            }
            TestAllTypesProto2InternalTags.PACKED_FLOAT -> {
                val target = msg.__packedFloatDelegate.getOrCreate(msg) { FloatArrayList() } as FloatArrayList
                val elem = decoder.readFloat()
                target.addFloat(elem)
            }
            TestAllTypesProto2InternalTags.PACKED_DOUBLE_PACKED -> {
                val target = msg.__packedDoubleDelegate.getOrCreate(msg) { DoubleArrayList() } as DoubleArrayList
                decoder.readPackedDouble(target)
            }
            TestAllTypesProto2InternalTags.PACKED_DOUBLE -> {
                val target = msg.__packedDoubleDelegate.getOrCreate(msg) { DoubleArrayList() } as DoubleArrayList
                val elem = decoder.readDouble()
                target.addDouble(elem)
            }
            TestAllTypesProto2InternalTags.PACKED_BOOL_PACKED -> {
                val target = msg.__packedBoolDelegate.getOrCreate(msg) { BooleanArrayList() } as BooleanArrayList
                decoder.readPackedBool(target)
            }
            TestAllTypesProto2InternalTags.PACKED_BOOL -> {
                val target = msg.__packedBoolDelegate.getOrCreate(msg) { BooleanArrayList() } as BooleanArrayList
                val elem = decoder.readBool()
                target.addBoolean(elem)
            }
            TestAllTypesProto2InternalTags.PACKED_NESTED_ENUM_PACKED -> {
                val target = msg.__packedNestedEnumDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                decoder.readPackedEnum(target) { TestAllTypesProto2.NestedEnum.fromNumber(it) }
            }
            TestAllTypesProto2InternalTags.PACKED_NESTED_ENUM -> {
                val target = msg.__packedNestedEnumDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = TestAllTypesProto2.NestedEnum.fromNumber(decoder.readEnum())
                target.add(elem)
            }
            TestAllTypesProto2InternalTags.UNPACKED_INT32_PACKED -> {
                val target = msg.__unpackedInt32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                decoder.readPackedInt32(target)
            }
            TestAllTypesProto2InternalTags.UNPACKED_INT32 -> {
                val target = msg.__unpackedInt32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                val elem = decoder.readInt32()
                target.addInt(elem)
            }
            TestAllTypesProto2InternalTags.UNPACKED_INT64_PACKED -> {
                val target = msg.__unpackedInt64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                decoder.readPackedInt64(target)
            }
            TestAllTypesProto2InternalTags.UNPACKED_INT64 -> {
                val target = msg.__unpackedInt64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                val elem = decoder.readInt64()
                target.addLong(elem)
            }
            TestAllTypesProto2InternalTags.UNPACKED_UINT32_PACKED -> {
                val target = msg.__unpackedUint32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                decoder.readPackedUInt32(target)
            }
            TestAllTypesProto2InternalTags.UNPACKED_UINT32 -> {
                val target = msg.__unpackedUint32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                val elem = decoder.readUInt32()
                target.addUInt(elem)
            }
            TestAllTypesProto2InternalTags.UNPACKED_UINT64_PACKED -> {
                val target = msg.__unpackedUint64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                decoder.readPackedUInt64(target)
            }
            TestAllTypesProto2InternalTags.UNPACKED_UINT64 -> {
                val target = msg.__unpackedUint64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                val elem = decoder.readUInt64()
                target.addULong(elem)
            }
            TestAllTypesProto2InternalTags.UNPACKED_SINT32_PACKED -> {
                val target = msg.__unpackedSint32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                decoder.readPackedSInt32(target)
            }
            TestAllTypesProto2InternalTags.UNPACKED_SINT32 -> {
                val target = msg.__unpackedSint32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                val elem = decoder.readSInt32()
                target.addInt(elem)
            }
            TestAllTypesProto2InternalTags.UNPACKED_SINT64_PACKED -> {
                val target = msg.__unpackedSint64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                decoder.readPackedSInt64(target)
            }
            TestAllTypesProto2InternalTags.UNPACKED_SINT64 -> {
                val target = msg.__unpackedSint64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                val elem = decoder.readSInt64()
                target.addLong(elem)
            }
            TestAllTypesProto2InternalTags.UNPACKED_FIXED32_PACKED -> {
                val target = msg.__unpackedFixed32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                decoder.readPackedFixed32(target)
            }
            TestAllTypesProto2InternalTags.UNPACKED_FIXED32 -> {
                val target = msg.__unpackedFixed32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                val elem = decoder.readFixed32()
                target.addUInt(elem)
            }
            TestAllTypesProto2InternalTags.UNPACKED_FIXED64_PACKED -> {
                val target = msg.__unpackedFixed64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                decoder.readPackedFixed64(target)
            }
            TestAllTypesProto2InternalTags.UNPACKED_FIXED64 -> {
                val target = msg.__unpackedFixed64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                val elem = decoder.readFixed64()
                target.addULong(elem)
            }
            TestAllTypesProto2InternalTags.UNPACKED_SFIXED32_PACKED -> {
                val target = msg.__unpackedSfixed32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                decoder.readPackedSFixed32(target)
            }
            TestAllTypesProto2InternalTags.UNPACKED_SFIXED32 -> {
                val target = msg.__unpackedSfixed32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                val elem = decoder.readSFixed32()
                target.addInt(elem)
            }
            TestAllTypesProto2InternalTags.UNPACKED_SFIXED64_PACKED -> {
                val target = msg.__unpackedSfixed64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                decoder.readPackedSFixed64(target)
            }
            TestAllTypesProto2InternalTags.UNPACKED_SFIXED64 -> {
                val target = msg.__unpackedSfixed64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                val elem = decoder.readSFixed64()
                target.addLong(elem)
            }
            TestAllTypesProto2InternalTags.UNPACKED_FLOAT_PACKED -> {
                val target = msg.__unpackedFloatDelegate.getOrCreate(msg) { FloatArrayList() } as FloatArrayList
                decoder.readPackedFloat(target)
            }
            TestAllTypesProto2InternalTags.UNPACKED_FLOAT -> {
                val target = msg.__unpackedFloatDelegate.getOrCreate(msg) { FloatArrayList() } as FloatArrayList
                val elem = decoder.readFloat()
                target.addFloat(elem)
            }
            TestAllTypesProto2InternalTags.UNPACKED_DOUBLE_PACKED -> {
                val target = msg.__unpackedDoubleDelegate.getOrCreate(msg) { DoubleArrayList() } as DoubleArrayList
                decoder.readPackedDouble(target)
            }
            TestAllTypesProto2InternalTags.UNPACKED_DOUBLE -> {
                val target = msg.__unpackedDoubleDelegate.getOrCreate(msg) { DoubleArrayList() } as DoubleArrayList
                val elem = decoder.readDouble()
                target.addDouble(elem)
            }
            TestAllTypesProto2InternalTags.UNPACKED_BOOL_PACKED -> {
                val target = msg.__unpackedBoolDelegate.getOrCreate(msg) { BooleanArrayList() } as BooleanArrayList
                decoder.readPackedBool(target)
            }
            TestAllTypesProto2InternalTags.UNPACKED_BOOL -> {
                val target = msg.__unpackedBoolDelegate.getOrCreate(msg) { BooleanArrayList() } as BooleanArrayList
                val elem = decoder.readBool()
                target.addBoolean(elem)
            }
            TestAllTypesProto2InternalTags.UNPACKED_NESTED_ENUM_PACKED -> {
                val target = msg.__unpackedNestedEnumDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                decoder.readPackedEnum(target) { TestAllTypesProto2.NestedEnum.fromNumber(it) }
            }
            TestAllTypesProto2InternalTags.UNPACKED_NESTED_ENUM -> {
                val target = msg.__unpackedNestedEnumDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = TestAllTypesProto2.NestedEnum.fromNumber(decoder.readEnum())
                target.add(elem)
            }
            TestAllTypesProto2InternalTags.MAP_INT32_INT32 -> {
                val target = msg.__mapInt32Int32Delegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto2Internal.MapInt32Int32EntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.MapInt32Int32EntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto2InternalTags.MAP_INT64_INT64 -> {
                val target = msg.__mapInt64Int64Delegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto2Internal.MapInt64Int64EntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.MapInt64Int64EntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto2InternalTags.MAP_UINT32_UINT32 -> {
                val target = msg.__mapUint32Uint32Delegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto2Internal.MapUint32Uint32EntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.MapUint32Uint32EntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto2InternalTags.MAP_UINT64_UINT64 -> {
                val target = msg.__mapUint64Uint64Delegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto2Internal.MapUint64Uint64EntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.MapUint64Uint64EntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto2InternalTags.MAP_SINT32_SINT32 -> {
                val target = msg.__mapSint32Sint32Delegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto2Internal.MapSint32Sint32EntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.MapSint32Sint32EntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto2InternalTags.MAP_SINT64_SINT64 -> {
                val target = msg.__mapSint64Sint64Delegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto2Internal.MapSint64Sint64EntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.MapSint64Sint64EntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto2InternalTags.MAP_FIXED32_FIXED32 -> {
                val target = msg.__mapFixed32Fixed32Delegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto2Internal.MapFixed32Fixed32EntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.MapFixed32Fixed32EntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto2InternalTags.MAP_FIXED64_FIXED64 -> {
                val target = msg.__mapFixed64Fixed64Delegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto2Internal.MapFixed64Fixed64EntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.MapFixed64Fixed64EntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto2InternalTags.MAP_SFIXED32_SFIXED32 -> {
                val target = msg.__mapSfixed32Sfixed32Delegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto2Internal.MapSfixed32Sfixed32EntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.MapSfixed32Sfixed32EntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto2InternalTags.MAP_SFIXED64_SFIXED64 -> {
                val target = msg.__mapSfixed64Sfixed64Delegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto2Internal.MapSfixed64Sfixed64EntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.MapSfixed64Sfixed64EntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto2InternalTags.MAP_INT32_BOOL -> {
                val target = msg.__mapInt32BoolDelegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto2Internal.MapInt32BoolEntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.MapInt32BoolEntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto2InternalTags.MAP_INT32_FLOAT -> {
                val target = msg.__mapInt32FloatDelegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto2Internal.MapInt32FloatEntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.MapInt32FloatEntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto2InternalTags.MAP_INT32_DOUBLE -> {
                val target = msg.__mapInt32DoubleDelegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto2Internal.MapInt32DoubleEntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.MapInt32DoubleEntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto2InternalTags.MAP_INT32_NESTED_MESSAGE -> {
                val target = msg.__mapInt32NestedMessageDelegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto2Internal.MapInt32NestedMessageEntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.MapInt32NestedMessageEntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto2InternalTags.MAP_BOOL_BOOL -> {
                val target = msg.__mapBoolBoolDelegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto2Internal.MapBoolBoolEntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.MapBoolBoolEntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto2InternalTags.MAP_STRING_STRING -> {
                val target = msg.__mapStringStringDelegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto2Internal.MapStringStringEntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.MapStringStringEntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto2InternalTags.MAP_STRING_BYTES -> {
                val target = msg.__mapStringBytesDelegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto2Internal.MapStringBytesEntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.MapStringBytesEntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto2InternalTags.MAP_STRING_NESTED_MESSAGE -> {
                val target = msg.__mapStringNestedMessageDelegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto2Internal.MapStringNestedMessageEntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.MapStringNestedMessageEntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto2InternalTags.MAP_STRING_FOREIGN_MESSAGE -> {
                val target = msg.__mapStringForeignMessageDelegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto2Internal.MapStringForeignMessageEntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.MapStringForeignMessageEntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto2InternalTags.MAP_STRING_NESTED_ENUM -> {
                val target = msg.__mapStringNestedEnumDelegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto2Internal.MapStringNestedEnumEntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.MapStringNestedEnumEntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto2InternalTags.MAP_STRING_FOREIGN_ENUM -> {
                val target = msg.__mapStringForeignEnumDelegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesProto2Internal.MapStringForeignEnumEntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.MapStringForeignEnumEntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesProto2InternalTags.ONEOF_UINT32 -> {
                msg.oneofUint32 = decoder.readUInt32()
            }
            TestAllTypesProto2InternalTags.ONEOF_NESTED_MESSAGE -> {
                val target = if (msg.presenceMask[TestAllTypesProto2Internal.PresenceIndices.oneofNestedMessage]) msg.oneofNestedMessage.asInternal() else TestAllTypesProto2Internal.NestedMessageInternal().also { msg.oneofNestedMessage = it }
                decoder.readMessage(target.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.NestedMessageInternal.decodeWith(msg, decoder, config) }
            }
            TestAllTypesProto2InternalTags.ONEOF_STRING -> {
                msg.oneofString = decoder.readString()
            }
            TestAllTypesProto2InternalTags.ONEOF_BYTES -> {
                msg.oneofBytes = decoder.readBytes()
            }
            TestAllTypesProto2InternalTags.ONEOF_BOOL -> {
                msg.oneofBool = decoder.readBool()
            }
            TestAllTypesProto2InternalTags.ONEOF_UINT64 -> {
                msg.oneofUint64 = decoder.readUInt64()
            }
            TestAllTypesProto2InternalTags.ONEOF_FLOAT -> {
                msg.oneofFloat = decoder.readFloat()
            }
            TestAllTypesProto2InternalTags.ONEOF_DOUBLE -> {
                msg.oneofDouble = decoder.readDouble()
            }
            TestAllTypesProto2InternalTags.ONEOF_ENUM -> {
                msg.oneofEnum = TestAllTypesProto2.NestedEnum.fromNumber(decoder.readEnum())
            }
            TestAllTypesProto2InternalTags.DATA -> {
                val target = msg.__dataDelegate.getOrCreate(msg) { TestAllTypesProto2Internal.DataInternal() }
                decoder.readGroup(target.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.DataInternal.decodeWith(msg, decoder, config, tag) }
            }
            TestAllTypesProto2InternalTags.MULTIWORDGROUPFIELD -> {
                val target = msg.__multiwordgroupfieldDelegate.getOrCreate(msg) { TestAllTypesProto2Internal.MultiWordGroupFieldInternal() }
                decoder.readGroup(target.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.MultiWordGroupFieldInternal.decodeWith(msg, decoder, config, tag) }
            }
            TestAllTypesProto2InternalTags.DEFAULT_INT32 -> {
                msg.defaultInt32 = decoder.readInt32()
            }
            TestAllTypesProto2InternalTags.DEFAULT_INT64 -> {
                msg.defaultInt64 = decoder.readInt64()
            }
            TestAllTypesProto2InternalTags.DEFAULT_UINT32 -> {
                msg.defaultUint32 = decoder.readUInt32()
            }
            TestAllTypesProto2InternalTags.DEFAULT_UINT64 -> {
                msg.defaultUint64 = decoder.readUInt64()
            }
            TestAllTypesProto2InternalTags.DEFAULT_SINT32 -> {
                msg.defaultSint32 = decoder.readSInt32()
            }
            TestAllTypesProto2InternalTags.DEFAULT_SINT64 -> {
                msg.defaultSint64 = decoder.readSInt64()
            }
            TestAllTypesProto2InternalTags.DEFAULT_FIXED32 -> {
                msg.defaultFixed32 = decoder.readFixed32()
            }
            TestAllTypesProto2InternalTags.DEFAULT_FIXED64 -> {
                msg.defaultFixed64 = decoder.readFixed64()
            }
            TestAllTypesProto2InternalTags.DEFAULT_SFIXED32 -> {
                msg.defaultSfixed32 = decoder.readSFixed32()
            }
            TestAllTypesProto2InternalTags.DEFAULT_SFIXED64 -> {
                msg.defaultSfixed64 = decoder.readSFixed64()
            }
            TestAllTypesProto2InternalTags.DEFAULT_FLOAT -> {
                msg.defaultFloat = decoder.readFloat()
            }
            TestAllTypesProto2InternalTags.DEFAULT_DOUBLE -> {
                msg.defaultDouble = decoder.readDouble()
            }
            TestAllTypesProto2InternalTags.DEFAULT_BOOL -> {
                msg.defaultBool = decoder.readBool()
            }
            TestAllTypesProto2InternalTags.DEFAULT_STRING -> {
                msg.defaultString = decoder.readString()
            }
            TestAllTypesProto2InternalTags.DEFAULT_BYTES -> {
                msg.defaultBytes = decoder.readBytes()
            }
            TestAllTypesProto2InternalTags.FIELDNAME1 -> {
                msg.fieldname1 = decoder.readInt32()
            }
            TestAllTypesProto2InternalTags.FIELD_NAME2 -> {
                msg.fieldName2 = decoder.readInt32()
            }
            TestAllTypesProto2InternalTags._FIELD_NAME3 -> {
                msg._fieldName3 = decoder.readInt32()
            }
            TestAllTypesProto2InternalTags.FIELD__NAME4_ -> {
                msg.fieldName4_ = decoder.readInt32()
            }
            TestAllTypesProto2InternalTags.FIELD0NAME5 -> {
                msg.field0name5 = decoder.readInt32()
            }
            TestAllTypesProto2InternalTags.FIELD_0_NAME6 -> {
                msg.field0Name6 = decoder.readInt32()
            }
            TestAllTypesProto2InternalTags.FIELDNAME7 -> {
                msg.fieldName7 = decoder.readInt32()
            }
            TestAllTypesProto2InternalTags.FIELDNAME8 -> {
                msg.fieldName8 = decoder.readInt32()
            }
            TestAllTypesProto2InternalTags.FIELD_NAME9 -> {
                msg.fieldName9 = decoder.readInt32()
            }
            TestAllTypesProto2InternalTags.FIELD_NAME10 -> {
                msg.fieldName10 = decoder.readInt32()
            }
            TestAllTypesProto2InternalTags.FIELD_NAME11 -> {
                msg.fieldNAME11 = decoder.readInt32()
            }
            TestAllTypesProto2InternalTags.FIELD_NAME12 -> {
                msg.fieldName12 = decoder.readInt32()
            }
            TestAllTypesProto2InternalTags.__FIELD_NAME13 -> {
                msg.__fieldName13 = decoder.readInt32()
            }
            TestAllTypesProto2InternalTags.__FIELD_NAME14 -> {
                msg.__fieldName14 = decoder.readInt32()
            }
            TestAllTypesProto2InternalTags.FIELD__NAME15 -> {
                msg.fieldName15 = decoder.readInt32()
            }
            TestAllTypesProto2InternalTags.FIELD__NAME16 -> {
                msg.fieldName16 = decoder.readInt32()
            }
            TestAllTypesProto2InternalTags.FIELD_NAME17__ -> {
                msg.fieldName17__ = decoder.readInt32()
            }
            TestAllTypesProto2InternalTags.FIELD_NAME18__ -> {
                msg.fieldName18__ = decoder.readInt32()
            }
            TestAllTypesProto2InternalTags.MESSAGE_SET_CORRECT -> {
                val target = msg.__messageSetCorrectDelegate.getOrCreate(msg) { TestAllTypesProto2Internal.MessageSetCorrectInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.MessageSetCorrectInternal.decodeWith(msg, decoder, config) }
            }
            else -> {
                val extension = knownExtensions[tag.fieldNr] as? InternalExtensionDescriptor
                if (extension != null && tag.wireType in extension.acceptedWireTypes) {
                    val currentExtension = msg._extensions[tag.fieldNr]?.takeIf { it.descriptor == extension }?.value
                    val decodedExtension = if (extension.isPacked && tag.wireType == WireType.LENGTH_DELIMITED) extension.decodePacked!!(currentExtension, decoder, config) else extension.decode(currentExtension, decoder, config)
                    msg._extensions[tag.fieldNr] = ExtensionValue(decodedExtension, extension)
                    continue // with next tag
                }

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

private fun TestAllTypesProto2Internal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalInt32]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int32(this.optionalInt32)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalInt64]) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.int64(this.optionalInt64)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalUint32]) {
        __result += WireSize.tag(3, WireType.VARINT) + WireSize.uInt32(this.optionalUint32)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalUint64]) {
        __result += WireSize.tag(4, WireType.VARINT) + WireSize.uInt64(this.optionalUint64)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalSint32]) {
        __result += WireSize.tag(5, WireType.VARINT) + WireSize.sInt32(this.optionalSint32)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalSint64]) {
        __result += WireSize.tag(6, WireType.VARINT) + WireSize.sInt64(this.optionalSint64)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalFixed32]) {
        __result += WireSize.tag(7, WireType.FIXED32) + WireSize.fixed32(this.optionalFixed32)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalFixed64]) {
        __result += WireSize.tag(8, WireType.FIXED64) + WireSize.fixed64(this.optionalFixed64)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalSfixed32]) {
        __result += WireSize.tag(9, WireType.FIXED32) + WireSize.sFixed32(this.optionalSfixed32)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalSfixed64]) {
        __result += WireSize.tag(10, WireType.FIXED64) + WireSize.sFixed64(this.optionalSfixed64)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalFloat]) {
        __result += WireSize.tag(11, WireType.FIXED32) + WireSize.float(this.optionalFloat)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalDouble]) {
        __result += WireSize.tag(12, WireType.FIXED64) + WireSize.double(this.optionalDouble)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalBool]) {
        __result += WireSize.tag(13, WireType.VARINT) + WireSize.bool(this.optionalBool)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalString]) {
        __result += WireSize.string(this.optionalString).let { WireSize.tag(14, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalBytes]) {
        __result += WireSize.bytes(this.optionalBytes).let { WireSize.tag(15, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalNestedMessage]) {
        __result += this.optionalNestedMessage.asInternal()._size.let { WireSize.tag(18, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalForeignMessage]) {
        __result += this.optionalForeignMessage.asInternal()._size.let { WireSize.tag(19, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalNestedEnum]) {
        __result += WireSize.tag(21, WireType.VARINT) + WireSize.enum(this.optionalNestedEnum.number)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalForeignEnum]) {
        __result += WireSize.tag(22, WireType.VARINT) + WireSize.enum(this.optionalForeignEnum.number)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalStringPiece]) {
        __result += WireSize.string(this.optionalStringPiece).let { WireSize.tag(24, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.optionalCord]) {
        __result += WireSize.string(this.optionalCord).let { WireSize.tag(25, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.recursiveMessage]) {
        __result += this.recursiveMessage.asInternal()._size.let { WireSize.tag(27, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (this.repeatedInt32.isNotEmpty()) {
        __result += (this.repeatedInt32 as IntArrayList).sumOfInt { element -> WireSize.tag(31, WireType.VARINT) + WireSize.int32(element) }
    }

    if (this.repeatedInt64.isNotEmpty()) {
        __result += (this.repeatedInt64 as LongArrayList).sumOfLong { element -> WireSize.tag(32, WireType.VARINT) + WireSize.int64(element) }
    }

    if (this.repeatedUint32.isNotEmpty()) {
        __result += (this.repeatedUint32 as UIntArrayList).sumOfUInt { element -> WireSize.tag(33, WireType.VARINT) + WireSize.uInt32(element) }
    }

    if (this.repeatedUint64.isNotEmpty()) {
        __result += (this.repeatedUint64 as ULongArrayList).sumOfULong { element -> WireSize.tag(34, WireType.VARINT) + WireSize.uInt64(element) }
    }

    if (this.repeatedSint32.isNotEmpty()) {
        __result += (this.repeatedSint32 as IntArrayList).sumOfInt { element -> WireSize.tag(35, WireType.VARINT) + WireSize.sInt32(element) }
    }

    if (this.repeatedSint64.isNotEmpty()) {
        __result += (this.repeatedSint64 as LongArrayList).sumOfLong { element -> WireSize.tag(36, WireType.VARINT) + WireSize.sInt64(element) }
    }

    if (this.repeatedFixed32.isNotEmpty()) {
        __result += (this.repeatedFixed32 as UIntArrayList).sumOfUInt { element -> WireSize.tag(37, WireType.FIXED32) + WireSize.fixed32(element) }
    }

    if (this.repeatedFixed64.isNotEmpty()) {
        __result += (this.repeatedFixed64 as ULongArrayList).sumOfULong { element -> WireSize.tag(38, WireType.FIXED64) + WireSize.fixed64(element) }
    }

    if (this.repeatedSfixed32.isNotEmpty()) {
        __result += (this.repeatedSfixed32 as IntArrayList).sumOfInt { element -> WireSize.tag(39, WireType.FIXED32) + WireSize.sFixed32(element) }
    }

    if (this.repeatedSfixed64.isNotEmpty()) {
        __result += (this.repeatedSfixed64 as LongArrayList).sumOfLong { element -> WireSize.tag(40, WireType.FIXED64) + WireSize.sFixed64(element) }
    }

    if (this.repeatedFloat.isNotEmpty()) {
        __result += (this.repeatedFloat as FloatArrayList).sumOfFloat { element -> WireSize.tag(41, WireType.FIXED32) + WireSize.float(element) }
    }

    if (this.repeatedDouble.isNotEmpty()) {
        __result += (this.repeatedDouble as DoubleArrayList).sumOfDouble { element -> WireSize.tag(42, WireType.FIXED64) + WireSize.double(element) }
    }

    if (this.repeatedBool.isNotEmpty()) {
        __result += (this.repeatedBool as BooleanArrayList).sumOfBoolean { element -> WireSize.tag(43, WireType.VARINT) + WireSize.bool(element) }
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
        __result += this.repeatedNestedEnum.sumOf { element -> WireSize.tag(51, WireType.VARINT) + WireSize.enum(element.number) }
    }

    if (this.repeatedForeignEnum.isNotEmpty()) {
        __result += this.repeatedForeignEnum.sumOf { element -> WireSize.tag(52, WireType.VARINT) + WireSize.enum(element.number) }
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
            TestAllTypesProto2Internal.MapInt32Int32EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(56, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapInt64Int64.isNotEmpty()) {
        __result += this.mapInt64Int64.entries.sumOf { kEntry ->
            TestAllTypesProto2Internal.MapInt64Int64EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(57, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapUint32Uint32.isNotEmpty()) {
        __result += this.mapUint32Uint32.entries.sumOf { kEntry ->
            TestAllTypesProto2Internal.MapUint32Uint32EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(58, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapUint64Uint64.isNotEmpty()) {
        __result += this.mapUint64Uint64.entries.sumOf { kEntry ->
            TestAllTypesProto2Internal.MapUint64Uint64EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(59, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapSint32Sint32.isNotEmpty()) {
        __result += this.mapSint32Sint32.entries.sumOf { kEntry ->
            TestAllTypesProto2Internal.MapSint32Sint32EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(60, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapSint64Sint64.isNotEmpty()) {
        __result += this.mapSint64Sint64.entries.sumOf { kEntry ->
            TestAllTypesProto2Internal.MapSint64Sint64EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(61, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapFixed32Fixed32.isNotEmpty()) {
        __result += this.mapFixed32Fixed32.entries.sumOf { kEntry ->
            TestAllTypesProto2Internal.MapFixed32Fixed32EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(62, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapFixed64Fixed64.isNotEmpty()) {
        __result += this.mapFixed64Fixed64.entries.sumOf { kEntry ->
            TestAllTypesProto2Internal.MapFixed64Fixed64EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(63, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapSfixed32Sfixed32.isNotEmpty()) {
        __result += this.mapSfixed32Sfixed32.entries.sumOf { kEntry ->
            TestAllTypesProto2Internal.MapSfixed32Sfixed32EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(64, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapSfixed64Sfixed64.isNotEmpty()) {
        __result += this.mapSfixed64Sfixed64.entries.sumOf { kEntry ->
            TestAllTypesProto2Internal.MapSfixed64Sfixed64EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(65, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapInt32Bool.isNotEmpty()) {
        __result += this.mapInt32Bool.entries.sumOf { kEntry ->
            TestAllTypesProto2Internal.MapInt32BoolEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(104, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapInt32Float.isNotEmpty()) {
        __result += this.mapInt32Float.entries.sumOf { kEntry ->
            TestAllTypesProto2Internal.MapInt32FloatEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(66, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapInt32Double.isNotEmpty()) {
        __result += this.mapInt32Double.entries.sumOf { kEntry ->
            TestAllTypesProto2Internal.MapInt32DoubleEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(67, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapInt32NestedMessage.isNotEmpty()) {
        __result += this.mapInt32NestedMessage.entries.sumOf { kEntry ->
            TestAllTypesProto2Internal.MapInt32NestedMessageEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(103, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapBoolBool.isNotEmpty()) {
        __result += this.mapBoolBool.entries.sumOf { kEntry ->
            TestAllTypesProto2Internal.MapBoolBoolEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(68, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapStringString.isNotEmpty()) {
        __result += this.mapStringString.entries.sumOf { kEntry ->
            TestAllTypesProto2Internal.MapStringStringEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(69, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapStringBytes.isNotEmpty()) {
        __result += this.mapStringBytes.entries.sumOf { kEntry ->
            TestAllTypesProto2Internal.MapStringBytesEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(70, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapStringNestedMessage.isNotEmpty()) {
        __result += this.mapStringNestedMessage.entries.sumOf { kEntry ->
            TestAllTypesProto2Internal.MapStringNestedMessageEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(71, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapStringForeignMessage.isNotEmpty()) {
        __result += this.mapStringForeignMessage.entries.sumOf { kEntry ->
            TestAllTypesProto2Internal.MapStringForeignMessageEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(72, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapStringNestedEnum.isNotEmpty()) {
        __result += this.mapStringNestedEnum.entries.sumOf { kEntry ->
            TestAllTypesProto2Internal.MapStringNestedEnumEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(73, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapStringForeignEnum.isNotEmpty()) {
        __result += this.mapStringForeignEnum.entries.sumOf { kEntry ->
            TestAllTypesProto2Internal.MapStringForeignEnumEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(74, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.oneofUint32]) {
        __result += WireSize.tag(111, WireType.VARINT) + WireSize.uInt32(this.oneofUint32)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.oneofNestedMessage]) {
        __result += this.oneofNestedMessage.asInternal()._size.let { WireSize.tag(112, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.oneofString]) {
        __result += WireSize.string(this.oneofString).let { WireSize.tag(113, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.oneofBytes]) {
        __result += WireSize.bytes(this.oneofBytes).let { WireSize.tag(114, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.oneofBool]) {
        __result += WireSize.tag(115, WireType.VARINT) + WireSize.bool(this.oneofBool)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.oneofUint64]) {
        __result += WireSize.tag(116, WireType.VARINT) + WireSize.uInt64(this.oneofUint64)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.oneofFloat]) {
        __result += WireSize.tag(117, WireType.FIXED32) + WireSize.float(this.oneofFloat)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.oneofDouble]) {
        __result += WireSize.tag(118, WireType.FIXED64) + WireSize.double(this.oneofDouble)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.oneofEnum]) {
        __result += WireSize.tag(119, WireType.VARINT) + WireSize.enum(this.oneofEnum.number)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.data]) {
        __result += this.data.asInternal()._size.let { (2 * WireSize.tag(201, WireType.START_GROUP)) + it }
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.multiwordgroupfield]) {
        __result += this.multiwordgroupfield.asInternal()._size.let { (2 * WireSize.tag(204, WireType.START_GROUP)) + it }
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.defaultInt32]) {
        __result += WireSize.tag(241, WireType.VARINT) + WireSize.int32(this.defaultInt32)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.defaultInt64]) {
        __result += WireSize.tag(242, WireType.VARINT) + WireSize.int64(this.defaultInt64)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.defaultUint32]) {
        __result += WireSize.tag(243, WireType.VARINT) + WireSize.uInt32(this.defaultUint32)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.defaultUint64]) {
        __result += WireSize.tag(244, WireType.VARINT) + WireSize.uInt64(this.defaultUint64)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.defaultSint32]) {
        __result += WireSize.tag(245, WireType.VARINT) + WireSize.sInt32(this.defaultSint32)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.defaultSint64]) {
        __result += WireSize.tag(246, WireType.VARINT) + WireSize.sInt64(this.defaultSint64)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.defaultFixed32]) {
        __result += WireSize.tag(247, WireType.FIXED32) + WireSize.fixed32(this.defaultFixed32)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.defaultFixed64]) {
        __result += WireSize.tag(248, WireType.FIXED64) + WireSize.fixed64(this.defaultFixed64)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.defaultSfixed32]) {
        __result += WireSize.tag(249, WireType.FIXED32) + WireSize.sFixed32(this.defaultSfixed32)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.defaultSfixed64]) {
        __result += WireSize.tag(250, WireType.FIXED64) + WireSize.sFixed64(this.defaultSfixed64)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.defaultFloat]) {
        __result += WireSize.tag(251, WireType.FIXED32) + WireSize.float(this.defaultFloat)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.defaultDouble]) {
        __result += WireSize.tag(252, WireType.FIXED64) + WireSize.double(this.defaultDouble)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.defaultBool]) {
        __result += WireSize.tag(253, WireType.VARINT) + WireSize.bool(this.defaultBool)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.defaultString]) {
        __result += WireSize.string(this.defaultString).let { WireSize.tag(254, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.defaultBytes]) {
        __result += WireSize.bytes(this.defaultBytes).let { WireSize.tag(255, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.fieldname1]) {
        __result += WireSize.tag(401, WireType.VARINT) + WireSize.int32(this.fieldname1)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.fieldName2]) {
        __result += WireSize.tag(402, WireType.VARINT) + WireSize.int32(this.fieldName2)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices._fieldName3]) {
        __result += WireSize.tag(403, WireType.VARINT) + WireSize.int32(this._fieldName3)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.fieldName4_]) {
        __result += WireSize.tag(404, WireType.VARINT) + WireSize.int32(this.fieldName4_)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.field0name5]) {
        __result += WireSize.tag(405, WireType.VARINT) + WireSize.int32(this.field0name5)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.field0Name6]) {
        __result += WireSize.tag(406, WireType.VARINT) + WireSize.int32(this.field0Name6)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.fieldName7]) {
        __result += WireSize.tag(407, WireType.VARINT) + WireSize.int32(this.fieldName7)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.fieldName8]) {
        __result += WireSize.tag(408, WireType.VARINT) + WireSize.int32(this.fieldName8)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.fieldName9]) {
        __result += WireSize.tag(409, WireType.VARINT) + WireSize.int32(this.fieldName9)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.fieldName10]) {
        __result += WireSize.tag(410, WireType.VARINT) + WireSize.int32(this.fieldName10)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.fieldNAME11]) {
        __result += WireSize.tag(411, WireType.VARINT) + WireSize.int32(this.fieldNAME11)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.fieldName12]) {
        __result += WireSize.tag(412, WireType.VARINT) + WireSize.int32(this.fieldName12)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.__fieldName13]) {
        __result += WireSize.tag(413, WireType.VARINT) + WireSize.int32(this.__fieldName13)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.__fieldName14]) {
        __result += WireSize.tag(414, WireType.VARINT) + WireSize.int32(this.__fieldName14)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.fieldName15]) {
        __result += WireSize.tag(415, WireType.VARINT) + WireSize.int32(this.fieldName15)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.fieldName16]) {
        __result += WireSize.tag(416, WireType.VARINT) + WireSize.int32(this.fieldName16)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.fieldName17__]) {
        __result += WireSize.tag(417, WireType.VARINT) + WireSize.int32(this.fieldName17__)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.fieldName18__]) {
        __result += WireSize.tag(418, WireType.VARINT) + WireSize.int32(this.fieldName18__)
    }

    if (presenceMask[TestAllTypesProto2Internal.PresenceIndices.messageSetCorrect]) {
        __result += this.messageSetCorrect.asInternal()._size.let { WireSize.tag(500, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += extensionsSize()
    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto2.asInternal(): TestAllTypesProto2Internal {
    return this as? TestAllTypesProto2Internal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun ForeignMessageProto2Internal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (presenceMask[ForeignMessageProto2Internal.PresenceIndices.c]) {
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
fun ForeignMessageProto2Internal.Companion.decodeWith(
    msg: ForeignMessageProto2Internal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            ForeignMessageProto2InternalTags.C -> {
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

private fun ForeignMessageProto2Internal.computeSize(): Int {
    var __result = 0
    if (presenceMask[ForeignMessageProto2Internal.PresenceIndices.c]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int32(this.c)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun ForeignMessageProto2.asInternal(): ForeignMessageProto2Internal {
    return this as? ForeignMessageProto2Internal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun GroupFieldInternal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (presenceMask[GroupFieldInternal.PresenceIndices.groupInt32]) {
        encoder.writeInt32(fieldNr = 122, value = this.groupInt32)
    }

    if (presenceMask[GroupFieldInternal.PresenceIndices.groupUint32]) {
        encoder.writeUInt32(fieldNr = 123, value = this.groupUint32)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun GroupFieldInternal.Companion.decodeWith(
    msg: GroupFieldInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            GroupFieldInternalTags.GROUP_INT32 -> {
                msg.groupInt32 = decoder.readInt32()
            }
            GroupFieldInternalTags.GROUP_UINT32 -> {
                msg.groupUint32 = decoder.readUInt32()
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

private fun GroupFieldInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[GroupFieldInternal.PresenceIndices.groupInt32]) {
        __result += WireSize.tag(122, WireType.VARINT) + WireSize.int32(this.groupInt32)
    }

    if (presenceMask[GroupFieldInternal.PresenceIndices.groupUint32]) {
        __result += WireSize.tag(123, WireType.VARINT) + WireSize.uInt32(this.groupUint32)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun GroupField.asInternal(): GroupFieldInternal {
    return this as? GroupFieldInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun UnknownToTestAllTypesInternal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (presenceMask[UnknownToTestAllTypesInternal.PresenceIndices.optionalInt32]) {
        encoder.writeInt32(fieldNr = 1001, value = this.optionalInt32)
    }

    if (presenceMask[UnknownToTestAllTypesInternal.PresenceIndices.optionalString]) {
        encoder.writeString(fieldNr = 1002, value = this.optionalString)
    }

    if (presenceMask[UnknownToTestAllTypesInternal.PresenceIndices.nestedMessage]) {
        encoder.writeMessage(fieldNr = 1003, value = this.nestedMessage.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[UnknownToTestAllTypesInternal.PresenceIndices.optionalgroup]) {
        encoder.writeGroupMessage(fieldNr = 1004, value = this.optionalgroup.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[UnknownToTestAllTypesInternal.PresenceIndices.optionalBool]) {
        encoder.writeBool(fieldNr = 1006, value = this.optionalBool)
    }

    if (this.repeatedInt32.isNotEmpty()) {
        (this.repeatedInt32 as IntArrayList).forEachInt {
            encoder.writeInt32(1011, it)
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
fun UnknownToTestAllTypesInternal.Companion.decodeWith(
    msg: UnknownToTestAllTypesInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            UnknownToTestAllTypesInternalTags.OPTIONAL_INT32 -> {
                msg.optionalInt32 = decoder.readInt32()
            }
            UnknownToTestAllTypesInternalTags.OPTIONAL_STRING -> {
                msg.optionalString = decoder.readString()
            }
            UnknownToTestAllTypesInternalTags.NESTED_MESSAGE -> {
                val target = msg.__nestedMessageDelegate.getOrCreate(msg) { ForeignMessageProto2Internal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> ForeignMessageProto2Internal.decodeWith(msg, decoder, config) }
            }
            UnknownToTestAllTypesInternalTags.OPTIONALGROUP -> {
                val target = msg.__optionalgroupDelegate.getOrCreate(msg) { UnknownToTestAllTypesInternal.OptionalGroupInternal() }
                decoder.readGroup(target.asInternal()) { msg, decoder -> UnknownToTestAllTypesInternal.OptionalGroupInternal.decodeWith(msg, decoder, config, tag) }
            }
            UnknownToTestAllTypesInternalTags.OPTIONAL_BOOL -> {
                msg.optionalBool = decoder.readBool()
            }
            UnknownToTestAllTypesInternalTags.REPEATED_INT32_PACKED -> {
                val target = msg.__repeatedInt32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                decoder.readPackedInt32(target)
            }
            UnknownToTestAllTypesInternalTags.REPEATED_INT32 -> {
                val target = msg.__repeatedInt32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                val elem = decoder.readInt32()
                target.addInt(elem)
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

private fun UnknownToTestAllTypesInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[UnknownToTestAllTypesInternal.PresenceIndices.optionalInt32]) {
        __result += WireSize.tag(1001, WireType.VARINT) + WireSize.int32(this.optionalInt32)
    }

    if (presenceMask[UnknownToTestAllTypesInternal.PresenceIndices.optionalString]) {
        __result += WireSize.string(this.optionalString).let { WireSize.tag(1002, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[UnknownToTestAllTypesInternal.PresenceIndices.nestedMessage]) {
        __result += this.nestedMessage.asInternal()._size.let { WireSize.tag(1003, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[UnknownToTestAllTypesInternal.PresenceIndices.optionalgroup]) {
        __result += this.optionalgroup.asInternal()._size.let { (2 * WireSize.tag(1004, WireType.START_GROUP)) + it }
    }

    if (presenceMask[UnknownToTestAllTypesInternal.PresenceIndices.optionalBool]) {
        __result += WireSize.tag(1006, WireType.VARINT) + WireSize.bool(this.optionalBool)
    }

    if (this.repeatedInt32.isNotEmpty()) {
        __result += (this.repeatedInt32 as IntArrayList).sumOfInt { element -> WireSize.tag(1011, WireType.VARINT) + WireSize.int32(element) }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun UnknownToTestAllTypes.asInternal(): UnknownToTestAllTypesInternal {
    return this as? UnknownToTestAllTypesInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun NullHypothesisProto2Internal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    // no fields to encode
    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun NullHypothesisProto2Internal.Companion.decodeWith(
    msg: NullHypothesisProto2Internal,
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

private fun NullHypothesisProto2Internal.computeSize(): Int {
    var __result = 0
    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun NullHypothesisProto2.asInternal(): NullHypothesisProto2Internal {
    return this as? NullHypothesisProto2Internal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun EnumOnlyProto2Internal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    // no fields to encode
    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun EnumOnlyProto2Internal.Companion.decodeWith(
    msg: EnumOnlyProto2Internal,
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

private fun EnumOnlyProto2Internal.computeSize(): Int {
    var __result = 0
    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun EnumOnlyProto2.asInternal(): EnumOnlyProto2Internal {
    return this as? EnumOnlyProto2Internal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun OneStringProto2Internal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (presenceMask[OneStringProto2Internal.PresenceIndices.data]) {
        encoder.writeString(fieldNr = 1, value = this.data)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun OneStringProto2Internal.Companion.decodeWith(
    msg: OneStringProto2Internal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            OneStringProto2InternalTags.DATA -> {
                msg.data = decoder.readString()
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

private fun OneStringProto2Internal.computeSize(): Int {
    var __result = 0
    if (presenceMask[OneStringProto2Internal.PresenceIndices.data]) {
        __result += WireSize.string(this.data).let { WireSize.tag(1, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun OneStringProto2.asInternal(): OneStringProto2Internal {
    return this as? OneStringProto2Internal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun ProtoWithKeywordsInternal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (presenceMask[ProtoWithKeywordsInternal.PresenceIndices.inline]) {
        encoder.writeInt32(fieldNr = 1, value = this.inline)
    }

    if (presenceMask[ProtoWithKeywordsInternal.PresenceIndices.concept]) {
        encoder.writeString(fieldNr = 2, value = this.concept)
    }

    if (this.requires.isNotEmpty()) {
        this.requires.forEach {
            encoder.writeString(3, it)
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
fun ProtoWithKeywordsInternal.Companion.decodeWith(
    msg: ProtoWithKeywordsInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            ProtoWithKeywordsInternalTags.INLINE -> {
                msg.inline = decoder.readInt32()
            }
            ProtoWithKeywordsInternalTags.CONCEPT -> {
                msg.concept = decoder.readString()
            }
            ProtoWithKeywordsInternalTags.REQUIRES -> {
                val target = msg.__requiresDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = decoder.readString()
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

private fun ProtoWithKeywordsInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[ProtoWithKeywordsInternal.PresenceIndices.inline]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int32(this.inline)
    }

    if (presenceMask[ProtoWithKeywordsInternal.PresenceIndices.concept]) {
        __result += WireSize.string(this.concept).let { WireSize.tag(2, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (this.requires.isNotEmpty()) {
        __result += this.requires.sumOf { element -> WireSize.string(element).let { WireSize.tag(3, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun ProtoWithKeywords.asInternal(): ProtoWithKeywordsInternal {
    return this as? ProtoWithKeywordsInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun TestAllRequiredTypesProto2Internal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredInt32]) {
        encoder.writeInt32(fieldNr = 1, value = this.requiredInt32)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredInt64]) {
        encoder.writeInt64(fieldNr = 2, value = this.requiredInt64)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredUint32]) {
        encoder.writeUInt32(fieldNr = 3, value = this.requiredUint32)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredUint64]) {
        encoder.writeUInt64(fieldNr = 4, value = this.requiredUint64)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredSint32]) {
        encoder.writeSInt32(fieldNr = 5, value = this.requiredSint32)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredSint64]) {
        encoder.writeSInt64(fieldNr = 6, value = this.requiredSint64)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredFixed32]) {
        encoder.writeFixed32(fieldNr = 7, value = this.requiredFixed32)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredFixed64]) {
        encoder.writeFixed64(fieldNr = 8, value = this.requiredFixed64)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredSfixed32]) {
        encoder.writeSFixed32(fieldNr = 9, value = this.requiredSfixed32)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredSfixed64]) {
        encoder.writeSFixed64(fieldNr = 10, value = this.requiredSfixed64)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredFloat]) {
        encoder.writeFloat(fieldNr = 11, value = this.requiredFloat)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredDouble]) {
        encoder.writeDouble(fieldNr = 12, value = this.requiredDouble)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredBool]) {
        encoder.writeBool(fieldNr = 13, value = this.requiredBool)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredString]) {
        encoder.writeString(fieldNr = 14, value = this.requiredString)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredBytes]) {
        encoder.writeBytes(fieldNr = 15, value = this.requiredBytes)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredNestedMessage]) {
        encoder.writeMessage(fieldNr = 18, value = this.requiredNestedMessage.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredForeignMessage]) {
        encoder.writeMessage(fieldNr = 19, value = this.requiredForeignMessage.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredNestedEnum]) {
        encoder.writeEnum(fieldNr = 21, value = this.requiredNestedEnum.number)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredForeignEnum]) {
        encoder.writeEnum(fieldNr = 22, value = this.requiredForeignEnum.number)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredStringPiece]) {
        encoder.writeString(fieldNr = 24, value = this.requiredStringPiece)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredCord]) {
        encoder.writeString(fieldNr = 25, value = this.requiredCord)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.recursiveMessage]) {
        encoder.writeMessage(fieldNr = 27, value = this.recursiveMessage.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.optionalRecursiveMessage]) {
        encoder.writeMessage(fieldNr = 28, value = this.optionalRecursiveMessage.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.data]) {
        encoder.writeGroupMessage(fieldNr = 201, value = this.data.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.defaultInt32]) {
        encoder.writeInt32(fieldNr = 241, value = this.defaultInt32)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.defaultInt64]) {
        encoder.writeInt64(fieldNr = 242, value = this.defaultInt64)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.defaultUint32]) {
        encoder.writeUInt32(fieldNr = 243, value = this.defaultUint32)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.defaultUint64]) {
        encoder.writeUInt64(fieldNr = 244, value = this.defaultUint64)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.defaultSint32]) {
        encoder.writeSInt32(fieldNr = 245, value = this.defaultSint32)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.defaultSint64]) {
        encoder.writeSInt64(fieldNr = 246, value = this.defaultSint64)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.defaultFixed32]) {
        encoder.writeFixed32(fieldNr = 247, value = this.defaultFixed32)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.defaultFixed64]) {
        encoder.writeFixed64(fieldNr = 248, value = this.defaultFixed64)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.defaultSfixed32]) {
        encoder.writeSFixed32(fieldNr = 249, value = this.defaultSfixed32)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.defaultSfixed64]) {
        encoder.writeSFixed64(fieldNr = 250, value = this.defaultSfixed64)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.defaultFloat]) {
        encoder.writeFloat(fieldNr = 251, value = this.defaultFloat)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.defaultDouble]) {
        encoder.writeDouble(fieldNr = 252, value = this.defaultDouble)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.defaultBool]) {
        encoder.writeBool(fieldNr = 253, value = this.defaultBool)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.defaultString]) {
        encoder.writeString(fieldNr = 254, value = this.defaultString)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.defaultBytes]) {
        encoder.writeBytes(fieldNr = 255, value = this.defaultBytes)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllRequiredTypesProto2Internal.Companion.decodeWith(
    msg: TestAllRequiredTypesProto2Internal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    val knownExtensions = config?.extensionRegistry?.getAllExtensionsForMessage(TestAllRequiredTypesProto2::class) ?: emptyMap()
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllRequiredTypesProto2InternalTags.REQUIRED_INT32 -> {
                msg.requiredInt32 = decoder.readInt32()
            }
            TestAllRequiredTypesProto2InternalTags.REQUIRED_INT64 -> {
                msg.requiredInt64 = decoder.readInt64()
            }
            TestAllRequiredTypesProto2InternalTags.REQUIRED_UINT32 -> {
                msg.requiredUint32 = decoder.readUInt32()
            }
            TestAllRequiredTypesProto2InternalTags.REQUIRED_UINT64 -> {
                msg.requiredUint64 = decoder.readUInt64()
            }
            TestAllRequiredTypesProto2InternalTags.REQUIRED_SINT32 -> {
                msg.requiredSint32 = decoder.readSInt32()
            }
            TestAllRequiredTypesProto2InternalTags.REQUIRED_SINT64 -> {
                msg.requiredSint64 = decoder.readSInt64()
            }
            TestAllRequiredTypesProto2InternalTags.REQUIRED_FIXED32 -> {
                msg.requiredFixed32 = decoder.readFixed32()
            }
            TestAllRequiredTypesProto2InternalTags.REQUIRED_FIXED64 -> {
                msg.requiredFixed64 = decoder.readFixed64()
            }
            TestAllRequiredTypesProto2InternalTags.REQUIRED_SFIXED32 -> {
                msg.requiredSfixed32 = decoder.readSFixed32()
            }
            TestAllRequiredTypesProto2InternalTags.REQUIRED_SFIXED64 -> {
                msg.requiredSfixed64 = decoder.readSFixed64()
            }
            TestAllRequiredTypesProto2InternalTags.REQUIRED_FLOAT -> {
                msg.requiredFloat = decoder.readFloat()
            }
            TestAllRequiredTypesProto2InternalTags.REQUIRED_DOUBLE -> {
                msg.requiredDouble = decoder.readDouble()
            }
            TestAllRequiredTypesProto2InternalTags.REQUIRED_BOOL -> {
                msg.requiredBool = decoder.readBool()
            }
            TestAllRequiredTypesProto2InternalTags.REQUIRED_STRING -> {
                msg.requiredString = decoder.readString()
            }
            TestAllRequiredTypesProto2InternalTags.REQUIRED_BYTES -> {
                msg.requiredBytes = decoder.readBytes()
            }
            TestAllRequiredTypesProto2InternalTags.REQUIRED_NESTED_MESSAGE -> {
                val target = msg.__requiredNestedMessageDelegate.getOrCreate(msg) { TestAllRequiredTypesProto2Internal.NestedMessageInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> TestAllRequiredTypesProto2Internal.NestedMessageInternal.decodeWith(msg, decoder, config) }
            }
            TestAllRequiredTypesProto2InternalTags.REQUIRED_FOREIGN_MESSAGE -> {
                val target = msg.__requiredForeignMessageDelegate.getOrCreate(msg) { ForeignMessageProto2Internal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> ForeignMessageProto2Internal.decodeWith(msg, decoder, config) }
            }
            TestAllRequiredTypesProto2InternalTags.REQUIRED_NESTED_ENUM -> {
                msg.requiredNestedEnum = TestAllRequiredTypesProto2.NestedEnum.fromNumber(decoder.readEnum())
            }
            TestAllRequiredTypesProto2InternalTags.REQUIRED_FOREIGN_ENUM -> {
                msg.requiredForeignEnum = ForeignEnumProto2.fromNumber(decoder.readEnum())
            }
            TestAllRequiredTypesProto2InternalTags.REQUIRED_STRING_PIECE -> {
                msg.requiredStringPiece = decoder.readString()
            }
            TestAllRequiredTypesProto2InternalTags.REQUIRED_CORD -> {
                msg.requiredCord = decoder.readString()
            }
            TestAllRequiredTypesProto2InternalTags.RECURSIVE_MESSAGE -> {
                val target = msg.__recursiveMessageDelegate.getOrCreate(msg) { TestAllRequiredTypesProto2Internal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> TestAllRequiredTypesProto2Internal.decodeWith(msg, decoder, config) }
            }
            TestAllRequiredTypesProto2InternalTags.OPTIONAL_RECURSIVE_MESSAGE -> {
                val target = msg.__optionalRecursiveMessageDelegate.getOrCreate(msg) { TestAllRequiredTypesProto2Internal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> TestAllRequiredTypesProto2Internal.decodeWith(msg, decoder, config) }
            }
            TestAllRequiredTypesProto2InternalTags.DATA -> {
                val target = msg.__dataDelegate.getOrCreate(msg) { TestAllRequiredTypesProto2Internal.DataInternal() }
                decoder.readGroup(target.asInternal()) { msg, decoder -> TestAllRequiredTypesProto2Internal.DataInternal.decodeWith(msg, decoder, config, tag) }
            }
            TestAllRequiredTypesProto2InternalTags.DEFAULT_INT32 -> {
                msg.defaultInt32 = decoder.readInt32()
            }
            TestAllRequiredTypesProto2InternalTags.DEFAULT_INT64 -> {
                msg.defaultInt64 = decoder.readInt64()
            }
            TestAllRequiredTypesProto2InternalTags.DEFAULT_UINT32 -> {
                msg.defaultUint32 = decoder.readUInt32()
            }
            TestAllRequiredTypesProto2InternalTags.DEFAULT_UINT64 -> {
                msg.defaultUint64 = decoder.readUInt64()
            }
            TestAllRequiredTypesProto2InternalTags.DEFAULT_SINT32 -> {
                msg.defaultSint32 = decoder.readSInt32()
            }
            TestAllRequiredTypesProto2InternalTags.DEFAULT_SINT64 -> {
                msg.defaultSint64 = decoder.readSInt64()
            }
            TestAllRequiredTypesProto2InternalTags.DEFAULT_FIXED32 -> {
                msg.defaultFixed32 = decoder.readFixed32()
            }
            TestAllRequiredTypesProto2InternalTags.DEFAULT_FIXED64 -> {
                msg.defaultFixed64 = decoder.readFixed64()
            }
            TestAllRequiredTypesProto2InternalTags.DEFAULT_SFIXED32 -> {
                msg.defaultSfixed32 = decoder.readSFixed32()
            }
            TestAllRequiredTypesProto2InternalTags.DEFAULT_SFIXED64 -> {
                msg.defaultSfixed64 = decoder.readSFixed64()
            }
            TestAllRequiredTypesProto2InternalTags.DEFAULT_FLOAT -> {
                msg.defaultFloat = decoder.readFloat()
            }
            TestAllRequiredTypesProto2InternalTags.DEFAULT_DOUBLE -> {
                msg.defaultDouble = decoder.readDouble()
            }
            TestAllRequiredTypesProto2InternalTags.DEFAULT_BOOL -> {
                msg.defaultBool = decoder.readBool()
            }
            TestAllRequiredTypesProto2InternalTags.DEFAULT_STRING -> {
                msg.defaultString = decoder.readString()
            }
            TestAllRequiredTypesProto2InternalTags.DEFAULT_BYTES -> {
                msg.defaultBytes = decoder.readBytes()
            }
            else -> {
                val extension = knownExtensions[tag.fieldNr] as? InternalExtensionDescriptor
                if (extension != null && tag.wireType in extension.acceptedWireTypes) {
                    val currentExtension = msg._extensions[tag.fieldNr]?.takeIf { it.descriptor == extension }?.value
                    val decodedExtension = if (extension.isPacked && tag.wireType == WireType.LENGTH_DELIMITED) extension.decodePacked!!(currentExtension, decoder, config) else extension.decode(currentExtension, decoder, config)
                    msg._extensions[tag.fieldNr] = ExtensionValue(decodedExtension, extension)
                    continue // with next tag
                }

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

private fun TestAllRequiredTypesProto2Internal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredInt32]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int32(this.requiredInt32)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredInt64]) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.int64(this.requiredInt64)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredUint32]) {
        __result += WireSize.tag(3, WireType.VARINT) + WireSize.uInt32(this.requiredUint32)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredUint64]) {
        __result += WireSize.tag(4, WireType.VARINT) + WireSize.uInt64(this.requiredUint64)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredSint32]) {
        __result += WireSize.tag(5, WireType.VARINT) + WireSize.sInt32(this.requiredSint32)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredSint64]) {
        __result += WireSize.tag(6, WireType.VARINT) + WireSize.sInt64(this.requiredSint64)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredFixed32]) {
        __result += WireSize.tag(7, WireType.FIXED32) + WireSize.fixed32(this.requiredFixed32)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredFixed64]) {
        __result += WireSize.tag(8, WireType.FIXED64) + WireSize.fixed64(this.requiredFixed64)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredSfixed32]) {
        __result += WireSize.tag(9, WireType.FIXED32) + WireSize.sFixed32(this.requiredSfixed32)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredSfixed64]) {
        __result += WireSize.tag(10, WireType.FIXED64) + WireSize.sFixed64(this.requiredSfixed64)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredFloat]) {
        __result += WireSize.tag(11, WireType.FIXED32) + WireSize.float(this.requiredFloat)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredDouble]) {
        __result += WireSize.tag(12, WireType.FIXED64) + WireSize.double(this.requiredDouble)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredBool]) {
        __result += WireSize.tag(13, WireType.VARINT) + WireSize.bool(this.requiredBool)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredString]) {
        __result += WireSize.string(this.requiredString).let { WireSize.tag(14, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredBytes]) {
        __result += WireSize.bytes(this.requiredBytes).let { WireSize.tag(15, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredNestedMessage]) {
        __result += this.requiredNestedMessage.asInternal()._size.let { WireSize.tag(18, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredForeignMessage]) {
        __result += this.requiredForeignMessage.asInternal()._size.let { WireSize.tag(19, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredNestedEnum]) {
        __result += WireSize.tag(21, WireType.VARINT) + WireSize.enum(this.requiredNestedEnum.number)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredForeignEnum]) {
        __result += WireSize.tag(22, WireType.VARINT) + WireSize.enum(this.requiredForeignEnum.number)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredStringPiece]) {
        __result += WireSize.string(this.requiredStringPiece).let { WireSize.tag(24, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.requiredCord]) {
        __result += WireSize.string(this.requiredCord).let { WireSize.tag(25, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.recursiveMessage]) {
        __result += this.recursiveMessage.asInternal()._size.let { WireSize.tag(27, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.optionalRecursiveMessage]) {
        __result += this.optionalRecursiveMessage.asInternal()._size.let { WireSize.tag(28, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.data]) {
        __result += this.data.asInternal()._size.let { (2 * WireSize.tag(201, WireType.START_GROUP)) + it }
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.defaultInt32]) {
        __result += WireSize.tag(241, WireType.VARINT) + WireSize.int32(this.defaultInt32)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.defaultInt64]) {
        __result += WireSize.tag(242, WireType.VARINT) + WireSize.int64(this.defaultInt64)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.defaultUint32]) {
        __result += WireSize.tag(243, WireType.VARINT) + WireSize.uInt32(this.defaultUint32)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.defaultUint64]) {
        __result += WireSize.tag(244, WireType.VARINT) + WireSize.uInt64(this.defaultUint64)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.defaultSint32]) {
        __result += WireSize.tag(245, WireType.VARINT) + WireSize.sInt32(this.defaultSint32)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.defaultSint64]) {
        __result += WireSize.tag(246, WireType.VARINT) + WireSize.sInt64(this.defaultSint64)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.defaultFixed32]) {
        __result += WireSize.tag(247, WireType.FIXED32) + WireSize.fixed32(this.defaultFixed32)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.defaultFixed64]) {
        __result += WireSize.tag(248, WireType.FIXED64) + WireSize.fixed64(this.defaultFixed64)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.defaultSfixed32]) {
        __result += WireSize.tag(249, WireType.FIXED32) + WireSize.sFixed32(this.defaultSfixed32)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.defaultSfixed64]) {
        __result += WireSize.tag(250, WireType.FIXED64) + WireSize.sFixed64(this.defaultSfixed64)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.defaultFloat]) {
        __result += WireSize.tag(251, WireType.FIXED32) + WireSize.float(this.defaultFloat)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.defaultDouble]) {
        __result += WireSize.tag(252, WireType.FIXED64) + WireSize.double(this.defaultDouble)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.defaultBool]) {
        __result += WireSize.tag(253, WireType.VARINT) + WireSize.bool(this.defaultBool)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.defaultString]) {
        __result += WireSize.string(this.defaultString).let { WireSize.tag(254, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.PresenceIndices.defaultBytes]) {
        __result += WireSize.bytes(this.defaultBytes).let { WireSize.tag(255, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += extensionsSize()
    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllRequiredTypesProto2.asInternal(): TestAllRequiredTypesProto2Internal {
    return this as? TestAllRequiredTypesProto2Internal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun TestLargeOneofInternal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (presenceMask[TestLargeOneofInternal.PresenceIndices.a1]) {
        encoder.writeMessage(fieldNr = 1, value = this.a1.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestLargeOneofInternal.PresenceIndices.a2]) {
        encoder.writeMessage(fieldNr = 2, value = this.a2.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestLargeOneofInternal.PresenceIndices.a3]) {
        encoder.writeMessage(fieldNr = 3, value = this.a3.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestLargeOneofInternal.PresenceIndices.a4]) {
        encoder.writeMessage(fieldNr = 4, value = this.a4.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestLargeOneofInternal.PresenceIndices.a5]) {
        encoder.writeMessage(fieldNr = 5, value = this.a5.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestLargeOneofInternal.Companion.decodeWith(
    msg: TestLargeOneofInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestLargeOneofInternalTags.A1 -> {
                val target = if (msg.presenceMask[TestLargeOneofInternal.PresenceIndices.a1]) msg.a1.asInternal() else TestLargeOneofInternal.A1Internal().also { msg.a1 = it }
                decoder.readMessage(target.asInternal()) { msg, decoder -> TestLargeOneofInternal.A1Internal.decodeWith(msg, decoder, config) }
            }
            TestLargeOneofInternalTags.A2 -> {
                val target = if (msg.presenceMask[TestLargeOneofInternal.PresenceIndices.a2]) msg.a2.asInternal() else TestLargeOneofInternal.A2Internal().also { msg.a2 = it }
                decoder.readMessage(target.asInternal()) { msg, decoder -> TestLargeOneofInternal.A2Internal.decodeWith(msg, decoder, config) }
            }
            TestLargeOneofInternalTags.A3 -> {
                val target = if (msg.presenceMask[TestLargeOneofInternal.PresenceIndices.a3]) msg.a3.asInternal() else TestLargeOneofInternal.A3Internal().also { msg.a3 = it }
                decoder.readMessage(target.asInternal()) { msg, decoder -> TestLargeOneofInternal.A3Internal.decodeWith(msg, decoder, config) }
            }
            TestLargeOneofInternalTags.A4 -> {
                val target = if (msg.presenceMask[TestLargeOneofInternal.PresenceIndices.a4]) msg.a4.asInternal() else TestLargeOneofInternal.A4Internal().also { msg.a4 = it }
                decoder.readMessage(target.asInternal()) { msg, decoder -> TestLargeOneofInternal.A4Internal.decodeWith(msg, decoder, config) }
            }
            TestLargeOneofInternalTags.A5 -> {
                val target = if (msg.presenceMask[TestLargeOneofInternal.PresenceIndices.a5]) msg.a5.asInternal() else TestLargeOneofInternal.A5Internal().also { msg.a5 = it }
                decoder.readMessage(target.asInternal()) { msg, decoder -> TestLargeOneofInternal.A5Internal.decodeWith(msg, decoder, config) }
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

private fun TestLargeOneofInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestLargeOneofInternal.PresenceIndices.a1]) {
        __result += this.a1.asInternal()._size.let { WireSize.tag(1, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestLargeOneofInternal.PresenceIndices.a2]) {
        __result += this.a2.asInternal()._size.let { WireSize.tag(2, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestLargeOneofInternal.PresenceIndices.a3]) {
        __result += this.a3.asInternal()._size.let { WireSize.tag(3, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestLargeOneofInternal.PresenceIndices.a4]) {
        __result += this.a4.asInternal()._size.let { WireSize.tag(4, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestLargeOneofInternal.PresenceIndices.a5]) {
        __result += this.a5.asInternal()._size.let { WireSize.tag(5, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestLargeOneof.asInternal(): TestLargeOneofInternal {
    return this as? TestLargeOneofInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun TestAllTypesProto2Internal.NestedMessageInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesProto2Internal.NestedMessageInternal.PresenceIndices.a]) {
        encoder.writeInt32(fieldNr = 1, value = this.a)
    }

    if (presenceMask[TestAllTypesProto2Internal.NestedMessageInternal.PresenceIndices.corecursive]) {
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
fun TestAllTypesProto2Internal.NestedMessageInternal.Companion.decodeWith(
    msg: TestAllTypesProto2Internal.NestedMessageInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto2InternalTags.NestedMessageInternalTags.A -> {
                msg.a = decoder.readInt32()
            }
            TestAllTypesProto2InternalTags.NestedMessageInternalTags.CORECURSIVE -> {
                val target = msg.__corecursiveDelegate.getOrCreate(msg) { TestAllTypesProto2Internal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.decodeWith(msg, decoder, config) }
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

private fun TestAllTypesProto2Internal.NestedMessageInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesProto2Internal.NestedMessageInternal.PresenceIndices.a]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int32(this.a)
    }

    if (presenceMask[TestAllTypesProto2Internal.NestedMessageInternal.PresenceIndices.corecursive]) {
        __result += this.corecursive.asInternal()._size.let { WireSize.tag(2, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto2.NestedMessage.asInternal(): TestAllTypesProto2Internal.NestedMessageInternal {
    return this as? TestAllTypesProto2Internal.NestedMessageInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapInt32Int32EntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesProto2Internal.MapInt32Int32EntryInternal.PresenceIndices.key]) {
        encoder.writeInt32(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapInt32Int32EntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesProto2Internal.MapInt32Int32EntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto2Internal.MapInt32Int32EntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto2InternalTags.MapInt32Int32EntryInternalTags.KEY -> {
                msg.key = decoder.readInt32()
            }
            TestAllTypesProto2InternalTags.MapInt32Int32EntryInternalTags.VALUE -> {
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

private fun TestAllTypesProto2Internal.MapInt32Int32EntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesProto2Internal.MapInt32Int32EntryInternal.PresenceIndices.key]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int32(this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapInt32Int32EntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.int32(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapInt32Int32EntryInternal.asInternal(): TestAllTypesProto2Internal.MapInt32Int32EntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapInt64Int64EntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesProto2Internal.MapInt64Int64EntryInternal.PresenceIndices.key]) {
        encoder.writeInt64(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapInt64Int64EntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesProto2Internal.MapInt64Int64EntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto2Internal.MapInt64Int64EntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto2InternalTags.MapInt64Int64EntryInternalTags.KEY -> {
                msg.key = decoder.readInt64()
            }
            TestAllTypesProto2InternalTags.MapInt64Int64EntryInternalTags.VALUE -> {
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

private fun TestAllTypesProto2Internal.MapInt64Int64EntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesProto2Internal.MapInt64Int64EntryInternal.PresenceIndices.key]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int64(this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapInt64Int64EntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.int64(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapInt64Int64EntryInternal.asInternal(): TestAllTypesProto2Internal.MapInt64Int64EntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapUint32Uint32EntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesProto2Internal.MapUint32Uint32EntryInternal.PresenceIndices.key]) {
        encoder.writeUInt32(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapUint32Uint32EntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesProto2Internal.MapUint32Uint32EntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto2Internal.MapUint32Uint32EntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto2InternalTags.MapUint32Uint32EntryInternalTags.KEY -> {
                msg.key = decoder.readUInt32()
            }
            TestAllTypesProto2InternalTags.MapUint32Uint32EntryInternalTags.VALUE -> {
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

private fun TestAllTypesProto2Internal.MapUint32Uint32EntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesProto2Internal.MapUint32Uint32EntryInternal.PresenceIndices.key]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.uInt32(this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapUint32Uint32EntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.uInt32(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapUint32Uint32EntryInternal.asInternal(): TestAllTypesProto2Internal.MapUint32Uint32EntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapUint64Uint64EntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesProto2Internal.MapUint64Uint64EntryInternal.PresenceIndices.key]) {
        encoder.writeUInt64(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapUint64Uint64EntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesProto2Internal.MapUint64Uint64EntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto2Internal.MapUint64Uint64EntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto2InternalTags.MapUint64Uint64EntryInternalTags.KEY -> {
                msg.key = decoder.readUInt64()
            }
            TestAllTypesProto2InternalTags.MapUint64Uint64EntryInternalTags.VALUE -> {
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

private fun TestAllTypesProto2Internal.MapUint64Uint64EntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesProto2Internal.MapUint64Uint64EntryInternal.PresenceIndices.key]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.uInt64(this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapUint64Uint64EntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.uInt64(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapUint64Uint64EntryInternal.asInternal(): TestAllTypesProto2Internal.MapUint64Uint64EntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapSint32Sint32EntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesProto2Internal.MapSint32Sint32EntryInternal.PresenceIndices.key]) {
        encoder.writeSInt32(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapSint32Sint32EntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesProto2Internal.MapSint32Sint32EntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto2Internal.MapSint32Sint32EntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto2InternalTags.MapSint32Sint32EntryInternalTags.KEY -> {
                msg.key = decoder.readSInt32()
            }
            TestAllTypesProto2InternalTags.MapSint32Sint32EntryInternalTags.VALUE -> {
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

private fun TestAllTypesProto2Internal.MapSint32Sint32EntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesProto2Internal.MapSint32Sint32EntryInternal.PresenceIndices.key]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.sInt32(this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapSint32Sint32EntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.sInt32(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapSint32Sint32EntryInternal.asInternal(): TestAllTypesProto2Internal.MapSint32Sint32EntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapSint64Sint64EntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesProto2Internal.MapSint64Sint64EntryInternal.PresenceIndices.key]) {
        encoder.writeSInt64(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapSint64Sint64EntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesProto2Internal.MapSint64Sint64EntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto2Internal.MapSint64Sint64EntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto2InternalTags.MapSint64Sint64EntryInternalTags.KEY -> {
                msg.key = decoder.readSInt64()
            }
            TestAllTypesProto2InternalTags.MapSint64Sint64EntryInternalTags.VALUE -> {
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

private fun TestAllTypesProto2Internal.MapSint64Sint64EntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesProto2Internal.MapSint64Sint64EntryInternal.PresenceIndices.key]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.sInt64(this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapSint64Sint64EntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.sInt64(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapSint64Sint64EntryInternal.asInternal(): TestAllTypesProto2Internal.MapSint64Sint64EntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapFixed32Fixed32EntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesProto2Internal.MapFixed32Fixed32EntryInternal.PresenceIndices.key]) {
        encoder.writeFixed32(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapFixed32Fixed32EntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesProto2Internal.MapFixed32Fixed32EntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto2Internal.MapFixed32Fixed32EntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto2InternalTags.MapFixed32Fixed32EntryInternalTags.KEY -> {
                msg.key = decoder.readFixed32()
            }
            TestAllTypesProto2InternalTags.MapFixed32Fixed32EntryInternalTags.VALUE -> {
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

private fun TestAllTypesProto2Internal.MapFixed32Fixed32EntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesProto2Internal.MapFixed32Fixed32EntryInternal.PresenceIndices.key]) {
        __result += WireSize.tag(1, WireType.FIXED32) + WireSize.fixed32(this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapFixed32Fixed32EntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.FIXED32) + WireSize.fixed32(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapFixed32Fixed32EntryInternal.asInternal(): TestAllTypesProto2Internal.MapFixed32Fixed32EntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapFixed64Fixed64EntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesProto2Internal.MapFixed64Fixed64EntryInternal.PresenceIndices.key]) {
        encoder.writeFixed64(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapFixed64Fixed64EntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesProto2Internal.MapFixed64Fixed64EntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto2Internal.MapFixed64Fixed64EntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto2InternalTags.MapFixed64Fixed64EntryInternalTags.KEY -> {
                msg.key = decoder.readFixed64()
            }
            TestAllTypesProto2InternalTags.MapFixed64Fixed64EntryInternalTags.VALUE -> {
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

private fun TestAllTypesProto2Internal.MapFixed64Fixed64EntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesProto2Internal.MapFixed64Fixed64EntryInternal.PresenceIndices.key]) {
        __result += WireSize.tag(1, WireType.FIXED64) + WireSize.fixed64(this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapFixed64Fixed64EntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.FIXED64) + WireSize.fixed64(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapFixed64Fixed64EntryInternal.asInternal(): TestAllTypesProto2Internal.MapFixed64Fixed64EntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapSfixed32Sfixed32EntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesProto2Internal.MapSfixed32Sfixed32EntryInternal.PresenceIndices.key]) {
        encoder.writeSFixed32(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapSfixed32Sfixed32EntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesProto2Internal.MapSfixed32Sfixed32EntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto2Internal.MapSfixed32Sfixed32EntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto2InternalTags.MapSfixed32Sfixed32EntryInternalTags.KEY -> {
                msg.key = decoder.readSFixed32()
            }
            TestAllTypesProto2InternalTags.MapSfixed32Sfixed32EntryInternalTags.VALUE -> {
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

private fun TestAllTypesProto2Internal.MapSfixed32Sfixed32EntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesProto2Internal.MapSfixed32Sfixed32EntryInternal.PresenceIndices.key]) {
        __result += WireSize.tag(1, WireType.FIXED32) + WireSize.sFixed32(this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapSfixed32Sfixed32EntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.FIXED32) + WireSize.sFixed32(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapSfixed32Sfixed32EntryInternal.asInternal(): TestAllTypesProto2Internal.MapSfixed32Sfixed32EntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapSfixed64Sfixed64EntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesProto2Internal.MapSfixed64Sfixed64EntryInternal.PresenceIndices.key]) {
        encoder.writeSFixed64(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapSfixed64Sfixed64EntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesProto2Internal.MapSfixed64Sfixed64EntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto2Internal.MapSfixed64Sfixed64EntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto2InternalTags.MapSfixed64Sfixed64EntryInternalTags.KEY -> {
                msg.key = decoder.readSFixed64()
            }
            TestAllTypesProto2InternalTags.MapSfixed64Sfixed64EntryInternalTags.VALUE -> {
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

private fun TestAllTypesProto2Internal.MapSfixed64Sfixed64EntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesProto2Internal.MapSfixed64Sfixed64EntryInternal.PresenceIndices.key]) {
        __result += WireSize.tag(1, WireType.FIXED64) + WireSize.sFixed64(this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapSfixed64Sfixed64EntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.FIXED64) + WireSize.sFixed64(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapSfixed64Sfixed64EntryInternal.asInternal(): TestAllTypesProto2Internal.MapSfixed64Sfixed64EntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapInt32BoolEntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesProto2Internal.MapInt32BoolEntryInternal.PresenceIndices.key]) {
        encoder.writeInt32(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapInt32BoolEntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesProto2Internal.MapInt32BoolEntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto2Internal.MapInt32BoolEntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto2InternalTags.MapInt32BoolEntryInternalTags.KEY -> {
                msg.key = decoder.readInt32()
            }
            TestAllTypesProto2InternalTags.MapInt32BoolEntryInternalTags.VALUE -> {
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

private fun TestAllTypesProto2Internal.MapInt32BoolEntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesProto2Internal.MapInt32BoolEntryInternal.PresenceIndices.key]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int32(this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapInt32BoolEntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.bool(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapInt32BoolEntryInternal.asInternal(): TestAllTypesProto2Internal.MapInt32BoolEntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapInt32FloatEntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesProto2Internal.MapInt32FloatEntryInternal.PresenceIndices.key]) {
        encoder.writeInt32(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapInt32FloatEntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesProto2Internal.MapInt32FloatEntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto2Internal.MapInt32FloatEntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto2InternalTags.MapInt32FloatEntryInternalTags.KEY -> {
                msg.key = decoder.readInt32()
            }
            TestAllTypesProto2InternalTags.MapInt32FloatEntryInternalTags.VALUE -> {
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

private fun TestAllTypesProto2Internal.MapInt32FloatEntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesProto2Internal.MapInt32FloatEntryInternal.PresenceIndices.key]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int32(this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapInt32FloatEntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.FIXED32) + WireSize.float(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapInt32FloatEntryInternal.asInternal(): TestAllTypesProto2Internal.MapInt32FloatEntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapInt32DoubleEntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesProto2Internal.MapInt32DoubleEntryInternal.PresenceIndices.key]) {
        encoder.writeInt32(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapInt32DoubleEntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesProto2Internal.MapInt32DoubleEntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto2Internal.MapInt32DoubleEntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto2InternalTags.MapInt32DoubleEntryInternalTags.KEY -> {
                msg.key = decoder.readInt32()
            }
            TestAllTypesProto2InternalTags.MapInt32DoubleEntryInternalTags.VALUE -> {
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

private fun TestAllTypesProto2Internal.MapInt32DoubleEntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesProto2Internal.MapInt32DoubleEntryInternal.PresenceIndices.key]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int32(this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapInt32DoubleEntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.FIXED64) + WireSize.double(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapInt32DoubleEntryInternal.asInternal(): TestAllTypesProto2Internal.MapInt32DoubleEntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapInt32NestedMessageEntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesProto2Internal.MapInt32NestedMessageEntryInternal.PresenceIndices.key]) {
        encoder.writeInt32(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapInt32NestedMessageEntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesProto2Internal.MapInt32NestedMessageEntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto2Internal.MapInt32NestedMessageEntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto2InternalTags.MapInt32NestedMessageEntryInternalTags.KEY -> {
                msg.key = decoder.readInt32()
            }
            TestAllTypesProto2InternalTags.MapInt32NestedMessageEntryInternalTags.VALUE -> {
                val target = msg.__valueDelegate.getOrCreate(msg) { TestAllTypesProto2Internal.NestedMessageInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.NestedMessageInternal.decodeWith(msg, decoder, config) }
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

private fun TestAllTypesProto2Internal.MapInt32NestedMessageEntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesProto2Internal.MapInt32NestedMessageEntryInternal.PresenceIndices.key]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int32(this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapInt32NestedMessageEntryInternal.PresenceIndices.value]) {
        __result += this.value.asInternal()._size.let { WireSize.tag(2, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapInt32NestedMessageEntryInternal.asInternal(): TestAllTypesProto2Internal.MapInt32NestedMessageEntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapBoolBoolEntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesProto2Internal.MapBoolBoolEntryInternal.PresenceIndices.key]) {
        encoder.writeBool(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapBoolBoolEntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesProto2Internal.MapBoolBoolEntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto2Internal.MapBoolBoolEntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto2InternalTags.MapBoolBoolEntryInternalTags.KEY -> {
                msg.key = decoder.readBool()
            }
            TestAllTypesProto2InternalTags.MapBoolBoolEntryInternalTags.VALUE -> {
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

private fun TestAllTypesProto2Internal.MapBoolBoolEntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesProto2Internal.MapBoolBoolEntryInternal.PresenceIndices.key]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.bool(this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapBoolBoolEntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.bool(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapBoolBoolEntryInternal.asInternal(): TestAllTypesProto2Internal.MapBoolBoolEntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapStringStringEntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesProto2Internal.MapStringStringEntryInternal.PresenceIndices.key]) {
        encoder.writeString(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapStringStringEntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesProto2Internal.MapStringStringEntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto2Internal.MapStringStringEntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto2InternalTags.MapStringStringEntryInternalTags.KEY -> {
                msg.key = decoder.readString()
            }
            TestAllTypesProto2InternalTags.MapStringStringEntryInternalTags.VALUE -> {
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

private fun TestAllTypesProto2Internal.MapStringStringEntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesProto2Internal.MapStringStringEntryInternal.PresenceIndices.key]) {
        __result += WireSize.string(this.key).let { WireSize.tag(1, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto2Internal.MapStringStringEntryInternal.PresenceIndices.value]) {
        __result += WireSize.string(this.value).let { WireSize.tag(2, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapStringStringEntryInternal.asInternal(): TestAllTypesProto2Internal.MapStringStringEntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapStringBytesEntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesProto2Internal.MapStringBytesEntryInternal.PresenceIndices.key]) {
        encoder.writeString(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapStringBytesEntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesProto2Internal.MapStringBytesEntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto2Internal.MapStringBytesEntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto2InternalTags.MapStringBytesEntryInternalTags.KEY -> {
                msg.key = decoder.readString()
            }
            TestAllTypesProto2InternalTags.MapStringBytesEntryInternalTags.VALUE -> {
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

private fun TestAllTypesProto2Internal.MapStringBytesEntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesProto2Internal.MapStringBytesEntryInternal.PresenceIndices.key]) {
        __result += WireSize.string(this.key).let { WireSize.tag(1, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto2Internal.MapStringBytesEntryInternal.PresenceIndices.value]) {
        __result += WireSize.bytes(this.value).let { WireSize.tag(2, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapStringBytesEntryInternal.asInternal(): TestAllTypesProto2Internal.MapStringBytesEntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapStringNestedMessageEntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesProto2Internal.MapStringNestedMessageEntryInternal.PresenceIndices.key]) {
        encoder.writeString(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapStringNestedMessageEntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesProto2Internal.MapStringNestedMessageEntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto2Internal.MapStringNestedMessageEntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto2InternalTags.MapStringNestedMessageEntryInternalTags.KEY -> {
                msg.key = decoder.readString()
            }
            TestAllTypesProto2InternalTags.MapStringNestedMessageEntryInternalTags.VALUE -> {
                val target = msg.__valueDelegate.getOrCreate(msg) { TestAllTypesProto2Internal.NestedMessageInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.NestedMessageInternal.decodeWith(msg, decoder, config) }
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

private fun TestAllTypesProto2Internal.MapStringNestedMessageEntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesProto2Internal.MapStringNestedMessageEntryInternal.PresenceIndices.key]) {
        __result += WireSize.string(this.key).let { WireSize.tag(1, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto2Internal.MapStringNestedMessageEntryInternal.PresenceIndices.value]) {
        __result += this.value.asInternal()._size.let { WireSize.tag(2, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapStringNestedMessageEntryInternal.asInternal(): TestAllTypesProto2Internal.MapStringNestedMessageEntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapStringForeignMessageEntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesProto2Internal.MapStringForeignMessageEntryInternal.PresenceIndices.key]) {
        encoder.writeString(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapStringForeignMessageEntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesProto2Internal.MapStringForeignMessageEntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto2Internal.MapStringForeignMessageEntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto2InternalTags.MapStringForeignMessageEntryInternalTags.KEY -> {
                msg.key = decoder.readString()
            }
            TestAllTypesProto2InternalTags.MapStringForeignMessageEntryInternalTags.VALUE -> {
                val target = msg.__valueDelegate.getOrCreate(msg) { ForeignMessageProto2Internal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> ForeignMessageProto2Internal.decodeWith(msg, decoder, config) }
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

private fun TestAllTypesProto2Internal.MapStringForeignMessageEntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesProto2Internal.MapStringForeignMessageEntryInternal.PresenceIndices.key]) {
        __result += WireSize.string(this.key).let { WireSize.tag(1, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto2Internal.MapStringForeignMessageEntryInternal.PresenceIndices.value]) {
        __result += this.value.asInternal()._size.let { WireSize.tag(2, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapStringForeignMessageEntryInternal.asInternal(): TestAllTypesProto2Internal.MapStringForeignMessageEntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapStringNestedEnumEntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesProto2Internal.MapStringNestedEnumEntryInternal.PresenceIndices.key]) {
        encoder.writeString(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapStringNestedEnumEntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesProto2Internal.MapStringNestedEnumEntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto2Internal.MapStringNestedEnumEntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto2InternalTags.MapStringNestedEnumEntryInternalTags.KEY -> {
                msg.key = decoder.readString()
            }
            TestAllTypesProto2InternalTags.MapStringNestedEnumEntryInternalTags.VALUE -> {
                msg.value = TestAllTypesProto2.NestedEnum.fromNumber(decoder.readEnum())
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

private fun TestAllTypesProto2Internal.MapStringNestedEnumEntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesProto2Internal.MapStringNestedEnumEntryInternal.PresenceIndices.key]) {
        __result += WireSize.string(this.key).let { WireSize.tag(1, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto2Internal.MapStringNestedEnumEntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.enum(this.value.number)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapStringNestedEnumEntryInternal.asInternal(): TestAllTypesProto2Internal.MapStringNestedEnumEntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapStringForeignEnumEntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesProto2Internal.MapStringForeignEnumEntryInternal.PresenceIndices.key]) {
        encoder.writeString(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesProto2Internal.MapStringForeignEnumEntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesProto2Internal.MapStringForeignEnumEntryInternal.Companion.decodeWith(
    msg: TestAllTypesProto2Internal.MapStringForeignEnumEntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto2InternalTags.MapStringForeignEnumEntryInternalTags.KEY -> {
                msg.key = decoder.readString()
            }
            TestAllTypesProto2InternalTags.MapStringForeignEnumEntryInternalTags.VALUE -> {
                msg.value = ForeignEnumProto2.fromNumber(decoder.readEnum())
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

private fun TestAllTypesProto2Internal.MapStringForeignEnumEntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesProto2Internal.MapStringForeignEnumEntryInternal.PresenceIndices.key]) {
        __result += WireSize.string(this.key).let { WireSize.tag(1, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesProto2Internal.MapStringForeignEnumEntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.enum(this.value.number)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MapStringForeignEnumEntryInternal.asInternal(): TestAllTypesProto2Internal.MapStringForeignEnumEntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesProto2Internal.DataInternal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (presenceMask[TestAllTypesProto2Internal.DataInternal.PresenceIndices.groupInt32]) {
        encoder.writeInt32(fieldNr = 202, value = this.groupInt32)
    }

    if (presenceMask[TestAllTypesProto2Internal.DataInternal.PresenceIndices.groupUint32]) {
        encoder.writeUInt32(fieldNr = 203, value = this.groupUint32)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllTypesProto2Internal.DataInternal.Companion.decodeWith(
    msg: TestAllTypesProto2Internal.DataInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
    startGroup: WireTag?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            startGroup?.let {
                throw ProtobufDecodingException("Missing END_GROUP tag for field: ${startGroup.fieldNr}.")
            }

            return
        }

        if (tag.wireType == WireType.END_GROUP) {
            if (tag.fieldNr != startGroup?.fieldNr) {
                throw ProtobufDecodingException("Wrong END_GROUP tag. Expected ${startGroup?.fieldNr}, got ${tag.fieldNr}.")
            }

            return
        }

        when (tag.raw) {
            TestAllTypesProto2InternalTags.DataInternalTags.GROUP_INT32 -> {
                msg.groupInt32 = decoder.readInt32()
            }
            TestAllTypesProto2InternalTags.DataInternalTags.GROUP_UINT32 -> {
                msg.groupUint32 = decoder.readUInt32()
            }
            else -> {
                if (config?.discardUnknownFields ?: false) {
                    decoder.skipUnknownField(tag)
                } else {
                    decoder.readUnknownField(tag, msg._unknownFields)
                }
            }
        }
    }
}

private fun TestAllTypesProto2Internal.DataInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesProto2Internal.DataInternal.PresenceIndices.groupInt32]) {
        __result += WireSize.tag(202, WireType.VARINT) + WireSize.int32(this.groupInt32)
    }

    if (presenceMask[TestAllTypesProto2Internal.DataInternal.PresenceIndices.groupUint32]) {
        __result += WireSize.tag(203, WireType.VARINT) + WireSize.uInt32(this.groupUint32)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto2.Data.asInternal(): TestAllTypesProto2Internal.DataInternal {
    return this as? TestAllTypesProto2Internal.DataInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MultiWordGroupFieldInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesProto2Internal.MultiWordGroupFieldInternal.PresenceIndices.groupInt32]) {
        encoder.writeInt32(fieldNr = 205, value = this.groupInt32)
    }

    if (presenceMask[TestAllTypesProto2Internal.MultiWordGroupFieldInternal.PresenceIndices.groupUint32]) {
        encoder.writeUInt32(fieldNr = 206, value = this.groupUint32)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MultiWordGroupFieldInternal.Companion.decodeWith(
    msg: TestAllTypesProto2Internal.MultiWordGroupFieldInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
    startGroup: WireTag?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            startGroup?.let {
                throw ProtobufDecodingException("Missing END_GROUP tag for field: ${startGroup.fieldNr}.")
            }

            return
        }

        if (tag.wireType == WireType.END_GROUP) {
            if (tag.fieldNr != startGroup?.fieldNr) {
                throw ProtobufDecodingException("Wrong END_GROUP tag. Expected ${startGroup?.fieldNr}, got ${tag.fieldNr}.")
            }

            return
        }

        when (tag.raw) {
            TestAllTypesProto2InternalTags.MultiWordGroupFieldInternalTags.GROUP_INT32 -> {
                msg.groupInt32 = decoder.readInt32()
            }
            TestAllTypesProto2InternalTags.MultiWordGroupFieldInternalTags.GROUP_UINT32 -> {
                msg.groupUint32 = decoder.readUInt32()
            }
            else -> {
                if (config?.discardUnknownFields ?: false) {
                    decoder.skipUnknownField(tag)
                } else {
                    decoder.readUnknownField(tag, msg._unknownFields)
                }
            }
        }
    }
}

private fun TestAllTypesProto2Internal.MultiWordGroupFieldInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesProto2Internal.MultiWordGroupFieldInternal.PresenceIndices.groupInt32]) {
        __result += WireSize.tag(205, WireType.VARINT) + WireSize.int32(this.groupInt32)
    }

    if (presenceMask[TestAllTypesProto2Internal.MultiWordGroupFieldInternal.PresenceIndices.groupUint32]) {
        __result += WireSize.tag(206, WireType.VARINT) + WireSize.uInt32(this.groupUint32)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto2.MultiWordGroupField.asInternal(): TestAllTypesProto2Internal.MultiWordGroupFieldInternal {
    return this as? TestAllTypesProto2Internal.MultiWordGroupFieldInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MessageSetCorrectInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    // no fields to encode
    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MessageSetCorrectInternal.Companion.decodeWith(
    msg: TestAllTypesProto2Internal.MessageSetCorrectInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    val knownExtensions = config?.extensionRegistry?.getAllExtensionsForMessage(TestAllTypesProto2.MessageSetCorrect::class) ?: emptyMap()
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            else -> {
                val extension = knownExtensions[tag.fieldNr] as? InternalExtensionDescriptor
                if (extension != null && tag.wireType in extension.acceptedWireTypes) {
                    val currentExtension = msg._extensions[tag.fieldNr]?.takeIf { it.descriptor == extension }?.value
                    val decodedExtension = if (extension.isPacked && tag.wireType == WireType.LENGTH_DELIMITED) extension.decodePacked!!(currentExtension, decoder, config) else extension.decode(currentExtension, decoder, config)
                    msg._extensions[tag.fieldNr] = ExtensionValue(decodedExtension, extension)
                    continue // with next tag
                }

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

private fun TestAllTypesProto2Internal.MessageSetCorrectInternal.computeSize(): Int {
    var __result = 0
    __result += extensionsSize()
    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto2.MessageSetCorrect.asInternal(): TestAllTypesProto2Internal.MessageSetCorrectInternal {
    return this as? TestAllTypesProto2Internal.MessageSetCorrectInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MessageSetCorrectExtension1Internal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesProto2Internal.MessageSetCorrectExtension1Internal.PresenceIndices.str]) {
        encoder.writeString(fieldNr = 25, value = this.str)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MessageSetCorrectExtension1Internal.Companion.decodeWith(
    msg: TestAllTypesProto2Internal.MessageSetCorrectExtension1Internal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto2InternalTags.MessageSetCorrectExtension1InternalTags.STR -> {
                msg.str = decoder.readString()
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

private fun TestAllTypesProto2Internal.MessageSetCorrectExtension1Internal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesProto2Internal.MessageSetCorrectExtension1Internal.PresenceIndices.str]) {
        __result += WireSize.string(this.str).let { WireSize.tag(25, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto2.MessageSetCorrectExtension1.asInternal(): TestAllTypesProto2Internal.MessageSetCorrectExtension1Internal {
    return this as? TestAllTypesProto2Internal.MessageSetCorrectExtension1Internal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MessageSetCorrectExtension2Internal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesProto2Internal.MessageSetCorrectExtension2Internal.PresenceIndices.i]) {
        encoder.writeInt32(fieldNr = 9, value = this.i)
    }

    if (presenceMask[TestAllTypesProto2Internal.MessageSetCorrectExtension2Internal.PresenceIndices.subMsg]) {
        encoder.writeMessage(fieldNr = 10, value = this.subMsg.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllTypesProto2Internal.MessageSetCorrectExtension2Internal.Companion.decodeWith(
    msg: TestAllTypesProto2Internal.MessageSetCorrectExtension2Internal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto2InternalTags.MessageSetCorrectExtension2InternalTags.I -> {
                msg.i = decoder.readInt32()
            }
            TestAllTypesProto2InternalTags.MessageSetCorrectExtension2InternalTags.SUB_MSG -> {
                val target = msg.__subMsgDelegate.getOrCreate(msg) { TestAllTypesProto2Internal.MessageSetCorrectInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> TestAllTypesProto2Internal.MessageSetCorrectInternal.decodeWith(msg, decoder, config) }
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

private fun TestAllTypesProto2Internal.MessageSetCorrectExtension2Internal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesProto2Internal.MessageSetCorrectExtension2Internal.PresenceIndices.i]) {
        __result += WireSize.tag(9, WireType.VARINT) + WireSize.int32(this.i)
    }

    if (presenceMask[TestAllTypesProto2Internal.MessageSetCorrectExtension2Internal.PresenceIndices.subMsg]) {
        __result += this.subMsg.asInternal()._size.let { WireSize.tag(10, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto2.MessageSetCorrectExtension2.asInternal(): TestAllTypesProto2Internal.MessageSetCorrectExtension2Internal {
    return this as? TestAllTypesProto2Internal.MessageSetCorrectExtension2Internal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun TestAllTypesProto2Internal.ExtensionWithOneofInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesProto2Internal.ExtensionWithOneofInternal.PresenceIndices.a]) {
        encoder.writeInt32(fieldNr = 1, value = this.a)
    }

    if (presenceMask[TestAllTypesProto2Internal.ExtensionWithOneofInternal.PresenceIndices.b]) {
        encoder.writeInt32(fieldNr = 2, value = this.b)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllTypesProto2Internal.ExtensionWithOneofInternal.Companion.decodeWith(
    msg: TestAllTypesProto2Internal.ExtensionWithOneofInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesProto2InternalTags.ExtensionWithOneofInternalTags.A -> {
                msg.a = decoder.readInt32()
            }
            TestAllTypesProto2InternalTags.ExtensionWithOneofInternalTags.B -> {
                msg.b = decoder.readInt32()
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

private fun TestAllTypesProto2Internal.ExtensionWithOneofInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesProto2Internal.ExtensionWithOneofInternal.PresenceIndices.a]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int32(this.a)
    }

    if (presenceMask[TestAllTypesProto2Internal.ExtensionWithOneofInternal.PresenceIndices.b]) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.int32(this.b)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesProto2.ExtensionWithOneof.asInternal(): TestAllTypesProto2Internal.ExtensionWithOneofInternal {
    return this as? TestAllTypesProto2Internal.ExtensionWithOneofInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun UnknownToTestAllTypesInternal.OptionalGroupInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[UnknownToTestAllTypesInternal.OptionalGroupInternal.PresenceIndices.a]) {
        encoder.writeInt32(fieldNr = 1, value = this.a)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun UnknownToTestAllTypesInternal.OptionalGroupInternal.Companion.decodeWith(
    msg: UnknownToTestAllTypesInternal.OptionalGroupInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
    startGroup: WireTag?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            startGroup?.let {
                throw ProtobufDecodingException("Missing END_GROUP tag for field: ${startGroup.fieldNr}.")
            }

            return
        }

        if (tag.wireType == WireType.END_GROUP) {
            if (tag.fieldNr != startGroup?.fieldNr) {
                throw ProtobufDecodingException("Wrong END_GROUP tag. Expected ${startGroup?.fieldNr}, got ${tag.fieldNr}.")
            }

            return
        }

        when (tag.raw) {
            UnknownToTestAllTypesInternalTags.OptionalGroupInternalTags.A -> {
                msg.a = decoder.readInt32()
            }
            else -> {
                if (config?.discardUnknownFields ?: false) {
                    decoder.skipUnknownField(tag)
                } else {
                    decoder.readUnknownField(tag, msg._unknownFields)
                }
            }
        }
    }
}

private fun UnknownToTestAllTypesInternal.OptionalGroupInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[UnknownToTestAllTypesInternal.OptionalGroupInternal.PresenceIndices.a]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int32(this.a)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun UnknownToTestAllTypes.OptionalGroup.asInternal(): UnknownToTestAllTypesInternal.OptionalGroupInternal {
    return this as? UnknownToTestAllTypesInternal.OptionalGroupInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun TestAllRequiredTypesProto2Internal.NestedMessageInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllRequiredTypesProto2Internal.NestedMessageInternal.PresenceIndices.a]) {
        encoder.writeInt32(fieldNr = 1, value = this.a)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.NestedMessageInternal.PresenceIndices.corecursive]) {
        encoder.writeMessage(fieldNr = 2, value = this.corecursive.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.NestedMessageInternal.PresenceIndices.optionalCorecursive]) {
        encoder.writeMessage(fieldNr = 3, value = this.optionalCorecursive.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllRequiredTypesProto2Internal.NestedMessageInternal.Companion.decodeWith(
    msg: TestAllRequiredTypesProto2Internal.NestedMessageInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllRequiredTypesProto2InternalTags.NestedMessageInternalTags.A -> {
                msg.a = decoder.readInt32()
            }
            TestAllRequiredTypesProto2InternalTags.NestedMessageInternalTags.CORECURSIVE -> {
                val target = msg.__corecursiveDelegate.getOrCreate(msg) { TestAllRequiredTypesProto2Internal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> TestAllRequiredTypesProto2Internal.decodeWith(msg, decoder, config) }
            }
            TestAllRequiredTypesProto2InternalTags.NestedMessageInternalTags.OPTIONAL_CORECURSIVE -> {
                val target = msg.__optionalCorecursiveDelegate.getOrCreate(msg) { TestAllRequiredTypesProto2Internal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> TestAllRequiredTypesProto2Internal.decodeWith(msg, decoder, config) }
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

private fun TestAllRequiredTypesProto2Internal.NestedMessageInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllRequiredTypesProto2Internal.NestedMessageInternal.PresenceIndices.a]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int32(this.a)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.NestedMessageInternal.PresenceIndices.corecursive]) {
        __result += this.corecursive.asInternal()._size.let { WireSize.tag(2, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.NestedMessageInternal.PresenceIndices.optionalCorecursive]) {
        __result += this.optionalCorecursive.asInternal()._size.let { WireSize.tag(3, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllRequiredTypesProto2.NestedMessage.asInternal(): TestAllRequiredTypesProto2Internal.NestedMessageInternal {
    return this as? TestAllRequiredTypesProto2Internal.NestedMessageInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun TestAllRequiredTypesProto2Internal.DataInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllRequiredTypesProto2Internal.DataInternal.PresenceIndices.groupInt32]) {
        encoder.writeInt32(fieldNr = 202, value = this.groupInt32)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.DataInternal.PresenceIndices.groupUint32]) {
        encoder.writeUInt32(fieldNr = 203, value = this.groupUint32)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllRequiredTypesProto2Internal.DataInternal.Companion.decodeWith(
    msg: TestAllRequiredTypesProto2Internal.DataInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
    startGroup: WireTag?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            startGroup?.let {
                throw ProtobufDecodingException("Missing END_GROUP tag for field: ${startGroup.fieldNr}.")
            }

            return
        }

        if (tag.wireType == WireType.END_GROUP) {
            if (tag.fieldNr != startGroup?.fieldNr) {
                throw ProtobufDecodingException("Wrong END_GROUP tag. Expected ${startGroup?.fieldNr}, got ${tag.fieldNr}.")
            }

            return
        }

        when (tag.raw) {
            TestAllRequiredTypesProto2InternalTags.DataInternalTags.GROUP_INT32 -> {
                msg.groupInt32 = decoder.readInt32()
            }
            TestAllRequiredTypesProto2InternalTags.DataInternalTags.GROUP_UINT32 -> {
                msg.groupUint32 = decoder.readUInt32()
            }
            else -> {
                if (config?.discardUnknownFields ?: false) {
                    decoder.skipUnknownField(tag)
                } else {
                    decoder.readUnknownField(tag, msg._unknownFields)
                }
            }
        }
    }
}

private fun TestAllRequiredTypesProto2Internal.DataInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllRequiredTypesProto2Internal.DataInternal.PresenceIndices.groupInt32]) {
        __result += WireSize.tag(202, WireType.VARINT) + WireSize.int32(this.groupInt32)
    }

    if (presenceMask[TestAllRequiredTypesProto2Internal.DataInternal.PresenceIndices.groupUint32]) {
        __result += WireSize.tag(203, WireType.VARINT) + WireSize.uInt32(this.groupUint32)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllRequiredTypesProto2.Data.asInternal(): TestAllRequiredTypesProto2Internal.DataInternal {
    return this as? TestAllRequiredTypesProto2Internal.DataInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun TestAllRequiredTypesProto2Internal.MessageSetCorrectInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    // no fields to encode
    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllRequiredTypesProto2Internal.MessageSetCorrectInternal.Companion.decodeWith(
    msg: TestAllRequiredTypesProto2Internal.MessageSetCorrectInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    val knownExtensions = config?.extensionRegistry?.getAllExtensionsForMessage(TestAllRequiredTypesProto2.MessageSetCorrect::class) ?: emptyMap()
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            else -> {
                val extension = knownExtensions[tag.fieldNr] as? InternalExtensionDescriptor
                if (extension != null && tag.wireType in extension.acceptedWireTypes) {
                    val currentExtension = msg._extensions[tag.fieldNr]?.takeIf { it.descriptor == extension }?.value
                    val decodedExtension = if (extension.isPacked && tag.wireType == WireType.LENGTH_DELIMITED) extension.decodePacked!!(currentExtension, decoder, config) else extension.decode(currentExtension, decoder, config)
                    msg._extensions[tag.fieldNr] = ExtensionValue(decodedExtension, extension)
                    continue // with next tag
                }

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

private fun TestAllRequiredTypesProto2Internal.MessageSetCorrectInternal.computeSize(): Int {
    var __result = 0
    __result += extensionsSize()
    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllRequiredTypesProto2.MessageSetCorrect.asInternal(): TestAllRequiredTypesProto2Internal.MessageSetCorrectInternal {
    return this as? TestAllRequiredTypesProto2Internal.MessageSetCorrectInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun TestAllRequiredTypesProto2Internal.MessageSetCorrectExtension1Internal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllRequiredTypesProto2Internal.MessageSetCorrectExtension1Internal.PresenceIndices.str]) {
        encoder.writeString(fieldNr = 25, value = this.str)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllRequiredTypesProto2Internal.MessageSetCorrectExtension1Internal.Companion.decodeWith(
    msg: TestAllRequiredTypesProto2Internal.MessageSetCorrectExtension1Internal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllRequiredTypesProto2InternalTags.MessageSetCorrectExtension1InternalTags.STR -> {
                msg.str = decoder.readString()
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

private fun TestAllRequiredTypesProto2Internal.MessageSetCorrectExtension1Internal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllRequiredTypesProto2Internal.MessageSetCorrectExtension1Internal.PresenceIndices.str]) {
        __result += WireSize.string(this.str).let { WireSize.tag(25, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllRequiredTypesProto2.MessageSetCorrectExtension1.asInternal(): TestAllRequiredTypesProto2Internal.MessageSetCorrectExtension1Internal {
    return this as? TestAllRequiredTypesProto2Internal.MessageSetCorrectExtension1Internal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun TestAllRequiredTypesProto2Internal.MessageSetCorrectExtension2Internal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllRequiredTypesProto2Internal.MessageSetCorrectExtension2Internal.PresenceIndices.i]) {
        encoder.writeInt32(fieldNr = 9, value = this.i)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestAllRequiredTypesProto2Internal.MessageSetCorrectExtension2Internal.Companion.decodeWith(
    msg: TestAllRequiredTypesProto2Internal.MessageSetCorrectExtension2Internal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllRequiredTypesProto2InternalTags.MessageSetCorrectExtension2InternalTags.I -> {
                msg.i = decoder.readInt32()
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

private fun TestAllRequiredTypesProto2Internal.MessageSetCorrectExtension2Internal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllRequiredTypesProto2Internal.MessageSetCorrectExtension2Internal.PresenceIndices.i]) {
        __result += WireSize.tag(9, WireType.VARINT) + WireSize.int32(this.i)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllRequiredTypesProto2.MessageSetCorrectExtension2.asInternal(): TestAllRequiredTypesProto2Internal.MessageSetCorrectExtension2Internal {
    return this as? TestAllRequiredTypesProto2Internal.MessageSetCorrectExtension2Internal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun TestLargeOneofInternal.A1Internal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    // no fields to encode
    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestLargeOneofInternal.A1Internal.Companion.decodeWith(
    msg: TestLargeOneofInternal.A1Internal,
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

private fun TestLargeOneofInternal.A1Internal.computeSize(): Int {
    var __result = 0
    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestLargeOneof.A1.asInternal(): TestLargeOneofInternal.A1Internal {
    return this as? TestLargeOneofInternal.A1Internal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun TestLargeOneofInternal.A2Internal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    // no fields to encode
    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestLargeOneofInternal.A2Internal.Companion.decodeWith(
    msg: TestLargeOneofInternal.A2Internal,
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

private fun TestLargeOneofInternal.A2Internal.computeSize(): Int {
    var __result = 0
    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestLargeOneof.A2.asInternal(): TestLargeOneofInternal.A2Internal {
    return this as? TestLargeOneofInternal.A2Internal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun TestLargeOneofInternal.A3Internal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    // no fields to encode
    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestLargeOneofInternal.A3Internal.Companion.decodeWith(
    msg: TestLargeOneofInternal.A3Internal,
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

private fun TestLargeOneofInternal.A3Internal.computeSize(): Int {
    var __result = 0
    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestLargeOneof.A3.asInternal(): TestLargeOneofInternal.A3Internal {
    return this as? TestLargeOneofInternal.A3Internal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun TestLargeOneofInternal.A4Internal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    // no fields to encode
    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestLargeOneofInternal.A4Internal.Companion.decodeWith(
    msg: TestLargeOneofInternal.A4Internal,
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

private fun TestLargeOneofInternal.A4Internal.computeSize(): Int {
    var __result = 0
    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestLargeOneof.A4.asInternal(): TestLargeOneofInternal.A4Internal {
    return this as? TestLargeOneofInternal.A4Internal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun TestLargeOneofInternal.A5Internal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    // no fields to encode
    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun TestLargeOneofInternal.A5Internal.Companion.decodeWith(
    msg: TestLargeOneofInternal.A5Internal,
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

private fun TestLargeOneofInternal.A5Internal.computeSize(): Int {
    var __result = 0
    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestLargeOneof.A5.asInternal(): TestLargeOneofInternal.A5Internal {
    return this as? TestLargeOneofInternal.A5Internal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun ForeignEnumProto2.Companion.fromNumber(number: Int): ForeignEnumProto2 {
    return when (number) {
        0 -> {
            ForeignEnumProto2.FOREIGN_FOO
        }
        1 -> {
            ForeignEnumProto2.FOREIGN_BAR
        }
        2 -> {
            ForeignEnumProto2.FOREIGN_BAZ
        }
        else -> {
            ForeignEnumProto2.UNRECOGNIZED(number)
        }
    }
}

@InternalRpcApi
fun TestAllTypesProto2.NestedEnum.Companion.fromNumber(number: Int): TestAllTypesProto2.NestedEnum {
    return when (number) {
        0 -> {
            TestAllTypesProto2.NestedEnum.FOO
        }
        1 -> {
            TestAllTypesProto2.NestedEnum.BAR
        }
        2 -> {
            TestAllTypesProto2.NestedEnum.BAZ
        }
        -1 -> {
            TestAllTypesProto2.NestedEnum.NEG
        }
        else -> {
            TestAllTypesProto2.NestedEnum.UNRECOGNIZED(number)
        }
    }
}

@InternalRpcApi
fun EnumOnlyProto2.Bool.Companion.fromNumber(number: Int): EnumOnlyProto2.Bool {
    return when (number) {
        0 -> {
            EnumOnlyProto2.Bool.kFalse
        }
        1 -> {
            EnumOnlyProto2.Bool.kTrue
        }
        else -> {
            EnumOnlyProto2.Bool.UNRECOGNIZED(number)
        }
    }
}

@InternalRpcApi
fun TestAllRequiredTypesProto2.NestedEnum.Companion.fromNumber(
    number: Int,
): TestAllRequiredTypesProto2.NestedEnum {
    return when (number) {
        0 -> {
            TestAllRequiredTypesProto2.NestedEnum.FOO
        }
        1 -> {
            TestAllRequiredTypesProto2.NestedEnum.BAR
        }
        2 -> {
            TestAllRequiredTypesProto2.NestedEnum.BAZ
        }
        -1 -> {
            TestAllRequiredTypesProto2.NestedEnum.NEG
        }
        else -> {
            TestAllRequiredTypesProto2.NestedEnum.UNRECOGNIZED(number)
        }
    }
}

@InternalRpcApi
object TestMessagesProto2EditionsKtExtensions {
    val extensionInt32: InternalExtensionDescriptor<com.google.protobuf_test_messages.editions.proto2.TestAllTypesProto2, Int> = 
        InternalExtensionDescriptor.int32(
            fieldNumber = 120,
            name = "extensionInt32",
            extendee = com.google.protobuf_test_messages.editions.proto2.TestAllTypesProto2::class,
        )

    val extensionString: InternalExtensionDescriptor<com.google.protobuf_test_messages.editions.proto2.TestAllTypesProto2, String> = 
        InternalExtensionDescriptor.string(
            fieldNumber = 133,
            name = "extensionString",
            extendee = com.google.protobuf_test_messages.editions.proto2.TestAllTypesProto2::class,
        )

    val extensionBytes: InternalExtensionDescriptor<com.google.protobuf_test_messages.editions.proto2.TestAllTypesProto2, ByteString> = 
        InternalExtensionDescriptor.bytes(
            fieldNumber = 134,
            name = "extensionBytes",
            extendee = com.google.protobuf_test_messages.editions.proto2.TestAllTypesProto2::class,
        )

    val groupfield: InternalExtensionDescriptor<com.google.protobuf_test_messages.editions.proto2.TestAllTypesProto2, GroupField> = 
        InternalExtensionDescriptor.message(
            fieldNumber = 121,
            name = "groupfield",
            extendee = com.google.protobuf_test_messages.editions.proto2.TestAllTypesProto2::class,
            valueType = GroupField::class,
            default = { GroupFieldInternal.DEFAULT },
            asInternal = { it.asInternal() },
            encodeWith = { value, encoder, config -> value.asInternal().encodeWith(encoder, config) },
            decodeWith = { value, decoder, config -> GroupFieldInternal.decodeWith(value.asInternal(), decoder, config) },
        )

    object TestAllTypesProto2 {
        object MessageSetCorrectExtension1 {
            val messageSetExtension: InternalExtensionDescriptor<com.google.protobuf_test_messages.editions.proto2.TestAllTypesProto2.MessageSetCorrect, com.google.protobuf_test_messages.editions.proto2.TestAllTypesProto2.MessageSetCorrectExtension1> = 
                InternalExtensionDescriptor.message(
                    fieldNumber = 1547769,
                    name = "messageSetExtension",
                    extendee = com.google.protobuf_test_messages.editions.proto2.TestAllTypesProto2.MessageSetCorrect::class,
                    valueType = com.google.protobuf_test_messages.editions.proto2.TestAllTypesProto2.MessageSetCorrectExtension1::class,
                    default = { TestAllTypesProto2Internal.MessageSetCorrectExtension1Internal.DEFAULT },
                    asInternal = { it.asInternal() },
                    encodeWith = { value, encoder, config -> value.asInternal().encodeWith(encoder, config) },
                    decodeWith = { value, decoder, config -> TestAllTypesProto2Internal.MessageSetCorrectExtension1Internal.decodeWith(value.asInternal(), decoder, config) },
                )
        }

        object MessageSetCorrectExtension2 {
            val messageSetExtension: InternalExtensionDescriptor<com.google.protobuf_test_messages.editions.proto2.TestAllTypesProto2.MessageSetCorrect, com.google.protobuf_test_messages.editions.proto2.TestAllTypesProto2.MessageSetCorrectExtension2> = 
                InternalExtensionDescriptor.message(
                    fieldNumber = 4135312,
                    name = "messageSetExtension",
                    extendee = com.google.protobuf_test_messages.editions.proto2.TestAllTypesProto2.MessageSetCorrect::class,
                    valueType = com.google.protobuf_test_messages.editions.proto2.TestAllTypesProto2.MessageSetCorrectExtension2::class,
                    default = { TestAllTypesProto2Internal.MessageSetCorrectExtension2Internal.DEFAULT },
                    asInternal = { it.asInternal() },
                    encodeWith = { value, encoder, config -> value.asInternal().encodeWith(encoder, config) },
                    decodeWith = { value, decoder, config -> TestAllTypesProto2Internal.MessageSetCorrectExtension2Internal.decodeWith(value.asInternal(), decoder, config) },
                )
        }

        object ExtensionWithOneof {
            val extensionWithOneof: InternalExtensionDescriptor<com.google.protobuf_test_messages.editions.proto2.TestAllTypesProto2.MessageSetCorrect, com.google.protobuf_test_messages.editions.proto2.TestAllTypesProto2.ExtensionWithOneof> = 
                InternalExtensionDescriptor.message(
                    fieldNumber = 123456789,
                    name = "extensionWithOneof",
                    extendee = com.google.protobuf_test_messages.editions.proto2.TestAllTypesProto2.MessageSetCorrect::class,
                    valueType = com.google.protobuf_test_messages.editions.proto2.TestAllTypesProto2.ExtensionWithOneof::class,
                    default = { TestAllTypesProto2Internal.ExtensionWithOneofInternal.DEFAULT },
                    asInternal = { it.asInternal() },
                    encodeWith = { value, encoder, config -> value.asInternal().encodeWith(encoder, config) },
                    decodeWith = { value, decoder, config -> TestAllTypesProto2Internal.ExtensionWithOneofInternal.decodeWith(value.asInternal(), decoder, config) },
                )
        }
    }

    object TestAllRequiredTypesProto2 {
        object MessageSetCorrectExtension1 {
            val messageSetExtension: InternalExtensionDescriptor<com.google.protobuf_test_messages.editions.proto2.TestAllRequiredTypesProto2.MessageSetCorrect, com.google.protobuf_test_messages.editions.proto2.TestAllRequiredTypesProto2.MessageSetCorrectExtension1> = 
                InternalExtensionDescriptor.message(
                    fieldNumber = 1547769,
                    name = "messageSetExtension",
                    extendee = com.google.protobuf_test_messages.editions.proto2.TestAllRequiredTypesProto2.MessageSetCorrect::class,
                    valueType = com.google.protobuf_test_messages.editions.proto2.TestAllRequiredTypesProto2.MessageSetCorrectExtension1::class,
                    default = { TestAllRequiredTypesProto2Internal.MessageSetCorrectExtension1Internal.DEFAULT },
                    asInternal = { it.asInternal() },
                    encodeWith = { value, encoder, config -> value.asInternal().encodeWith(encoder, config) },
                    decodeWith = { value, decoder, config -> TestAllRequiredTypesProto2Internal.MessageSetCorrectExtension1Internal.decodeWith(value.asInternal(), decoder, config) },
                )
        }

        object MessageSetCorrectExtension2 {
            val messageSetExtension: InternalExtensionDescriptor<com.google.protobuf_test_messages.editions.proto2.TestAllRequiredTypesProto2.MessageSetCorrect, com.google.protobuf_test_messages.editions.proto2.TestAllRequiredTypesProto2.MessageSetCorrectExtension2> = 
                InternalExtensionDescriptor.message(
                    fieldNumber = 4135312,
                    name = "messageSetExtension",
                    extendee = com.google.protobuf_test_messages.editions.proto2.TestAllRequiredTypesProto2.MessageSetCorrect::class,
                    valueType = com.google.protobuf_test_messages.editions.proto2.TestAllRequiredTypesProto2.MessageSetCorrectExtension2::class,
                    default = { TestAllRequiredTypesProto2Internal.MessageSetCorrectExtension2Internal.DEFAULT },
                    asInternal = { it.asInternal() },
                    encodeWith = { value, encoder, config -> value.asInternal().encodeWith(encoder, config) },
                    decodeWith = { value, decoder, config -> TestAllRequiredTypesProto2Internal.MessageSetCorrectExtension2Internal.decodeWith(value.asInternal(), decoder, config) },
                )
        }
    }
}
