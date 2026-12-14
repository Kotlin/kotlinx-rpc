@file:OptIn(InternalProtobufApi::class)
@file:Suppress("unused")

package com.google.protobuf.kotlinx

import kotlinx.protobuf.ProtoCodec
import kotlinx.protobuf.internal.InternalProtobufApi

/**
 * Returns the codec that encodes and decodes `Timestamp` messages.
 */
public val Timestamp.Companion.codec: ProtoCodec<Timestamp> get() = TimestampInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    seconds = ...
 * }
 * ```
 */
public fun Timestamp.copy(body: Timestamp.Builder.() -> Unit = {}): Timestamp {
    return this.asInternal().copyInternal(body)
}
