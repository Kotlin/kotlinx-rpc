/*
 * Copyright 2023-2024 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.internal

import kotlinx.rpc.RpcService
import kotlinx.rpc.internal.utils.InternalRpcApi
import kotlin.reflect.AssociatedObjectKey
import kotlin.reflect.ExperimentalAssociatedObjects
import kotlin.reflect.KClass
import kotlin.reflect.findAssociatedObject

@InternalRpcApi
@AssociatedObjectKey
@OptIn(ExperimentalAssociatedObjects::class)
@Target(AnnotationTarget.CLASS)
public actual annotation class WithServiceCompanion(
    actual val companion: KClass<*>,
)

@OptIn(ExperimentalAssociatedObjects::class)
@InternalRpcApi
public actual fun <Service : RpcService<*, Service>> internalServiceCompanionOf(kClass: KClass<Service>): Any? {
    return kClass.findAssociatedObject<WithServiceCompanion>()
}
