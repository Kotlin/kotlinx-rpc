/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring7

import io.grpc.Status
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.toList
import kotlinx.rpc.grpc.GrpcStatusException
import kotlinx.rpc.grpc.client.GrpcClient
import kotlinx.rpc.grpc.test.*
import kotlinx.rpc.internal.WithServiceDescriptor
import kotlinx.rpc.withService
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Timeout
import org.springframework.aot.hint.RuntimeHints
import org.springframework.aot.hint.predicate.RuntimeHintsPredicates
import org.springframework.beans.factory.support.DefaultListableBeanFactory
import org.springframework.beans.factory.support.RootBeanDefinition
import org.springframework.context.ApplicationContextException
import org.springframework.context.annotation.*
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.coroutines.CoroutineContext
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertTrue
import kotlin.time.Duration.Companion.seconds

class GrpcServerLifecycleTest {
    @Test
    suspend fun discoversServiceBeansAndIgnoresUnannotatedBeans() {
        val context = createContext(GreeterConfiguration::class.java, 0)
        try {
            assertTrue(context.getBean(GrpcServerLifecycle::class.java).isRunning)
            assertEquals("Hello, Junie", callGreeter(context.getBean(GrpcServerLifecycle::class.java).port))
        } finally {
            context.close()
        }
    }

    @Test
    suspend fun servesAllDiscoveredServices() {
        val context = createContext(GreeterAndEchoConfiguration::class.java, 0)
        try {
            val port = context.getBean(GrpcServerLifecycle::class.java).port
            assertEquals("Hello, Junie", callGreeter(port))

            val client = GrpcClient("127.0.0.1", port) { credentials = plaintext() }
            try {
                val echo = client.withService<EchoService>()
                assertEquals("Junie", echo.unaryEcho(EchoRequest { message = "Junie" }).message)
                assertEquals(
                    listOf("Junie", "Junie"),
                    echo.serverStreamingEcho(EchoRequest { message = "Junie" }).toList().map { it.message },
                )
            } finally {
                client.shutdownNow()
                client.awaitTermination(15.seconds)
            }
        } finally {
            context.close()
        }
    }

    @Test
    suspend fun scopedProxyServiceIsServed() {
        val context = createContext(ScopedProxyGreeterConfiguration::class.java, 0)
        try {
            assertEquals("Hello, Junie", callGreeter(context.getBean(GrpcServerLifecycle::class.java).port))
        } finally {
            context.close()
        }
    }

    @Test
    fun discoversLazyServicesWithoutInstantiatingThem() {
        greeterInstances.set(0)
        val beanFactory = DefaultListableBeanFactory()
        beanFactory.registerBeanDefinition(
            "greeter",
            RootBeanDefinition(LazyGreeterService::class.java).apply { isLazyInit = true },
        )
        beanFactory.registerBeanDefinition("unrelated", RootBeanDefinition(Any::class.java))

        val services = discoverGrpcServices(beanFactory)

        assertEquals(listOf(GreeterService::class.java), services.map { it.serviceType })
        assertEquals(0, greeterInstances.get())
    }

    @Test
    suspend fun blockingHandlersRunConcurrently() {
        activeHandlerCount.set(0)
        maxConcurrentHandlerCount.set(0)
        val context = createUnrefreshedContext(SingletonGreeterConfiguration::class.java, 0).apply {
            beanFactory.registerSingleton("greeter", ConcurrentGreeterService())
            refresh()
        }
        try {
            val client = GrpcClient("127.0.0.1", context.getBean(GrpcServerLifecycle::class.java).port) {
                credentials = plaintext()
            }
            try {
                val service = client.withService<GreeterService>()
                val replies = coroutineScope {
                    (1..2).map { name ->
                        async(Dispatchers.IO) {
                            service.sayHello(HelloRequest { this.name = name.toString() }).message
                        }
                    }.awaitAll()
                }

                assertEquals(listOf("Hello, 1", "Hello, 2"), replies)
                assertTrue(maxConcurrentHandlerCount.get() > 1)
            } finally {
                client.shutdownNow()
                client.awaitTermination(15.seconds)
            }
        } finally {
            context.close()
        }
    }

    @Test
    suspend fun clientStubBeanIsNotServed() {
        val upstreamClient = GrpcClient("127.0.0.1", 1) { credentials = plaintext() }
        val context = createContextWithClientStub(upstreamClient)
        try {
            val lifecycle = context.getBean(GrpcServerLifecycle::class.java)
            val exception = assertFailsWith<GrpcStatusException> { callGreeter(lifecycle.port) }
            assertEquals(Status.Code.UNIMPLEMENTED, exception.status.code)
        } finally {
            context.close()
            upstreamClient.shutdownNow()
            upstreamClient.awaitTermination(15.seconds)
        }
    }

