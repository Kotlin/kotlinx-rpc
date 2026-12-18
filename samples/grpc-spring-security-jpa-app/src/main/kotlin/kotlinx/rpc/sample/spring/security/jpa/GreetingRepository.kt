/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.sample.spring.security.jpa

import org.springframework.data.jpa.repository.JpaRepository

interface GreetingRepository : JpaRepository<Greeting, Long> {
    fun countByUsername(username: String): Long

    fun findAllByName(name: String): List<Greeting>
}