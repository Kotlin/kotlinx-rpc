/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring.boot4

import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyWithoutEqualsHashCodeOrToString
import kotlinx.rpc.grpc.server.GrpcTlsClientAuth
import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.boot.context.properties.NestedConfigurationProperty
import java.time.Duration

/** Server settings for `kotlinx.rpc.grpc.server`. */
@ConfigurationProperties("kotlinx.rpc.grpc.server")
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.API_DESIGN)
public class GrpcServerProperties {
    /** Enables the gRPC server auto-configuration. The default is `true`. */
    public var enabled: Boolean = true

    /** The listening port. The default is `50051`. Set it to `0` to select an available port. */
    public var port: Int = 50051

    /** The time that the server waits for active calls to finish during shutdown. The default is `30s`. */
    public var shutdownGracePeriod: Duration = Duration.ofSeconds(30)

    /** The maximum inbound message size, in bytes. The default is `4194304` bytes. */
    public var maxInboundMessageSize: Int = 4 * 1024 * 1024

    /** The maximum inbound metadata size, in bytes. The default is `8192` bytes. */
    public var maxInboundMetadataSize: Int = 8 * 1024

    /**
     * The maximum idle time for a connection. The default is null.
     * The gRPC server uses its default when this value is null.
     */
    public var maxConnectionIdle: Duration? = null

    /**
     * The maximum age of a connection. The default is null.
     * The gRPC server uses its default when this value is null.
     */
    public var maxConnectionAge: Duration? = null

    /**
     * The grace time after a connection reaches its maximum age. The default is null.
     * The gRPC server uses its default when this value is null.
     */
    public var maxConnectionAgeGrace: Duration? = null

    /** The server keepalive settings. */
    @NestedConfigurationProperty
    public var keepAlive: KeepAlive = KeepAlive()

    /** The server TLS settings. */
    @NestedConfigurationProperty
    public var ssl: Ssl = Ssl()

    /** Settings for the interval between keepalive messages and the response timeout. */
    @IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.API_DESIGN)
    public class KeepAlive {
        /** The time between server keepalive pings. The default is null, so the server uses its gRPC default. */
        public var time: Duration? = null

        /**
         * The time that the server waits for activity after a keepalive ping.
         * The default is null, so the server uses its gRPC default.
         */
        public var timeout: Duration? = null
    }

    /** Certificate bundle and client authentication settings. */
    @IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.API_DESIGN)
    public class Ssl {
        /**
         * The name of a Spring Boot SSL bundle. The default is null, so the server uses plaintext.
         * The server rejects a bundle that sets `options.ciphers`, `options.enabled-protocols`, or a non-default
         * `protocol`.
         */
        public var bundle: String? = null

        /** The client certificate policy for TLS connections. The default is `NONE`. */
        public var clientAuth: GrpcTlsClientAuth = GrpcTlsClientAuth.NONE
    }
}
