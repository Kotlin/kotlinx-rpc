/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

@file:OptIn(ExperimentalForeignApi::class)

package kotlinx.protobuf.test

import OtherInternal
import ReferencesInternal
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.set
import kotlinx.io.Buffer
import kotlinx.protobuf.internal.ProtoMessageCodec
import kotlinx.io.readByteArray
import kotlinx.protobuf.internal.encodeWire
import kotlinx.protobuf.ProtoConfig
import kotlinx.protobuf.ProtoExtensionRegistry
import test.groups.WithGroups
import test.groups.WithGroupsInternal
import test.nested.NestedOuter
import test.nested.NestedOuterInternal
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

class DirectWireDecoderTest {
    private fun <M : Any> compare(message: M, codec: ProtoMessageCodec<M, *>) {
        compareBytes(codec.encodeToBuffer(message).readByteArray(), codec)
    }

    private fun <M : Any> compareBytes(bytes: ByteArray, codec: ProtoMessageCodec<M, *>) {
        val buffered = Buffer().apply { write(bytes) }
        val expected = codec.decodeFromBuffer(buffered, null)
        withNativeBytes(bytes) { pointer ->
            assertEquals(expected, codec.decodeFromNativeMemory(pointer, bytes.size))
        }
    }

    @Test
    fun populatedMessagesMatchBufferDecoding() {
        compare(AllPrimitives {}, AllPrimitivesInternal.CODEC)
        compare(AllPrimitives {
            int32 = -123
            int64 = Long.MAX_VALUE
            uint32 = UInt.MAX_VALUE
            uint64 = ULong.MAX_VALUE
            sint32 = -456
            sint64 = Long.MIN_VALUE
            fixed32 = UInt.MAX_VALUE
            fixed64 = ULong.MAX_VALUE
            sfixed32 = Int.MIN_VALUE
            sfixed64 = Long.MIN_VALUE
            bool = true
            float = 1.25f
            double = -42.5
            string = "direct decoding 世界"
            bytes = byteArrayOf(0, 1, -1).asByteString()
        }, AllPrimitivesInternal.CODEC)
        compare(Repeated {
            listInt32 = listOf(-1, 0, 127, Int.MAX_VALUE)
            listInt32Packed = listOf(-1, 0, 128)
            listFixed32 = listOf(1u, UInt.MAX_VALUE)
            listFixed32Packed = listOf(1u, UInt.MAX_VALUE)
            listString = listOf("one", "two")
            listMessage = listOf(Repeated.Other { a = 3 })
        }, RepeatedInternal.CODEC)
        compare(TestMap {
            primitives = mapOf("one" to 1, "two" to 2)
            messages = mapOf(1 to PresenceCheck { requiredPresence = 7 })
        }, TestMapInternal.CODEC)
        compare(NestedOuter {
            deep = NestedOuter.Inner.SuperInner.DuperInner.EvenMoreInner.CantBelieveItsSoInner { num = 42 }
        }, NestedOuterInternal.CODEC)
        compare(WithGroups {
            firstgroup = WithGroups.FirstGroup { value = 23u }
            secondgroup = listOf(WithGroups.SecondGroup { value = "second" })
        }, WithGroupsInternal.CODEC)
        compare(ExtensionBase {
            int32 = 42
            string = "extension"
            repeatedInt32 = listOf(1, 2, 3)
        }, ExtensionBaseInternal.CODEC)
        compare(UnknownFieldsAll { field1 = 1; intMissing = 99 }, UnknownFieldsAllInternal.CODEC)
        compare(AllPrimitives { bytes = ByteArray(1024 * 1024) { it.toByte() }.asByteString() },
            AllPrimitivesInternal.CODEC)
    }

    @Test
    fun everyTestProtoMessageMatchesBufferDecoding() {
        compareDefault(OtherInternal.CODEC)
        compareDefault(ReferencesInternal.CODEC)
        compareDefault(com.google.protobuf.kotlinx.EmptyInternal.CODEC)
        compareDefault(kotlinx.rpc.grpc.test.AllPrimitivesInternal.CODEC)
        compareDefault(kotlinx.rpc.grpc.test.MixedPresenceInternal.CODEC)
        compareDefault(kotlinx.rpc.grpc.test.NestedInternal.CODEC)
        compareDefault(kotlinx.rpc.grpc.test.NestedInternal.Inner1Internal.CODEC)
        compareDefault(kotlinx.rpc.grpc.test.NestedInternal.Inner1Internal.Inner11Internal.CODEC)
        compareDefault(kotlinx.rpc.grpc.test.NestedInternal.Inner1Internal.Inner12Internal.CODEC)
        compareDefault(kotlinx.rpc.grpc.test.NestedInternal.Inner2Internal.CODEC)
        compareDefault(kotlinx.rpc.grpc.test.NestedInternal.Inner2Internal.Inner21Internal.CODEC)
        compareDefault(kotlinx.rpc.grpc.test.NestedInternal.Inner2Internal.Inner22Internal.CODEC)
        compareDefault(kotlinx.rpc.grpc.test.OneOfInternal.CODEC)
        compareDefault(kotlinx.rpc.grpc.test.OptionalTypesInternal.CODEC)
        compareDefault(kotlinx.rpc.grpc.test.OtherInternal.CODEC)
        compareDefault(kotlinx.rpc.grpc.test.ReferencesInternal.CODEC)
        compareDefault(kotlinx.rpc.grpc.test.RepeatedInternal.CODEC)
        compareDefault(kotlinx.rpc.grpc.test.TestMapInternal.CODEC)
        compareDefault(kotlinx.rpc.grpc.test.UnknownFieldsAllInternal.CODEC)
        compareDefault(kotlinx.rpc.grpc.test.UnknownFieldsSubsetInternal.CODEC)
        compareDefault(kotlinx.rpc.grpc.test.UsingEnumInternal.CODEC)
        compareRequiredString(to.be.imported.IWantToBeImportedInternal.CODEC, "hello")
    }

