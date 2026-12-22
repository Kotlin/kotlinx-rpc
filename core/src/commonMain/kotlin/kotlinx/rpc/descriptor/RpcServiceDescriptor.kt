/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.descriptor

import kotlinx.coroutines.flow.Flow
import kotlinx.library.watchdog.IntentionallyOpen
import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyExhaustive
import kotlinx.rpc.RpcProtocol
import kotlinx.rpc.RpcService
import kotlinx.rpc.internal.internalRpcError
import kotlinx.rpc.internal.internalServiceCompanionOf
import kotlinx.rpc.internal.rpcInternalKClass
import kotlinx.rpc.internal.utils.DelicateRpcApi
import kotlinx.rpc.internal.utils.InternalForSubclassingRpcApi
import kotlin.reflect.KClass
import kotlin.reflect.KType

/**
 * Returns the companion object that the compiler plugin generates for [Service].
 *
 * By default, the companion object is the [RpcServiceDescriptor] and the [RpcServiceStubFactory][kotlinx.rpc.RpcServiceStubFactory]
 * of [Service]. Cast the result to the type you need.
 *
 * If the module of [Service] doesn't apply the `org.jetbrains.kotlinx.rpc.plugin` Gradle plugin,
 * the function throws an exception.
 */
@DelicateRpcApi
public inline fun <reified Service : RpcService<*, Service>> serviceCompanionOf(): Any {
    return serviceCompanionOf(Service::class)
}

/**
 * Returns the companion object that the compiler plugin generates for the service of [kType].
 *
 * By default, the companion object is the [RpcServiceDescriptor] and the [RpcServiceStubFactory][kotlinx.rpc.RpcServiceStubFactory]
 * of the service. Cast the result to the type you need.
 *
 * If the module of the service doesn't apply the `org.jetbrains.kotlinx.rpc.plugin` Gradle plugin,
 * the function throws an exception.
 *
 * @param kType the type of the service interface. Its classifier must be a class.
 */
@DelicateRpcApi
public fun <Service : RpcService<*, Service>> serviceCompanionOf(kType: KType): Any {
    return serviceCompanionOf(kType.rpcInternalKClass<Service>())
}

/**
 * Returns the companion object that the compiler plugin generates for the service of [kClass].
 *
 * By default, the companion object is the [RpcServiceDescriptor] and the [RpcServiceStubFactory][kotlinx.rpc.RpcServiceStubFactory]
 * of the service. Cast the result to the type you need.
 *
 * If the module of the service doesn't apply the `org.jetbrains.kotlinx.rpc.plugin` Gradle plugin,
 * the function throws an exception.
 *
 * @param kClass the class of the service interface.
 */
@DelicateRpcApi
public fun <Service : RpcService<*, Service>> serviceCompanionOf(kClass: KClass<Service>): Any {
    return internalServiceCompanionOf(kClass)
        ?: internalRpcError(
            "Unable to find the generated companion of $kClass. " +
                "Check that the module of the service applies the kotlinx.rpc Gradle plugin."
        )
}

/**
 * The descriptor of an RPC service interface and its functions.
 *
 * Get it with the `descriptor` extension property of the service class: `MyService::class.descriptor`.
 *
 * Implemented by: the compiler plugin, in the companion object of each service interface.
 *
 * @param Protocol the protocol of the service.
 * @param Service the service interface.
 */
@DelicateRpcApi
@SubclassOptInRequired(InternalForSubclassingRpcApi::class)
public interface RpcServiceDescriptor<Protocol : RpcProtocol, Service : RpcService<Protocol, Service>> {
    public val simpleName: String

    public val fqName: String

    public val methods: Map<String, RpcMethodDescriptor<Protocol, Service>>
}

/**
 * The descriptor of one function of an RPC service.
 *
 * Implemented by: kotlinx-rpc.
 * The compiler plugin uses the implementation in the [RpcServiceDescriptor] that it generates:
 * one instance for each service function.
 *
 * @param Protocol the protocol of the service.
 * @param Service the service interface.
 */
