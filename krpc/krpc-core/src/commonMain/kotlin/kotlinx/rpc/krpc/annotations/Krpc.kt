/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.krpc.annotations

import kotlinx.rpc.annotations.RpcMeta
import kotlinx.rpc.krpc.KrpcProtocol

/**
 * The annotation of a kRPC service interface.
 *
 * Example usage.
 *
 * Define an interface and mark it with `@Krpc`.
 * ```kotlin
 * @Krpc
 * interface MyService {
 *     suspend fun sayHello(firstName: String, lastName: String, age: Int): String
 * }
 * ```
 * On the client, get an instance of the service from a [kotlinx.rpc.krpc.client.KrpcClient] and call its functions:
 * ```kotlin
 * val client: KrpcClient
 * val myService = client.service<MyService>()
 * val greetingFromServer = myService.sayHello("Alex", "Smith", 35)
 * ```
 * On the server, implement the interface and register the implementation on a [kotlinx.rpc.krpc.server.KrpcServer]:
 * ```kotlin
 * class MyServiceImpl : MyService {
 *     override suspend fun sayHello(firstName: String, lastName: String, age: Int): String {
 *         return "Hello, $firstName $lastName, of age $age. I am your server!"
 *     }
 * }
 * val server: KrpcServer
 * server.registerService<MyService> { MyServiceImpl() }
 * ```
 *
 * @see kotlinx.rpc.krpc.client.KrpcClient
 * @see kotlinx.rpc.krpc.server.KrpcServer
 */
@Target(AnnotationTarget.CLASS)
@RpcMeta(KrpcProtocol::class)
public annotation class Krpc
