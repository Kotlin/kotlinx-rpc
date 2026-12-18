/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.protobuf.internal

import kotlinx.io.Buffer
import kotlinx.io.Sink
import kotlinx.io.Source
import kotlinx.protobuf.ProtoCodec
import kotlinx.protobuf.ProtoConfig
import kotlinx.protobuf.ProtobufDecodingException
import kotlinx.protobuf.ProtobufEncodingException
import kotlinx.rpc.internal.utils.InternalRpcApi

@InternalRpcApi
public abstract class ProtoMessageCodec<T : Any, I : InternalMessage> : ProtoCodec<T> {
    protected abstract fun asInternal(value: T): I

    protected abstract fun newInternal(): I

    protected abstract fun encodeWith(message: I, encoder: WireEncoder, config: ProtoConfig?)

    protected abstract fun decodeWith(message: I, decoder: WireDecoder, config: ProtoConfig?)

    public final override fun encodedSize(value: T): Int = asInternal(value)._size

    public final override fun encodeToByteArray(value: T, config: ProtoConfig?): ByteArray {
        val size = encodedSize(value)
        val array = ByteArray(size)
        encodeToSegments(value, ArrayOutputSegments(array, 0, size), size, config)
        return array
    }

    public final override fun encodeToSink(value: T, sink: Sink, config: ProtoConfig?) {
        if (sink is Buffer) {
            encodeToBuffer(value, sink, config)
        } else {
            val buffer = Buffer()
            encodeToBuffer(value, buffer, config)
            sink.write(buffer, buffer.size)
        }
    }

    public final override fun decodeFromByteArray(bytes: ByteArray, config: ProtoConfig?): T =
        decodeFromSegments(ArrayInputSegments(bytes, 0, bytes.size), bytes.size, config)

    public final override fun decodeFromSource(source: Source, config: ProtoConfig?): T {
        val buffer = source as? Buffer ?: Buffer().also { source.transferTo(it) }
        return decodeFromBuffer(buffer, config)
    }

    public fun encodeToArray(value: T, array: ByteArray, startIndex: Int, endIndex: Int, config: ProtoConfig?): Unit {
        if (startIndex !in 0..endIndex || endIndex > array.size) {
            throw ProtobufEncodingException(
                "Invalid range [$startIndex, $endIndex) for an array of ${array.size} bytes."
            )
        }
        val size = endIndex - startIndex
        val messageSize = encodedSize(value)
        if (size != messageSize) {
            throw ProtobufEncodingException(
                "The array range has $size bytes, but the protobuf message size is $messageSize."
            )
        }
        encodeToSegments(value, ArrayOutputSegments(array, startIndex, endIndex), size, config)
    }

    public fun encodeToBuffer(value: T, buffer: Buffer, config: ProtoConfig?) {
        val size = encodedSize(value)
        encodeToSegments(value, BufferOutputSegments(buffer, size), size, config)
    }

    public fun encodeToChunks(value: T, sink: ProtoChunkSink, config: ProtoConfig?) {
        val segments = ChunkOutputSegments(sink)
        encodeToSegments(value, segments, sink.remaining, config)
    }

    public fun decodeFromArray(array: ByteArray, startIndex: Int, endIndex: Int, config: ProtoConfig?): T {
        if (startIndex !in 0..endIndex || endIndex > array.size) {
            throw ProtobufDecodingException(
                "Invalid range [$startIndex, $endIndex) for an array of ${array.size} bytes."
            )
        }
        return decodeFromSegments(ArrayInputSegments(array, startIndex, endIndex), endIndex - startIndex, config)
    }

    public fun decodeFromBuffer(buffer: Buffer, config: ProtoConfig?): T {
        val message = newInternal()
        decodeWire(buffer, config?.recursionLimit ?: ProtoConfig.DEFAULT_RECURSION_LIMIT) { decoder ->
            decodeWith(message, decoder, config)
        }
        return decodedValue(message)
    }

    public fun decodeFromChunks(source: ProtoChunkSource, config: ProtoConfig?): T {
        val segments = ChunkInputSegments(source)
        return decodeFromSegments(segments, source.remaining, config)
    }

    public fun newDecodeTarget(): InternalMessage = newInternal()

    @Suppress("UNCHECKED_CAST")
    public fun decodedValue(target: InternalMessage): T = target as T

    internal fun encodeToSegments(value: T, segments: OutputSegments, size: Int, config: ProtoConfig?) {
        val message = asInternal(value)
        encodeSegments(segments, size) { encoder -> encodeWith(message, encoder, config) }
    }

    internal fun decodeIntoSegments(target: InternalMessage, segments: InputSegments, size: Int, config: ProtoConfig?) {
        @Suppress("UNCHECKED_CAST")
        val message = target as I
        decodeSegments(segments, size, config?.recursionLimit ?: ProtoConfig.DEFAULT_RECURSION_LIMIT) { decoder ->
            decodeWith(message, decoder, config)
        }
    }

    internal fun decodeFromSegments(segments: InputSegments, size: Int, config: ProtoConfig?): T {
        val target = newDecodeTarget()
        decodeIntoSegments(target, segments, size, config)
        return decodedValue(target)
    }
}
