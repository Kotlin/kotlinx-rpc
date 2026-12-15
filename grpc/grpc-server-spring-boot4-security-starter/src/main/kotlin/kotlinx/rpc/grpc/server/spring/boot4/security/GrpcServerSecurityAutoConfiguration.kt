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
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Import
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
import org.springframework.util.ClassUtils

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
@Import(JwtAuthenticationProviderConfiguration::class, OpaqueTokenAuthenticationProviderConfiguration::class)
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
            val authenticationSourceMessage = if (ClassUtils.isPresent(
                    RESOURCE_SERVER_AUTHENTICATION_PROVIDER,
                    ClassUtils.getDefaultClassLoader(),
                )
            ) {
                "Declare an AuthenticationProvider, UserDetailsService, JwtDecoder, or OpaqueTokenIntrospector bean."
            } else {
                "Declare an AuthenticationProvider or UserDetailsService bean. Add " +
                    "org.springframework.security:spring-security-oauth2-resource-server to use JwtDecoder or " +
                    "OpaqueTokenIntrospector."
            }
            throw GrpcServerConfigurationException(
                "The gRPC server security has no authentication source. $authenticationSourceMessage"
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
    @ConditionalOnMissingBean(GrpcServerSecurityInterceptor::class)
    fun grpcServerSecurityInterceptor(
        authenticationManager: AuthenticationManager,
    ): GrpcServerSecurityInterceptor = GrpcServerSecurityInterceptor(authenticationManager) {
        httpBasic()
        if (ClassUtils.isPresent(
                BEARER_TOKEN_AUTHENTICATION_TOKEN,
                ClassUtils.getDefaultClassLoader(),
            )
        ) {
            bearerToken()
        }
    }
}

@Configuration(proxyBeanMethods = false)
@ConditionalOnClass(name = [
    "org.springframework.security.oauth2.jwt.JwtDecoder",
    "org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationProvider",
])
internal class JwtAuthenticationProviderConfiguration {
    @Bean
    @ConditionalOnBean(JwtDecoder::class)
    @ConditionalOnMissingBean(JwtAuthenticationProvider::class)
    fun grpcJwtAuthenticationProvider(
        jwtDecoder: JwtDecoder,
    ): JwtAuthenticationProvider = JwtAuthenticationProvider(jwtDecoder)
}

@Configuration(proxyBeanMethods = false)
@ConditionalOnClass(name = [
    "org.springframework.security.oauth2.server.resource.authentication.OpaqueTokenAuthenticationProvider",
    "org.springframework.security.oauth2.server.resource.introspection.OpaqueTokenIntrospector",
])
internal class OpaqueTokenAuthenticationProviderConfiguration {
    @Bean
    @ConditionalOnBean(OpaqueTokenIntrospector::class)
    @ConditionalOnMissingBean(OpaqueTokenAuthenticationProvider::class)
    fun grpcOpaqueTokenAuthenticationProvider(
        introspector: OpaqueTokenIntrospector,
    ): OpaqueTokenAuthenticationProvider = OpaqueTokenAuthenticationProvider(introspector)
}

private const val RESOURCE_SERVER_AUTHENTICATION_PROVIDER =
    "org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationProvider"

private const val BEARER_TOKEN_AUTHENTICATION_TOKEN =
    "org.springframework.security.oauth2.server.resource.authentication.BearerTokenAuthenticationToken"
