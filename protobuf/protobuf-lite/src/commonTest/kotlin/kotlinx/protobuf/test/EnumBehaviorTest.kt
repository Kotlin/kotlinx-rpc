/*
 * Copyright 2026 JetBrains s.r.o. and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.protobuf.test

import kotlinx.io.Buffer
import kotlinx.io.readByteArray
import kotlinx.protobuf.ProtoConfig
import kotlinx.protobuf.ProtoExtensionRegistry
import kotlinx.protobuf.ProtobufDecodingException
import kotlinx.protobuf.ProtobufException
import kotlinx.protobuf.internal.WireEncoder
import kotlinx.protobuf.internal.WireTag
import kotlinx.protobuf.internal.WireType
import kotlinx.protobuf.internal.encodeWire
import kotlinx.rpc.grpc.marshaller.decodeFromSource
import kotlinx.rpc.grpc.marshaller.encodeToBuffer
import kotlinx.rpc.grpc.marshaller.grpcMarshallerOf
import test.enums.EditionClosedEnum
import test.enums.EditionDefaultEnum
import test.enums.EditionEnumFields
import test.enums.EditionOpenEnum
import test.enums.LegacyClosedEnum
import test.enums.LegacyEnumFields
import test.enums.LegacyEnumFieldsChoiceCase
import test.enums.LegacyOpenEnum
import test.enums.NonZeroClosedEnum
import test.enums.Proto3EnumFields
import test.enums.Proto3EnumFieldsChoiceCase
import test.enums.RequiredEnumField
import test.enums.asInternal
import test.enums.choice
import test.enums.closedExtension
import test.enums.expandedExtension
import test.enums.hasClosedExtension
import test.enums.packedExtension
import test.enums.presence
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class EnumBehaviorTest {
    @Test
    fun proto2UsesTheOpennessOfTheImportedEnum() {
        val decoded = grpcMarshallerOf<LegacyEnumFields>().decodeFromSource(wire {
            it.writeEnum(1, 42)
            it.writeEnum(2, 42)
            it.writeEnum(8, 42)
            it.writeEnum(9, 42)
        })

        assertFalse(decoded.presence.hasClosed)
        assertEquals(LegacyClosedEnum.ONE, decoded.closed)
        assertTrue(decoded.presence.hasLegacyOpen)
        assertEquals(LegacyOpenEnum.UNRECOGNIZED(42), decoded.legacyOpen)
        assertFalse(decoded.presence.hasEditionClosed)
        assertEquals(EditionClosedEnum.ZERO, decoded.editionClosed)
        assertTrue(decoded.presence.hasEditionOpen)
        assertEquals(EditionOpenEnum.UNRECOGNIZED(42), decoded.editionOpen)
        assertContentEquals(byteArrayOf(8, 42, 64, 42), decoded.asInternal()._unknownFields.readByteArray())
    }

    @Test
    fun proto3AcceptsUnknownValuesOfImportedOpenEnums() {
        val decoded = grpcMarshallerOf<Proto3EnumFields>().decodeFromSource(wire {
            it.writeEnum(1, 42)
            it.writeEnum(2, -42)
        })

        assertTrue(decoded.presence.hasLegacyOpen)
        assertEquals(LegacyOpenEnum.UNRECOGNIZED(42), decoded.legacyOpen)
        assertTrue(decoded.presence.hasEditionOpen)
        assertEquals(EditionOpenEnum.UNRECOGNIZED(-42), decoded.editionOpen)
        assertEquals(0L, decoded.asInternal()._unknownFields.size)
    }

    @Test
    fun unknownOpenValuesKeepTheirListPositionsAndSetMapAndOneofValues() {
        val decoded = grpcMarshallerOf<Proto3EnumFields>().decodeFromSource(wire {
            for (field in 3..4) {
                it.writeBytes(field, byteArrayOf(1, 42, 0))
                it.writeEnum(field, -42)
            }
            it.writeBytes(5, wire {
                it.writeString(1, "key")
                it.writeEnum(2, 42)
            }.readByteArray())
            it.writeString(7, "text")
            it.writeEnum(6, 42)
        })

        val unknown = LegacyOpenEnum.UNRECOGNIZED(42)
        val expectedList = listOf(LegacyOpenEnum.ONE, unknown, LegacyOpenEnum.ZERO, LegacyOpenEnum.UNRECOGNIZED(-42))
        assertEquals(expectedList, decoded.packed)
        assertEquals(expectedList, decoded.expanded)
        assertEquals(mapOf("key" to unknown), decoded.items)
        assertEquals(Proto3EnumFieldsChoiceCase.ENUM_CASE, decoded.choice)
        assertEquals(unknown, decoded.enumCase)
        assertEquals(0L, decoded.asInternal()._unknownFields.size)
    }

    @Test
    fun editionsUsesResolvedOpennessForLocalAndImportedEnums() {
        val decoded = grpcMarshallerOf<EditionEnumFields>().decodeFromSource(wire {
            for (field in 1..5) it.writeEnum(field, 42)
        })

        assertFalse(decoded.presence.hasLegacyClosed)
        assertEquals(LegacyClosedEnum.ZERO, decoded.legacyClosed)
        assertTrue(decoded.presence.hasLegacyOpen)
        assertEquals(LegacyOpenEnum.UNRECOGNIZED(42), decoded.legacyOpen)
        assertFalse(decoded.presence.hasEditionClosed)
        assertEquals(EditionClosedEnum.ZERO, decoded.editionClosed)
        assertTrue(decoded.presence.hasEditionOpen)
        assertEquals(EditionOpenEnum.UNRECOGNIZED(42), decoded.editionOpen)
        assertTrue(decoded.presence.hasEditionDefault)
        assertEquals(EditionDefaultEnum.UNRECOGNIZED(42), decoded.editionDefault)
        assertContentEquals(byteArrayOf(8, 42, 24, 42), decoded.asInternal()._unknownFields.readByteArray())
    }

    @Test
    fun unknownClosedValuePreservesAnEarlierValueAndReserializes() {
        val marshaller = grpcMarshallerOf<LegacyEnumFields>()
        val original = byteArrayOf(8, 2, 8, 42)
        val decoded = marshaller.decodeFromSource(Buffer().apply { write(original) })

        assertTrue(decoded.presence.hasClosed)
        assertEquals(LegacyClosedEnum.TWO, decoded.closed)
        assertContentEquals(byteArrayOf(8, 42), decoded.asInternal()._unknownFields.copy().readByteArray())
        assertContentEquals(original, marshaller.encodeToBuffer(decoded).readByteArray())
    }

    @Test
    fun unknownClosedValueDoesNotSetARequiredField() {
        assertFailsWith<ProtobufException> {
            grpcMarshallerOf<RequiredEnumField>().decodeFromSource(wire { it.writeEnum(1, 42) })
        }
    }

    @Test
    fun unknownClosedValuesAreRemovedFromBothRepeatedEncodings() {
        val decoded = grpcMarshallerOf<LegacyEnumFields>().decodeFromSource(wire {
            for (field in 3..4) {
                it.writeBytes(field, byteArrayOf(1, 42, 2))
                it.writeEnum(field, -42)
                it.writeEnum(field, 0)
            }
        })
        val expectedList = listOf(LegacyClosedEnum.ONE, LegacyClosedEnum.TWO, LegacyClosedEnum.ZERO)
        val unknown = wire {
            it.writeEnum(3, 42)
            it.writeEnum(3, -42)
            it.writeEnum(4, 42)
            it.writeEnum(4, -42)
        }

        assertEquals(expectedList, decoded.expanded)
        assertEquals(expectedList, decoded.packed)
        assertContentEquals(unknown.readByteArray(), decoded.asInternal()._unknownFields.readByteArray())
    }

    @Test
    fun unknownClosedOneofValuePreservesTheActiveCase() {
        val marshaller = grpcMarshallerOf<LegacyEnumFields>()
        val unset = marshaller.decodeFromSource(wire { it.writeEnum(5, 42) })
        val text = marshaller.decodeFromSource(wire {
            it.writeString(6, "text")
            it.writeEnum(5, 42)
        })
        val number = marshaller.decodeFromSource(wire {
            it.writeEnum(5, 2)
            it.writeEnum(5, 42)
        })

        assertEquals(LegacyEnumFieldsChoiceCase.NOT_SET, unset.choice)
        assertEquals(LegacyEnumFieldsChoiceCase.TEXT_CASE, text.choice)
        assertEquals("text", text.textCase)
        assertEquals(LegacyEnumFieldsChoiceCase.ENUM_CASE, number.choice)
        assertEquals(LegacyClosedEnum.TWO, number.enumCase)
        assertContentEquals(byteArrayOf(40, 42), number.asInternal()._unknownFields.readByteArray())
    }

    @Test
    fun unknownClosedMapValuePreservesTheEntireEntry() {
        val unknownEntry = wire {
            it.writeString(1, "key")
            it.writeEnum(2, 42)
            it.writeInt32(3, 7)
        }.readByteArray()
        val data = wire {
            it.writeBytes(7, wire {
                it.writeString(1, "key")
                it.writeEnum(2, 1)
            }.readByteArray())
            it.writeBytes(7, unknownEntry)
        }
        val expectedUnknown = wire { it.writeBytes(7, unknownEntry) }
        val decoded = grpcMarshallerOf<LegacyEnumFields>().decodeFromSource(data)

        assertEquals(mapOf("key" to LegacyClosedEnum.ONE), decoded.items)
        assertContentEquals(expectedUnknown.readByteArray(), decoded.asInternal()._unknownFields.readByteArray())
    }

    @Test
    fun closedMapEntryDiscardsExtraUnknownFieldsAndKeepsEntry() {
        val entry = wire {
            it.writeString(1, "key")
            it.writeEnum(2, 1)
            it.writeInt32(3, 7)
        }.readByteArray()
        val configs = listOf(null, ProtoConfig { discardUnknownFields = true })
        for (config in configs) {
            val decoded = grpcMarshallerOf<LegacyEnumFields>(config).decodeFromSource(wire { it.writeBytes(7, entry) })
            assertEquals(mapOf("key" to LegacyClosedEnum.ONE), decoded.items)
            assertEquals(0L, decoded.asInternal()._unknownFields.size)
        }
    }

    @Test
    fun closedMapEntryRepeatedValueUsesLastValueWins() {
        val rejectedEntry = wire {
            it.writeString(1, "b")
            it.writeEnum(2, 1)
            it.writeEnum(2, 42)
        }.readByteArray()
        val data = wire {
            it.writeBytes(7, wire {
                it.writeString(1, "a")
                it.writeEnum(2, 42)
                it.writeEnum(2, 1)
            }.readByteArray())
            it.writeBytes(7, rejectedEntry)
        }
        val expectedUnknown = wire { it.writeBytes(7, rejectedEntry) }
        val decoded = grpcMarshallerOf<LegacyEnumFields>().decodeFromSource(data)

        assertEquals(mapOf("a" to LegacyClosedEnum.ONE), decoded.items)
        assertContentEquals(expectedUnknown.readByteArray(), decoded.asInternal()._unknownFields.readByteArray())
    }

    @Test
    fun closedMapEntrySkipsWireTypeMismatches() {
        val data = wire {
            it.writeBytes(7, wire {
                it.writeString(1, "a")
                it.writeString(2, "bad")
                it.writeEnum(2, 1)
            }.readByteArray())
            it.writeBytes(7, wire {
                it.writeString(1, "b")
                it.writeString(2, "bad")
            }.readByteArray())
            it.writeBytes(7, wire {
                it.writeInt32(1, 99)
                it.writeEnum(2, 1)
            }.readByteArray())
        }
        val decoded = grpcMarshallerOf<LegacyEnumFields>().decodeFromSource(data)

        assertEquals(
            mapOf(
                "a" to LegacyClosedEnum.ONE,
                "b" to LegacyClosedEnum.ZERO,
                "" to LegacyClosedEnum.ONE,
            ),
            decoded.items,
        )
        assertEquals(0L, decoded.asInternal()._unknownFields.size)
    }

    @Test
    fun closedMapEntryDefaultsAbsentValueToNonZeroFirstDeclaredEnumValue() {
        val zeroValueEntry = wire {
            it.writeString(1, "b")
            it.writeEnum(2, 0)
        }.readByteArray()
        val data = wire {
            it.writeBytes(10, wire { it.writeString(1, "a") }.readByteArray())
            it.writeBytes(10, zeroValueEntry)
        }
        val expectedUnknown = wire { it.writeBytes(10, zeroValueEntry) }
        val decoded = grpcMarshallerOf<LegacyEnumFields>().decodeFromSource(data)

        assertEquals(mapOf("a" to NonZeroClosedEnum.ONE), decoded.nonZeroItems)
        assertContentEquals(expectedUnknown.readByteArray(), decoded.asInternal()._unknownFields.readByteArray())
    }

    @Test
    fun closedMapEntryPreservesNegativeUnknownEnumBytesVerbatim() {
        val unknownEntry = wire {
            it.writeString(1, "key")
            it.writeEnum(2, -42)
        }.readByteArray()
        val expectedUnknown = wire { it.writeBytes(7, unknownEntry) }
        val decoded = grpcMarshallerOf<LegacyEnumFields>().decodeFromSource(wire { it.writeBytes(7, unknownEntry) })

        assertTrue(decoded.items.isEmpty())
        assertContentEquals(expectedUnknown.readByteArray(), decoded.asInternal()._unknownFields.readByteArray())
    }

    @Test
    fun unexpectedEndGroupInsideMapEntryThrows() {
        val malformedEntry = byteArrayOf(WireTag(1, WireType.END_GROUP).raw.toByte())
        val configs = listOf(null, ProtoConfig { discardUnknownFields = true })
        for (config in configs) {
            assertFailsWith<ProtobufDecodingException> {
                grpcMarshallerOf<Proto3EnumFields>(config).decodeFromSource(wire { it.writeBytes(5, malformedEntry) })
            }
            assertFailsWith<ProtobufDecodingException> {
                grpcMarshallerOf<LegacyEnumFields>(config).decodeFromSource(wire { it.writeBytes(7, malformedEntry) })
            }
        }
    }

    @Test
    fun unknownClosedExtensionsPreserveSingularAndRepeatedValues() {
        val registry = ProtoExtensionRegistry {
            +LegacyEnumFields.closedExtension
            +LegacyEnumFields.expandedExtension
            +LegacyEnumFields.packedExtension
        }
        val marshaller = grpcMarshallerOf<LegacyEnumFields>(ProtoConfig { extensionRegistry = registry })
        val unset = marshaller.decodeFromSource(wire { it.writeEnum(100, 42) })
        val decoded = marshaller.decodeFromSource(wire {
            it.writeEnum(100, 2)
            it.writeEnum(100, 42)
            for (field in 101..102) {
                it.writeBytes(field, byteArrayOf(1, 42))
                it.writeEnum(field, 2)
                it.writeEnum(field, 42)
            }
        })
        val expectedList = listOf(LegacyClosedEnum.ONE, LegacyClosedEnum.TWO)
        val expectedUnknown = wire {
            it.writeEnum(100, 42)
            for (field in 101..102) repeat(2) { _ -> it.writeEnum(field, 42) }
        }

        assertFalse(unset.presence.hasClosedExtension)
        assertEquals(LegacyClosedEnum.ZERO, unset.closedExtension)
        assertTrue(decoded.presence.hasClosedExtension)
        assertEquals(LegacyClosedEnum.TWO, decoded.closedExtension)
        assertEquals(expectedList, decoded.expandedExtension)
        assertEquals(expectedList, decoded.packedExtension)
        assertContentEquals(expectedUnknown.readByteArray(), decoded.asInternal()._unknownFields.readByteArray())
    }

    @Test
    fun discardUnknownFieldsDropsClosedEnumNumbersButKeepsOpenEnumNumbers() {
        val decoded = grpcMarshallerOf<LegacyEnumFields>(ProtoConfig { discardUnknownFields = true })
            .decodeFromSource(wire {
                it.writeEnum(1, 42)
                it.writeEnum(2, 42)
                it.writeBytes(4, byteArrayOf(42))
                it.writeBytes(7, byteArrayOf(16, 42))
            })

        assertFalse(decoded.presence.hasClosed)
        assertEquals(LegacyOpenEnum.UNRECOGNIZED(42), decoded.legacyOpen)
        assertTrue(decoded.packed.isEmpty())
        assertTrue(decoded.items.isEmpty())
        assertEquals(0L, decoded.asInternal()._unknownFields.size)
    }

    private fun wire(encode: (WireEncoder) -> Unit): Buffer = Buffer().also { encodeWire(it, encode) }
}
