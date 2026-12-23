/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring.security7

import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyOpen
import org.springframework.security.core.Authentication

/**
 * Reads the credentials of a gRPC call.
 *
 * Implement it for credentials that `httpBasic()` and `bearerToken()` of [GrpcServerSecurityDsl] don't read, for
 * example an API key header. Register it with [GrpcServerSecurityDsl.authenticationExtractor].
 */
@IntentionallyOpen(reason = ExemptionReason.API_DESIGN)
public fun interface GrpcAuthenticationExtractor {
    /**
     * Returns the credentials of [call] as a token that isn't authenticated, or `null` when [call] has no credentials
     * in the format of this extractor.
     *
     * The interceptor passes the token to its `AuthenticationManager`. To reject malformed credentials, throw an
     * `AuthenticationException`. The call then gets the status `UNAUTHENTICATED`.
     */
    public fun extract(call: GrpcSecuredCall): Authentication?
}
