/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.internal

import kotlinx.rpc.RpcProtocol
import kotlinx.rpc.RpcService
import kotlinx.rpc.descriptor.RpcInvoker
import kotlinx.rpc.descriptor.RpcMethodDescriptor
import kotlinx.rpc.descriptor.RpcParameter
import kotlinx.rpc.descriptor.RpcType
import kotlinx.rpc.internal.utils.InternalRpcApi
import kotlin.reflect.KType

@InternalRpcApi
public class RpcMethodDescriptorDefault<Protocol: RpcProtocol, Service : RpcService<Protocol, Service>>(
    override val name: String,
    override val returnType: RpcType,
    override val invoker: RpcInvoker<Protocol, Service>,
    override val parameters: List<RpcParameter>,
) : RpcMethodDescriptor<Protocol, Service>

@InternalRpcApi
public class RpcParameterDefault(
    override val name: String,
    override val type: RpcType,
    override val isOptional: Boolean,
    override val annotations: List<Annotation>,
) : RpcParameter

@InternalRpcApi
public class RpcTypeDefault(
    override val kType: KType,
    override val annotations: List<Annotation>,
) : RpcType {
    override fun toString(): String {
        return kType.toString()
    }
}
