/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.sample.spring.security.jpa

import kotlinx.coroutines.ExecutorCoroutineDispatcher
import kotlinx.coroutines.asCoroutineDispatcher
import kotlinx.rpc.grpc.server.spring7.GrpcServerCoroutineDispatcherProvider
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.scheduling.concurrent.CustomizableThreadFactory
import java.util.concurrent.Executors

@Configuration(proxyBeanMethods = false)
class GrpcDispatcherConfiguration {
    @Bean(destroyMethod = "close")
    fun grpcDispatcher(
        @Value("\${spring.datasource.hikari.maximum-pool-size}") threadCount: Int,
    ): ExecutorCoroutineDispatcher = Executors.newFixedThreadPool(
        threadCount,
        CustomizableThreadFactory("grpc-jpa-"),
    ).asCoroutineDispatcher()

    @Bean
    fun grpcServerCoroutineDispatcherProvider(
        dispatcher: ExecutorCoroutineDispatcher,
    ): GrpcServerCoroutineDispatcherProvider = GrpcServerCoroutineDispatcherProvider { dispatcher }
}