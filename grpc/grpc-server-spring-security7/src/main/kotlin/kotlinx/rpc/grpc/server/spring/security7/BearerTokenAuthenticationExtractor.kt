/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring.security7

import kotlinx.rpc.grpc.server.spring7.GrpcServerConfigurationException
import org.springframework.security.core.Authentication
import org.springframework.security.oauth2.server.resource.authentication.BearerTokenAuthenticationToken

internal fun bearerTokenAuthenticationExtractor(): GrpcAuthenticationExtractor = try {
    BearerTokenAuthenticationExtractor
} catch (cause: NoClassDefFoundError) {
    throw GrpcServerConfigurationException(
        "Bearer token authentication needs the " +
            "org.springframework.security:spring-security-oauth2-resource-server dependency.",
        cause,
    )
}

private object BearerTokenAuthenticationExtractor : GrpcAuthenticationExtractor {
    private val tokenType: Class<BearerTokenAuthenticationToken> = BearerTokenAuthenticationToken::class.java

    override fun extract(call: GrpcSecuredCall): Authentication? {
        val value = authorizationHeader(call) ?: return null
        val token = value.takeIf { it.startsWith("Bearer ", ignoreCase = true) }?.substringAfter(' ')
            ?: return null
        requireCredentials(token.isNotBlank()) { "The Bearer authorization header is invalid." }
        return tokenType.cast(BearerTokenAuthenticationToken(token))
    }
}
