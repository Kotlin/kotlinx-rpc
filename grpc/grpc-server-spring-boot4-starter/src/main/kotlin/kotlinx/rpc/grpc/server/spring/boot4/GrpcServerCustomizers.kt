/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring.boot4

import io.grpc.TlsServerCredentials
import kotlinx.rpc.grpc.server.GrpcServerInterceptor
import kotlinx.rpc.grpc.server.GrpcTlsClientAuth
import kotlinx.rpc.grpc.server.spring7.GrpcServerConfigurationException
import kotlinx.rpc.grpc.server.spring7.GrpcServerCustomizer
import org.springframework.beans.factory.ObjectProvider
import org.springframework.boot.ssl.NoSuchSslBundleException
import org.springframework.boot.ssl.SslBundle
import org.springframework.boot.ssl.SslBundles
import java.security.KeyStore
import java.security.PrivateKey
import java.security.cert.X509Certificate
import java.util.Collections
import javax.net.ssl.X509KeyManager
import javax.net.ssl.X509TrustManager
import kotlin.time.toKotlinDuration

internal class GrpcServerPropertiesCustomizer(
    private val properties: GrpcServerProperties,
) : GrpcServerCustomizer {
    override fun customize(builder: kotlinx.rpc.grpc.server.GrpcServerBuilder): Unit {
        if (properties.port !in 0..65535) {
            throw GrpcServerConfigurationException(
                "The value for `kotlinx.rpc.grpc.server.port` is invalid. Set it to 0 or a value from 1 to 65535."
            )
        }
        try {
            builder.configuration {
                port = properties.port
                defaultGracePeriod = properties.shutdownGracePeriod.toKotlinDuration()
                maxInboundMessageSize = properties.maxInboundMessageSize
                maxInboundMetadataSize = properties.maxInboundMetadataSize
                properties.maxConnectionIdle?.let { maxConnectionIdle = it.toKotlinDuration() }
                properties.maxConnectionAge?.let { maxConnectionAge = it.toKotlinDuration() }
                properties.maxConnectionAgeGrace?.let { maxConnectionAgeGrace = it.toKotlinDuration() }
                if (properties.keepAlive.time != null || properties.keepAlive.timeout != null) {
                    keepAlive {
                        properties.keepAlive.time?.let { time = it.toKotlinDuration() }
                        properties.keepAlive.timeout?.let { timeout = it.toKotlinDuration() }
                    }
                }
            }
        } catch (cause: IllegalArgumentException) {
            throw GrpcServerConfigurationException(
                "`kotlinx.rpc.grpc.server` has an invalid value. Set valid values for the server properties.",
                cause,
            )
        }
    }
}

internal class GrpcServerSslCustomizer(
    private val properties: GrpcServerProperties,
    private val sslBundles: ObjectProvider<SslBundles>,
) : GrpcServerCustomizer {
    override fun customize(builder: kotlinx.rpc.grpc.server.GrpcServerBuilder): Unit {
        val bundleName = properties.ssl.bundle
        if (bundleName == null) {
            if (properties.ssl.clientAuth != GrpcTlsClientAuth.NONE) {
                throw GrpcServerConfigurationException(
                    "`kotlinx.rpc.grpc.server.ssl.client-auth` needs an SSL bundle. " +
                        "Configure `kotlinx.rpc.grpc.server.ssl.bundle` or set client-auth to NONE."
                )
            }
            return
        }
        val bundles = sslBundles.ifAvailable
            ?: throw GrpcServerConfigurationException(
                "`kotlinx.rpc.grpc.server.ssl.bundle` names a bundle, but Spring has no bundles. " +
                    "Configure a bundle under `spring.ssl.bundle`."
            )
        val bundle = try {
            bundles.getBundle(bundleName)
        } catch (cause: NoSuchSslBundleException) {
            throw GrpcServerConfigurationException(
                "`kotlinx.rpc.grpc.server.ssl.bundle` names '$bundleName', but Spring has no matching bundle. " +
                    "Add this bundle under `spring.ssl.bundle`.",
                cause,
            )
        }
        if (bundle.options.isSpecified) {
            throw GrpcServerConfigurationException(
                "SSL bundle '$bundleName' sets `options.ciphers` or `options.enabled-protocols`, " +
                    "but the gRPC server can't apply them. Remove these options from the bundle."
            )
        }
        if (!bundle.protocol.equals(SslBundle.DEFAULT_PROTOCOL, ignoreCase = true)) {
            throw GrpcServerConfigurationException(
                "SSL bundle '$bundleName' sets the unsupported protocol '${bundle.protocol}'. " +
                    "Set `protocol` to `${SslBundle.DEFAULT_PROTOCOL}`."
            )
        }
        builder.configuration {
            credentials = bundle.toGrpcCredentials(properties.ssl.clientAuth)
        }
    }
}

