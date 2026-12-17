/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.internal

import kotlinx.rpc.RpcService
import kotlinx.rpc.internal.utils.InternalRpcApi
import kotlin.reflect.KClass
import kotlin.reflect.full.findAnnotation

@InternalRpcApi
@Target(AnnotationTarget.CLASS)
public actual annotation class WithServiceCompanion(
    actual val companion: KClass<*>,
)

@InternalRpcApi
public actual fun <Service : RpcService<*, Service>> internalServiceCompanionOf(kClass: KClass<Service>): Any? {
    val companionClass = kClass.findAnnotation<WithServiceCompanion>()?.companion ?: return null
    return companionClass.objectInstance
}
