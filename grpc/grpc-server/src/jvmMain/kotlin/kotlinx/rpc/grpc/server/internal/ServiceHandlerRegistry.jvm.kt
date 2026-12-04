/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

@file:Suppress("EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING")

package kotlinx.rpc.grpc.server.internal

import io.grpc.HandlerRegistry
import io.grpc.ServerMethodDefinition
import io.grpc.ServerServiceDefinition
import io.grpc.util.MutableHandlerRegistry
import kotlinx.rpc.grpc.server.GrpcHandlerRegistry
import kotlin.reflect.KClass

internal actual class ServiceHandlerRegistry actual constructor(
    private val fallback: GrpcHandlerRegistry?,
) : HandlerRegistry() {
    private val delegate = MutableHandlerRegistry()
    private val services = mutableMapOf<KClass<*>, ServerServiceDefinition>()

    internal actual fun addService(serviceClass: KClass<*>, service: ServerServiceDefinition): Unit {
        synchronized(services) {
            delegate.addService(service)
            val previous = services.put(serviceClass, service)
            if (previous != null && previous !== service) {
                delegate.removeService(previous)
            }
        }
    }

    internal actual fun removeService(serviceClass: KClass<*>): Unit {
        synchronized(services) {
            services.remove(serviceClass)?.let { delegate.removeService(it) }
        }
    }

    override fun lookupMethod(methodName: String, authority: String?): ServerMethodDefinition<*, *>? {
        return delegate.lookupMethod(methodName, authority) ?: fallback?.lookupMethod(methodName, authority)
    }
}
