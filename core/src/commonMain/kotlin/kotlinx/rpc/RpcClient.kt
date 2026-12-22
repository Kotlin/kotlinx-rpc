/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc

import kotlinx.coroutines.flow.Flow
import kotlinx.library.watchdog.IntentionallyWithoutEqualsHashCodeOrToString
import kotlinx.rpc.internal.utils.DelicateRpcApi
import kotlin.concurrent.atomics.AtomicLong
import kotlin.concurrent.atomics.ExperimentalAtomicApi
import kotlin.concurrent.atomics.incrementAndFetch
import kotlin.reflect.KClass

/**
 * The base class of the client of an RPC protocol.
 *
 * Use [service] to get an instance of a service interface.
 * A protocol client extends this class and implements [RpcUnaryResponseCaller], [RpcFlowResponseCaller], or both.
 *
 * Implemented by: each protocol. kotlinx-rpc has `KrpcClient` and `GrpcClient`.
 *
 * @param Protocol the protocol of the client. The client makes only services of this protocol.
 */
@IntentionallyWithoutEqualsHashCodeOrToString(description = "Revisit before 1.0")
@SubclassOptInRequired(DelicateRpcApi::class)
public abstract class RpcClient<Protocol : RpcProtocol> {
    @OptIn(ExperimentalAtomicApi::class)
    private val serviceIdCounter: AtomicLong = AtomicLong(0)

    /**
     * Creates an instance of the service [T].
     *
     * @param T the exact type of the service to be created.
     * @return new instance of the service.
     */
    public inline fun <reified T : RpcService<Protocol, T>> service(): T {
        return service(T::class)
    }

    /**
     * Creates an instance of the service [T].
     *
     * @param T the exact type of the service to be created.
     * @param serviceKClass [KClass] of the service to be created.
     * @return new instance of the service.
     */
    @OptIn(ExperimentalAtomicApi::class)
    public fun <T : RpcService<Protocol, T>> service(serviceKClass: KClass<T>): T {
        return createStub(serviceKClass.factory, serviceIdCounter.incrementAndFetch())
    }

    /**
     * Creates a stub of [T] with [factory].
     *
     * [service] calls this function with a new [serviceId] for each stub.
     * Check the subtype of [factory] and call its `create` function
     * with a caller that sends the calls of the stub.
     */
    protected abstract fun <T : RpcService<Protocol, T>> createStub(
        factory: RpcServiceStubFactory<Protocol, T>,
        serviceId: Long,
    ): T
}

/**
 * The interface of an RPC client that sends calls with a unary response.
 *
 * A generated service stub calls [callWithUnaryResponse] for each `suspend` function of the service.
 *
 * Implemented by: the [RpcClient] of each protocol.
 *
 * @see RpcFlowResponseCaller
 */
@DelicateRpcApi
@SubclassOptInRequired(DelicateRpcApi::class)
public interface RpcUnaryResponseCaller<Protocol : RpcProtocol> {
    /**
     * Sends [call] to the server and suspends until the response arrives.
     *
     * @param Service the service interface of the call.
     * @param T the return type of the function that [RpcCall.callableName] names.
     * @return the response value. It must have the type [T], because the stub doesn't check the type.
     */
    public suspend fun <Service : RpcService<Protocol, Service>, T> callWithUnaryResponse(
        call: RpcCall<Protocol, Service>
    ): T
}

/**
 * The interface of an RPC client that sends calls with a flow response.
 *
 * A generated service stub calls [callWithFlowResponse] for each service function that returns a [Flow].
 *
 * Implemented by: the [RpcClient] of each protocol.
 *
 * @see RpcUnaryResponseCaller
 */
@DelicateRpcApi
@SubclassOptInRequired(DelicateRpcApi::class)
public interface RpcFlowResponseCaller<Protocol : RpcProtocol> {
    /**
     * Returns a [Flow] of the response values that the server sends for [call].
     *
     * @param Service the service interface of the call.
     * @param T the element type of the [Flow] that the function [RpcCall.callableName] returns.
     * @return the response values. They must have the type [T], because the stub doesn't check the type.
     */
    public fun <Service : RpcService<Protocol, Service>, T> callWithFlowResponse(
        call: RpcCall<Protocol, Service>
    ): Flow<T>
}
