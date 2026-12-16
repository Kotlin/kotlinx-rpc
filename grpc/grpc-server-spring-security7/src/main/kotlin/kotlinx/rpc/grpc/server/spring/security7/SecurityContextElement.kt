/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring.security7

import kotlinx.coroutines.ThreadContextElement
import kotlinx.rpc.grpc.server.spring7.GrpcServerConfigurationException
import org.springframework.security.core.context.SecurityContext
import org.springframework.security.core.context.SecurityContextHolder
import kotlin.coroutines.CoroutineContext

internal class SecurityContextElement(
    private val securityContext: SecurityContext,
) : ThreadContextElement<SecurityContext>, CoroutineContext.Element {
    override val key: CoroutineContext.Key<SecurityContextElement>
        get() = Key

    override fun updateThreadContext(context: CoroutineContext): SecurityContext {
        val previous = SecurityContextHolder.getContext()
        SecurityContextHolder.setContext(securityContext)
        return previous
    }

    override fun restoreThreadContext(context: CoroutineContext, oldState: SecurityContext): Unit {
        SecurityContextHolder.setContext(oldState)
    }

    companion object Key : CoroutineContext.Key<SecurityContextElement>
}

internal fun securityContextCoroutineElement(
    securityContext: SecurityContext,
    coroutineContext: CoroutineContext,
): CoroutineContext {
    val context = SecurityContextElement(securityContext)
    val reactorElementType = try {
        Class.forName("kotlinx.coroutines.reactor.ReactorContext")
    } catch (_: ClassNotFoundException) {
        return context
    }

    return try {
        val monoType = Class.forName("reactor.core.publisher.Mono")
        val reactorContextType = Class.forName("reactor.util.context.Context")
        val reactorContextViewType = Class.forName("reactor.util.context.ContextView")
        val mono = monoType.getMethod("just", Any::class.java).invoke(null, securityContext)
        val reactiveSecurityContextHolder = Class.forName(
            "org.springframework.security.core.context.ReactiveSecurityContextHolder"
        )
        val securityReactorContext = reactiveSecurityContextHolder.getMethod("withSecurityContext", monoType)
            .invoke(null, mono)
        val reactorKey = reactorElementType.getField("Key").get(null)
        val inheritedReactorElement = coroutineContext.fold(null as CoroutineContext.Element?) { existing, element ->
            if (element.key == reactorKey) {
                element
            } else {
                existing
            }
        }
        val reactorContext = if (inheritedReactorElement == null) {
            securityReactorContext
        } else {
            val inheritedReactorContext = reactorElementType.getMethod("getContext").invoke(inheritedReactorElement)
            reactorContextType.getMethod("putAll", reactorContextViewType)
                .invoke(inheritedReactorContext, securityReactorContext)
        }
        context + (
            reactorElementType.getConstructor(reactorContextType).newInstance(reactorContext) as CoroutineContext
        )
    } catch (cause: ReflectiveOperationException) {
        throw GrpcServerConfigurationException("The Reactor security context could not be created.", cause)
    }
}
