/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.codegen

import kotlinx.rpc.codegen.common.ProtoClassId
import kotlinx.rpc.codegen.common.ProtoNames
import org.jetbrains.kotlin.cli.common.messages.MessageCollector
import org.jetbrains.kotlin.compiler.plugin.devkit.pluginGenerated
import org.jetbrains.kotlin.descriptors.ClassKind
import org.jetbrains.kotlin.descriptors.Modality
import org.jetbrains.kotlin.descriptors.Visibilities
import org.jetbrains.kotlin.fir.FirSession
import org.jetbrains.kotlin.fir.declarations.DirectDeclarationsAccess
import org.jetbrains.kotlin.fir.declarations.FirDeclaration
import org.jetbrains.kotlin.fir.declarations.FirDeclarationOrigin
import org.jetbrains.kotlin.fir.declarations.FirDeclarationStatus
import org.jetbrains.kotlin.fir.declarations.FirRegularClass
import org.jetbrains.kotlin.fir.declarations.getSealedClassInheritors
import org.jetbrains.kotlin.fir.declarations.setSealedClassInheritors
import org.jetbrains.kotlin.fir.extensions.FirDeclarationGenerationExtension
import org.jetbrains.kotlin.fir.extensions.FirDeclarationPredicateRegistrar
import org.jetbrains.kotlin.fir.extensions.FirStatusTransformerExtension
import org.jetbrains.kotlin.fir.extensions.MemberGenerationContext
import org.jetbrains.kotlin.fir.extensions.NestedClassGenerationContext
import org.jetbrains.kotlin.fir.extensions.predicateBasedProvider
import org.jetbrains.kotlin.fir.plugin.createConstructor
import org.jetbrains.kotlin.fir.plugin.createNestedClass
import org.jetbrains.kotlin.fir.resolve.defaultType
import org.jetbrains.kotlin.fir.scopes.getSingleClassifier
import org.jetbrains.kotlin.fir.scopes.impl.nestedClassifierScope
import org.jetbrains.kotlin.fir.scopes.processAllClassifiers
import org.jetbrains.kotlin.fir.symbols.impl.FirClassLikeSymbol
import org.jetbrains.kotlin.fir.symbols.impl.FirClassSymbol
import org.jetbrains.kotlin.fir.symbols.impl.FirConstructorSymbol
import org.jetbrains.kotlin.fir.symbols.impl.FirNamedFunctionSymbol
import org.jetbrains.kotlin.fir.symbols.impl.FirPropertySymbol
import org.jetbrains.kotlin.fir.symbols.impl.FirRegularClassSymbol
import org.jetbrains.kotlin.name.ClassId
import org.jetbrains.kotlin.name.Name
import org.jetbrains.kotlin.name.SpecialNames

class FirProtobufEnumGenerator(
    session: FirSession,
    @Suppress("unused")
    private val logger: MessageCollector,
) : FirDeclarationGenerationExtension(session) {

    override fun FirDeclarationPredicateRegistrar.registerPredicates() {
        register(FirRpcPredicates.generatedProtoEnum)
    }

    override fun getNestedClassifiersNames(
        classSymbol: FirClassSymbol<*>,
        context: NestedClassGenerationContext,
    ): Set<Name> {
        if (isExhaustiveProtoEnum(classSymbol)) {
            return super.getNestedClassifiersNames(classSymbol, context)
        }

        val companionInfo = inspectCompanion(context)
        return setOf(syntheticSubtypeName(classSymbol, context, companionInfo))
    }

    override fun generateNestedClassLikeDeclaration(
        owner: FirClassSymbol<*>,
        name: Name,
        context: NestedClassGenerationContext,
    ): FirClassLikeSymbol<*>? {
        if (isExhaustiveProtoEnum(owner)) {
            return super.generateNestedClassLikeDeclaration(owner, name, context)
        }

        val companionInfo = inspectCompanion(context)
        if (name != syntheticSubtypeName(owner, context, companionInfo)) {
            return super.generateNestedClassLikeDeclaration(owner, name, context)
        }

        val key = FirGeneratedProtoEnumSubtypeKey(owner, companionInfo.isOpen)
        return createNestedClass(
            owner = owner,
            name = name,
            key = key,
            classKind = ClassKind.CLASS,
        ) {
            visibility = Visibilities.Private
            modality = Modality.FINAL
            superType { owner.defaultType() }
            source = owner.source?.pluginGenerated()
        }.symbol
    }

    override fun getCallableNamesForClass(
        classSymbol: FirClassSymbol<*>,
        context: MemberGenerationContext,
    ): Set<Name> {
        classSymbol.generatedProtoEnumSubtypeKey
            ?: return super.getCallableNamesForClass(classSymbol, context)

        return setOf(SpecialNames.INIT)
    }

    override fun generateConstructors(context: MemberGenerationContext): List<FirConstructorSymbol> {
        val key = context.owner.generatedProtoEnumSubtypeKey
            ?: return super.generateConstructors(context)

        return listOf(
            createConstructor(
                owner = context.owner,
                key = key,
                isPrimary = true,
            ) {
                visibility = if (key.isOpen) Visibilities.Public else Visibilities.Private
                if (key.isOpen) {
                    valueParameter(ProtoNames.NUMBER_NAME, session.builtinTypes.intType.coneType)
                }
                source = key.enumClass.source?.pluginGenerated()
            }.symbol
        )
    }

    private fun isExhaustiveProtoEnum(classSymbol: FirClassSymbol<*>): Boolean {
        return classSymbol.isExhaustiveProtoEnum(session)
    }

    @OptIn(DirectDeclarationsAccess::class)
    private fun inspectCompanion(context: NestedClassGenerationContext): CompanionInfo {
        val declaredScope = context.declaredScope ?: return CompanionInfo(isOpen = false, propertyNames = emptyList())
        val companion = declaredScope.getClassifierNames()
            .asSequence()
            .mapNotNull { declaredScope.getSingleClassifier(it) as? FirRegularClassSymbol }
            .firstOrNull { it.rawStatus.isCompanion }
            ?: return CompanionInfo(isOpen = false, propertyNames = emptyList())

        var hasUnrecognizedFunction = false
        val propertyNames = mutableListOf<Name>()
        for (declaration in companion.declarationSymbols) {
            when (declaration) {
                is FirNamedFunctionSymbol -> {
                    if (declaration.name == ProtoNames.UNRECOGNIZED_NAME) {
                        hasUnrecognizedFunction = true
                    }
                }

                is FirPropertySymbol -> {
                    propertyNames.add(declaration.name)
                }

                else -> Unit
            }
        }
        return CompanionInfo(isOpen = hasUnrecognizedFunction, propertyNames = propertyNames)
    }

    private fun syntheticSubtypeName(
        classSymbol: FirClassSymbol<*>,
        context: NestedClassGenerationContext,
        companionInfo: CompanionInfo,
    ): Name {
        return computeSyntheticEnumSubtypeName(
            enumName = classSymbol.name,
            declaredClassifierNames = context.declaredScope?.getClassifierNames().orEmpty(),
            companionPropertyNames = companionInfo.propertyNames,
            isOpen = companionInfo.isOpen,
        )
    }

    private class CompanionInfo(
        val isOpen: Boolean,
        val propertyNames: List<Name>,
    )
}

