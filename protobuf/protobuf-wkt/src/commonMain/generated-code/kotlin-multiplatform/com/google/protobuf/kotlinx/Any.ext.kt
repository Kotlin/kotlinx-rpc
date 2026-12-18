@file:OptIn(InternalRpcApi::class)
@file:Suppress("unused")

package com.google.protobuf.kotlinx

import kotlinx.protobuf.ProtoCodec
import kotlinx.rpc.internal.utils.InternalRpcApi

/**
 * Returns the codec that encodes and decodes `Any` messages.
 */
public val Any.Companion.codec: ProtoCodec<Any> get() = AnyInternal.CODEC

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    typeUrl = ...
 * }
 * ```
 */
public fun Any.copy(body: Any.Builder.() -> Unit = {}): Any {
    return this.asInternal().copyInternal(body)
}
