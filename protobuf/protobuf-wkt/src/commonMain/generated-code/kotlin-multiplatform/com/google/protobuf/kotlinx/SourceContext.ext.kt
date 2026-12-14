@file:OptIn(InternalProtobufApi::class)
@file:Suppress("unused")

package com.google.protobuf.kotlinx

import kotlinx.protobuf.ProtoCodec
import kotlinx.protobuf.internal.InternalProtobufApi

/**
 * Returns the codec that encodes and decodes `SourceContext` messages.
 */
public val SourceContext.Companion.codec: ProtoCodec<SourceContext> get() = SourceContextInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    fileName = ...
 * }
 * ```
 */
public fun SourceContext.copy(body: SourceContext.Builder.() -> Unit = {}): SourceContext {
    return this.asInternal().copyInternal(body)
}
