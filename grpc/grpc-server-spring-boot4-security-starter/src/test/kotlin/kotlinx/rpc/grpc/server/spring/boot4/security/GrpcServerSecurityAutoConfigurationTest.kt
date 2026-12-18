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
import org.springframework.security.authentication.AuthenticationProvider
import org.springframework.security.authentication.BadCredentialsException
import org.springframework.security.authentication.ProviderManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.Authentication
import org.springframework.security.core.AuthenticationException
import org.springframework.security.core.userdetails.User
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.security.oauth2.jwt.JwtDecoder
import org.springframework.security.oauth2.server.resource.authentication.BearerTokenAuthenticationToken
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
            val authentication = context.getBean(GrpcServerSecurity::class.java).authenticationManager.authenticate(
                UsernamePasswordAuthenticationToken.unauthenticated("ada", "password")
            )
            assertTrue(authentication.isAuthenticated)
        }
    }

    @Test
    fun userDetailsServiceCreatesTheDefaultInterceptorWithoutResourceServer(): Unit {
        val (runner, classLoader) = isolatedContextRunner()
        withContextClassLoader(classLoader) {
            runner.withUserConfiguration(UserDetailsConfiguration::class.java).run { context ->
                assertNull(context.startupFailure)
                val authentication = context.getBean(GrpcServerSecurity::class.java).authenticationManager.authenticate(
                    UsernamePasswordAuthenticationToken.unauthenticated("ada", "password")
                )
                assertTrue(authentication.isAuthenticated)
            }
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
            assertNotNull(context.getBean(GrpcBearerTokenAuthenticationProvider::class.java))
            assertNotNull(context.getBean(GrpcServerSecurityInterceptor::class.java))
        }
    }

    @Test
    fun jwtDecoderDoesNotPublishGlobalAuthenticationBeans(): Unit {
        contextRunner.withUserConfiguration(JwtDecoderConfiguration::class.java).run { context ->
            assertNull(context.startupFailure)
            assertTrue(context.getBeanNamesForType(AuthenticationManager::class.java).isEmpty())
            assertTrue(context.getBeanNamesForType(AuthenticationProvider::class.java).isEmpty())
            val manager = context.getBean(GrpcServerSecurity::class.java).authenticationManager as ProviderManager
            assertEquals(1, manager.providers.size)
            assertFailsWith<AuthenticationException> {
                manager.authenticate(UsernamePasswordAuthenticationToken.unauthenticated("ada", "password"))
            }
        }
    }

    @Test
    fun userDetailsServiceAndJwtDecoderAuthenticatePasswordsAndBearerTokens(): Unit {
        contextRunner
            .withUserConfiguration(UserDetailsConfiguration::class.java, JwtDecoderConfiguration::class.java)
            .run { context ->
                assertNull(context.startupFailure)
                val manager = context.getBean(GrpcServerSecurity::class.java).authenticationManager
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
                context.getBean(GrpcServerSecurity::class.java).authenticationManager.authenticate(
                    UsernamePasswordAuthenticationToken.unauthenticated("ada", "password")
                )
            }
        }
    }

    @Test
    fun applicationAuthenticationManagerIsTheParent(): Unit {
        contextRunner.withUserConfiguration(ApplicationAuthenticationManagerConfiguration::class.java).run { context ->
            assertNull(context.startupFailure)
            val security = context.getBean(GrpcServerSecurity::class.java)
            val manager = security.authenticationManager as ProviderManager
            assertEquals(
                "application",
                manager.authenticate(UsernamePasswordAuthenticationToken.unauthenticated("ada", "password")).name,
            )
        }
    }

    @Test
    fun oneApplicationAuthenticationProviderConfiguresTheParent(): Unit {
        contextRunner.withUserConfiguration(SingleAuthenticationProviderConfiguration::class.java).run { context ->
            assertNull(context.startupFailure)
            val authentication = context.getBean(GrpcServerSecurity::class.java).authenticationManager.authenticate(
                UsernamePasswordAuthenticationToken.unauthenticated("provider", "password")
            )
            assertEquals("provider", authentication.name)
        }
    }

    @Test
    fun multipleApplicationAuthenticationProvidersRequireAnExplicitManager(): Unit {
        contextRunner.withUserConfiguration(MultipleAuthenticationProvidersConfiguration::class.java).run { context ->
            val failure = assertNotNull(context.startupFailure)
            assertTrue(
                failure.causes().any {
                    it is GrpcServerConfigurationException &&
                        it.message.orEmpty().contains("no authentication source")
                }
            )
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
    fun missingResourceServerDependencyIsNamedForJwtDecoder(): Unit {
        val (runner, classLoader) = isolatedContextRunner()
        withContextClassLoader(classLoader) {
            runner.withUserConfiguration(JwtDecoderConfiguration::class.java).run { context ->
                val failure = assertNotNull(context.startupFailure)
                assertTrue(
                    failure.causes().any {
                        it is GrpcServerConfigurationException &&
                            it.message.orEmpty().contains("spring-security-oauth2-resource-server")
                    }
                )
            }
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

private fun isolatedContextRunner(
    hideAllOAuth2: Boolean = false,
): Pair<ApplicationContextRunner, ClassLoader> {
    val classLoader = OptionalResourceServerClassLoader(
        GrpcServerSecurityAutoConfigurationTest::class.java.classLoader,
        hideAllOAuth2,
    )
    val autoConfiguration = classLoader.loadClass(
        "kotlinx.rpc.grpc.server.spring.boot4.security.GrpcServerSecurityAutoConfiguration"
    )
    return ApplicationContextRunner()
        .withClassLoader(classLoader)
        .withConfiguration(AutoConfigurations.of(autoConfiguration)) to classLoader
}

internal inline fun <T> withContextClassLoader(classLoader: ClassLoader, block: () -> T): T {
    val thread = Thread.currentThread()
    val previousClassLoader = thread.contextClassLoader
    thread.contextClassLoader = classLoader
    return try {
        block()
    } finally {
        thread.contextClassLoader = previousClassLoader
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

@Configuration(proxyBeanMethods = false)
class ApplicationAuthenticationManagerConfiguration {
    @Bean
    fun authenticationManager(): AuthenticationManager = AuthenticationManager {
        UsernamePasswordAuthenticationToken.authenticated("application", null, emptyList())
    }
}

@Configuration(proxyBeanMethods = false)
class SingleAuthenticationProviderConfiguration {
    @Bean
    fun authenticationProvider(): AuthenticationProvider = testAuthenticationProvider()
}

@Configuration(proxyBeanMethods = false)
class MultipleAuthenticationProvidersConfiguration {
    @Bean
    fun firstAuthenticationProvider(): AuthenticationProvider = testAuthenticationProvider()

    @Bean
    fun secondAuthenticationProvider(): AuthenticationProvider = testAuthenticationProvider()
}

private fun testAuthenticationProvider(): AuthenticationProvider = object : AuthenticationProvider {
    override fun authenticate(authentication: Authentication): Authentication? {
        if (authentication.principal != "provider" || authentication.credentials != "password") {
            throw BadCredentialsException("The credentials were not accepted.")
        }
        return UsernamePasswordAuthenticationToken.authenticated("provider", null, emptyList())
    }

    override fun supports(authentication: Class<*>): Boolean =
        UsernamePasswordAuthenticationToken::class.java.isAssignableFrom(authentication)
}

private fun Throwable.causes(): Sequence<Throwable> = generateSequence(this) { it.cause }

internal class OptionalResourceServerClassLoader(
    parent: ClassLoader,
    hideAllOAuth2: Boolean = false,
) : ClassLoader(parent) {
    private val hiddenPackage = if (hideAllOAuth2) {
        OAUTH2_PACKAGE
    } else {
        RESOURCE_SERVER_PACKAGE
    }

    override fun loadClass(name: String, resolve: Boolean): Class<*> {
        val loaded = synchronized(getClassLoadingLock(name)) {
            findLoadedClass(name) ?: when {
                name.startsWith(hiddenPackage) -> throw ClassNotFoundException(name)
                CHILD_FIRST_PACKAGES.any(name::startsWith) -> findClass(name)
                else -> parent.loadClass(name)
            }
        }
        if (resolve) {
            resolveClass(loaded)
        }
        return loaded
    }

    override fun findClass(name: String): Class<*> {
        val resource = name.replace('.', '/') + ".class"
        val bytes = parent.getResourceAsStream(resource)?.use { it.readBytes() } ?: throw ClassNotFoundException(name)
        return defineClass(name, bytes, 0, bytes.size)
    }

    private companion object {
        const val OAUTH2_PACKAGE: String = "org.springframework.security.oauth2."
        const val RESOURCE_SERVER_PACKAGE: String = "org.springframework.security.oauth2.server.resource."
        val CHILD_FIRST_PACKAGES: List<String> = listOf(
            "kotlinx.rpc.grpc.server.spring.boot4.security.",
            "kotlinx.rpc.grpc.server.spring.security7.",
        )
    }
}
