/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring.boot4

import kotlinx.coroutines.runBlocking
import kotlinx.rpc.grpc.client.GrpcClient
import kotlinx.rpc.grpc.server.spring7.GrpcServerLifecycle
import kotlinx.rpc.grpc.test.GreeterService
import kotlinx.rpc.grpc.test.HelloReply
import kotlinx.rpc.grpc.test.HelloRequest
import kotlinx.rpc.withService
import org.springframework.boot.autoconfigure.AutoConfigurations
import org.springframework.boot.autoconfigure.ssl.SslAutoConfiguration
import org.springframework.boot.test.context.runner.ApplicationContextRunner
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import java.nio.file.Files
import java.nio.file.Path
import java.security.KeyFactory
import java.security.KeyStore
import java.security.cert.CertificateFactory
import java.security.cert.X509Certificate
import java.security.spec.PKCS8EncodedKeySpec
import java.util.Base64
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue
import kotlin.time.Duration.Companion.seconds

class GrpcServerSslCustomizerTest {
    private val contextRunner: ApplicationContextRunner = ApplicationContextRunner()
        .withConfiguration(
            AutoConfigurations.of(SslAutoConfiguration::class.java, GrpcServerAutoConfiguration::class.java)
        )
        .withUserConfiguration(GrpcServerSslTestConfiguration::class.java)

    private val certificate: String by lazy { readResource("/certs/server-cert.pem") }
    private val privateKey: String by lazy { readResource("/certs/server-key.pem") }

    @Test
    fun mutualTlsRequiresAndAcceptsClientCertificate(): Unit {
        contextRunner.withPropertyValues(*pemBundleProperties(clientAuth = "REQUIRE", trustStore = true).toTypedArray())
            .run { context ->
                assertNull(context.startupFailure)
                val port = context.getBean(GrpcServerLifecycle::class.java).port

                assertTrue(call(port, withClientCertificate = false).isFailure)
                assertEquals("Hello, TLS", call(port, withClientCertificate = true).getOrThrow())
            }
    }

    @Test
    fun invalidPropertiesFailStartup(): Unit {
        listOf(
            listOf("kotlinx.rpc.grpc.server.port=0", "kotlinx.rpc.grpc.server.ssl.bundle=missing"),
            listOf("kotlinx.rpc.grpc.server.port=0", "kotlinx.rpc.grpc.server.ssl.client-auth=REQUIRE"),
            pemBundleProperties(clientAuth = "REQUIRE"),
            listOf("kotlinx.rpc.grpc.server.port=70000"),
            listOf("kotlinx.rpc.grpc.server.port=0", "kotlinx.rpc.grpc.server.shutdown-grace-period=-1s"),
        ).forEach { properties ->
            contextRunner.withPropertyValues(*properties.toTypedArray()).run { context ->
                assertNotNull(context.startupFailure)
            }
        }
    }

    @Test
    fun servesTlsWithPkcs12AndJksBundles(): Unit {
        val stores = listOf(
            Triple("PKCS12", "secret", "secret"),
            Triple("JKS", "storepass", "keypass"),
        )
        stores.forEach { (type, storePassword, keyPassword) ->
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
                contextRunner.withPropertyValues(*properties.toTypedArray()).run { context ->
                    assertNull(context.startupFailure)
                    assertEquals(
                        "Hello, TLS",
                        call(context.getBean(GrpcServerLifecycle::class.java).port, withClientCertificate = false)
                            .getOrThrow(),
                    )
                }
            } finally {
                Files.deleteIfExists(store)
            }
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

    private fun call(port: Int, withClientCertificate: Boolean): Result<String> = runBlocking {
        val client = GrpcClient("localhost", port) {
            credentials = tls {
                trustManager(certificate)
                if (withClientCertificate) {
                    keyManager(certificate, privateKey)
                }
            }
        }
        try {
            runCatching {
                client.withService<GreeterService>().sayHello(HelloRequest { name = "TLS" }).message
            }
        } finally {
            client.shutdownNow()
            client.awaitTermination(15.seconds)
        }
    }
}

@Configuration(proxyBeanMethods = false)
class GrpcServerSslTestConfiguration {
    @Bean
    fun greeter(): GreeterService = object : GreeterService {
        override suspend fun sayHello(message: HelloRequest): HelloReply =
            HelloReply { this.message = "Hello, ${message.name}" }
    }
}