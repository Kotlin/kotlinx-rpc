/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.sample.spring.security.webflux

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.config.Customizer
import org.springframework.security.config.annotation.method.configuration.EnableReactiveMethodSecurity
import org.springframework.security.config.web.server.ServerHttpSecurity
import org.springframework.security.core.userdetails.MapReactiveUserDetailsService
import org.springframework.security.core.userdetails.ReactiveUserDetailsService
import org.springframework.security.core.userdetails.User
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.provisioning.InMemoryUserDetailsManager
import org.springframework.security.web.server.SecurityWebFilterChain

@Configuration(proxyBeanMethods = false)
@EnableReactiveMethodSecurity
class SecurityConfiguration {
    private val users: List<UserDetails> = listOf(
        User.withUsername("ada").password("{noop}password").roles("USER", "ADMIN").build(),
        User.withUsername("bob").password("{noop}password").roles("USER").build(),
    )

    @Bean
    fun reactiveUserDetailsService(): ReactiveUserDetailsService =
        MapReactiveUserDetailsService(*users.toTypedArray())

    @Bean
    fun userDetailsService(): UserDetailsService = InMemoryUserDetailsManager(*users.toTypedArray())

    @Bean
    fun springSecurityFilterChain(http: ServerHttpSecurity): SecurityWebFilterChain = http
        .authorizeExchange { exchanges -> exchanges.anyExchange().permitAll() }
        .httpBasic(Customizer.withDefaults())
        .build()
}