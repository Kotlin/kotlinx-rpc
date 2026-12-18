/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server

import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyWithoutEqualsHashCodeOrToString
import kotlinx.rpc.grpc.annotations.GrpcDsl
import kotlinx.rpc.grpc.internal.validateConnectionDuration
import kotlinx.rpc.grpc.marshaller.GrpcEmptyMarshallerResolver
import kotlinx.rpc.grpc.marshaller.GrpcMarshallerResolver
import kotlinx.rpc.grpc.server.internal.validateShutdownGracePeriod
import kotlinx.rpc.internal.utils.InternalForSubclassingRpcApi
import kotlin.time.Duration
import kotlin.time.Duration.Companion.hours
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

/**
 * Settings that apply to all server definitions. The [GrpcServerConfiguration] used by [GrpcServerBuilder] also
 * includes the port and credentials.
 *
 * The defaults documented here apply to [GrpcServerConfiguration].
 *
 * With a grpc-java `ServerBuilder`, the server uses the builder's values for settings omitted from the configuration
 * block. This also applies to settings that a builder from a custom `io.grpc.ServerProvider` doesn't support.
 *
 * @see GrpcServerConfiguration
 */
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.TODO, description = "review before 1.0")
@SubclassOptInRequired(InternalForSubclassingRpcApi::class)
public open class GrpcServerBaseConfiguration internal constructor() {
    internal val interceptors: MutableList<GrpcServerInterceptor> = mutableListOf()
    internal var keepAlive: KeepAlive? = null
    internal var isMaxInboundMessageSizeExplicitlySet = false
    internal var isMaxInboundMetadataSizeExplicitlySet = false
    internal var isMaxConnectionIdleExplicitlySet = false
    internal var isMaxConnectionAgeExplicitlySet = false
    internal var isMaxConnectionAgeGraceExplicitlySet = false

    /**
     * The time that the server waits for active calls to finish after a shutdown starts.
     *
     * The default is 30 seconds. The value must be zero or positive.
     * [Duration.INFINITE] lets active calls finish without a deadline.
     */
    public var defaultGracePeriod: Duration = 30.seconds
        set(value) {
            value.validateShutdownGracePeriod("defaultGracePeriod")
            field = value
        }

    /**
     * Sets a custom [GrpcMarshallerResolver] to be used by the gRPC server for resolving the appropriate
     * marshaller for message serialization and deserialization.
     *
     * When not explicitly set, a default [GrpcEmptyMarshallerResolver] is used, which may not perform
     * any specific resolution.
     * Provide a custom [GrpcMarshallerResolver] to resolve marshallers based on the message's `KType`.
     */
    public var messageMarshallerResolver: GrpcMarshallerResolver = GrpcEmptyMarshallerResolver

    /**
     * The configuration that the server passes to the message marshallers.
     *
     * It is specific to the marshaller used for a message. If the marshaller doesn't recognize the configuration
     * type, it will be ignored.
     *
     * For example, protobuf messages use the `kotlinx.protobuf.ProtoConfig` class:
     * ```
     * marshallerConfig = ProtoConfig {
     *     discardUnknownFields = true
     *     extensions {
     *         +MyMessage.myExtension
     *     }
     * }
     * ```
     */
    public var marshallerConfig: Any? = null

    /**
     * The maximum size, in bytes, of an inbound message.
     *
     * The default limit is 4 MiB (4,194,304 bytes).
     * Values can't be negative. A larger message fails the call with `RESOURCE_EXHAUSTED`.
     */
    public var maxInboundMessageSize: Int = 4 * 1024 * 1024
        set(value) {
            require(value >= 0) { "maxInboundMessageSize must be >= 0" }
            isMaxInboundMessageSizeExplicitlySet = true
            field = value
        }

    /**
     * Restores the default value of [maxInboundMessageSize].
     */
    public fun clearMaxInboundMessageSize() {
        maxInboundMessageSize = 4 * 1024 * 1024
        isMaxInboundMessageSizeExplicitlySet = false
    }

