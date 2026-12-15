/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring7

import kotlinx.rpc.internal.WithServiceDescriptor
import kotlinx.rpc.internal.utils.InternalRpcApi
import org.springframework.aot.hint.MemberCategory
import org.springframework.aot.hint.RuntimeHints
import org.springframework.aot.hint.TypeReference
import org.springframework.beans.factory.aot.BeanFactoryInitializationAotContribution
import org.springframework.beans.factory.aot.BeanFactoryInitializationAotProcessor
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory

@OptIn(InternalRpcApi::class)
internal class GrpcServiceBeanAotProcessor : BeanFactoryInitializationAotProcessor {
    override fun processAheadOfTime(
        beanFactory: ConfigurableListableBeanFactory,
    ): BeanFactoryInitializationAotContribution? {
        val serviceTypes = discoverGrpcServices(beanFactory).map { it.serviceType }
        if (serviceTypes.isEmpty()) {
            return null
        }
        return BeanFactoryInitializationAotContribution { generationContext, _ ->
            serviceTypes.forEach { generationContext.runtimeHints.registerGrpcServiceHints(it) }
        }
    }
}

@OptIn(InternalRpcApi::class)
internal fun RuntimeHints.registerGrpcServiceHints(serviceType: Class<*>): Unit {
    val reflection = reflection()
    reflection.registerType(
        TypeReference.of(serviceType),
        MemberCategory.INVOKE_PUBLIC_METHODS,
    )
    reflection.registerType(
        TypeReference.of(WithServiceDescriptor::class.java),
        MemberCategory.INVOKE_PUBLIC_METHODS,
    )
    val descriptorType = serviceType.getAnnotation(WithServiceDescriptor::class.java)?.stub?.java ?: return
    reflection.registerType(
        TypeReference.of(descriptorType),
        MemberCategory.ACCESS_DECLARED_FIELDS,
        MemberCategory.INVOKE_DECLARED_CONSTRUCTORS,
        MemberCategory.INVOKE_PUBLIC_METHODS,
    )
    val stubType = descriptorType.enclosingClass ?: return
    reflection.registerType(TypeReference.of(stubType)) { stubHint ->
        stubHint.withField(descriptorType.simpleName)
    }
}