@DelicateRpcApi
@SubclassOptInRequired(InternalForSubclassingRpcApi::class)
public interface RpcMethodDescriptor<Protocol : RpcProtocol, Service : RpcService<Protocol, Service>> {
    public val name: String
    public val returnType: RpcType
    public val invoker: RpcInvoker<Protocol, Service>
    public val parameters: List<RpcParameter>
}

/**
 * The [RpcMethodDescriptor.invoker] of a `suspend` service function.
 */
@DelicateRpcApi
public val <
    Protocol : RpcProtocol,
    Service : RpcService<Protocol, Service>,
    > RpcMethodDescriptor<Protocol, Service>.unaryInvoker: RpcInvoker.UnaryResponse<Protocol, Service>
    get() = invoker as RpcInvoker.UnaryResponse<Protocol, Service>

/**
 * The [RpcMethodDescriptor.invoker] of a service function that returns a [Flow].
 */
@DelicateRpcApi
public val <
    Protocol : RpcProtocol,
    Service : RpcService<Protocol, Service>,
    > RpcMethodDescriptor<Protocol, Service>.flowInvoker: RpcInvoker.FlowResponse<Protocol, Service>
    get() = invoker as RpcInvoker.FlowResponse<Protocol, Service>

/**
 * Calls one function of an RPC service on the service implementation of the server.
 *
 * The [RpcServer][kotlinx.rpc.RpcServer] of a protocol gets the invoker from [RpcMethodDescriptor.invoker]
 * and calls it for each request.
 * The subtype depends on the service function:
 *
 * | Service function | Subtype |
 * |---|---|
 * | A `suspend` function | [UnaryResponse] |
 * | A function that returns a [Flow] | [FlowResponse] |
 *
 * Implemented by: the compiler plugin, for each service function.
 *
 * @param Protocol the protocol of the service.
 * @param Service the service interface.
 */
@DelicateRpcApi
@IntentionallyExhaustive(reason = ExemptionReason.API_DESIGN)
public sealed interface RpcInvoker<Protocol : RpcProtocol, Service : RpcService<Protocol, Service>> {
    /**
     * The invoker of a `suspend` service function.
     */
    @DelicateRpcApi
    @IntentionallyOpen(reason = ExemptionReason.API_DESIGN)
    public fun interface UnaryResponse<
        Protocol : RpcProtocol,
        Service : RpcService<Protocol, Service>,
        > : RpcInvoker<Protocol, Service> {
        /**
         * Calls the service function on [service] and suspends until the function returns.
         */
        public suspend fun call(service: Service, arguments: List<Any?>): Any?
    }

    /**
     * The invoker of a service function that returns a [Flow].
     */
    @DelicateRpcApi
    @IntentionallyOpen(reason = ExemptionReason.API_DESIGN)
    public fun interface FlowResponse<
        Protocol : RpcProtocol,
        Service : RpcService<Protocol, Service>,
        > : RpcInvoker<Protocol, Service> {
        /**
         * Calls the service function on [service].
         */
        public fun call(service: Service, arguments: List<Any?>): Flow<Any?>
    }
}

/**
 * The descriptor of one parameter of an RPC service function.
 *
 * Implemented by: kotlinx-rpc.
 * The compiler plugin uses the implementation in the [RpcServiceDescriptor] that it generates:
 * one instance for each parameter.
 */
@DelicateRpcApi
@SubclassOptInRequired(InternalForSubclassingRpcApi::class)
public interface RpcParameter {
    public val name: String
    public val type: RpcType
    public val isOptional: Boolean

    /**
     * List of annotations with target [AnnotationTarget.VALUE_PARAMETER].
     *
     * Don't confuse with [RpcType.annotations].
     */
    public val annotations: List<Annotation>
}

/**
 * The descriptor of a parameter type or a return type of an RPC service function.
 *
 * Implemented by: kotlinx-rpc.
 * The compiler plugin uses the implementation in the [RpcServiceDescriptor] that it generates:
 * one instance for each parameter type and return type.
 */
@DelicateRpcApi
@SubclassOptInRequired(InternalForSubclassingRpcApi::class)
public interface RpcType {
    public val kType: KType

    /**
     * List of annotations with target [AnnotationTarget.TYPE].
     */
    public val annotations: List<Annotation>
}
