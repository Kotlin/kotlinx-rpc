/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.codegen

import org.jetbrains.kotlin.GeneratedDeclarationKey
import org.jetbrains.kotlin.fir.declarations.FirDeclarationOrigin
import org.jetbrains.kotlin.fir.symbols.FirBasedSymbol
import org.jetbrains.kotlin.fir.symbols.impl.FirClassSymbol
import org.jetbrains.kotlin.name.Name

internal class RpcGeneratedStubKey(
    private val serviceName: Name,
) : GeneratedDeclarationKey() {
    override fun toString(): String {
        return "RpcGeneratedStubKey.$serviceName"
    }
}

internal val FirBasedSymbol<*>.generatedRpcServiceStubKey: RpcGeneratedStubKey? get() =
    (origin as? FirDeclarationOrigin.Plugin)?.key as? RpcGeneratedStubKey

internal object FirRpcServiceStubCompanionObject : GeneratedDeclarationKey() {
    override fun toString(): String {
        return "FirRpcServiceStubCompanionObject"
    }
}

internal class FirGeneratedProtoMessageCompanionObjectKey(
    val message: FirClassSymbol<*>
) : GeneratedDeclarationKey() {
    override fun toString(): String {
        return "FirGeneratedProtoMessageCompanionObjectKey.${message.classId}"
    }
}

internal val FirBasedSymbol<*>.generatedProtoMessageCompanionObjectKey: FirGeneratedProtoMessageCompanionObjectKey?
    get() = (origin as? FirDeclarationOrigin.Plugin)?.key as? FirGeneratedProtoMessageCompanionObjectKey

internal object FirGeneratedProtoMessageCompanionObjectFunctionKey : GeneratedDeclarationKey() {
    override fun toString(): String {
        return "FirGeneratedProtoMessageCompanionObjectFunctionKey"
    }
}

internal object FirRpcServiceDescriptorPropertyKey : GeneratedDeclarationKey() {
    override fun toString(): String {
        return "FirRpcServiceDescriptorPropertyKey"
    }
}

internal object FirRpcServiceFactoryPropertyKey : GeneratedDeclarationKey() {
    override fun toString(): String {
        return "FirRpcServiceFactoryPropertyKey"
    }
}

internal val FirBasedSymbol<*>.isGeneratedRpcServiceDescriptorProperty: Boolean get() =
    (origin as? FirDeclarationOrigin.Plugin)?.key == FirRpcServiceDescriptorPropertyKey

internal val FirBasedSymbol<*>.isGeneratedRpcServiceFactoryProperty: Boolean get() =
    (origin as? FirDeclarationOrigin.Plugin)?.key == FirRpcServiceFactoryPropertyKey

internal class FirGeneratedProtoMessageBuilderKey(
    val message: FirClassSymbol<*>,
) : GeneratedDeclarationKey() {
    override fun toString(): String {
        return "FirGeneratedProtoMessageBuilderKey.${message.classId}"
    }
}

internal val FirBasedSymbol<*>.generatedProtoMessageBuilderKey: FirGeneratedProtoMessageBuilderKey? get() =
    (origin as? FirDeclarationOrigin.Plugin)?.key as? FirGeneratedProtoMessageBuilderKey

internal object FirGeneratedProtoMessageBuilderPropertyKey : GeneratedDeclarationKey() {
    override fun toString(): String {
        return "FirGeneratedProtoMessageBuilderPropertyKey"
    }
}

internal object FirGeneratedProtoMessageBuilderFunctionKey : GeneratedDeclarationKey() {
    override fun toString(): String {
        return "FirGeneratedProtoMessageBuilderFunctionKey"
    }
}

internal class FirGeneratedProtoEnumSubtypeKey(
    val enumClass: FirClassSymbol<*>,
    val isOpen: Boolean,
) : GeneratedDeclarationKey() {
    override fun toString(): String {
        return "FirGeneratedProtoEnumSubtypeKey.${enumClass.classId}.${if (isOpen) "open" else "closed"}"
    }
}

internal val FirBasedSymbol<*>.generatedProtoEnumSubtypeKey: FirGeneratedProtoEnumSubtypeKey?
    get() = (origin as? FirDeclarationOrigin.Plugin)?.key as? FirGeneratedProtoEnumSubtypeKey

internal object FirGeneratedProtoEnumCompanionObjectKey : GeneratedDeclarationKey() {
    override fun toString(): String {
        return "FirGeneratedProtoEnumCompanionObjectKey"
    }
}

internal val FirBasedSymbol<*>.isPluginGeneratedEnumCompanion: Boolean
    get() = (origin as? FirDeclarationOrigin.Plugin)?.key == FirGeneratedProtoEnumCompanionObjectKey

internal object FirGeneratedProtoEnumEntriesKey : GeneratedDeclarationKey() {
    override fun toString(): String {
        return "FirGeneratedProtoEnumEntriesKey"
    }
}
