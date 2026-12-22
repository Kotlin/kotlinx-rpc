@file:OptIn(InternalProtobufApi::class)
@file:Suppress("unused")

package com.google.protobuf.kotlinx

import kotlinx.protobuf.ProtoCodec
import kotlinx.protobuf.internal.InternalProtobufApi

/**
 * Returns the codec that encodes and decodes `FieldMask` messages.
 */
public val FieldMask.Companion.codec: ProtoCodec<FieldMask> get() = FieldMaskInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    paths = ...
 * }
 * ```
 */
public fun FieldMask.copy(body: FieldMask.Builder.() -> Unit = {}): FieldMask {
    return this.asInternal().copyInternal(body)
}
