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
public class AnyInternal: Any.Builder, InternalMessage(fieldsWithPresence = 0) {
    @InternalRpcApi
    public override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    public override val _unknownFields: Buffer = Buffer()

    internal val __typeUrlDelegate: MsgFieldDelegate<String> = MsgFieldDelegate { "" }
    public override var typeUrl: String by __typeUrlDelegate
    internal val __valueDelegate: MsgFieldDelegate<ByteString> = MsgFieldDelegate { ByteString() }
    public override var value: ByteString by __valueDelegate

    public override fun hashCode(): Int {
        var result = this.typeUrl.hashCode()
        result = 31 * result + this.value.hashCode()
        return result
    }

    public override fun equals(other: kotlin.Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as AnyInternal
        if (this.typeUrl != other.typeUrl) return false
        return this.value == other.value
    }

    public override fun toString(): String {
        return asString()
    }

    public fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val nextIndentString = " ".repeat(indent + 4)
        val builder = StringBuilder()
        builder.appendLine("Any(")
        builder.appendLine("${nextIndentString}typeUrl=${this.typeUrl},")
        builder.appendLine("${nextIndentString}value=${this.value.protoToString()},")
        builder.append("${indentString})")
        return builder.toString()
    }

    public override fun copyInternal(): AnyInternal {
        return copyInternal { }
    }

    @InternalRpcApi
    public fun copyInternal(body: AnyInternal.() -> Unit): AnyInternal {
        val copy = AnyInternal()
        copy.typeUrl = this.typeUrl
        copy.value = this.value
        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    public object CODEC: ProtoMessageCodec<Any, AnyInternal>() {
        public override fun asInternal(value: Any): AnyInternal {
            return value.asInternal()
        }

        public override fun newInternal(): AnyInternal {
            return AnyInternal()
        }

        public override fun encodeWith(
            message: AnyInternal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        public override fun decodeWith(
            message: AnyInternal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            AnyInternal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    public object MARSHALLER: ProtoGrpcMarshaller<Any>(CODEC)

    @InternalRpcApi
    public object DESCRIPTOR: ProtoDescriptor<Any> {
        public override val fullName: String = "google.protobuf.Any"

        public override val codec: ProtoMessageCodec<Any, *> get() = CODEC
    }

    @InternalRpcApi
    public companion object {
        public val DEFAULT: Any by lazy { AnyInternal() }
    }
}

private object AnyInternalTags {
    const val TYPE_URL: Int = (1 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
    const val VALUE: Int = (2 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
}

@InternalRpcApi
public fun AnyInternal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (this.typeUrl.isNotEmpty()) {
        encoder.writeString(fieldNr = 1, value = this.typeUrl)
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
public fun AnyInternal.Companion.decodeWith(
    msg: AnyInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            AnyInternalTags.TYPE_URL -> {
                msg.typeUrl = decoder.readString()
            }
            AnyInternalTags.VALUE -> {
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

private fun AnyInternal.computeSize(): Int {
    var __result = 0
    if (this.typeUrl.isNotEmpty()) {
        __result += WireSize.string(this.typeUrl).let { WireSize.tag(1, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    if (this.value.isNotEmpty()) {
        __result += WireSize.bytes(this.value).let { WireSize.tag(2, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
public fun Any.asInternal(): AnyInternal {
    return this as? AnyInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}