    @Test
    suspend fun clientStubBeanDoesNotConflictWithServiceBean() {
        val upstreamClient = GrpcClient("127.0.0.1", 1) { credentials = plaintext() }
        val context = createContextWithClientStub(upstreamClient, TestGreeterService())
        try {
            val lifecycle = context.getBean(GrpcServerLifecycle::class.java)
            assertEquals("Hello, Junie", callGreeter(lifecycle.port))
        } finally {
            context.close()
            upstreamClient.shutdownNow()
            upstreamClient.awaitTermination(15.seconds)
        }
    }

    @Test
    suspend fun lazyClientStubBeanIsNotServed() {
        val upstreamClient = GrpcClient("127.0.0.1", 1) { credentials = plaintext() }
        val context = createContextWithClientStub(upstreamClient, lazy = true)
        try {
            val lifecycle = context.getBean(GrpcServerLifecycle::class.java)
            val exception = assertFailsWith<GrpcStatusException> { callGreeter(lifecycle.port) }
            assertEquals(Status.Code.UNIMPLEMENTED, exception.status.code)
        } finally {
            context.close()
            upstreamClient.shutdownNow()
            upstreamClient.awaitTermination(15.seconds)
        }
    }

    @Test
    suspend fun discoversRegisteredSingletonServices() {
        val context = AnnotationConfigApplicationContext()
        context.beanFactory.registerSingleton("greeter", TestGreeterService())
        context.beanFactory.registerSingleton(
            "dispatcherProvider",
            GrpcServerCoroutineDispatcherProvider { Dispatchers.Default },
        )
        context.register(SingletonGreeterConfiguration::class.java)
        context.refresh()
        try {
            val lifecycle = context.getBean(GrpcServerLifecycle::class.java)
            assertEquals("Hello, Junie", callGreeter(lifecycle.port))
        } finally {
            context.close()
        }
    }

    @Test
    fun duplicateServiceBeansFailStartup() {
        val context = createUnrefreshedContext(DuplicateGreeterConfiguration::class.java, 0)
        try {
            val exception = assertFailsWith<ApplicationContextException> { context.refresh() }
            assertTrue(exception.causes().any { it is GrpcServerDiscoveryException })
        } finally {
            context.close()
        }
    }

    @Test
    suspend fun lifecycleStopsAndRestartsTheServer() {
        val context = createContext(GreeterConfiguration::class.java, 0)
        try {
            val lifecycle = context.getBean(GrpcServerLifecycle::class.java)
            val firstPort = lifecycle.port
            lifecycle.stop()
            assertFalse(lifecycle.isRunning)
            lifecycle.start()
            assertTrue(lifecycle.isRunning)
            assertTrue(lifecycle.port in 1..65535)
            assertEquals("Hello, Junie", callGreeter(lifecycle.port))
            assertTrue(firstPort in 1..65535)
        } finally {
            context.close()
        }
    }

    @Test
    fun stopCallbackRunsAfterServerTermination() {
        val context = createContext(GreeterConfiguration::class.java, 0)
        try {
            val lifecycle = context.getBean(GrpcServerLifecycle::class.java)
            val stopped = CountDownLatch(1)

            lifecycle.stop { stopped.countDown() }

            assertTrue(stopped.await(5, TimeUnit.SECONDS))
            assertFalse(lifecycle.isRunning)
        } finally {
            context.close()
        }
    }

    @Test
    @Timeout(30)
    suspend fun callHandlerStopsTheServer() {
        lateinit var lifecycle: GrpcServerLifecycle
        val beanFactory = DefaultListableBeanFactory().apply {
            registerSingleton("greeter", StoppingGreeterService { lifecycle.stop() })
        }
        lifecycle = GrpcServerLifecycle(beanFactory, listOf(GrpcServerCustomizer { port = 0 })) { }
        lifecycle.start()
        try {
            withTimeout(10.seconds) {
                assertEquals("Hello, Junie", callGreeter(lifecycle.port))
                while (lifecycle.isRunning) {
                    delay(10)
                }
            }
        } finally {
            lifecycle.stop { }
        }
    }

