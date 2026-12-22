/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring7

/** Reports invalid configuration for the Spring gRPC server. */
public class GrpcServerConfigurationException(message: String, cause: Throwable? = null) :
    RuntimeException(message, cause)
