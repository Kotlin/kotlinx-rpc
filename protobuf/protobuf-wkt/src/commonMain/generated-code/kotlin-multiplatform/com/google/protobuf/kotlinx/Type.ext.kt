@file:OptIn(InternalProtobufApi::class)
@file:Suppress("unused")

package com.google.protobuf.kotlinx

import kotlinx.protobuf.ProtoCodec
import kotlinx.protobuf.internal.InternalForSubclassingProtobufApi
import kotlinx.protobuf.internal.InternalProtobufApi

/**
 * Returns the codec that encodes and decodes `Type` messages.
 */
public val Type.Companion.codec: ProtoCodec<Type> get() = TypeInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    name = ...
 * }
 * ```
 */
public fun Type.copy(body: Type.Builder.() -> Unit = {}): Type {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [Type] instance.
 */
public val Type.presence: TypePresence get() = this.asInternal()._presence

/**
 * Returns the value of the `sourceContext` field if present, otherwise null.
 */
public val Type.sourceContextOrNull: SourceContext? get() = if (this.presence.hasSourceContext) this.sourceContext else null

/**
 * Returns the codec that encodes and decodes `Field` messages.
 */
public val Field.Companion.codec: ProtoCodec<Field> get() = FieldInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    kind = ...
 * }
 * ```
 */
public fun Field.copy(body: Field.Builder.() -> Unit = {}): Field {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the codec that encodes and decodes `Enum` messages.
 */
public val Enum.Companion.codec: ProtoCodec<Enum> get() = EnumInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    name = ...
 * }
 * ```
 */
public fun Enum.copy(body: Enum.Builder.() -> Unit = {}): Enum {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [Enum] instance.
 */
public val Enum.presence: EnumPresence get() = this.asInternal()._presence

/**
 * Returns the value of the `sourceContext` field if present, otherwise null.
 */
public val Enum.sourceContextOrNull: SourceContext? get() = if (this.presence.hasSourceContext) this.sourceContext else null

/**
 * Returns the codec that encodes and decodes `EnumValue` messages.
 */
public val EnumValue.Companion.codec: ProtoCodec<EnumValue> get() = EnumValueInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    name = ...
 * }
 * ```
 */
public fun EnumValue.copy(body: EnumValue.Builder.() -> Unit = {}): EnumValue {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the codec that encodes and decodes `Option` messages.
 */
public val Option.Companion.codec: ProtoCodec<Option> get() = OptionInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    name = ...
 * }
 * ```
 */
public fun Option.copy(body: Option.Builder.() -> Unit = {}): Option {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [Option] instance.
 */
public val Option.presence: OptionPresence get() = this.asInternal()._presence

/**
 * Returns the value of the `value` field if present, otherwise null.
 */
public val Option.valueOrNull: Any? get() = if (this.presence.hasValue) this.value else null

/**
 * Interface providing field-presence information for [Type] messages.
 * Retrieve it via the [Type.presence] extension property.
 */
@SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
public interface TypePresence {
    public val hasSourceContext: Boolean
}

/**
 * Interface providing field-presence information for [Enum] messages.
 * Retrieve it via the [Enum.presence] extension property.
 */
@SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
public interface EnumPresence {
    public val hasSourceContext: Boolean
}

/**
 * Interface providing field-presence information for [Option] messages.
 * Retrieve it via the [Option.presence] extension property.
 */
@SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
public interface OptionPresence {
    public val hasValue: Boolean
}
