/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server

/**
 * The cause of the [CancellationException][kotlin.coroutines.cancellation.CancellationException]
 * that cancels the block of [GrpcServer.serve] when the server shuts down.
 */
public class GrpcServerShutdownException : Exception(
    "The gRPC server is shutting down"
)