    private fun <M : Any> compareDefault(codec: ProtoMessageCodec<M, *>) {
        compareBytes(byteArrayOf(), codec)
    }

    private fun <M : Any> compareRequiredString(codec: ProtoMessageCodec<M, *>, value: String) {
        val wire = Buffer()
        encodeWire(wire) { it.writeString(1, value) }
        compareBytes(wire.readByteArray(), codec)
    }

    @Test
    fun malformedInputHasSameExceptionType() {
        val encoded = AllPrimitivesInternal.CODEC.encodeToBuffer(AllPrimitives {
            int32 = 123
            string = "truncated field"
            bytes = byteArrayOf(1, 2, 3).asByteString()
        }).readByteArray()
        val malformed = buildList {
            for (offset in 0 until encoded.size) add(encoded.copyOf(offset))
            add(byteArrayOf(0x08, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1))
            add(byteArrayOf(0x72, 0x01, -1)) // invalid UTF-8 string
            add(byteArrayOf(-1, -1, -1, -1, 0x1f)) // out-of-range tag
        }
        val codec = AllPrimitivesInternal.CODEC
        for (bytes in malformed) {
            val expected = runCatching {
                codec.decodeFromSource(Buffer().apply { write(bytes) })
            }.exceptionOrNull()
            val actual = withNativeBytes(bytes) { pointer ->
                runCatching { codec.decodeFromNativeMemory(pointer, bytes.size) }.exceptionOrNull()
            }
            assertEquals(expected?.let { it::class }, actual?.let { it::class }, "input size ${bytes.size}")
        }
        for (bytes in malformed.takeLast(3)) {
            val failure = withNativeBytes(bytes) { pointer ->
                runCatching { codec.decodeFromNativeMemory(pointer, bytes.size) }.exceptionOrNull()
            }
            assertNotNull(failure)
        }

        val nested = NestedOuterInternal.CODEC.encodeToBuffer(NestedOuter {
            deep = NestedOuter.Inner.SuperInner.DuperInner.EvenMoreInner.CantBelieveItsSoInner { num = 42 }
        }).readByteArray()
        val nestedCodec = NestedOuterInternal.CODEC
        val config = ProtoConfig { recursionLimit = 0 }
        val bufferedFailure = runCatching {
            nestedCodec.decodeFromSource(Buffer().apply { write(nested) }, config)
        }.exceptionOrNull()
        val directFailure = withNativeBytes(nested) { pointer ->
            runCatching { nestedCodec.decodeFromNativeMemory(pointer, nested.size, config) }.exceptionOrNull()
        }
        assertNotNull(bufferedFailure)
        assertEquals(bufferedFailure::class, directFailure?.let { it::class })
    }

    @Test
    fun decodedValuesOwnTheirMemory() {
        val bytes = AllPrimitivesInternal.CODEC.encodeToBuffer(AllPrimitives {
            string = "owned string"
            bytes = byteArrayOf(1, 2, 3).asByteString()
        }).readByteArray()
        withNativeBytes(bytes) { pointer ->
            val decoded = AllPrimitivesInternal.CODEC.decodeFromNativeMemory(pointer, bytes.size)
            for (index in bytes.indices) pointer[index] = 0
            assertEquals("owned string", decoded.string)
            assertEquals(byteArrayOf(1, 2, 3).asByteString(), decoded.bytes)
        }
        val unknownBytes = UnknownFieldsAllInternal.CODEC.encodeToBuffer(
            UnknownFieldsAll { field1 = 1; intMissing = 99 },
        ).readByteArray()
        withNativeBytes(unknownBytes) { pointer ->
            val decoded = UnknownFieldsSubsetInternal.CODEC.decodeFromNativeMemory(pointer, unknownBytes.size)
            for (index in unknownBytes.indices) pointer[index] = 0
            val roundTrip = UnknownFieldsSubsetInternal.CODEC.encodeToBuffer(decoded).readByteArray()
            assertEquals(99, UnknownFieldsAllInternal.CODEC.decodeFromByteArray(roundTrip).intMissing)
        }
        val extensionCodec = ExtensionBaseInternal.CODEC
        val config = ProtoConfig {
            extensionRegistry = ProtoExtensionRegistry {
                +ExtensionBase.string
                +ExtensionBase.repeatedInt32
            }
        }
        val extensionBytes = extensionCodec.encodeToBuffer(ExtensionBase {
            string = "owned extension"
            repeatedInt32 = listOf(3, 5, 8)
        }, config).readByteArray()
        withNativeBytes(extensionBytes) { pointer ->
            val decoded = extensionCodec.decodeFromNativeMemory(pointer, extensionBytes.size, config)
            for (index in extensionBytes.indices) pointer[index] = 0
            assertEquals("owned extension", decoded.string)
            assertEquals(listOf(3, 5, 8), decoded.repeatedInt32)
        }
    }
}
