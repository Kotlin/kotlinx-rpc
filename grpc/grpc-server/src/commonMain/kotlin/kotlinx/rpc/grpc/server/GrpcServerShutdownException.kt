/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server

/**
 * When the server shuts down, it cancels the block passed to [GrpcServerDefinition.serve]. The resulting
 * [CancellationException][kotlin.coroutines.cancellation.CancellationException] has this exception as its cause.
 */
public class GrpcServerShutdownException : Exception(
    "The gRPC server is shutting down"
)
