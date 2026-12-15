/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring.boot4.security

import kotlinx.rpc.grpc.server.spring.security7.GrpcServerSecurityInterceptor
import kotlinx.rpc.grpc.server.spring7.GrpcServerConfigurationException
import org.springframework.beans.factory.ObjectProvider
import org.springframework.boot.autoconfigure.AutoConfiguration
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean
import org.springframework.boot.autoconfigure.condition.ConditionalOnBooleanProperty
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Lazy
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.AuthenticationProvider
import org.springframework.security.authentication.ProviderManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.authentication.dao.DaoAuthenticationProvider
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.security.oauth2.jwt.JwtDecoder
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationProvider
import org.springframework.security.oauth2.server.resource.authentication.OpaqueTokenAuthenticationProvider
import org.springframework.security.oauth2.server.resource.introspection.OpaqueTokenIntrospector

@AutoConfiguration(
    afterName = [
        "kotlinx.rpc.grpc.server.spring.boot4.GrpcServerAutoConfiguration",
        "org.springframework.boot.security.autoconfigure.SecurityAutoConfiguration",
        "org.springframework.boot.security.oauth2.server.resource.autoconfigure.OAuth2ResourceServerAutoConfiguration",
    ]
)
@ConditionalOnClass(GrpcServerSecurityInterceptor::class)
@ConditionalOnBooleanProperty(
    name = ["kotlinx.rpc.grpc.server.enabled", "kotlinx.rpc.grpc.server.security.enabled"],
    matchIfMissing = true,
)
@EnableConfigurationProperties(GrpcServerSecurityProperties::class)
internal class GrpcServerSecurityAutoConfiguration {
    @Bean
    @Lazy
    @ConditionalOnMissingBean(AuthenticationManager::class)
    fun grpcServerAuthenticationManager(
        authenticationProviders: ObjectProvider<AuthenticationProvider>,
        userDetailsService: ObjectProvider<UserDetailsService>,
        passwordEncoder: ObjectProvider<PasswordEncoder>,
    ): AuthenticationManager {
        val declaredProviders = authenticationProviders.orderedStream().toList()
        val supportsPasswords = declaredProviders.any { it.supports(UsernamePasswordAuthenticationToken::class.java) }
        val userDetailsProvider = userDetailsService.getIfUnique()
            ?.takeUnless { supportsPasswords }
            ?.let { userDetailsAuthenticationProvider(it, passwordEncoder.getIfUnique()) }
        val providers = declaredProviders + listOfNotNull(userDetailsProvider)
        if (providers.isEmpty()) {
            throw GrpcServerConfigurationException(
                "The gRPC server security has no authentication source. Declare a bean of one of these types: " +
                    "AuthenticationManager, AuthenticationProvider, UserDetailsService, JwtDecoder, " +
                    "OpaqueTokenIntrospector."
            )
        }
        return ProviderManager(providers)
    }

    private fun userDetailsAuthenticationProvider(
        userDetailsService: UserDetailsService,
        passwordEncoder: PasswordEncoder?,
    ): DaoAuthenticationProvider = DaoAuthenticationProvider(userDetailsService).apply {
        passwordEncoder?.let(::setPasswordEncoder)
    }

    @Bean
    @ConditionalOnBean(JwtDecoder::class)
    @ConditionalOnMissingBean(JwtAuthenticationProvider::class)
    fun grpcJwtAuthenticationProvider(jwtDecoder: JwtDecoder): JwtAuthenticationProvider =
        JwtAuthenticationProvider(jwtDecoder)

    @Bean
    @ConditionalOnBean(OpaqueTokenIntrospector::class)
    @ConditionalOnMissingBean(OpaqueTokenAuthenticationProvider::class)
    fun grpcOpaqueTokenAuthenticationProvider(
        introspector: OpaqueTokenIntrospector,
    ): OpaqueTokenAuthenticationProvider = OpaqueTokenAuthenticationProvider(introspector)

    @Bean
    @ConditionalOnMissingBean(GrpcServerSecurityInterceptor::class)
    fun grpcServerSecurityInterceptor(
        authenticationManager: AuthenticationManager,
    ): GrpcServerSecurityInterceptor = GrpcServerSecurityInterceptor(authenticationManager) {
        httpBasic()
        bearerToken()
    }
}
