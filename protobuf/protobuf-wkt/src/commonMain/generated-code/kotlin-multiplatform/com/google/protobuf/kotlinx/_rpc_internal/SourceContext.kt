@file:OptIn(InternalProtobufApi::class, InternalForSubclassingProtobufApi::class)
@file:Suppress("PropertyName", "CanBeVal", "ConstPropertyName", "LocalVariableName", "DuplicatedCode")

package com.google.protobuf.kotlinx

import kotlin.reflect.cast
import kotlinx.io.Buffer
import kotlinx.protobuf.ProtoConfig
import kotlinx.protobuf.ProtobufDecodingException
import kotlinx.protobuf.internal.InternalForSubclassingProtobufApi
import kotlinx.protobuf.internal.InternalMessage
import kotlinx.protobuf.internal.InternalProtobufApi
import kotlinx.protobuf.internal.MsgFieldDelegate
import kotlinx.protobuf.internal.ProtoDescriptor
import kotlinx.protobuf.internal.ProtoMessageCodec
import kotlinx.protobuf.internal.WireDecoder
import kotlinx.protobuf.internal.WireEncoder
import kotlinx.protobuf.internal.WireSize
import kotlinx.protobuf.internal.WireTag
import kotlinx.protobuf.internal.WireType

@InternalProtobufApi
public class SourceContextInternal: SourceContext.Builder, InternalMessage(fieldsWithPresence = 0) {
    public override val _size: Int by lazy { computeSize() }

    public override val _unknownFields: Buffer = Buffer()

    internal val __fileNameDelegate: MsgFieldDelegate<String> = MsgFieldDelegate { "" }
    public override var fileName: String by __fileNameDelegate

    public override fun hashCode(): Int {
        var result = this.fileName.hashCode()
        return result
    }

    public override fun equals(other: kotlin.Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as SourceContextInternal
        return this.fileName == other.fileName
    }

    public override fun toString(): String {
        return asString()
    }

    public fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val nextIndentString = " ".repeat(indent + 4)
        val builder = StringBuilder()
        builder.appendLine("SourceContext(")
        builder.appendLine("${nextIndentString}fileName=${this.fileName},")
        builder.append("${indentString})")
        return builder.toString()
    }

    public override fun copyInternal(): SourceContextInternal {
        return copyInternal { }
    }

    public fun copyInternal(body: SourceContextInternal.() -> Unit): SourceContextInternal {
        val copy = SourceContextInternal()
        copy.fileName = this.fileName
        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalProtobufApi
    public object CODEC: ProtoMessageCodec<SourceContext, SourceContextInternal>() {
        public override fun asInternal(value: SourceContext): SourceContextInternal {
            return value.asInternal()
        }

        public override fun newInternal(): SourceContextInternal {
            return SourceContextInternal()
        }

        public override fun encodeWith(
            message: SourceContextInternal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        public override fun decodeWith(
            message: SourceContextInternal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            SourceContextInternal.decodeWith(message, decoder, config)
        }
    }

    @InternalProtobufApi
    public object DESCRIPTOR: ProtoDescriptor<SourceContext> {
        public override val fullName: String = "google.protobuf.SourceContext"

        public override val codec: ProtoMessageCodec<SourceContext, *> get() = CODEC
    }

    @InternalProtobufApi
    public companion object {
        public val DEFAULT: SourceContext by lazy { SourceContextInternal() }
    }
}

private object SourceContextInternalTags {
    const val FILE_NAME: Int = (1 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
}

@InternalProtobufApi
public fun SourceContextInternal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (this.fileName.isNotEmpty()) {
        encoder.writeString(fieldNr = 1, value = this.fileName)
    }

    _extensions.forEach { (key, value) ->
        value.descriptor.let { descriptor ->
            descriptor.encode(encoder, key, descriptor.valueType.cast(value.value), config)
        }
    }

    encoder.writeRawBytes(_unknownFields)
}

@InternalProtobufApi
public fun SourceContextInternal.Companion.decodeWith(
    msg: SourceContextInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            SourceContextInternalTags.FILE_NAME -> {
                msg.fileName = decoder.readString()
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

private fun SourceContextInternal.computeSize(): Int {
    var __result = 0
    if (this.fileName.isNotEmpty()) {
        __result += WireSize.string(this.fileName).let { WireSize.tag(1, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalProtobufApi
public fun SourceContext.asInternal(): SourceContextInternal {
    return this as? SourceContextInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}
