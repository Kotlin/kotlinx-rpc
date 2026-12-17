/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.codegen

import org.jetbrains.kotlin.KtSourceElement
import org.jetbrains.kotlin.fir.FirSession
import org.jetbrains.kotlin.fir.extensions.FirExtensionApiInternals
import org.jetbrains.kotlin.fir.extensions.impl.pluginTypeResolverFactory
import org.jetbrains.kotlin.fir.extensions.typeFromQualifierParts
import org.jetbrains.kotlin.fir.moduleData
import org.jetbrains.kotlin.fir.resolve.fullyExpandedClassLikeType
import org.jetbrains.kotlin.fir.symbols.impl.FirRegularClassSymbol
import org.jetbrains.kotlin.fir.types.ConeClassLikeType
import org.jetbrains.kotlin.fir.types.ConeKotlinType
import org.jetbrains.kotlin.name.ClassId
import org.jetbrains.kotlin.name.Name

internal actual fun ConeClassLikeType.fullyExpandedClassIdCompat(session: FirSession): ClassId? {
    return fullyExpandedClassLikeType(session)?.lookupTag?.classId
}

@OptIn(FirExtensionApiInternals::class)
internal actual fun FirRegularClassSymbol.typeFromQualifierPartsCompat(
    qualifierNames: List<Name>,
    source: KtSourceElement,
    session: FirSession,
): ConeKotlinType? {
    val resolver = moduleData.session.pluginTypeResolverFactory.getTypeResolver(this) ?: return null
    return typeFromQualifierParts(isMarkedNullable = false, resolver, source) {
        qualifierNames.forEach { part(it) }
    }
}
