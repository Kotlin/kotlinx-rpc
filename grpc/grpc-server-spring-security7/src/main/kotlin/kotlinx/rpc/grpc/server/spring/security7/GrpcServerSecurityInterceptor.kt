/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring.security7

import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyWithoutEqualsHashCodeOrToString
import kotlinx.rpc.grpc.GrpcStatus
import kotlinx.rpc.grpc.GrpcStatusCode
import kotlinx.rpc.grpc.server.GrpcServerCallScope
import kotlinx.rpc.grpc.server.GrpcServerInterceptor
import kotlinx.rpc.grpc.server.spring7.GrpcServerConfigurationException
import org.apache.commons.logging.Log
import org.apache.commons.logging.LogFactory
import org.springframework.core.Ordered
import org.springframework.security.access.AccessDeniedException
import org.springframework.security.authentication.AnonymousAuthenticationToken
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.BadCredentialsException
import org.springframework.security.authorization.AuthorizationResult
import org.springframework.security.core.Authentication
import org.springframework.security.core.AuthenticationException
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.core.context.SecurityContext
import org.springframework.security.core.context.SecurityContextHolder
import java.util.function.Supplier

/**
 * Authenticates each gRPC call with Spring Security and decides access before the service function runs.
 *
 * With the Spring Boot starter, declare the interceptor as a bean. Without the starter, pass it to `intercept` in a
 * `GrpcServerCustomizer`.
 *
 * For each call, the interceptor does these steps:
 *
 * 1. It reads the credentials of the call and passes them to [authenticationManager].
 * 2. It checks the rules of [GrpcServerSecurityDsl.authorizeCalls]. Without rules, it rejects a call that isn't
 *    authenticated.
 * 3. It runs the later interceptors and the service function with the `SecurityContext` of the caller.
 *    `SecurityContextHolder` returns this context on every thread of the call coroutine. When
 *    `kotlinx-coroutines-reactor` is on the classpath, `ReactiveSecurityContextHolder` returns it too.
 *
 * A call without credentials uses an anonymous authentication named `anonymousUser` with the authority
 * `ROLE_ANONYMOUS`. This authentication isn't `null`. Check its type or authority to identify an anonymous caller.
 *
 * So `@PreAuthorize` and the other method security annotations work on a service bean. The application enables them
 * with `@EnableMethodSecurity` or `@EnableReactiveMethodSecurity`.
 *
 * The interceptor closes a call with one of these statuses:
 *
 * - `UNAUTHENTICATED`: the credentials are malformed, `authenticationManager` rejects them, or a call without
 *   credentials has no access.
 * - `PERMISSION_DENIED`: the caller is authenticated, and a rule or a method security annotation denies access.
 *
 * @param authenticationManager authenticates the token that an extractor returns
 * @param configure selects the credentials to read and declares the rules
 * @throws GrpcServerConfigurationException if [configure] doesn't select credentials
 */
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.API_DESIGN)
public class GrpcServerSecurityInterceptor(
    private val authenticationManager: AuthenticationManager,
    configure: GrpcServerSecurityDsl.() -> Unit,
) : GrpcServerInterceptor, Ordered {
    private val logger: Log = LogFactory.getLog(GrpcServerSecurityInterceptor::class.java)
    private val security: GrpcServerSecurityDsl = GrpcServerSecurityDsl().apply(configure)

    init {
        if (security.extractors.isEmpty()) {
            throw GrpcServerConfigurationException(
                "The gRPC server security doesn't read credentials. " +
                    "Call httpBasic(), bearerToken(), or authenticationExtractor() in the security configuration."
            )
        }
    }

    /** Returns `-100`. An interceptor bean with a higher order value runs after this interceptor. */
    override fun getOrder(): Int = -100

    override fun <Request, Response> GrpcServerCallScope<Request, Response>.intercept(
        request: Flow<Request>,
    ): Flow<Response> {
        val callScope = this
        val call = GrpcSecuredCall(method.getFullMethodName(), requestHeaders)
        var authentication: Authentication? = null
        return flow {
            val callAuthentication = authenticate(call)
            authentication = callAuthentication
            authorize(call, callAuthentication)

            val securedCall = flow { emitAll(callScope.proceed(request)) }
            val coroutineContext = currentCoroutineContext()
            val securityContextCoroutineContext = securityContextCoroutineElement(
                securityContextOf(callAuthentication),
                coroutineContext,
            )
            emitAll(securedCall.flowOn(securityContextCoroutineContext))
        }.catch { cause ->
            when (cause) {
                is AuthenticationException -> {
                    logger.debug("Authentication of the gRPC call ${call.fullMethodName} failed.", cause)
                    callScope.close(GrpcStatus(GrpcStatusCode.UNAUTHENTICATED, "Authentication failed."))
                }
                is AccessDeniedException -> {
                    logger.debug("Access to the gRPC call ${call.fullMethodName} was denied.", cause)
                    callScope.close(accessDeniedStatus(authentication))
                }
                else -> {
                    throw cause
                }
            }
        }
    }

    private fun securityContextOf(authentication: Authentication?): SecurityContext =
        SecurityContextHolder.createEmptyContext().also { it.authentication = authentication }

    private fun accessDeniedStatus(authentication: Authentication?): GrpcStatus =
        if (authentication == null || authentication is AnonymousAuthenticationToken) {
            GrpcStatus(GrpcStatusCode.UNAUTHENTICATED, "Authentication is required.")
        } else {
            GrpcStatus(GrpcStatusCode.PERMISSION_DENIED, "Access is denied.")
        }

    private fun authenticate(call: GrpcSecuredCall): Authentication {
        val authorization = authorizationHeader(call)
        var extracted: Authentication? = null
        for (extractor in security.extractors) {
            extracted = extractor.extract(call)
            if (extracted != null) {
                break
            }
        }
        if (extracted == null) {
            if (authorization != null) {
                throw BadCredentialsException("The authorization scheme is not supported.")
            }
            return anonymousAuthentication()
        }
        return authenticationManager.authenticate(extracted).also {
            if (!it.isAuthenticated) {
                throw BadCredentialsException("The credentials were not accepted.")
            }
        }
    }

    private fun authorize(call: GrpcSecuredCall, authentication: Authentication): Unit {
        if (!security.hasAuthorizationRules) {
            if (authentication is AnonymousAuthenticationToken) {
                throw BadCredentialsException("Authentication is required.")
            }
            return
        }

        val rule = security.rules.firstOrNull { it.matches(call) }
        val result: AuthorizationResult? = rule?.authorizationManager?.authorize(Supplier { authentication }, call)
        if (result?.isGranted != true) {
            throw AccessDeniedException("Access is denied.")
        }
    }

    private fun anonymousAuthentication(): Authentication = AnonymousAuthenticationToken(
        "kotlinx-rpc-grpc",
        "anonymousUser",
        listOf(SimpleGrantedAuthority("ROLE_ANONYMOUS")),
    )
}
