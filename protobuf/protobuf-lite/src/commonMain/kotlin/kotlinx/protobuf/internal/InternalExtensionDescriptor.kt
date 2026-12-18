/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.protobuf.internal

import kotlinx.io.Buffer
import kotlinx.io.bytestring.ByteString
import kotlinx.protobuf.ProtoConfig
import kotlinx.protobuf.ProtoExtensionDescriptor
import kotlinx.protobuf.ProtobufEncodingException
import kotlinx.rpc.internal.utils.InternalRpcApi
import kotlin.reflect.KClass
import kotlin.reflect.cast
import kotlin.reflect.safeCast

/**
 * Internal runtime descriptor for a protobuf extension field.
 */
@InternalRpcApi
public class InternalExtensionDescriptor<@GeneratedProtoMessage T : Any, V : Any> private constructor(
    /** Extendee message type used by [kotlinx.protobuf.ProtoExtensionRegistry] lookup. */
    public override val messageType: KClass<T>,
    /** Runtime value type used for safe casts from erased `Any` slots. */
    public val valueType: KClass<V>,
    /** Protobuf field number of this extension. */
    public override val fieldNumber: Int,
    /** Human-readable extension name used in debug/string rendering. */
    public val name: String,
    /** Canonical wire type for non-packed encoding. */
    public val wireType: Int,
    /** Accepted wire types during decode (supports packed/unpacked compatibility). */
    public val acceptedWireTypes: Set<Int> = setOf(wireType),
    /** Lazy default value returned by generated extension getters when unset. */
    public val defaultValue: Lazy<V>,
    /** Computes encoded size of the stored extension value, including the tag and potentially length */
    public val size: (fieldNumber: Int, value: Any) -> Int,
    /** Encodes the stored extension value to wire format. */
    public val encode: (encoder: WireEncoder, fieldNumber: Int, value: Any, config: ProtoConfig?) -> Unit,
    /** Decodes one extension field occurrence from wire format.
     *
     * `currentValue` The current value of the extension, or `null` if the field is unset.
     *                     This is necessary for messages that are send in multiple batches and not at ones.
     * Returns `null` when the occurrence doesn't change the value.
     */
    private val decodeUnpacked: (currentValue: Any?, decoder: WireDecoder, context: ExtensionDecodeContext) -> V?,
    /** Optional packed decoder for repeated packable extensions. */
    private val decodePacked: ((currentValue: Any?, decoder: WireDecoder, context: ExtensionDecodeContext) -> V?)? =
        null,
    /** Deep-copy strategy used when copying extension maps between messages. */
    public val copy: (value: Any) -> V,
    /** Packed payload encoder used by `packedRepeated(...)` element descriptors. */
    private val encodePacked: ((encoder: WireEncoder, fieldNumber: Int, value: List<V>) -> Unit)? = null,
    /**
     * Packed payload decoder used by `packedRepeated(...)` element descriptors. Returns `current` with the decoded
     * elements added. It changes `current` in place when `current` is already the list type of the element, so
     * `current` must not be a shared default.
     */
    private val decodePackedValues: (
        (decoder: WireDecoder, current: List<V>, context: ExtensionDecodeContext) -> List<V>
    )? = null,
): ProtoExtensionDescriptor<T, V> {
    /** Decodes one occurrence of this extension. Returns `null` if the occurrence doesn't change the value. */
    public fun decode(currentValue: Any?, decoder: WireDecoder, wireType: Int, context: ExtensionDecodeContext): V? {
        return if (decodePacked != null && wireType == WireType.LENGTH_DELIMITED) {
            decodePacked(currentValue, decoder, context)
        } else {
            decodeUnpacked(currentValue, decoder, context)
        }
    }

    @InternalRpcApi
    public companion object {
        public fun <@GeneratedProtoMessage T : Any> bool(
            fieldNumber: Int,
            name: String,
            extendee: KClass<T>,
            defaultValue: Boolean = false,
        ): InternalExtensionDescriptor<T, Boolean> = InternalExtensionDescriptor(
            fieldNumber = fieldNumber,
            name = name,
            wireType = WireType.VARINT,
            messageType = extendee,
            valueType = Boolean::class,
            defaultValue = lazy { defaultValue },
            size = { fieldNr, value ->
                WireSize.tag(fieldNr, WireType.VARINT) + WireSize.bool(value.encodingCast<Boolean>())
            },
            encode = { enc, fieldNr, value, _ ->
                enc.writeBool(fieldNr, value.encodingCast<Boolean>())
            },
            decodeUnpacked = { _, dec, _ -> dec.readBool() },
            copy = { it as Boolean },
            encodePacked = { enc, fieldNr, value ->
                enc.writePackedBool(fieldNr, value.asPrimitiveList { BooleanArrayList.copyOf(it) })
            },
            decodePackedValues = { dec, current, _ ->
                current.asPrimitiveList { BooleanArrayList.copyOf(it) }.also { dec.readPackedBool(it) }
            },
        )

        public fun <@GeneratedProtoMessage T : Any> int32(
            fieldNumber: Int,
            name: String,
            extendee: KClass<T>,
            defaultValue: Int = 0,
        ): InternalExtensionDescriptor<T, Int> = InternalExtensionDescriptor(
            fieldNumber = fieldNumber,
            name = name,
            wireType = WireType.VARINT,
            messageType = extendee,
            valueType = Int::class,
            defaultValue = lazy { defaultValue },
            size = { fieldNr, value ->
                WireSize.tag(fieldNr, WireType.VARINT) + WireSize.int32(value.encodingCast<Int>())
            },
            encode = { enc, fieldNr, value, _ ->
                enc.writeInt32(fieldNr, value.encodingCast<Int>())
            },
            decodeUnpacked = { _, dec, _ -> dec.readInt32() },
            copy = { it as Int },
            encodePacked = { enc, fieldNr, value ->
                val list = value.asPrimitiveList { IntArrayList.copyOf(it) }
                enc.writePackedInt32(fieldNr, list, WireSize.packedInt32(list))
            },
            decodePackedValues = { dec, current, _ ->
                current.asPrimitiveList { IntArrayList.copyOf(it) }.also { dec.readPackedInt32(it) }
            },
        )

        public fun <@GeneratedProtoMessage T : Any> int64(
            fieldNumber: Int,
            name: String,
            extendee: KClass<T>,
            defaultValue: Long = 0L,
        ): InternalExtensionDescriptor<T, Long> = InternalExtensionDescriptor(
            fieldNumber = fieldNumber,
            name = name,
            wireType = WireType.VARINT,
            messageType = extendee,
            valueType = Long::class,
            defaultValue = lazy { defaultValue },
            size = { fieldNr, value ->
                WireSize.tag(fieldNr, WireType.VARINT) + WireSize.int64(value.encodingCast<Long>())
            },
            encode = { enc, fieldNr, value, _ ->
                enc.writeInt64(fieldNr, value.encodingCast<Long>())
            },
            decodeUnpacked = { _, dec, _ -> dec.readInt64() },
            copy = { it as Long },
            encodePacked = { enc, fieldNr, value ->
                val list = value.asPrimitiveList { LongArrayList.copyOf(it) }
                enc.writePackedInt64(fieldNr, list, WireSize.packedInt64(list))
            },
            decodePackedValues = { dec, current, _ ->
                current.asPrimitiveList { LongArrayList.copyOf(it) }.also { dec.readPackedInt64(it) }
            },
        )

        public fun <@GeneratedProtoMessage T : Any> uint32(
            fieldNumber: Int,
            name: String,
            extendee: KClass<T>,
            defaultValue: UInt = 0u,
        ): InternalExtensionDescriptor<T, UInt> = InternalExtensionDescriptor(
            fieldNumber = fieldNumber,
            name = name,
            wireType = WireType.VARINT,
            messageType = extendee,
            valueType = UInt::class,
            defaultValue = lazy { defaultValue },
            size = { fieldNr, value ->
                WireSize.tag(fieldNr, WireType.VARINT) + WireSize.uInt32(value.encodingCast<UInt>())
            },
            encode = { enc, fieldNr, value, _ ->
                enc.writeUInt32(fieldNr, value.encodingCast<UInt>())
            },
            decodeUnpacked = { _, dec, _ -> dec.readUInt32() },
            copy = { it as UInt },
            encodePacked = { enc, fieldNr, value ->
                val list = value.asPrimitiveList { UIntArrayList.copyOf(it) }
                enc.writePackedUInt32(fieldNr, list, WireSize.packedUInt32(list))
            },
            decodePackedValues = { dec, current, _ ->
                current.asPrimitiveList { UIntArrayList.copyOf(it) }.also { dec.readPackedUInt32(it) }
            },
        )

        public fun <@GeneratedProtoMessage T : Any> uint64(
            fieldNumber: Int,
            name: String,
            extendee: KClass<T>,
            defaultValue: ULong = 0uL,
        ): InternalExtensionDescriptor<T, ULong> = InternalExtensionDescriptor(
            fieldNumber = fieldNumber,
            name = name,
            wireType = WireType.VARINT,
            messageType = extendee,
            valueType = ULong::class,
            defaultValue = lazy { defaultValue },
            size = { fieldNr, value ->
                WireSize.tag(fieldNr, WireType.VARINT) + WireSize.uInt64(value.encodingCast<ULong>())
            },
            encode = { enc, fieldNr, value, _ ->
                enc.writeUInt64(fieldNr, value.encodingCast<ULong>())
            },
            decodeUnpacked = { _, dec, _ -> dec.readUInt64() },
            copy = { it as ULong },
            encodePacked = { enc, fieldNr, value ->
                val list = value.asPrimitiveList { ULongArrayList.copyOf(it) }
                enc.writePackedUInt64(fieldNr, list, WireSize.packedUInt64(list))
            },
            decodePackedValues = { dec, current, _ ->
                current.asPrimitiveList { ULongArrayList.copyOf(it) }.also { dec.readPackedUInt64(it) }
            },
        )

        public fun <@GeneratedProtoMessage T : Any> sint32(
            fieldNumber: Int,
            name: String,
            extendee: KClass<T>,
            defaultValue: Int = 0,
        ): InternalExtensionDescriptor<T, Int> = InternalExtensionDescriptor(
            fieldNumber = fieldNumber,
            name = name,
            wireType = WireType.VARINT,
            messageType = extendee,
            valueType = Int::class,
            defaultValue = lazy { defaultValue },
            size = { fieldNr, value ->
                WireSize.tag(fieldNr, WireType.VARINT) + WireSize.sInt32(value.encodingCast<Int>())
            },
            encode = { enc, fieldNr, value, _ ->
                enc.writeSInt32(fieldNr, value.encodingCast<Int>())
            },
            decodeUnpacked = { _, dec, _ -> dec.readSInt32() },
            copy = { it as Int },
            encodePacked = { enc, fieldNr, value ->
                val list = value.asPrimitiveList { IntArrayList.copyOf(it) }
                enc.writePackedSInt32(fieldNr, list, WireSize.packedSInt32(list))
            },
            decodePackedValues = { dec, current, _ ->
                current.asPrimitiveList { IntArrayList.copyOf(it) }.also { dec.readPackedSInt32(it) }
            },
        )

        public fun <@GeneratedProtoMessage T : Any> sint64(
            fieldNumber: Int,
            name: String,
            extendee: KClass<T>,
            defaultValue: Long = 0L,
        ): InternalExtensionDescriptor<T, Long> = InternalExtensionDescriptor(
            fieldNumber = fieldNumber,
            name = name,
            wireType = WireType.VARINT,
            messageType = extendee,
            valueType = Long::class,
            defaultValue = lazy { defaultValue },
            size = { fieldNr, value ->
                WireSize.tag(fieldNr, WireType.VARINT) + WireSize.sInt64(value.encodingCast<Long>())
            },
            encode = { enc, fieldNr, value, _ ->
                enc.writeSInt64(fieldNr, value.encodingCast<Long>())
            },
            decodeUnpacked = { _, dec, _ -> dec.readSInt64() },
            copy = { it as Long },
            encodePacked = { enc, fieldNr, value ->
                val list = value.asPrimitiveList { LongArrayList.copyOf(it) }
                enc.writePackedSInt64(fieldNr, list, WireSize.packedSInt64(list))
            },
            decodePackedValues = { dec, current, _ ->
                current.asPrimitiveList { LongArrayList.copyOf(it) }.also { dec.readPackedSInt64(it) }
            },
        )

        public fun <@GeneratedProtoMessage T : Any> fixed32(
            fieldNumber: Int,
            name: String,
            extendee: KClass<T>,
            defaultValue: UInt = 0u,
        ): InternalExtensionDescriptor<T, UInt> = InternalExtensionDescriptor(
            fieldNumber = fieldNumber,
            name = name,
            wireType = WireType.FIXED32,
            messageType = extendee,
            valueType = UInt::class,
            defaultValue = lazy { defaultValue },
            size = { fieldNr, value ->
                WireSize.tag(fieldNr, WireType.FIXED32) + WireSize.fixed32(value.encodingCast<UInt>())
            },
            encode = { enc, fieldNr, value, _ ->
                enc.writeFixed32(fieldNr, value.encodingCast<UInt>())
            },
            decodeUnpacked = { _, dec, _ -> dec.readFixed32() },
            copy = { it as UInt },
            encodePacked = { enc, fieldNr, value ->
                enc.writePackedFixed32(fieldNr, value.asPrimitiveList { UIntArrayList.copyOf(it) })
            },
            decodePackedValues = { dec, current, _ ->
                current.asPrimitiveList { UIntArrayList.copyOf(it) }.also { dec.readPackedFixed32(it) }
            },
        )

        public fun <@GeneratedProtoMessage T : Any> fixed64(
            fieldNumber: Int,
            name: String,
            extendee: KClass<T>,
            defaultValue: ULong = 0uL,
        ): InternalExtensionDescriptor<T, ULong> = InternalExtensionDescriptor(
            fieldNumber = fieldNumber,
            name = name,
            wireType = WireType.FIXED64,
            messageType = extendee,
            valueType = ULong::class,
            defaultValue = lazy { defaultValue },
            size = { fieldNr, value ->
                WireSize.tag(fieldNr, WireType.FIXED64) + WireSize.fixed64(value.encodingCast<ULong>())
            },
            encode = { enc, fieldNr, value, _ ->
                enc.writeFixed64(fieldNr, value.encodingCast<ULong>())
            },
            decodeUnpacked = { _, dec, _ -> dec.readFixed64() },
            copy = { it as ULong },
            encodePacked = { enc, fieldNr, value ->
                enc.writePackedFixed64(fieldNr, value.asPrimitiveList { ULongArrayList.copyOf(it) })
            },
            decodePackedValues = { dec, current, _ ->
                current.asPrimitiveList { ULongArrayList.copyOf(it) }.also { dec.readPackedFixed64(it) }
            },
        )

        public fun <@GeneratedProtoMessage T : Any> sfixed32(
            fieldNumber: Int,
            name: String,
            extendee: KClass<T>,
            defaultValue: Int = 0,
        ): InternalExtensionDescriptor<T, Int> = InternalExtensionDescriptor(
            fieldNumber = fieldNumber,
            name = name,
            wireType = WireType.FIXED32,
            messageType = extendee,
            valueType = Int::class,
            defaultValue = lazy { defaultValue },
            size = { fieldNr, value ->
                WireSize.tag(fieldNr, WireType.FIXED32) + WireSize.sFixed32(value.encodingCast<Int>())
            },
            encode = { enc, fieldNr, value, _ ->
                enc.writeSFixed32(fieldNr, value.encodingCast<Int>())
            },
            decodeUnpacked = { _, dec, _ -> dec.readSFixed32() },
            copy = { it as Int },
            encodePacked = { enc, fieldNr, value ->
                enc.writePackedSFixed32(fieldNr, value.asPrimitiveList { IntArrayList.copyOf(it) })
            },
            decodePackedValues = { dec, current, _ ->
                current.asPrimitiveList { IntArrayList.copyOf(it) }.also { dec.readPackedSFixed32(it) }
            },
        )

        public fun <@GeneratedProtoMessage T : Any> sfixed64(
            fieldNumber: Int,
            name: String,
            extendee: KClass<T>,
            defaultValue: Long = 0L,
        ): InternalExtensionDescriptor<T, Long> = InternalExtensionDescriptor(
            fieldNumber = fieldNumber,
            name = name,
            wireType = WireType.FIXED64,
            messageType = extendee,
            valueType = Long::class,
            defaultValue = lazy { defaultValue },
            size = { fieldNr, value ->
                WireSize.tag(fieldNr, WireType.FIXED64) + WireSize.sFixed64(value.encodingCast<Long>())
            },
            encode = { enc, fieldNr, value, _ ->
                enc.writeSFixed64(fieldNr, value.encodingCast<Long>())
            },
            decodeUnpacked = { _, dec, _ -> dec.readSFixed64() },
            copy = { it as Long },
            encodePacked = { enc, fieldNr, value ->
                enc.writePackedSFixed64(fieldNr, value.asPrimitiveList { LongArrayList.copyOf(it) })
            },
            decodePackedValues = { dec, current, _ ->
                current.asPrimitiveList { LongArrayList.copyOf(it) }.also { dec.readPackedSFixed64(it) }
            },
        )

        public fun <@GeneratedProtoMessage T : Any> float(
            fieldNumber: Int,
            name: String,
            extendee: KClass<T>,
            defaultValue: Float = 0f,
        ): InternalExtensionDescriptor<T, Float> = InternalExtensionDescriptor(
            fieldNumber = fieldNumber,
            name = name,
            wireType = WireType.FIXED32,
            messageType = extendee,
            valueType = Float::class,
            defaultValue = lazy { defaultValue },
            size = { fieldNr, value ->
                WireSize.tag(fieldNr, WireType.FIXED32) + WireSize.float(value.encodingCast<Float>())
            },
            encode = { enc, fieldNr, value, _ ->
                enc.writeFloat(fieldNr, value.encodingCast<Float>())
            },
            decodeUnpacked = { _, dec, _ -> dec.readFloat() },
            copy = { it as Float },
            encodePacked = { enc, fieldNr, value ->
                enc.writePackedFloat(fieldNr, value.asPrimitiveList { FloatArrayList.copyOf(it) })
            },
            decodePackedValues = { dec, current, _ ->
                current.asPrimitiveList { FloatArrayList.copyOf(it) }.also { dec.readPackedFloat(it) }
            },
        )

        public fun <@GeneratedProtoMessage T : Any> double(
            fieldNumber: Int,
            name: String,
            extendee: KClass<T>,
            defaultValue: Double = 0.0,
        ): InternalExtensionDescriptor<T, Double> = InternalExtensionDescriptor(
            fieldNumber = fieldNumber,
            name = name,
            wireType = WireType.FIXED64,
            messageType = extendee,
            valueType = Double::class,
            defaultValue = lazy { defaultValue },
            size = { fieldNr, value ->
                WireSize.tag(fieldNr, WireType.FIXED64) + WireSize.double(value.encodingCast<Double>())
            },
            encode = { enc, fieldNr, value, _ ->
                enc.writeDouble(fieldNr, value.encodingCast<Double>())
            },
            decodeUnpacked = { _, dec, _ -> dec.readDouble() },
            copy = { it as Double },
            encodePacked = { enc, fieldNr, value ->
                enc.writePackedDouble(fieldNr, value.asPrimitiveList { DoubleArrayList.copyOf(it) })
            },
            decodePackedValues = { dec, current, _ ->
                current.asPrimitiveList { DoubleArrayList.copyOf(it) }.also { dec.readPackedDouble(it) }
            },
        )

        public fun <@GeneratedProtoMessage T : Any> bytes(
            fieldNumber: Int,
            name: String,
            extendee: KClass<T>,
            defaultValue: ByteString = ByteString(),
        ): InternalExtensionDescriptor<T, ByteString> = InternalExtensionDescriptor(
            fieldNumber = fieldNumber,
            name = name,
            wireType = WireType.LENGTH_DELIMITED,
            messageType = extendee,
            valueType = ByteString::class,
            defaultValue = lazy { defaultValue },
            size = { fieldNr, value ->
                val bytes = value.encodingCast<ByteString>()
                WireSize.tag(fieldNr, WireType.LENGTH_DELIMITED) +
                    WireSize.uInt32(bytes.size.toUInt()) + WireSize.bytes(bytes)
            },
            encode = { enc, fieldNr, value, _ -> enc.writeBytes(fieldNr, value.encodingCast<ByteString>()) },
            decodeUnpacked = { _, dec, _ -> dec.readBytes() },
            copy = { it as ByteString },
        )

        public fun <@GeneratedProtoMessage T : Any> string(
            fieldNumber: Int,
            name: String,
            extendee: KClass<T>,
            defaultValue: String = "",
        ): InternalExtensionDescriptor<T, String> = InternalExtensionDescriptor(
            fieldNumber = fieldNumber,
            name = name,
            wireType = WireType.LENGTH_DELIMITED,
            messageType = extendee,
            valueType = String::class,
            defaultValue = lazy { defaultValue },
            size = { fieldNr, value ->
                val string = value.encodingCast<String>()
                val size = WireSize.string(string)
                WireSize.tag(fieldNr, WireType.LENGTH_DELIMITED) + WireSize.uInt32(size.toUInt()) + size
            },
            encode = { enc, fieldNr, value, _ -> enc.writeString(fieldNr, value.encodingCast<String>()) },
            decodeUnpacked = { _, dec, _ -> dec.readString() },
            copy = { it as String },
        )

        public fun <@GeneratedProtoMessage T : Any, V : Any> enum(
            fieldNumber: Int,
            name: String,
            extendee: KClass<T>,
            valueType: KClass<V>,
            encodeValue: (V) -> Int,
            decodeValue: (Int) -> V?,
            defaultValue: () -> V
        ): InternalExtensionDescriptor<T, V> = InternalExtensionDescriptor(
            fieldNumber = fieldNumber,
            name = name,
            wireType = WireType.VARINT,
            messageType = extendee,
            valueType = valueType,
            defaultValue = lazy { defaultValue() },
            size = { fieldNr, value ->
                WireSize.tag(fieldNr, WireType.VARINT) + WireSize.enum(encodeValue(value.encodingCast(valueType)))
            },
            encode = { enc, fieldNr, value, _ ->
                enc.writeEnum(
                    fieldNr = fieldNr,
                    value = encodeValue(value.encodingCast(valueType))
                )
            },
            decodeUnpacked = { _, dec, context -> dec.readEnum(fieldNumber, context.unknownFields, decodeValue) },
            copy = { valueType.cast(it) },
            encodePacked = { enc, fieldNr, value ->
                val numbers = value.mapToIntArrayList(encodeValue)
                enc.writePackedEnum(fieldNr, numbers, WireSize.packedEnum(numbers))
            },
            decodePackedValues = { dec, current, context ->
                @Suppress("UNCHECKED_CAST")
                val destination = current as? ArrayList<V> ?: ArrayList(current)
                dec.readPackedEnum(destination, fieldNumber, context.unknownFields, decodeValue)
                destination
            },
        )

        public fun <@GeneratedProtoMessage T : Any, V : Any> message(
            fieldNumber: Int,
            name: String,
            extendee: KClass<T>,
            valueType: KClass<V>,
            default: () -> V,
            asInternal: (V) -> InternalMessage,
            encodeWith: (V, WireEncoder, ProtoConfig?) -> Unit,
            decodeWith: (V, WireDecoder, ProtoConfig?) -> Unit
        ): InternalExtensionDescriptor<T, V> {
            val sharedDefault = lazy(default)
            return InternalExtensionDescriptor(
                fieldNumber = fieldNumber,
                name = name,
                wireType = WireType.LENGTH_DELIMITED,
                messageType = extendee,
                valueType = valueType,
                defaultValue = sharedDefault,
                size = { fieldNr, value ->
                    val size = asInternal(value.encodingCast(valueType))._size
                    WireSize.tag(fieldNr, WireType.LENGTH_DELIMITED) + WireSize.uInt32(size.toUInt()) + size
                },
                encode = { enc, fieldNr, value, config ->
                    val value = value.encodingCast(valueType)
                    val internal = asInternal(value)
                    enc.writeMessage(fieldNr, internal) { encodeWith(value, it, config) }
                },
                decodeUnpacked = { currentMessage, dec, context ->
                    val msg = currentMessage?.let { valueType.cast(it) } ?: run {
                        @Suppress("UNCHECKED_CAST")
                        asInternal(sharedDefault.value).copyInternal() as V
                    }
                    val internal = asInternal(msg)
                    dec.readMessage(internal) { _, dec ->
                        decodeWith(msg, dec, context.config)
                    }
                    msg
                },
                copy = {
                    @Suppress("UNCHECKED_CAST")
                    asInternal(it.encodingCast(valueType)).copyInternal() as V
                }
            )
        }

        public fun <@GeneratedProtoMessage T : Any, V : Any> group(
            fieldNumber: Int,
            name: String,
            extendee: KClass<T>,
            valueType: KClass<V>,
            default: () -> V,
            asInternal: (V) -> InternalMessage,
            encodeWith: (V, WireEncoder, ProtoConfig?) -> Unit,
            decodeWith: (V, WireDecoder, ProtoConfig?, WireTag?) -> Unit,
        ): InternalExtensionDescriptor<T, V> {
            val sharedDefault = lazy(default)
            return InternalExtensionDescriptor(
                fieldNumber = fieldNumber,
                name = name,
                wireType = WireType.START_GROUP,
                messageType = extendee,
                valueType = valueType,
                defaultValue = sharedDefault,
                size = { fieldNr, value ->
                    val groupSize = asInternal(value.encodingCast(valueType))._size
                    WireSize.tag(fieldNr, WireType.START_GROUP) +
                        groupSize +
                        WireSize.tag(fieldNr, WireType.END_GROUP)
                },
                encode = { enc, fieldNr, value, config ->
                    val value = value.encodingCast(valueType)
                    val internal = asInternal(value)
                    enc.writeGroupMessage(fieldNr, internal) { encodeWith(value, it, config) }
                },
                decodeUnpacked = { currentMessage, dec, context ->
                    val msg = currentMessage?.let { valueType.cast(it) } ?: run {
                        @Suppress("UNCHECKED_CAST")
                        asInternal(sharedDefault.value).copyInternal() as V
                    }
                    val internal = asInternal(msg)
                    val startGroup = WireTag(fieldNumber, WireType.START_GROUP)
                    dec.readGroup(internal) { _, decoder ->
                        decodeWith(msg, decoder, context.config, startGroup)
                    }
                    msg
                },
                copy = {
                    @Suppress("UNCHECKED_CAST")
                    asInternal(it.encodingCast(valueType)).copyInternal() as V
                }
            )
        }

        public fun <@GeneratedProtoMessage T : Any, E : Any> repeated(
            elementDescriptor: InternalExtensionDescriptor<T, E>,
        ): InternalExtensionDescriptor<T, List<E>> {
            @Suppress("UNCHECKED_CAST")
            val listType = List::class as KClass<List<E>>

            return InternalExtensionDescriptor(
                fieldNumber = elementDescriptor.fieldNumber,
                name = elementDescriptor.name,
                wireType = elementDescriptor.wireType,
                // A parser must accept packed and unpacked data for each repeated packable field.
                acceptedWireTypes = if (elementDescriptor.decodePackedValues != null) {
                    setOf(WireType.LENGTH_DELIMITED, elementDescriptor.wireType)
                } else {
                    setOf(elementDescriptor.wireType)
                },
                messageType = elementDescriptor.messageType,
                valueType = listType,
                defaultValue = lazyOf(emptyList()),
                size = { _, value ->
                    // Non-packed repeated extensions write one field occurrence per element.
                    listType.cast(value).sumOf { rawElement ->
                        elementDescriptor.size(elementDescriptor.fieldNumber, rawElement)
                    }
                },
                encode = { enc, _, value, config ->
                    listType.cast(value).forEach { rawElement ->
                        elementDescriptor.encode(enc, elementDescriptor.fieldNumber, rawElement, config)
                    }
                },
                decodeUnpacked = elementDescriptor.unpackedListDecoder(listType),
                decodePacked = elementDescriptor.decodePackedValues?.let { decodePackedValues ->
                    packedListDecoder(decodePackedValues, listType)
                },
                copy = { value ->
                    listType.cast(value).map { rawElement ->
                        elementDescriptor.copy(rawElement)
                    }
                },
            )
        }

        public fun <@GeneratedProtoMessage T : Any, E : Any> packedRepeated(
            elementDescriptor: InternalExtensionDescriptor<T, E>,
        ): InternalExtensionDescriptor<T, List<E>> {
            val encodePacked = requireNotNull(elementDescriptor.encodePacked) {
                "Packed extension not supported for " +
                    "${elementDescriptor.name}: ${elementDescriptor.valueType.simpleName}"
            }
            val decodePackedValues = requireNotNull(elementDescriptor.decodePackedValues) {
                "Packed extension not supported for " +
                    "${elementDescriptor.name}: ${elementDescriptor.valueType.simpleName}"
            }

            @Suppress("UNCHECKED_CAST")
            val listType = List::class as KClass<List<E>>
            val elementTagSize = WireSize.tag(elementDescriptor.fieldNumber, elementDescriptor.wireType)

            return InternalExtensionDescriptor(
                fieldNumber = elementDescriptor.fieldNumber,
                name = elementDescriptor.name,
                wireType = WireType.LENGTH_DELIMITED,
                acceptedWireTypes = setOf(WireType.LENGTH_DELIMITED, elementDescriptor.wireType),
                messageType = elementDescriptor.messageType,
                valueType = listType,
                defaultValue = lazyOf(emptyList()),
                size = { _, value ->
                    val elements = listType.cast(value)
                    if (elements.isEmpty()) {
                        0
                    } else {
                        val payloadSize = elements.sumOf { rawElement ->
                            elementDescriptor.size(elementDescriptor.fieldNumber, rawElement) - elementTagSize
                        }
                        WireSize.tag(elementDescriptor.fieldNumber, WireType.LENGTH_DELIMITED) +
                            WireSize.uInt32(payloadSize.toUInt()) +
                            payloadSize
                    }
                },
                encode = { enc, _, value, _ ->
                    val elements = listType.cast(value)
                    if (elements.isNotEmpty()) {
                        encodePacked(enc, elementDescriptor.fieldNumber, elements)
                    }
                },
                decodeUnpacked = elementDescriptor.unpackedListDecoder(listType),
                decodePacked = packedListDecoder(decodePackedValues, listType),
                copy = { value ->
                    listType.cast(value).map { rawElement ->
                        elementDescriptor.copy(rawElement)
                    }
                },
            )
        }
    }

    private fun unpackedListDecoder(
        listType: KClass<List<V>>,
    ): (Any?, WireDecoder, ExtensionDecodeContext) -> List<V>? = { currentValue, dec, context ->
        val current = currentValue?.let { listType.cast(it) }
        val element = decodeUnpacked(null, dec, context)
        if (element == null) {
            current
        } else {
            val result = current as MutableList? ?: mutableListOf()
            result += element
            result
        }
    }
}

private fun <E> packedListDecoder(
    decodePackedValues: (WireDecoder, List<E>, ExtensionDecodeContext) -> List<E>,
    listType: KClass<List<E>>,
): (Any?, WireDecoder, ExtensionDecodeContext) -> List<E>? = { currentValue, dec, context ->
    val current = currentValue?.let { listType.cast(it) } ?: emptyList()
    // An unset extension stays unset if the payload has no known elements.
    decodePackedValues(dec, current, context).takeUnless { it.isEmpty() }
}

/** [unknownFields] is `null` if the config discards unknown fields. */
@InternalRpcApi
public class ExtensionDecodeContext(
    public val config: ProtoConfig?,
    public val unknownFields: Buffer?,
)

private inline fun <reified T : Any> Any.encodingCast(): T {
    return encodingCast(T::class)
}

private fun <T : Any> Any.encodingCast(valueType: KClass<T>): T {
    return valueType.safeCast(this) ?: throw ProtobufEncodingException(
        "Extension expected value of type ${valueType.simpleName}, got ${this::class.simpleName}"
    )
}

private inline fun <V, reified L : List<V>> List<V>.asPrimitiveList(copyOf: (List<V>) -> L): L =
    this as? L ?: copyOf(this)
