/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring.security7

import hello.HelloRequest
import hello.HelloResponse
import hello.HelloService
import io.grpc.Status
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.single
import kotlinx.coroutines.reactor.ReactorContext
import kotlinx.coroutines.reactor.awaitSingle
import kotlinx.coroutines.withContext
import kotlinx.rpc.grpc.GrpcStatus
import kotlinx.rpc.grpc.GrpcStatusCode
import kotlinx.rpc.grpc.GrpcStatusException
import kotlinx.rpc.grpc.append
import kotlinx.rpc.grpc.client.GrpcClient
import kotlinx.rpc.grpc.client.GrpcClientCallScope
import kotlinx.rpc.grpc.client.GrpcClientInterceptor
import kotlinx.rpc.grpc.server.GrpcServerCallScope
import kotlinx.rpc.grpc.server.GrpcServerInterceptor
import kotlinx.rpc.grpc.server.spring7.GrpcServerConfigurationException
import kotlinx.rpc.grpc.server.spring7.EnableGrpcServer
import kotlinx.rpc.grpc.server.spring7.GrpcServerCustomizer
import kotlinx.rpc.grpc.test.GreeterService
import kotlinx.rpc.grpc.test.HelloReply
import kotlinx.rpc.grpc.test.HelloRequest as GreeterRequest
import kotlinx.rpc.withService
import org.junit.jupiter.api.Test
import org.springframework.context.annotation.AnnotationConfigApplicationContext
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.access.prepost.PostAuthorize
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.BadCredentialsException
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity
import org.springframework.security.config.annotation.method.configuration.EnableReactiveMethodSecurity
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.core.context.ReactiveSecurityContextHolder
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.security.oauth2.jwt.JwtDecoder
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationProvider as ResourceServerJwtAuthenticationProvider
import java.lang.reflect.InvocationTargetException
import java.util.Base64
import java.util.concurrent.CopyOnWriteArrayList
import reactor.core.publisher.Mono
import reactor.util.context.Context
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertIs
import kotlin.test.assertTrue
import kotlin.time.Duration.Companion.seconds

class GrpcServerSecurityIntegrationTest {
    @Test
    suspend fun httpBasicWorksWithoutOAuth2ResourceServerOnTheClassPath(): Unit {
        val interceptor = isolatedInterceptor("httpBasic")
        val context = createServer(listOf(interceptor), BasicServerConfiguration::class.java, GreeterServiceImpl())
        try {
            assertEquals("Hello, Junie", greet(context, basicHeader("ada", "password")))
        } finally {
            context.close()
        }
    }

    @Test
    suspend fun httpBasicWorksWithoutReactorOnTheClassPath(): Unit {
        val interceptor = isolatedInterceptor("httpBasic", hideReactor = true)
        val context = createServer(listOf(interceptor), BasicServerConfiguration::class.java, GreeterServiceImpl())
        try {
            assertEquals("Hello, Junie", greet(context, basicHeader("ada", "password")))
        } finally {
            context.close()
        }
    }

    @Test
    fun bearerTokenRequiresOAuth2ResourceServerOnTheClassPath(): Unit {
        val classLoader = IsolatedSecurityClassLoader(javaClass.classLoader)
        val dslClass = classLoader.loadClass("kotlinx.rpc.grpc.server.spring.security7.GrpcServerSecurityDsl")
        val dsl = dslClass.getDeclaredConstructor().newInstance()
        val failure = assertFailsWith<InvocationTargetException> {
            dslClass.getMethod("bearerToken").invoke(dsl)
        }.targetException

        assertIs<GrpcServerConfigurationException>(failure)
        assertTrue(failure.message.orEmpty().contains("spring-security-oauth2-resource-server"))
    }

    @Test
    suspend fun basicAuthenticationRejectsMissingInvalidAndUnsupportedCredentials(): Unit {
        val context = createServer(securityInterceptor { httpBasic() }, GreeterServiceImpl())
        try {
            assertEquals(Status.Code.UNAUTHENTICATED, status(context, null))
            assertEquals(Status.Code.UNAUTHENTICATED, status(context, basicHeader("ada", "wrong")))
            assertEquals(Status.Code.UNAUTHENTICATED, status(context, "Bearer not-configured"))
            assertEquals("Hello, Junie", greet(context, basicHeader("ada", "password")))
        } finally {
            context.close()
        }
    }

