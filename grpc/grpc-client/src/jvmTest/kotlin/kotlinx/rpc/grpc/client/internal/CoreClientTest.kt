/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */
package kotlinx.rpc.grpc.client.internal

import kotlinx.rpc.grpc.marshaller.protobuf.ProtobufGrpcMarshaller
import io.grpc.ClientCall
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import kotlinx.rpc.grpc.GrpcMetadata
import kotlinx.rpc.grpc.GrpcStatus
import kotlinx.rpc.grpc.GrpcStatusCode
import kotlinx.rpc.grpc.client.GrpcCallOptions
import kotlinx.rpc.grpc.client.GrpcClientConfiguration
import kotlinx.rpc.grpc.client.GrpcInsecureClientTransportCredentials
import kotlinx.rpc.grpc.client.testing.GrpcClientTestServer
import kotlinx.rpc.grpc.descriptor.GrpcMethodDescriptor
import kotlinx.rpc.grpc.descriptor.GrpcMethodType
import kotlinx.rpc.grpc.descriptor.methodDescriptor
import kotlinx.rpc.grpc.statusCode
import kotlinx.rpc.grpc.test.HelloReply
import kotlinx.rpc.grpc.test.HelloReplyInternal
import kotlinx.rpc.grpc.test.HelloRequest
import kotlinx.rpc.grpc.test.HelloRequestInternal
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.time.Duration.Companion.seconds

/**
 * Tests the channel and call APIs directly. Gradle starts the test server.
 */
class GrpcCoreClientTest {

    private fun descriptorFor(
        fullName: String = "kotlinx.rpc.grpc.test.GreeterService/SayHello",
    ): GrpcMethodDescriptor<HelloRequest, HelloReply> = methodDescriptor(
            fullMethodName = fullName,
            requestMarshaller = ProtobufGrpcMarshaller(HelloRequestInternal.CODEC),
            responseMarshaller = ProtobufGrpcMarshaller(HelloReplyInternal.CODEC),
            type = GrpcMethodType.UNARY,
            schemaDescriptor = Unit,
            idempotent = true,
            safe = true,
            sampledToLocalTracing = true,
        )

    private fun ManagedChannel.newHelloCall(
        fullName: String = "kotlinx.rpc.grpc.test.GreeterService/SayHello",
    ): ClientCall<HelloRequest, HelloReply> =
        createCall(descriptorFor(fullName), GrpcCallOptions(), Dispatchers.Default)

    private fun createChannel(): ManagedChannel = ManagedChannelBuilder(
        hostname = GrpcClientTestServer.HOST,
        port = GrpcClientTestServer.port,
        credentials = GrpcInsecureClientTransportCredentials()
    ).buildChannel(GrpcClientConfiguration())


    private fun helloReq(timeout: UInt = 0u): HelloRequest = HelloRequest {
        name = "world"
        this.timeout = timeout
    }

    private fun shutdownAndWait(channel: ManagedChannel, now: Boolean = false) {
        if (now) {
            channel.shutdownNow()
        } else {
            channel.shutdown()
        }
        runBlocking { channel.awaitTermination(30.seconds) }
    }

    @Test
    fun normalUnaryCall_ok() = repeat(1000) {
        val channel = createChannel()
        val call = channel.newHelloCall()
        val req = helloReq()

        val statusDeferred = CompletableDeferred<GrpcStatus>()
        val replyDeferred = CompletableDeferred<HelloReply>()
        val listener = createClientCallListener<HelloReply>(
            onMessage = { replyDeferred.complete(it) },
            onClose = { status, _ -> statusDeferred.complete(status) }
        )

        call.start(listener, GrpcMetadata())
        call.sendMessage(req)
        call.halfClose()
        call.request(1)

        runBlocking {
            withTimeout(10000) {
                val status = statusDeferred.await()
                assertEquals(GrpcStatusCode.OK, status.statusCode)
                val reply = replyDeferred.await()
                assertEquals("Hello world", reply.message)
            }
        }
        shutdownAndWait(channel)
    }

