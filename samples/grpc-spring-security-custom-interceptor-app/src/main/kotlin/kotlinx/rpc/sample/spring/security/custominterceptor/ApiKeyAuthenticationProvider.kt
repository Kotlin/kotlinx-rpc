/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.sample.spring.security.custominterceptor

import org.springframework.security.authentication.AuthenticationProvider
import org.springframework.security.authentication.BadCredentialsException
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.Authentication
import org.springframework.security.core.authority.SimpleGrantedAuthority

class ApiKeyAuthenticationProvider : AuthenticationProvider {
    override fun authenticate(authentication: Authentication): Authentication? {
        val token = authentication as? ApiKeyAuthenticationToken ?: return null
        val user = users[token.apiKey] ?: throw BadCredentialsException("The API key is invalid.")
        return UsernamePasswordAuthenticationToken.authenticated(user.username, token.apiKey, user.authorities)
    }

    override fun supports(authentication: Class<*>): Boolean =
        ApiKeyAuthenticationToken::class.java.isAssignableFrom(authentication)

    private data class ApiKeyUser(
        val username: String,
        val authorities: List<SimpleGrantedAuthority>,
    )

    private val users: Map<String, ApiKeyUser> = mapOf(
        "ada-key" to ApiKeyUser(
            "ada",
            listOf(SimpleGrantedAuthority("ROLE_USER"), SimpleGrantedAuthority("ROLE_ADMIN")),
        ),
        "bob-key" to ApiKeyUser(
            "bob",
            listOf(SimpleGrantedAuthority("ROLE_USER")),
        ),
    )
}