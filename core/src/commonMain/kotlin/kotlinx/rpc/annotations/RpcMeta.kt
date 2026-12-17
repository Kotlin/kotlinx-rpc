/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.annotations

import kotlinx.rpc.RpcProtocol
import kotlin.reflect.KClass

/**
 * Marks an annotation class as an RPC annotation.
 *
 * An RPC annotation marks an interface as an RPC service.
 * The compiler plugin generates the RPC code for each RPC service.
 * For example, it adds the supertype [RpcService][kotlinx.rpc.RpcService]`<Protocol, Self>` to the interface,
 * with [protocolClass] as `Protocol`.
 *
 * @property protocolClass the protocol of the services.
 */
@Target(AnnotationTarget.ANNOTATION_CLASS)
public annotation class RpcMeta(
    val protocolClass: KClass<out RpcProtocol>
)
