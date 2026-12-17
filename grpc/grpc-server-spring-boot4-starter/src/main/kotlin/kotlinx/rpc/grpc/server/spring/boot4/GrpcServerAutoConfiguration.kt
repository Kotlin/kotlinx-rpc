/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring.boot4

import kotlinx.coroutines.Dispatchers
import kotlinx.rpc.grpc.server.GrpcServerInterceptor
import kotlinx.rpc.grpc.server.spring7.GrpcServerCoroutineDispatcherProvider
import kotlinx.rpc.grpc.server.spring7.GrpcServerCustomizer
import kotlinx.rpc.grpc.server.spring7.GrpcServerLifecycle
import org.springframework.beans.factory.ObjectProvider
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory
import org.springframework.boot.autoconfigure.AutoConfiguration
import org.springframework.boot.autoconfigure.condition.ConditionalOnBooleanProperty
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean
import org.springframework.boot.autoconfigure.ssl.SslAutoConfiguration
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.context.ApplicationEventPublisher
import org.springframework.context.annotation.Bean
import org.springframework.core.Ordered
import org.springframework.core.annotation.Order
import org.springframework.core.env.ConfigurableEnvironment

@AutoConfiguration(after = [SslAutoConfiguration::class])
@ConditionalOnClass(GrpcServerLifecycle::class)
@ConditionalOnBooleanProperty(prefix = "kotlinx.rpc.grpc.server", name = ["enabled"], matchIfMissing = true)
@EnableConfigurationProperties(GrpcServerProperties::class)
internal class GrpcServerAutoConfiguration {
    @Bean
    @ConditionalOnMissingBean(GrpcServerPropertiesCustomizer::class)
    @Order(Ordered.HIGHEST_PRECEDENCE)
    fun grpcServerPropertiesCustomizer(properties: GrpcServerProperties): GrpcServerPropertiesCustomizer =
        GrpcServerPropertiesCustomizer(properties)

    @Bean
    @ConditionalOnMissingBean(GrpcServerSslCustomizer::class)
    @Order(Ordered.HIGHEST_PRECEDENCE + 1)
    fun grpcServerSslCustomizer(
        properties: GrpcServerProperties,
        sslBundles: ObjectProvider<org.springframework.boot.ssl.SslBundles>,
    ): GrpcServerSslCustomizer = GrpcServerSslCustomizer(properties, sslBundles)

    @Bean
    @ConditionalOnMissingBean(GrpcServerInterceptorCustomizer::class)
    @Order(Ordered.HIGHEST_PRECEDENCE + 2)
    fun grpcServerInterceptorCustomizer(
        interceptors: ObjectProvider<GrpcServerInterceptor>,
    ): GrpcServerInterceptorCustomizer = GrpcServerInterceptorCustomizer(interceptors.orderedStream().toList())

    @Bean
    @ConditionalOnMissingBean(GrpcServerLifecycle::class)
    fun grpcServerLifecycle(
        beanFactory: ConfigurableListableBeanFactory,
        customizers: ObjectProvider<GrpcServerCustomizer>,
        eventPublisher: ApplicationEventPublisher,
        dispatcherProvider: GrpcServerCoroutineDispatcherProvider,
    ): GrpcServerLifecycle = GrpcServerLifecycle(
        beanFactory = beanFactory,
        customizers = customizers.orderedStream().toList(),
        dispatcher = dispatcherProvider.get(),
        eventPublisher = eventPublisher
    )

    @Bean
    @ConditionalOnMissingBean(GrpcServerPortEnvironmentListener::class)
    fun grpcServerPortEnvironmentListener(
        environment: ConfigurableEnvironment,
    ): GrpcServerPortEnvironmentListener = GrpcServerPortEnvironmentListener(environment)

    @Bean
    @ConditionalOnMissingBean(GrpcServerCoroutineDispatcherProvider::class)
    fun grpcServerCoroutineDispatcherProvider(): GrpcServerCoroutineDispatcherProvider =
        GrpcServerCoroutineDispatcherProvider { Dispatchers.Default }
}