internal class GrpcServerInterceptorCustomizer(
    private val interceptors: List<GrpcServerInterceptor>,
) : GrpcServerCustomizer {
    override fun customize(builder: kotlinx.rpc.grpc.server.GrpcServerBuilder): Unit {
        if (interceptors.isNotEmpty()) {
            builder.configuration {
                intercept(*this@GrpcServerInterceptorCustomizer.interceptors.toTypedArray())
            }
        }
    }
}

private fun SslBundle.toGrpcCredentials(clientAuth: GrpcTlsClientAuth): kotlinx.rpc.grpc.server.GrpcServerCredentials {
    try {
        val stores = stores
        val keyStore = stores.keyStore ?: throw GrpcServerConfigurationException(
            "`spring.ssl.bundle` has no key store. Configure a key store with a private key and certificate."
        )
        val keyAlias = key.alias ?: keyStore.firstPrivateKeyAlias(key.password ?: stores.keyStorePassword)
        val keyPassword = key.password ?: stores.keyStorePassword
        if (!keyStore.hasPrivateKey(keyAlias, keyPassword)) {
            throw GrpcServerConfigurationException(
                "`spring.ssl.bundle` has no private key for alias '$keyAlias'. Check the key alias."
            )
        }
        val keyManagers = managers.keyManagers
        if (keyManagers.none { it is X509KeyManager }) {
            throw GrpcServerConfigurationException(
                "`spring.ssl.bundle` has no X.509 key manager. " +
                    "Configure a key store with a private key and certificate."
            )
        }
        val trustCertificates = stores.trustStore?.certificates().orEmpty()
        if (clientAuth != GrpcTlsClientAuth.NONE && trustCertificates.isEmpty()) {
            throw GrpcServerConfigurationException(
                "`spring.ssl.bundle` has no trusted client certificates. " +
                    "Configure a trust store or set `kotlinx.rpc.grpc.server.ssl.client-auth` to NONE."
            )
        }
        val credentialsBuilder = TlsServerCredentials.newBuilder().keyManager(*keyManagers)
        if (clientAuth != GrpcTlsClientAuth.NONE) {
            val trustManagers = managers.trustManagers
            if (trustManagers.none { it is X509TrustManager }) {
                throw GrpcServerConfigurationException(
                    "`spring.ssl.bundle` has no X.509 trust manager. " +
                        "Configure a trust store with trusted client certificates."
                )
            }
            credentialsBuilder.trustManager(*trustManagers)
        }
        return credentialsBuilder.clientAuth(clientAuth.toJava()).build()
    } catch (cause: GrpcServerConfigurationException) {
        throw cause
    } catch (cause: Exception) {
        throw GrpcServerConfigurationException(
            "`kotlinx.rpc.grpc.server.ssl.bundle` can't load the selected bundle. " +
                "Check its key, alias, and certificate chain.",
            cause,
        )
    }
}

private fun KeyStore.firstPrivateKeyAlias(password: String?): String = aliasNames().firstOrNull { alias ->
    isKeyEntry(alias) && getKey(alias, password?.toCharArray()) is PrivateKey
} ?: throw GrpcServerConfigurationException(
    "`spring.ssl.bundle` has no private key. Configure a private key in the bundle."
)

private fun KeyStore.hasPrivateKey(alias: String, password: String?): Boolean =
    isKeyEntry(alias) && getKey(alias, password?.toCharArray()) is PrivateKey

private fun KeyStore.certificates(): List<X509Certificate> = aliasNames().mapNotNull { alias ->
    getCertificate(alias) as? X509Certificate
}

private fun KeyStore.aliasNames(): List<String> = Collections.list(aliases())

private fun GrpcTlsClientAuth.toJava(): TlsServerCredentials.ClientAuth = when (this) {
    GrpcTlsClientAuth.NONE -> TlsServerCredentials.ClientAuth.NONE
    GrpcTlsClientAuth.OPTIONAL -> TlsServerCredentials.ClientAuth.OPTIONAL
    GrpcTlsClientAuth.REQUIRE -> TlsServerCredentials.ClientAuth.REQUIRE
}