/**
 * Adds the generated subtype to the sealed inheritors of the enum.
 * The compiler collects them before the `STATUS` phase, and only from source declarations.
 *
 * Don't call [allDeclarations] here. It requests the `STATUS` phase while that phase runs, so the IDE throws.
 */
class FirProtobufEnumSealedInheritorsTransformer(
    session: FirSession,
) : FirStatusTransformerExtension(session) {

    override fun FirDeclarationPredicateRegistrar.registerPredicates() {
        register(FirRpcPredicates.generatedProtoEnum)
    }

    override fun needTransformStatus(declaration: FirDeclaration): Boolean {
        return declaration is FirRegularClass && !declaration.symbol.isExhaustiveProtoEnum(session)
    }

    override fun transformStatus(
        status: FirDeclarationStatus,
        regularClass: FirRegularClass,
        containingClass: FirClassLikeSymbol<*>?,
        isLocal: Boolean,
    ): FirDeclarationStatus {
        val subtypeClassId = generatedSubtypeClassId(regularClass) ?: return status

        val existingInheritors = regularClass.getSealedClassInheritors(session)
        if (subtypeClassId !in existingInheritors) {
            regularClass.setSealedClassInheritors(existingInheritors + subtypeClassId)
        }

        return status
    }

    private fun generatedSubtypeClassId(enumClass: FirRegularClass): ClassId? {
        var subtypeClassId: ClassId? = null
        session.nestedClassifierScope(enumClass)?.processAllClassifiers { symbol ->
            if (symbol is FirRegularClassSymbol && symbol.generatedProtoEnumSubtypeKey != null) {
                subtypeClassId = symbol.classId
            }
        }
        return subtypeClassId
    }
}

private fun FirClassSymbol<*>.isExhaustiveProtoEnum(session: FirSession): Boolean {
    // `matches` resolves the annotations of a Java class,
    // and that can call this function again for the same class, without end.
    if (origin is FirDeclarationOrigin.Java) {
        return true
    }
    if (!session.predicateBasedProvider.matches(FirRpcPredicates.generatedProtoEnum, this)) {
        return true
    }
    if (rawStatus.modality != Modality.SEALED) {
        return true
    }

    val annotation = rpcAnnotation(
        session = session,
        predicate = FirRpcPredicates.generatedProtoEnum,
        classId = ProtoClassId.protoEnumAnnotation,
    ) ?: return true

    return annotation.booleanArgument(ProtoNames.EXHAUSTIVE_ARGUMENT) != false
}

/**
 * The generated `UNRECOGNIZED` factory calls the constructor of this subtype,
 * so the name must be the same as `EnumDeclaration.unrecognisedName` in the Protobuf generator.
 */
private fun computeSyntheticEnumSubtypeName(
    enumName: Name,
    declaredClassifierNames: Collection<Name>,
    companionPropertyNames: Collection<Name>,
    isOpen: Boolean,
): Name {
    val lowercaseClassifierNames = declaredClassifierNames.map { it.asString().lowercase() }
    val otherNames = companionPropertyNames.map { it.asString() } + enumName.asString()
    var candidate = if (isOpen) {
        ProtoNames.UNRECOGNIZED_NAME.asString()
    } else {
        ProtoNames.ELSE_NAME.asString()
    }
    while (candidate in otherNames || candidate.lowercase() in lowercaseClassifierNames) {
        candidate += "_"
    }
    return Name.identifier(candidate)
}