    @Test
    fun start_twice_throws() {
        val channel = createChannel()
        val call = channel.newHelloCall()
        val statusDeferred = CompletableDeferred<GrpcStatus>()
        val listener = createClientCallListener<HelloReply>(
            onClose = { status, _ -> statusDeferred.complete(status) }
        )
        call.start(listener, GrpcMetadata())
        assertFailsWith<IllegalStateException> { call.start(listener, GrpcMetadata()) }
        // cancel to finish the call quickly
        call.cancel("Double start test", null)
        runBlocking { withTimeout(5000) { statusDeferred.await() } }
        shutdownAndWait(channel)
    }

    @Test
    fun cancel_afterStart_resultsInCancelledStatus() {
        val channel = createChannel()
        val call = channel.newHelloCall()
        val statusDeferred = CompletableDeferred<GrpcStatus>()
        val listener = createClientCallListener<HelloReply>(
            onClose = { status, _ -> statusDeferred.complete(status) }
        )
        call.start(listener, GrpcMetadata())
        call.cancel("user cancel", null)
        runBlocking {
            withTimeout(10000) {
                val status = statusDeferred.await()
                assertEquals(GrpcStatusCode.CANCELLED, status.statusCode)
            }
        }
        shutdownAndWait(channel)
    }

    @Test
    fun invalid_method_returnsNonOkStatus() {
        val channel = createChannel()
        val call = channel.newHelloCall("kotlinx.rpc.grpc.test.Greeter/NoSuchMethod")
        val statusDeferred = CompletableDeferred<GrpcStatus>()
        val listener = createClientCallListener<HelloReply>(
            onClose = { status, _ -> statusDeferred.complete(status) }
        )

        call.start(listener, GrpcMetadata())
        call.sendMessage(helloReq())
        call.halfClose()
        call.request(1)
        runBlocking {
            withTimeout(10000) {
                val status = statusDeferred.await()
                assertEquals(GrpcStatusCode.UNIMPLEMENTED, status.statusCode)
            }
        }
        shutdownAndWait(channel)
    }

    @Test
    fun invokeStartAfterShutdown() {
        val channel = createChannel()
        val call = channel.newHelloCall()
        val statusDeferred = CompletableDeferred<GrpcStatus>()
        val listener = createClientCallListener<HelloReply>(
            onClose = { status, _ -> statusDeferred.complete(status) }
        )

        channel.shutdown()
        runBlocking { channel.awaitTermination() }
        call.start(listener, GrpcMetadata())
        call.sendMessage(helloReq())
        call.halfClose()
        call.request(1)

        runBlocking {
            withTimeout(10000) {
                val status = statusDeferred.await()
                assertEquals(GrpcStatusCode.UNAVAILABLE, status.statusCode)
            }
        }
    }

    @Test
    fun shutdownNowInMiddleOfCall() {
        val channel = createChannel()
        val call = channel.newHelloCall()
        val statusDeferred = CompletableDeferred<GrpcStatus>()
        val listener = createClientCallListener<HelloReply>(
            onClose = { status, _ -> statusDeferred.complete(status) }
        )

        call.start(listener, GrpcMetadata())
        // set timeout on the server to 1000 ms, to simulate a long-running call
        call.sendMessage(helloReq(1000u))
        call.halfClose()
        call.request(1)

        runBlocking {
            delay(100)
            channel.shutdownNow()
            withTimeout(10000) {
                val status = statusDeferred.await()
                assertEquals(GrpcStatusCode.UNAVAILABLE, status.statusCode)
            }
        }
    }
}

private fun <T> createClientCallListener(
    onHeaders: (headers: GrpcMetadata) -> Unit = {},
    onMessage: (message: T) -> Unit = {},
    onClose: (status: GrpcStatus, trailers: GrpcMetadata) -> Unit = { _, _ -> },
    onReady: () -> Unit = {},
) = clientCallListener(
    onHeaders = onHeaders,
    onMessage = onMessage,
    onClose = onClose,
    onReady = onReady,
)
