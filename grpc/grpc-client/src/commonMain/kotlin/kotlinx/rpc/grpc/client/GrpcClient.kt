/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */


package kotlinx.rpc.grpc.client

import kotlinx.coroutines.flow.Flow
import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyWithoutEqualsHashCodeOrToString
import kotlinx.rpc.RpcCall
import kotlinx.rpc.RpcClient
import kotlinx.rpc.RpcServiceStubFactory
import kotlinx.rpc.RpcFlowResponseCaller
import kotlinx.rpc.RpcUnaryResponseCaller
import kotlinx.rpc.grpc.GrpcMetadata
import kotlinx.rpc.grpc.GrpcProtocol
import kotlinx.rpc.grpc.GrpcService
import kotlinx.rpc.grpc.client.internal.GrpcClientBackend
import kotlinx.rpc.grpc.client.internal.ManagedChannel
import kotlinx.rpc.grpc.client.internal.ManagedChannelBuilder
import kotlinx.rpc.grpc.client.internal.bidirectionalStreamingRpc
import kotlinx.rpc.grpc.client.internal.buildChannel
import kotlinx.rpc.grpc.client.internal.clientStreamingRpc
import kotlinx.rpc.grpc.client.internal.serverStreamingRpc
import kotlinx.rpc.grpc.client.internal.unaryRpc
import kotlinx.rpc.grpc.marshaller.GrpcMarshallerConfig
import kotlinx.rpc.grpc.marshaller.GrpcEmptyMarshallerResolver
import kotlinx.rpc.grpc.marshaller.GrpcMarshallerResolver
import kotlinx.rpc.grpc.marshaller.ThrowingGrpcMarshallerResolver
import kotlinx.rpc.grpc.marshaller.plus
import kotlinx.rpc.grpc.descriptor.GrpcServiceDelegate
import kotlinx.rpc.grpc.descriptor.GrpcServiceDescriptor
import kotlinx.rpc.grpc.descriptor.GrpcMethodDescriptor
import kotlinx.rpc.grpc.descriptor.GrpcMethodType
import kotlinx.rpc.grpc.descriptor.methodType
import kotlinx.rpc.grpc.internal.validateConnectionDuration
import kotlinx.rpc.internal.utils.map.RpcInternalConcurrentHashMap
import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.minutes
import kotlin.time.Duration.Companion.seconds

private typealias RequestClient = Any

/**
 * GrpcClient manages gRPC communication by providing implementation for making asynchronous RPC calls.
 */
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.TODO, description = "review before 1.0")
public abstract class GrpcClient internal constructor(
    internal val channel: ManagedChannel,
    messageMarshallerResolver: GrpcMarshallerResolver = GrpcEmptyMarshallerResolver,
    internal val interceptors: List<GrpcClientInterceptor>,
    // the default call credentials that are automatically attached to all calls made with this client
    internal val callCredentials: GrpcCallCredentials,
    internal val marshallerConfig: GrpcMarshallerConfig?,
) : RpcClient<GrpcProtocol>() {
    internal val delegates = RpcInternalConcurrentHashMap<String, GrpcServiceDelegate>()
    internal val messageMarshallerResolver = messageMarshallerResolver + ThrowingGrpcMarshallerResolver

    internal val backend: GrpcClientBackend = GrpcClientBackend(channel, callCredentials)

    public fun shutdown() {
        delegates.clear()
        channel.shutdown()
    }

    public fun shutdownNow() {
        delegates.clear()
        channel.shutdownNow()
    }

    public suspend fun awaitTermination(duration: Duration = Duration.INFINITE) {
        channel.awaitTermination(duration)
    }
}