    @Test
    @Timeout(30)
    fun stopRequestDuringStartupFailsStartup() {
        val stopped = CountDownLatch(1)
        lateinit var lifecycle: GrpcServerLifecycle
        lifecycle = GrpcServerLifecycle(
            DefaultListableBeanFactory(),
            listOf(GrpcServerCustomizer { port = 0 }),
            StopOnFirstDispatchDispatcher { lifecycle.stop { stopped.countDown() } },
        ) { }

        assertFailsWith<GrpcServerStartupException> { lifecycle.start() }

        assertTrue(stopped.await(5, TimeUnit.SECONDS))
        assertFalse(lifecycle.isRunning)
        assertEquals(-1, lifecycle.port)
    }

    @Test
    @Timeout(30)
    fun canRestartAfterStopDuringStartupFailure() {
        lateinit var lifecycle: GrpcServerLifecycle
        lifecycle = GrpcServerLifecycle(
            DefaultListableBeanFactory(),
            listOf(GrpcServerCustomizer { port = 0 }),
            StopOnFirstDispatchDispatcher { lifecycle.stop { } },
        ) { }

        assertFailsWith<GrpcServerStartupException> { lifecycle.start() }

        try {
            lifecycle.start()
            assertTrue(lifecycle.isRunning)
            assertTrue(lifecycle.port in 1..65535)
        } finally {
            lifecycle.stop()
        }
    }

    @Test
    fun bindFailureFailsContextStartup() {
        val firstContext = createContext(GreeterConfiguration::class.java, 0)
        val port = firstContext.getBean(GrpcServerLifecycle::class.java).port
        val secondContext = createUnrefreshedContext(GreeterConfiguration::class.java, port)
        try {
            val exception = assertFailsWith<ApplicationContextException> { secondContext.refresh() }
            assertTrue(exception.causes().any { it is java.io.IOException })
        } finally {
            secondContext.close()
            firstContext.close()
        }
    }

    @Test
    @Timeout(30)
    fun canRestartAfterBindFailure() {
        val firstContext = createContext(GreeterConfiguration::class.java, 0)
        val port = firstContext.getBean(GrpcServerLifecycle::class.java).port
        val lifecycle = GrpcServerLifecycle(
            DefaultListableBeanFactory(),
            listOf(GrpcServerCustomizer { this.port = port }),
        ) { }
        try {
            val exception = assertFailsWith<Exception> { lifecycle.start() }
            assertTrue(exception.causes().any { it is java.io.IOException })

            firstContext.close()
            lifecycle.start()
            assertTrue(lifecycle.isRunning)
            assertEquals(port, lifecycle.port)
        } finally {
            lifecycle.stop()
            firstContext.close()
        }
    }

    @Test
    fun registersReflectionHintsForServiceAndDescriptor() {
        val hints = RuntimeHints()
        hints.registerGrpcServiceHints(GreeterService::class.java)

        assertTrue(RuntimeHintsPredicates.reflection().onType(GreeterService::class.java).test(hints))
        val descriptorType = GreeterService::class.java.getAnnotation(WithServiceDescriptor::class.java).stub.java
        assertTrue(RuntimeHintsPredicates.reflection().onType(descriptorType).test(hints))
        assertTrue(
            RuntimeHintsPredicates.reflection()
                .onFieldAccess(descriptorType.enclosingClass, descriptorType.simpleName)
                .test(hints)
        )
    }

    private fun createContext(configuration: Class<*>, port: Int): AnnotationConfigApplicationContext =
        createUnrefreshedContext(configuration, port).apply { refresh() }

    private fun createUnrefreshedContext(configuration: Class<*>, port: Int): AnnotationConfigApplicationContext =
        AnnotationConfigApplicationContext().apply {
            beanFactory.registerSingleton(
                "grpcServerCustomizer",
                GrpcServerCustomizer { this.port = port },
            )
            beanFactory.registerSingleton(
                "dispatcherProvider",
                GrpcServerCoroutineDispatcherProvider { Dispatchers.Default }
            )
            register(configuration)
        }

    private fun createContextWithClientStub(
        upstreamClient: GrpcClient,
        service: GreeterService? = null,
        lazy: Boolean = false,
    ): AnnotationConfigApplicationContext = AnnotationConfigApplicationContext().apply {
        beanFactory.registerSingleton(
            "grpcServerCustomizer",
            GrpcServerCustomizer { port = 0 },
        )
        beanFactory.registerSingleton(
            "dispatcherProvider",
            GrpcServerCoroutineDispatcherProvider { Dispatchers.Default }
        )
        if (lazy) {
            (beanFactory as DefaultListableBeanFactory).registerBeanDefinition(
                "upstreamStub",
                RootBeanDefinition(GreeterService::class.java).apply {
                    isLazyInit = true
                    setInstanceSupplier { upstreamClient.withService<GreeterService>() }
                },
            )
        } else {
            beanFactory.registerSingleton("upstreamStub", upstreamClient.withService<GreeterService>())
        }
        if (service != null) {
            beanFactory.registerSingleton("greeter", service)
        }
        register(SingletonGreeterConfiguration::class.java)
        refresh()
    }

