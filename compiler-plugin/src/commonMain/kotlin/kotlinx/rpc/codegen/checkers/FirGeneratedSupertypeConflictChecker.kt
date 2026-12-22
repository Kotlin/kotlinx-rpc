/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.codegen.checkers

import kotlinx.rpc.codegen.FirRpcPredicates
import kotlinx.rpc.codegen.checkers.diagnostics.FirRpcDiagnostics
import kotlinx.rpc.codegen.common.RpcClassId
import org.jetbrains.kotlin.diagnostics.DiagnosticReporter
import org.jetbrains.kotlin.diagnostics.reportOn
import org.jetbrains.kotlin.fir.FirSession
import org.jetbrains.kotlin.fir.analysis.checkers.MppCheckerKind
import org.jetbrains.kotlin.fir.analysis.checkers.context.CheckerContext
import org.jetbrains.kotlin.fir.analysis.checkers.declaration.FirRegularClassChecker
import org.jetbrains.kotlin.fir.declarations.FirRegularClass
import org.jetbrains.kotlin.fir.declarations.utils.isInterface
import org.jetbrains.kotlin.fir.extensions.predicateBasedProvider
import org.jetbrains.kotlin.fir.resolve.defaultType
import org.jetbrains.kotlin.fir.resolve.getSuperTypes
import org.jetbrains.kotlin.fir.resolve.toClassSymbol
import org.jetbrains.kotlin.fir.symbols.impl.FirClassSymbol
import org.jetbrains.kotlin.fir.types.ConeKotlinType
import org.jetbrains.kotlin.fir.types.classId
import org.jetbrains.kotlin.fir.types.coneType
import org.jetbrains.kotlin.fir.types.type
import org.jetbrains.kotlin.name.ClassId

class FirGeneratedSupertypeConflictChecker : FirRegularClassChecker(MppCheckerKind.Common) {
    context(context: CheckerContext, reporter: DiagnosticReporter)
    override fun check(declaration: FirRegularClass) {
        val predicateProvider = context.session.predicateBasedProvider

        if (declaration.isInterface && predicateProvider.matches(FirRpcPredicates.rpcMeta, declaration)) {
            reportConflicts(declaration, RpcClassId.rpcService, "an RPC annotation")
        }

        if (predicateProvider.matches(FirRpcPredicates.withMarshaller, declaration)) {
            reportConflicts(declaration, RpcClassId.hasGrpcMarshaller, "a gRPC marshaller")
        }
    }

    context(context: CheckerContext, reporter: DiagnosticReporter)
    private fun reportConflicts(declaration: FirRegularClass, generatedSupertype: ClassId, sharedFeature: String) {
        declaration.superTypeRefs.forEach { superTypeRef ->
            val conflictingType = superTypeRef.coneType.toClassSymbol()
                ?.findSelfTypeOf(generatedSupertype, context.session)
                ?: return@forEach

            reporter.reportOn(
                source = superTypeRef.source,
                factory = FirRpcDiagnostics.CONFLICTING_GENERATED_SUPERTYPES,
                a = declaration.symbol.defaultType(),
                b = conflictingType,
                c = sharedFeature,
            )
        }
    }

    private fun FirClassSymbol<*>.findSelfTypeOf(generatedSupertype: ClassId, session: FirSession): ConeKotlinType? {
        return getSuperTypes(session, recursive = true, lookupInterfaces = true, substituteSuperTypes = true)
            .find { it.classId == generatedSupertype }
            ?.typeArguments?.last()?.type
    }
}