    /**
     * The maximum size, in bytes, of inbound metadata.
     *
     * The default limit is 8 KiB (8,192 bytes).
     * Values must be positive.
     */
    public var maxInboundMetadataSize: Int = 8 * 1024
        set(value) {
            require(value > 0) { "maxInboundMetadataSize must be > 0" }
            isMaxInboundMetadataSizeExplicitlySet = true
            field = value
        }

    /**
     * Restores the default value of [maxInboundMetadataSize].
     */
    public fun clearMaxInboundMetadataSize() {
        maxInboundMetadataSize = 8 * 1024
        isMaxInboundMetadataSizeExplicitlySet = false
    }

    /**
     * *Sets the maximum connection idle time.
     * When a connection exceeds this idle time, the server begins to close it gracefully.*
     *
     * The default is [Duration.INFINITE] (no limit).
     * Finite values must be at least one second and less than `Int.MAX_VALUE` milliseconds.
     *
     * On the JVM, the server provider must support this option, otherwise it will fail at runtime.
     * Netty supports this option.
     */
    public var maxConnectionIdle: Duration = Duration.INFINITE
        set(value) {
            value.validateConnectionDuration("maxConnectionIdle", 1.seconds)
            isMaxConnectionIdleExplicitlySet = true
            field = value
        }

    /**
     * Restores the default value of [maxConnectionIdle].
     */
    public fun clearMaxConnectionIdle() {
        maxConnectionIdle = Duration.INFINITE
        isMaxConnectionIdleExplicitlySet = false
    }

    /**
     * Sets the maximum connection age. When a connection reaches this age, the server begins to close it gracefully.
     *
     * The default is [Duration.INFINITE] (no limit).
     * Finite values must be at least one second and less than `Int.MAX_VALUE` milliseconds.
     *
     * On the JVM, the server provider must support this option, otherwise it will fail at runtime.
     * Netty supports this option.
     */
    public var maxConnectionAge: Duration = Duration.INFINITE
        set(value) {
            value.validateConnectionDuration("maxConnectionAge", 1.seconds)
            isMaxConnectionAgeExplicitlySet = true
            field = value
        }

    /**
     * Restores the default value of [maxConnectionAge].
     */
    public fun clearMaxConnectionAge() {
        maxConnectionAge = Duration.INFINITE
        isMaxConnectionAgeExplicitlySet = false
    }

    /**
     * Sets the grace time for the graceful connection termination.
     * Once the [maxConnectionAge] is reached, RPCs have the grace time to complete.
     * RPCs that do not complete in time will be cancelled, allowing the connection to terminate.
     *
     * The default is [Duration.INFINITE] (no deadline).
     * Finite values can't be negative and must be less than `Int.MAX_VALUE` milliseconds.
     *
     * On the JVM, the server provider must support this option, otherwise it will fail at runtime.
     * Netty supports this option.
     */
    public var maxConnectionAgeGrace: Duration = Duration.INFINITE
        set(value) {
            value.validateConnectionDuration("maxConnectionAgeGrace", Duration.ZERO)
            isMaxConnectionAgeGraceExplicitlySet = true
            field = value
        }

    /**
     * Restores the default value of [maxConnectionAgeGrace].
     */
    public fun clearMaxConnectionAgeGrace() {
        maxConnectionAgeGrace = Duration.INFINITE
        isMaxConnectionAgeGraceExplicitlySet = false
    }

    /**
     * When a call targets a service that the server hasn't registered, the server uses this [GrpcHandlerRegistry]
     * to look up the implementation. Without a fallback registry, the server returns `UNIMPLEMENTED` for unknown
     * services.
     */
    public var fallbackHandlerRegistry: GrpcHandlerRegistry? = null

    /**
     * Registers one or more server-side interceptors for the gRPC server.
     *
     * Interceptors allow observing and modifying incoming gRPC calls before they reach the service
     * implementation logic.
     * They are commonly used to implement cross-cutting concerns like
     * authentication, logging, metrics, or custom request/response transformations.
     *
     * @param interceptors One or more instances of [GrpcServerInterceptor] to be applied to incoming calls.
     * @see GrpcServerInterceptor
     */
    public fun intercept(vararg interceptors: GrpcServerInterceptor) {
        this.interceptors.addAll(interceptors)
    }

