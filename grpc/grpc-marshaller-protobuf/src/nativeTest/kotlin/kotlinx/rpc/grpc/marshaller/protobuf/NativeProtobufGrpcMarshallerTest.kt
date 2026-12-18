/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

@file:OptIn(ExperimentalForeignApi::class)

package kotlinx.rpc.grpc.marshaller.protobuf

import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.CPointer
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.allocArray
import kotlinx.cinterop.free
import kotlinx.cinterop.get
import kotlinx.cinterop.nativeHeap
import kotlinx.rpc.grpc.marshaller.internal.NativeBufferMessageReader
import kotlinx.rpc.grpc.marshaller.internal.NativeBufferMessageWriter
import kotlinx.rpc.grpc.test.AllPrimitives
import kotlinx.rpc.grpc.test.AllPrimitivesInternal
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals

class NativeProtobufGrpcMarshallerTest {
    @Test
    fun nativeBufferRoundTrip() = checkRoundTrip(AllPrimitives { int32 = 42 }, byteArrayOf(0x18, 42), accesses = 1)

    @Test
    fun emptyNativeBufferNeedsNoPointer() = checkRoundTrip(AllPrimitives {}, byteArrayOf(), accesses = 0)

    private fun checkRoundTrip(message: AllPrimitives, expected: ByteArray, accesses: Int) {
        val marshaller = ProtobufGrpcMarshaller(AllPrimitivesInternal.CODEC)
        val prepared = marshaller.prepare(message)
        assertEquals(expected.size, prepared.size)
        val storage = nativeHeap.allocArray<ByteVar>(maxOf(expected.size, 1))
        try {
            var writes = 0
            val writer = object : NativeBufferMessageWriter(expected.size) {
                override fun accessBuffer(block: (CPointer<ByteVar>?) -> Unit) {
                    writes++
                    block(storage.takeIf { size > 0 })
                }
            }
            prepared.writeTo(writer)
            assertEquals(0, writer.remaining)
            assertEquals(accesses, writes)
            assertContentEquals(expected, ByteArray(writer.size) { storage[it] })

            var reads = 0
            val reader = object : NativeBufferMessageReader(expected.size) {
                override fun accessBuffer(block: (CPointer<ByteVar>?) -> Unit) {
                    reads++
                    block(storage.takeIf { size > 0 })
                }
            }
            reader.use {
                assertEquals(message, marshaller.decode(it))
                assertEquals(0, it.remaining)
            }
            assertEquals(accesses, reads)
        } finally {
            nativeHeap.free(storage)
        }
    }
}
