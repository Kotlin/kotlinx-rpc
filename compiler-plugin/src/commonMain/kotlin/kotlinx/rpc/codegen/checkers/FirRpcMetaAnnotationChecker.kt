/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.codegen.checkers

import kotlinx.rpc.codegen.checkers.diagnostics.FirRpcDiagnostics
import kotlinx.rpc.codegen.common.RpcClassId
import kotlinx.rpc.codegen.isRpcMetaOnNestedClassSupported
import org.jetbrains.kotlin.diagnostics.DiagnosticReporter
import org.jetbrains.kotlin.diagnostics.reportOn
import org.jetbrains.kotlin.fir.analysis.checkers.MppCheckerKind
import org.jetbrains.kotlin.fir.analysis.checkers.context.CheckerContext
import org.jetbrains.kotlin.fir.analysis.checkers.declaration.FirRegularClassChecker
import org.jetbrains.kotlin.fir.declarations.FirRegularClass
import org.jetbrains.kotlin.fir.declarations.getAnnotationByClassId

class FirRpcMetaAnnotationChecker : FirRegularClassChecker(MppCheckerKind.Common) {
    context(context: CheckerContext, reporter: DiagnosticReporter)
    override fun check(declaration: FirRegularClass) {
        if (isRpcMetaOnNestedClassSupported || !declaration.symbol.classId.isNestedClass) {
            return
        }

        val rpcMeta = declaration.getAnnotationByClassId(RpcClassId.rpcMetaAnnotation, context.session) ?: return
        reporter.reportOn(
            source = rpcMeta.source,
            factory = FirRpcDiagnostics.KOTLIN_VERSION_TOO_LOW,
            a = "@RpcMeta on a nested annotation class",
            b = "2.5.20",
        )
    }
}
