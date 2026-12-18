/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.sample.spring.security.jpa

import kotlinx.rpc.sample.grpc.GreeterService
import kotlinx.rpc.sample.grpc.HelloReply
import kotlinx.rpc.sample.grpc.HelloRequest
import org.springframework.stereotype.Service

@Service
class GreeterServiceImpl(private val greetingService: GreetingService) : GreeterService {
    override suspend fun sayHello(message: HelloRequest): HelloReply = HelloReply {
        this.message = greetingService.sayHello(message.name)
    }

    override suspend fun sayGoodbye(message: HelloRequest): HelloReply = HelloReply {
        this.message = greetingService.sayGoodbye(message.name)
    }
}