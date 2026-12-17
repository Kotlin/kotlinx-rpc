/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring7

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyOpen
import org.springframework.beans.factory.ObjectProvider
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory
import org.springframework.context.ApplicationEventPublisher
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Import

/**
 * Enables a gRPC server in a Spring application context. The server finds beans that implement a `@Grpc` interface.
 * Spring doesn't register client stub beans as server services.
 *
 * The Grpc Server is run on [Dispatchers.Default] by default. To override the [CoroutineDispatcher] provide a
 * [GrpcServerCoroutineDispatcherProvider] bean.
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
        dispatcherProvider: ObjectProvider<GrpcServerCoroutineDispatcherProvider>,
    ): GrpcServerLifecycle = GrpcServerLifecycle(
        beanFactory = beanFactory,
        customizers = customizers.orderedStream().toList(),
        eventPublisher = eventPublisher,
        dispatcher = dispatcherProvider.ifAvailable?.get() ?: Dispatchers.Default
    )
}

/**
 * Provides the [CoroutineDispatcher] to use for the GrpcServer. The RPC-Calls are executed on this Dispatcher.
 * By default [Dispatchers.Default] will be used.
 */
@IntentionallyOpen(reason = ExemptionReason.API_DESIGN)
public fun interface GrpcServerCoroutineDispatcherProvider {
    /** Provides the [CoroutineDispatcher] for the GrpcServer. */
    public fun get(): CoroutineDispatcher
}

