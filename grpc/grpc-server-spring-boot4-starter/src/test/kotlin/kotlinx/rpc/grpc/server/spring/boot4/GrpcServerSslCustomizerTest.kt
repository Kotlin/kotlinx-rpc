/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring.boot4

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.rpc.grpc.client.GrpcClient
import kotlinx.rpc.grpc.server.spring7.GrpcServerConfigurationException
import kotlinx.rpc.grpc.server.spring7.GrpcServerLifecycle
import kotlinx.rpc.grpc.test.GreeterService
import kotlinx.rpc.grpc.test.HelloReply
import kotlinx.rpc.grpc.test.HelloRequest
import kotlinx.rpc.withService
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.getBean
import org.springframework.boot.WebApplicationType
import org.springframework.boot.autoconfigure.ImportAutoConfiguration
import org.springframework.boot.autoconfigure.ssl.SslAutoConfiguration
import org.springframework.boot.builder.SpringApplicationBuilder
import org.springframework.context.ConfigurableApplicationContext
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import java.nio.file.Files
import java.nio.file.Path
import java.security.KeyFactory
import java.security.KeyStore
import java.security.cert.CertificateFactory
import java.security.cert.X509Certificate
import java.security.spec.PKCS8EncodedKeySpec
import java.util.*
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNotNull
import kotlin.test.assertTrue
import kotlin.time.Duration.Companion.seconds

class GrpcServerSslCustomizerTest {
    private val certificate: String by lazy { readResource("/certs/server-cert.pem") }
    private val privateKey: String by lazy { readResource("/certs/server-key.pem") }

    @Test
    suspend fun mutualTlsRequiresAndAcceptsClientCertificate() {
        startContext(pemBundleProperties(clientAuth = "REQUIRE", trustStore = true)).use { context ->
            val port = context.getBean<GrpcServerLifecycle>().port

            assertTrue(call(port, withClientCertificate = false).isFailure)
            assertEquals("Hello, TLS", call(port, withClientCertificate = true).getOrThrow())
        }
    }

    @Test
    fun invalidPropertiesFailStartup() {
        listOf(
            listOf("kotlinx.rpc.grpc.server.port=0", "kotlinx.rpc.grpc.server.ssl.bundle=missing"),
            listOf("kotlinx.rpc.grpc.server.port=0", "kotlinx.rpc.grpc.server.ssl.client-auth=REQUIRE"),
            pemBundleProperties(clientAuth = "REQUIRE"),
            listOf("kotlinx.rpc.grpc.server.port=70000"),
            listOf("kotlinx.rpc.grpc.server.port=0", "kotlinx.rpc.grpc.server.shutdown-grace-period=-1s"),
        ).forEach { properties ->
            assertFailsWith<Exception> { startContext(properties) }
        }
    }

    @Test
    fun bundleWithCiphersOrEnabledProtocolsFailsStartup() {
        listOf(
            "spring.ssl.bundle.pem.grpc-server.options.ciphers=TLS_AES_256_GCM_SHA384",
            "spring.ssl.bundle.pem.grpc-server.options.enabled-protocols=TLSv1.3",
        ).forEach { option ->
            val exception = assertFailsWith<Exception> {
                startContext(pemBundleProperties() + option).close()
            }
            assertTrue(exception.causes().any { it is GrpcServerConfigurationException }, option)
        }
    }

    @Test
    fun bundleWithNonDefaultProtocolFailsStartup() {
        listOf("TLSv1.33", "TLSv1.3").forEach { protocol ->
            val exception = assertFailsWith<Exception> {
                startContext(pemBundleProperties() + "spring.ssl.bundle.pem.grpc-server.protocol=$protocol").close()
            }
            assertTrue(exception.causes().any { it is GrpcServerConfigurationException }, protocol)
        }
    }

