/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring.security7

import kotlinx.rpc.grpc.getAll
import org.springframework.security.authentication.BadCredentialsException
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.oauth2.server.resource.authentication.BearerTokenAuthenticationToken
import java.nio.charset.StandardCharsets
import java.util.Base64

internal fun extractBasicAuthentication(call: GrpcSecuredCall): UsernamePasswordAuthenticationToken? {
    val value = authorizationHeader(call) ?: return null
    val encoded = value.takeIf { it.startsWith("Basic ", ignoreCase = true) }?.substringAfter(' ') ?: return null
    val decoded = try {
        String(Base64.getDecoder().decode(encoded), StandardCharsets.UTF_8)
    } catch (cause: IllegalArgumentException) {
        throw BadCredentialsException("The Basic authorization header is invalid.", cause)
    }
    val separator = decoded.indexOf(':')
    if (separator < 0) {
        throw BadCredentialsException("The Basic authorization header is invalid.")
    }
    return UsernamePasswordAuthenticationToken.unauthenticated(
        decoded.substring(0, separator),
        decoded.substring(separator + 1),
    )
}

internal fun extractBearerAuthentication(call: GrpcSecuredCall): BearerTokenAuthenticationToken? {
    val value = authorizationHeader(call) ?: return null
    val token = value.takeIf { it.startsWith("Bearer ", ignoreCase = true) }?.substringAfter(' ') ?: return null
    if (token.isBlank()) {
        throw BadCredentialsException("The Bearer authorization header is invalid.")
    }
    return BearerTokenAuthenticationToken(token)
}

internal fun authorizationHeader(call: GrpcSecuredCall): String? {
    val values = call.requestHeaders.getAll("authorization")
    if (values.size > 1) {
        throw BadCredentialsException("The authorization header must have one value.")
    }
    return values.singleOrNull()
}
