/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

// RUN_PIPELINE_TILL: BACKEND

import kotlinx.rpc.RpcProtocol
import kotlinx.rpc.RpcServiceStubFactory
import kotlinx.rpc.annotations.RpcMeta
import kotlinx.rpc.factory
import kotlinx.rpc.internal.utils.DelicateRpcApi

open class Parent {
    @OptIn(DelicateRpcApi::class)
    object Protocol : RpcProtocol
}

class Host : Parent() {
    @RpcMeta(Protocol::class)
    annotation class InheritedRpc
}

@Host.InheritedRpc
interface MyService {
    suspend fun call(): String
}

@OptIn(DelicateRpcApi::class)
val factory: RpcServiceStubFactory<Parent.Protocol, MyService> = MyService::class.factory
