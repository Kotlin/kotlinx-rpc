/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring.boot4

import kotlinx.rpc.grpc.server.spring7.GrpcServerStartedEvent
import org.springframework.context.ApplicationListener
import org.springframework.core.env.ConfigurableEnvironment
import org.springframework.core.env.MapPropertySource
import java.util.concurrent.ConcurrentHashMap

internal class GrpcServerPortEnvironmentListener(environment: ConfigurableEnvironment) :
    ApplicationListener<GrpcServerStartedEvent> {
    private val portProperties: MutableMap<String, Any> = ConcurrentHashMap()

    init {
        environment.propertySources.addFirst(MapPropertySource("kotlinxRpcGrpcServerPort", portProperties))
    }

    override fun onApplicationEvent(event: GrpcServerStartedEvent): Unit {
        portProperties["local.kotlinx.rpc.grpc.server.port"] = event.port
    }
}
