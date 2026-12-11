/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.protobuf.test

import kotlinx.io.Buffer
import kotlinx.io.RawSink
import kotlinx.io.RawSource
import kotlinx.io.buffered
import kotlinx.protobuf.ProtoConfig
import kotlinx.protobuf.ProtobufDecodingException
import test.recursive.Recursive
import test.recursive.codec
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertSame
import kotlin.test.assertTrue

class ProtoCodecTest {
    private val codec = AllPrimitives.codec
    private val message = AllPrimitives {
        int32 = 42
        string = "protobuf"
    }

    @Test
    fun byteArrayRoundTripMatchesEncodedSize() {
        val bytes = codec.encodeToByteArray(message)
        assertEquals(bytes.size, codec.encodedSize(message))
        assertEquals(message, codec.decodeFromByteArray(bytes))
    }

    @Test
    fun encodeAppendsToBufferAndDecodeConsumesRemainingBytes() {
        val buffer = Buffer().apply { writeByte(42) }
        codec.encodeToSink(message, buffer)
        assertEquals(42.toByte(), buffer.readByte())
        assertEquals(message, codec.decodeFromSource(buffer))
        assertTrue(buffer.exhausted())
    }

    @Test
    fun roundTripWithBufferedSinkAndSource() {
        val buffer = Buffer()
        var flushCount = 0
        val sink = object : RawSink by buffer {
            override fun flush() {
                flushCount++
            }
        }.buffered()

        codec.encodeToSink(message, sink)
        assertEquals(0, flushCount)
        sink.flush()
        assertEquals(1, flushCount)

        val source = (object : RawSource by buffer {}).buffered()
        assertEquals(message, codec.decodeFromSource(source))
        assertTrue(source.exhausted())
        assertTrue(buffer.exhausted())
    }

    @Test
    fun companionGetterReturnsSameCodec() {
        assertSame(codec, AllPrimitives.codec)
    }

    @Test
    fun discardUnknownFields() {
        val value = UnknownFieldsAll {
            field1 = 42
            intMissing = 23
        }
        val bytes = UnknownFieldsAll.codec.encodeToByteArray(value)
        val subsetCodec = UnknownFieldsSubset.codec
        val subset = UnknownFieldsSubset { field1 = value.field1 }

        assertContentEquals(bytes, subsetCodec.encodeToByteArray(subsetCodec.decodeFromByteArray(bytes)))
        assertEquals(subset, subsetCodec.decodeFromByteArray(bytes, ProtoConfig { discardUnknownFields = true }))
    }

    @Test
    fun recursionLimit() {
        val recursiveCodec = Recursive.codec
        val nested = Recursive { rec = Recursive { num = 42 } }
        val bytes = recursiveCodec.encodeToByteArray(nested)

        assertEquals(nested, recursiveCodec.decodeFromByteArray(bytes, ProtoConfig { recursionLimit = 1 }))
        assertFailsWith<ProtobufDecodingException> {
            recursiveCodec.decodeFromByteArray(bytes, ProtoConfig { recursionLimit = 0 })
        }
    }

    @Test
    fun extensionRegistry() {
        val extensionCodec = ExtensionBase.codec
        val value = ExtensionBase {
            int32 = 42
            codec = 23
        }
        val config = ProtoConfig {
            extensions {
                register(ExtensionBase.int32)
                register(ExtensionBase.codec_)
            }
        }
        val bytes = extensionCodec.encodeToByteArray(value, config)

        assertEquals(0, extensionCodec.decodeFromByteArray(bytes).int32)
        assertEquals(value, extensionCodec.decodeFromByteArray(bytes, config))
    }
}
