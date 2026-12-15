/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring.boot4.security

import io.grpc.Status
import kotlinx.coroutines.flow.Flow
import kotlinx.rpc.grpc.GrpcStatusException
import kotlinx.rpc.grpc.append
import kotlinx.rpc.grpc.client.GrpcClient
import kotlinx.rpc.grpc.client.GrpcClientCallScope
import kotlinx.rpc.grpc.client.GrpcClientInterceptor
import kotlinx.rpc.grpc.server.spring.security7.GrpcServerSecurityInterceptor
import kotlinx.rpc.grpc.server.spring7.GrpcServerLifecycle
import kotlinx.rpc.grpc.status
import kotlinx.rpc.grpc.test.GreeterService
import kotlinx.rpc.grpc.test.HelloReply
import kotlinx.rpc.grpc.test.HelloRequest
import kotlinx.rpc.withService
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.SpringBootConfiguration
import org.springframework.boot.autoconfigure.EnableAutoConfiguration
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.context.annotation.AnnotationConfigApplicationContext
import org.springframework.context.annotation.Bean
import org.springframework.core.env.MapPropertySource
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.core.userdetails.User
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.provisioning.InMemoryUserDetailsManager
import java.util.Base64
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.time.Duration.Companion.seconds

@SpringBootTest(
    classes = [GrpcServerSecurityTestApplication::class],
    properties = ["kotlinx.rpc.grpc.server.port=0"],
)
class GrpcServerSecurityIntegrationTest {
    @Autowired
    private lateinit var lifecycle: GrpcServerLifecycle

    @Test
    suspend fun basicWorksWithoutOAuth2ResourceServerOnTheClassPath(): Unit {
        val context = createContextWithoutResourceServer()
        try {
            val port = context.getBean(GrpcServerLifecycle::class.java).port
            assertEquals("Hello, ada", greet(port, basicHeader("ada", "password")))
            assertEquals(Status.Code.UNAUTHENTICATED, statusOf { greet(port, "Bearer token") })
        } finally {
            context.close()
        }
    }

    @Test
    suspend fun callWithoutCredentialsIsUnauthenticated(): Unit {
        assertEquals(Status.Code.UNAUTHENTICATED, statusOf { greet(lifecycle.port, authorization = null) })
    }

    @Test
    suspend fun callWithWrongPasswordIsUnauthenticated(): Unit {
        assertEquals(Status.Code.UNAUTHENTICATED, statusOf { greet(lifecycle.port, basicHeader("ada", "wrong")) })
    }

    @Test
    suspend fun authenticatedCallReachesTheSecuredMethod(): Unit {
        assertEquals("Hello, ada", greet(lifecycle.port, basicHeader("ada", "password")))
    }

    @Test
    suspend fun methodSecurityDeniesAUserWithoutTheRole(): Unit {
        assertEquals(
            Status.Code.PERMISSION_DENIED,
            statusOf { greet(lifecycle.port, basicHeader("guest", "password")) },
        )
    }
}

private fun createContextWithoutResourceServer(): AnnotationConfigApplicationContext {
    val classLoader = OptionalResourceServerClassLoader(
        GrpcServerSecurityIntegrationTest::class.java.classLoader,
        hideAllOAuth2 = true,
    )
    val securityConfiguration = classLoader.loadClass(
        "kotlinx.rpc.grpc.server.spring.boot4.security.GrpcServerSecurityAutoConfiguration"
    )
    val serverConfiguration = classLoader.loadClass(
        "kotlinx.rpc.grpc.server.spring.boot4.GrpcServerAutoConfiguration"
    )
    return AnnotationConfigApplicationContext().apply {
        this.classLoader = classLoader
        environment.propertySources.addFirst(
            MapPropertySource("test", mapOf("kotlinx.rpc.grpc.server.port" to "0"))
        )
        beanFactory.registerSingleton("userDetailsService", testUsers())
        beanFactory.registerSingleton("greeter", PrincipalGreeterService())
        withContextClassLoader(classLoader) {
            register(serverConfiguration, securityConfiguration)
            refresh()
        }
    }
}

