/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

// RUN_PIPELINE_TILL: BACKEND
// OPT_IN: kotlinx.rpc.internal.utils.InternalRpcApi

// MODULE: lib

package test.proto_enum

import kotlinx.protobuf.internal.GeneratedProtoEnum
import kotlinx.protobuf.internal.GeneratedProtoOneOfCase

@GeneratedProtoEnum(exhaustive = false)
sealed class OpenStatus(open val number: Int) {
    data object UNSPECIFIED : OpenStatus(number = 0)
    data object ACTIVE : OpenStatus(number = 1)

    companion object {
        fun UNRECOGNIZED(number: Int): OpenStatus = OpenStatus.UNRECOGNIZED(number)
    }
}

@GeneratedProtoEnum(exhaustive = false)
sealed class CollidingOpenStatus(open val number: Int) {
    data object UNRECOGNIZED : CollidingOpenStatus(number = 0)
    data object Unrecognized_ : CollidingOpenStatus(number = 1)
    data object ACTIVE : CollidingOpenStatus(number = 2)

    companion object {
        fun UNRECOGNIZED(number: Int): CollidingOpenStatus = CollidingOpenStatus.UNRECOGNIZED__(number)
    }
}

@GeneratedProtoEnum(exhaustive = false)
sealed class AliasCollidingOpenStatus(open val number: Int) {
    data object ZERO : AliasCollidingOpenStatus(number = 0)

    companion object {
        val UNRECOGNIZED: AliasCollidingOpenStatus get() = ZERO
        val unrecognized_: AliasCollidingOpenStatus get() = ZERO

        fun UNRECOGNIZED(number: Int): AliasCollidingOpenStatus = AliasCollidingOpenStatus.UNRECOGNIZED_(number)
    }
}

@GeneratedProtoEnum(exhaustive = false)
sealed class Unrecognized(open val number: Int) {
    data object ZERO : Unrecognized(number = 0)

    companion object {
        fun UNRECOGNIZED(number: Int): Unrecognized = Unrecognized.UNRECOGNIZED(number)
    }
}

interface Outer {
    @GeneratedProtoEnum(exhaustive = false)
    sealed class NestedOpenStatus(open val number: Int) {
        data object ZERO : NestedOpenStatus(number = 0)

        companion object {
            fun UNRECOGNIZED(number: Int): NestedOpenStatus = NestedOpenStatus.UNRECOGNIZED(number)
        }
    }
}

@GeneratedProtoEnum(exhaustive = false)
sealed class ClosedStatus(open val number: Int) {
    data object ZERO : ClosedStatus(number = 0)
    data object ONE : ClosedStatus(number = 1)
}

@GeneratedProtoEnum(exhaustive = false)
sealed class CollidingClosedStatus(open val number: Int) {
    data object Else : CollidingClosedStatus(number = 0)
    data object `else_` : CollidingClosedStatus(number = 1)
}

@GeneratedProtoEnum(exhaustive = false)
sealed class Else(open val number: Int) {
    data object ZERO : Else(number = 0)
}

@GeneratedProtoEnum
sealed class ExhaustiveStatus(open val number: Int) {
    data object TWO : ExhaustiveStatus(number = 2)
    data object ZERO : ExhaustiveStatus(number = 0)
    data object NEGATIVE : ExhaustiveStatus(number = -1)
    data object MIN : ExhaustiveStatus(number = -2147483648)
    data class UNRECOGNIZED(override val number: Int) : ExhaustiveStatus(number)

    companion object {
        val ALIAS: ExhaustiveStatus get() = ZERO
    }
}

@GeneratedProtoEnum
sealed class EntryBeforeEntries(open val number: Int) {
    data object ZERO : EntryBeforeEntries(number = 0)
    data object ONE : EntryBeforeEntries(number = 1)
}

@GeneratedProtoEnum
sealed class EntryNamedEntries(open val number: Int) {
    data object ZERO : EntryNamedEntries(number = 0)
    data object entries : EntryNamedEntries(number = 1)
}

@GeneratedProtoOneOfCase(exhaustive = false)
sealed class PayloadCase {
    data object TEXT : PayloadCase()
    data object CODE : PayloadCase()
}

@GeneratedProtoOneOfCase(exhaustive = false)
sealed class CollidingPayloadCase {
    data object ELSE : CollidingPayloadCase()
    data object ELSE_ : CollidingPayloadCase()
}

fun makeOpenUnrecognized(number: Int): OpenStatus = OpenStatus.UNRECOGNIZED(number)
fun makeCollidingUnrecognized(number: Int): CollidingOpenStatus = CollidingOpenStatus.UNRECOGNIZED(number)

// MODULE: main(lib)

package test.consumer

import test.proto_enum.AliasCollidingOpenStatus
import test.proto_enum.ClosedStatus
import test.proto_enum.CollidingClosedStatus
import test.proto_enum.CollidingOpenStatus
import test.proto_enum.CollidingPayloadCase
import test.proto_enum.Else
import test.proto_enum.EntryBeforeEntries
import test.proto_enum.EntryNamedEntries
import test.proto_enum.ExhaustiveStatus
import test.proto_enum.OpenStatus
import test.proto_enum.Outer
import test.proto_enum.PayloadCase
import test.proto_enum.Unrecognized
import test.proto_enum.makeCollidingUnrecognized
import test.proto_enum.makeOpenUnrecognized

