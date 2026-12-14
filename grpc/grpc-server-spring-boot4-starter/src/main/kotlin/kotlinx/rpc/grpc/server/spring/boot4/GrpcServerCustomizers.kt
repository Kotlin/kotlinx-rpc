/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring.boot4

import kotlinx.rpc.grpc.server.GrpcServerInterceptor
import kotlinx.rpc.grpc.server.GrpcTlsClientAuth
import kotlinx.rpc.grpc.server.GrpcTlsServerCredentials
import kotlinx.rpc.grpc.server.spring7.GrpcServerConfigurationException
import kotlinx.rpc.grpc.server.spring7.GrpcServerCustomizer
import org.springframework.beans.factory.ObjectProvider
import org.springframework.boot.ssl.NoSuchSslBundleException
import org.springframework.boot.ssl.SslBundle
import org.springframework.boot.ssl.SslBundles
import java.security.KeyStore
import java.security.PrivateKey
import java.security.cert.X509Certificate
import java.util.Base64
import java.util.Collections
import javax.net.ssl.X509KeyManager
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
                    "`kotlinx.rpc.grpc.server.ssl.client-auth` needs an SSL bundle. Configure `kotlinx.rpc.grpc.server.ssl.bundle` or set client-auth to NONE."
                )
            }
            return
        }
        val bundles = sslBundles.ifAvailable
            ?: throw GrpcServerConfigurationException(
                "`kotlinx.rpc.grpc.server.ssl.bundle` names a bundle, but Spring has no bundles. Configure a bundle under `spring.ssl.bundle`."
            )
        val bundle = try {
            bundles.getBundle(bundleName)
        } catch (cause: NoSuchSslBundleException) {
            throw GrpcServerConfigurationException(
                "`kotlinx.rpc.grpc.server.ssl.bundle` names '$bundleName', but Spring has no matching bundle. Add this bundle under `spring.ssl.bundle`.",
                cause,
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
        val keyManager = managers.keyManagers.filterIsInstance<X509KeyManager>().firstOrNull()
            ?: throw GrpcServerConfigurationException(
                "`spring.ssl.bundle` has no X.509 key manager. Configure a key store with a private key and certificate."
            )
        val privateKey = keyManager.getPrivateKey(keyAlias)
            ?: keyStore.privateKey(keyAlias, key.password ?: stores.keyStorePassword)
        val certificateChain = keyManager.getCertificateChain(keyAlias)?.toList().orEmpty()
            .ifEmpty { keyStore.certificateChain(keyAlias) }
        if (certificateChain.isEmpty()) {
            throw GrpcServerConfigurationException(
                "`spring.ssl.bundle` has no certificate chain for key '$keyAlias'. Add the certificate chain to this bundle."
            )
        }
        val trustCertificates = stores.trustStore?.certificates().orEmpty()
        if (clientAuth != GrpcTlsClientAuth.NONE && trustCertificates.isEmpty()) {
            throw GrpcServerConfigurationException(
                "`spring.ssl.bundle` has no trusted client certificates. Configure a trust store or set `kotlinx.rpc.grpc.server.ssl.client-auth` to NONE."
            )
        }
        return GrpcTlsServerCredentials(certificateChain.joinToString("") { it.toPem() }, privateKey.toPem()) {
            if (clientAuth != GrpcTlsClientAuth.NONE) {
                trustManager(trustCertificates.joinToString("") { it.toPem() })
            }
            this.clientAuth(clientAuth)
        }
    } catch (cause: GrpcServerConfigurationException) {
        throw cause
    } catch (cause: Exception) {
        throw GrpcServerConfigurationException(
            "`kotlinx.rpc.grpc.server.ssl.bundle` can't load the selected bundle. Check its key, alias, and certificate chain.",
            cause,
        )
    }
}

private fun KeyStore.firstPrivateKeyAlias(password: String?): String = aliasNames().firstOrNull { alias ->
    isKeyEntry(alias) && getKey(alias, password?.toCharArray()) is PrivateKey
} ?: throw GrpcServerConfigurationException(
    "`spring.ssl.bundle` has no private key. Configure a private key in the bundle."
)

private fun KeyStore.privateKey(alias: String, password: String?): PrivateKey =
    getKey(alias, password?.toCharArray()) as? PrivateKey
        ?: throw GrpcServerConfigurationException(
            "`spring.ssl.bundle` has no private key for alias '$alias'. Check the key alias."
        )

private fun KeyStore.certificateChain(alias: String): List<X509Certificate> =
    getCertificateChain(alias)?.mapNotNull { it as? X509Certificate }
        ?: listOfNotNull(getCertificate(alias) as? X509Certificate)

private fun KeyStore.certificates(): List<X509Certificate> = aliasNames().mapNotNull { alias ->
    getCertificate(alias) as? X509Certificate
}

private fun PrivateKey.toPem(): String = encoded?.let { it.toPem("PRIVATE KEY") }
    ?: throw GrpcServerConfigurationException(
        "`spring.ssl.bundle` has a key that isn't encoded as PKCS#8. Use a private key in PKCS#8 format."
    )

private fun X509Certificate.toPem(): String = encoded.toPem("CERTIFICATE")

private fun ByteArray.toPem(label: String): String = buildString {
    append("-----BEGIN ")
    append(label)
    append("-----\n")
    append(Base64.getMimeEncoder(64, byteArrayOf('\n'.code.toByte())).encodeToString(this@toPem))
    append("\n-----END ")
    append(label)
    append("-----\n")
}

private fun KeyStore.aliasNames(): List<String> = Collections.list(aliases())