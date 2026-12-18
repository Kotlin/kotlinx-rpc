@file:OptIn(ExperimentalRpcApi::class, InternalRpcApi::class)
@file:Suppress("PropertyName", "CanBeVal", "ConstPropertyName", "LocalVariableName", "DuplicatedCode")

package com.google.protobuf_test_messages.edition2023

import kotlin.reflect.cast
import kotlinx.io.Buffer
import kotlinx.io.bytestring.ByteString
import kotlinx.protobuf.ProtoConfig
import kotlinx.protobuf.ProtobufDecodingException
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
class ComplexMessageInternal: ComplexMessage.Builder, InternalMessage(fieldsWithPresence = 1) {
    @InternalRpcApi
    internal object PresenceIndices {
        const val d: Int = 0
    }

    @InternalRpcApi
    override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    override val _unknownFields: Buffer = Buffer()

    internal val __dDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate(PresenceIndices.d) { 0 }
    override var d: Int by __dDelegate

    override fun clearD() {
        __dDelegate.clearField(this)
    }

    private val _owner: ComplexMessageInternal = this

    @InternalRpcApi
    val _presence: ComplexMessagePresence = object : ComplexMessagePresence, InternalPresenceObject {
        override val _message: ComplexMessageInternal get() = _owner

        override val hasD: Boolean get() = presenceMask[PresenceIndices.d]
    }

    override fun hashCode(): Int {
        var result = if (presenceMask[PresenceIndices.d]) this.d.hashCode() else 0
        return result
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as ComplexMessageInternal
        if (presenceMask != other.presenceMask) return false
        return !presenceMask[PresenceIndices.d] || this.d == other.d
    }

    override fun toString(): String {
        return asString()
    }

    fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val nextIndentString = " ".repeat(indent + 4)
        val builder = StringBuilder()
        builder.appendLine("ComplexMessage(")
        if (presenceMask[PresenceIndices.d]) {
            builder.appendLine("${nextIndentString}d=${this.d},")
        } else {
            builder.appendLine("${nextIndentString}d=<unset>,")
        }

