/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring.boot4.security

import kotlinx.rpc.grpc.server.spring.security7.GrpcServerSecurityInterceptor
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
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration
import org.springframework.security.config.annotation.authentication.configuration.EnableGlobalAuthentication
import org.springframework.security.oauth2.jwt.JwtDecoder
import org.springframework.security.oauth2.server.resource.authentication.BearerTokenAuthenticationToken
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationProvider
import org.springframework.security.oauth2.server.resource.authentication.OpaqueTokenAuthenticationProvider
import org.springframework.security.oauth2.server.resource.introspection.OpaqueTokenIntrospector

@AutoConfiguration(
    afterName = [
        "kotlinx.rpc.grpc.server.spring.boot4.GrpcServerAutoConfiguration",
        "org.springframework.boot.security.autoconfigure.SecurityAutoConfiguration",
        "org.springframework.boot.security.oauth2.server.resource.autoconfigure.OAuth2ResourceServerAutoConfiguration",
        "org.springframework.boot.security.oauth2.server.resource.autoconfigure.servlet.OAuth2ResourceServerAutoConfiguration",
    ]
)
@ConditionalOnClass(GrpcServerSecurityInterceptor::class)
@ConditionalOnBooleanProperty(
    name = ["kotlinx.rpc.grpc.server.enabled", "kotlinx.rpc.grpc.server.security.enabled"],
    matchIfMissing = true,
)
@EnableConfigurationProperties(GrpcServerSecurityProperties::class)
@EnableGlobalAuthentication
@Import(
    JwtAuthenticationProviderConfiguration::class,
    OpaqueTokenAuthenticationProviderConfiguration::class,
    BearerTokenGrpcServerSecurityConfiguration::class,
    BasicGrpcServerSecurityConfiguration::class,
)
internal class GrpcServerSecurityAutoConfiguration {
    @Bean
    @Lazy
    @ConditionalOnMissingBean(GrpcServerSecurity::class)
    fun grpcServerSecurity(
        authenticationConfiguration: AuthenticationConfiguration,
        authenticationProviders: ObjectProvider<GrpcBearerTokenAuthenticationProvider>,
    ): GrpcServerSecurity {
        val parentAuthenticationManager: AuthenticationManager? = authenticationConfiguration.authenticationManager
        return GrpcServerSecurity(authenticationProviders.orderedStream().toList(), parentAuthenticationManager)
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
    ): GrpcBearerTokenAuthenticationProvider =
        GrpcBearerTokenAuthenticationProvider(JwtAuthenticationProvider(jwtDecoder))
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
    ): GrpcBearerTokenAuthenticationProvider =
        GrpcBearerTokenAuthenticationProvider(OpaqueTokenAuthenticationProvider(introspector))
}

@Configuration(proxyBeanMethods = false)
@ConditionalOnClass(BearerTokenAuthenticationToken::class)
@ConditionalOnMissingBean(GrpcServerSecurityInterceptor::class)
internal class BearerTokenGrpcServerSecurityConfiguration {
    @Bean
    fun grpcServerSecurityInterceptor(security: GrpcServerSecurity): GrpcServerSecurityInterceptor =
        security.interceptor {
            httpBasic()
            bearerToken()
        }
}

@Configuration(proxyBeanMethods = false)
@ConditionalOnMissingBean(GrpcServerSecurityInterceptor::class)
internal class BasicGrpcServerSecurityConfiguration {
    @Bean
    fun grpcServerSecurityInterceptor(security: GrpcServerSecurity): GrpcServerSecurityInterceptor =
        security.interceptor { httpBasic() }
}
