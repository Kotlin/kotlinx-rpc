/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc

import kotlinx.rpc.internal.rpcInternalKClass
import kotlin.reflect.KClass
import kotlin.reflect.KType

/**
 * Creates an instance of the generated service [T], that is able to communicate with a server using this [RpcClient].
 *
 * @param T the exact type of the service to be created.
 * @param Protocol the protocol of the client and of the service.
 * @return instance of the generated service.
 */
@Deprecated(
    "Use the member function RpcClient.service<T>(). " +
        "This function will be removed in a later release.",
    ReplaceWith("service<T>()"),
    level = DeprecationLevel.ERROR,
)
public inline fun <reified T : RpcService<Protocol, T>, Protocol : RpcProtocol> RpcClient<Protocol>.withService(): T {
    return service(T::class)
}

/**
 * Creates an instance of the generated service [T], that is able to communicate with a server using this [RpcClient].
 *
 * @param T the exact type of the service to be created.
 * @param Protocol the protocol of the client and of the service.
 * @param serviceKType [KType] of the service to be created.
 * @return instance of the generated service.
 */
@Deprecated(
    "Use the member function RpcClient.service<T>(). " +
        "If the service type is known only at runtime, use " +
        "RpcClient.service(serviceKType.classifier as KClass<T>). " +
        "This function will be removed in a later release.",
    level = DeprecationLevel.ERROR,
)
public fun <T : RpcService<Protocol, T>, Protocol : RpcProtocol> RpcClient<Protocol>.withService(
    serviceKType: KType,
): T {
    return service(serviceKType.rpcInternalKClass())
}

/**
 * Creates an instance of the generated service [T], that is able to communicate with a server using this [RpcClient].
 *
 * @param T the exact type of the service to be created.
 * @param Protocol the protocol of the client and of the service.
 * @param serviceKClass [KClass] of the service to be created.
 * @return instance of the generated service.
 */
@Deprecated(
    "Use the member function RpcClient.service(serviceKClass). " +
        "This function will be removed in a later release.",
    ReplaceWith("service(serviceKClass)"),
    level = DeprecationLevel.ERROR,
)
public fun <T : RpcService<Protocol, T>, Protocol : RpcProtocol> RpcClient<Protocol>.withService(
    serviceKClass: KClass<T>,
): T {
    return service(serviceKClass)
}
