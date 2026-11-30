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
import org.jetbrains.kotlin.diagnostics.SourceElementPositioningStrategies
import org.jetbrains.kotlin.diagnostics.error0
import org.jetbrains.kotlin.diagnostics.error1
import org.jetbrains.kotlin.diagnostics.error2
import org.jetbrains.kotlin.diagnostics.error3
import org.jetbrains.kotlin.diagnostics.reportOn
import org.jetbrains.kotlin.fir.FirSession
import org.jetbrains.kotlin.fir.resolve.fullyExpandedType
import org.jetbrains.kotlin.fir.types.ConeClassLikeType
import org.jetbrains.kotlin.name.ClassId
import org.jetbrains.kotlin.psi.KtElement

internal actual fun ConeClassLikeType.fullyExpandedClassIdCompat(session: FirSession): ClassId? {
    return fullyExpandedType(session).lookupTag.classId
}

internal actual fun FirRpcDiagnostics.typeParameterError(): DiagnosticFactory0DelegateProvider
  = error0<KtElement>(SourceElementPositioningStrategies.TYPE_PARAMETERS_LIST)

internal actual fun KtDiagnosticsContainer.error0Compat(): DiagnosticFactory0DelegateProvider
  = error0<KtElement>()

internal actual fun <A> KtDiagnosticsContainer.error1Compat(): DiagnosticFactory1DelegateProvider<A>
  = error1<KtElement, A>()

internal actual fun <A, B> KtDiagnosticsContainer.error2Compat(): DiagnosticFactory2DelegateProvider<A, B>
  = error2<KtElement, A, B>()

internal actual fun <A, B, C> KtDiagnosticsContainer.error3Compat(): DiagnosticFactory3DelegateProvider<A, B, C>
  = error3<KtElement, A, B, C>()

context(context: DiagnosticContext)
internal actual fun DiagnosticReporter.reportOnValueArgumentsCompat(source: AbstractKtSourceElement?, factory: KtDiagnosticFactory0) {
    reportOn(source, factory, positioningStrategy = SourceElementPositioningStrategies.VALUE_ARGUMENTS_LIST)
}
