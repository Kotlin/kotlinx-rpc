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
public class DurationInternal: Duration.Builder, InternalMessage(fieldsWithPresence = 0) {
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
        other as DurationInternal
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
        builder.appendLine("Duration(")
        builder.appendLine("${nextIndentString}seconds=${this.seconds},")
        builder.appendLine("${nextIndentString}nanos=${this.nanos},")
        builder.append("${indentString})")
        return builder.toString()
    }

    public override fun copyInternal(): DurationInternal {
        return copyInternal { }
    }

    @InternalRpcApi
    public fun copyInternal(body: DurationInternal.() -> Unit): DurationInternal {
        val copy = DurationInternal()
        copy.seconds = this.seconds
        copy.nanos = this.nanos
        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    public object CODEC: ProtoMessageCodec<Duration, DurationInternal>() {
        public override fun asInternal(value: Duration): DurationInternal {
            return value.asInternal()
        }

        public override fun newInternal(): DurationInternal {
            return DurationInternal()
        }

        public override fun encodeWith(
            message: DurationInternal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        public override fun decodeWith(
            message: DurationInternal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            DurationInternal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    public object MARSHALLER: ProtoGrpcMarshaller<Duration>(CODEC)

    @InternalRpcApi
    public object DESCRIPTOR: ProtoDescriptor<Duration> {
        public override val fullName: String = "google.protobuf.Duration"

        public override val codec: ProtoMessageCodec<Duration, *> get() = CODEC
    }

    @InternalRpcApi
    public companion object {
        public val DEFAULT: Duration by lazy { DurationInternal() }
    }
}

private object DurationInternalTags {
    const val SECONDS: Int = (1 shl WireTag.TYPE_BITS) or WireType.VARINT
    const val NANOS: Int = (2 shl WireTag.TYPE_BITS) or WireType.VARINT
}

@InternalRpcApi
public fun DurationInternal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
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
public fun DurationInternal.Companion.decodeWith(
    msg: DurationInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            DurationInternalTags.SECONDS -> {
                msg.seconds = decoder.readInt64()
            }
            DurationInternalTags.NANOS -> {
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

private fun DurationInternal.computeSize(): Int {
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
public fun Duration.asInternal(): DurationInternal {
    return this as? DurationInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}
