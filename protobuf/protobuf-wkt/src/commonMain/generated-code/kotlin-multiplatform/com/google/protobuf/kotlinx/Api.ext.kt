@file:OptIn(InternalProtobufApi::class)
@file:Suppress("unused")

package com.google.protobuf.kotlinx

import kotlinx.protobuf.ProtoCodec
import kotlinx.protobuf.internal.InternalForSubclassingProtobufApi
import kotlinx.protobuf.internal.InternalProtobufApi

/**
 * Returns the codec that encodes and decodes `Api` messages.
 */
public val Api.Companion.codec: ProtoCodec<Api> get() = ApiInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    name = ...
 * }
 * ```
 */
public fun Api.copy(body: Api.Builder.() -> Unit = {}): Api {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [Api] instance.
 */
public val Api.presence: ApiPresence get() = this.asInternal()._presence

/**
 * Returns the value of the `sourceContext` field if present, otherwise null.
 */
public val Api.sourceContextOrNull: SourceContext? get() = if (this.presence.hasSourceContext) this.sourceContext else null

/**
 * Returns the codec that encodes and decodes `Method` messages.
 */
public val Method.Companion.codec: ProtoCodec<Method> get() = MethodInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    name = ...
 * }
 * ```
 */
public fun Method.copy(body: Method.Builder.() -> Unit = {}): Method {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the codec that encodes and decodes `Mixin` messages.
 */
public val Mixin.Companion.codec: ProtoCodec<Mixin> get() = MixinInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    name = ...
 * }
 * ```
 */
public fun Mixin.copy(body: Mixin.Builder.() -> Unit = {}): Mixin {
    return this.asInternal().copyInternal(body)
}

/**
 * Interface providing field-presence information for [Api] messages.
 * Retrieve it via the [Api.presence] extension property.
 */
@SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
public interface ApiPresence {
    public val hasSourceContext: Boolean
}
