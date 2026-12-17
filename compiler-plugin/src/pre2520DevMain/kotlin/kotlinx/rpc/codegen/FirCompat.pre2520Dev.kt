/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.codegen

import kotlinx.rpc.codegen.checkers.diagnostics.FirRpcDiagnostics
import org.jetbrains.kotlin.AbstractKtSourceElement
import org.jetbrains.kotlin.diagnostics.DiagnosticContext
import org.jetbrains.kotlin.diagnostics.DiagnosticFactory0DelegateProvider
import org.jetbrains.kotlin.diagnostics.DiagnosticFactory1DelegateProvider
import org.jetbrains.kotlin.diagnostics.DiagnosticFactory2DelegateProvider
import org.jetbrains.kotlin.diagnostics.DiagnosticFactory3DelegateProvider
import org.jetbrains.kotlin.diagnostics.DiagnosticReporter
import org.jetbrains.kotlin.diagnostics.KtDiagnosticFactory0
import org.jetbrains.kotlin.diagnostics.KtDiagnosticsContainer
import org.jetbrains.kotlin.diagnostics.SourceElementPositioningStrategies
import org.jetbrains.kotlin.diagnostics.error0
import org.jetbrains.kotlin.diagnostics.error1
import org.jetbrains.kotlin.diagnostics.error2
import org.jetbrains.kotlin.diagnostics.error3
import org.jetbrains.kotlin.diagnostics.reportOn
import org.jetbrains.kotlin.KtSourceElement
import org.jetbrains.kotlin.fir.FirSession
import org.jetbrains.kotlin.fir.declarations.FirClass
import org.jetbrains.kotlin.fir.declarations.FirFile
import org.jetbrains.kotlin.fir.declarations.FirTypeAlias
import org.jetbrains.kotlin.fir.extensions.FirSupertypeGenerationExtension
import org.jetbrains.kotlin.fir.extensions.typeFromQualifierParts
import org.jetbrains.kotlin.fir.resolve.ScopeSession
import org.jetbrains.kotlin.fir.resolve.SupertypeSupplier
import org.jetbrains.kotlin.fir.resolve.TypeResolutionConfiguration
import org.jetbrains.kotlin.fir.resolve.fullyExpandedType
import org.jetbrains.kotlin.fir.resolve.providers.firProvider
import org.jetbrains.kotlin.fir.resolve.transformers.FirSpecificTypeResolverTransformer
import org.jetbrains.kotlin.fir.scopes.FirScope
import org.jetbrains.kotlin.fir.scopes.createImportingScopes
import org.jetbrains.kotlin.fir.scopes.impl.nestedClassifierScope
import org.jetbrains.kotlin.fir.symbols.SymbolInternals
import org.jetbrains.kotlin.fir.symbols.impl.FirClassSymbol
import org.jetbrains.kotlin.fir.symbols.impl.FirRegularClassSymbol
import org.jetbrains.kotlin.fir.types.ConeClassLikeType
import org.jetbrains.kotlin.fir.types.ConeKotlinType
import org.jetbrains.kotlin.fir.types.FirResolvedTypeRef
import org.jetbrains.kotlin.fir.types.FirUserTypeRef
import org.jetbrains.kotlin.fir.types.coneTypeSafe
import org.jetbrains.kotlin.name.ClassId
import org.jetbrains.kotlin.psi.KtElement
import org.jetbrains.kotlin.name.Name

internal actual fun ConeClassLikeType.fullyExpandedClassIdCompat(session: FirSession): ClassId? {
    return fullyExpandedType(session).lookupTag.classId
}

internal actual fun FirRpcDiagnostics.typeParameterError(): DiagnosticFactory0DelegateProvider
  = error0<KtElement>(SourceElementPositioningStrategies.TYPE_PARAMETERS_LIST)

internal actual fun KtDiagnosticsContainer.error0Compat(): DiagnosticFactory0DelegateProvider
  = error0<KtElement>()

internal actual fun <A> KtDiagnosticsContainer.error1Compat(): DiagnosticFactory1DelegateProvider<A>
  = error1<KtElement, A>()

internal actual fun <A, B> KtDiagnosticsContainer.error2Compat(): DiagnosticFactory2DelegateProvider<A, B>
  = error2<KtElement, A, B>()

internal actual fun <A, B, C> KtDiagnosticsContainer.error3Compat(): DiagnosticFactory3DelegateProvider<A, B, C>
  = error3<KtElement, A, B, C>()

context(context: DiagnosticContext)
internal actual fun DiagnosticReporter.reportOnValueArgumentsCompat(source: AbstractKtSourceElement?, factory: KtDiagnosticFactory0) {
    reportOn(source, factory, positioningStrategy = SourceElementPositioningStrategies.VALUE_ARGUMENTS_LIST)
}

internal actual fun FirRegularClassSymbol.typeFromQualifierPartsCompat(
    qualifierNames: List<Name>,
    source: KtSourceElement,
    session: FirSession,
): ConeKotlinType? {
    return typeFromQualifierParts(isMarkedNullable = false, typeResolver(session), source) {
        qualifierNames.forEach { part(it) }
    }
}

private fun FirClassSymbol<*>.typeResolver(session: FirSession): FirSupertypeGenerationExtension.TypeResolveService {
    val configuration = typeResolutionConfiguration(session)
    val transformer = FirSpecificTypeResolverTransformer(
        session,
        supertypeSupplier = ResolvedSupertypeSupplier,
        expandTypeAliases = false,
    )

    return object : FirSupertypeGenerationExtension.TypeResolveService() {
        override fun resolveUserType(type: FirUserTypeRef): FirResolvedTypeRef = type.transform(transformer, configuration)
    }
}

private fun FirClassSymbol<*>.typeResolutionConfiguration(session: FirSession): TypeResolutionConfiguration {
    val file = session.firProvider.getFirClassifierContainerFileIfAny(this)
    val containingClasses = containingClasses(session)

    return TypeResolutionConfiguration(
        scopes = resolutionScopes(containingClasses, file, session),
        containingClassDeclarations = containingClasses.asReversed(),
        useSiteFile = file,
    )
}


private fun resolutionScopes(containingClasses: List<FirClass>, file: FirFile?, session: FirSession): List<FirScope> {
    val nestedClassifierScopes = containingClasses.mapNotNull { session.nestedClassifierScope(it) }
    val importingScopes = file?.let { createImportingScopes(it, session, ScopeSession()).asReversed() }.orEmpty()
    return nestedClassifierScopes + importingScopes
}

@OptIn(SymbolInternals::class)
private fun FirClassSymbol<*>.containingClasses(session: FirSession): List<FirClass> {
    val firProvider = session.firProvider
    return generateSequence(firProvider.getContainingClass(this), firProvider::getContainingClass)
        .filterIsInstance<FirClassSymbol<*>>()
        .map { it.fir }
        .toList()
}

@OptIn(SymbolInternals::class)
private object ResolvedSupertypeSupplier : SupertypeSupplier() {
    override fun forClass(firClass: FirClass, useSiteSession: FirSession): List<ConeClassLikeType> =
        firClass.superTypeRefs.mapNotNull { it.coneTypeSafe<ConeClassLikeType>() }

    override fun expansionForTypeAlias(typeAlias: FirTypeAlias, useSiteSession: FirSession): ConeClassLikeType? =
        typeAlias.expandedTypeRef.coneTypeSafe()
}
