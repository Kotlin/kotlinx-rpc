/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.sample.spring.security.jpa

import org.springframework.security.core.userdetails.User
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class JpaUserDetailsService(private val userAccountRepository: UserAccountRepository) : UserDetailsService {
    @Transactional(readOnly = true)
    override fun loadUserByUsername(username: String): UserDetails {
        val account = userAccountRepository.findById(username)
            .orElseThrow { UsernameNotFoundException("User '$username' was not found.") }
        return User.withUsername(account.username)
            .password(account.passwordHash)
            .roles(*account.roles.toTypedArray())
            .build()
    }
}