internal class GrpcClientImpl internal constructor(
    channel: ManagedChannel,
    messageMarshallerResolver: GrpcMarshallerResolver,
    interceptors: List<GrpcClientInterceptor>,
    callCredentials: GrpcCallCredentials,
    marshallerConfig: GrpcMarshallerConfig?,
) : GrpcClient(
    channel = channel,
    messageMarshallerResolver = messageMarshallerResolver,
    interceptors = interceptors,
    callCredentials = callCredentials,
    marshallerConfig = marshallerConfig,
), RpcFlowResponseCaller<GrpcProtocol>, RpcUnaryResponseCaller<GrpcProtocol> {

    override suspend fun <Service : GrpcService<Service>, T> callWithUnaryResponse(
        call: RpcCall<GrpcProtocol, Service>,
    ): T = withGrpcCall(call) { methodDescriptor, request ->
        val callOptions = GrpcCallOptions()
        val trailers = GrpcMetadata()

        return when (methodDescriptor.methodType) {
            GrpcMethodType.UNARY -> unaryRpc(
                descriptor = methodDescriptor,
                request = request,
                callOptions = callOptions,
                headers = trailers,
            )

            GrpcMethodType.CLIENT_STREAMING -> @Suppress("UNCHECKED_CAST") clientStreamingRpc(
                descriptor = methodDescriptor,
                requests = request as Flow<RequestClient>,
                callOptions = callOptions,
                headers = trailers,
            )

            else -> error("Wrong method type ${methodDescriptor.methodType}")
        }
    }

    override fun <Service : GrpcService<Service>, T> callWithFlowResponse(
        call: RpcCall<GrpcProtocol, Service>,
    ): Flow<T> = withGrpcCall(call) { methodDescriptor, request ->
        val callOptions = GrpcCallOptions()
        val headers = GrpcMetadata()

        when (methodDescriptor.methodType) {
            GrpcMethodType.SERVER_STREAMING -> serverStreamingRpc(
                descriptor = methodDescriptor,
                request = request,
                callOptions = callOptions,
                headers = headers,
            )

            GrpcMethodType.BIDI_STREAMING -> @Suppress("UNCHECKED_CAST") bidirectionalStreamingRpc(
                descriptor = methodDescriptor,
                requests = request as Flow<RequestClient>,
                callOptions = callOptions,
                headers = headers,
            )

            else -> error("Wrong method type ${methodDescriptor.methodType}")
        }
    }

    override fun <T : GrpcService<T>> createStub(
        factory: RpcServiceStubFactory<GrpcProtocol, T>,
        serviceId: Long,
    ): T = when (factory) {
        is RpcServiceStubFactory.UnaryResponse -> factory.create(serviceId, this)
        is RpcServiceStubFactory.FlowResponse -> factory.create(serviceId, this)
        is RpcServiceStubFactory.EitherResponse -> factory.create(serviceId, this)
    }

    private inline fun <T, R> withGrpcCall(call: RpcCall<*, *>, body: (GrpcMethodDescriptor<RequestClient, T>, Any) -> R): R {
        require(call.arguments.size <= 1) {
            "Call parameter size must be 0 or 1, but ${call.arguments.size}"
        }

        val delegate = delegates.computeIfAbsent(call.descriptor.fqName) {
            val grpc = call.descriptor as? GrpcServiceDescriptor<*>
                ?: error("Expected a gRPC service")

            grpc.delegate(messageMarshallerResolver, marshallerConfig)
        }

        @Suppress("UNCHECKED_CAST")
        val methodDescriptor = delegate.getMethodDescriptor(call.callableName)
            as? GrpcMethodDescriptor<RequestClient, T>
            ?: error("Expected a gRPC method descriptor")

        val request = call.arguments.getOrNull(0) ?: Unit

        return body(methodDescriptor, request)
    }
}

/**
 * Creates and configures a gRPC client instance.
 *
 * This function initializes a new gRPC client with the specified target server
 * and allows optional customization of the client's configuration through a configuration block.
 *
 * @param hostname The gRPC server hostname to connect to.
 * @param port The gRPC server port to connect to.
 * @param configure An optional configuration block to customize the [GrpcClientConfiguration].
 * This can include setting up interceptors, specifying credentials, customizing message marshaller
 * resolution, and overriding default authority.
 *
 * @return A new instance of [GrpcClient] configured with the specified target and options.
 *
 * @see GrpcClientConfiguration
 */
public fun GrpcClient(
    hostname: String,
    port: Int,
    configure: GrpcClientConfiguration.() -> Unit = {},
): GrpcClient {
    val config = GrpcClientConfiguration().apply(configure)
    return GrpcClient(ManagedChannelBuilder(hostname, port, config.credentials.transportCredentials), config)
}

private fun GrpcClient(
    builder: ManagedChannelBuilder<*>,
    config: GrpcClientConfiguration,
): GrpcClient {
    val channel = builder.buildChannel(config)
    return GrpcClientImpl(
        channel = channel,
        messageMarshallerResolver = config.messageMarshallerResolver,
        interceptors = config.interceptors,
        callCredentials = config.credentials.callCredentials,
        marshallerConfig = config.marshallerConfig,
    )
}

/**
 * The settings that every `GrpcClient` factory accepts.
 *
 * The documented defaults are for the factory that takes a hostname and a port.
 *
 * On the JVM, with the factory that takes a grpc-java `ManagedChannelBuilder`,
 * a setting that the configuration block doesn't set has the value of this `ManagedChannelBuilder`.
 *
 * @see GrpcClientConfiguration
 */
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.TODO, description = "review before 1.0")
public open class GrpcClientBaseConfiguration internal constructor() {
    internal val interceptors: MutableList<GrpcClientInterceptor> = mutableListOf()
    internal var keepAlive: KeepAlive? = null
    internal var isMaxInboundMessageSizeExplicitlySet = false
    internal var isMaxInboundMetadataSizeExplicitlySet = false
    internal var isIdleTimeoutExplicitlySet = false

