/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring.security7

import kotlinx.rpc.grpc.server.spring7.GrpcServerConfigurationException
import org.springframework.security.authentication.BadCredentialsException
import org.springframework.security.core.Authentication
import org.springframework.security.oauth2.server.resource.authentication.BearerTokenAuthenticationToken
import org.springframework.util.ClassUtils

internal fun bearerTokenAuthenticationExtractor(): GrpcAuthenticationExtractor {
    val classLoader = GrpcAuthenticationExtractor::class.java.classLoader
    if (!ClassUtils.isPresent(BEARER_TOKEN_AUTHENTICATION_TOKEN, classLoader)) {
        throw GrpcServerConfigurationException(
            "Bearer token authentication requires the " +
                "org.springframework.security:spring-security-oauth2-resource-server dependency."
        )
    }
    return BearerTokenAuthenticationExtractor
}

private object BearerTokenAuthenticationExtractor : GrpcAuthenticationExtractor {
    override fun extract(call: GrpcSecuredCall): Authentication? {
        val value = authorizationHeader(call) ?: return null
        val token = value.takeIf { it.startsWith("Bearer ", ignoreCase = true) }?.substringAfter(' ')
            ?: return null
        if (token.isBlank()) {
            throw BadCredentialsException("The Bearer authorization header is invalid.")
        }
        return BearerTokenAuthenticationToken(token)
    }
}

private const val BEARER_TOKEN_AUTHENTICATION_TOKEN =
    "org.springframework.security.oauth2.server.resource.authentication.BearerTokenAuthenticationToken"