    @Test
    suspend fun customExtractorDoesNotIgnoreDuplicateAuthorizationValues(): Unit {
        val interceptor = securityInterceptor {
            authenticationExtractor {
                UsernamePasswordAuthenticationToken.unauthenticated("ada", "password")
            }
            authorizeCalls { authorize(anyCall, authenticated) }
        }
        val context = createServer(interceptor, GreeterServiceImpl())
        try {
            val exception = assertFailsWith<GrpcStatusException> {
                greetWithHeaders(
                    context,
                    listOf(basicHeader("ada", "password"), basicHeader("ada", "password")),
                )
            }
            assertEquals(Status.Code.UNAUTHENTICATED, exception.status.code)
        } finally {
            context.close()
        }
    }

    @Test
    suspend fun securityContextFollowsDispatcherChangesAndDoesNotLeakBetweenCalls(): Unit {
        val interceptor = securityInterceptor {
            httpBasic()
            authorizeCalls { authorize(anyCall, permitAll) }
        }
        val context = createServer(interceptor, ContextGreeterService())
        try {
            assertEquals("ada", greet(context, basicHeader("ada", "password")))
            assertEquals("anonymousUser", greet(context, null))
            assertEquals("ada", greet(context, basicHeader("ada", "password")))
        } finally {
            context.close()
        }
    }

    @Test
    suspend fun firstMatchingServiceRuleDecidesAccess(): Unit {
        val interceptor = securityInterceptor {
            httpBasic()
            authorizeCalls {
                authorize(service<GreeterService>(), permitAll)
                authorize(anyCall, denyAll)
            }
        }
        val context = createServer(interceptor, GreeterServiceImpl())
        try {
            assertEquals("Hello, Junie", greet(context, null))
        } finally {
            context.close()
        }
    }

    @Test
    suspend fun unmatchedAuthenticatedCallIsDenied(): Unit {
        val interceptor = securityInterceptor {
            httpBasic()
            authorizeCalls { authorize("unrelated.Service/*", permitAll) }
        }
        val context = createServer(interceptor, GreeterServiceImpl())
        try {
            assertEquals(Status.Code.PERMISSION_DENIED, status(context, basicHeader("ada", "password")))
        } finally {
            context.close()
        }
    }

    @Test
    suspend fun laterInterceptorRunsWithTheSecurityContext(): Unit {
        val principals = CopyOnWriteArrayList<String>()
        val recorder = object : GrpcServerInterceptor {
            override fun <Request, Response> GrpcServerCallScope<Request, Response>.intercept(
                request: Flow<Request>,
            ): Flow<Response> {
                principals += SecurityContextHolder.getContext().authentication?.name ?: "anonymous"
                return proceed(request)
            }
        }
        val context = createServer(
            listOf(securityInterceptor { httpBasic() }, recorder),
            BasicServerConfiguration::class.java,
            GreeterServiceImpl(),
        )
        try {
            greet(context, basicHeader("ada", "password"))
            assertEquals(listOf("ada"), principals.toList())
        } finally {
            context.close()
        }
    }

    @Test
    suspend fun earlierInterceptorReactorContextReachesTheService(): Unit {
        val contextInterceptor = object : GrpcServerInterceptor {
            override fun <Request, Response> GrpcServerCallScope<Request, Response>.intercept(
                request: Flow<Request>,
            ): Flow<Response> = flow { emitAll(proceed(request)) }
                .flowOn(ReactorContext(Context.of("traceId", "trace-123")))
        }
        val context = createServer(
            listOf(contextInterceptor, securityInterceptor { httpBasic() }),
            BasicServerConfiguration::class.java,
            ContextAwareGreeterService(),
        )
        try {
            assertEquals("trace-123:ada", greet(context, basicHeader("ada", "password")))
        } finally {
            context.close()
        }
    }

    @Test
    suspend fun handlerStatusReachesTheClient(): Unit {
        val context = createServer(securityInterceptor { httpBasic() }, FailingGreeterService())
        try {
            assertEquals(Status.Code.NOT_FOUND, status(context, basicHeader("ada", "password")))
        } finally {
            context.close()
        }
    }

