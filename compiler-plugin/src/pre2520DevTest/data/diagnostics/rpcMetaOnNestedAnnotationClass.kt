/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

// RUN_PIPELINE_TILL: FRONTEND

import kotlinx.rpc.RpcProtocol
import kotlinx.rpc.annotations.RpcMeta
import kotlinx.rpc.internal.utils.DelicateRpcApi

open class Parent {
    @OptIn(DelicateRpcApi::class)
    object Protocol : RpcProtocol
}

@RpcMeta(Parent.Protocol::class)
annotation class TopLevelRpc

class Host : Parent() {
    <!KOTLIN_VERSION_TOO_LOW!>@RpcMeta(Protocol::class)<!>
    annotation class NestedRpc
}

/* GENERATED_FIR_TAGS: annotationDeclaration, classDeclaration, classReference, nestedClass */
