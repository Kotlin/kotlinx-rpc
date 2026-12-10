/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.descriptor

import kotlinx.coroutines.flow.Flow
import kotlinx.rpc.RpcProtocol
import kotlinx.rpc.RpcService
import kotlinx.rpc.internal.internalRpcError
import kotlinx.rpc.internal.internalServiceDescriptorOf
import kotlinx.rpc.internal.rpcInternalKClass
import kotlinx.rpc.internal.rpcInternalQualifiedClassNameOrNull
import kotlinx.rpc.internal.utils.DelicateRpcApi
import kotlinx.rpc.internal.utils.InternalForSubclassingRpcApi
import kotlinx.rpc.internal.utils.InternalRpcApi
import kotlin.reflect.KClass
import kotlin.reflect.KType

/**
 * Returns the [RpcServiceDescriptor] that the compiler plugin generates for [Service].
 *
 * If the module of [Service] doesn't apply the `org.jetbrains.kotlinx.rpc.plugin` Gradle plugin,
 * the function throws an exception.
 */
@DelicateRpcApi
public inline fun <reified Service : RpcService<*, Service>> serviceDescriptorOf(): RpcServiceDescriptor<*, Service> {
    return serviceDescriptorOf(Service::class)
}

/**
 * Returns the [RpcServiceDescriptor] that the compiler plugin generates for the service of [kType].
 *
 * If the module of the service doesn't apply the `org.jetbrains.kotlinx.rpc.plugin` Gradle plugin,
 * the function throws an exception.
 *
 * @param kType the type of the service interface. Its classifier must be a class.
 */
@DelicateRpcApi
public fun <Service : RpcService<*, Service>> serviceDescriptorOf(kType: KType): RpcServiceDescriptor<*, Service> {
    return serviceDescriptorOf(kType.rpcInternalKClass())
}

/**
 * Returns the [RpcServiceDescriptor] that the compiler plugin generates for the service of [kClass].
 *
 * If the module of the service doesn't apply the `org.jetbrains.kotlinx.rpc.plugin` Gradle plugin,
 * the function throws an exception.
 *
 * @param kClass the class of the service interface.
 */
@DelicateRpcApi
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
 * The descriptor of an RPC service interface and its functions.
 *
 * The compiler plugin generates one descriptor for each service interface.
 * Get it with [serviceDescriptorOf].
 *
 * @param Protocol the protocol of the service.
 * @param Service the service interface.
 */
@DelicateRpcApi
@SubclassOptInRequired(InternalForSubclassingRpcApi::class)
public interface RpcServiceDescriptor<Protocol : RpcProtocol, Service : RpcService<Protocol, Service>> {
    public val simpleName: String

    public val fqName: String

    public fun getCallable(name: String): RpcCallable<Protocol, Service>?

    public val callables: Map<String, RpcCallable<Protocol, Service>>
}

/**
 * The descriptor of one function of an RPC service.
 *
 * @param Protocol the protocol of the service.
 * @param Service the service interface.
 */
@DelicateRpcApi
@SubclassOptInRequired(InternalForSubclassingRpcApi::class)
public interface RpcCallable<Protocol: RpcProtocol, Service : RpcService<Protocol, Service>> {
    public val name: String
    public val returnType: RpcType
    @InternalRpcApi
    public val invokator: RpcInvokator<Protocol, Service>
    public val parameters: List<RpcParameter>
}

@InternalRpcApi
public val <Protocol: RpcProtocol, Service : RpcService<Protocol, Service>> RpcCallable<Protocol, Service>.unaryInvokator: RpcInvokator.UnaryResponse<Protocol, Service>
    get() = invokator as RpcInvokator.UnaryResponse<Protocol, Service>

@InternalRpcApi
public val <Protocol: RpcProtocol, Service : RpcService<Protocol, Service>> RpcCallable<Protocol, Service>.flowInvokator: RpcInvokator.FlowResponse<Protocol, Service>
    get() = invokator as RpcInvokator.FlowResponse<Protocol, Service>

@InternalRpcApi
public sealed interface RpcInvokator<Protocol: RpcProtocol, Service : RpcService<Protocol, Service>> {
    @InternalRpcApi
    public fun interface UnaryResponse<Protocol: RpcProtocol, Service : RpcService<Protocol, Service>> : RpcInvokator<Protocol, Service> {
        public suspend fun call(service: Service, arguments: List<Any?>): Any?
    }

    @InternalRpcApi
    public fun interface FlowResponse<Protocol: RpcProtocol, Service : RpcService<Protocol, Service>> : RpcInvokator<Protocol, Service> {
        public fun call(service: Service, arguments: List<Any?>): Flow<Any?>
    }
}

/**
 * The descriptor of one parameter of an RPC service function.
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
