/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

@file:Suppress("StructuralWrap")

package kotlinx.rpc.codegen.checkers.diagnostics

import org.jetbrains.kotlin.diagnostics.rendering.BaseDiagnosticRendererFactory
import org.jetbrains.kotlin.fir.symbols.FirBasedSymbol
import org.jetbrains.kotlin.fir.types.ConeKotlinType
import org.jetbrains.kotlin.name.Name

object FirRpcDiagnostics : RpcKtDiagnosticsContainer() {
    val WRONG_RPC_ANNOTATION_TARGET by error1VS<ConeKotlinType>()
    val CHECKED_ANNOTATION_VIOLATION by error3VS<Int, ConeKotlinType, FirBasedSymbol<*>>()
    val NON_SUSPENDING_REQUEST_WITHOUT_STREAMING_RETURN_TYPE by error0VS()
    val AD_HOC_POLYMORPHISM_IN_RPC_SERVICE by error2VS<Int, Name>()
    val TYPE_PARAMETERS_IN_RPC_FUNCTION by typeParametersListError0VS()
    val TYPE_PARAMETERS_IN_RPC_INTERFACE by typeParametersListError0VS()

    override fun getRendererFactoryVs(): BaseDiagnosticRendererFactory {
        return RpcDiagnosticRendererFactory
    }
}

object FirRpcStrictModeDiagnostics : RpcKtDiagnosticsContainer() {
    val STATE_FLOW_IN_RPC_SERVICE by error0VS()
    val SHARED_FLOW_IN_RPC_SERVICE by error0VS()
    val NESTED_STREAMING_IN_RPC_SERVICE by error0VS()
    val SUSPENDING_SERVER_STREAMING_IN_RPC_SERVICE by error0VS()
    val NON_TOP_LEVEL_SERVER_STREAMING_IN_RPC_SERVICE by error0VS()
    val FIELD_IN_RPC_SERVICE by error0VS()

    override fun getRendererFactoryVs(): BaseDiagnosticRendererFactory {
        return RpcStrictModeDiagnosticRendererFactory
    }
}