    @Test
    suspend fun methodSecurityProtectsSuspendServiceMethods(): Unit {
        val context = createServer(
            interceptor = securityInterceptor { httpBasic() },
            configuration = MethodSecurityConfiguration::class.java,
        )
        try {
            assertEquals("Hello, Junie", greet(context, basicHeader("ada", "password")))
            assertEquals(Status.Code.PERMISSION_DENIED, status(context, basicHeader("guest", "password")))
        } finally {
            context.close()
        }
    }

    @Test
    suspend fun methodSecurityAllowsAnAnonymousCallWithPermitAll(): Unit {
        val context = createServer(
            interceptor = securityInterceptor {
                httpBasic()
                authorizeCalls { authorize(anyCall, permitAll) }
            },
            configuration = AnonymousMethodSecurityConfiguration::class.java,
        )
        try {
            assertEquals("Hello, Junie", greet(context, null))
        } finally {
            context.close()
        }
    }

    @Test
    suspend fun methodSecurityReportsDeniedAnonymousCallAsUnauthenticated(): Unit {
        val context = createServer(
            interceptor = securityInterceptor {
                httpBasic()
                authorizeCalls { authorize(anyCall, permitAll) }
            },
            configuration = MethodSecurityConfiguration::class.java,
        )
        try {
            assertEquals(Status.Code.UNAUTHENTICATED, status(context, null))
        } finally {
            context.close()
        }
    }

    @Test
    suspend fun reactiveMethodSecurityProtectsSuspendAndFlowMethods(): Unit {
        val context = createServer(
            interceptor = securityInterceptor { httpBasic() },
            configuration = ReactiveMethodSecurityConfiguration::class.java,
        )
        try {
            assertEquals("ada", hello(context, basicHeader("ada", "password")))
            assertEquals("ada", streamingHello(context, basicHeader("ada", "password")))
            assertEquals(Status.Code.PERMISSION_DENIED, helloStatus(context, basicHeader("guest", "password")))
            assertEquals(Status.Code.PERMISSION_DENIED, helloStatus(context, basicHeader("restricted", "password")))
        } finally {
            context.close()
        }
    }

    @Test
    suspend fun bearerAuthenticationUsesTheConfiguredJwtDecoder(): Unit {
        val decoder = JwtDecoder { token ->
            Jwt.withTokenValue(token)
                .header("alg", "none")
                .claim("sub", "ada")
                .claim("scope", "greeter:read")
                .build()
        }
        val provider = ResourceServerJwtAuthenticationProvider(decoder)
        val manager = AuthenticationManager { authentication ->
            provider.authenticate(authentication) ?: throw BadCredentialsException("Unsupported token.")
        }
        val context = createServer(securityInterceptor(manager) { bearerToken() }, GreeterServiceImpl())
        try {
            assertEquals("Hello, Junie", greet(context, "Bearer signed-token"))
        } finally {
            context.close()
        }
    }

    private fun createServer(
        interceptor: GrpcServerSecurityInterceptor,
        vararg services: Any,
    ): AnnotationConfigApplicationContext = createServer(
        interceptor,
        BasicServerConfiguration::class.java,
        *services,
    )

    private fun createServer(
        interceptor: GrpcServerSecurityInterceptor,
        configuration: Class<*>,
        vararg services: Any,
    ): AnnotationConfigApplicationContext = createServer(listOf(interceptor), configuration, *services)

    private fun createServer(
        interceptors: List<GrpcServerInterceptor>,
        configuration: Class<*>,
        vararg services: Any,
    ): AnnotationConfigApplicationContext = AnnotationConfigApplicationContext().apply {
        beanFactory.registerSingleton(
            "grpcServerCustomizer",
            GrpcServerCustomizer {
                port = 0
                interceptors.forEach { intercept(it) }
            },
        )
        services.forEachIndexed { index, service -> beanFactory.registerSingleton("service$index", service) }
        register(configuration)
        refresh()
    }

    private suspend fun greet(context: AnnotationConfigApplicationContext, authorization: String?): String =
        greetWithHeaders(context, listOfNotNull(authorization))

    private suspend fun greetWithHeaders(
        context: AnnotationConfigApplicationContext,
        authorizationHeaders: List<String>,
    ): String = withClient(context, authorizationHeaders) { client ->
        client.withService<GreeterService>().sayHello(GreeterRequest { name = "Junie" }).message
    }

