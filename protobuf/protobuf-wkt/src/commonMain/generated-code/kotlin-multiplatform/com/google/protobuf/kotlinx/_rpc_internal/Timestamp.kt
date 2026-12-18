@file:OptIn(ExperimentalRpcApi::class, InternalRpcApi::class)
@file:Suppress("PropertyName", "CanBeVal", "ConstPropertyName", "LocalVariableName", "DuplicatedCode")

package com.google.protobuf.kotlinx

import kotlin.reflect.cast
import kotlinx.io.Buffer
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
import kotlinx.rpc.internal.utils.ExperimentalRpcApi
import kotlinx.rpc.internal.utils.InternalRpcApi

@InternalRpcApi
public class TimestampInternal: Timestamp.Builder, InternalMessage(fieldsWithPresence = 0) {
    @InternalRpcApi
    public override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    public override val _unknownFields: Buffer = Buffer()

    internal val __secondsDelegate: MsgFieldDelegate<Long> = MsgFieldDelegate { 0L }
    public override var seconds: Long by __secondsDelegate
    internal val __nanosDelegate: MsgFieldDelegate<Int> = MsgFieldDelegate { 0 }
    public override var nanos: Int by __nanosDelegate

    public override fun hashCode(): Int {
        var result = this.seconds.hashCode()
        result = 31 * result + this.nanos.hashCode()
        return result
    }

    public override fun equals(other: kotlin.Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as TimestampInternal
        if (this.seconds != other.seconds) return false
        return this.nanos == other.nanos
    }

    public override fun toString(): String {
        return asString()
    }

    public fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val nextIndentString = " ".repeat(indent + 4)
        val builder = StringBuilder()
        builder.appendLine("Timestamp(")
        builder.appendLine("${nextIndentString}seconds=${this.seconds},")
        builder.appendLine("${nextIndentString}nanos=${this.nanos},")
        builder.append("${indentString})")
        return builder.toString()
    }

    public override fun copyInternal(): TimestampInternal {
        return copyInternal { }
    }

    @InternalRpcApi
    public fun copyInternal(body: TimestampInternal.() -> Unit): TimestampInternal {
        val copy = TimestampInternal()
        copy.seconds = this.seconds
        copy.nanos = this.nanos
        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    public object CODEC: ProtoMessageCodec<Timestamp, TimestampInternal>() {
        public override fun asInternal(value: Timestamp): TimestampInternal {
            return value.asInternal()
        }

        public override fun newInternal(): TimestampInternal {
            return TimestampInternal()
        }

        public override fun encodeWith(
            message: TimestampInternal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        public override fun decodeWith(
            message: TimestampInternal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            TimestampInternal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    public object MARSHALLER: ProtoGrpcMarshaller<Timestamp>(CODEC)

    @InternalRpcApi
    public object DESCRIPTOR: ProtoDescriptor<Timestamp> {
        public override val fullName: String = "google.protobuf.Timestamp"

        public override val codec: ProtoMessageCodec<Timestamp, *> get() = CODEC
    }

    @InternalRpcApi
    public companion object {
        public val DEFAULT: Timestamp by lazy { TimestampInternal() }
    }
}

private object TimestampInternalTags {
    const val SECONDS: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val NANOS: Int = (2 shl WireTag.TYPE_BITS) or WireType.VARINT
}

@InternalRpcApi
public fun TimestampInternal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (this.seconds != 0L) {
        encoder.writeInt64(fieldNr = 1, value = this.seconds)
    }

    if (this.nanos != 0) {
        encoder.writeInt32(fieldNr = 2, value = this.nanos)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalRpcApi
public fun TimestampInternal.Companion.decodeWith(
    msg: TimestampInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            TimestampInternalTags.SECONDS -> {
                msg.seconds = decoder.readInt64()
            }
            TimestampInternalTags.NANOS -> {
                msg.nanos = decoder.readInt32()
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

private fun TimestampInternal.computeSize(): Int {
    var __result = 0
    if (this.seconds != 0L) {
        __result += WireSize.tag(1, WireType.VARINT) + WireSize.int64(this.seconds)
    }

    if (this.nanos != 0) {
        __result += WireSize.tag(2, WireType.VARINT) + WireSize.int32(this.nanos)
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
public fun Timestamp.asInternal(): TimestampInternal {
    return this as? TimestampInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}
