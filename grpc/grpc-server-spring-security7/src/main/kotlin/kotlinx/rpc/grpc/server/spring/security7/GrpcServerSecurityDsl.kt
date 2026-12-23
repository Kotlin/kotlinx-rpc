/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring.security7

import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyWithoutEqualsHashCodeOrToString
import kotlinx.rpc.descriptor.serviceDescriptorOf
import kotlinx.rpc.grpc.annotations.Grpc
import kotlinx.rpc.grpc.descriptor.GrpcServiceDescriptor
import kotlinx.rpc.grpc.server.spring7.GrpcServerConfigurationException
import org.springframework.asm.AnnotationVisitor
import org.springframework.asm.ClassReader
import org.springframework.asm.ClassVisitor
import org.springframework.asm.Opcodes
import org.springframework.core.io.ClassPathResource
import org.springframework.security.authorization.AuthenticatedAuthorizationManager
import org.springframework.security.authorization.AuthorityAuthorizationManager
import org.springframework.security.authorization.AuthorizationDecision
import org.springframework.security.authorization.AuthorizationManager
import org.springframework.security.core.Authentication
import org.springframework.util.ClassUtils
import org.springframework.util.PatternMatchUtils
import java.io.IOException
import kotlin.reflect.KClass

/** Configures the credentials that a [GrpcServerSecurityInterceptor] reads and its rules for calls. */
@GrpcSecurityDsl
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.API_DESIGN)
public class GrpcServerSecurityDsl internal constructor() {
    internal val extractors: MutableList<GrpcAuthenticationExtractor> = mutableListOf()

    internal val rules: MutableList<GrpcCallRule> = mutableListOf()

    internal var hasAuthorizationRules: Boolean = false

    /** Reads the `authorization: Basic` header of a call as a user name and a password. */
    public fun httpBasic(): Unit {
        extractors += HttpBasicAuthenticationExtractor
    }

    /**
     * Reads the `authorization: Bearer` header of a call as a bearer token.
     *
     * The application must add `spring-security-oauth2-resource-server` to its runtime classpath.
     * The `AuthenticationManager` of the interceptor must have a provider for `BearerTokenAuthenticationToken`,
     * for example `JwtAuthenticationProvider`.
     *
     * @throws GrpcServerConfigurationException if the resource server library isn't on the classpath
     */
    public fun bearerToken(): Unit {
        extractors += bearerTokenAuthenticationExtractor()
    }

    /**
     * Adds an extractor for credentials in another format.
     *
     * The interceptor calls the extractors in the order of registration and uses the first token.
     */
    public fun authenticationExtractor(extractor: GrpcAuthenticationExtractor): Unit {
        extractors += extractor
    }

    /**
     * Adds rules that decide access by the gRPC method name.
     *
     * The interceptor checks the rules in the order of registration. The first rule with a matching pattern decides.
     * The interceptor denies a call that doesn't match a rule.
     *
     * Without a call to this function, the interceptor rejects every call that isn't authenticated.
     */
    public fun authorizeCalls(block: GrpcCallAuthorizationDsl.() -> Unit): Unit {
        hasAuthorizationRules = true
        val authorization = GrpcCallAuthorizationDsl()
        authorization.block()
        rules += authorization.rules
    }
}

/**
 * Declares the rules of [GrpcServerSecurityDsl.authorizeCalls].
 *
 * A pattern is a full gRPC method name in the form `package.Service/Method`. `*` in a pattern matches any number of
 * characters.
 */
@GrpcSecurityDsl
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.API_DESIGN)
public class GrpcCallAuthorizationDsl internal constructor() {
    internal val rules: MutableList<GrpcCallRule> = mutableListOf()

    /** The pattern that matches every gRPC method. */
    public val anyCall: String
        get() = "*"

    /** Grants access to every caller, also to a caller without credentials. */
    public val permitAll: AuthorizationManager<GrpcSecuredCall>
        get() = AuthorizationManager { _, _ -> AuthorizationDecision(true) }

    /** Denies access to every caller. */
    public val denyAll: AuthorizationManager<GrpcSecuredCall>
        get() = AuthorizationManager { _, _ -> AuthorizationDecision(false) }

    /** Grants access to every authenticated caller. */
    public val authenticated: AuthorizationManager<GrpcSecuredCall>
        get() = AuthenticatedAuthorizationManager.authenticated()

    /**
     * Returns the pattern that matches every method of a service.
     *
     * @param serviceType a service interface with the `@Grpc` annotation
     * @throws GrpcServerConfigurationException if [serviceType] has no `@Grpc` annotation
     */
    public fun service(serviceType: KClass<*>): String = servicePattern(serviceType.java)

    /**
     * Returns the pattern that matches every method of a service.
     *
     * @param Service a service interface with the `@Grpc` annotation
     * @throws GrpcServerConfigurationException if [Service] has no `@Grpc` annotation
     */
    public inline fun <reified Service : Any> service(): String = service(Service::class)