        builder.append("${indentString})")
        return builder.toString()
    }

    override fun copyInternal(): ComplexMessageInternal {
        return copyInternal { }
    }

    @InternalRpcApi
    fun copyInternal(body: ComplexMessageInternal.() -> Unit): ComplexMessageInternal {
        val copy = ComplexMessageInternal()
        if (presenceMask[PresenceIndices.d]) {
            copy.d = this.d
        }

        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    object CODEC: ProtoMessageCodec<ComplexMessage, ComplexMessageInternal>() {
        override fun asInternal(value: ComplexMessage): ComplexMessageInternal {
            return value.asInternal()
        }

        override fun newInternal(): ComplexMessageInternal {
            return ComplexMessageInternal()
        }

        override fun encodeWith(
            message: ComplexMessageInternal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        override fun decodeWith(
            message: ComplexMessageInternal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            ComplexMessageInternal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    object MARSHALLER: ProtoGrpcMarshaller<ComplexMessage>(CODEC)

    @InternalRpcApi
    object DESCRIPTOR: ProtoDescriptor<ComplexMessage> {
        override val fullName: String = "protobuf_test_messages.editions.ComplexMessage"

        override val codec: ProtoMessageCodec<ComplexMessage, *> get() = CODEC
    }

    @InternalRpcApi
    companion object {
        val DEFAULT: ComplexMessage by lazy { ComplexMessageInternal() }
    }
}

@InternalRpcApi
@GeneratedProtoOneOfs(names = ["oneofField"])
class TestAllTypesEdition2023Internal: TestAllTypesEdition2023.Builder, InternalMessage(fieldsWithPresence = 33) {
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
        const val groupliketype: Int = 31
        const val delimitedField: Int = 32
    }

    @InternalRpcApi
    override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    override val _unknownFields: Buffer = Buffer()

    private var _oneofFieldRef: Any? = null
    private var _oneofFieldNum: Long = 0L

    @InternalRpcApi
    val _oneofFieldCase: TestAllTypesEdition2023OneofFieldCase get() = when {
        presenceMask[PresenceIndices.oneofUint32] -> TestAllTypesEdition2023OneofFieldCase.ONEOF_UINT32
        presenceMask[PresenceIndices.oneofNestedMessage] -> TestAllTypesEdition2023OneofFieldCase.ONEOF_NESTED_MESSAGE
        presenceMask[PresenceIndices.oneofString] -> TestAllTypesEdition2023OneofFieldCase.ONEOF_STRING
        presenceMask[PresenceIndices.oneofBytes] -> TestAllTypesEdition2023OneofFieldCase.ONEOF_BYTES
        presenceMask[PresenceIndices.oneofBool] -> TestAllTypesEdition2023OneofFieldCase.ONEOF_BOOL
        presenceMask[PresenceIndices.oneofUint64] -> TestAllTypesEdition2023OneofFieldCase.ONEOF_UINT64
        presenceMask[PresenceIndices.oneofFloat] -> TestAllTypesEdition2023OneofFieldCase.ONEOF_FLOAT
        presenceMask[PresenceIndices.oneofDouble] -> TestAllTypesEdition2023OneofFieldCase.ONEOF_DOUBLE
        presenceMask[PresenceIndices.oneofEnum] -> TestAllTypesEdition2023OneofFieldCase.ONEOF_ENUM
        else -> TestAllTypesEdition2023OneofFieldCase.NOT_SET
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

    internal val __optionalNestedMessageDelegate: MsgFieldDelegate<TestAllTypesEdition2023.NestedMessage> = MsgFieldDelegate(PresenceIndices.optionalNestedMessage) { NestedMessageInternal.DEFAULT }
    override var optionalNestedMessage: TestAllTypesEdition2023.NestedMessage by __optionalNestedMessageDelegate
    override fun clearOptionalNestedMessage() {
        __optionalNestedMessageDelegate.clearField(this)
    }

    internal val __optionalForeignMessageDelegate: MsgFieldDelegate<ForeignMessageEdition2023> = MsgFieldDelegate(PresenceIndices.optionalForeignMessage) { ForeignMessageEdition2023Internal.DEFAULT }
    override var optionalForeignMessage: ForeignMessageEdition2023 by __optionalForeignMessageDelegate
    override fun clearOptionalForeignMessage() {
        __optionalForeignMessageDelegate.clearField(this)
    }

    internal val __optionalNestedEnumDelegate: MsgFieldDelegate<TestAllTypesEdition2023.NestedEnum> = MsgFieldDelegate(PresenceIndices.optionalNestedEnum) { TestAllTypesEdition2023.NestedEnum.FOO }
    override var optionalNestedEnum: TestAllTypesEdition2023.NestedEnum by __optionalNestedEnumDelegate
    override fun clearOptionalNestedEnum() {
        __optionalNestedEnumDelegate.clearField(this)
    }

    internal val __optionalForeignEnumDelegate: MsgFieldDelegate<ForeignEnumEdition2023> = MsgFieldDelegate(PresenceIndices.optionalForeignEnum) { ForeignEnumEdition2023.FOREIGN_FOO }
    override var optionalForeignEnum: ForeignEnumEdition2023 by __optionalForeignEnumDelegate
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

    internal val __recursiveMessageDelegate: MsgFieldDelegate<TestAllTypesEdition2023> = MsgFieldDelegate(PresenceIndices.recursiveMessage) { DEFAULT }
    override var recursiveMessage: TestAllTypesEdition2023 by __recursiveMessageDelegate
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
    internal val __repeatedNestedMessageDelegate: MsgFieldDelegate<List<TestAllTypesEdition2023.NestedMessage>> = MsgFieldDelegate { emptyList() }
    override var repeatedNestedMessage: List<TestAllTypesEdition2023.NestedMessage> by __repeatedNestedMessageDelegate
    internal val __repeatedForeignMessageDelegate: MsgFieldDelegate<List<ForeignMessageEdition2023>> = MsgFieldDelegate { emptyList() }
    override var repeatedForeignMessage: List<ForeignMessageEdition2023> by __repeatedForeignMessageDelegate
    internal val __repeatedNestedEnumDelegate: MsgFieldDelegate<List<TestAllTypesEdition2023.NestedEnum>> = MsgFieldDelegate { emptyList() }
    override var repeatedNestedEnum: List<TestAllTypesEdition2023.NestedEnum> by __repeatedNestedEnumDelegate
    internal var __repeatedNestedEnumPackedSize: Int = -1
    internal val __repeatedForeignEnumDelegate: MsgFieldDelegate<List<ForeignEnumEdition2023>> = MsgFieldDelegate { emptyList() }
    override var repeatedForeignEnum: List<ForeignEnumEdition2023> by __repeatedForeignEnumDelegate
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

    internal val __packedNestedEnumDelegate: MsgFieldDelegate<List<TestAllTypesEdition2023.NestedEnum>> = MsgFieldDelegate { emptyList() }
    override var packedNestedEnum: List<TestAllTypesEdition2023.NestedEnum> by __packedNestedEnumDelegate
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

    internal val __unpackedNestedEnumDelegate: MsgFieldDelegate<List<TestAllTypesEdition2023.NestedEnum>> = MsgFieldDelegate { emptyList() }
    override var unpackedNestedEnum: List<TestAllTypesEdition2023.NestedEnum> by __unpackedNestedEnumDelegate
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
    internal val __mapStringNestedMessageDelegate: MsgFieldDelegate<Map<String, TestAllTypesEdition2023.NestedMessage>> = MsgFieldDelegate { emptyMap() }
    override var mapStringNestedMessage: Map<String, TestAllTypesEdition2023.NestedMessage> by __mapStringNestedMessageDelegate
    internal val __mapStringForeignMessageDelegate: MsgFieldDelegate<Map<String, ForeignMessageEdition2023>> = MsgFieldDelegate { emptyMap() }
    override var mapStringForeignMessage: Map<String, ForeignMessageEdition2023> by __mapStringForeignMessageDelegate
    internal val __mapStringNestedEnumDelegate: MsgFieldDelegate<Map<String, TestAllTypesEdition2023.NestedEnum>> = MsgFieldDelegate { emptyMap() }
    override var mapStringNestedEnum: Map<String, TestAllTypesEdition2023.NestedEnum> by __mapStringNestedEnumDelegate
    internal val __mapStringForeignEnumDelegate: MsgFieldDelegate<Map<String, ForeignEnumEdition2023>> = MsgFieldDelegate { emptyMap() }
    override var mapStringForeignEnum: Map<String, ForeignEnumEdition2023> by __mapStringForeignEnumDelegate
    override var oneofUint32: UInt
        get() = if (presenceMask[PresenceIndices.oneofUint32]) _oneofFieldNum.toUInt() else 0u
        set(value) { presenceMask.setExclusive(PresenceIndices.oneofUint32, PresenceIndices.oneofUint32, PresenceIndices.oneofEnum); _oneofFieldNum = value.toLong(); _oneofFieldRef = null }

    override fun clearOneofUint32() {
        if (presenceMask[PresenceIndices.oneofUint32]) clearOneofField()
    }

    override var oneofNestedMessage: TestAllTypesEdition2023.NestedMessage
        get() = if (presenceMask[PresenceIndices.oneofNestedMessage]) (_oneofFieldRef as TestAllTypesEdition2023.NestedMessage) else NestedMessageInternal.DEFAULT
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

    override var oneofEnum: TestAllTypesEdition2023.NestedEnum
        get() = if (presenceMask[PresenceIndices.oneofEnum]) TestAllTypesEdition2023.NestedEnum.fromNumber(_oneofFieldNum.toInt()) else TestAllTypesEdition2023.NestedEnum.FOO
        set(value) { presenceMask.setExclusive(PresenceIndices.oneofEnum, PresenceIndices.oneofUint32, PresenceIndices.oneofEnum); _oneofFieldNum = value.number.toLong(); _oneofFieldRef = null }

    override fun clearOneofEnum() {
        if (presenceMask[PresenceIndices.oneofEnum]) clearOneofField()
    }

    internal val __groupliketypeDelegate: MsgFieldDelegate<TestAllTypesEdition2023.GroupLikeType> = MsgFieldDelegate(PresenceIndices.groupliketype) { GroupLikeTypeInternal.DEFAULT }
    override var groupliketype: TestAllTypesEdition2023.GroupLikeType by __groupliketypeDelegate
    override fun clearGroupliketype() {
        __groupliketypeDelegate.clearField(this)
    }

    internal val __delimitedFieldDelegate: MsgFieldDelegate<TestAllTypesEdition2023.GroupLikeType> = MsgFieldDelegate(PresenceIndices.delimitedField) { GroupLikeTypeInternal.DEFAULT }
    override var delimitedField: TestAllTypesEdition2023.GroupLikeType by __delimitedFieldDelegate
    override fun clearDelimitedField() {
        __delimitedFieldDelegate.clearField(this)
    }

    internal val __mapRecursiveDelegate: MsgFieldDelegate<Map<Int, TestAllTypesEdition2023>> = MsgFieldDelegate { emptyMap() }
    override var mapRecursive: Map<Int, TestAllTypesEdition2023> by __mapRecursiveDelegate

    private val _owner: TestAllTypesEdition2023Internal = this

    @InternalRpcApi
    val _presence: TestAllTypesEdition2023Presence = object : TestAllTypesEdition2023Presence, InternalPresenceObject {
        override val _message: TestAllTypesEdition2023Internal get() = _owner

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

        override val hasGroupliketype: Boolean get() = presenceMask[PresenceIndices.groupliketype]

        override val hasDelimitedField: Boolean get() = presenceMask[PresenceIndices.delimitedField]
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
            else -> 0
        }

        result = 31 * result + if (presenceMask[PresenceIndices.groupliketype]) this.groupliketype.hashCode() else 0
        result = 31 * result + if (presenceMask[PresenceIndices.delimitedField]) this.delimitedField.hashCode() else 0
        result = 31 * result + this.mapRecursive.hashCode()
        result = 31 * result + extensionsHashCode()
        return result
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as TestAllTypesEdition2023Internal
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
        if (presenceMask[PresenceIndices.groupliketype] && this.groupliketype != other.groupliketype) return false
        if (presenceMask[PresenceIndices.delimitedField] && this.delimitedField != other.delimitedField) return false
        if (this.mapRecursive != other.mapRecursive) return false
        return extensionsEqual(other)
    }

    override fun toString(): String {
        return asString()
    }

    fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val nextIndentString = " ".repeat(indent + 4)
        val builder = StringBuilder()
        builder.appendLine("TestAllTypesEdition2023(")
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

        if (presenceMask[PresenceIndices.groupliketype]) {
            builder.appendLine("${nextIndentString}groupliketype=${this.groupliketype.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}groupliketype=<unset>,")
        }

        if (presenceMask[PresenceIndices.delimitedField]) {
            builder.appendLine("${nextIndentString}delimitedField=${this.delimitedField.asInternal().asString(indent = indent + 4)},")
        } else {
            builder.appendLine("${nextIndentString}delimitedField=<unset>,")
        }

        builder.appendLine("${nextIndentString}mapRecursive=${this.mapRecursive},")
        builder.appendExtensions(nextIndentString)
        builder.append("${indentString})")
        return builder.toString()
    }

    override fun copyInternal(): TestAllTypesEdition2023Internal {
        return copyInternal { }
    }

    @InternalRpcApi
    fun copyInternal(
        body: TestAllTypesEdition2023Internal.() -> Unit,
    ): TestAllTypesEdition2023Internal {
        val copy = TestAllTypesEdition2023Internal()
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

        if (presenceMask[PresenceIndices.groupliketype]) {
            copy.groupliketype = this.groupliketype.copy()
        }

        if (presenceMask[PresenceIndices.delimitedField]) {
            copy.delimitedField = this.delimitedField.copy()
        }

        copy.mapRecursive = this.mapRecursive.mapValues { it.value.copy() }
        copy.copyExtensionsFrom(this)
        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    class NestedMessageInternal: TestAllTypesEdition2023.NestedMessage.Builder, InternalMessage(fieldsWithPresence = 2) {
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

        internal val __corecursiveDelegate: MsgFieldDelegate<TestAllTypesEdition2023> = MsgFieldDelegate(PresenceIndices.corecursive) { TestAllTypesEdition2023Internal.DEFAULT }
        override var corecursive: TestAllTypesEdition2023 by __corecursiveDelegate

        override fun clearCorecursive() {
            __corecursiveDelegate.clearField(this)
        }

        private val _owner: NestedMessageInternal = this

        @InternalRpcApi
        val _presence: TestAllTypesEdition2023Presence.NestedMessage = object : TestAllTypesEdition2023Presence.NestedMessage, InternalPresenceObject {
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
            builder.appendLine("TestAllTypesEdition2023.NestedMessage(")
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
        object CODEC: ProtoMessageCodec<TestAllTypesEdition2023.NestedMessage, NestedMessageInternal>() {
            override fun asInternal(
                value: TestAllTypesEdition2023.NestedMessage,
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
        object MARSHALLER: ProtoGrpcMarshaller<TestAllTypesEdition2023.NestedMessage>(CODEC)

        @InternalRpcApi
        object DESCRIPTOR: ProtoDescriptor<TestAllTypesEdition2023.NestedMessage> {
            override val fullName: String = "protobuf_test_messages.editions.TestAllTypesEdition2023.NestedMessage"

            override val codec: ProtoMessageCodec<TestAllTypesEdition2023.NestedMessage, *> get() = CODEC
        }

        @InternalRpcApi
        companion object {
            val DEFAULT: TestAllTypesEdition2023.NestedMessage by lazy { NestedMessageInternal() }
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
            builder.appendLine("TestAllTypesEdition2023.MapInt32Int32Entry(")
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
            builder.appendLine("TestAllTypesEdition2023.MapInt64Int64Entry(")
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
            builder.appendLine("TestAllTypesEdition2023.MapUint32Uint32Entry(")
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
            builder.appendLine("TestAllTypesEdition2023.MapUint64Uint64Entry(")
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
            builder.appendLine("TestAllTypesEdition2023.MapSint32Sint32Entry(")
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
            builder.appendLine("TestAllTypesEdition2023.MapSint64Sint64Entry(")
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
            builder.appendLine("TestAllTypesEdition2023.MapFixed32Fixed32Entry(")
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
            builder.appendLine("TestAllTypesEdition2023.MapFixed64Fixed64Entry(")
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
            builder.appendLine("TestAllTypesEdition2023.MapSfixed32Sfixed32Entry(")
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
            builder.appendLine("TestAllTypesEdition2023.MapSfixed64Sfixed64Entry(")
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
            builder.appendLine("TestAllTypesEdition2023.MapInt32FloatEntry(")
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
            builder.appendLine("TestAllTypesEdition2023.MapInt32DoubleEntry(")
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
            builder.appendLine("TestAllTypesEdition2023.MapBoolBoolEntry(")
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
            builder.appendLine("TestAllTypesEdition2023.MapStringStringEntry(")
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
            builder.appendLine("TestAllTypesEdition2023.MapStringBytesEntry(")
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
        internal val __valueDelegate: MsgFieldDelegate<TestAllTypesEdition2023.NestedMessage> = MsgFieldDelegate(PresenceIndices.value) { NestedMessageInternal.DEFAULT }
        var value: TestAllTypesEdition2023.NestedMessage by __valueDelegate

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
            builder.appendLine("TestAllTypesEdition2023.MapStringNestedMessageEntry(")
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
        internal val __valueDelegate: MsgFieldDelegate<ForeignMessageEdition2023> = MsgFieldDelegate(PresenceIndices.value) { ForeignMessageEdition2023Internal.DEFAULT }
        var value: ForeignMessageEdition2023 by __valueDelegate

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
            builder.appendLine("TestAllTypesEdition2023.MapStringForeignMessageEntry(")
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
        internal val __valueDelegate: MsgFieldDelegate<TestAllTypesEdition2023.NestedEnum> = MsgFieldDelegate(PresenceIndices.value) { TestAllTypesEdition2023.NestedEnum.FOO }
        var value: TestAllTypesEdition2023.NestedEnum by __valueDelegate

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
            builder.appendLine("TestAllTypesEdition2023.MapStringNestedEnumEntry(")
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
        internal val __valueDelegate: MsgFieldDelegate<ForeignEnumEdition2023> = MsgFieldDelegate(PresenceIndices.value) { ForeignEnumEdition2023.FOREIGN_FOO }
        var value: ForeignEnumEdition2023 by __valueDelegate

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
            builder.appendLine("TestAllTypesEdition2023.MapStringForeignEnumEntry(")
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
    class GroupLikeTypeInternal: TestAllTypesEdition2023.GroupLikeType.Builder, InternalMessage(fieldsWithPresence = 2) {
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

        private val _owner: GroupLikeTypeInternal = this

        @InternalRpcApi
        val _presence: TestAllTypesEdition2023Presence.GroupLikeType = object : TestAllTypesEdition2023Presence.GroupLikeType, InternalPresenceObject {
            override val _message: GroupLikeTypeInternal get() = _owner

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
            other as GroupLikeTypeInternal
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
            builder.appendLine("TestAllTypesEdition2023.GroupLikeType(")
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

        override fun copyInternal(): GroupLikeTypeInternal {
            return copyInternal { }
        }

        @InternalRpcApi
        fun copyInternal(body: GroupLikeTypeInternal.() -> Unit): GroupLikeTypeInternal {
            val copy = GroupLikeTypeInternal()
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
        object CODEC: ProtoMessageCodec<TestAllTypesEdition2023.GroupLikeType, GroupLikeTypeInternal>() {
            override fun asInternal(
                value: TestAllTypesEdition2023.GroupLikeType,
            ): GroupLikeTypeInternal {
                return value.asInternal()
            }

            override fun newInternal(): GroupLikeTypeInternal {
                return GroupLikeTypeInternal()
            }

            override fun encodeWith(
                message: GroupLikeTypeInternal,
                encoder: WireEncoder,
                config: ProtoConfig?,
            ) {
                message.encodeWith(encoder, config)
            }

            override fun decodeWith(
                message: GroupLikeTypeInternal,
                decoder: WireDecoder,
                config: ProtoConfig?,
            ) {
                GroupLikeTypeInternal.decodeWith(message, decoder, config, null)
            }
        }

        @InternalRpcApi
        object MARSHALLER: ProtoGrpcMarshaller<TestAllTypesEdition2023.GroupLikeType>(CODEC)

        @InternalRpcApi
        object DESCRIPTOR: ProtoDescriptor<TestAllTypesEdition2023.GroupLikeType> {
            override val fullName: String = "protobuf_test_messages.editions.TestAllTypesEdition2023.GroupLikeType"

            override val codec: ProtoMessageCodec<TestAllTypesEdition2023.GroupLikeType, *> get() = CODEC
        }

        @InternalRpcApi
        companion object {
            val DEFAULT: TestAllTypesEdition2023.GroupLikeType by lazy { GroupLikeTypeInternal() }
        }
    }

    @InternalRpcApi
    class MapRecursiveEntryInternal: InternalMessage(fieldsWithPresence = 2) {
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
        internal val __valueDelegate: MsgFieldDelegate<TestAllTypesEdition2023> = MsgFieldDelegate(PresenceIndices.value) { DEFAULT }
        var value: TestAllTypesEdition2023 by __valueDelegate

        override fun hashCode(): Int {
            var result = if (presenceMask[PresenceIndices.key]) this.key.hashCode() else 0
            result = 31 * result + if (presenceMask[PresenceIndices.value]) this.value.hashCode() else 0
            return result
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other == null || this::class != other::class) return false
            other as MapRecursiveEntryInternal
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
            builder.appendLine("TestAllTypesEdition2023.MapRecursiveEntry(")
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

        override fun copyInternal(): MapRecursiveEntryInternal {
            return this
        }

        @InternalRpcApi
        companion object
    }

    @InternalRpcApi
    object CODEC: ProtoMessageCodec<TestAllTypesEdition2023, TestAllTypesEdition2023Internal>() {
        override fun asInternal(value: TestAllTypesEdition2023): TestAllTypesEdition2023Internal {
            return value.asInternal()
        }

        override fun newInternal(): TestAllTypesEdition2023Internal {
            return TestAllTypesEdition2023Internal()
        }

        override fun encodeWith(
            message: TestAllTypesEdition2023Internal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        override fun decodeWith(
            message: TestAllTypesEdition2023Internal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            TestAllTypesEdition2023Internal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    object MARSHALLER: ProtoGrpcMarshaller<TestAllTypesEdition2023>(CODEC)

    @InternalRpcApi
    object DESCRIPTOR: ProtoDescriptor<TestAllTypesEdition2023> {
        override val fullName: String = "protobuf_test_messages.editions.TestAllTypesEdition2023"

        override val codec: ProtoMessageCodec<TestAllTypesEdition2023, *> get() = CODEC
    }

    @InternalRpcApi
    companion object {
        val DEFAULT: TestAllTypesEdition2023 by lazy { TestAllTypesEdition2023Internal() }
    }
}

@InternalRpcApi
class ForeignMessageEdition2023Internal: ForeignMessageEdition2023.Builder, InternalMessage(fieldsWithPresence = 1) {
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

    private val _owner: ForeignMessageEdition2023Internal = this

    @InternalRpcApi
    val _presence: ForeignMessageEdition2023Presence = object : ForeignMessageEdition2023Presence, InternalPresenceObject {
        override val _message: ForeignMessageEdition2023Internal get() = _owner

        override val hasC: Boolean get() = presenceMask[PresenceIndices.c]
    }

    override fun hashCode(): Int {
        var result = if (presenceMask[PresenceIndices.c]) this.c.hashCode() else 0
        return result
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as ForeignMessageEdition2023Internal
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
        builder.appendLine("ForeignMessageEdition2023(")
        if (presenceMask[PresenceIndices.c]) {
            builder.appendLine("${nextIndentString}c=${this.c},")
        } else {
            builder.appendLine("${nextIndentString}c=<unset>,")
        }

        builder.append("${indentString})")
        return builder.toString()
    }

    override fun copyInternal(): ForeignMessageEdition2023Internal {
        return copyInternal { }
    }

    @InternalRpcApi
    fun copyInternal(
        body: ForeignMessageEdition2023Internal.() -> Unit,
    ): ForeignMessageEdition2023Internal {
        val copy = ForeignMessageEdition2023Internal()
        if (presenceMask[PresenceIndices.c]) {
            copy.c = this.c
        }

        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    object CODEC: ProtoMessageCodec<ForeignMessageEdition2023, ForeignMessageEdition2023Internal>() {
        override fun asInternal(
            value: ForeignMessageEdition2023,
        ): ForeignMessageEdition2023Internal {
            return value.asInternal()
        }

        override fun newInternal(): ForeignMessageEdition2023Internal {
            return ForeignMessageEdition2023Internal()
        }

        override fun encodeWith(
            message: ForeignMessageEdition2023Internal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        override fun decodeWith(
            message: ForeignMessageEdition2023Internal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            ForeignMessageEdition2023Internal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    object MARSHALLER: ProtoGrpcMarshaller<ForeignMessageEdition2023>(CODEC)

    @InternalRpcApi
    object DESCRIPTOR: ProtoDescriptor<ForeignMessageEdition2023> {
        override val fullName: String = "protobuf_test_messages.editions.ForeignMessageEdition2023"

        override val codec: ProtoMessageCodec<ForeignMessageEdition2023, *> get() = CODEC
    }

    @InternalRpcApi
    companion object {
        val DEFAULT: ForeignMessageEdition2023 by lazy { ForeignMessageEdition2023Internal() }
    }
}

@InternalRpcApi
class GroupLikeTypeInternal: GroupLikeType.Builder, InternalMessage(fieldsWithPresence = 1) {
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

    private val _owner: GroupLikeTypeInternal = this

    @InternalRpcApi
    val _presence: GroupLikeTypePresence = object : GroupLikeTypePresence, InternalPresenceObject {
        override val _message: GroupLikeTypeInternal get() = _owner

        override val hasC: Boolean get() = presenceMask[PresenceIndices.c]
    }

    override fun hashCode(): Int {
        var result = if (presenceMask[PresenceIndices.c]) this.c.hashCode() else 0
        return result
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as GroupLikeTypeInternal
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
        builder.appendLine("GroupLikeType(")
        if (presenceMask[PresenceIndices.c]) {
            builder.appendLine("${nextIndentString}c=${this.c},")
        } else {
            builder.appendLine("${nextIndentString}c=<unset>,")
        }

        builder.append("${indentString})")
        return builder.toString()
    }

    override fun copyInternal(): GroupLikeTypeInternal {
        return copyInternal { }
    }

    @InternalRpcApi
    fun copyInternal(body: GroupLikeTypeInternal.() -> Unit): GroupLikeTypeInternal {
        val copy = GroupLikeTypeInternal()
        if (presenceMask[PresenceIndices.c]) {
            copy.c = this.c
        }

        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    object CODEC: ProtoMessageCodec<GroupLikeType, GroupLikeTypeInternal>() {
        override fun asInternal(value: GroupLikeType): GroupLikeTypeInternal {
            return value.asInternal()
        }

        override fun newInternal(): GroupLikeTypeInternal {
            return GroupLikeTypeInternal()
        }

        override fun encodeWith(
            message: GroupLikeTypeInternal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        override fun decodeWith(
            message: GroupLikeTypeInternal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            GroupLikeTypeInternal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    object MARSHALLER: ProtoGrpcMarshaller<GroupLikeType>(CODEC)

    @InternalRpcApi
    object DESCRIPTOR: ProtoDescriptor<GroupLikeType> {
        override val fullName: String = "protobuf_test_messages.editions.GroupLikeType"

        override val codec: ProtoMessageCodec<GroupLikeType, *> get() = CODEC
    }

    @InternalRpcApi
    companion object {
        val DEFAULT: GroupLikeType by lazy { GroupLikeTypeInternal() }
    }
}

private object ComplexMessageInternalTags {
    const val D: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
}

private object TestAllTypesEdition2023InternalTags {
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
    const val GROUPLIKETYPE: Int = (201 shl WireTag.TYPE_BITS) or WireType.START_GROUP
    const val DELIMITED_FIELD: Int = (202 shl WireTag.TYPE_BITS) or WireType.START_GROUP
    const val MAP_RECURSIVE: Int = (301 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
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

    object GroupLikeTypeInternalTags {
        const val GROUP_INT32: Int = (202 shl WireTag.TYPE_BITS) or WireType.VARINT
        const val GROUP_UINT32: Int = (203 shl WireTag.TYPE_BITS) or WireType.VARINT
    }

    object MapRecursiveEntryInternalTags {
        const val KEY: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
        const val VALUE: Int = (2 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    }
}

private object ForeignMessageEdition2023InternalTags {
    const val C: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
}

private object GroupLikeTypeInternalTags {
    const val C: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
}

@InternalRpcApi
fun ComplexMessageInternal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (presenceMask[ComplexMessageInternal.PresenceIndices.d]) {
        encoder.writeInt32(fieldNr = 1, value = this.d)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
fun ComplexMessageInternal.Companion.decodeWith(
    msg: ComplexMessageInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            ComplexMessageInternalTags.D -> {
                msg.d = decoder.readInt32()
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

private fun ComplexMessageInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[ComplexMessageInternal.PresenceIndices.d]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int32(this.d)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun ComplexMessage.asInternal(): ComplexMessageInternal {
    return this as? ComplexMessageInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalInt32]) {
        encoder.writeInt32(fieldNr = 1, value = this.optionalInt32)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalInt64]) {
        encoder.writeInt64(fieldNr = 2, value = this.optionalInt64)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalUint32]) {
        encoder.writeUInt32(fieldNr = 3, value = this.optionalUint32)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalUint64]) {
        encoder.writeUInt64(fieldNr = 4, value = this.optionalUint64)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalSint32]) {
        encoder.writeSInt32(fieldNr = 5, value = this.optionalSint32)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalSint64]) {
        encoder.writeSInt64(fieldNr = 6, value = this.optionalSint64)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalFixed32]) {
        encoder.writeFixed32(fieldNr = 7, value = this.optionalFixed32)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalFixed64]) {
        encoder.writeFixed64(fieldNr = 8, value = this.optionalFixed64)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalSfixed32]) {
        encoder.writeSFixed32(fieldNr = 9, value = this.optionalSfixed32)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalSfixed64]) {
        encoder.writeSFixed64(fieldNr = 10, value = this.optionalSfixed64)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalFloat]) {
        encoder.writeFloat(fieldNr = 11, value = this.optionalFloat)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalDouble]) {
        encoder.writeDouble(fieldNr = 12, value = this.optionalDouble)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalBool]) {
        encoder.writeBool(fieldNr = 13, value = this.optionalBool)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalString]) {
        encoder.writeString(fieldNr = 14, value = this.optionalString)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalBytes]) {
        encoder.writeBytes(fieldNr = 15, value = this.optionalBytes)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalNestedMessage]) {
        encoder.writeMessage(fieldNr = 18, value = this.optionalNestedMessage.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalForeignMessage]) {
        encoder.writeMessage(fieldNr = 19, value = this.optionalForeignMessage.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalNestedEnum]) {
        encoder.writeEnum(fieldNr = 21, value = this.optionalNestedEnum.number)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalForeignEnum]) {
        encoder.writeEnum(fieldNr = 22, value = this.optionalForeignEnum.number)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalStringPiece]) {
        encoder.writeString(fieldNr = 24, value = this.optionalStringPiece)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalCord]) {
        encoder.writeString(fieldNr = 25, value = this.optionalCord)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.recursiveMessage]) {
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
            TestAllTypesEdition2023Internal.MapInt32Int32EntryInternal().apply {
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
            TestAllTypesEdition2023Internal.MapInt64Int64EntryInternal().apply {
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
            TestAllTypesEdition2023Internal.MapUint32Uint32EntryInternal().apply {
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
            TestAllTypesEdition2023Internal.MapUint64Uint64EntryInternal().apply {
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
            TestAllTypesEdition2023Internal.MapSint32Sint32EntryInternal().apply {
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
            TestAllTypesEdition2023Internal.MapSint64Sint64EntryInternal().apply {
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
            TestAllTypesEdition2023Internal.MapFixed32Fixed32EntryInternal().apply {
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
            TestAllTypesEdition2023Internal.MapFixed64Fixed64EntryInternal().apply {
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
            TestAllTypesEdition2023Internal.MapSfixed32Sfixed32EntryInternal().apply {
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
            TestAllTypesEdition2023Internal.MapSfixed64Sfixed64EntryInternal().apply {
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
            TestAllTypesEdition2023Internal.MapInt32FloatEntryInternal().apply {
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
            TestAllTypesEdition2023Internal.MapInt32DoubleEntryInternal().apply {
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
            TestAllTypesEdition2023Internal.MapBoolBoolEntryInternal().apply {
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
            TestAllTypesEdition2023Internal.MapStringStringEntryInternal().apply {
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
            TestAllTypesEdition2023Internal.MapStringBytesEntryInternal().apply {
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
            TestAllTypesEdition2023Internal.MapStringNestedMessageEntryInternal().apply {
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
            TestAllTypesEdition2023Internal.MapStringForeignMessageEntryInternal().apply {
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
            TestAllTypesEdition2023Internal.MapStringNestedEnumEntryInternal().apply {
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
            TestAllTypesEdition2023Internal.MapStringForeignEnumEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            .also { entry ->
                encoder.writeMessage(fieldNr = 74, value = entry.asInternal()) { encoder -> encodeWith(encoder, config) }
            }
        }
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.oneofUint32]) {
        encoder.writeUInt32(fieldNr = 111, value = this.oneofUint32)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.oneofNestedMessage]) {
        encoder.writeMessage(fieldNr = 112, value = this.oneofNestedMessage.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.oneofString]) {
        encoder.writeString(fieldNr = 113, value = this.oneofString)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.oneofBytes]) {
        encoder.writeBytes(fieldNr = 114, value = this.oneofBytes)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.oneofBool]) {
        encoder.writeBool(fieldNr = 115, value = this.oneofBool)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.oneofUint64]) {
        encoder.writeUInt64(fieldNr = 116, value = this.oneofUint64)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.oneofFloat]) {
        encoder.writeFloat(fieldNr = 117, value = this.oneofFloat)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.oneofDouble]) {
        encoder.writeDouble(fieldNr = 118, value = this.oneofDouble)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.oneofEnum]) {
        encoder.writeEnum(fieldNr = 119, value = this.oneofEnum.number)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.groupliketype]) {
        encoder.writeGroupMessage(fieldNr = 201, value = this.groupliketype.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.delimitedField]) {
        encoder.writeGroupMessage(fieldNr = 202, value = this.delimitedField.asInternal()) { encoder -> encodeWith(encoder, config) }
    }

    if (this.mapRecursive.isNotEmpty()) {
        this.mapRecursive.forEach { kEntry ->
            TestAllTypesEdition2023Internal.MapRecursiveEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            .also { entry ->
                encoder.writeMessage(fieldNr = 301, value = entry.asInternal()) { encoder -> encodeWith(encoder, config) }
            }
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
fun TestAllTypesEdition2023Internal.Companion.decodeWith(
    msg: TestAllTypesEdition2023Internal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    val knownExtensions = config?.extensionRegistry?.getAllExtensionsForMessage(TestAllTypesEdition2023::class) ?: emptyMap()
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesEdition2023InternalTags.OPTIONAL_INT32 -> {
                msg.optionalInt32 = decoder.readInt32()
            }
            TestAllTypesEdition2023InternalTags.OPTIONAL_INT64 -> {
                msg.optionalInt64 = decoder.readInt64()
            }
            TestAllTypesEdition2023InternalTags.OPTIONAL_UINT32 -> {
                msg.optionalUint32 = decoder.readUInt32()
            }
            TestAllTypesEdition2023InternalTags.OPTIONAL_UINT64 -> {
                msg.optionalUint64 = decoder.readUInt64()
            }
            TestAllTypesEdition2023InternalTags.OPTIONAL_SINT32 -> {
                msg.optionalSint32 = decoder.readSInt32()
            }
            TestAllTypesEdition2023InternalTags.OPTIONAL_SINT64 -> {
                msg.optionalSint64 = decoder.readSInt64()
            }
            TestAllTypesEdition2023InternalTags.OPTIONAL_FIXED32 -> {
                msg.optionalFixed32 = decoder.readFixed32()
            }
            TestAllTypesEdition2023InternalTags.OPTIONAL_FIXED64 -> {
                msg.optionalFixed64 = decoder.readFixed64()
            }
            TestAllTypesEdition2023InternalTags.OPTIONAL_SFIXED32 -> {
                msg.optionalSfixed32 = decoder.readSFixed32()
            }
            TestAllTypesEdition2023InternalTags.OPTIONAL_SFIXED64 -> {
                msg.optionalSfixed64 = decoder.readSFixed64()
            }
            TestAllTypesEdition2023InternalTags.OPTIONAL_FLOAT -> {
                msg.optionalFloat = decoder.readFloat()
            }
            TestAllTypesEdition2023InternalTags.OPTIONAL_DOUBLE -> {
                msg.optionalDouble = decoder.readDouble()
            }
            TestAllTypesEdition2023InternalTags.OPTIONAL_BOOL -> {
                msg.optionalBool = decoder.readBool()
            }
            TestAllTypesEdition2023InternalTags.OPTIONAL_STRING -> {
                msg.optionalString = decoder.readString()
            }
            TestAllTypesEdition2023InternalTags.OPTIONAL_BYTES -> {
                msg.optionalBytes = decoder.readBytes()
            }
            TestAllTypesEdition2023InternalTags.OPTIONAL_NESTED_MESSAGE -> {
                val target = msg.__optionalNestedMessageDelegate.getOrCreate(msg) { TestAllTypesEdition2023Internal.NestedMessageInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> TestAllTypesEdition2023Internal.NestedMessageInternal.decodeWith(msg, decoder, config) }
            }
            TestAllTypesEdition2023InternalTags.OPTIONAL_FOREIGN_MESSAGE -> {
                val target = msg.__optionalForeignMessageDelegate.getOrCreate(msg) { ForeignMessageEdition2023Internal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> ForeignMessageEdition2023Internal.decodeWith(msg, decoder, config) }
            }
            TestAllTypesEdition2023InternalTags.OPTIONAL_NESTED_ENUM -> {
                msg.optionalNestedEnum = TestAllTypesEdition2023.NestedEnum.fromNumber(decoder.readEnum())
            }
            TestAllTypesEdition2023InternalTags.OPTIONAL_FOREIGN_ENUM -> {
                msg.optionalForeignEnum = ForeignEnumEdition2023.fromNumber(decoder.readEnum())
            }
            TestAllTypesEdition2023InternalTags.OPTIONAL_STRING_PIECE -> {
                msg.optionalStringPiece = decoder.readString()
            }
            TestAllTypesEdition2023InternalTags.OPTIONAL_CORD -> {
                msg.optionalCord = decoder.readString()
            }
            TestAllTypesEdition2023InternalTags.RECURSIVE_MESSAGE -> {
                val target = msg.__recursiveMessageDelegate.getOrCreate(msg) { TestAllTypesEdition2023Internal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> TestAllTypesEdition2023Internal.decodeWith(msg, decoder, config) }
            }
            TestAllTypesEdition2023InternalTags.REPEATED_INT32_PACKED -> {
                val target = msg.__repeatedInt32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                decoder.readPackedInt32(target)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_INT32 -> {
                val target = msg.__repeatedInt32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                val elem = decoder.readInt32()
                target.addInt(elem)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_INT64_PACKED -> {
                val target = msg.__repeatedInt64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                decoder.readPackedInt64(target)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_INT64 -> {
                val target = msg.__repeatedInt64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                val elem = decoder.readInt64()
                target.addLong(elem)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_UINT32_PACKED -> {
                val target = msg.__repeatedUint32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                decoder.readPackedUInt32(target)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_UINT32 -> {
                val target = msg.__repeatedUint32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                val elem = decoder.readUInt32()
                target.addUInt(elem)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_UINT64_PACKED -> {
                val target = msg.__repeatedUint64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                decoder.readPackedUInt64(target)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_UINT64 -> {
                val target = msg.__repeatedUint64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                val elem = decoder.readUInt64()
                target.addULong(elem)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_SINT32_PACKED -> {
                val target = msg.__repeatedSint32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                decoder.readPackedSInt32(target)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_SINT32 -> {
                val target = msg.__repeatedSint32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                val elem = decoder.readSInt32()
                target.addInt(elem)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_SINT64_PACKED -> {
                val target = msg.__repeatedSint64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                decoder.readPackedSInt64(target)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_SINT64 -> {
                val target = msg.__repeatedSint64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                val elem = decoder.readSInt64()
                target.addLong(elem)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_FIXED32_PACKED -> {
                val target = msg.__repeatedFixed32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                decoder.readPackedFixed32(target)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_FIXED32 -> {
                val target = msg.__repeatedFixed32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                val elem = decoder.readFixed32()
                target.addUInt(elem)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_FIXED64_PACKED -> {
                val target = msg.__repeatedFixed64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                decoder.readPackedFixed64(target)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_FIXED64 -> {
                val target = msg.__repeatedFixed64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                val elem = decoder.readFixed64()
                target.addULong(elem)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_SFIXED32_PACKED -> {
                val target = msg.__repeatedSfixed32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                decoder.readPackedSFixed32(target)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_SFIXED32 -> {
                val target = msg.__repeatedSfixed32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                val elem = decoder.readSFixed32()
                target.addInt(elem)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_SFIXED64_PACKED -> {
                val target = msg.__repeatedSfixed64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                decoder.readPackedSFixed64(target)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_SFIXED64 -> {
                val target = msg.__repeatedSfixed64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                val elem = decoder.readSFixed64()
                target.addLong(elem)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_FLOAT_PACKED -> {
                val target = msg.__repeatedFloatDelegate.getOrCreate(msg) { FloatArrayList() } as FloatArrayList
                decoder.readPackedFloat(target)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_FLOAT -> {
                val target = msg.__repeatedFloatDelegate.getOrCreate(msg) { FloatArrayList() } as FloatArrayList
                val elem = decoder.readFloat()
                target.addFloat(elem)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_DOUBLE_PACKED -> {
                val target = msg.__repeatedDoubleDelegate.getOrCreate(msg) { DoubleArrayList() } as DoubleArrayList
                decoder.readPackedDouble(target)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_DOUBLE -> {
                val target = msg.__repeatedDoubleDelegate.getOrCreate(msg) { DoubleArrayList() } as DoubleArrayList
                val elem = decoder.readDouble()
                target.addDouble(elem)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_BOOL_PACKED -> {
                val target = msg.__repeatedBoolDelegate.getOrCreate(msg) { BooleanArrayList() } as BooleanArrayList
                decoder.readPackedBool(target)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_BOOL -> {
                val target = msg.__repeatedBoolDelegate.getOrCreate(msg) { BooleanArrayList() } as BooleanArrayList
                val elem = decoder.readBool()
                target.addBoolean(elem)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_STRING -> {
                val target = msg.__repeatedStringDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = decoder.readString()
                target.add(elem)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_BYTES -> {
                val target = msg.__repeatedBytesDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = decoder.readBytes()
                target.add(elem)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_NESTED_MESSAGE -> {
                val target = msg.__repeatedNestedMessageDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = TestAllTypesEdition2023Internal.NestedMessageInternal()
                decoder.readMessage(elem.asInternal()) { msg, decoder -> TestAllTypesEdition2023Internal.NestedMessageInternal.decodeWith(msg, decoder, config) }
                target.add(elem)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_FOREIGN_MESSAGE -> {
                val target = msg.__repeatedForeignMessageDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = ForeignMessageEdition2023Internal()
                decoder.readMessage(elem.asInternal()) { msg, decoder -> ForeignMessageEdition2023Internal.decodeWith(msg, decoder, config) }
                target.add(elem)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_NESTED_ENUM_PACKED -> {
                val target = msg.__repeatedNestedEnumDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                decoder.readPackedEnum(target) { TestAllTypesEdition2023.NestedEnum.fromNumber(it) }
            }
            TestAllTypesEdition2023InternalTags.REPEATED_NESTED_ENUM -> {
                val target = msg.__repeatedNestedEnumDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = TestAllTypesEdition2023.NestedEnum.fromNumber(decoder.readEnum())
                target.add(elem)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_FOREIGN_ENUM_PACKED -> {
                val target = msg.__repeatedForeignEnumDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                decoder.readPackedEnum(target) { ForeignEnumEdition2023.fromNumber(it) }
            }
            TestAllTypesEdition2023InternalTags.REPEATED_FOREIGN_ENUM -> {
                val target = msg.__repeatedForeignEnumDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = ForeignEnumEdition2023.fromNumber(decoder.readEnum())
                target.add(elem)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_STRING_PIECE -> {
                val target = msg.__repeatedStringPieceDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = decoder.readString()
                target.add(elem)
            }
            TestAllTypesEdition2023InternalTags.REPEATED_CORD -> {
                val target = msg.__repeatedCordDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = decoder.readString()
                target.add(elem)
            }
            TestAllTypesEdition2023InternalTags.PACKED_INT32_PACKED -> {
                val target = msg.__packedInt32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                decoder.readPackedInt32(target)
            }
            TestAllTypesEdition2023InternalTags.PACKED_INT32 -> {
                val target = msg.__packedInt32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                val elem = decoder.readInt32()
                target.addInt(elem)
            }
            TestAllTypesEdition2023InternalTags.PACKED_INT64_PACKED -> {
                val target = msg.__packedInt64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                decoder.readPackedInt64(target)
            }
            TestAllTypesEdition2023InternalTags.PACKED_INT64 -> {
                val target = msg.__packedInt64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                val elem = decoder.readInt64()
                target.addLong(elem)
            }
            TestAllTypesEdition2023InternalTags.PACKED_UINT32_PACKED -> {
                val target = msg.__packedUint32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                decoder.readPackedUInt32(target)
            }
            TestAllTypesEdition2023InternalTags.PACKED_UINT32 -> {
                val target = msg.__packedUint32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                val elem = decoder.readUInt32()
                target.addUInt(elem)
            }
            TestAllTypesEdition2023InternalTags.PACKED_UINT64_PACKED -> {
                val target = msg.__packedUint64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                decoder.readPackedUInt64(target)
            }
            TestAllTypesEdition2023InternalTags.PACKED_UINT64 -> {
                val target = msg.__packedUint64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                val elem = decoder.readUInt64()
                target.addULong(elem)
            }
            TestAllTypesEdition2023InternalTags.PACKED_SINT32_PACKED -> {
                val target = msg.__packedSint32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                decoder.readPackedSInt32(target)
            }
            TestAllTypesEdition2023InternalTags.PACKED_SINT32 -> {
                val target = msg.__packedSint32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                val elem = decoder.readSInt32()
                target.addInt(elem)
            }
            TestAllTypesEdition2023InternalTags.PACKED_SINT64_PACKED -> {
                val target = msg.__packedSint64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                decoder.readPackedSInt64(target)
            }
            TestAllTypesEdition2023InternalTags.PACKED_SINT64 -> {
                val target = msg.__packedSint64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                val elem = decoder.readSInt64()
                target.addLong(elem)
            }
            TestAllTypesEdition2023InternalTags.PACKED_FIXED32_PACKED -> {
                val target = msg.__packedFixed32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                decoder.readPackedFixed32(target)
            }
            TestAllTypesEdition2023InternalTags.PACKED_FIXED32 -> {
                val target = msg.__packedFixed32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                val elem = decoder.readFixed32()
                target.addUInt(elem)
            }
            TestAllTypesEdition2023InternalTags.PACKED_FIXED64_PACKED -> {
                val target = msg.__packedFixed64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                decoder.readPackedFixed64(target)
            }
            TestAllTypesEdition2023InternalTags.PACKED_FIXED64 -> {
                val target = msg.__packedFixed64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                val elem = decoder.readFixed64()
                target.addULong(elem)
            }
            TestAllTypesEdition2023InternalTags.PACKED_SFIXED32_PACKED -> {
                val target = msg.__packedSfixed32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                decoder.readPackedSFixed32(target)
            }
            TestAllTypesEdition2023InternalTags.PACKED_SFIXED32 -> {
                val target = msg.__packedSfixed32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                val elem = decoder.readSFixed32()
                target.addInt(elem)
            }
            TestAllTypesEdition2023InternalTags.PACKED_SFIXED64_PACKED -> {
                val target = msg.__packedSfixed64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                decoder.readPackedSFixed64(target)
            }
            TestAllTypesEdition2023InternalTags.PACKED_SFIXED64 -> {
                val target = msg.__packedSfixed64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                val elem = decoder.readSFixed64()
                target.addLong(elem)
            }
            TestAllTypesEdition2023InternalTags.PACKED_FLOAT_PACKED -> {
                val target = msg.__packedFloatDelegate.getOrCreate(msg) { FloatArrayList() } as FloatArrayList
                decoder.readPackedFloat(target)
            }
            TestAllTypesEdition2023InternalTags.PACKED_FLOAT -> {
                val target = msg.__packedFloatDelegate.getOrCreate(msg) { FloatArrayList() } as FloatArrayList
                val elem = decoder.readFloat()
                target.addFloat(elem)
            }
            TestAllTypesEdition2023InternalTags.PACKED_DOUBLE_PACKED -> {
                val target = msg.__packedDoubleDelegate.getOrCreate(msg) { DoubleArrayList() } as DoubleArrayList
                decoder.readPackedDouble(target)
            }
            TestAllTypesEdition2023InternalTags.PACKED_DOUBLE -> {
                val target = msg.__packedDoubleDelegate.getOrCreate(msg) { DoubleArrayList() } as DoubleArrayList
                val elem = decoder.readDouble()
                target.addDouble(elem)
            }
            TestAllTypesEdition2023InternalTags.PACKED_BOOL_PACKED -> {
                val target = msg.__packedBoolDelegate.getOrCreate(msg) { BooleanArrayList() } as BooleanArrayList
                decoder.readPackedBool(target)
            }
            TestAllTypesEdition2023InternalTags.PACKED_BOOL -> {
                val target = msg.__packedBoolDelegate.getOrCreate(msg) { BooleanArrayList() } as BooleanArrayList
                val elem = decoder.readBool()
                target.addBoolean(elem)
            }
            TestAllTypesEdition2023InternalTags.PACKED_NESTED_ENUM_PACKED -> {
                val target = msg.__packedNestedEnumDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                decoder.readPackedEnum(target) { TestAllTypesEdition2023.NestedEnum.fromNumber(it) }
            }
            TestAllTypesEdition2023InternalTags.PACKED_NESTED_ENUM -> {
                val target = msg.__packedNestedEnumDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = TestAllTypesEdition2023.NestedEnum.fromNumber(decoder.readEnum())
                target.add(elem)
            }
            TestAllTypesEdition2023InternalTags.UNPACKED_INT32_PACKED -> {
                val target = msg.__unpackedInt32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                decoder.readPackedInt32(target)
            }
            TestAllTypesEdition2023InternalTags.UNPACKED_INT32 -> {
                val target = msg.__unpackedInt32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                val elem = decoder.readInt32()
                target.addInt(elem)
            }
            TestAllTypesEdition2023InternalTags.UNPACKED_INT64_PACKED -> {
                val target = msg.__unpackedInt64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                decoder.readPackedInt64(target)
            }
            TestAllTypesEdition2023InternalTags.UNPACKED_INT64 -> {
                val target = msg.__unpackedInt64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                val elem = decoder.readInt64()
                target.addLong(elem)
            }
            TestAllTypesEdition2023InternalTags.UNPACKED_UINT32_PACKED -> {
                val target = msg.__unpackedUint32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                decoder.readPackedUInt32(target)
            }
            TestAllTypesEdition2023InternalTags.UNPACKED_UINT32 -> {
                val target = msg.__unpackedUint32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                val elem = decoder.readUInt32()
                target.addUInt(elem)
            }
            TestAllTypesEdition2023InternalTags.UNPACKED_UINT64_PACKED -> {
                val target = msg.__unpackedUint64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                decoder.readPackedUInt64(target)
            }
            TestAllTypesEdition2023InternalTags.UNPACKED_UINT64 -> {
                val target = msg.__unpackedUint64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                val elem = decoder.readUInt64()
                target.addULong(elem)
            }
            TestAllTypesEdition2023InternalTags.UNPACKED_SINT32_PACKED -> {
                val target = msg.__unpackedSint32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                decoder.readPackedSInt32(target)
            }
            TestAllTypesEdition2023InternalTags.UNPACKED_SINT32 -> {
                val target = msg.__unpackedSint32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                val elem = decoder.readSInt32()
                target.addInt(elem)
            }
            TestAllTypesEdition2023InternalTags.UNPACKED_SINT64_PACKED -> {
                val target = msg.__unpackedSint64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                decoder.readPackedSInt64(target)
            }
            TestAllTypesEdition2023InternalTags.UNPACKED_SINT64 -> {
                val target = msg.__unpackedSint64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                val elem = decoder.readSInt64()
                target.addLong(elem)
            }
            TestAllTypesEdition2023InternalTags.UNPACKED_FIXED32_PACKED -> {
                val target = msg.__unpackedFixed32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                decoder.readPackedFixed32(target)
            }
            TestAllTypesEdition2023InternalTags.UNPACKED_FIXED32 -> {
                val target = msg.__unpackedFixed32Delegate.getOrCreate(msg) { UIntArrayList() } as UIntArrayList
                val elem = decoder.readFixed32()
                target.addUInt(elem)
            }
            TestAllTypesEdition2023InternalTags.UNPACKED_FIXED64_PACKED -> {
                val target = msg.__unpackedFixed64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                decoder.readPackedFixed64(target)
            }
            TestAllTypesEdition2023InternalTags.UNPACKED_FIXED64 -> {
                val target = msg.__unpackedFixed64Delegate.getOrCreate(msg) { ULongArrayList() } as ULongArrayList
                val elem = decoder.readFixed64()
                target.addULong(elem)
            }
            TestAllTypesEdition2023InternalTags.UNPACKED_SFIXED32_PACKED -> {
                val target = msg.__unpackedSfixed32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                decoder.readPackedSFixed32(target)
            }
            TestAllTypesEdition2023InternalTags.UNPACKED_SFIXED32 -> {
                val target = msg.__unpackedSfixed32Delegate.getOrCreate(msg) { IntArrayList() } as IntArrayList
                val elem = decoder.readSFixed32()
                target.addInt(elem)
            }
            TestAllTypesEdition2023InternalTags.UNPACKED_SFIXED64_PACKED -> {
                val target = msg.__unpackedSfixed64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                decoder.readPackedSFixed64(target)
            }
            TestAllTypesEdition2023InternalTags.UNPACKED_SFIXED64 -> {
                val target = msg.__unpackedSfixed64Delegate.getOrCreate(msg) { LongArrayList() } as LongArrayList
                val elem = decoder.readSFixed64()
                target.addLong(elem)
            }
            TestAllTypesEdition2023InternalTags.UNPACKED_FLOAT_PACKED -> {
                val target = msg.__unpackedFloatDelegate.getOrCreate(msg) { FloatArrayList() } as FloatArrayList
                decoder.readPackedFloat(target)
            }
            TestAllTypesEdition2023InternalTags.UNPACKED_FLOAT -> {
                val target = msg.__unpackedFloatDelegate.getOrCreate(msg) { FloatArrayList() } as FloatArrayList
                val elem = decoder.readFloat()
                target.addFloat(elem)
            }
            TestAllTypesEdition2023InternalTags.UNPACKED_DOUBLE_PACKED -> {
                val target = msg.__unpackedDoubleDelegate.getOrCreate(msg) { DoubleArrayList() } as DoubleArrayList
                decoder.readPackedDouble(target)
            }
            TestAllTypesEdition2023InternalTags.UNPACKED_DOUBLE -> {
                val target = msg.__unpackedDoubleDelegate.getOrCreate(msg) { DoubleArrayList() } as DoubleArrayList
                val elem = decoder.readDouble()
                target.addDouble(elem)
            }
            TestAllTypesEdition2023InternalTags.UNPACKED_BOOL_PACKED -> {
                val target = msg.__unpackedBoolDelegate.getOrCreate(msg) { BooleanArrayList() } as BooleanArrayList
                decoder.readPackedBool(target)
            }
            TestAllTypesEdition2023InternalTags.UNPACKED_BOOL -> {
                val target = msg.__unpackedBoolDelegate.getOrCreate(msg) { BooleanArrayList() } as BooleanArrayList
                val elem = decoder.readBool()
                target.addBoolean(elem)
            }
            TestAllTypesEdition2023InternalTags.UNPACKED_NESTED_ENUM_PACKED -> {
                val target = msg.__unpackedNestedEnumDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                decoder.readPackedEnum(target) { TestAllTypesEdition2023.NestedEnum.fromNumber(it) }
            }
            TestAllTypesEdition2023InternalTags.UNPACKED_NESTED_ENUM -> {
                val target = msg.__unpackedNestedEnumDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
                val elem = TestAllTypesEdition2023.NestedEnum.fromNumber(decoder.readEnum())
                target.add(elem)
            }
            TestAllTypesEdition2023InternalTags.MAP_INT32_INT32 -> {
                val target = msg.__mapInt32Int32Delegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesEdition2023Internal.MapInt32Int32EntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesEdition2023Internal.MapInt32Int32EntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesEdition2023InternalTags.MAP_INT64_INT64 -> {
                val target = msg.__mapInt64Int64Delegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesEdition2023Internal.MapInt64Int64EntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesEdition2023Internal.MapInt64Int64EntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesEdition2023InternalTags.MAP_UINT32_UINT32 -> {
                val target = msg.__mapUint32Uint32Delegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesEdition2023Internal.MapUint32Uint32EntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesEdition2023Internal.MapUint32Uint32EntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesEdition2023InternalTags.MAP_UINT64_UINT64 -> {
                val target = msg.__mapUint64Uint64Delegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesEdition2023Internal.MapUint64Uint64EntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesEdition2023Internal.MapUint64Uint64EntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesEdition2023InternalTags.MAP_SINT32_SINT32 -> {
                val target = msg.__mapSint32Sint32Delegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesEdition2023Internal.MapSint32Sint32EntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesEdition2023Internal.MapSint32Sint32EntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesEdition2023InternalTags.MAP_SINT64_SINT64 -> {
                val target = msg.__mapSint64Sint64Delegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesEdition2023Internal.MapSint64Sint64EntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesEdition2023Internal.MapSint64Sint64EntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesEdition2023InternalTags.MAP_FIXED32_FIXED32 -> {
                val target = msg.__mapFixed32Fixed32Delegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesEdition2023Internal.MapFixed32Fixed32EntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesEdition2023Internal.MapFixed32Fixed32EntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesEdition2023InternalTags.MAP_FIXED64_FIXED64 -> {
                val target = msg.__mapFixed64Fixed64Delegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesEdition2023Internal.MapFixed64Fixed64EntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesEdition2023Internal.MapFixed64Fixed64EntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesEdition2023InternalTags.MAP_SFIXED32_SFIXED32 -> {
                val target = msg.__mapSfixed32Sfixed32Delegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesEdition2023Internal.MapSfixed32Sfixed32EntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesEdition2023Internal.MapSfixed32Sfixed32EntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesEdition2023InternalTags.MAP_SFIXED64_SFIXED64 -> {
                val target = msg.__mapSfixed64Sfixed64Delegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesEdition2023Internal.MapSfixed64Sfixed64EntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesEdition2023Internal.MapSfixed64Sfixed64EntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesEdition2023InternalTags.MAP_INT32_FLOAT -> {
                val target = msg.__mapInt32FloatDelegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesEdition2023Internal.MapInt32FloatEntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesEdition2023Internal.MapInt32FloatEntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesEdition2023InternalTags.MAP_INT32_DOUBLE -> {
                val target = msg.__mapInt32DoubleDelegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesEdition2023Internal.MapInt32DoubleEntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesEdition2023Internal.MapInt32DoubleEntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesEdition2023InternalTags.MAP_BOOL_BOOL -> {
                val target = msg.__mapBoolBoolDelegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesEdition2023Internal.MapBoolBoolEntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesEdition2023Internal.MapBoolBoolEntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesEdition2023InternalTags.MAP_STRING_STRING -> {
                val target = msg.__mapStringStringDelegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesEdition2023Internal.MapStringStringEntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesEdition2023Internal.MapStringStringEntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesEdition2023InternalTags.MAP_STRING_BYTES -> {
                val target = msg.__mapStringBytesDelegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesEdition2023Internal.MapStringBytesEntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesEdition2023Internal.MapStringBytesEntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesEdition2023InternalTags.MAP_STRING_NESTED_MESSAGE -> {
                val target = msg.__mapStringNestedMessageDelegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesEdition2023Internal.MapStringNestedMessageEntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesEdition2023Internal.MapStringNestedMessageEntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesEdition2023InternalTags.MAP_STRING_FOREIGN_MESSAGE -> {
                val target = msg.__mapStringForeignMessageDelegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesEdition2023Internal.MapStringForeignMessageEntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesEdition2023Internal.MapStringForeignMessageEntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesEdition2023InternalTags.MAP_STRING_NESTED_ENUM -> {
                val target = msg.__mapStringNestedEnumDelegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesEdition2023Internal.MapStringNestedEnumEntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesEdition2023Internal.MapStringNestedEnumEntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesEdition2023InternalTags.MAP_STRING_FOREIGN_ENUM -> {
                val target = msg.__mapStringForeignEnumDelegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesEdition2023Internal.MapStringForeignEnumEntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesEdition2023Internal.MapStringForeignEnumEntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
            }
            TestAllTypesEdition2023InternalTags.ONEOF_UINT32 -> {
                msg.oneofUint32 = decoder.readUInt32()
            }
            TestAllTypesEdition2023InternalTags.ONEOF_NESTED_MESSAGE -> {
                val target = if (msg.presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.oneofNestedMessage]) msg.oneofNestedMessage.asInternal() else TestAllTypesEdition2023Internal.NestedMessageInternal().also { msg.oneofNestedMessage = it }
                decoder.readMessage(target.asInternal()) { msg, decoder -> TestAllTypesEdition2023Internal.NestedMessageInternal.decodeWith(msg, decoder, config) }
            }
            TestAllTypesEdition2023InternalTags.ONEOF_STRING -> {
                msg.oneofString = decoder.readString()
            }
            TestAllTypesEdition2023InternalTags.ONEOF_BYTES -> {
                msg.oneofBytes = decoder.readBytes()
            }
            TestAllTypesEdition2023InternalTags.ONEOF_BOOL -> {
                msg.oneofBool = decoder.readBool()
            }
            TestAllTypesEdition2023InternalTags.ONEOF_UINT64 -> {
                msg.oneofUint64 = decoder.readUInt64()
            }
            TestAllTypesEdition2023InternalTags.ONEOF_FLOAT -> {
                msg.oneofFloat = decoder.readFloat()
            }
            TestAllTypesEdition2023InternalTags.ONEOF_DOUBLE -> {
                msg.oneofDouble = decoder.readDouble()
            }
            TestAllTypesEdition2023InternalTags.ONEOF_ENUM -> {
                msg.oneofEnum = TestAllTypesEdition2023.NestedEnum.fromNumber(decoder.readEnum())
            }
            TestAllTypesEdition2023InternalTags.GROUPLIKETYPE -> {
                val target = msg.__groupliketypeDelegate.getOrCreate(msg) { TestAllTypesEdition2023Internal.GroupLikeTypeInternal() }
                decoder.readGroup(target.asInternal()) { msg, decoder -> TestAllTypesEdition2023Internal.GroupLikeTypeInternal.decodeWith(msg, decoder, config, tag) }
            }
            TestAllTypesEdition2023InternalTags.DELIMITED_FIELD -> {
                val target = msg.__delimitedFieldDelegate.getOrCreate(msg) { TestAllTypesEdition2023Internal.GroupLikeTypeInternal() }
                decoder.readGroup(target.asInternal()) { msg, decoder -> TestAllTypesEdition2023Internal.GroupLikeTypeInternal.decodeWith(msg, decoder, config, tag) }
            }
            TestAllTypesEdition2023InternalTags.MAP_RECURSIVE -> {
                val target = msg.__mapRecursiveDelegate.getOrCreate(msg) { mutableMapOf() } as MutableMap
                with(TestAllTypesEdition2023Internal.MapRecursiveEntryInternal()) {
                    decoder.readMessage(this.asInternal()) { msg, decoder -> TestAllTypesEdition2023Internal.MapRecursiveEntryInternal.decodeWith(msg, decoder, config) }
                    target[key] = value
                }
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

private fun TestAllTypesEdition2023Internal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalInt32]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int32(this.optionalInt32)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalInt64]) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.int64(this.optionalInt64)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalUint32]) {
        __result += WireSize.tag(3, WireType.VARINT) + WireSize.uInt32(this.optionalUint32)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalUint64]) {
        __result += WireSize.tag(4, WireType.VARINT) + WireSize.uInt64(this.optionalUint64)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalSint32]) {
        __result += WireSize.tag(5, WireType.VARINT) + WireSize.sInt32(this.optionalSint32)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalSint64]) {
        __result += WireSize.tag(6, WireType.VARINT) + WireSize.sInt64(this.optionalSint64)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalFixed32]) {
        __result += WireSize.tag(7, WireType.FIXED32) + WireSize.fixed32(this.optionalFixed32)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalFixed64]) {
        __result += WireSize.tag(8, WireType.FIXED64) + WireSize.fixed64(this.optionalFixed64)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalSfixed32]) {
        __result += WireSize.tag(9, WireType.FIXED32) + WireSize.sFixed32(this.optionalSfixed32)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalSfixed64]) {
        __result += WireSize.tag(10, WireType.FIXED64) + WireSize.sFixed64(this.optionalSfixed64)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalFloat]) {
        __result += WireSize.tag(11, WireType.FIXED32) + WireSize.float(this.optionalFloat)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalDouble]) {
        __result += WireSize.tag(12, WireType.FIXED64) + WireSize.double(this.optionalDouble)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalBool]) {
        __result += WireSize.tag(13, WireType.VARINT) + WireSize.bool(this.optionalBool)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalString]) {
        __result += WireSize.string(this.optionalString).let { WireSize.tag(14, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalBytes]) {
        __result += WireSize.bytes(this.optionalBytes).let { WireSize.tag(15, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalNestedMessage]) {
        __result += this.optionalNestedMessage.asInternal()._size.let { WireSize.tag(18, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalForeignMessage]) {
        __result += this.optionalForeignMessage.asInternal()._size.let { WireSize.tag(19, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalNestedEnum]) {
        __result += WireSize.tag(21, WireType.VARINT) + WireSize.enum(this.optionalNestedEnum.number)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalForeignEnum]) {
        __result += WireSize.tag(22, WireType.VARINT) + WireSize.enum(this.optionalForeignEnum.number)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalStringPiece]) {
        __result += WireSize.string(this.optionalStringPiece).let { WireSize.tag(24, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.optionalCord]) {
        __result += WireSize.string(this.optionalCord).let { WireSize.tag(25, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.recursiveMessage]) {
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
            TestAllTypesEdition2023Internal.MapInt32Int32EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(56, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapInt64Int64.isNotEmpty()) {
        __result += this.mapInt64Int64.entries.sumOf { kEntry ->
            TestAllTypesEdition2023Internal.MapInt64Int64EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(57, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapUint32Uint32.isNotEmpty()) {
        __result += this.mapUint32Uint32.entries.sumOf { kEntry ->
            TestAllTypesEdition2023Internal.MapUint32Uint32EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(58, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapUint64Uint64.isNotEmpty()) {
        __result += this.mapUint64Uint64.entries.sumOf { kEntry ->
            TestAllTypesEdition2023Internal.MapUint64Uint64EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(59, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapSint32Sint32.isNotEmpty()) {
        __result += this.mapSint32Sint32.entries.sumOf { kEntry ->
            TestAllTypesEdition2023Internal.MapSint32Sint32EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(60, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapSint64Sint64.isNotEmpty()) {
        __result += this.mapSint64Sint64.entries.sumOf { kEntry ->
            TestAllTypesEdition2023Internal.MapSint64Sint64EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(61, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapFixed32Fixed32.isNotEmpty()) {
        __result += this.mapFixed32Fixed32.entries.sumOf { kEntry ->
            TestAllTypesEdition2023Internal.MapFixed32Fixed32EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(62, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapFixed64Fixed64.isNotEmpty()) {
        __result += this.mapFixed64Fixed64.entries.sumOf { kEntry ->
            TestAllTypesEdition2023Internal.MapFixed64Fixed64EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(63, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapSfixed32Sfixed32.isNotEmpty()) {
        __result += this.mapSfixed32Sfixed32.entries.sumOf { kEntry ->
            TestAllTypesEdition2023Internal.MapSfixed32Sfixed32EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(64, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapSfixed64Sfixed64.isNotEmpty()) {
        __result += this.mapSfixed64Sfixed64.entries.sumOf { kEntry ->
            TestAllTypesEdition2023Internal.MapSfixed64Sfixed64EntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(65, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapInt32Float.isNotEmpty()) {
        __result += this.mapInt32Float.entries.sumOf { kEntry ->
            TestAllTypesEdition2023Internal.MapInt32FloatEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(66, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapInt32Double.isNotEmpty()) {
        __result += this.mapInt32Double.entries.sumOf { kEntry ->
            TestAllTypesEdition2023Internal.MapInt32DoubleEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(67, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapBoolBool.isNotEmpty()) {
        __result += this.mapBoolBool.entries.sumOf { kEntry ->
            TestAllTypesEdition2023Internal.MapBoolBoolEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(68, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapStringString.isNotEmpty()) {
        __result += this.mapStringString.entries.sumOf { kEntry ->
            TestAllTypesEdition2023Internal.MapStringStringEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(69, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapStringBytes.isNotEmpty()) {
        __result += this.mapStringBytes.entries.sumOf { kEntry ->
            TestAllTypesEdition2023Internal.MapStringBytesEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(70, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapStringNestedMessage.isNotEmpty()) {
        __result += this.mapStringNestedMessage.entries.sumOf { kEntry ->
            TestAllTypesEdition2023Internal.MapStringNestedMessageEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(71, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapStringForeignMessage.isNotEmpty()) {
        __result += this.mapStringForeignMessage.entries.sumOf { kEntry ->
            TestAllTypesEdition2023Internal.MapStringForeignMessageEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(72, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapStringNestedEnum.isNotEmpty()) {
        __result += this.mapStringNestedEnum.entries.sumOf { kEntry ->
            TestAllTypesEdition2023Internal.MapStringNestedEnumEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(73, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (this.mapStringForeignEnum.isNotEmpty()) {
        __result += this.mapStringForeignEnum.entries.sumOf { kEntry ->
            TestAllTypesEdition2023Internal.MapStringForeignEnumEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(74, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.oneofUint32]) {
        __result += WireSize.tag(111, WireType.VARINT) + WireSize.uInt32(this.oneofUint32)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.oneofNestedMessage]) {
        __result += this.oneofNestedMessage.asInternal()._size.let { WireSize.tag(112, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.oneofString]) {
        __result += WireSize.string(this.oneofString).let { WireSize.tag(113, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.oneofBytes]) {
        __result += WireSize.bytes(this.oneofBytes).let { WireSize.tag(114, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.oneofBool]) {
        __result += WireSize.tag(115, WireType.VARINT) + WireSize.bool(this.oneofBool)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.oneofUint64]) {
        __result += WireSize.tag(116, WireType.VARINT) + WireSize.uInt64(this.oneofUint64)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.oneofFloat]) {
        __result += WireSize.tag(117, WireType.FIXED32) + WireSize.float(this.oneofFloat)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.oneofDouble]) {
        __result += WireSize.tag(118, WireType.FIXED64) + WireSize.double(this.oneofDouble)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.oneofEnum]) {
        __result += WireSize.tag(119, WireType.VARINT) + WireSize.enum(this.oneofEnum.number)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.groupliketype]) {
        __result += this.groupliketype.asInternal()._size.let { (2 * WireSize.tag(201, WireType.START_GROUP)) + it }
    }

    if (presenceMask[TestAllTypesEdition2023Internal.PresenceIndices.delimitedField]) {
        __result += this.delimitedField.asInternal()._size.let { (2 * WireSize.tag(202, WireType.START_GROUP)) + it }
    }

    if (this.mapRecursive.isNotEmpty()) {
        __result += this.mapRecursive.entries.sumOf { kEntry ->
            TestAllTypesEdition2023Internal.MapRecursiveEntryInternal().apply {
                key = kEntry.key
                value = kEntry.value
            }
            ._size.let { WireSize.tag(301, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
        }
    }

    __result += extensionsSize()
    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesEdition2023.asInternal(): TestAllTypesEdition2023Internal {
    return this as? TestAllTypesEdition2023Internal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun ForeignMessageEdition2023Internal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (presenceMask[ForeignMessageEdition2023Internal.PresenceIndices.c]) {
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
fun ForeignMessageEdition2023Internal.Companion.decodeWith(
    msg: ForeignMessageEdition2023Internal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            ForeignMessageEdition2023InternalTags.C -> {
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

private fun ForeignMessageEdition2023Internal.computeSize(): Int {
    var __result = 0
    if (presenceMask[ForeignMessageEdition2023Internal.PresenceIndices.c]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int32(this.c)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun ForeignMessageEdition2023.asInternal(): ForeignMessageEdition2023Internal {
    return this as? ForeignMessageEdition2023Internal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun GroupLikeTypeInternal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (presenceMask[GroupLikeTypeInternal.PresenceIndices.c]) {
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
fun GroupLikeTypeInternal.Companion.decodeWith(
    msg: GroupLikeTypeInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            GroupLikeTypeInternalTags.C -> {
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

private fun GroupLikeTypeInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[GroupLikeTypeInternal.PresenceIndices.c]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int32(this.c)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun GroupLikeType.asInternal(): GroupLikeTypeInternal {
    return this as? GroupLikeTypeInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.NestedMessageInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesEdition2023Internal.NestedMessageInternal.PresenceIndices.a]) {
        encoder.writeInt32(fieldNr = 1, value = this.a)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.NestedMessageInternal.PresenceIndices.corecursive]) {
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
fun TestAllTypesEdition2023Internal.NestedMessageInternal.Companion.decodeWith(
    msg: TestAllTypesEdition2023Internal.NestedMessageInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesEdition2023InternalTags.NestedMessageInternalTags.A -> {
                msg.a = decoder.readInt32()
            }
            TestAllTypesEdition2023InternalTags.NestedMessageInternalTags.CORECURSIVE -> {
                val target = msg.__corecursiveDelegate.getOrCreate(msg) { TestAllTypesEdition2023Internal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> TestAllTypesEdition2023Internal.decodeWith(msg, decoder, config) }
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

private fun TestAllTypesEdition2023Internal.NestedMessageInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesEdition2023Internal.NestedMessageInternal.PresenceIndices.a]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int32(this.a)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.NestedMessageInternal.PresenceIndices.corecursive]) {
        __result += this.corecursive.asInternal()._size.let { WireSize.tag(2, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesEdition2023.NestedMessage.asInternal(): TestAllTypesEdition2023Internal.NestedMessageInternal {
    return this as? TestAllTypesEdition2023Internal.NestedMessageInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapInt32Int32EntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesEdition2023Internal.MapInt32Int32EntryInternal.PresenceIndices.key]) {
        encoder.writeInt32(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapInt32Int32EntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesEdition2023Internal.MapInt32Int32EntryInternal.Companion.decodeWith(
    msg: TestAllTypesEdition2023Internal.MapInt32Int32EntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesEdition2023InternalTags.MapInt32Int32EntryInternalTags.KEY -> {
                msg.key = decoder.readInt32()
            }
            TestAllTypesEdition2023InternalTags.MapInt32Int32EntryInternalTags.VALUE -> {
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

private fun TestAllTypesEdition2023Internal.MapInt32Int32EntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesEdition2023Internal.MapInt32Int32EntryInternal.PresenceIndices.key]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int32(this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapInt32Int32EntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.int32(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapInt32Int32EntryInternal.asInternal(): TestAllTypesEdition2023Internal.MapInt32Int32EntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapInt64Int64EntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesEdition2023Internal.MapInt64Int64EntryInternal.PresenceIndices.key]) {
        encoder.writeInt64(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapInt64Int64EntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesEdition2023Internal.MapInt64Int64EntryInternal.Companion.decodeWith(
    msg: TestAllTypesEdition2023Internal.MapInt64Int64EntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesEdition2023InternalTags.MapInt64Int64EntryInternalTags.KEY -> {
                msg.key = decoder.readInt64()
            }
            TestAllTypesEdition2023InternalTags.MapInt64Int64EntryInternalTags.VALUE -> {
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

private fun TestAllTypesEdition2023Internal.MapInt64Int64EntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesEdition2023Internal.MapInt64Int64EntryInternal.PresenceIndices.key]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int64(this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapInt64Int64EntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.int64(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapInt64Int64EntryInternal.asInternal(): TestAllTypesEdition2023Internal.MapInt64Int64EntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapUint32Uint32EntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesEdition2023Internal.MapUint32Uint32EntryInternal.PresenceIndices.key]) {
        encoder.writeUInt32(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapUint32Uint32EntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesEdition2023Internal.MapUint32Uint32EntryInternal.Companion.decodeWith(
    msg: TestAllTypesEdition2023Internal.MapUint32Uint32EntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesEdition2023InternalTags.MapUint32Uint32EntryInternalTags.KEY -> {
                msg.key = decoder.readUInt32()
            }
            TestAllTypesEdition2023InternalTags.MapUint32Uint32EntryInternalTags.VALUE -> {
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

private fun TestAllTypesEdition2023Internal.MapUint32Uint32EntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesEdition2023Internal.MapUint32Uint32EntryInternal.PresenceIndices.key]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.uInt32(this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapUint32Uint32EntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.uInt32(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapUint32Uint32EntryInternal.asInternal(): TestAllTypesEdition2023Internal.MapUint32Uint32EntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapUint64Uint64EntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesEdition2023Internal.MapUint64Uint64EntryInternal.PresenceIndices.key]) {
        encoder.writeUInt64(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapUint64Uint64EntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesEdition2023Internal.MapUint64Uint64EntryInternal.Companion.decodeWith(
    msg: TestAllTypesEdition2023Internal.MapUint64Uint64EntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesEdition2023InternalTags.MapUint64Uint64EntryInternalTags.KEY -> {
                msg.key = decoder.readUInt64()
            }
            TestAllTypesEdition2023InternalTags.MapUint64Uint64EntryInternalTags.VALUE -> {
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

private fun TestAllTypesEdition2023Internal.MapUint64Uint64EntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesEdition2023Internal.MapUint64Uint64EntryInternal.PresenceIndices.key]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.uInt64(this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapUint64Uint64EntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.uInt64(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapUint64Uint64EntryInternal.asInternal(): TestAllTypesEdition2023Internal.MapUint64Uint64EntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapSint32Sint32EntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesEdition2023Internal.MapSint32Sint32EntryInternal.PresenceIndices.key]) {
        encoder.writeSInt32(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapSint32Sint32EntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesEdition2023Internal.MapSint32Sint32EntryInternal.Companion.decodeWith(
    msg: TestAllTypesEdition2023Internal.MapSint32Sint32EntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesEdition2023InternalTags.MapSint32Sint32EntryInternalTags.KEY -> {
                msg.key = decoder.readSInt32()
            }
            TestAllTypesEdition2023InternalTags.MapSint32Sint32EntryInternalTags.VALUE -> {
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

private fun TestAllTypesEdition2023Internal.MapSint32Sint32EntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesEdition2023Internal.MapSint32Sint32EntryInternal.PresenceIndices.key]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.sInt32(this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapSint32Sint32EntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.sInt32(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapSint32Sint32EntryInternal.asInternal(): TestAllTypesEdition2023Internal.MapSint32Sint32EntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapSint64Sint64EntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesEdition2023Internal.MapSint64Sint64EntryInternal.PresenceIndices.key]) {
        encoder.writeSInt64(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapSint64Sint64EntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesEdition2023Internal.MapSint64Sint64EntryInternal.Companion.decodeWith(
    msg: TestAllTypesEdition2023Internal.MapSint64Sint64EntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesEdition2023InternalTags.MapSint64Sint64EntryInternalTags.KEY -> {
                msg.key = decoder.readSInt64()
            }
            TestAllTypesEdition2023InternalTags.MapSint64Sint64EntryInternalTags.VALUE -> {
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

private fun TestAllTypesEdition2023Internal.MapSint64Sint64EntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesEdition2023Internal.MapSint64Sint64EntryInternal.PresenceIndices.key]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.sInt64(this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapSint64Sint64EntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.sInt64(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapSint64Sint64EntryInternal.asInternal(): TestAllTypesEdition2023Internal.MapSint64Sint64EntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapFixed32Fixed32EntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesEdition2023Internal.MapFixed32Fixed32EntryInternal.PresenceIndices.key]) {
        encoder.writeFixed32(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapFixed32Fixed32EntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesEdition2023Internal.MapFixed32Fixed32EntryInternal.Companion.decodeWith(
    msg: TestAllTypesEdition2023Internal.MapFixed32Fixed32EntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesEdition2023InternalTags.MapFixed32Fixed32EntryInternalTags.KEY -> {
                msg.key = decoder.readFixed32()
            }
            TestAllTypesEdition2023InternalTags.MapFixed32Fixed32EntryInternalTags.VALUE -> {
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

private fun TestAllTypesEdition2023Internal.MapFixed32Fixed32EntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesEdition2023Internal.MapFixed32Fixed32EntryInternal.PresenceIndices.key]) {
        __result += WireSize.tag(1, WireType.FIXED32) + WireSize.fixed32(this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapFixed32Fixed32EntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.FIXED32) + WireSize.fixed32(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapFixed32Fixed32EntryInternal.asInternal(): TestAllTypesEdition2023Internal.MapFixed32Fixed32EntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapFixed64Fixed64EntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesEdition2023Internal.MapFixed64Fixed64EntryInternal.PresenceIndices.key]) {
        encoder.writeFixed64(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapFixed64Fixed64EntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesEdition2023Internal.MapFixed64Fixed64EntryInternal.Companion.decodeWith(
    msg: TestAllTypesEdition2023Internal.MapFixed64Fixed64EntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesEdition2023InternalTags.MapFixed64Fixed64EntryInternalTags.KEY -> {
                msg.key = decoder.readFixed64()
            }
            TestAllTypesEdition2023InternalTags.MapFixed64Fixed64EntryInternalTags.VALUE -> {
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

private fun TestAllTypesEdition2023Internal.MapFixed64Fixed64EntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesEdition2023Internal.MapFixed64Fixed64EntryInternal.PresenceIndices.key]) {
        __result += WireSize.tag(1, WireType.FIXED64) + WireSize.fixed64(this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapFixed64Fixed64EntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.FIXED64) + WireSize.fixed64(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapFixed64Fixed64EntryInternal.asInternal(): TestAllTypesEdition2023Internal.MapFixed64Fixed64EntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapSfixed32Sfixed32EntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesEdition2023Internal.MapSfixed32Sfixed32EntryInternal.PresenceIndices.key]) {
        encoder.writeSFixed32(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapSfixed32Sfixed32EntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesEdition2023Internal.MapSfixed32Sfixed32EntryInternal.Companion.decodeWith(
    msg: TestAllTypesEdition2023Internal.MapSfixed32Sfixed32EntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesEdition2023InternalTags.MapSfixed32Sfixed32EntryInternalTags.KEY -> {
                msg.key = decoder.readSFixed32()
            }
            TestAllTypesEdition2023InternalTags.MapSfixed32Sfixed32EntryInternalTags.VALUE -> {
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

private fun TestAllTypesEdition2023Internal.MapSfixed32Sfixed32EntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesEdition2023Internal.MapSfixed32Sfixed32EntryInternal.PresenceIndices.key]) {
        __result += WireSize.tag(1, WireType.FIXED32) + WireSize.sFixed32(this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapSfixed32Sfixed32EntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.FIXED32) + WireSize.sFixed32(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapSfixed32Sfixed32EntryInternal.asInternal(): TestAllTypesEdition2023Internal.MapSfixed32Sfixed32EntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapSfixed64Sfixed64EntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesEdition2023Internal.MapSfixed64Sfixed64EntryInternal.PresenceIndices.key]) {
        encoder.writeSFixed64(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapSfixed64Sfixed64EntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesEdition2023Internal.MapSfixed64Sfixed64EntryInternal.Companion.decodeWith(
    msg: TestAllTypesEdition2023Internal.MapSfixed64Sfixed64EntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesEdition2023InternalTags.MapSfixed64Sfixed64EntryInternalTags.KEY -> {
                msg.key = decoder.readSFixed64()
            }
            TestAllTypesEdition2023InternalTags.MapSfixed64Sfixed64EntryInternalTags.VALUE -> {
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

private fun TestAllTypesEdition2023Internal.MapSfixed64Sfixed64EntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesEdition2023Internal.MapSfixed64Sfixed64EntryInternal.PresenceIndices.key]) {
        __result += WireSize.tag(1, WireType.FIXED64) + WireSize.sFixed64(this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapSfixed64Sfixed64EntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.FIXED64) + WireSize.sFixed64(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapSfixed64Sfixed64EntryInternal.asInternal(): TestAllTypesEdition2023Internal.MapSfixed64Sfixed64EntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapInt32FloatEntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesEdition2023Internal.MapInt32FloatEntryInternal.PresenceIndices.key]) {
        encoder.writeInt32(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapInt32FloatEntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesEdition2023Internal.MapInt32FloatEntryInternal.Companion.decodeWith(
    msg: TestAllTypesEdition2023Internal.MapInt32FloatEntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesEdition2023InternalTags.MapInt32FloatEntryInternalTags.KEY -> {
                msg.key = decoder.readInt32()
            }
            TestAllTypesEdition2023InternalTags.MapInt32FloatEntryInternalTags.VALUE -> {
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

private fun TestAllTypesEdition2023Internal.MapInt32FloatEntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesEdition2023Internal.MapInt32FloatEntryInternal.PresenceIndices.key]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int32(this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapInt32FloatEntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.FIXED32) + WireSize.float(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapInt32FloatEntryInternal.asInternal(): TestAllTypesEdition2023Internal.MapInt32FloatEntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapInt32DoubleEntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesEdition2023Internal.MapInt32DoubleEntryInternal.PresenceIndices.key]) {
        encoder.writeInt32(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapInt32DoubleEntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesEdition2023Internal.MapInt32DoubleEntryInternal.Companion.decodeWith(
    msg: TestAllTypesEdition2023Internal.MapInt32DoubleEntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesEdition2023InternalTags.MapInt32DoubleEntryInternalTags.KEY -> {
                msg.key = decoder.readInt32()
            }
            TestAllTypesEdition2023InternalTags.MapInt32DoubleEntryInternalTags.VALUE -> {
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

private fun TestAllTypesEdition2023Internal.MapInt32DoubleEntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesEdition2023Internal.MapInt32DoubleEntryInternal.PresenceIndices.key]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int32(this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapInt32DoubleEntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.FIXED64) + WireSize.double(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapInt32DoubleEntryInternal.asInternal(): TestAllTypesEdition2023Internal.MapInt32DoubleEntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapBoolBoolEntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesEdition2023Internal.MapBoolBoolEntryInternal.PresenceIndices.key]) {
        encoder.writeBool(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapBoolBoolEntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesEdition2023Internal.MapBoolBoolEntryInternal.Companion.decodeWith(
    msg: TestAllTypesEdition2023Internal.MapBoolBoolEntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesEdition2023InternalTags.MapBoolBoolEntryInternalTags.KEY -> {
                msg.key = decoder.readBool()
            }
            TestAllTypesEdition2023InternalTags.MapBoolBoolEntryInternalTags.VALUE -> {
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

private fun TestAllTypesEdition2023Internal.MapBoolBoolEntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesEdition2023Internal.MapBoolBoolEntryInternal.PresenceIndices.key]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.bool(this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapBoolBoolEntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.bool(this.value)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapBoolBoolEntryInternal.asInternal(): TestAllTypesEdition2023Internal.MapBoolBoolEntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapStringStringEntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesEdition2023Internal.MapStringStringEntryInternal.PresenceIndices.key]) {
        encoder.writeString(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapStringStringEntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesEdition2023Internal.MapStringStringEntryInternal.Companion.decodeWith(
    msg: TestAllTypesEdition2023Internal.MapStringStringEntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesEdition2023InternalTags.MapStringStringEntryInternalTags.KEY -> {
                msg.key = decoder.readString()
            }
            TestAllTypesEdition2023InternalTags.MapStringStringEntryInternalTags.VALUE -> {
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

private fun TestAllTypesEdition2023Internal.MapStringStringEntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesEdition2023Internal.MapStringStringEntryInternal.PresenceIndices.key]) {
        __result += WireSize.string(this.key).let { WireSize.tag(1, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapStringStringEntryInternal.PresenceIndices.value]) {
        __result += WireSize.string(this.value).let { WireSize.tag(2, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapStringStringEntryInternal.asInternal(): TestAllTypesEdition2023Internal.MapStringStringEntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapStringBytesEntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesEdition2023Internal.MapStringBytesEntryInternal.PresenceIndices.key]) {
        encoder.writeString(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapStringBytesEntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesEdition2023Internal.MapStringBytesEntryInternal.Companion.decodeWith(
    msg: TestAllTypesEdition2023Internal.MapStringBytesEntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesEdition2023InternalTags.MapStringBytesEntryInternalTags.KEY -> {
                msg.key = decoder.readString()
            }
            TestAllTypesEdition2023InternalTags.MapStringBytesEntryInternalTags.VALUE -> {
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

private fun TestAllTypesEdition2023Internal.MapStringBytesEntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesEdition2023Internal.MapStringBytesEntryInternal.PresenceIndices.key]) {
        __result += WireSize.string(this.key).let { WireSize.tag(1, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapStringBytesEntryInternal.PresenceIndices.value]) {
        __result += WireSize.bytes(this.value).let { WireSize.tag(2, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapStringBytesEntryInternal.asInternal(): TestAllTypesEdition2023Internal.MapStringBytesEntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapStringNestedMessageEntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesEdition2023Internal.MapStringNestedMessageEntryInternal.PresenceIndices.key]) {
        encoder.writeString(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapStringNestedMessageEntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesEdition2023Internal.MapStringNestedMessageEntryInternal.Companion.decodeWith(
    msg: TestAllTypesEdition2023Internal.MapStringNestedMessageEntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesEdition2023InternalTags.MapStringNestedMessageEntryInternalTags.KEY -> {
                msg.key = decoder.readString()
            }
            TestAllTypesEdition2023InternalTags.MapStringNestedMessageEntryInternalTags.VALUE -> {
                val target = msg.__valueDelegate.getOrCreate(msg) { TestAllTypesEdition2023Internal.NestedMessageInternal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> TestAllTypesEdition2023Internal.NestedMessageInternal.decodeWith(msg, decoder, config) }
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

private fun TestAllTypesEdition2023Internal.MapStringNestedMessageEntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesEdition2023Internal.MapStringNestedMessageEntryInternal.PresenceIndices.key]) {
        __result += WireSize.string(this.key).let { WireSize.tag(1, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapStringNestedMessageEntryInternal.PresenceIndices.value]) {
        __result += this.value.asInternal()._size.let { WireSize.tag(2, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapStringNestedMessageEntryInternal.asInternal(): TestAllTypesEdition2023Internal.MapStringNestedMessageEntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapStringForeignMessageEntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesEdition2023Internal.MapStringForeignMessageEntryInternal.PresenceIndices.key]) {
        encoder.writeString(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapStringForeignMessageEntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesEdition2023Internal.MapStringForeignMessageEntryInternal.Companion.decodeWith(
    msg: TestAllTypesEdition2023Internal.MapStringForeignMessageEntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesEdition2023InternalTags.MapStringForeignMessageEntryInternalTags.KEY -> {
                msg.key = decoder.readString()
            }
            TestAllTypesEdition2023InternalTags.MapStringForeignMessageEntryInternalTags.VALUE -> {
                val target = msg.__valueDelegate.getOrCreate(msg) { ForeignMessageEdition2023Internal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> ForeignMessageEdition2023Internal.decodeWith(msg, decoder, config) }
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

private fun TestAllTypesEdition2023Internal.MapStringForeignMessageEntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesEdition2023Internal.MapStringForeignMessageEntryInternal.PresenceIndices.key]) {
        __result += WireSize.string(this.key).let { WireSize.tag(1, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapStringForeignMessageEntryInternal.PresenceIndices.value]) {
        __result += this.value.asInternal()._size.let { WireSize.tag(2, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapStringForeignMessageEntryInternal.asInternal(): TestAllTypesEdition2023Internal.MapStringForeignMessageEntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapStringNestedEnumEntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesEdition2023Internal.MapStringNestedEnumEntryInternal.PresenceIndices.key]) {
        encoder.writeString(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapStringNestedEnumEntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesEdition2023Internal.MapStringNestedEnumEntryInternal.Companion.decodeWith(
    msg: TestAllTypesEdition2023Internal.MapStringNestedEnumEntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesEdition2023InternalTags.MapStringNestedEnumEntryInternalTags.KEY -> {
                msg.key = decoder.readString()
            }
            TestAllTypesEdition2023InternalTags.MapStringNestedEnumEntryInternalTags.VALUE -> {
                msg.value = TestAllTypesEdition2023.NestedEnum.fromNumber(decoder.readEnum())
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

private fun TestAllTypesEdition2023Internal.MapStringNestedEnumEntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesEdition2023Internal.MapStringNestedEnumEntryInternal.PresenceIndices.key]) {
        __result += WireSize.string(this.key).let { WireSize.tag(1, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapStringNestedEnumEntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.enum(this.value.number)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapStringNestedEnumEntryInternal.asInternal(): TestAllTypesEdition2023Internal.MapStringNestedEnumEntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapStringForeignEnumEntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesEdition2023Internal.MapStringForeignEnumEntryInternal.PresenceIndices.key]) {
        encoder.writeString(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapStringForeignEnumEntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesEdition2023Internal.MapStringForeignEnumEntryInternal.Companion.decodeWith(
    msg: TestAllTypesEdition2023Internal.MapStringForeignEnumEntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesEdition2023InternalTags.MapStringForeignEnumEntryInternalTags.KEY -> {
                msg.key = decoder.readString()
            }
            TestAllTypesEdition2023InternalTags.MapStringForeignEnumEntryInternalTags.VALUE -> {
                msg.value = ForeignEnumEdition2023.fromNumber(decoder.readEnum())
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

private fun TestAllTypesEdition2023Internal.MapStringForeignEnumEntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesEdition2023Internal.MapStringForeignEnumEntryInternal.PresenceIndices.key]) {
        __result += WireSize.string(this.key).let { WireSize.tag(1, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapStringForeignEnumEntryInternal.PresenceIndices.value]) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.enum(this.value.number)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapStringForeignEnumEntryInternal.asInternal(): TestAllTypesEdition2023Internal.MapStringForeignEnumEntryInternal {
    return this
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.GroupLikeTypeInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesEdition2023Internal.GroupLikeTypeInternal.PresenceIndices.groupInt32]) {
        encoder.writeInt32(fieldNr = 202, value = this.groupInt32)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.GroupLikeTypeInternal.PresenceIndices.groupUint32]) {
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
fun TestAllTypesEdition2023Internal.GroupLikeTypeInternal.Companion.decodeWith(
    msg: TestAllTypesEdition2023Internal.GroupLikeTypeInternal,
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
            TestAllTypesEdition2023InternalTags.GroupLikeTypeInternalTags.GROUP_INT32 -> {
                msg.groupInt32 = decoder.readInt32()
            }
            TestAllTypesEdition2023InternalTags.GroupLikeTypeInternalTags.GROUP_UINT32 -> {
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

private fun TestAllTypesEdition2023Internal.GroupLikeTypeInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesEdition2023Internal.GroupLikeTypeInternal.PresenceIndices.groupInt32]) {
        __result += WireSize.tag(202, WireType.VARINT) + WireSize.int32(this.groupInt32)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.GroupLikeTypeInternal.PresenceIndices.groupUint32]) {
        __result += WireSize.tag(203, WireType.VARINT) + WireSize.uInt32(this.groupUint32)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesEdition2023.GroupLikeType.asInternal(): TestAllTypesEdition2023Internal.GroupLikeTypeInternal {
    return this as? TestAllTypesEdition2023Internal.GroupLikeTypeInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapRecursiveEntryInternal.encodeWith(
    encoder: WireEncoder,
    config: ProtoConfig?,
) {
    if (presenceMask[TestAllTypesEdition2023Internal.MapRecursiveEntryInternal.PresenceIndices.key]) {
        encoder.writeInt32(fieldNr = 1, value = this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapRecursiveEntryInternal.PresenceIndices.value]) {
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
fun TestAllTypesEdition2023Internal.MapRecursiveEntryInternal.Companion.decodeWith(
    msg: TestAllTypesEdition2023Internal.MapRecursiveEntryInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TestAllTypesEdition2023InternalTags.MapRecursiveEntryInternalTags.KEY -> {
                msg.key = decoder.readInt32()
            }
            TestAllTypesEdition2023InternalTags.MapRecursiveEntryInternalTags.VALUE -> {
                val target = msg.__valueDelegate.getOrCreate(msg) { TestAllTypesEdition2023Internal() }
                decoder.readMessage(target.asInternal()) { msg, decoder -> TestAllTypesEdition2023Internal.decodeWith(msg, decoder, config) }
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

private fun TestAllTypesEdition2023Internal.MapRecursiveEntryInternal.computeSize(): Int {
    var __result = 0
    if (presenceMask[TestAllTypesEdition2023Internal.MapRecursiveEntryInternal.PresenceIndices.key]) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int32(this.key)
    }

    if (presenceMask[TestAllTypesEdition2023Internal.MapRecursiveEntryInternal.PresenceIndices.value]) {
        __result += this.value.asInternal()._size.let { WireSize.tag(2, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
fun TestAllTypesEdition2023Internal.MapRecursiveEntryInternal.asInternal(): TestAllTypesEdition2023Internal.MapRecursiveEntryInternal {
    return this
}

@InternalRpcApi
fun ForeignEnumEdition2023.Companion.fromNumber(number: Int): ForeignEnumEdition2023 {
    return when (number) {
        0 -> {
            ForeignEnumEdition2023.FOREIGN_FOO
        }
        1 -> {
            ForeignEnumEdition2023.FOREIGN_BAR
        }
        2 -> {
            ForeignEnumEdition2023.FOREIGN_BAZ
        }
        else -> {
            ForeignEnumEdition2023.UNRECOGNIZED(number)
        }
    }
}

@InternalRpcApi
fun TestAllTypesEdition2023.NestedEnum.Companion.fromNumber(
    number: Int,
): TestAllTypesEdition2023.NestedEnum {
    return when (number) {
        0 -> {
            TestAllTypesEdition2023.NestedEnum.FOO
        }
        1 -> {
            TestAllTypesEdition2023.NestedEnum.BAR
        }
        2 -> {
            TestAllTypesEdition2023.NestedEnum.BAZ
        }
        -1 -> {
            TestAllTypesEdition2023.NestedEnum.NEG
        }
        else -> {
            TestAllTypesEdition2023.NestedEnum.UNRECOGNIZED(number)
        }
    }
}

@InternalRpcApi
object TestMessagesEdition2023KtExtensions {
    val extensionInt32: InternalExtensionDescriptor<TestAllTypesEdition2023, Int> = 
        InternalExtensionDescriptor.int32(
            fieldNumber = 120,
            name = "extensionInt32",
            extendee = TestAllTypesEdition2023::class,
        )

    val extensionString: InternalExtensionDescriptor<TestAllTypesEdition2023, String> = 
        InternalExtensionDescriptor.string(
            fieldNumber = 133,
            name = "extensionString",
            extendee = TestAllTypesEdition2023::class,
        )

    val extensionBytes: InternalExtensionDescriptor<TestAllTypesEdition2023, ByteString> = 
        InternalExtensionDescriptor.bytes(
            fieldNumber = 134,
            name = "extensionBytes",
            extendee = TestAllTypesEdition2023::class,
        )

    val groupliketype: InternalExtensionDescriptor<TestAllTypesEdition2023, GroupLikeType> = 
        InternalExtensionDescriptor.message(
            fieldNumber = 121,
            name = "groupliketype",
            extendee = TestAllTypesEdition2023::class,
            valueType = GroupLikeType::class,
            default = { GroupLikeTypeInternal.DEFAULT },
            asInternal = { it.asInternal() },
            encodeWith = { value, encoder, config -> value.asInternal().encodeWith(encoder, config) },
            decodeWith = { value, decoder, config -> GroupLikeTypeInternal.decodeWith(value.asInternal(), decoder, config) },
        )

    val delimitedExt: InternalExtensionDescriptor<TestAllTypesEdition2023, GroupLikeType> = 
        InternalExtensionDescriptor.message(
            fieldNumber = 122,
            name = "delimitedExt",
            extendee = TestAllTypesEdition2023::class,
            valueType = GroupLikeType::class,
            default = { GroupLikeTypeInternal.DEFAULT },
            asInternal = { it.asInternal() },
            encodeWith = { value, encoder, config -> value.asInternal().encodeWith(encoder, config) },
            decodeWith = { value, decoder, config -> GroupLikeTypeInternal.decodeWith(value.asInternal(), decoder, config) },
        )
}
