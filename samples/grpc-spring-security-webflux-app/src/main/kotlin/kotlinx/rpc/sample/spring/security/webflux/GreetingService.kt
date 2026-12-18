/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.sample.spring.security.webflux

import kotlinx.coroutines.reactor.awaitSingle
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.security.core.context.ReactiveSecurityContextHolder
import org.springframework.stereotype.Service

@Service
class GreetingService {
    suspend fun sayHello(name: String): String = "Hello, $name. You are authenticated as ${currentUsername()}"

    @PreAuthorize("hasRole('ADMIN')")
    suspend fun sayGoodbye(name: String): String = "Goodbye, $name. You are authenticated as ${currentUsername()}"

    private suspend fun currentUsername(): String =
        ReactiveSecurityContextHolder.getContext().awaitSingle().authentication?.name ?: "anonymous"
}