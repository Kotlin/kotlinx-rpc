/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring.boot4.security

import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyWithoutEqualsHashCodeOrToString
import kotlinx.rpc.grpc.server.spring.security7.GrpcServerSecurityDsl
import kotlinx.rpc.grpc.server.spring.security7.GrpcServerSecurityInterceptor
import kotlinx.rpc.grpc.server.spring7.GrpcServerConfigurationException
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.AuthenticationProvider
import org.springframework.security.authentication.ProviderManager

/** Builds gRPC security interceptors from Spring Security authentication and resource-server providers. */
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.API_DESIGN)
public class GrpcServerSecurity internal constructor(
    authenticationProviders: List<GrpcBearerTokenAuthenticationProvider>,
    parentAuthenticationManager: AuthenticationManager?,
) {
    init {
        if (authenticationProviders.isEmpty() && parentAuthenticationManager == null) {
            throw GrpcServerConfigurationException(
                "The gRPC server security has no authentication source. Use one AuthenticationProvider bean, " +
                    "a UserDetailsService bean, or an AuthenticationManager bean. For JWT or opaque token authentication, " +
                    "add org.springframework.security:spring-security-oauth2-resource-server and declare a " +
                    "JwtDecoder or OpaqueTokenIntrospector bean."
            )
        }
    }

    internal val authenticationManager: AuthenticationManager = ProviderManager(
        authenticationProviders.map(GrpcBearerTokenAuthenticationProvider::provider),
        parentAuthenticationManager,
    )

    /** Builds an interceptor that reads credentials and applies the rules in [configure]. */
    public fun interceptor(configure: GrpcServerSecurityDsl.() -> Unit): GrpcServerSecurityInterceptor =
        GrpcServerSecurityInterceptor(authenticationManager, configure)
}

internal class GrpcBearerTokenAuthenticationProvider(
    internal val provider: AuthenticationProvider,
)