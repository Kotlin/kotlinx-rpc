/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.protoc.gen.core.model

import kotlinx.rpc.protoc.gen.core.ScopedFormattedString
import kotlinx.rpc.protoc.gen.core.scoped

enum class WireType {
    VARINT,
    FIXED64,
    LENGTH_DELIMITED,
    START_GROUP,
    END_GROUP,
    FIXED32
}

sealed interface FieldType {
    val defaultValue: ScopedFormattedString
    val wireType: WireType

    val isPackable: Boolean get() = false

    data class List(val value: FieldType) : FieldType {
        override val defaultValue: ScopedFormattedString = "emptyList()".scoped()
        override val wireType: WireType by lazy { value.wireType }
        override val isPackable: Boolean = value.isPackable
    }

    data class Map(val entry: Entry) : FieldType {
        override val defaultValue: ScopedFormattedString = "emptyMap()".scoped()
        override val wireType: WireType = WireType.LENGTH_DELIMITED

        data class Entry(val dec: Lazy<MessageDeclaration>, val key: FieldType, val value: FieldType)
    }

    data class Enum(val dec: Lazy<EnumDeclaration>) : FieldType {
        override val defaultValue by lazy {
            dec.value.defaultEntry().name.scoped()
        }
        override val wireType: WireType = WireType.VARINT
        override val isPackable: Boolean = true
        val isClosed: Boolean get() = dec.value.isClosed
    }

    data class Message(val dec: Lazy<MessageDeclaration>) : FieldType {
        override val defaultValue: ScopedFormattedString by lazy { dec.value.defaultObjectRef.scoped() }
        override val wireType: WireType by lazy { if (dec.value.isGroup) WireType.START_GROUP else WireType.LENGTH_DELIMITED }
    }

    enum class IntegralType(
        val fqName: FqName,
        override val defaultValue: ScopedFormattedString,
        override val wireType: WireType,
        override val isPackable: Boolean = true,
    ) : FieldType {
        STRING("String", "\"\"", WireType.LENGTH_DELIMITED, false),
        BYTES(FqName.KotlinLibs.ByteString, "%T()".scoped(FqName.KotlinLibs.ByteString), WireType.LENGTH_DELIMITED, false),
        BOOL("Boolean", "false", WireType.VARINT),
        FLOAT("Float", "0.0f", WireType.FIXED32),
        DOUBLE("Double", "0.0", WireType.FIXED64),
        INT32("Int", "0", WireType.VARINT),
        INT64("Long", "0L", WireType.VARINT),
        UINT32("UInt", "0u", WireType.VARINT),
        UINT64("ULong", "0uL", WireType.VARINT),
        FIXED32("UInt", "0u", WireType.FIXED32),
        FIXED64("ULong", "0uL", WireType.FIXED64),
        SINT32("Int", "0", WireType.VARINT),
        SINT64("Long", "0L", WireType.VARINT),
        SFIXED32("Int", "0", WireType.FIXED32),
        SFIXED64("Long", "0L", WireType.FIXED64);

        constructor(simpleName: String,
                    stringDefaultValue: String,
                    wireType: WireType,
                    isPackable: Boolean = true,) : this(
            fqName = FqName.Declaration(simpleName, FqName.Package.fromString("kotlin")),
            defaultValue = stringDefaultValue.scoped(),
            wireType = wireType,
            isPackable = isPackable)
    }
}

/**
 * True if a singular field of this type is stored by reference in a oneof slot
 * (`string`, `bytes`, messages and groups). Everything else (numbers, bool, enums) is stored
 * in the numeric slot.
 */
val FieldType.isOneOfReferenceType: Boolean
    get() = this is FieldType.Message ||
        this == FieldType.IntegralType.STRING ||
        this == FieldType.IntegralType.BYTES

/**
 * True if a numeric oneof member of this type needs a 64-bit slot.
 */
val FieldType.isOneOf64BitType: Boolean
    get() = when (this) {
        FieldType.IntegralType.INT64,
        FieldType.IntegralType.UINT64,
        FieldType.IntegralType.SINT64,
        FieldType.IntegralType.FIXED64,
        FieldType.IntegralType.SFIXED64,
        FieldType.IntegralType.DOUBLE,
            -> true

        else -> false
    }

fun FieldType.scalarDefaultSuffix(): String = when (this) {
    FieldType.IntegralType.BOOL -> ""
    FieldType.IntegralType.FLOAT -> "f"
    FieldType.IntegralType.DOUBLE -> ""
    FieldType.IntegralType.INT32 -> ""
    FieldType.IntegralType.INT64 -> "L"
    FieldType.IntegralType.UINT32 -> "u"
    FieldType.IntegralType.UINT64 -> "uL"
    FieldType.IntegralType.FIXED32 -> "u"
    FieldType.IntegralType.FIXED64 -> "uL"
    FieldType.IntegralType.SINT32 -> ""
    FieldType.IntegralType.SINT64 -> "L"
    FieldType.IntegralType.SFIXED32 -> ""
    FieldType.IntegralType.SFIXED64 -> "L"
    else -> error("Unsupported scalar type: ${this::class}")
}