    @Test
    suspend fun servesTlsWithPkcs12AndJksBundles() {
        val stores = listOf(
            Triple("PKCS12", "secret", "secret"),
            Triple("JKS", "storepass", "keypass"),
        )
        for ((type, storePassword, keyPassword) in stores) {
            val store = createKeyStore(type, storePassword, keyPassword)
            try {
                val properties = listOf(
                    "kotlinx.rpc.grpc.server.port=0",
                    "kotlinx.rpc.grpc.server.ssl.bundle=grpc-server",
                    "spring.ssl.bundle.jks.grpc-server.keystore.location=${store.toUri()}",
                    "spring.ssl.bundle.jks.grpc-server.keystore.password=$storePassword",
                    "spring.ssl.bundle.jks.grpc-server.keystore.type=$type",
                    "spring.ssl.bundle.jks.grpc-server.key.password=$keyPassword",
                )
                startContext(properties).use { context ->
                    assertEquals(
                        "Hello, TLS",
                        call(context.getBean<GrpcServerLifecycle>().port, withClientCertificate = false)
                            .getOrThrow(),
                    )
                }
            } finally {
                withContext(Dispatchers.IO) {
                    Files.deleteIfExists(store)
                }
            }
        }
    }

    @Test
    suspend fun servesTlsWithExplicitDefaultProtocol() {
        val properties = pemBundleProperties() + "spring.ssl.bundle.pem.grpc-server.protocol=TLS"
        startContext(properties).use { context ->
            assertEquals(
                "Hello, TLS",
                call(context.getBean<GrpcServerLifecycle>().port, withClientCertificate = false).getOrThrow(),
            )
        }
    }

    private fun pemBundleProperties(clientAuth: String? = null, trustStore: Boolean = false): List<String> = buildList {
        add("kotlinx.rpc.grpc.server.port=0")
        add("kotlinx.rpc.grpc.server.ssl.bundle=grpc-server")
        clientAuth?.let { add("kotlinx.rpc.grpc.server.ssl.client-auth=$it") }
        add("spring.ssl.bundle.pem.grpc-server.keystore.certificate=classpath:certs/server-cert.pem")
        add("spring.ssl.bundle.pem.grpc-server.keystore.private-key=classpath:certs/server-key.pem")
        if (trustStore) {
            add("spring.ssl.bundle.pem.grpc-server.truststore.certificate=classpath:certs/server-cert.pem")
        }
    }

    private fun startContext(properties: List<String> = emptyList()): ConfigurableApplicationContext =
        SpringApplicationBuilder(GrpcServerSslTestConfiguration::class.java)
            .web(WebApplicationType.NONE)
            .properties(*properties.toTypedArray())
            .run()

    private fun createKeyStore(type: String, storePassword: String, keyPassword: String): Path {
        val store = KeyStore.getInstance(type)
        store.load(null, null)
        store.setKeyEntry(
            "server",
            readPrivateKey(),
            keyPassword.toCharArray(),
            arrayOf(readCertificate()),
        )
        val path = Files.createTempFile("grpc-server-", ".$type")
        Files.newOutputStream(path).use { store.store(it, storePassword.toCharArray()) }
        return path
    }

    private fun readCertificate(): X509Certificate = CertificateFactory.getInstance("X.509")
        .generateCertificate(certificate.byteInputStream()) as X509Certificate

    private fun readPrivateKey() = KeyFactory.getInstance("RSA").generatePrivate(
        PKCS8EncodedKeySpec(
            Base64.getMimeDecoder().decode(
                privateKey.replace("-----BEGIN PRIVATE KEY-----", "")
                    .replace("-----END PRIVATE KEY-----", "")
                    .trim()
            )
        )
    )

    private fun readResource(path: String): String =
        assertNotNull(javaClass.getResourceAsStream(path)).bufferedReader().use { it.readText() }

    private suspend fun call(port: Int, withClientCertificate: Boolean): Result<String> {
        val client = GrpcClient("localhost", port) {
            credentials = tls {
                trustManager(certificate)
                if (withClientCertificate) {
                    keyManager(certificate, privateKey)
                }
            }
        }
        return try {
            runCatching {
                client.withService<GreeterService>().sayHello(HelloRequest { name = "TLS" }).message
            }
        } finally {
            client.shutdownNow()
            client.awaitTermination(15.seconds)
        }
    }
}

private fun Throwable.causes(): Sequence<Throwable> = generateSequence(this) { it.cause }

@Configuration(proxyBeanMethods = false)
@ImportAutoConfiguration(SslAutoConfiguration::class, GrpcServerAutoConfiguration::class)
class GrpcServerSslTestConfiguration {
    @Bean
    fun greeter(): GreeterService = object : GreeterService {
        override suspend fun sayHello(message: HelloRequest): HelloReply =
            HelloReply { this.message = "Hello, ${message.name}" }
    }
}