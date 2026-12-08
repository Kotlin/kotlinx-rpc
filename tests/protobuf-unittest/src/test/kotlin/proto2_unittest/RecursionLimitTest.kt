/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package proto2_unittest

import kotlinx.protobuf.ProtoConfig
import kotlinx.protobuf.ProtobufDecodingException
import kotlinx.rpc.grpc.marshaller.decodeFromByteArray
import kotlinx.rpc.grpc.marshaller.encodeToByteArray
import kotlinx.rpc.grpc.marshaller.grpcMarshallerOf
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class RecursionLimitTest {
    private val marshaller = grpcMarshallerOf<TestRecursiveMessage>()

    private fun nestedBytes(depth: Int): ByteArray {
        var message = TestRecursiveMessage { i = 42 }
        repeat(depth) {
            val inner = message
            message = TestRecursiveMessage { a = inner }
        }
        return marshaller.encodeToByteArray(message)
    }

    private fun decodeNested(bytes: ByteArray, recursionLimit: Int? = null): TestRecursiveMessage {
        val config = recursionLimit?.let { limit -> ProtoConfig { this.recursionLimit = limit } }
        return marshaller.decodeFromByteArray(bytes, config)
    }

    private fun TestRecursiveMessage.innermostValue(depth: Int): Int {
        var current = this
        repeat(depth) { current = current.a }
        return current.i
    }

    @Test
    fun testRecursionWithinLimit() {
        assertEquals(42, decodeNested(nestedBytes(5), recursionLimit = 10).innermostValue(5))
    }

    @Test
    fun testRecursionLimitExceeded() {
        assertFailsWith<ProtobufDecodingException> {
            decodeNested(nestedBytes(10), recursionLimit = 5)
        }
    }

    @Test
    fun testRecursionLimitExactBoundary() {
        val depth = 5
        assertEquals(42, decodeNested(nestedBytes(depth), recursionLimit = depth).innermostValue(depth))
        assertFailsWith<ProtobufDecodingException> {
            decodeNested(nestedBytes(depth), recursionLimit = depth - 1)
        }
    }

    @Test
    fun testDefaultRecursionLimit() {
        val limit = ProtoConfig.DEFAULT_RECURSION_LIMIT
        assertEquals(100, limit)
        assertEquals(42, decodeNested(nestedBytes(limit)).innermostValue(limit))
        assertFailsWith<ProtobufDecodingException> { decodeNested(nestedBytes(limit + 1)) }
    }
}
