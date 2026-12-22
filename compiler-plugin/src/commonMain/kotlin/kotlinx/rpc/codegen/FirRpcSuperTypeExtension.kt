/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.codegen

import kotlinx.rpc.codegen.FirRpcPredicates.generatedProtoMessage
import kotlinx.rpc.codegen.FirRpcPredicates.rpcMeta
import kotlinx.rpc.codegen.FirRpcPredicates.withMarshaller
import kotlinx.rpc.codegen.common.ProtoClassId
import kotlinx.rpc.codegen.common.RpcClassId
import org.jetbrains.kotlin.descriptors.ClassKind
import org.jetbrains.kotlin.fir.FirSession
import org.jetbrains.kotlin.fir.declarations.FirClass
import org.jetbrains.kotlin.fir.declarations.FirClassLikeDeclaration
import org.jetbrains.kotlin.fir.extensions.FirDeclarationPredicateRegistrar
import org.jetbrains.kotlin.fir.extensions.FirSupertypeGenerationExtension
import org.jetbrains.kotlin.fir.extensions.predicateBasedProvider
import org.jetbrains.kotlin.fir.resolve.defaultType
import org.jetbrains.kotlin.fir.types.ConeKotlinType
import org.jetbrains.kotlin.fir.types.FirResolvedTypeRef
import org.jetbrains.kotlin.fir.types.constructClassLikeType

class FirRpcServiceSuperTypeExtension(session: FirSession) : FirSupertypeGenerationExtension(session) {
    override fun needTransformSupertypes(declaration: FirClassLikeDeclaration): Boolean {
        if (declaration !is FirClass || declaration.classKind != ClassKind.INTERFACE) {
            return false
        }

        return session.predicateBasedProvider.matches(rpcMeta, declaration)
    }

    override fun computeAdditionalSupertypes(
        classLikeDeclaration: FirClassLikeDeclaration,
        resolvedSupertypes: List<FirResolvedTypeRef>,
        typeResolver: TypeResolveService,
    ): List<ConeKotlinType> {
        val protocolType = classLikeDeclaration.symbol.rpcAnnotation(session, rpcMeta)?.protocolType(session)
            ?: return emptyList()
        val selfType = classLikeDeclaration.symbol.defaultType()

        return listOf(RpcClassId.rpcService.constructClassLikeType(arrayOf(protocolType, selfType)))
    }

    override fun FirDeclarationPredicateRegistrar.registerPredicates() {
        register(rpcMeta)
    }
}

class FirGrpcMarshallerSuperTypeExtension(session: FirSession) : FirSupertypeGenerationExtension(session) {
    override fun needTransformSupertypes(declaration: FirClassLikeDeclaration): Boolean {
        if (declaration !is FirClass || (declaration.classKind != ClassKind.INTERFACE && declaration.classKind != ClassKind.CLASS && declaration.classKind != ClassKind.OBJECT)) {
            return false
        }

        return session.predicateBasedProvider.matches(withMarshaller, declaration)
    }

    override fun computeAdditionalSupertypes(
        classLikeDeclaration: FirClassLikeDeclaration,
        resolvedSupertypes: List<FirResolvedTypeRef>,
        typeResolver: TypeResolveService,
    ): List<ConeKotlinType> {
        val selfType = classLikeDeclaration.symbol.defaultType()

        return listOf(RpcClassId.hasGrpcMarshaller.constructClassLikeType(arrayOf(selfType)))
    }

    override fun FirDeclarationPredicateRegistrar.registerPredicates() {
        register(withMarshaller)
    }
}

class FirGeneratedProtoMessageSuperTypeExtension(session: FirSession) : FirSupertypeGenerationExtension(session) {
    override fun needTransformSupertypes(declaration: FirClassLikeDeclaration): Boolean {
        if (declaration !is FirClass || declaration.classKind != ClassKind.INTERFACE) {
            return false
        }

        return session.predicateBasedProvider.matches(generatedProtoMessage, declaration)
    }

    override fun computeAdditionalSupertypes(
        classLikeDeclaration: FirClassLikeDeclaration,
        resolvedSupertypes: List<FirResolvedTypeRef>,
        typeResolver: TypeResolveService,
    ): List<ConeKotlinType> {
        val selfType = classLikeDeclaration.symbol.defaultType()

        return listOf(ProtoClassId.generatedProto.constructClassLikeType(arrayOf(selfType)))
    }

    override fun FirDeclarationPredicateRegistrar.registerPredicates() {
        register(generatedProtoMessage)
    }
}