    private suspend fun status(context: AnnotationConfigApplicationContext, authorization: String?): Status.Code {
        val exception = assertFailsWith<GrpcStatusException> { greet(context, authorization) }
        return exception.status.code
    }

    private suspend fun hello(context: AnnotationConfigApplicationContext, authorization: String?): String =
        withClient(context, listOfNotNull(authorization)) { client ->
            client.withService<HelloService>().sayHello(HelloRequest { greeting = "Hi" }).reply
        }

    private suspend fun streamingHello(context: AnnotationConfigApplicationContext, authorization: String?): String =
        withClient(context, listOfNotNull(authorization)) { client ->
            client.withService<HelloService>().lotsOfReplies(HelloRequest { greeting = "Hi" }).single().reply
        }

    private suspend fun helloStatus(context: AnnotationConfigApplicationContext, authorization: String?): Status.Code {
        val exception = assertFailsWith<GrpcStatusException> { hello(context, authorization) }
        return exception.status.code
    }

    private suspend fun <T> withClient(
        context: AnnotationConfigApplicationContext,
        authorizationHeaders: List<String>,
        block: suspend (GrpcClient) -> T,
    ): T {
        val lifecycle = context.getBean(kotlinx.rpc.grpc.server.spring7.GrpcServerLifecycle::class.java)
        val client = GrpcClient("127.0.0.1", lifecycle.port) {
            credentials = plaintext()
            intercept(object : GrpcClientInterceptor {
                override fun <Request, Response> GrpcClientCallScope<Request, Response>.intercept(
                    request: Flow<Request>,
                ): Flow<Response> {
                    authorizationHeaders.forEach { authorization ->
                        requestHeaders.append("authorization", authorization)
                    }
                    return proceed(request)
                }
            })
        }
        try {
            return block(client)
        } finally {
            client.shutdownNow()
            client.awaitTermination(15.seconds)
        }
    }

    private fun basicHeader(username: String, password: String): String =
        "Basic ${Base64.getEncoder().encodeToString("$username:$password".toByteArray())}"

    private fun securityInterceptor(
        configure: GrpcServerSecurityDsl.() -> Unit,
    ): GrpcServerSecurityInterceptor = securityInterceptor(testAuthenticationManager, configure)

    private fun securityInterceptor(
        manager: AuthenticationManager,
        configure: GrpcServerSecurityDsl.() -> Unit,
    ): GrpcServerSecurityInterceptor = GrpcServerSecurityInterceptor(manager, configure)

    private fun isolatedInterceptor(methodName: String, hideReactor: Boolean = false): GrpcServerInterceptor {
        val classLoader = IsolatedSecurityClassLoader(javaClass.classLoader, hideReactor)
        val interceptorClass = classLoader.loadClass(
            "kotlinx.rpc.grpc.server.spring.security7.GrpcServerSecurityInterceptor"
        )
        val configure = object : Function1<Any?, Unit> {
            override fun invoke(dsl: Any?): Unit {
                dsl!!.javaClass.getMethod(methodName).invoke(dsl)
            }
        }
        return interceptorClass
            .getConstructor(AuthenticationManager::class.java, Function1::class.java)
            .newInstance(testAuthenticationManager, configure) as GrpcServerInterceptor
    }

    private val testAuthenticationManager: AuthenticationManager = AuthenticationManager { authentication ->
        val credentials = authentication as? UsernamePasswordAuthenticationToken
            ?: throw BadCredentialsException("Unsupported credentials.")
        if (credentials.credentials != "password" || credentials.name !in setOf("ada", "guest", "restricted")) {
            throw BadCredentialsException("Invalid credentials.")
        }
        val authorities = if (credentials.name != "guest") {
            listOf(SimpleGrantedAuthority("ROLE_USER"))
        } else {
            emptyList()
        }
        UsernamePasswordAuthenticationToken.authenticated(credentials.name, null, authorities)
    }
}

