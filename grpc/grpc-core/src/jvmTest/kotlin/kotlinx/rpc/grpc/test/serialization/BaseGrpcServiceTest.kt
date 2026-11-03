/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.test.serialization

import kotlinx.coroutines.delay
import kotlinx.coroutines.test.runTest
import kotlinx.rpc.grpc.GrpcService
import kotlinx.rpc.grpc.client.GrpcClient
import kotlinx.rpc.grpc.server.GrpcServer
import kotlinx.rpc.grpc.marshaller.GrpcMarshallerResolver
import kotlinx.rpc.grpc.test.useForTest
import kotlin.reflect.KClass
import kotlin.time.Duration

abstract class  BaseGrpcServiceTest {
    protected inline fun <reified Service : GrpcService<Service>> runServiceTest(
        resolver: GrpcMarshallerResolver,
        impl: Service,
        noinline block: suspend (Service) -> Unit,
    ) {
        runServiceTest(Service::class, resolver, impl, block)
    }

    protected fun <Service : GrpcService<Service>> runServiceTest(
        kClass: KClass<Service>,
        resolver: GrpcMarshallerResolver,
        impl: Service,
        block: suspend (Service) -> Unit,
    ) = runTest {
        val server = GrpcServer {
            configuration {
                port = 0
                defaultGracePeriod = Duration.ZERO
                messageMarshallerResolver = resolver
            }
            services {
                registerService(kClass) { impl }
            }
        }

        server.serve { runningServer ->
            GrpcClient("localhost", runningServer.port) {
                messageMarshallerResolver = resolver
                credentials = plaintext()
            }.useForTest { block(it.service(kClass)) }
        }
    }
}

suspend fun doWork(): String {
    delay(1)
    return "qwerty"
}
