/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.protobuf.internal

import kotlinx.io.Buffer
import kotlinx.io.bytestring.ByteString
import kotlinx.io.bytestring.unsafe.UnsafeByteStringApi
import kotlinx.io.bytestring.unsafe.UnsafeByteStringOperations
import kotlinx.protobuf.ProtobufDecodingException
import kotlinx.rpc.internal.utils.InternalRpcApi

/**
 * Decodes protobuf fields in wire format.
 *
 * Call [readTag] for each field, then the `read` function for the field type. [readTag] returns an end marker at the
 * end of the message. A decoder exists only inside [decodeWire] or a marshaller decode.
 *
 * The `readPacked*` functions append their elements to the destination list. An empty payload appends nothing, so
 * several occurrences of one field concatenate.
 */
@InternalRpcApi
public class WireDecoder internal constructor(
    private val input: WireInput,
    /** The maximum nesting depth of messages and groups. */
    public val recursionLimit: Int,
) {
    private var depth = 0

    /** Returns the next tag, or a tag with [WireTag.isEnd] at the end of the message. */
    public fun readTag(): WireTag {
        if (input.isClosed) {
            throw ProtobufDecodingException("The WireDecoder is used after its decoding scope ended.")
        }
        if (input.isAtLimit) {
            return WireTag.END
        }
        val raw = input.readTagVarint()
        val tag = WireTag(raw)
        if (tag.fieldNr == 0) {
            throw ProtobufDecodingException.invalidTag(raw.toUInt())
        }
        val type = raw and WireTag.TYPE_MASK
        if (type > WireType.FIXED32) {
            throw ProtobufDecodingException("Invalid wire type: $type")
        }
        return tag
    }

    public fun readBool(): Boolean = input.readVarint64() != 0L

    public fun readInt32(): Int = input.readVarint32()

    public fun readInt64(): Long = input.readVarint64()

    public fun readUInt32(): UInt = input.readVarint32().toUInt()

    public fun readUInt64(): ULong = input.readVarint64().toULong()

    public fun readSInt32(): Int = ZigZag.decode(UInt32(input.readVarint32())).value

    public fun readSInt64(): Long = ZigZag.decode(UInt64(input.readVarint64())).value

    public fun readFixed32(): UInt = input.readFixed32().toUInt()

    public fun readFixed64(): ULong = input.readFixed64().toULong()

    public fun readSFixed32(): Int = input.readFixed32()

    public fun readSFixed64(): Long = input.readFixed64()

    public fun readFloat(): Float = Float.fromBits(input.readFixed32())

    public fun readDouble(): Double = Double.fromBits(input.readFixed64())

    public fun <T : Any> readEnum(fieldNumber: Int, unknownFields: Buffer?, fromNumber: (Int) -> T?): T? {
        // All 64 bits, so that an unknown negative number goes to the unknown fields unchanged.
        val number = input.readVarint64()
        val value = fromNumber(number.toInt())
        if (value == null && unknownFields != null) {
            writeUnknownTag(WireTag(fieldNumber, WireType.VARINT), unknownFields)
            Varint.encode(UInt64(number)) { unknownFields.writeByte(it) }
        }
        return value
    }

    public fun readString(): String = input.readUtf8(readLength())

    @OptIn(UnsafeByteStringApi::class)
    public fun readBytes(): ByteString {
        val length = readLength()
        return if (length == 0) {
            ByteString()
        } else {
            UnsafeByteStringOperations.wrapUnsafe(input.readBytes(length))
        }
    }

    public fun <T : Any> readPackedEnum(
        destination: MutableList<T>,
        fieldNumber: Int,
        unknownFields: Buffer?,
        fromNumber: (Int) -> T?,
    ) {
        readPackedVarints {
            readEnum(fieldNumber, unknownFields, fromNumber)?.let { destination.add(it) }
        }
    }

    public fun <K, V : Any> readMapEntry(
        destination: MutableMap<K, V>,
        keyWireType: Int,
        valueWireType: Int,
        defaultKey: K,
        defaultValue: V,
        readKey: (WireDecoder) -> K,
        readValue: (WireDecoder) -> V,
    ) {
        decodeLengthDelimitedInLimit {
            decodeMapEntry(destination, keyWireType, valueWireType, defaultKey, defaultValue, readKey) { d, _ ->
                readValue(d)
            }
        }
    }

    /**
     * [defaultValue] must be a new message instance because [decodeValue] mutates it directly.
     * Repeated field 2 (value) tags in one entry call [decodeValue] on the same instance so their fields merge.
     */
    public fun <K, V : InternalMessage> readMessageMapEntry(
        destination: MutableMap<K, in V>,
        keyWireType: Int,
        defaultKey: K,
        defaultValue: V,
        readKey: (WireDecoder) -> K,
        decodeValue: (V, WireDecoder) -> Unit,
    ) {
        decodeLengthDelimitedInLimit {
            decodeMapEntry(
                destination,
                keyWireType,
                WireType.LENGTH_DELIMITED,
                defaultKey,
                defaultValue,
                readKey,
            ) { d, v ->
                d.readMessage(v, decodeValue)
                v
            }
        }
    }

    /**
     * If [fromNumber] returns `null` for the final value, leaves [destination] unchanged and
     * - In case [unknownFields] isn't `null`, writes the original entry bytes to it under [fieldNumber].
     * - In case [unknownFields] is `null`, decodes directly with no byte copy and skips the entry.
     */
    public fun <K, V : Any> readClosedEnumMapEntry(
        destination: MutableMap<K, V>,
        fieldNumber: Int,
        keyWireType: Int,
        defaultKey: K,
        defaultValue: V,
        unknownFields: Buffer?,
        readKey: (WireDecoder) -> K,
        fromNumber: (Int) -> V?,
    ) {
        if (unknownFields == null) {
            decodeLengthDelimitedInLimit {
                decodeMapEntry(destination, keyWireType, WireType.VARINT, defaultKey, defaultValue, readKey) { d, _ ->
                    fromNumber(d.readInt32())
                }
            }
            return
        }
        enterNested()
        try {
            // WireInput can't rewind, so this copies the entry bytes first so unknownFields can get them on rejection.
            val bytes = input.readBytes(readLength())
            val accepted = decodeSegments(
                ArrayInputSegments(bytes, 0, bytes.size),
                bytes.size,
                recursionLimit - depth,
            ) { decoder ->
                decoder.decodeMapEntry(
                    destination,
                    keyWireType,
                    WireType.VARINT,
                    defaultKey,
                    defaultValue,
                    readKey,
                ) { d, _ ->
                    fromNumber(d.readInt32())
                }
            }
            if (!accepted) {
                // Add fieldtag+length+bytes to the unknownField buffer.
                writeUnknownTag(WireTag(fieldNumber, WireType.LENGTH_DELIMITED), unknownFields)
                Varint.encode(UInt32(bytes.size)) { unknownFields.writeByte(it) }
                unknownFields.write(bytes)
            }
        } finally {
            depth--
        }
    }

    /**
     * The packed readers. Each `destination` is the primitive array list of the field type, see [IntArrayList].
     * Each occurrence of a field appends to the same destination.
     */
    public fun readPackedInt32(destination: IntArrayList) {
        readPackedVarints { destination.addInt(readInt32()) }
    }

    public fun readPackedInt64(destination: LongArrayList) {
        readPackedVarints { destination.addLong(readInt64()) }
    }

    public fun readPackedUInt32(destination: UIntArrayList) {
        readPackedVarints { destination.addUInt(readUInt32()) }
    }

    public fun readPackedUInt64(destination: ULongArrayList) {
        readPackedVarints { destination.addULong(readUInt64()) }
    }

    public fun readPackedSInt32(destination: IntArrayList) {
        readPackedVarints { destination.addInt(readSInt32()) }
    }

    public fun readPackedSInt64(destination: LongArrayList) {
        readPackedVarints { destination.addLong(readSInt64()) }
    }

    public fun readPackedBool(destination: BooleanArrayList) {
        readPackedVarints { destination.addBoolean(readBool()) }
    }

    public fun readPackedFixed32(destination: UIntArrayList) {
        val count = readPackedFixedCount(4)
        destination.ensureCapacity(destination.size + count)
        repeat(count) { destination.addUInt(readFixed32()) }
    }

    public fun readPackedSFixed32(destination: IntArrayList) {
        val count = readPackedFixedCount(4)
        destination.ensureCapacity(destination.size + count)
        repeat(count) { destination.addInt(readSFixed32()) }
    }

    public fun readPackedFloat(destination: FloatArrayList) {
        val count = readPackedFixedCount(4)
        destination.ensureCapacity(destination.size + count)
        repeat(count) { destination.addFloat(readFloat()) }
    }

    public fun readPackedFixed64(destination: ULongArrayList) {
        val count = readPackedFixedCount(8)
        destination.ensureCapacity(destination.size + count)
        repeat(count) { destination.addULong(readFixed64()) }
    }

    public fun readPackedSFixed64(destination: LongArrayList) {
        val count = readPackedFixedCount(8)
        destination.ensureCapacity(destination.size + count)
        repeat(count) { destination.addLong(readSFixed64()) }
    }

    public fun readPackedDouble(destination: DoubleArrayList) {
        val count = readPackedFixedCount(8)
        destination.ensureCapacity(destination.size + count)
        repeat(count) { destination.addDouble(readDouble()) }
    }

    public fun <T : InternalMessage> readMessage(msg: T, decoder: (T, WireDecoder) -> Unit) {
        decodeLengthDelimitedInLimit {
            decoder(msg, this)
        }
    }

    public fun <T : InternalMessage> readGroup(msg: T, decoder: (T, WireDecoder) -> Unit) {
        enterNested()
        decoder(msg, this)
        depth--
    }

    public fun skipUnknownField(tag: WireTag) {
        readOrSkipUnknownField(tag, null)
    }

    /**
     * Appends the original bytes of [tag] and its value to [unknownFields].
     * If [unknownFields] is `null`, skips the field.
     */
    public fun readUnknownField(tag: WireTag, unknownFields: Buffer?) {
        readOrSkipUnknownField(tag, unknownFields)
    }

    private fun readLength(): Int {
        return checkedLength(input.readVarint32())
    }

    private fun checkedLength(length: Int): Int {
        if (length < 0) {
            throw ProtobufDecodingException.negativeSize()
        }
        if (length > input.bytesUntilLimit) {
            throw ProtobufDecodingException.truncatedMessage()
        }
        return length
    }

    private fun enterNested() {
        if (depth >= recursionLimit) {
            throw ProtobufDecodingException.recursionLimitExceeded(recursionLimit)
        }
        depth++
    }

    /**
     * Reads a length-delimited payload as one nesting level and checks that [block] consumes all of its bytes.
     */
    private inline fun decodeLengthDelimitedInLimit(block: () -> Unit) {
        enterNested()
        try {
            val length = readLength()
            val oldLimit = input.pushLimit(length)
            block()
            if (!input.isAtLimit) {
                throw ProtobufDecodingException.truncatedMessage()
            }
            input.popLimit(oldLimit)
        } finally {
            depth--
        }
    }

    /**
     * Decodes a map entry from the current limit into [destination].
     *
     * @param readValue Gets the current entry value (initially [defaultValue]) so message values can merge
     *   repeated field 2 (value) tags. Returns `null` for an unrecognized value.
     * @return `true` if this call puts the entry into [destination], or `false` if the final value is `null`.
     */
    private fun <K, V : Any> decodeMapEntry(
        destination: MutableMap<K, in V>,
        keyWireType: Int,
        valueWireType: Int,
        defaultKey: K,
        defaultValue: V,
        readKey: (WireDecoder) -> K,
        readValue: (decoder: WireDecoder, currentValue: V) -> V?,
    ): Boolean {
        val keyTag = WireTag(1, keyWireType).raw
        val valueTag = WireTag(2, valueWireType).raw
        var key = defaultKey
        var value: V? = defaultValue
        while (true) {
            val tag = readTag()
            when (tag.raw) {
                0 -> {
                    break
                }

                keyTag -> {
                    key = readKey(this)
                }

                valueTag -> {
                    value = readValue(this, value ?: defaultValue)
                }

                else -> {
                    if (tag.wireType == WireType.END_GROUP) {
                        throw ProtobufDecodingException("Unexpected END_GROUP tag.")
                    }
                    skipUnknownField(tag)
                }
            }
        }
        val finalValue = value ?: return false
        destination[key] = finalValue
        return true
    }

    private inline fun readPackedVarints(readElement: () -> Unit) {
        val length = readLength()
        if (length == 0) {
            return
        }
        val oldLimit = input.pushLimit(length)
        while (!input.isAtLimit) {
            readElement()
        }
        input.popLimit(oldLimit)
    }

    /** Reads the length of a packed fixed-width field and returns its element count. */
    private fun readPackedFixedCount(elementSize: Int): Int {
        val length = readLength()
        if (length % elementSize != 0) {
            throw ProtobufDecodingException("Packed field length $length isn't a multiple of $elementSize.")
        }
        return length / elementSize
    }

    private fun readOrSkipUnknownField(tag: WireTag, out: Buffer?) {
        writeUnknownTag(tag, out)
        when (tag.wireType) {
            WireType.VARINT -> {
                if (out == null) {
                    input.readVarint64()
                } else {
                    input.readVarint64Into(out)
                }
            }

            WireType.FIXED32 -> {
                copyOrSkip(out, 4)
            }

            WireType.FIXED64 -> {
                copyOrSkip(out, 8)
            }

            WireType.LENGTH_DELIMITED -> {
                val length = checkedLength(readUnknownVarint(out).toInt())
                copyOrSkip(out, length)
            }

            WireType.START_GROUP -> {
                readOrSkipUnknownGroup(tag, out)
            }

            WireType.END_GROUP -> {
                throw ProtobufDecodingException("Mismatched END_GROUP tag: ${tag.fieldNr}")
            }
        }
    }

    private fun readUnknownVarint(out: Buffer?): Long {
        if (out == null) {
            return input.readVarint64()
        }
        return Varint.decode { input.readByte().also { out.writeByte(it) } }
    }

    private fun copyOrSkip(out: Buffer?, count: Int) {
        if (out == null) {
            input.skip(count)
        } else {
            input.readBytesInto(out, count)
        }
    }

    private fun writeUnknownTag(tag: WireTag, out: Buffer?) {
        if (out != null) {
            // readTag accepts only minimal tag encodings, so these are the original tag bytes.
            Varint.encode(UInt32(tag.raw)) { out.writeByte(it) }
        }
    }

    private fun readOrSkipUnknownGroup(tag: WireTag, out: Buffer?) {
        enterNested()
        while (true) {
            val t = readTag()
            if (t.isEnd) {
                throw ProtobufDecodingException.truncatedMessage()
            }
            if (t.wireType == WireType.END_GROUP) {
                if (t.fieldNr != tag.fieldNr) {
                    throw ProtobufDecodingException("Mismatched END_GROUP: got ${t.fieldNr}, want ${tag.fieldNr}")
                }
                writeUnknownTag(t, out)
                depth--
                return
            }
            readOrSkipUnknownField(t, out)
        }
    }
}
