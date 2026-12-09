/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.codegen.checkers.diagnostics

//##csm RpcKtDiagnosticsContainer.kt-imports
//##csm specific=[2.0.0...2.2.10]
import org.jetbrains.kotlin.diagnostics.rendering.RootDiagnosticRendererFactory
//##csm /specific
//##csm /RpcKtDiagnosticsContainer.kt-imports

//##csm DiagnosticFactories.kt-imports
//##csm specific=[2.5.20...2.*]
import org.jetbrains.kotlin.diagnostics.PositioningStrategyKinds
//##csm /specific
//##csm default
import org.jetbrains.kotlin.diagnostics.SourceElementPositioningStrategies
import org.jetbrains.kotlin.psi.KtElement
//##csm /default
//##csm /DiagnosticFactories.kt-imports
import org.jetbrains.kotlin.diagnostics.error0
import org.jetbrains.kotlin.diagnostics.error1
import org.jetbrains.kotlin.diagnostics.error2
import org.jetbrains.kotlin.diagnostics.error3

//##csm RpcKtDiagnosticsContainer
//##csm specific=[2.0.0...2.2.10]
abstract class RpcKtDiagnosticsContainer : RpcKtDiagnosticsContainerCore
//##csm /specific
//##csm default
import org.jetbrains.kotlin.diagnostics.KtDiagnosticsContainer
import org.jetbrains.kotlin.diagnostics.rendering.BaseDiagnosticRendererFactory

abstract class RpcKtDiagnosticsContainer : KtDiagnosticsContainer(), RpcKtDiagnosticsContainerCore {
    override fun getRendererFactory(): BaseDiagnosticRendererFactory {
        return getRendererFactoryVs()
    }
}
//##csm /default
//##csm /RpcKtDiagnosticsContainer

//##csm DiagnosticFactories
//##csm specific=[2.5.20...2.*]
internal fun RpcKtDiagnosticsContainer.error0VS() = error0()

internal fun <A> RpcKtDiagnosticsContainer.error1VS() = error1<A>()

internal fun <A, B> RpcKtDiagnosticsContainer.error2VS() = error2<A, B>()

internal fun <A, B, C> RpcKtDiagnosticsContainer.error3VS() = error3<A, B, C>()

internal fun RpcKtDiagnosticsContainer.typeParametersListError0VS() =
    error0(PositioningStrategyKinds.TYPE_PARAMETERS_LIST)
//##csm /specific
//##csm default
// ###########################################################################
// ###                     BIG WARNING, LISTEN CLOSELY!                    ###
// # Do NOT use `PsiElement` for `error0` or any other function              #
// # Instead use KtElement, otherwise problems in IDE and in tests may arise #
// ###########################################################################

internal fun RpcKtDiagnosticsContainer.error0VS() = error0<KtElement>()

internal fun <A> RpcKtDiagnosticsContainer.error1VS() = error1<KtElement, A>()

internal fun <A, B> RpcKtDiagnosticsContainer.error2VS() = error2<KtElement, A, B>()

internal fun <A, B, C> RpcKtDiagnosticsContainer.error3VS() = error3<KtElement, A, B, C>()

internal fun RpcKtDiagnosticsContainer.typeParametersListError0VS() =
    error0<KtElement>(SourceElementPositioningStrategies.TYPE_PARAMETERS_LIST)
//##csm /default
//##csm /DiagnosticFactories

// Automatically done for later versions
fun registerDiagnosticRendererFactories() {
//##csm registerDiagnosticRendererFactories
//##csm specific=[2.0.0...2.2.10]
    RootDiagnosticRendererFactory.registerFactory(FirRpcDiagnostics.getRendererFactoryVs())
    RootDiagnosticRendererFactory.registerFactory(FirRpcStrictModeDiagnostics.getRendererFactoryVs())
//##csm /specific
//##csm /registerDiagnosticRendererFactories
}
