/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc

import kotlinx.rpc.descriptor.RpcServiceDescriptor
import kotlinx.rpc.descriptor.serviceCompanionOf
import kotlinx.rpc.internal.internalRpcError
import kotlinx.rpc.internal.utils.DelicateRpcApi
import kotlinx.rpc.internal.utils.InternalRpcApi
import kotlin.reflect.KClass

/**
 * The supertype of each RPC service interface.
 *
 * The compiler plugin adds this supertype to each interface with an RPC annotation.
 * Don't add it by hand.
 *
 * Implemented by:
 * - On the server: your class that implements the service interface.
 * - On the client: the stub that the compiler plugin generates. [RpcClient.service] returns the stub.
 *
 * @param Protocol the protocol of the RPC annotation.
 * @param Self the service interface.
 */
@SubclassOptInRequired(DelicateRpcApi::class)
public interface RpcService<Protocol : RpcProtocol, Self : RpcService<Protocol, Self>> {
    @InternalRpcApi
    public val descriptor: RpcServiceDescriptor<Protocol, Self>
    @InternalRpcApi
    public val factory: RpcServiceStubFactory<Protocol, Self>
}

/**
 * The [RpcServiceDescriptor] of the service interface [Service].
 *
 * If the module of [Service] doesn't apply the `org.jetbrains.kotlinx.rpc.plugin` Gradle plugin,
 * the getter throws an exception.
 *
 * ```kotlin
 * val descriptor = MyService::class.descriptor
 * ```
 */
@DelicateRpcApi
public val <
    Protocol : RpcProtocol,
    Service : RpcService<Protocol, Service>,
    > KClass<Service>.descriptor: RpcServiceDescriptor<Protocol, Service>
    @Suppress("UNCHECKED_CAST")
    get() = serviceCompanionOf(this) as? RpcServiceDescriptor<Protocol, Service>
        ?: internalRpcError("The generated companion of $this isn't an RpcServiceDescriptor")

/**
 * The [RpcServiceStubFactory] of the service interface [Service].
 *
 * If the module of [Service] doesn't apply the `org.jetbrains.kotlinx.rpc.plugin` Gradle plugin,
 * the getter throws an exception.
 *
 * ```kotlin
 * val factory = MyService::class.factory
 * ```
 */
@DelicateRpcApi
public val <
    Protocol : RpcProtocol,
    Service : RpcService<Protocol, Service>,
    > KClass<Service>.factory: RpcServiceStubFactory<Protocol, Service>
    @Suppress("UNCHECKED_CAST")
    get() = serviceCompanionOf(this) as? RpcServiceStubFactory<Protocol, Service>
        ?: internalRpcError("The generated companion of $this isn't an RpcServiceStubFactory")
