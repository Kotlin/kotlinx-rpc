/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

@file:OptIn(kotlinx.io.UnsafeIoApi::class)

package kotlinx.protobuf.internal

import kotlinx.io.Buffer
import kotlinx.io.Segment
import kotlinx.io.unsafe.BufferIterationContext
import kotlinx.io.unsafe.UnsafeBufferOperations
import kotlinx.io.unsafe.withData
import kotlinx.protobuf.ProtobufDecodingException
import kotlinx.protobuf.ProtobufEncodingException

private const val CHUNK_SIZE: Int = 8192

internal const val UNKNOWN_SIZE: Int = -1

internal fun destinationFull(size: Int): ProtobufEncodingException =
    ProtobufEncodingException("The encoded protobuf message is larger than its destination of $size bytes.")

internal class ArrayInputSegments(
    private val array: ByteArray,
    private val start: Int,
    private val end: Int,
) : InputSegments {
    private var done = false

    override fun next(window: ByteWindow): Int {
        if (done || start == end) {
            done = true
            return -1
        }
        done = true
        window.attach(array, start)
        return end - start
    }
}

/**
 * The input over the segments of a kotlinx-io [Buffer].
 *
 * The class keeps [context] and the segment after `UnsafeBufferOperations.iterate` gave them. That is valid
 * because the decoder uses both only inside the `iterate` call (see `decodeWire`), and the buffer doesn't
 * change during the decode.
 */
internal class BufferInputSegments(
    private val context: BufferIterationContext,
    private var segment: Segment?,
) : InputSegments {
    override fun next(window: ByteWindow): Int {
        while (true) {
            val current = segment ?: return -1
            segment = context.next(current)
            var length = -1
            context.withData(current) { bytes, from, to ->
                if (to > from) {
                    window.attach(bytes, from)
                    length = to - from
                }
            }
            if (length > 0) {
                return length
            }
        }
    }
}

/**
 * The source can come from outside the runtime, so each read checks that `remaining` decreases by the byte count.
 */
internal class ChunkInputSegments(private val source: ProtoChunkSource) : InputSegments {
    private val scratch = ByteArray(minOf(checkedRemaining(), CHUNK_SIZE))

    override fun next(window: ByteWindow): Int {
        val remaining = checkedRemaining()
        val count = minOf(remaining, scratch.size)
        if (count == 0) {
            return -1
        }
        source.readTo(scratch, 0, count)
        val after = source.remaining
        if (after != remaining - count) {
            throw ProtobufDecodingException(
                "${source.chunkSourceName} reports $after remaining bytes " +
                    "after readTo read $count of $remaining bytes. " +
                    "Make readTo reduce remaining by the number of bytes that it reads."
            )
        }
        window.attach(scratch, 0)
        return count
    }

    private fun checkedRemaining(): Int {
        val remaining = source.remaining
        if (remaining < 0) {
            throw ProtobufDecodingException(
                "${source.chunkSourceName} reports $remaining remaining bytes. Make remaining return 0 or more."
            )
        }
        return remaining
    }
}

internal class ArrayOutputSegments(
    private val array: ByteArray,
    private val start: Int,
    private val end: Int,
) : OutputSegments {
    private var committed = 0

    override fun next(window: ByteWindow): Int {
        if (committed == end - start) {
            throw destinationFull(end - start)
        }
        window.attach(array, start + committed)
        return end - start - committed
    }

    override fun commit(count: Int) {
        committed += count
    }
}

/**
 * The output that appends to a kotlinx-io [Buffer].
 *
 * [size] is the exact number of bytes the message has, or [UNKNOWN_SIZE] when the caller doesn't know it yet.
 * Each `next` makes a new array, so after a `commit` the codec never writes to the array again.
 */
internal class BufferOutputSegments(
    private val buffer: Buffer,
    private val size: Int,
) : OutputSegments {
    private var array: ByteArray = ByteArray(0)
    private var remaining: Int = size

    override fun next(window: ByteWindow): Int {
        val arraySize = if (size == UNKNOWN_SIZE) {
            minOf(maxOf(array.size * 2, 256), CHUNK_SIZE)
        } else {
            if (remaining == 0) {
                throw destinationFull(size)
            }
            minOf(remaining, CHUNK_SIZE)
        }
        array = ByteArray(arraySize)
        window.attach(array, 0)
        return arraySize
    }

    override fun commit(count: Int) {
        if (count > 0) {
            UnsafeBufferOperations.moveToTail(buffer, array, 0, count)
            remaining -= count
        }
    }
}

/**
 * The sink can come from outside the runtime, so each write checks that `remaining` decreases by the byte count.
 */
internal class ChunkOutputSegments(private val sink: ProtoChunkSink) : OutputSegments {
    private val size = checkedRemaining()
    private val scratch = ByteArray(minOf(size, CHUNK_SIZE))

    override fun next(window: ByteWindow): Int {
        val remaining = checkedRemaining()
        if (remaining == 0) {
            throw destinationFull(size)
        }
        window.attach(scratch, 0)
        return minOf(scratch.size, remaining)
    }

    override fun commit(count: Int) {
        if (count > 0) {
            val remaining = checkedRemaining()
            sink.write(scratch, 0, count)
            val after = sink.remaining
            if (after != remaining - count) {
                throw ProtobufEncodingException(
                    "${sink.chunkSinkName} reports $after remaining bytes " +
                        "after write took $count of $remaining bytes. " +
                        "Make write reduce remaining by the number of bytes that it writes."
                )
            }
        }
    }

    private fun checkedRemaining(): Int {
        val remaining = sink.remaining
        if (remaining < 0) {
            throw ProtobufEncodingException(
                "${sink.chunkSinkName} reports $remaining remaining bytes. Make remaining return 0 or more."
            )
        }
        return remaining
    }
}
