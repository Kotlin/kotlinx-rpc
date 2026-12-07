/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

@file:Suppress("EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING")

package kotlinx.rpc.grpc.server.internal

import kotlinx.rpc.grpc.server.GrpcHandlerRegistry
import kotlinx.rpc.grpc.server.GrpcServerServiceDefinition
import kotlin.reflect.KClass

// TODO: Remove
internal expect class ServiceHandlerRegistry(fallback: GrpcHandlerRegistry?) : GrpcHandlerRegistry {
    internal fun addService(serviceClass: KClass<*>, service: GrpcServerServiceDefinition): Unit
    internal fun removeService(serviceClass: KClass<*>): Unit
}
