/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.sample.spring.security.jpa

import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class GreetingService(private val greetingRepository: GreetingRepository) {
    @Transactional
    fun sayHello(name: String): String {
        val username = currentUsername()
        greetingRepository.save(Greeting(username = username, name = name))
        val greetingCount = greetingRepository.countByUsername(username)
        return "Hello, $name. Authenticated as $username. Saved greetings: $greetingCount"
    }

    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    fun sayGoodbye(name: String): String {
        val greetings = greetingRepository.findAllByName(name)
        greetingRepository.deleteAll(greetings)
        return "Goodbye, $name. Deleted greetings: ${greetings.size}"
    }

    private fun currentUsername(): String = SecurityContextHolder.getContext().authentication?.name ?: "anonymous"
}