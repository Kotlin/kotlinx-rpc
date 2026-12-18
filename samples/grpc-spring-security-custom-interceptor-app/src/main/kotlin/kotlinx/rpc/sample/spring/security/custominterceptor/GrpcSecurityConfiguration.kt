/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.sample.spring.security.custominterceptor

import kotlinx.rpc.grpc.server.spring.security7.GrpcServerSecurityInterceptor
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.authentication.ProviderManager

@Configuration(proxyBeanMethods = false)
class GrpcSecurityConfiguration {
    @Bean
    fun grpcServerSecurityInterceptor(): GrpcServerSecurityInterceptor =
        GrpcServerSecurityInterceptor(ProviderManager(ApiKeyAuthenticationProvider())) {
            authenticationExtractor(ApiKeyAuthenticationExtractor())
            authorizeCalls {
                authorize("greeter.GreeterService/SayHello", permitAll)
                authorize("greeter.GreeterService/SayGoodbye", hasAuthority("ROLE_ADMIN"))
                authorize(anyCall, denyAll)
            }
        }
}