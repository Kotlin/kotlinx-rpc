/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring7

import org.springframework.beans.factory.ObjectProvider
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory
import org.springframework.context.ApplicationEventPublisher
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Import

/**
 * Enables a gRPC server in a Spring application context. The server finds beans that implement a `@Grpc` interface.
 * A client stub bean counts as a service and conflicts with a bean that implements the same interface.
 */
@Target(AnnotationTarget.CLASS)
@Retention(AnnotationRetention.RUNTIME)
@Import(GrpcServerSpringConfiguration::class)
public annotation class EnableGrpcServer

@Configuration(proxyBeanMethods = false)
internal class GrpcServerSpringConfiguration {
    @Bean
    fun grpcServerLifecycle(
        beanFactory: ConfigurableListableBeanFactory,
        eventPublisher: ApplicationEventPublisher,
        customizers: ObjectProvider<GrpcServerCustomizer>,
    ): GrpcServerLifecycle = GrpcServerLifecycle(beanFactory, customizers.orderedStream().toList(), eventPublisher)
}