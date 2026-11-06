/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.descriptor

import kotlinx.coroutines.InternalForInheritanceCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyExhaustive
import kotlinx.library.watchdog.IntentionallyMutableCollection
import kotlinx.library.watchdog.IntentionallyOpen
import kotlinx.rpc.KrpcProtocol
import kotlinx.rpc.KrpcService
import kotlinx.rpc.RpcClient
import kotlinx.rpc.RpcProtocol
import kotlinx.rpc.RpcService
import kotlinx.rpc.internal.internalRpcError
import kotlinx.rpc.internal.internalServiceDescriptorOf
import kotlinx.rpc.internal.rpcInternalKClass
import kotlinx.rpc.internal.rpcInternalQualifiedClassNameOrNull
import kotlinx.rpc.internal.utils.ExperimentalRpcApi
import kotlin.reflect.KClass
import kotlin.reflect.KType

@ExperimentalRpcApi
public inline fun <reified Service : RpcService<*, Service>> serviceDescriptorOf(): RpcServiceDescriptor<*, Service> {
    return serviceDescriptorOf(Service::class)
}

@ExperimentalRpcApi
public fun <Service : RpcService<*, Service>> serviceDescriptorOf(kType: KType): RpcServiceDescriptor<*, Service> {
    return serviceDescriptorOf(kType.rpcInternalKClass())
}

@ExperimentalRpcApi
public fun <Service : RpcService<*, Service>> serviceDescriptorOf(kClass: KClass<Service>): RpcServiceDescriptor<*, Service> {
    val maybeDescriptor = internalServiceDescriptorOf(kClass)
        ?: internalRpcError("Unable to find a service descriptor of the $kClass. " +
                "Check that you have applied the “kotlinx.rpc” plugin to your build module.")

    if (maybeDescriptor is RpcServiceDescriptor<*, *>) {
        @Suppress("UNCHECKED_CAST")
        return maybeDescriptor as RpcServiceDescriptor<*, Service>
    }

    internalRpcError(
        "Located descriptor object is not of a desired type ${RpcServiceDescriptor::class}, " +
                "instead found $maybeDescriptor of the class " +
                (maybeDescriptor::class.rpcInternalQualifiedClassNameOrNull ?: maybeDescriptor::class)
    )
}

/**
 * For smart people only
 */
@RequiresOptIn
public annotation class DelicateRpcApi

@IntentionallyOpen(reason = ExemptionReason.API_DESIGN)
@ExperimentalRpcApi
@SubclassOptInRequired(DelicateRpcApi::class)
public interface RpcServiceDescriptor<Protocol : RpcProtocol, Service : RpcService<Protocol, Service>> {
    public val simpleName: String

    public val fqName: String

    public fun getCallable(name: String): RpcCallable<Service>?

    public val callables: Map<String, RpcCallable<Service>>

    public fun createInstance(serviceId: Long, client: RpcClient<Protocol>): Service
}

@IntentionallyOpen(reason = ExemptionReason.API_DESIGN)
@ExperimentalRpcApi
public interface RpcCallable<Service : RpcService<*, Service>> {
    public val name: String
    public val returnType: RpcType
    public val invokator: RpcInvokator<Service>
    @IntentionallyMutableCollection(reason = ExemptionReason.TODO, description = "review before 1.0")
    public val parameters: Array<out RpcParameter>
}

@ExperimentalRpcApi
public val <Service : RpcService<*, Service>> RpcCallable<Service>.unaryInvokator: RpcInvokator.UnaryResponse<Service>
    get() = invokator as RpcInvokator.UnaryResponse<Service>

@ExperimentalRpcApi
public val <Service : RpcService<*, Service>> RpcCallable<Service>.flowInvokator: RpcInvokator.FlowResponse<Service>
    get() = invokator as RpcInvokator.FlowResponse<Service>

@IntentionallyExhaustive(reason = ExemptionReason.API_DESIGN)
@ExperimentalRpcApi
public sealed interface RpcInvokator<Service : RpcService<*, Service>> {
    @IntentionallyOpen(reason = ExemptionReason.API_DESIGN)
    @ExperimentalRpcApi
    public fun interface UnaryResponse<Service : RpcService<*, Service>> : RpcInvokator<Service> {
        @IntentionallyMutableCollection(reason = ExemptionReason.TODO, description = "review before 1.0")
        public suspend fun call(service: Service, arguments: Array<Any?>): Any?
    }

    @IntentionallyOpen(reason = ExemptionReason.API_DESIGN)
    @ExperimentalRpcApi
    public fun interface FlowResponse<Service : RpcService<*, Service>> : RpcInvokator<Service> {
        @IntentionallyMutableCollection(reason = ExemptionReason.TODO, description = "review before 1.0")
        public fun call(service: Service, arguments: Array<Any?>): Flow<Any?>
    }
}

@IntentionallyOpen(reason = ExemptionReason.API_DESIGN)
@ExperimentalRpcApi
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

@IntentionallyOpen(reason = ExemptionReason.API_DESIGN)
@ExperimentalRpcApi
public interface RpcType {
    public val kType: KType

    /**
     * List of annotations with target [AnnotationTarget.TYPE].
     */
    public val annotations: List<Annotation>
}
