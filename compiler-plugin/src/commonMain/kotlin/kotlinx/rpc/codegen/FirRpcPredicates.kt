/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.codegen

import kotlinx.rpc.codegen.common.ProtoClassId
import kotlinx.rpc.codegen.common.RpcClassId
import org.jetbrains.kotlin.fir.extensions.predicate.DeclarationPredicate

object FirRpcPredicates {
    internal val rpcMeta = DeclarationPredicate.create {
        metaAnnotated(RpcClassId.rpcMetaAnnotation.asSingleFqName(), includeItself = true)
    }

    internal val krpc = DeclarationPredicate.create {
        metaAnnotated(RpcClassId.krpcAnnotation.asSingleFqName(), includeItself = true)
    }

    internal val grpc = DeclarationPredicate.create {
        metaAnnotated(RpcClassId.grpcAnnotation.asSingleFqName(), includeItself = true)
    }

    internal val withMarshaller = DeclarationPredicate.create {
        annotated(RpcClassId.withGrpcMarshallerAnnotation.asSingleFqName())
    }

    internal val generatedProtoMessage = DeclarationPredicate.create {
        annotated(ProtoClassId.protoMessageAnnotation.asSingleFqName())
    }

    internal val generatedProtoEnum = DeclarationPredicate.create {
        annotated(ProtoClassId.protoEnumAnnotation.asSingleFqName())
    }

    internal val generatedProtoOneOfCase = DeclarationPredicate.create {
        annotated(ProtoClassId.protoOneOfCaseAnnotation.asSingleFqName())
    }

    internal val generatedProtoOneOfs = DeclarationPredicate.create {
        annotated(ProtoClassId.protoOneOfsAnnotation.asSingleFqName())
    }
}
