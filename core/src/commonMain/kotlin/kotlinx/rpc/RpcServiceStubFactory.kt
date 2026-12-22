/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc

import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyExhaustive
import kotlinx.rpc.internal.utils.InternalForSubclassingRpcApi

/**
 * The factory that creates the stub of an RPC service.
 *
 * The subtype of the factory depends on the functions of the service:
 *
 * | Functions of the service | Subtype |
 * |---|---|
 * | Only `suspend` functions | [UnaryResponse] |
 * | Only functions that return a `Flow` | [FlowResponse] |
 * | Both | [EitherResponse] |
 * | None | [UnaryResponse] and [FlowResponse] |
 *
 * Implemented by: the compiler plugin, in the companion object of each service interface.
 *
 * @param Protocol the protocol of the service.
 * @param Service the service interface.
 */
@IntentionallyExhaustive(reason = ExemptionReason.API_DESIGN)
public sealed interface RpcServiceStubFactory<Protocol : RpcProtocol, Service : RpcService<Protocol, Service>> {
    /**
     * The factory of a service that has only `suspend` functions.
     */
    @SubclassOptInRequired(InternalForSubclassingRpcApi::class)
    public interface UnaryResponse<Protocol : RpcProtocol, Service : RpcService<Protocol, Service>> :
        RpcServiceStubFactory<Protocol, Service> {

        /**
         * Creates a stub of [Service] that sends each call to [caller].
         */
        public fun create(serviceId: Long, caller: RpcUnaryResponseCaller<Protocol>): Service
    }

    /**
     * The factory of a service that only has functions that return a `Flow`.
     */
    @SubclassOptInRequired(InternalForSubclassingRpcApi::class)
    public interface FlowResponse<Protocol : RpcProtocol, Service : RpcService<Protocol, Service>> :
        RpcServiceStubFactory<Protocol, Service> {

        /**
         * Creates a stub of [Service] that sends each call to [caller].
         */
        public fun create(serviceId: Long, caller: RpcFlowResponseCaller<Protocol>): Service
    }

    /**
     * The factory of a service that has `suspend` functions and functions that return a `Flow`.
     */
    @SubclassOptInRequired(InternalForSubclassingRpcApi::class)
    public interface EitherResponse<Protocol : RpcProtocol, Service : RpcService<Protocol, Service>> :
        RpcServiceStubFactory<Protocol, Service> {

        /**
         * Creates a stub of [Service] that sends each call to [caller].
         *
         * @param Caller the type of the client. It must implement both caller interfaces.
         */
        public fun <Caller> create(serviceId: Long, caller: Caller): Service
            where Caller : RpcFlowResponseCaller<Protocol>,
                  Caller : RpcUnaryResponseCaller<Protocol>
    }
}
