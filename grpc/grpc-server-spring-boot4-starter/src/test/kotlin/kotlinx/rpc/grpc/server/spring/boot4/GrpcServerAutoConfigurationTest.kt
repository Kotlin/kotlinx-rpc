/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring.boot4

import kotlinx.rpc.grpc.server.spring7.GrpcServerCustomizer
import kotlinx.rpc.grpc.server.spring7.GrpcServerLifecycle
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory
import org.springframework.beans.factory.getBean
import org.springframework.boot.autoconfigure.AutoConfigurations
import org.springframework.boot.test.context.runner.ApplicationContextRunner
import org.springframework.context.ApplicationEventPublisher
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class GrpcServerAutoConfigurationTest {
    private val contextRunner: ApplicationContextRunner = ApplicationContextRunner()
        .withConfiguration(AutoConfigurations.of(GrpcServerAutoConfiguration::class.java))

    @Test
    fun disabledPropertyDisablesAutoConfiguration() {
        contextRunner
            .withPropertyValues("kotlinx.rpc.grpc.server.enabled=false")
            .run { context ->
                assertTrue(context.getBeansOfType(GrpcServerLifecycle::class.java).isEmpty())
                assertTrue(context.getBeansOfType(GrpcServerProperties::class.java).isEmpty())
            }
    }

    @Test
    fun userLifecycleBeanMakesAutoConfigurationBackOff() {
        contextRunner
            .withUserConfiguration(UserLifecycleConfiguration::class.java)
            .run { context ->
                assertEquals(1, context.getBeansOfType(GrpcServerLifecycle::class.java).size)
                assertTrue(context.getBean<GrpcServerLifecycle>().isRunning)
            }
    }

    @Test
    fun bindsServerPropertiesAndStartsOnAnAvailablePort() {
        contextRunner
            .withPropertyValues(
                "kotlinx.rpc.grpc.server.port=0",
                "kotlinx.rpc.grpc.server.max-inbound-message-size=1048576",
            )
            .run { context ->
                val properties = context.getBean<GrpcServerProperties>()
                val lifecycle = context.getBean<GrpcServerLifecycle>()
                assertEquals(0, properties.port)
                assertEquals(1_048_576, properties.maxInboundMessageSize)
                assertTrue(lifecycle.isRunning)
                assertTrue(lifecycle.port in 1..65535)
                assertEquals(
                    "grpcServerLifecycle",
                    context.getBeanNamesForType(GrpcServerLifecycle::class.java).single(),
                )
            }
    }

    @Test
    fun autoConfigurationImportsNameAnExistingClass() {
        val imports = javaClass.classLoader.getResourceAsStream(
            "META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports",
        )
        assertNotNull(imports)
        val contents = imports.use { it.readBytes().decodeToString() }
        assertTrue(contents.contains(GrpcServerAutoConfiguration::class.java.name))
    }
}

@Configuration(proxyBeanMethods = false)
class UserLifecycleConfiguration {
    @Bean
    fun grpcServerLifecycle(
        beanFactory: ConfigurableListableBeanFactory,
        eventPublisher: ApplicationEventPublisher,
    ): GrpcServerLifecycle = GrpcServerLifecycle(
        beanFactory = beanFactory,
        customizers = listOf(GrpcServerCustomizer { port = 0 }),
        eventPublisher = eventPublisher,
    )
}
