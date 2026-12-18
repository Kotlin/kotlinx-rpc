/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.sample.spring.security.jpa

import org.springframework.beans.factory.SmartInitializingSingleton
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity

@Configuration(proxyBeanMethods = false)
@EnableMethodSecurity
class SecurityConfiguration {
    @Bean
    fun initializeUserAccounts(userAccountRepository: UserAccountRepository): SmartInitializingSingleton =
        SmartInitializingSingleton {
            userAccountRepository.saveAll(
                listOf(
                    UserAccount("ada", "{noop}password", setOf("USER", "ADMIN")),
                    UserAccount("bob", "{noop}password", setOf("USER")),
                ),
            )
        }
}