@SpringBootTest(
    classes = [GrpcServerCallRulesTestApplication::class],
    properties = ["kotlinx.rpc.grpc.server.port=0"],
)
class GrpcServerCallRulesIntegrationTest {
    @Autowired
    private lateinit var lifecycle: GrpcServerLifecycle

    @Test
    suspend fun callRuleRejectsACallWithoutCredentials(): Unit {
        assertEquals(Status.Code.UNAUTHENTICATED, statusOf { greet(lifecycle.port, authorization = null) })
    }

    @Test
    suspend fun callRuleDeniesAUserWithoutTheRole(): Unit {
        assertEquals(
            Status.Code.PERMISSION_DENIED,
            statusOf { greet(lifecycle.port, basicHeader("guest", "password")) },
        )
    }

    @Test
    suspend fun callRuleGrantsAUserWithTheRole(): Unit {
        assertEquals("Hello, ada", greet(lifecycle.port, basicHeader("ada", "password")))
    }
}

private suspend fun statusOf(call: suspend () -> Unit): Status.Code =
    assertFailsWith<GrpcStatusException> { call() }.status.code

private suspend fun greet(port: Int, authorization: String?): String {
    val client = GrpcClient("127.0.0.1", port) {
        credentials = plaintext()
        intercept(authorizationInterceptor(authorization))
    }
    try {
        return client.withService<GreeterService>().sayHello(HelloRequest { name = "Junie" }).message
    } finally {
        client.shutdownNow()
        client.awaitTermination(15.seconds)
    }
}

private fun authorizationInterceptor(authorization: String?): GrpcClientInterceptor =
    object : GrpcClientInterceptor {
        override fun <Request, Response> GrpcClientCallScope<Request, Response>.intercept(
            request: Flow<Request>,
        ): Flow<Response> {
            if (authorization != null) {
                requestHeaders.append("authorization", authorization)
            }
            return proceed(request)
        }
    }

private fun basicHeader(username: String, password: String): String =
    "Basic ${Base64.getEncoder().encodeToString("$username:$password".toByteArray())}"

private fun testUsers(): UserDetailsService = InMemoryUserDetailsManager(
    User.withUsername("ada").password("{noop}password").roles("USER").build(),
    User.withUsername("guest").password("{noop}password").authorities("ROLE_GUEST").build(),
)

@SpringBootConfiguration(proxyBeanMethods = false)
@EnableAutoConfiguration
@EnableMethodSecurity
class GrpcServerSecurityTestApplication {
    @Bean
    fun greeter(): GreeterService = SecuredGreeterService()

    @Bean
    fun userDetailsService(): UserDetailsService = testUsers()
}

@SpringBootConfiguration(proxyBeanMethods = false)
@EnableAutoConfiguration
class GrpcServerCallRulesTestApplication {
    @Bean
    fun greeter(): GreeterService = PrincipalGreeterService()

    @Bean
    fun userDetailsService(): UserDetailsService = testUsers()

    @Bean
    fun grpcServerSecurityInterceptor(authenticationManager: AuthenticationManager): GrpcServerSecurityInterceptor =
        GrpcServerSecurityInterceptor(authenticationManager) {
            httpBasic()
            authorizeCalls {
                authorize(service<GreeterService>(), hasRole("USER"))
                authorize(anyCall, denyAll)
            }
        }
}

private class PrincipalGreeterService : GreeterService {
    override suspend fun sayHello(message: HelloRequest): HelloReply =
        HelloReply { this.message = "Hello, ${SecurityContextHolder.getContext().authentication?.name}" }
}

open class SecuredGreeterService : GreeterService {
    @PreAuthorize("hasRole('USER')")
    override suspend fun sayHello(message: HelloRequest): HelloReply =
        HelloReply { this.message = "Hello, ${SecurityContextHolder.getContext().authentication?.name}" }
}
