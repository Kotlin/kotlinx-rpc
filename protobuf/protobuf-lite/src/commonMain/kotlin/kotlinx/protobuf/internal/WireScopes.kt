/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

@file:OptIn(UnsafeIoApi::class)

package kotlinx.protobuf.internal

import kotlinx.io.Buffer
import kotlinx.io.UnsafeIoApi
import kotlinx.io.unsafe.UnsafeBufferOperations
import kotlinx.protobuf.ProtoConfig
import kotlinx.protobuf.ProtobufDecodingException
import kotlinx.protobuf.ProtobufEncodingException

internal fun <R> encodeWire(buffer: Buffer, block: (WireEncoder) -> R): R {
    val output = WireOutput(BufferOutputSegments(buffer, UNKNOWN_SIZE))
    try {
        val result = block(WireEncoder(output))
        output.flush()
        return result
    } finally {
        output.close()
    }
}

internal fun <R> decodeWire(
    buffer: Buffer,
    recursionLimit: Int = ProtoConfig.DEFAULT_RECURSION_LIMIT,
    block: (WireDecoder) -> R,
): R {
    if (buffer.size > Int.MAX_VALUE) {
        throw ProtobufDecodingException(
            "A protobuf message can have at most ${Int.MAX_VALUE} bytes, but the buffer has ${buffer.size}."
        )
    }
    val size = buffer.size.toInt()
    try {
        val result: R
        UnsafeBufferOperations.iterate(buffer) { context, head ->
            result = decodeSegments(BufferInputSegments(context, head), size, recursionLimit, block)
        }
        return result
    } finally {
        buffer.skip(size.toLong())
    }
}

internal fun <R> decodeSegments(
    segments: InputSegments,
    size: Int,
    recursionLimit: Int,
    block: (WireDecoder) -> R,
): R {
    val input = WireInput(segments, size)
    try {
        return block(WireDecoder(input, recursionLimit))
    } finally {
        input.close()
    }
}

internal fun encodeSegments(segments: OutputSegments, size: Int, block: (WireEncoder) -> Unit) {
    val output = WireOutput(segments)
    try {
        block(WireEncoder(output))
        output.flush()
        if (output.written != size) {
            throw ProtobufEncodingException(
                "The protobuf message encoded ${output.written} bytes, but its size is $size."
            )
        }
    } finally {
        output.close()
    }
}
