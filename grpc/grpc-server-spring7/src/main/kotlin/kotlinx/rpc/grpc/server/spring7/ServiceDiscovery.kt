/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring7

import kotlinx.rpc.grpc.annotations.Grpc
import kotlinx.rpc.internal.WithServiceCompanion
import org.springframework.aop.scope.ScopedProxyUtils
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory
import org.springframework.util.ClassUtils

internal fun discoverGrpcServices(beanFactory: ConfigurableListableBeanFactory): List<GrpcServiceBean> {
    val services = mutableListOf<GrpcServiceBean>()

    val beanNames = buildSet {
        addAll(beanFactory.beanDefinitionNames)
        addAll(beanFactory.singletonNames)
    }
    for (beanName in beanNames) {
        if (ScopedProxyUtils.isScopedTarget(beanName)) {
            continue
        }
        val beanType = beanFactory.getType(beanName, false) ?: continue
        val userType = ClassUtils.getUserClass(beanType)
        for (serviceType in ClassUtils.getAllInterfacesForClassAsSet(userType)) {
            if (!serviceType.isAnnotationPresent(Grpc::class.java)) {
                continue
            }
            if (!userType.isGeneratedGrpcStubFor(serviceType)) {
                services += GrpcServiceBean(serviceType, beanName)
            }
        }
    }
    return services
}

internal fun Class<*>.isGeneratedGrpcStubFor(serviceType: Class<*>): Boolean {
    val companionType = serviceType.getAnnotation(WithServiceCompanion::class.java)?.companion?.java ?: return false
    val stubType = companionType.enclosingClass ?: return false
    return stubType.isAssignableFrom(this)
}