    /**
     * Configures server-side keepalive pings.
     *
     * The server sends keepalive pings on all connections, including connections without active calls.
     * The default interval is two hours, and the default timeout is 20 seconds.
     * Finite intervals must be at least 10 seconds, and finite timeouts must be at least 10 milliseconds.
     * Finite values must be less than `Int.MAX_VALUE` milliseconds. Both accept [Duration.INFINITE].
     *
     * Independent of this function, the server limits how often a client can send keepalive pings:
     *
     * - On a connection with active calls: one ping every 5 minutes.
     * - On a connection without active calls: one ping every 2 hours on the JVM,
     *   and one every 5 minutes on Kotlin/Native.
     *
     * The limits restart each time the server sends response headers or data.
     * A client that repeatedly pings more often loses its connection.
     * The server sends `GOAWAY` with the debug data `too_many_pings`.
     *
     * On the JVM, with a grpc-java `io.grpc.ServerBuilder`, this function replaces the keepalive time and
     * the keepalive timeout of the builder. A value that [configure] doesn't set has the default of [KeepAlive].
     *
     * On the JVM, the server provider must support this option, otherwise it will fail at runtime.
     * Netty supports this option.
     */
    public fun keepAlive(configure: KeepAlive.() -> Unit) {
        keepAlive = KeepAlive().apply(configure)
    }

    /**
     * Server-side keepalive settings.
     *
     * @property time The time without read activity after which the server sends a keepalive ping.
     * Defaults to two hours. [Duration.INFINITE] disables the pings.
     * Finite values must be at least 10 seconds.
     * @property timeout The time that the server waits for read activity after a keepalive ping.
     * Defaults to 20 seconds. With [Duration.INFINITE], the server waits without limit.
     * Finite values must be at least 10 milliseconds.
     */
    @IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.TODO, description = "review before 1.0")
    public class KeepAlive internal constructor() {
        public var time: Duration = 2.hours
            set(value) {
                value.validateConnectionDuration("keepalive time", 10.seconds)
                field = value
            }
        public var timeout: Duration = 20.seconds
            set(value) {
                value.validateConnectionDuration("keepalive timeout", 10.milliseconds)
                field = value
            }
    }
}

/**
 * The port, credentials, and other settings for a server that listens on a TCP port.
 */
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.TODO, description = "review before 1.0")
@GrpcDsl
public class GrpcServerConfiguration internal constructor() : GrpcServerBaseConfiguration() {

    /**
     * The port the server listens on.
     *
     * If the port is null, the server will listen on any available port.
     * Defaults to 50051.
     */
    public var port: Int? = 50051

    /**
     * The transport credentials of the server:
     *
     * - [GrpcDefaultServerCredentials], the default: the default security of the transport.
     *   The default of the Netty transport is [plaintext].
     * - [plaintext]: no encryption.
     * - [tls]: TLS credentials.
     */
    public var credentials: GrpcServerCredentials = GrpcDefaultServerCredentials

    /**
     * Returns transport credentials without encryption, for [credentials].
     * Use them only where security isn't a concern, such as local development and tests.
     */
    public fun plaintext(): GrpcServerCredentials = createInsecureServerCredentials()

    /**
     * Configures and creates TLS (Transport Layer Security) credentials for the gRPC server.
     *
     * This method allows specifying the server's certificate chain, private key, and additional
     * configurations needed for setting up a secure communication channel over TLS.
     *
     * @param certificateChain A string representing the PEM-encoded certificate chain for the server.
     * @param privateKey A string representing the PKCS#8 formatted private key corresponding to the certificate.
     * @param configure A lambda to further customize the [GrpcTlsServerCredentialsBuilder], enabling configurations
     *                  like setting trusted root certificates or enabling client authentication.
     * @return An instance of [GrpcServerCredentials] representing the configured TLS credentials that must be passed
     * to [credentials].
     *
     * @see credentials
     */
    public fun tls(
        certificateChain: String,
        privateKey: String,
        configure: GrpcTlsServerCredentialsBuilder.() -> Unit,
    ): GrpcServerCredentials = GrpcTlsServerCredentials(certificateChain, privateKey, configure)
}
