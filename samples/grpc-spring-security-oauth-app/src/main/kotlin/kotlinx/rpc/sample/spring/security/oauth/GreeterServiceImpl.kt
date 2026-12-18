/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.sample.spring.security.oauth

import kotlinx.rpc.sample.grpc.GreeterService
import kotlinx.rpc.sample.grpc.HelloReply
import kotlinx.rpc.sample.grpc.HelloRequest
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.stereotype.Service

@Service
class GreeterServiceImpl : GreeterService {
    @PreAuthorize("hasAuthority('SCOPE_greeter.read')")
    override suspend fun sayHello(message: HelloRequest): HelloReply =
        HelloReply { this.message = "Hello, ${message.name}" }

    @PreAuthorize("hasAuthority('SCOPE_greeter.write')")
    override suspend fun sayGoodbye(message: HelloRequest): HelloReply =
        HelloReply { this.message = "Goodbye, ${message.name}" }
}