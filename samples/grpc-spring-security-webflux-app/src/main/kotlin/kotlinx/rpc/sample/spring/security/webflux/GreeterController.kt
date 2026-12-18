/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.sample.spring.security.webflux

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/greetings")
class GreeterController(private val greetingService: GreetingService) {
    @GetMapping("/hello/{name}")
    suspend fun sayHello(@PathVariable name: String): String = greetingService.sayHello(name)

    @GetMapping("/goodbye/{name}")
    suspend fun sayGoodbye(@PathVariable name: String): String = greetingService.sayGoodbye(name)
}