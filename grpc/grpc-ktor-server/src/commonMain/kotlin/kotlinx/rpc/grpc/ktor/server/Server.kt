/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.ktor.server

import io.ktor.server.application.*
import io.ktor.server.config.*
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Job
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.launch
import kotlinx.rpc.grpc.server.GrpcServer
import kotlinx.rpc.grpc.server.GrpcServerBuilder

@Suppress("ConstPropertyName")
public object GrpcConfigKeys {
    public const val grpcHostPortPath: String = "ktor.deployment.grpcPort"
}

/**
 * Runs a gRPC server in the coroutine scope of the Ktor application.
 *
 * ```kotlin
 * suspend fun Application.module() {
 *     grpc {
 *         configuration {
 *             port = 50051
 *         }
 *         services {
 *             registerService<MyService> { MyServiceImpl() }
 *         }
 *     }
 * }
 * ```
 *
 * The function returns when the server listens. If the server fails to start, the function throws the exception.
 * When the application stops, the server shuts down with the `defaultGracePeriod` of its configuration.
 *
 * The port of the server is the first of these values that is set:
 *
 * 1. The `port` in the `configuration` block of [builder].
 * 2. The `ktor.deployment.grpcPort` property of the application configuration.
 * 3. The default of [GrpcServerConfiguration.port][kotlinx.rpc.grpc.server.GrpcServerConfiguration.port].
 *
 * @param builder The configuration and the services of the server, as in the [GrpcServer] constructor.
 * @return The job that runs the server. To shut down the server before the application stops, cancel the job.
 */
public suspend fun Application.grpc(builder: GrpcServerBuilder.() -> Unit): Job {
    val deploymentPort = environment.config.propertyOrNull(GrpcConfigKeys.grpcHostPortPath)?.getAs<Int>()

    val started = CompletableDeferred<Unit>()
    val job = this@grpc.launch {
        try {
            GrpcServer {
                configuration {
                    deploymentPort?.let { port = it }
                }
                builder()
            }.serve { server ->
                log.debug("Started gRPC server on port ${server.port}")
                started.complete(Unit)
                awaitCancellation()
            }
        } catch (e: Throwable) {
            // A failure before the server listens goes to the caller of `grpc`, not to the application scope.
            if (!started.completeExceptionally(e)) {
                throw e
            }
        }
    }
    job.invokeOnCompletion { cause ->
        // Handles Application cancellation before on launch
        if (cause != null) {
            started.completeExceptionally(cause)
        }
    }

    started.await()
    return job
}