    /**
     * Configurable resolver used to determine the appropriate marshaller for a given Kotlin type
     * during message serialization and deserialization in gRPC calls.
     *
     * Custom implementations of [GrpcMarshallerResolver] can be provided to handle specific serialization
     * for arbitrary types.
     * For custom types prefer using the [kotlinx.rpc.grpc.marshaller.WithGrpcMarshaller] annotation.
     *
     * @see GrpcMarshallerResolver
     * @see kotlinx.rpc.grpc.marshaller.WithGrpcMarshaller
     */
    public var messageMarshallerResolver: GrpcMarshallerResolver = GrpcEmptyMarshallerResolver

    public var marshallerConfig: GrpcMarshallerConfig? = null

    /**
     * Overrides the authority used with TLS and HTTP virtual hosting.
     * It does not change what the host is actually connected to.
     * Is commonly in the form `host:port`.
     */
    public var overrideAuthority: String? = null

    /**
     * A custom application `User-Agent` for this channel.
     *
     * The value is used as a **prefix**: the runtime appends its own token after a single space, so the
     * `User-Agent` on the wire is `"<userAgent> <runtime-token>"` (e.g. `grpc-java-okhttp/<version>` on
     * JVM, the `kotlinx-rpc-swift/<version>` token on Apple platforms, and the `grpc-c/<version>` C-core
     * token on other native targets). A full override is not supported by the
     * underlying gRPC implementations.
     *
     * Set this here rather than via request [kotlinx.rpc.grpc.GrpcMetadata]: `user-agent` is a reserved
     * header and any value added to the metadata is overwritten by the gRPC runtime.
     *
     * If `null` (the default), only the runtime's own token is sent.
     *
     * ```
     * GrpcClient("example.com", 443) {
     *     userAgent = "MyApp/1.2.3"
     * }
     * ```
     */
    public var userAgent: String? = null

    /**
     * The maximum size, in bytes, of an inbound message.
     *
     * The default limit is 4 MiB (4,194,304 bytes).
     * Values can't be negative. A larger message fails the call with `RESOURCE_EXHAUSTED`.
     *
     * On Apple platforms, the factory throws [kotlinx.rpc.grpc.GrpcUnsupportedSettingException] when
     * the configuration block sets this property, because of a
     * [bug in the grpc-swift transport](https://github.com/grpc/grpc-swift-nio-transport/issues/207).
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
     * The time with no active RPCs after which the client enters idle mode and closes its connections.
     * A new RPC takes the client out of idle mode.
     *
     * The default timeout is 30 minutes.
     * [Duration.INFINITE] disables automatic idle mode.
     * Finite values must be at least one second and less than `Int.MAX_VALUE` milliseconds.
     */
    public var idleTimeout: Duration = 30.minutes
        set(value) {
            value.validateConnectionDuration("idleTimeout", 1.seconds)
            isIdleTimeoutExplicitlySet = true
            field = value
        }

    /**
     * Restores the default value of [idleTimeout].
     */
    public fun clearIdleTimeout() {
        idleTimeout = 30.minutes
        isIdleTimeoutExplicitlySet = false
    }

    /**
     * Adds one or more client-side interceptors to the current gRPC client configuration.
     * Interceptors enable extended customization of gRPC calls
     * by observing or altering the behaviors of requests and responses.
     *
     * The order of interceptors added via this method is significant.
     * Interceptors are executed in the order they are added,
     * while one interceptor has to invoke the next interceptor to proceed with the call.
     *
     * @param interceptors Interceptors to be added to the current configuration.
     * Each provided instance of [GrpcClientInterceptor] may perform operations such as modifying headers,
     * observing call metadata, logging, or transforming data flows.
     *
     * @see GrpcClientInterceptor
     * @see GrpcClientCallScope
     */
    public fun intercept(vararg interceptors: GrpcClientInterceptor) {
        this.interceptors.addAll(interceptors)
    }

