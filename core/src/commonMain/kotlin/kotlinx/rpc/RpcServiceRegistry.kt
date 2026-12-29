/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc

import kotlinx.rpc.internal.utils.DelicateRpcApi
import kotlin.reflect.KClass

/**
 * Registers RPC services on a server or a server builder.
 *
 * The implementation defines how it handles duplicate registrations and when it calls each factory.
 *
 * @param Protocol The protocol of the server. The registry accepts only services of this protocol.
 */
@SubclassOptInRequired(DelicateRpcApi::class)
public abstract class RpcServiceRegistry<Protocol : RpcProtocol> {
    /**
     * Registers a service of type [Service].
     *
     * Use the service interface as [Service], not its implementation class.
     *
     * @param Service The service interface type.
     * @param serviceFactory Returns the service implementation that handles calls.
     */
    public inline fun <reified Service : RpcService<Protocol, Service>> registerService(
        noinline serviceFactory: () -> Service,
    ) {
        registerService(Service::class, serviceFactory)
    }

    /**
     * Registers a service of type [Service].
     *
     * Use the service interface as [Service], not its implementation class.
     *
     * @param Service The service interface type.
     * @param serviceKClass The [KClass] of [Service].
     * @param serviceFactory Returns the service implementation that handles calls.
     */
    public abstract fun <Service : RpcService<Protocol, Service>> registerService(
        serviceKClass: KClass<Service>,
        serviceFactory: () -> Service,
    )
}
