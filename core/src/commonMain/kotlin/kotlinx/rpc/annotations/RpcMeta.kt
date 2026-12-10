/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.annotations

import kotlinx.rpc.RpcProtocol
import kotlin.reflect.KClass

/**
 * The meta-annotation of each RPC annotation.
 *
 * The compiler plugin generates the RPC code for each interface that has an RPC annotation.
 *
 * @property protocolClass the protocol of the services that have the marked annotation.
 *   The compiler plugin uses it as the `Protocol` type argument of the generated code,
 *   for example in the [kotlinx.rpc.RpcService] supertype of each service.
 */
@Target(AnnotationTarget.ANNOTATION_CLASS)
public annotation class RpcMeta(
    val protocolClass: KClass<out RpcProtocol>
)