    /**
     * Configures keep-alive settings for the gRPC client.
     *
     * Keep-alive allows you to fine-tune the behavior of the client to ensure the connection
     * between the client and server remains active according to specific parameters.
     *
     * By default, keep-alive is disabled.
     *
     * ```
     * GrpcClient("localhost", 50051) {
     *     keepAlive {
     *          time = 10.seconds
     *          timeout = 20.seconds
     *          withoutCalls = false
     *     }
     * }
     * ```
     *
     * On the JVM, with a grpc-java `io.grpc.ManagedChannelBuilder`, this function replaces all three
     * keep-alive values of the builder. A value that [configure] doesn't set has the default of [KeepAlive].
     *
     * @param configure A lambda to apply custom configurations to the [KeepAlive] instance.
     * The [KeepAlive] settings include:
     * - `time`: The maximum amount of time that the channel can be idle before a keep-alive
     *   ping is sent.
     * - `timeout`: The time allowed for a keep-alive ping to complete.
     * - `withoutCalls`: Whether to send keep-alive pings even when there are no outstanding
     *   RPCs on the connection.
     *
     * Finite keep-alive intervals must be at least 10 seconds, and finite response timeouts
     * must be at least 10 milliseconds. Finite values must be less than `Int.MAX_VALUE`
     * milliseconds. [Duration.INFINITE] is also accepted for either duration.
     *
     * @see KeepAlive
     */
    public fun keepAlive(configure: KeepAlive.() -> Unit) {
        keepAlive = KeepAlive().apply(configure)
    }

    /**
     * Represents keep-alive settings for a gRPC client connection.
     *
     * Keep-alive ensures that the connection between the client and the server remains active.
     * It helps detect connection issues proactively before a request is made and facilitates
     * maintaining long-lived idle connections.
     *
     * Client authors must coordinate with service owners for whether a particular client-side
     * setting is acceptable.
     *
     * @property time Specifies the maximum amount of time the channel can remain idle before a
     * keep-alive ping is sent to the server to check the connection state.
     * The default value is `Duration.INFINITE`, which disables keep-alive pings.
     * Finite values must be at least 10 seconds.
     *
     * @property timeout Sets the amount of time to wait for a keep-alive ping response.
     * If the server does not respond within this timeout, the connection will be considered broken.
     * The default value is 20 seconds. With `Duration.INFINITE`, the client waits without limit.
     * Finite values must be at least 10 milliseconds.
     *
     * @property withoutCalls Defines whether keep-alive pings will be sent even when there
     * are no active RPCs on the connection. If set to `true`, pings will be sent regardless
     * of ongoing calls; otherwise, pings are only sent during active RPCs.
     * The default value is `false`.
     */
    @IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.TODO, description = "review before 1.0")
    public class KeepAlive internal constructor() {
        public var time: Duration = Duration.INFINITE
            set(value) {
                value.validateConnectionDuration("keepalive time", 10.seconds)
                field = value
            }
        public var timeout: Duration = 20.seconds
            set(value) {
                value.validateConnectionDuration("keepalive timeout", 10.milliseconds)
                field = value
            }
        public var withoutCalls: Boolean = false
    }
}

/**
 * The configuration of the `GrpcClient` factory that takes a hostname and a port.
 */
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.TODO, description = "review before 1.0")
public class GrpcClientConfiguration internal constructor() : GrpcClientBaseConfiguration() {
    /**
     * The transport credentials of the client, the call credentials that it sends with every call, or both.
     *
     * - [GrpcDefaultClientTransportCredentials], the default:
     *   the default security of the transport, without call credentials.
     * - [tls]: system or custom TLS credentials.
     * - [plaintext]: no encryption. Use it only for tests, or when the API and the data aren't sensitive.
     * - A [GrpcCallCredentials] value: [GrpcDefaultClientTransportCredentials] and these call credentials.
     * - Transport credentials `+` call credentials: both.
     *
     * ```kotlin
     * GrpcClient("example.com", 443) {
     *     credentials = tls { trustManager(rootCertsPem) } + BearerTokenCredentials(token)
     * }
     * ```
     *
     * To add call credentials to the current value, use `+=`:
     *
     * ```kotlin
     * GrpcClient("example.com", 443) {
     *     credentials += BearerTokenCredentials(token)
     * }
     * ```
     */
    public var credentials: GrpcClientCredentials = GrpcDefaultClientTransportCredentials

    /**
     * Returns transport credentials without encryption, for [credentials].
     * Use them only where security isn't a concern, such as local development and tests.
     */
    public fun plaintext(): GrpcTransportCredentials = GrpcInsecureClientTransportCredentials()

    /**
     * Returns TLS transport credentials, for [credentials].
     * The same as the [GrpcTlsClientTransportCredentials] constructor.
     *
     * @param configure Sets the trust manager and, for mutual TLS, the key manager.
     */
    public fun tls(configure: GrpcTlsClientTransportCredentialsBuilder.() -> Unit): GrpcTransportCredentials =
        GrpcTlsClientTransportCredentials(configure)
}
