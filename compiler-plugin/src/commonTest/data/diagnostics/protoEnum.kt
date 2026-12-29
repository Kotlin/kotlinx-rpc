/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

// RUN_PIPELINE_TILL: FRONTEND

// MODULE: lib
@file:OptIn(InternalRpcApi::class)

package test.proto_enum

import kotlinx.protobuf.internal.GeneratedProtoEnum
import kotlinx.protobuf.internal.GeneratedProtoOneOfCase
import kotlinx.rpc.internal.utils.InternalRpcApi

@GeneratedProtoEnum(exhaustive = false)
sealed class ClosedNonExhaustive(open val number: Int) {
    data object ZERO : ClosedNonExhaustive(number = 0)
    data object ONE : ClosedNonExhaustive(number = 1)
}

@GeneratedProtoEnum(exhaustive = false)
sealed class OpenNonExhaustive(open val number: Int) {
    data object ZERO : OpenNonExhaustive(number = 0)
    data object ONE : OpenNonExhaustive(number = 1)

    companion object {
        fun UNRECOGNIZED(number: Int): OpenNonExhaustive = OpenNonExhaustive.UNRECOGNIZED(number)
    }
}

@GeneratedProtoEnum
sealed class ClosedExhaustive(open val number: Int) {
    data object ZERO : ClosedExhaustive(number = 0)
    data object ONE : ClosedExhaustive(number = 1)
}

@GeneratedProtoEnum(exhaustive = true)
sealed class OpenExhaustive(open val number: Int) {
    data object ZERO : OpenExhaustive(number = 0)
    data object ONE : OpenExhaustive(number = 1)
    data class UNRECOGNIZED(override val number: Int) : OpenExhaustive(number)
}

@GeneratedProtoOneOfCase(exhaustive = false)
sealed class OneOfCaseNonExhaustive {
    data object TEXT : OneOfCaseNonExhaustive()
    data object CODE : OneOfCaseNonExhaustive()
}

@GeneratedProtoOneOfCase
sealed class OneOfCaseExhaustive {
    data object TEXT : OneOfCaseExhaustive()
    data object CODE : OneOfCaseExhaustive()
}

// MODULE: main(lib)
@file:OptIn(InternalRpcApi::class)

package test.consumer

import kotlinx.protobuf.internal.GeneratedProtoEnum
import kotlinx.protobuf.internal.GeneratedProtoOneOfCase
import kotlinx.rpc.internal.utils.InternalRpcApi
import test.proto_enum.ClosedExhaustive
import test.proto_enum.ClosedNonExhaustive
import test.proto_enum.OneOfCaseExhaustive
import test.proto_enum.OneOfCaseNonExhaustive
import test.proto_enum.OpenExhaustive
import test.proto_enum.OpenNonExhaustive

@GeneratedProtoEnum(exhaustive = false)
sealed class LocalClosedNonExhaustive(open val number: Int) {
    data object ZERO : LocalClosedNonExhaustive(number = 0)
    data object ONE : LocalClosedNonExhaustive(number = 1)
}

@GeneratedProtoEnum(exhaustive = false)
sealed class LocalOpenNonExhaustive(open val number: Int) {
    data object ZERO : LocalOpenNonExhaustive(number = 0)
    data object ONE : LocalOpenNonExhaustive(number = 1)

    companion object {
        fun UNRECOGNIZED(number: Int): LocalOpenNonExhaustive = LocalOpenNonExhaustive.UNRECOGNIZED(number)
    }
}

@GeneratedProtoOneOfCase(exhaustive = false)
sealed class LocalOneOfCaseNonExhaustive {
    data object TEXT : LocalOneOfCaseNonExhaustive()
    data object CODE : LocalOneOfCaseNonExhaustive()
}

fun sameModuleClosedNonExhaustive(value: LocalClosedNonExhaustive): Int = <!NO_ELSE_IN_WHEN!>when<!> (value) {
    LocalClosedNonExhaustive.ZERO -> 0
    LocalClosedNonExhaustive.ONE -> 1
}

fun sameModuleOpenNonExhaustive(value: LocalOpenNonExhaustive): Int = <!NO_ELSE_IN_WHEN!>when<!> (value) {
    LocalOpenNonExhaustive.ZERO -> 0
    LocalOpenNonExhaustive.ONE -> 1
}

fun sameModuleOneOfCaseNonExhaustive(value: LocalOneOfCaseNonExhaustive?): Int = <!NO_ELSE_IN_WHEN!>when<!> (value) {
    LocalOneOfCaseNonExhaustive.TEXT -> 0
    LocalOneOfCaseNonExhaustive.CODE -> 1
    null -> 2
}

fun crossModuleClosedNonExhaustive(value: ClosedNonExhaustive): Int = <!NO_ELSE_IN_WHEN!>when<!> (value) {
    ClosedNonExhaustive.ZERO -> 0
    ClosedNonExhaustive.ONE -> 1
}

fun crossModuleOpenNonExhaustive(value: OpenNonExhaustive): Int = <!NO_ELSE_IN_WHEN!>when<!> (value) {
    OpenNonExhaustive.ZERO -> 0
    OpenNonExhaustive.ONE -> 1
}

fun crossModuleOneOfCaseNonExhaustive(value: OneOfCaseNonExhaustive?): Int = <!NO_ELSE_IN_WHEN!>when<!> (value) {
    OneOfCaseNonExhaustive.TEXT -> 0
    OneOfCaseNonExhaustive.CODE -> 1
    null -> 2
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

fun crossModuleOneOfCaseNonExhaustiveWithElse(value: OneOfCaseNonExhaustive?): Int = when (value) {
    OneOfCaseNonExhaustive.TEXT -> 0
    OneOfCaseNonExhaustive.CODE -> 1
    null -> 2
    else -> 3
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

fun crossModuleOneOfCaseExhaustive(value: OneOfCaseExhaustive?): Int = when (value) {
    OneOfCaseExhaustive.TEXT -> 0
    OneOfCaseExhaustive.CODE -> 1
    null -> 2
}

fun publicUnrecognizedFactoryIsCallable(): OpenNonExhaustive = OpenNonExhaustive.UNRECOGNIZED(42)

fun sameModuleEntries(): List<LocalClosedNonExhaustive> = LocalClosedNonExhaustive.entries

fun crossModuleEntries(): List<ClosedExhaustive> = ClosedExhaustive.entries

/* GENERATED_FIR_TAGS: annotationUseSiteTargetFile, classDeclaration, classReference, companionObject, data,
equalityExpression, functionDeclaration, integerLiteral, isExpression, nestedClass, nullableType, objectDeclaration,
override, primaryConstructor, propertyDeclaration, sealed, smartcast, whenExpression, whenWithSubject */
