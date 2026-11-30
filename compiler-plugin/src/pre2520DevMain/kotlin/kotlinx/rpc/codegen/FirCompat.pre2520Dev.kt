/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.codegen

import kotlinx.rpc.codegen.checkers.diagnostics.FirRpcDiagnostics
import org.jetbrains.kotlin.AbstractKtSourceElement
import org.jetbrains.kotlin.diagnostics.DiagnosticContext
import org.jetbrains.kotlin.diagnostics.DiagnosticFactory0DelegateProvider
import org.jetbrains.kotlin.diagnostics.DiagnosticReporter
import org.jetbrains.kotlin.diagnostics.KtDiagnosticFactory0
import org.jetbrains.kotlin.diagnostics.SourceElementPositioningStrategies
import org.jetbrains.kotlin.diagnostics.error0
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

context(context: DiagnosticContext)
internal actual fun DiagnosticReporter.reportOnValueArgumentsCompat(source: AbstractKtSourceElement?, factory: KtDiagnosticFactory0) {
    reportOn(source, factory, positioningStrategy = SourceElementPositioningStrategies.VALUE_ARGUMENTS_LIST)
}
