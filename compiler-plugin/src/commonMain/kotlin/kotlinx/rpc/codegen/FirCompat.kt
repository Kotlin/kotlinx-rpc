/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.codegen

import kotlinx.rpc.codegen.checkers.diagnostics.FirRpcDiagnostics
import org.jetbrains.kotlin.AbstractKtSourceElement
import org.jetbrains.kotlin.diagnostics.DiagnosticContext
import org.jetbrains.kotlin.diagnostics.DiagnosticFactory0DelegateProvider
import org.jetbrains.kotlin.diagnostics.DiagnosticFactory1DelegateProvider
import org.jetbrains.kotlin.diagnostics.DiagnosticFactory2DelegateProvider
import org.jetbrains.kotlin.diagnostics.DiagnosticFactory3DelegateProvider
import org.jetbrains.kotlin.diagnostics.DiagnosticReporter
import org.jetbrains.kotlin.diagnostics.KtDiagnosticFactory0
import org.jetbrains.kotlin.diagnostics.KtDiagnosticsContainer
import org.jetbrains.kotlin.KtSourceElement
import org.jetbrains.kotlin.fir.FirSession
import org.jetbrains.kotlin.fir.expressions.FirAnnotation
import org.jetbrains.kotlin.fir.symbols.impl.FirRegularClassSymbol
import org.jetbrains.kotlin.fir.types.ConeClassLikeType
import org.jetbrains.kotlin.fir.types.ConeKotlinType
import org.jetbrains.kotlin.name.ClassId
import org.jetbrains.kotlin.name.Name

/**
 * @param session Kotlin versions from 2.4.0 ignore it.
 */
internal expect fun FirAnnotation.getKClassArgumentCompat(name: Name, session: FirSession): ConeKotlinType?

/**
 * @param session Kotlin versions from 2.4.0 ignore it.
 */
internal expect fun FirAnnotation.getBooleanArgumentCompat(name: Name, session: FirSession): Boolean?

/**
 * @param session Kotlin versions from 2.4.0 ignore it.
 */
internal expect fun FirAnnotation.getStringArgumentCompat(name: Name, session: FirSession): String?

internal expect fun ConeClassLikeType.fullyExpandedClassIdCompat(session: FirSession): ClassId?

internal expect fun FirRpcDiagnostics.typeParameterError(): DiagnosticFactory0DelegateProvider

internal expect fun KtDiagnosticsContainer.error0Compat(): DiagnosticFactory0DelegateProvider

internal expect fun <A> KtDiagnosticsContainer.error1Compat(): DiagnosticFactory1DelegateProvider<A>

internal expect fun <A, B> KtDiagnosticsContainer.error2Compat(): DiagnosticFactory2DelegateProvider<A, B>

internal expect fun <A, B, C> KtDiagnosticsContainer.error3Compat(): DiagnosticFactory3DelegateProvider<A, B, C>

context(context: DiagnosticContext)
internal expect fun DiagnosticReporter.reportOnValueArgumentsCompat(source: AbstractKtSourceElement?, factory: KtDiagnosticFactory0)

internal expect val isRpcMetaOnNestedClassSupported: Boolean

internal expect fun FirRegularClassSymbol.typeFromQualifierPartsCompat(
    qualifierNames: List<Name>,
    source: KtSourceElement,
    session: FirSession,
): ConeKotlinType?
