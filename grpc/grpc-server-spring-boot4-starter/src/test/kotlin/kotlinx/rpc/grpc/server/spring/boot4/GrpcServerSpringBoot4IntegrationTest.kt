/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring.boot4

import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.flow.Flow
import kotlinx.rpc.grpc.client.GrpcClient
import kotlinx.rpc.grpc.server.GrpcServerCallScope
import kotlinx.rpc.grpc.server.GrpcServerInterceptor
import kotlinx.rpc.grpc.server.spring7.GrpcServerCustomizer
import kotlinx.rpc.grpc.server.spring7.GrpcServerLifecycle
import kotlinx.rpc.grpc.test.GreeterService
import kotlinx.rpc.grpc.test.HelloReply
import kotlinx.rpc.grpc.test.HelloRequest
import kotlinx.rpc.withService
import org.junit.runner.RunWith
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.SpringBootConfiguration
import org.springframework.boot.autoconfigure.EnableAutoConfiguration
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.context.annotation.Bean
import org.springframework.core.Ordered
import org.springframework.core.annotation.Order
import org.springframework.core.env.Environment
import org.springframework.test.context.junit4.SpringRunner
import java.util.concurrent.CopyOnWriteArrayList
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue
import kotlin.time.Duration.Companion.seconds

@SpringBootTest(
    classes = [GrpcServerSpringBoot4TestApplication::class],
    properties = ["kotlinx.rpc.grpc.server.port=0"],
)
@RunWith(SpringRunner::class)
class GrpcServerSpringBoot4IntegrationTest {
    @Autowired
    private lateinit var environment: Environment

    @Autowired
    private lateinit var lifecycle: GrpcServerLifecycle

    @Test
    fun discoversServiceAndPublishesTheRandomPort(): Unit = runBlocking {
        val port = lifecycle.port
        assertTrue(port in 1..65535)
        assertEquals(port, environment.getProperty("local.kotlinx.rpc.grpc.server.port", Int::class.java))

        interceptorCalls.clear()
        val client = GrpcClient("127.0.0.1", port) { credentials = plaintext() }
        try {
            val service = client.withService<GreeterService>()
            val reply = service.sayHello(HelloRequest { name = "Junie" })
            assertEquals("Hello, Junie", reply.message)
            assertEquals(listOf("bean", "customizer"), interceptorCalls)
        } finally {
            client.shutdownNow()
            client.awaitTermination(15.seconds)
        }
    }
}

@SpringBootConfiguration
@EnableAutoConfiguration
open class GrpcServerSpringBoot4TestApplication {
    @Bean
    open fun greeter(): GreeterService = TestGreeterService()

    @Bean
    @Order(Ordered.HIGHEST_PRECEDENCE)
    open fun serverInterceptor(): GrpcServerInterceptor = recordingInterceptor("bean")

    @Bean
    open fun serverCustomizer(): GrpcServerCustomizer = GrpcServerCustomizer { builder ->
        builder.configuration {
            intercept(recordingInterceptor("customizer"))
        }
    }
}

private val interceptorCalls: MutableList<String> = CopyOnWriteArrayList()

private class TestGreeterService : GreeterService {
    override suspend fun sayHello(message: HelloRequest): HelloReply =
        HelloReply { this.message = "Hello, ${message.name}" }
}

private fun recordingInterceptor(name: String): GrpcServerInterceptor = object : GrpcServerInterceptor {
    override fun <Request, Response> GrpcServerCallScope<Request, Response>.intercept(
        request: Flow<Request>,
    ): Flow<Response> {
        interceptorCalls.add(name)
        return proceed(request)
    }
}

@SpringBootTest(
    classes = [GrpcServerSpringBoot4TestApplication::class],
    properties = [
        "kotlinx.rpc.grpc.server.port=0",
        "kotlinx.rpc.grpc.server.ssl.bundle=grpc-server",
        "spring.ssl.bundle.pem.grpc-server.keystore.certificate=classpath:certs/server-cert.pem",
        "spring.ssl.bundle.pem.grpc-server.keystore.private-key=classpath:certs/server-key.pem",
    ],
)
@RunWith(SpringRunner::class)
class GrpcServerSslBundleIntegrationTest {
    @Autowired
    private lateinit var lifecycle: GrpcServerLifecycle

    @Test
    fun servesTlsUsingTheConfiguredSslBundle(): Unit = runBlocking {
        assertTrue(lifecycle.isRunning)
        val certificate = assertNotNull(javaClass.getResourceAsStream("/certs/server-cert.pem"))
            .bufferedReader()
            .use { it.readText() }
        val client = GrpcClient("localhost", lifecycle.port) {
            credentials = tls { trustManager(certificate) }
        }
        try {
            val service = client.withService<GreeterService>()
            val reply = service.sayHello(HelloRequest { name = "TLS" })
            assertEquals("Hello, TLS", reply.message)
        } finally {
            client.shutdownNow()
            client.awaitTermination(15.seconds)
        }
    }
}