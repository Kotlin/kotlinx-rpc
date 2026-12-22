/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

@file:Suppress("StructuralWrap")

package kotlinx.rpc.codegen.checkers.diagnostics

import kotlinx.rpc.codegen.error0Compat
import kotlinx.rpc.codegen.error1Compat
import kotlinx.rpc.codegen.error2Compat
import kotlinx.rpc.codegen.error3Compat
import kotlinx.rpc.codegen.typeParameterError
import org.jetbrains.kotlin.diagnostics.KtDiagnosticsContainer
import org.jetbrains.kotlin.diagnostics.rendering.BaseDiagnosticRendererFactory
import org.jetbrains.kotlin.fir.types.ConeClassLikeType
import org.jetbrains.kotlin.fir.types.ConeKotlinType
import org.jetbrains.kotlin.name.Name

object FirRpcDiagnostics : KtDiagnosticsContainer() {
    val WRONG_RPC_ANNOTATION_TARGET by error1Compat<ConeKotlinType>()
    val NON_SUSPENDING_REQUEST_WITHOUT_STREAMING_RETURN_TYPE by error0Compat()
    val AD_HOC_POLYMORPHISM_IN_RPC_SERVICE by error2Compat<Int, Name>()
    val TYPE_PARAMETERS_IN_RPC_FUNCTION by typeParameterError()
    val TYPE_PARAMETERS_IN_RPC_INTERFACE by typeParameterError()
    val MULTIPLE_RPC_META_ANNOTATIONS_ON_INTERFACE by error0Compat()
    val KOTLIN_VERSION_TOO_LOW by error2Compat<String, String>()
    val CONFLICTING_GENERATED_SUPERTYPES by error3Compat<ConeKotlinType, ConeKotlinType, String>()

    override fun getRendererFactory(): BaseDiagnosticRendererFactory {
        return RpcDiagnosticRendererFactory
    }
}

object FirRpcStrictModeDiagnostics : KtDiagnosticsContainer() {
    val STATE_FLOW_IN_RPC_SERVICE by error0Compat()
    val SHARED_FLOW_IN_RPC_SERVICE by error0Compat()
    val NESTED_STREAMING_IN_RPC_SERVICE by error0Compat()
    val SUSPENDING_SERVER_STREAMING_IN_RPC_SERVICE by error0Compat()
    val NON_TOP_LEVEL_SERVER_STREAMING_IN_RPC_SERVICE by error0Compat()
    val FIELD_IN_RPC_SERVICE by error0Compat()

    override fun getRendererFactory(): BaseDiagnosticRendererFactory {
        return RpcStrictModeDiagnosticRendererFactory
    }
}

object FirGrpcDiagnostics : KtDiagnosticsContainer() {
    val WRONG_PROTO_PACKAGE_VALUE by error0Compat()
    val WRONG_PROTO_METHOD_NAME_VALUE by error0Compat()
    val WRONG_SAFE_IDEMPOTENT_COMBINATION by error0Compat()
    val NULLABLE_PARAMETER_IN_GRPC_SERVICE by error0Compat()
    val NULLABLE_RETURN_TYPE_IN_GRPC_SERVICE by error0Compat()
    val NON_TOP_LEVEL_CLIENT_STREAMING_IN_RPC_SERVICE by error0Compat()
    val MULTIPLE_PARAMETERS_IN_GRPC_SERVICE by error0Compat()
    val NOT_AN_OBJECT_REFERENCE_IN_WITH_MARSHALLER_ANNOTATION by error0Compat()
    val MARSHALLER_TYPE_MISMATCH by error2Compat<ConeClassLikeType, ConeKotlinType>()

    override fun getRendererFactory(): BaseDiagnosticRendererFactory {
        return GrpcDiagnosticRendererFactory
    }
}

object FirProtoDiagnostics : KtDiagnosticsContainer() {
    val PROTO_MESSAGE_IS_GENERATED_ONLY by error0Compat()

    override fun getRendererFactory(): BaseDiagnosticRendererFactory {
        return ProtoDiagnosticRendererFactory
    }
}
