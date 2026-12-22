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
public class FieldMaskInternal: FieldMask.Builder, InternalMessage(fieldsWithPresence = 0) {
    @InternalRpcApi
    public override val _size: Int by lazy { computeSize() }

    @InternalRpcApi
    public override val _unknownFields: Buffer = Buffer()

    internal val __pathsDelegate: MsgFieldDelegate<List<String>> = MsgFieldDelegate { emptyList() }
    public override var paths: List<String> by __pathsDelegate

    public override fun hashCode(): Int {
        var result = this.paths.hashCode()
        return result
    }

    public override fun equals(other: kotlin.Any?): Boolean {
        if (this === other) return true
        if (other == null || this::class != other::class) return false
        other as FieldMaskInternal
        return this.paths == other.paths
    }

    public override fun toString(): String {
        return asString()
    }

    public fun asString(indent: Int = 0): String {
        val indentString = " ".repeat(indent)
        val nextIndentString = " ".repeat(indent + 4)
        val builder = StringBuilder()
        builder.appendLine("FieldMask(")
        builder.appendLine("${nextIndentString}paths=${this.paths},")
        builder.append("${indentString})")
        return builder.toString()
    }

    public override fun copyInternal(): FieldMaskInternal {
        return copyInternal { }
    }

    @InternalRpcApi
    public fun copyInternal(body: FieldMaskInternal.() -> Unit): FieldMaskInternal {
        val copy = FieldMaskInternal()
        copy.paths = this.paths.map { it }
        copy.apply(body)
        this._unknownFields.copyTo(copy._unknownFields)
        return copy
    }

    @InternalRpcApi
    public object CODEC: ProtoMessageCodec<FieldMask, FieldMaskInternal>() {
        public override fun asInternal(value: FieldMask): FieldMaskInternal {
            return value.asInternal()
        }

        public override fun newInternal(): FieldMaskInternal {
            return FieldMaskInternal()
        }

        public override fun encodeWith(
            message: FieldMaskInternal,
            encoder: WireEncoder,
            config: ProtoConfig?,
        ) {
            message.encodeWith(encoder, config)
        }

        public override fun decodeWith(
            message: FieldMaskInternal,
            decoder: WireDecoder,
            config: ProtoConfig?,
        ) {
            FieldMaskInternal.decodeWith(message, decoder, config)
        }
    }

    @InternalRpcApi
    public object MARSHALLER: ProtoGrpcMarshaller<FieldMask>(CODEC)

    @InternalRpcApi
    public object DESCRIPTOR: ProtoDescriptor<FieldMask> {
        public override val fullName: String = "google.protobuf.FieldMask"

        public override val codec: ProtoMessageCodec<FieldMask, *> get() = CODEC
    }

    @InternalRpcApi
    public companion object {
        public val DEFAULT: FieldMask by lazy { FieldMaskInternal() }
    }
}

private object FieldMaskInternalTags {
    const val PATHS: Int = (1 shl WireTag.TYPE_BITS) or WireType.LENGTH_DELIMITED
}

@InternalRpcApi
public fun FieldMaskInternal.encodeWith(encoder: WireEncoder, config: ProtoConfig?) {
    if (this.paths.isNotEmpty()) {
        this.paths.forEach {
            encoder.writeString(1, it)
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
public fun FieldMaskInternal.Companion.decodeWith(
    msg: FieldMaskInternal,
    decoder: WireDecoder,
    config: ProtoConfig?,
) {
    while (true) {
        val tag = decoder.readTag()
        if (tag.isEnd) {
            break
        }

        when (tag.raw) {
            FieldMaskInternalTags.PATHS -> {
                val target = msg.__pathsDelegate.getOrCreate(msg) { mutableListOf() } as MutableList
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

private fun FieldMaskInternal.computeSize(): Int {
    var __result = 0
    if (this.paths.isNotEmpty()) {
        __result += this.paths.sumOf { element -> WireSize.string(element).let { WireSize.tag(1, WireType.LENGTH_DELIMITED) + WireSize.int32(it) + it } }
    }

    __result += _unknownFields.size.toInt()
    return __result
}

@InternalRpcApi
public fun FieldMask.asInternal(): FieldMaskInternal {
    return this as? FieldMaskInternal ?: error("Message ${this::class.simpleName} is a non-internal message type.")
}