    private suspend fun callGreeter(port: Int): String {
        val client = GrpcClient("127.0.0.1", port) { credentials = plaintext() }
        try {
            val service = client.withService<GreeterService>()
            return service.sayHello(HelloRequest { name = "Junie" }).message
        } finally {
            client.shutdownNow()
            client.awaitTermination(15.seconds)
        }
    }
}

@Configuration(proxyBeanMethods = false)
@EnableGrpcServer
class GreeterConfiguration {
    @Bean
    fun greeter(): GreeterService = TestGreeterService()

    @Bean
    fun unrelatedBean(): Any = Any()
}

@Configuration(proxyBeanMethods = false)
@EnableGrpcServer
class SingletonGreeterConfiguration

@Configuration(proxyBeanMethods = false)
@EnableGrpcServer
class GreeterAndEchoConfiguration {
    @Bean
    fun greeter(): GreeterService = TestGreeterService()

    @Bean
    fun echo(): EchoService = TestEchoService()
}

@Configuration(proxyBeanMethods = false)
@EnableGrpcServer
class ScopedProxyGreeterConfiguration {
    @Bean
    @Scope(value = "prototype", proxyMode = ScopedProxyMode.TARGET_CLASS)
    fun greeter(): ScopedGreeterService = ScopedGreeterService()
}

@Configuration(proxyBeanMethods = false)
@EnableGrpcServer
class DuplicateGreeterConfiguration {
    @Bean
    fun firstGreeter(): GreeterService = TestGreeterService()

    @Bean
    fun secondGreeter(): GreeterService = TestGreeterService()
}

private class TestGreeterService : GreeterService {
    override suspend fun sayHello(message: HelloRequest): HelloReply =
        HelloReply { this.message = "Hello, ${message.name}" }
}

open class ScopedGreeterService : GreeterService {
    override suspend fun sayHello(message: HelloRequest): HelloReply =
        HelloReply { this.message = "Hello, ${message.name}" }
}

private class TestEchoService : EchoService {
    override suspend fun unaryEcho(message: EchoRequest): EchoResponse = EchoResponse { this.message = message.message }

    override fun serverStreamingEcho(message: EchoRequest): Flow<EchoResponse> =
        flowOf(EchoResponse { this.message = message.message }, EchoResponse { this.message = message.message })

    override suspend fun clientStreamingEcho(message: Flow<EchoRequest>): EchoResponse {
        val messages = message.toList().joinToString { it.message }
        return EchoResponse { this.message = messages }
    }

    override fun bidirectionalStreamingEcho(message: Flow<EchoRequest>): Flow<EchoResponse> =
        message.map { request -> EchoResponse { this.message = request.message } }
}

private val activeHandlerCount = java.util.concurrent.atomic.AtomicInteger()
private val maxConcurrentHandlerCount = java.util.concurrent.atomic.AtomicInteger()

private class ConcurrentGreeterService : GreeterService {
    override suspend fun sayHello(message: HelloRequest): HelloReply {
        val activeHandlers = activeHandlerCount.incrementAndGet()
        maxConcurrentHandlerCount.updateAndGet { maxOf(it, activeHandlers) }
        try {
            Thread.sleep(500)
            return HelloReply { this.message = "Hello, ${message.name}" }
        } finally {
            activeHandlerCount.decrementAndGet()
        }
    }
}

private class StoppingGreeterService(private val stopServer: () -> Unit) : GreeterService {
    override suspend fun sayHello(message: HelloRequest): HelloReply {
        stopServer()
        return HelloReply { this.message = "Hello, ${message.name}" }
    }
}

private class StopOnFirstDispatchDispatcher(private val stopServer: () -> Unit) : CoroutineDispatcher() {
    private val stopRequested = AtomicBoolean(false)

    override fun dispatch(context: CoroutineContext, block: Runnable) {
        if (stopRequested.compareAndSet(false, true)) {
            stopServer()
        }
        Dispatchers.Default.dispatch(context, block)
    }
}

private fun Throwable.causes(): Sequence<Throwable> = generateSequence(this) { it.cause }

private val greeterInstances = java.util.concurrent.atomic.AtomicInteger()

private class LazyGreeterService : GreeterService {
    init {
        greeterInstances.incrementAndGet()
    }

    override suspend fun sayHello(message: HelloRequest): HelloReply =
        HelloReply { this.message = "Hello, ${message.name}" }
}