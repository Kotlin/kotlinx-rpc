/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.client

import kotlinx.coroutines.flow.Flow
import kotlinx.rpc.RpcCall
import kotlinx.rpc.RpcFlowResponseCaller
import kotlinx.rpc.RpcServiceStubFactory
import kotlinx.rpc.RpcUnaryResponseCaller
import kotlinx.rpc.grpc.GrpcMetadata
import kotlinx.rpc.grpc.GrpcProtocol
import kotlinx.rpc.grpc.GrpcService
import kotlinx.rpc.grpc.client.internal.ManagedChannel
import kotlinx.rpc.grpc.client.internal.bidirectionalStreamingRpc
import kotlinx.rpc.grpc.client.internal.clientStreamingRpc
import kotlinx.rpc.grpc.client.internal.serverStreamingRpc
import kotlinx.rpc.grpc.client.internal.unaryRpc
import kotlinx.rpc.grpc.descriptor.GrpcMethodDescriptor
import kotlinx.rpc.grpc.descriptor.GrpcMethodType
import kotlinx.rpc.grpc.descriptor.methodType
import kotlinx.rpc.grpc.internal.GrpcServiceDescriptor
import kotlinx.rpc.grpc.marshaller.GrpcMarshallerConfig
import kotlinx.rpc.grpc.marshaller.GrpcMarshallerResolver

private typealias RequestClient = Any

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

    private inline fun <T, R> withGrpcCall(
        call: RpcCall<*, *>,
        body: (GrpcMethodDescriptor<RequestClient, T>, Any) -> R,
    ): R {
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
