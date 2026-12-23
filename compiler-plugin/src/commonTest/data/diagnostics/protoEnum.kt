/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

// RUN_PIPELINE_TILL: FRONTEND

// MODULE: lib
@file:OptIn(InternalRpcApi::class)

package test.proto_enum

import kotlinx.protobuf.internal.GeneratedProtoEnum
import kotlinx.rpc.internal.utils.InternalRpcApi

@GeneratedProtoEnum(exhaustive = false)
sealed class ClosedNonExhaustive(open val number: Int) {
    data object ZERO : ClosedNonExhaustive(number = 0)
    data object ONE : ClosedNonExhaustive(number = 1)

    companion object {
        val entries: List<ClosedNonExhaustive> by lazy { listOf(ZERO, ONE) }
    }
}

@GeneratedProtoEnum(exhaustive = false)
sealed class OpenNonExhaustive(open val number: Int) {
    data object ZERO : OpenNonExhaustive(number = 0)
    data object ONE : OpenNonExhaustive(number = 1)

    companion object {
        val entries: List<OpenNonExhaustive> by lazy { listOf(ZERO, ONE) }

        fun UNRECOGNIZED(number: Int): OpenNonExhaustive = OpenNonExhaustive.UNRECOGNIZED(number)
    }
}

@GeneratedProtoEnum
sealed class ClosedExhaustive(open val number: Int) {
    data object ZERO : ClosedExhaustive(number = 0)
    data object ONE : ClosedExhaustive(number = 1)

    companion object {
        val entries: List<ClosedExhaustive> by lazy { listOf(ZERO, ONE) }
    }
}

@GeneratedProtoEnum(exhaustive = true)
sealed class OpenExhaustive(open val number: Int) {
    data object ZERO : OpenExhaustive(number = 0)
    data object ONE : OpenExhaustive(number = 1)
    data class UNRECOGNIZED(override val number: Int) : OpenExhaustive(number)

    companion object {
        val entries: List<OpenExhaustive> by lazy { listOf(ZERO, ONE) }
    }
}

// MODULE: main(lib)
@file:OptIn(InternalRpcApi::class)

package test.consumer

import kotlinx.protobuf.internal.GeneratedProtoEnum
import kotlinx.rpc.internal.utils.InternalRpcApi
import test.proto_enum.ClosedExhaustive
import test.proto_enum.ClosedNonExhaustive
import test.proto_enum.OpenExhaustive
import test.proto_enum.OpenNonExhaustive

@GeneratedProtoEnum(exhaustive = false)
sealed class LocalClosedNonExhaustive(open val number: Int) {
    data object ZERO : LocalClosedNonExhaustive(number = 0)
    data object ONE : LocalClosedNonExhaustive(number = 1)

    companion object {
        val entries: List<LocalClosedNonExhaustive> by lazy { listOf(ZERO, ONE) }
    }
}

@GeneratedProtoEnum(exhaustive = false)
sealed class LocalOpenNonExhaustive(open val number: Int) {
    data object ZERO : LocalOpenNonExhaustive(number = 0)
    data object ONE : LocalOpenNonExhaustive(number = 1)

    companion object {
        val entries: List<LocalOpenNonExhaustive> by lazy { listOf(ZERO, ONE) }

        fun UNRECOGNIZED(number: Int): LocalOpenNonExhaustive = LocalOpenNonExhaustive.UNRECOGNIZED(number)
    }
}

fun sameModuleClosedNonExhaustive(value: LocalClosedNonExhaustive): Int = <!NO_ELSE_IN_WHEN!>when<!> (value) {
    LocalClosedNonExhaustive.ZERO -> 0
    LocalClosedNonExhaustive.ONE -> 1
}

fun sameModuleOpenNonExhaustive(value: LocalOpenNonExhaustive): Int = <!NO_ELSE_IN_WHEN!>when<!> (value) {
    LocalOpenNonExhaustive.ZERO -> 0
    LocalOpenNonExhaustive.ONE -> 1
}

fun crossModuleClosedNonExhaustive(value: ClosedNonExhaustive): Int = <!NO_ELSE_IN_WHEN!>when<!> (value) {
    ClosedNonExhaustive.ZERO -> 0
    ClosedNonExhaustive.ONE -> 1
}

fun crossModuleOpenNonExhaustive(value: OpenNonExhaustive): Int = <!NO_ELSE_IN_WHEN!>when<!> (value) {
    OpenNonExhaustive.ZERO -> 0
    OpenNonExhaustive.ONE -> 1
}

fun crossModuleClosedNonExhaustiveWithElse(value: ClosedNonExhaustive): Int = when (value) {
    ClosedNonExhaustive.ZERO -> 0
    ClosedNonExhaustive.ONE -> 1
    else -> value.number
}

fun crossModuleOpenNonExhaustiveWithElse(value: OpenNonExhaustive): Int = when (value) {
    OpenNonExhaustive.ZERO -> 0
    OpenNonExhaustive.ONE -> 1
    else -> value.number
}

fun crossModuleClosedExhaustive(value: ClosedExhaustive): Int = when (value) {
    ClosedExhaustive.ZERO -> 0
    ClosedExhaustive.ONE -> 1
}

fun crossModuleOpenExhaustive(value: OpenExhaustive): Int = when (value) {
    OpenExhaustive.ZERO -> 0
    OpenExhaustive.ONE -> 1
    is OpenExhaustive.UNRECOGNIZED -> value.number
}

fun publicUnrecognizedFactoryIsCallable(): OpenNonExhaustive = OpenNonExhaustive.UNRECOGNIZED(42)

/* GENERATED_FIR_TAGS: annotationUseSiteTargetFile, classDeclaration, classReference, companionObject, data,
equalityExpression, functionDeclaration, integerLiteral, isExpression, lambdaLiteral, nestedClass, objectDeclaration,
override, primaryConstructor, propertyDeclaration, propertyDelegate, sealed, smartcast, whenExpression, whenWithSubject */
