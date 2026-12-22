/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring7

/** Reports an invalid or ambiguous set of Spring beans for gRPC service registration. */
public class GrpcServerDiscoveryException(message: String) : RuntimeException(message)
