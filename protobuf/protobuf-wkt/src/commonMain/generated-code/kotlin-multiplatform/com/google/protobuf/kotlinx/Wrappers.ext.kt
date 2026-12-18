@file:OptIn(InternalProtobufApi::class)
@file:Suppress("unused")

package com.google.protobuf.kotlinx

import kotlinx.protobuf.ProtoCodec
import kotlinx.protobuf.internal.InternalProtobufApi

/**
 * Returns the codec that encodes and decodes `DoubleValue` messages.
 */
public val DoubleValue.Companion.codec: ProtoCodec<DoubleValue> get() = DoubleValueInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    value = ...
 * }
 * ```
 */
public fun DoubleValue.copy(body: DoubleValue.Builder.() -> Unit = {}): DoubleValue {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the codec that encodes and decodes `FloatValue` messages.
 */
public val FloatValue.Companion.codec: ProtoCodec<FloatValue> get() = FloatValueInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    value = ...
 * }
 * ```
 */
public fun FloatValue.copy(body: FloatValue.Builder.() -> Unit = {}): FloatValue {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the codec that encodes and decodes `Int64Value` messages.
 */
public val Int64Value.Companion.codec: ProtoCodec<Int64Value> get() = Int64ValueInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    value = ...
 * }
 * ```
 */
public fun Int64Value.copy(body: Int64Value.Builder.() -> Unit = {}): Int64Value {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the codec that encodes and decodes `UInt64Value` messages.
 */
public val UInt64Value.Companion.codec: ProtoCodec<UInt64Value> get() = UInt64ValueInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    value = ...
 * }
 * ```
 */
public fun UInt64Value.copy(body: UInt64Value.Builder.() -> Unit = {}): UInt64Value {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the codec that encodes and decodes `Int32Value` messages.
 */
public val Int32Value.Companion.codec: ProtoCodec<Int32Value> get() = Int32ValueInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    value = ...
 * }
 * ```
 */
public fun Int32Value.copy(body: Int32Value.Builder.() -> Unit = {}): Int32Value {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the codec that encodes and decodes `UInt32Value` messages.
 */
public val UInt32Value.Companion.codec: ProtoCodec<UInt32Value> get() = UInt32ValueInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    value = ...
 * }
 * ```
 */
public fun UInt32Value.copy(body: UInt32Value.Builder.() -> Unit = {}): UInt32Value {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the codec that encodes and decodes `BoolValue` messages.
 */
public val BoolValue.Companion.codec: ProtoCodec<BoolValue> get() = BoolValueInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    value = ...
 * }
 * ```
 */
public fun BoolValue.copy(body: BoolValue.Builder.() -> Unit = {}): BoolValue {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the codec that encodes and decodes `StringValue` messages.
 */
public val StringValue.Companion.codec: ProtoCodec<StringValue> get() = StringValueInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    value = ...
 * }
 * ```
 */
public fun StringValue.copy(body: StringValue.Builder.() -> Unit = {}): StringValue {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the codec that encodes and decodes `BytesValue` messages.
 */
public val BytesValue.Companion.codec: ProtoCodec<BytesValue> get() = BytesValueInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    value = ...
 * }
 * ```
 */
public fun BytesValue.copy(body: BytesValue.Builder.() -> Unit = {}): BytesValue {
    return this.asInternal().copyInternal(body)
}