    /**
     * Adds a rule.
     *
     * @param methodPattern the pattern for the full gRPC method name, for example `greeter.GreeterService/SayHello`,
     *   the result of [service], or [anyCall]
     * @param authorizationManager decides access for a call that matches [methodPattern], for example [permitAll],
     *   [authenticated], or the result of [hasRole]
     * @throws GrpcServerConfigurationException if [methodPattern] is blank
     */
    public fun authorize(
        methodPattern: String,
        authorizationManager: AuthorizationManager<GrpcSecuredCall>,
    ): Unit {
        requireConfiguration(methodPattern.isNotBlank()) {
            "The method pattern of a gRPC call rule is blank. " +
                "Pass a full gRPC method name, for example 'package.Service/Method'."
        }
        rules += GrpcCallRule(methodPattern, authorizationManager)
    }

    /** Grants access to a caller with the authority [authority]. */
    public fun hasAuthority(authority: String): AuthorizationManager<GrpcSecuredCall> = hasAnyAuthority(authority)

    /**
     * Grants access to a caller with one or more of [authorities].
     *
     * @throws GrpcServerConfigurationException if [authorities] is empty
     */
    public fun hasAnyAuthority(vararg authorities: String): AuthorizationManager<GrpcSecuredCall> {
        requireConfiguration(authorities.isNotEmpty()) {
            "A gRPC call rule must name one or more authorities or roles."
        }
        return AuthorityAuthorizationManager.hasAnyAuthority(*authorities)
    }

    /**
     * Grants access to a caller with the role [role].
     *
     * @param role the role name, with or without the `ROLE_` prefix
     */
    public fun hasRole(role: String): AuthorizationManager<GrpcSecuredCall> = hasAnyRole(role)

    /**
     * Grants access to a caller with one or more of [roles].
     *
     * @param roles the role names, each with or without the `ROLE_` prefix
     * @throws GrpcServerConfigurationException if [roles] is empty
     */
    public fun hasAnyRole(vararg roles: String): AuthorizationManager<GrpcSecuredCall> =
        hasAnyAuthority(*roles.map(::roleAuthority).toTypedArray())

    private fun roleAuthority(role: String): String =
        if (role.startsWith(ROLE_PREFIX)) {
            role
        } else {
            ROLE_PREFIX + role
        }
}

private const val ROLE_PREFIX = "ROLE_"

/** Marks the receivers of the gRPC server security DSL. */
@DslMarker
@Target(AnnotationTarget.CLASS, AnnotationTarget.ANNOTATION_CLASS, AnnotationTarget.TYPE, AnnotationTarget.TYPEALIAS)
public annotation class GrpcSecurityDsl

internal class GrpcCallRule(
    val methodPattern: String,
    val authorizationManager: AuthorizationManager<GrpcSecuredCall>,
)

internal fun servicePattern(serviceType: Class<*>): String {
    val grpc = requireConfiguration(serviceType.getAnnotation(Grpc::class.java)) {
        "${serviceType.name} has no @Grpc annotation, so it has no gRPC service name. " +
            "Pass a @Grpc service interface."
    }
    val descriptor = requireConfiguration(serviceDescriptorOf(serviceType.kotlin) as? GrpcServiceDescriptor<*>) {
        "${serviceType.name} has no generated gRPC service descriptor."
    }
    val protoPackage = when {
        grpc.protoPackage.isNotEmpty() -> grpc.protoPackage
        serviceType.packageName.isEmpty() || serviceType.declaresProtoPackage() -> ""
        else -> serviceType.packageName
    }.trim()
    val fullName = if (protoPackage.isEmpty()) {
        descriptor.simpleName
    } else {
        "$protoPackage.${descriptor.simpleName}"
    }
    return "$fullName/*"
}

private fun Class<*>.declaresProtoPackage(): Boolean {
    val visitor = GrpcPackageVisitor()
    val resource = ClassPathResource(ClassUtils.getClassFileName(this), this)
    val flags = ClassReader.SKIP_CODE or ClassReader.SKIP_DEBUG or ClassReader.SKIP_FRAMES
    try {
        resource.inputStream.use { ClassReader(it).accept(visitor, flags) }
    } catch (cause: IOException) {
        throw GrpcServerConfigurationException("Cannot read the @Grpc annotation on $name.", cause)
    }
    return visitor.declaresProtoPackage
}

private class GrpcPackageVisitor : ClassVisitor(Opcodes.ASM9) {
    var declaresProtoPackage: Boolean = false
        private set

    override fun visitAnnotation(descriptor: String, visible: Boolean): AnnotationVisitor? {
        if (descriptor != Grpc::class.java.descriptorString()) {
            return null
        }

        return object : AnnotationVisitor(api) {
            override fun visit(name: String, value: Any) {
                if (name == Grpc::protoPackage.name) {
                    declaresProtoPackage = true
                }
            }
        }
    }
}

internal fun GrpcCallRule.matches(call: GrpcSecuredCall): Boolean =
    PatternMatchUtils.simpleMatch(methodPattern, call.fullMethodName)

private object HttpBasicAuthenticationExtractor : GrpcAuthenticationExtractor {
    override fun extract(call: GrpcSecuredCall): Authentication? = extractBasicAuthentication(call)
}
