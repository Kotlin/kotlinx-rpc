/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring7

/** Reports that the Spring gRPC server received a stop request before its startup finished. */
public class GrpcServerStartupException(message: String) : RuntimeException(message)
