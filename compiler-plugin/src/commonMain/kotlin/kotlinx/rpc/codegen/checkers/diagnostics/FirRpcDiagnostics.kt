/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

@file:Suppress("StructuralWrap")

package kotlinx.rpc.codegen.checkers.diagnostics

import org.jetbrains.kotlin.diagnostics.KtDiagnosticsContainer
import org.jetbrains.kotlin.diagnostics.SourceElementPositioningStrategies
import org.jetbrains.kotlin.diagnostics.error0
import org.jetbrains.kotlin.diagnostics.error1
import org.jetbrains.kotlin.diagnostics.error2
import org.jetbrains.kotlin.diagnostics.error3
import org.jetbrains.kotlin.diagnostics.rendering.BaseDiagnosticRendererFactory
import org.jetbrains.kotlin.fir.symbols.FirBasedSymbol
import org.jetbrains.kotlin.fir.types.ConeClassLikeType
import org.jetbrains.kotlin.fir.types.ConeKotlinType
import org.jetbrains.kotlin.name.Name
import org.jetbrains.kotlin.psi.KtElement

// ###########################################################################
// ###                     BIG WARNING, LISTEN CLOSELY!                    ###
// # Do NOT use `PsiElement` for `error0` or any other function              #
// # Instead use KtElement, otherwise problems in IDE and in tests may arise #
// ###########################################################################

object FirRpcDiagnostics : KtDiagnosticsContainer() {
    val WRONG_RPC_ANNOTATION_TARGET by error1<KtElement, ConeKotlinType>()
    val CHECKED_ANNOTATION_VIOLATION by error3<KtElement, Int, ConeKotlinType, FirBasedSymbol<*>>()
    val NON_SUSPENDING_REQUEST_WITHOUT_STREAMING_RETURN_TYPE by error0<KtElement>()
    val AD_HOC_POLYMORPHISM_IN_RPC_SERVICE by error2<KtElement, Int, Name>()
    val TYPE_PARAMETERS_IN_RPC_FUNCTION by error0<KtElement>(SourceElementPositioningStrategies.TYPE_PARAMETERS_LIST)
    val TYPE_PARAMETERS_IN_RPC_INTERFACE by error0<KtElement>(SourceElementPositioningStrategies.TYPE_PARAMETERS_LIST)
    val MULTIPLE_RPC_META_ANNOTATIONS_ON_INTERFACE by error0<KtElement>()

    override fun getRendererFactory(): BaseDiagnosticRendererFactory {
        return RpcDiagnosticRendererFactory
    }
}

object FirRpcStrictModeDiagnostics : KtDiagnosticsContainer() {
    val STATE_FLOW_IN_RPC_SERVICE by error0<KtElement>()
    val SHARED_FLOW_IN_RPC_SERVICE by error0<KtElement>()
    val NESTED_STREAMING_IN_RPC_SERVICE by error0<KtElement>()
    val SUSPENDING_SERVER_STREAMING_IN_RPC_SERVICE by error0<KtElement>()
    val NON_TOP_LEVEL_SERVER_STREAMING_IN_RPC_SERVICE by error0<KtElement>()
    val FIELD_IN_RPC_SERVICE by error0<KtElement>()

    override fun getRendererFactory(): BaseDiagnosticRendererFactory {
        return RpcStrictModeDiagnosticRendererFactory
    }
}

object FirGrpcDiagnostics : KtDiagnosticsContainer() {
    val WRONG_PROTO_PACKAGE_VALUE by error0<KtElement>()
    val WRONG_PROTO_METHOD_NAME_VALUE by error0<KtElement>()
    val WRONG_SAFE_IDEMPOTENT_COMBINATION by error0<KtElement>()
    val NULLABLE_PARAMETER_IN_GRPC_SERVICE by error0<KtElement>()
    val NULLABLE_RETURN_TYPE_IN_GRPC_SERVICE by error0<KtElement>()
    val NON_TOP_LEVEL_CLIENT_STREAMING_IN_RPC_SERVICE by error0<KtElement>()
    val MULTIPLE_PARAMETERS_IN_GRPC_SERVICE by error0<KtElement>()
    val NOT_AN_OBJECT_REFERENCE_IN_WITH_MARSHALLER_ANNOTATION by error0<KtElement>()
    val MARSHALLER_TYPE_MISMATCH by error2<KtElement, ConeClassLikeType, ConeKotlinType>()

    override fun getRendererFactory(): BaseDiagnosticRendererFactory {
        return GrpcDiagnosticRendererFactory
    }
}

object FirProtoDiagnostics : KtDiagnosticsContainer() {
    val PROTO_MESSAGE_IS_GENERATED_ONLY by error0<KtElement>()

    override fun getRendererFactory(): BaseDiagnosticRendererFactory {
        return ProtoDiagnosticRendererFactory
    }

}
