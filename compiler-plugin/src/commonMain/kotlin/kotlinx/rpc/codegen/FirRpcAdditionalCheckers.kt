/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.codegen

import kotlinx.rpc.codegen.checkers.FirRpcDeclarationCheckers
import org.jetbrains.kotlin.fir.FirSession
import org.jetbrains.kotlin.fir.analysis.checkers.declaration.DeclarationCheckers
import org.jetbrains.kotlin.fir.analysis.extensions.FirAdditionalCheckersExtension
import org.jetbrains.kotlin.fir.extensions.FirDeclarationPredicateRegistrar

class FirRpcAdditionalCheckers(
    session: FirSession,
) : FirAdditionalCheckersExtension(session) {
    override fun FirDeclarationPredicateRegistrar.registerPredicates() {
        register(FirRpcPredicates.krpc)
        register(FirRpcPredicates.grpc)
        register(FirRpcPredicates.rpcMeta)
        register(FirRpcPredicates.withMarshaller)
        register(FirRpcPredicates.generatedProtoMessage)
    }

    override val declarationCheckers: DeclarationCheckers = FirRpcDeclarationCheckers()
}