fun box(): String {
    val u1 = OpenStatus.UNRECOGNIZED(42)
    val u2 = makeOpenUnrecognized(42)
    val u3 = OpenStatus.UNRECOGNIZED(43)

    if (u1.number != 42) return "Fail: number=${u1.number}"
    if (u1 != u2) return "Fail: equal instances not equal"
    if (u1.hashCode() != u2.hashCode()) return "Fail: hashCode mismatch"
    if (u1 == u3) return "Fail: unequal instances equal"
    if (u1 == OpenStatus.ACTIVE) return "Fail: equal to ACTIVE"
    if (u1.toString() != "UNRECOGNIZED(number=42)") return "Fail: toString=${u1}"

    val openMatch = when (u1) {
        OpenStatus.UNSPECIFIED -> -1
        OpenStatus.ACTIVE -> -2
        else -> u1.number
    }
    if (openMatch != 42) return "Fail: openMatch=$openMatch"

    val c1 = CollidingOpenStatus.UNRECOGNIZED(99)
    val c2 = makeCollidingUnrecognized(99)
    if (c1.number != 99) return "Fail: colliding number=${c1.number}"
    if (c1 != c2) return "Fail: colliding equal instances not equal"
    if (c1 == CollidingOpenStatus.UNRECOGNIZED) return "Fail: colliding equal to UNRECOGNIZED"
    if (c1.toString() != "UNRECOGNIZED__(number=99)") return "Fail: colliding toString=$c1"

    val a1 = AliasCollidingOpenStatus.UNRECOGNIZED(77)
    if (a1.number != 77) return "Fail: alias number=${a1.number}"
    if (a1 == AliasCollidingOpenStatus.UNRECOGNIZED) return "Fail: alias equal to UNRECOGNIZED"
    if (a1.toString() != "UNRECOGNIZED_(number=77)") return "Fail: alias toString=$a1"

    val e1 = Unrecognized.UNRECOGNIZED(66)
    if (e1.number != 66) return "Fail: enum name number=${e1.number}"
    if (e1.toString() != "UNRECOGNIZED(number=66)") return "Fail: enum name toString=$e1"

    val n1 = Outer.NestedOpenStatus.UNRECOGNIZED(55)
    if (n1.number != 55) return "Fail: nested number=${n1.number}"
    if (n1.toString() != "UNRECOGNIZED(number=55)") return "Fail: nested toString=$n1"

    val closed: ClosedStatus = ClosedStatus.ONE
    val closedMatch = when (closed) {
        ClosedStatus.ZERO -> 0
        ClosedStatus.ONE -> 1
        else -> -1
    }
    if (closedMatch != 1) return "Fail: closedMatch=$closedMatch"

    val collidingClosed: CollidingClosedStatus = CollidingClosedStatus.Else
    val collidingClosedMatch = when (collidingClosed) {
        CollidingClosedStatus.Else -> 0
        CollidingClosedStatus.`else_` -> 1
        else -> -1
    }
    if (collidingClosedMatch != 0) return "Fail: collidingClosedMatch=$collidingClosedMatch"

    val closedNamedElse: Else = Else.ZERO
    val closedNamedElseMatch = when (closedNamedElse) {
        Else.ZERO -> 0
        else -> -1
    }
    if (closedNamedElseMatch != 0) return "Fail: closedNamedElseMatch=$closedNamedElseMatch"

    val openEntries: List<OpenStatus> = OpenStatus.entries
    if (openEntries != listOf(OpenStatus.UNSPECIFIED, OpenStatus.ACTIVE)) return "Fail: openEntries=$openEntries"
    if (openEntries !== OpenStatus.entries) return "Fail: openEntries created twice"

    val collidingEntries = CollidingClosedStatus.entries
    if (collidingEntries != listOf(CollidingClosedStatus.Else, CollidingClosedStatus.`else_`)) {
        return "Fail: collidingEntries=$collidingEntries"
    }

    val nestedEntries = Outer.NestedOpenStatus.entries
    if (nestedEntries != listOf(Outer.NestedOpenStatus.ZERO)) return "Fail: nestedEntries=$nestedEntries"

    val sortedEntries = ExhaustiveStatus.entries
    if (sortedEntries.map { it.number } != listOf(Int.MIN_VALUE, -1, 0, 2)) return "Fail: sortedEntries=$sortedEntries"
    if (ExhaustiveStatus.ALIAS !in sortedEntries) return "Fail: alias not in $sortedEntries"

    val one: EntryBeforeEntries = EntryBeforeEntries.ONE
    if (EntryBeforeEntries.entries != listOf(EntryBeforeEntries.ZERO, one)) {
        return "Fail: entryBeforeEntries=${EntryBeforeEntries.entries}"
    }

    val entriesOfEntryNamedEntries = EntryNamedEntries.Companion.entries.map { it.number }
    if (entriesOfEntryNamedEntries != listOf(0, 1)) return "Fail: entryNamedEntries=$entriesOfEntryNamedEntries"

    val payload: PayloadCase = PayloadCase.CODE
    val payloadMatch = when (payload) {
        PayloadCase.TEXT -> 0
        PayloadCase.CODE -> 1
        else -> -1
    }
    if (payloadMatch != 1) return "Fail: payloadMatch=$payloadMatch"

    val collidingPayload: CollidingPayloadCase = CollidingPayloadCase.ELSE
    val collidingPayloadMatch = when (collidingPayload) {
        CollidingPayloadCase.ELSE -> 0
        CollidingPayloadCase.ELSE_ -> 1
        else -> -1
    }
    if (collidingPayloadMatch != 0) return "Fail: collidingPayloadMatch=$collidingPayloadMatch"

    return "OK"
}
