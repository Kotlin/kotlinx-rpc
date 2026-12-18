/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring.security7

import kotlinx.coroutines.ThreadContextElement
import kotlinx.coroutines.reactor.ReactorContext
import org.springframework.security.core.context.ReactiveSecurityContextHolder
import org.springframework.security.core.context.SecurityContext
import org.springframework.security.core.context.SecurityContextHolder
import reactor.core.publisher.Mono
import reactor.util.context.Context
import reactor.util.context.ContextView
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
    if (!ReactorSecurityContext.isAvailable) {
        return context
    }
    return context + ReactorSecurityContext.element(securityContext, coroutineContext)
}

private object ReactorSecurityContext {
    val isAvailable: Boolean = try {
        listOf(
            ReactorContext::class.java,
            Mono::class.java,
            Context::class.java,
            ReactiveSecurityContextHolder::class.java,
        ).isNotEmpty()
    } catch (_: NoClassDefFoundError) {
        false
    }

    fun element(securityContext: SecurityContext, coroutineContext: CoroutineContext): ReactorContext {
        val securityReactorContext: ContextView =
            ReactiveSecurityContextHolder.withSecurityContext(Mono.just(securityContext))
        val inheritedReactorContext = coroutineContext[ReactorContext]?.context ?: Context.empty()
        return ReactorContext(inheritedReactorContext.putAll(securityReactorContext))
    }
}