private class IsolatedSecurityClassLoader(
    parent: ClassLoader,
    hideReactor: Boolean = false,
) : ClassLoader(parent) {
    private val hiddenPackages: List<String> = listOf(OAUTH2_PACKAGE) +
        if (hideReactor) REACTOR_PACKAGES else emptyList()

    override fun loadClass(name: String, resolve: Boolean): Class<*> {
        val loaded = synchronized(getClassLoadingLock(name)) {
            findLoadedClass(name) ?: when {
                hiddenPackages.any(name::startsWith) -> throw ClassNotFoundException(name)
                name.startsWith(SECURITY_PACKAGE) -> findClass(name)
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
        const val SECURITY_PACKAGE: String = "kotlinx.rpc.grpc.server.spring.security7."
        val REACTOR_PACKAGES: List<String> = listOf("kotlinx.coroutines.reactor.", "reactor.")
    }
}

@Configuration(proxyBeanMethods = false)
@EnableGrpcServer
class BasicServerConfiguration

@Configuration(proxyBeanMethods = false)
@EnableGrpcServer
@EnableMethodSecurity
class MethodSecurityConfiguration {
    @Bean
    fun greeter(): GreeterService = MethodSecuredGreeterService()
}

@Configuration(proxyBeanMethods = false)
@EnableGrpcServer
@EnableReactiveMethodSecurity
class ReactiveMethodSecurityConfiguration {
    @Bean
    fun greeter(): GreeterService = ReactiveSecuredGreeterService()

    @Bean
    fun helloService(): HelloService = ReactiveSecuredHelloService()
}

@Configuration(proxyBeanMethods = false)
@EnableGrpcServer
@EnableMethodSecurity
class AnonymousMethodSecurityConfiguration {
    @Bean
    fun greeter(): GreeterService = AnonymousMethodSecuredGreeterService()
}

private class GreeterServiceImpl : GreeterService {
    override suspend fun sayHello(message: GreeterRequest): HelloReply =
        HelloReply { this.message = "Hello, ${message.name}" }
}

private class FailingGreeterService : GreeterService {
    override suspend fun sayHello(message: GreeterRequest): HelloReply =
        throw GrpcStatusException(GrpcStatus(GrpcStatusCode.NOT_FOUND, "No greeting for ${message.name}."))
}

private class ContextGreeterService : GreeterService {
    override suspend fun sayHello(message: GreeterRequest): HelloReply = withContext(Dispatchers.IO) {
        val name = SecurityContextHolder.getContext().authentication?.name ?: "anonymous"
        HelloReply { this.message = name }
    }
}

private class ContextAwareGreeterService : GreeterService {
    override suspend fun sayHello(message: GreeterRequest): HelloReply {
        val traceId = Mono.deferContextual { context -> Mono.just(context.get<String>("traceId")) }.awaitSingle()
        val principal = ReactiveSecurityContextHolder.getContext()
            .map { it.authentication?.name ?: "anonymous" }
            .awaitSingle()
        return HelloReply { this.message = "$traceId:$principal" }
    }
}

private class MethodSecuredGreeterService : GreeterService {
    @PreAuthorize("hasAuthority('ROLE_USER')")
    override suspend fun sayHello(message: GreeterRequest): HelloReply =
        HelloReply { this.message = "Hello, ${message.name}" }
}

private class AnonymousMethodSecuredGreeterService : GreeterService {
    @PreAuthorize("isAnonymous()")
    override suspend fun sayHello(message: GreeterRequest): HelloReply =
        HelloReply { this.message = "Hello, ${message.name}" }
}

private class ReactiveSecuredGreeterService : GreeterService {
    @PreAuthorize("hasAuthority('ROLE_USER')")
    override suspend fun sayHello(message: GreeterRequest): HelloReply =
        HelloReply { this.message = SecurityContextHolder.getContext().authentication?.name ?: "anonymous" }
}

private class ReactiveSecuredHelloService : HelloService {
    @PreAuthorize("hasAuthority('ROLE_USER')")
    @PostAuthorize("returnObject.reply == 'ada'")
    override suspend fun sayHello(message: HelloRequest): HelloResponse =
        HelloResponse { reply = SecurityContextHolder.getContext().authentication?.name ?: "anonymous" }

    @PreAuthorize("hasAuthority('ROLE_USER')")
    override fun lotsOfReplies(message: HelloRequest): Flow<HelloResponse> = flow {
        emit(HelloResponse { reply = SecurityContextHolder.getContext().authentication?.name ?: "anonymous" })
    }

    override suspend fun lotsOfGreetings(message: Flow<HelloRequest>): HelloResponse =
        HelloResponse { reply = "unused" }

    override fun bidiHello(message: Flow<HelloRequest>): Flow<HelloResponse> = flow {
        message.collect { emit(HelloResponse { reply = it.greeting }) }
    }
}
