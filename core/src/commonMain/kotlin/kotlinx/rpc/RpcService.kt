/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc

import kotlinx.rpc.descriptor.RpcServiceDescriptor
import kotlinx.rpc.descriptor.serviceDescriptorOf
import kotlinx.rpc.internal.utils.DelicateRpcApi
import kotlinx.rpc.internal.utils.InternalRpcApi
import kotlin.reflect.KClass

/**
 * The supertype of each RPC service interface.
 *
 * The compiler plugin adds this supertype to each interface with an RPC annotation.
 * Don't add it by hand.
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

@InternalRpcApi
public val <Protocol: RpcProtocol, Service : RpcService<Protocol, Service>> KClass<Service>.descriptor: RpcServiceDescriptor<Protocol, Service>
    @Suppress("UNCHECKED_CAST")
    get() = serviceDescriptorOf(this) as RpcServiceDescriptor<Protocol, Service>

@InternalRpcApi
public val <Protocol: RpcProtocol, Service : RpcService<Protocol, Service>> KClass<Service>.factory: RpcServiceStubFactory<Protocol, Service>
    @Suppress("UNCHECKED_CAST")
    get() = serviceDescriptorOf(this) as RpcServiceStubFactory<Protocol, Service>
