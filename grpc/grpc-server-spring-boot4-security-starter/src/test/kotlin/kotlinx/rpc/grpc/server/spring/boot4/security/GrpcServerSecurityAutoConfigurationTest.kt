/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring.boot4.security

import kotlinx.rpc.grpc.server.spring.security7.GrpcServerSecurityInterceptor
import kotlinx.rpc.grpc.server.spring7.GrpcServerConfigurationException
import org.junit.jupiter.api.Test
import org.springframework.boot.autoconfigure.AutoConfigurations
import org.springframework.boot.test.context.runner.ApplicationContextRunner
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.AuthenticationException
import org.springframework.security.core.userdetails.User
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.security.oauth2.jwt.JwtDecoder
import org.springframework.security.oauth2.server.resource.authentication.BearerTokenAuthenticationToken
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationProvider
import org.springframework.security.oauth2.server.resource.introspection.BadOpaqueTokenException
import org.springframework.security.oauth2.server.resource.introspection.OpaqueTokenIntrospector
import org.springframework.security.provisioning.InMemoryUserDetailsManager
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertSame
import kotlin.test.assertTrue

class GrpcServerSecurityAutoConfigurationTest {
    private val contextRunner: ApplicationContextRunner = ApplicationContextRunner()
        .withConfiguration(AutoConfigurations.of(GrpcServerSecurityAutoConfiguration::class.java))

    @Test
    fun userDetailsServiceCreatesTheDefaultInterceptor(): Unit {
        contextRunner.withUserConfiguration(UserDetailsConfiguration::class.java).run { context ->
            assertNull(context.startupFailure)
            assertTrue(context.containsBean("grpcServerSecurityInterceptor"))
            val authentication = context.getBean(AuthenticationManager::class.java).authenticate(
                UsernamePasswordAuthenticationToken.unauthenticated("ada", "password")
            )
            assertTrue(authentication.isAuthenticated)
        }
    }

    @Test
    fun applicationInterceptorReplacesTheDefault(): Unit {
        contextRunner.withUserConfiguration(CustomInterceptorConfiguration::class.java).run { context ->
            assertNull(context.startupFailure)
            assertFalse(context.containsBean("grpcServerSecurityInterceptor"))
            assertSame(
                context.getBean("customGrpcSecurityInterceptor"),
                context.getBean(GrpcServerSecurityInterceptor::class.java),
            )
        }
    }

    @Test
    fun jwtDecoderCreatesABearerAuthenticationProvider(): Unit {
        contextRunner.withUserConfiguration(JwtDecoderConfiguration::class.java).run { context ->
            assertNull(context.startupFailure)
            assertNotNull(context.getBean(JwtAuthenticationProvider::class.java))
            assertNotNull(context.getBean(GrpcServerSecurityInterceptor::class.java))
        }
    }

    @Test
    fun userDetailsServiceAndJwtDecoderAuthenticatePasswordsAndBearerTokens(): Unit {
        contextRunner
            .withUserConfiguration(UserDetailsConfiguration::class.java, JwtDecoderConfiguration::class.java)
            .run { context ->
                assertNull(context.startupFailure)
                val manager = context.getBean(AuthenticationManager::class.java)
                val password = UsernamePasswordAuthenticationToken.unauthenticated("ada", "password")
                assertEquals("ada", manager.authenticate(password).name)
                assertEquals("ada", manager.authenticate(BearerTokenAuthenticationToken("token")).name)
            }
    }

    @Test
    fun unsupportedCredentialsFailWithTwoAuthenticationProviders(): Unit {
        contextRunner.withUserConfiguration(TwoTokenSourcesConfiguration::class.java).run { context ->
            assertNull(context.startupFailure)
            assertFailsWith<AuthenticationException> {
                context.getBean(AuthenticationManager::class.java).authenticate(
                    UsernamePasswordAuthenticationToken.unauthenticated("ada", "password")
                )
            }
        }
    }

    @Test
    fun missingAuthenticationSourceFailsStartup(): Unit {
        contextRunner.run { context ->
            val failure = assertNotNull(context.startupFailure)
            assertTrue(failure.causes().any { it is GrpcServerConfigurationException })
        }
    }

    @Test
    fun disabledPropertyDisablesSecurityAutoConfiguration(): Unit {
        contextRunner.withPropertyValues("kotlinx.rpc.grpc.server.security.enabled=false").run { context ->
            assertNull(context.startupFailure)
            assertFalse(context.containsBean("grpcServerSecurityInterceptor"))
        }
    }

    @Test
    fun disabledServerDisablesSecurityAutoConfiguration(): Unit {
        contextRunner.withPropertyValues("kotlinx.rpc.grpc.server.enabled=false").run { context ->
            assertNull(context.startupFailure)
            assertFalse(context.containsBean("grpcServerSecurityInterceptor"))
        }
    }
}

@Configuration(proxyBeanMethods = false)
class UserDetailsConfiguration {
    @Bean
    fun userDetailsService(): UserDetailsService = InMemoryUserDetailsManager(
        User.withUsername("ada").password("{noop}password").roles("USER").build()
    )
}

@Configuration(proxyBeanMethods = false)
class CustomInterceptorConfiguration {
    @Bean
    fun customGrpcSecurityInterceptor(): GrpcServerSecurityInterceptor =
        GrpcServerSecurityInterceptor(AuthenticationManager { it }) {
            authenticationExtractor { null }
        }
}

@Configuration(proxyBeanMethods = false)
class JwtDecoderConfiguration {
    @Bean
    fun jwtDecoder(): JwtDecoder = JwtDecoder { token ->
        Jwt.withTokenValue(token)
            .header("alg", "none")
            .claim("sub", "ada")
            .build()
    }
}

@Configuration(proxyBeanMethods = false)
class TwoTokenSourcesConfiguration {
    @Bean
    fun jwtDecoder(): JwtDecoder = JwtDecoder { token ->
        Jwt.withTokenValue(token)
            .header("alg", "none")
            .claim("sub", "ada")
            .build()
    }

    @Bean
    fun opaqueTokenIntrospector(): OpaqueTokenIntrospector = OpaqueTokenIntrospector { token ->
        throw BadOpaqueTokenException("The token $token is not active.")
    }
}

private fun Throwable.causes(): Sequence<Throwable> = generateSequence(this) { it.cause }
