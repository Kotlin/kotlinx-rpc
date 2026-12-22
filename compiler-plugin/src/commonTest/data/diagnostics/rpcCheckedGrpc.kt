/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

// RUN_PIPELINE_TILL: FRONTEND

@file:OptIn(DelicateRpcApi::class)

import kotlinx.rpc.descriptor
import kotlinx.rpc.descriptor.serviceCompanionOf
import kotlinx.rpc.factory
import kotlinx.rpc.grpc.GrpcService
import kotlinx.rpc.grpc.annotations.Grpc
import kotlinx.rpc.grpc.client.GrpcClient
import kotlinx.rpc.grpc.server.GrpcServer
import kotlinx.rpc.internal.utils.DelicateRpcApi

@Grpc
interface MyService

class NotAService

class MyServiceImpl : MyService

inline suspend fun <reified T : GrpcService<T>> ok(client: GrpcClient, impl: T) {
    client.service<MyService>()
    client.service<T>()

    GrpcServer {
        services {
            registerService<MyService> { MyServiceImpl() }
            registerService<T> { impl }
        }
    }

    MyService::class.descriptor
    T::class.descriptor

    MyService::class.factory
    T::class.factory

    serviceCompanionOf<MyService>()
    serviceCompanionOf<T>()
}

inline suspend fun <reified T : Any> fail(client: GrpcClient, impl: T) {
    client.service<<!UPPER_BOUND_VIOLATED!>MyServiceImpl<!>>()
    client.service<<!UPPER_BOUND_VIOLATED!>NotAService<!>>()
    client.service<<!UPPER_BOUND_VIOLATED!>T<!>>()

    GrpcServer {
        services {
            registerService<<!UPPER_BOUND_VIOLATED!>MyServiceImpl<!>> <!ARGUMENT_TYPE_MISMATCH!>{ MyServiceImpl() }<!>
            registerService<<!UPPER_BOUND_VIOLATED!>NotAService<!>> <!ARGUMENT_TYPE_MISMATCH!>{ NotAService() }<!>
            registerService<<!UPPER_BOUND_VIOLATED!>T<!>> <!ARGUMENT_TYPE_MISMATCH!>{ impl }<!>
        }
    }

    serviceCompanionOf<<!UPPER_BOUND_VIOLATED!>MyServiceImpl<!>>()
    serviceCompanionOf<<!UPPER_BOUND_VIOLATED!>NotAService<!>>()
    serviceCompanionOf<<!UPPER_BOUND_VIOLATED!>T<!>>()
}

<!WRONG_RPC_ANNOTATION_TARGET!>@Grpc<!>
class WrongTarget

/* GENERATED_FIR_TAGS: annotationUseSiteTargetFile, classDeclaration, classReference, functionDeclaration, inline,
interfaceDeclaration, lambdaLiteral, reified, suspend, typeConstraint, typeParameter */
