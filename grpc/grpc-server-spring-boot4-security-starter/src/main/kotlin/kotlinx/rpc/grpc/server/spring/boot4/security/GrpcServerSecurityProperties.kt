/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring.boot4.security

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties("kotlinx.rpc.grpc.server.security")
internal data class GrpcServerSecurityProperties(
    val enabled: Boolean = true,
)
