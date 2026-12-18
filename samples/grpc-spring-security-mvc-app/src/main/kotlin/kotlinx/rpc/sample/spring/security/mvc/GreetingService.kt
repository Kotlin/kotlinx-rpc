/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.sample.spring.security.mvc

import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Service

@Service
class GreetingService {
    fun sayHello(name: String): String = "Hello, $name. You are authenticated as ${currentUsername()}"

    @PreAuthorize("hasRole('ADMIN')")
    fun sayGoodbye(name: String): String = "Goodbye, $name. You are authenticated as ${currentUsername()}"

    private fun currentUsername(): String = SecurityContextHolder.getContext().authentication?.name ?: "anonymous"
}