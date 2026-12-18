/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.sample.spring.security.custominterceptor

import org.springframework.security.authentication.AbstractAuthenticationToken

class ApiKeyAuthenticationToken(val apiKey: String) : AbstractAuthenticationToken(emptyList()) {
    override fun getCredentials(): String = apiKey

    override fun getPrincipal(): String = apiKey
}