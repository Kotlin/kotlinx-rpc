@file:OptIn(InternalProtobufApi::class)
@file:Suppress("unused")

package com.google.protobuf.kotlinx

import kotlinx.protobuf.ProtoCodec
import kotlinx.protobuf.internal.InternalProtobufApi

/**
 * Returns the codec that encodes and decodes `Duration` messages.
 */
public val Duration.Companion.codec: ProtoCodec<Duration> get() = DurationInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    seconds = ...
 * }
 * ```
 */
public fun Duration.copy(body: Duration.Builder.() -> Unit = {}): Duration {
    return this.asInternal().copyInternal(body)
}
