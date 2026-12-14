@file:OptIn(InternalProtobufApi::class)
@file:Suppress("unused")

package com.google.protobuf.kotlinx

import kotlinx.protobuf.ProtoCodec
import kotlinx.protobuf.internal.InternalProtobufApi

/**
 * Returns the codec that encodes and decodes `Empty` messages.
 */
public val Empty.Companion.codec: ProtoCodec<Empty> get() = EmptyInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy()
 * ```
 */
public fun Empty.copy(body: Empty.Builder.() -> Unit = {}): Empty {
    return this.asInternal().copyInternal(body)
}
