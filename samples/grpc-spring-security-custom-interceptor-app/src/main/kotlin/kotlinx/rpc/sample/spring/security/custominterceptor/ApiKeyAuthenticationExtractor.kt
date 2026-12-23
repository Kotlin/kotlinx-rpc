/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.sample.spring.security.custominterceptor

import kotlinx.rpc.grpc.getAll
import kotlinx.rpc.grpc.server.spring.security7.GrpcAuthenticationExtractor
import kotlinx.rpc.grpc.server.spring.security7.GrpcSecuredCall
import org.springframework.security.authentication.BadCredentialsException
import org.springframework.security.core.Authentication

class ApiKeyAuthenticationExtractor : GrpcAuthenticationExtractor {
    override fun extract(call: GrpcSecuredCall): Authentication? {
        val values = call.requestHeaders.getAll("x-api-key")
        if (values.isEmpty()) {
            return null
        }
        if (values.size != 1 || values.single().isBlank()) {
            throw BadCredentialsException("The x-api-key header is invalid.")
        }
        return ApiKeyAuthenticationToken(values.single())
    }
}