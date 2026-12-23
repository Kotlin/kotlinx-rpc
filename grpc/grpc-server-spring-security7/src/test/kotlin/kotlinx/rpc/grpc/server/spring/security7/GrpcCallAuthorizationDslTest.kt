/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring.security7

import kotlinx.rpc.grpc.GrpcMetadata
import kotlinx.rpc.grpc.annotations.Grpc
import kotlinx.rpc.grpc.server.spring7.GrpcServerConfigurationException
import kotlinx.rpc.grpc.test.GreeterService
import kotlinx.rpc.grpc.test.UnqualifiedService
import kotlinx.rpc.grpc.test.withJavaPkg.TheService
import org.junit.jupiter.api.Test
import org.springframework.security.authentication.AnonymousAuthenticationToken
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.authorization.AuthorizationManager
import org.springframework.security.core.Authentication
import org.springframework.security.core.authority.SimpleGrantedAuthority
import java.util.function.Supplier
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class GrpcCallAuthorizationDslTest {
    private val dsl: GrpcCallAuthorizationDsl = GrpcCallAuthorizationDsl()

    @Test
    fun servicePatternUsesTheProtoPackage(): Unit {
        assertEquals("kotlinx.rpc.grpc.test.GreeterService/*", dsl.service<GreeterService>())
        assertEquals("protopackage.TheService/*", dsl.service<TheService>())
        assertEquals("UnqualifiedService/*", dsl.service<UnqualifiedService>())
    }

    @Test
    fun servicePatternDoesNotResolveMessageMarshallers(): Unit {
        assertEquals("kotlinx.rpc.grpc.server.spring.security7.TextEcho/*", dsl.service<StringEchoService>())
    }

    @Test
    fun servicePatternRejectsATypeWithoutGrpcAnnotation(): Unit {
        assertFailsWith<GrpcServerConfigurationException> { dsl.service<String>() }
    }

    @Test
    fun blankMethodPatternIsRejected(): Unit {
        assertFailsWith<GrpcServerConfigurationException> { dsl.authorize(" ", dsl.permitAll) }
    }

    @Test
    fun ruleWithoutAuthoritiesIsRejected(): Unit {
        assertFailsWith<GrpcServerConfigurationException> { dsl.hasAnyAuthority() }
        assertFailsWith<GrpcServerConfigurationException> { dsl.hasAnyRole() }
    }

    @Test
    fun roleRulesAcceptTheRoleNameWithAndWithoutPrefix(): Unit {
        val user = UsernamePasswordAuthenticationToken.authenticated(
            "ada",
            null,
            listOf(SimpleGrantedAuthority("ROLE_USER")),
        )

        assertTrue(dsl.hasRole("USER").grants(user))
        assertTrue(dsl.hasRole("ROLE_USER").grants(user))
        assertTrue(dsl.hasAnyRole("ADMIN", "USER").grants(user))
        assertTrue(dsl.hasAuthority("ROLE_USER").grants(user))
        assertFalse(dsl.hasRole("ADMIN").grants(user))
        assertFalse(dsl.hasAuthority("USER").grants(user))
    }

    @Test
    fun anonymousCallerPassesOnlyPermitAll(): Unit {
        val anonymous = AnonymousAuthenticationToken(
            "key",
            "anonymousUser",
            listOf(SimpleGrantedAuthority("ROLE_ANONYMOUS")),
        )

        assertTrue(dsl.permitAll.grants(anonymous))
        assertFalse(dsl.authenticated.grants(anonymous))
        assertFalse(dsl.hasRole("USER").grants(anonymous))
        assertFalse(dsl.denyAll.grants(anonymous))
    }

    @Test
    fun rulePatternMatchesTheFullMethodName(): Unit {
        dsl.authorize(dsl.service<TheService>(), dsl.permitAll)
        dsl.authorize("protopackage.TheService/TheMethod", dsl.permitAll)
        dsl.authorize(dsl.anyCall, dsl.permitAll)
        val (serviceRule, methodRule, anyCallRule) = dsl.rules

        val sameService = GrpcSecuredCall("protopackage.TheService/TheMethod", GrpcMetadata())
        val otherMethod = GrpcSecuredCall("protopackage.TheService/OtherMethod", GrpcMetadata())
        val otherService = GrpcSecuredCall("protopackage.TheServiceV2/TheMethod", GrpcMetadata())

        assertTrue(serviceRule.matches(sameService))
        assertTrue(serviceRule.matches(otherMethod))
        assertFalse(serviceRule.matches(otherService))
        assertTrue(methodRule.matches(sameService))
        assertFalse(methodRule.matches(otherMethod))
        assertTrue(anyCallRule.matches(otherService))
        assertEquals("protopackage.TheService", sameService.serviceName)
    }

    private fun AuthorizationManager<GrpcSecuredCall>.grants(authentication: Authentication): Boolean =
        authorize(Supplier { authentication }, GrpcSecuredCall("protopackage.TheService/TheMethod", GrpcMetadata()))
            ?.isGranted == true
}

@Grpc(protoServiceName = "TextEcho")
private interface StringEchoService {
    suspend fun echo(message: String): String
}
