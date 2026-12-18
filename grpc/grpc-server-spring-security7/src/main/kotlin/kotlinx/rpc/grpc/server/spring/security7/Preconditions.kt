/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring.security7

import kotlinx.rpc.grpc.server.spring7.GrpcServerConfigurationException
import org.springframework.security.access.AccessDeniedException
import org.springframework.security.authentication.BadCredentialsException

internal inline fun requireConfiguration(value: Boolean, lazyMessage: () -> String): Unit {
    if (!value) {
        throw GrpcServerConfigurationException(lazyMessage())
    }
}

internal inline fun <T : Any> requireConfiguration(value: T?, lazyMessage: () -> String): T =
    value ?: throw GrpcServerConfigurationException(lazyMessage())

internal inline fun requireCredentials(value: Boolean, lazyMessage: () -> String): Unit {
    if (!value) {
        throw BadCredentialsException(lazyMessage())
    }
}

internal inline fun requireAccess(value: Boolean, lazyMessage: () -> String): Unit {
    if (!value) {
        throw AccessDeniedException(lazyMessage())
    }
}