/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server

import kotlinx.rpc.RpcServer
import kotlinx.rpc.grpc.server.internal.GrpcServerImpl
import kotlinx.rpc.grpc.server.internal.ServerBuilder
import kotlinx.rpc.grpc.server.internal.applyConfig
import kotlinx.rpc.internal.utils.InternalForSubclassingRpcApi
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.time.Duration

/**
 * Server for listening for and dispatching incoming calls.
 * It is not expected to be implemented by application code or interceptors.
 */
@SubclassOptInRequired(InternalForSubclassingRpcApi::class)
public interface GrpcServer : RpcServer {
    /**
     * Returns the port number the server is listening on.
     * This can return -1 if there is no actual port or the result otherwise doesn't make sense.
     * The result is undefined after the server is terminated.
     * If there are multiple possible ports, this will return one arbitrarily.
     * Implementations are encouraged to return the same port on each call.
     *
     * @throws [IllegalStateException] – if the server has not yet been started.
     */
    public val port: Int

    /**
     * Returns whether the server is shutdown.
     * Shutdown servers reject any new calls but may still have some calls being processed.
     */
    public val isShutdown: Boolean

    /**
     * Returns whether the server is terminated.
     * Terminated servers have no running calls and relevant resources released (like TCP connections).
     */
    public val isTerminated: Boolean

    /**
     * Bind and start the server.
     * After this call returns, clients may begin connecting to the listening socket(s).
     * @return `this`
     * @throws IllegalStateException if already started or shut down
     * Throws `IOException` if unable to bind.
     */
    // TODO, What is IOException in KMP? KRPC-163
    public fun start(): GrpcServer

    /**
     * Initiates an orderly shutdown in which preexisting calls continue but new calls are rejected.
     * After this call returns, this server has released the listening socket(s) and may be reused by
     * another server.
     *
     * Note that this method will not wait for preexisting calls to finish before returning.
     * [awaitTermination] needs to be called to wait for existing calls to finish.
     *
     * Calling this method before [start] will shut down and terminate the server like
     * normal, but prevents starting the server in the future.
     *
     * @return `this`
     */
    public fun shutdown(): GrpcServer

    /**
     * Initiates a forceful shutdown in which preexisting and new calls are rejected. Although
     * forceful, the shutdown process is still not instantaneous; [isTerminated] will likely
     * return `false` immediately after this method returns. After this call returns, this
     * server has released the listening socket(s) and may be reused by another server.
     *
     * Calling this method before [start] will shut down and terminate the server like
     * normal, but prevents starting the server in the future.
     *
     * @return `this`
     */
    public fun shutdownNow(): GrpcServer

    /**
     * Waits for the server to become terminated, giving up if the timeout is reached.
     *
     * Calling this method before [start] or [shutdown] is permitted and doesn't
     * change its behavior.
     *
     * @return `this`
     */
    public suspend fun awaitTermination(duration: Duration = Duration.INFINITE): GrpcServer
}

/**
 * Creates and configures a gRPC server instance.
 *
 * This function initializes a gRPC server with the provided port and a configuration block
 * ([GrpcServerConfiguration]).
 *
 * To start the server, call the [GrpcServer.start] method.
 * To clean up resources, call the [GrpcServer.shutdown] or [GrpcServer.shutdownNow] methods.
 *
 * ```kt
 * GrpcServer(port) {
 *     credentials = tls(myCertChain, myPrivateKey)
 *     services {
 *         registerService<MyService> { MyServiceImpl() }
 *         registerService<MyOtherService> { MyOtherServiceImpl() }
 *     }
 * }
 * ```
 *
 * @param port The port number where the gRPC server will listen for incoming connections.
 *             This must be a valid and available port on the host system.
 * @param parentContext The parent coroutine context used for managing server-related operations.
 *                      Defaults to an empty coroutine context if not specified.
 * @param configure A configuration lambda receiver,
 *                  allowing customization of server behavior such as credentials, interceptors,
 *                  marshallers, and service registration logic.
 * @return A fully configured `GrpcServer` instance, which must be started explicitly to handle requests.
 */
public fun GrpcServer(
    port: Int,
    parentContext: CoroutineContext = EmptyCoroutineContext,
    configure: GrpcServerConfiguration.() -> Unit = {},
): GrpcServer {
    TODO("REMOVE")
}
