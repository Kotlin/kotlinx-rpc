/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.protobuf.test

import OneOfMsg
import OneOfMsgInternal
import OtherInternal
import ReferencesInternal
import kotlinx.io.Buffer
import kotlinx.protobuf.internal.ProtoMessageCodec
import kotlinx.io.readByteArray
import kotlinx.protobuf.internal.encodeWire
import test.groups.WithGroups
import test.groups.WithGroupsInternal
import test.nested.NestedOuter
import test.nested.NestedOuterInternal
import kotlin.test.Test
import kotlin.test.assertContentEquals

class DirectWireEncoderTest {
    private fun <M : Any> compare(message: M, codec: ProtoMessageCodec<M, *>) {
        val expected = codec.encodeToBuffer(message).readByteArray()
        assertContentEquals(expected, codec.encodeToNativeArray(message))
    }

    @Test
    fun generatedMessagesMatchBufferEncoding() {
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
            string = "direct encoding 世界"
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
        compare(OneOfMsg { sint = -23 }, OneOfMsgInternal.CODEC)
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
        val unknown = UnknownFieldsSubsetInternal.CODEC.decodeFromSource(
            UnknownFieldsAllInternal.CODEC.encodeToBuffer(UnknownFieldsAll { field1 = 1; intMissing = 99 }),
        )
        compare(unknown, UnknownFieldsSubsetInternal.CODEC)
        compare(AllPrimitives { bytes = ByteArray(1024 * 1024) { it.toByte() }.asByteString() },
            AllPrimitivesInternal.CODEC)
    }

    // Every generated message in tests:test-protos is checked at its default wire state,
    // plus the WKT Empty for the field-less message shape.
    // The populated cases above exercise the field shapes. One message has a required field.
    @Test
    fun everyTestProtoMessageMatchesBufferEncoding() {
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
        compare(codec.decodeFromSource(Buffer()), codec)
    }

    private fun <M : Any> compareRequiredString(codec: ProtoMessageCodec<M, *>, value: String) {
        val wire = Buffer()
        encodeWire(wire) { it.writeString(1, value) }
        compare(codec.decodeFromSource(wire), codec)
    }
}
