/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.krpc.ktor

import io.ktor.utils.io.InternalAPI
import io.ktor.websocket.*
import kotlinx.coroutines.*
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.ClosedReceiveChannelException
import kotlinx.coroutines.channels.ReceiveChannel
import kotlinx.coroutines.channels.SendChannel
import kotlinx.coroutines.test.runTest
import kotlinx.rpc.annotations.Rpc
import kotlinx.rpc.krpc.KrpcConfig
import kotlinx.rpc.krpc.KrpcTransportMessage
import kotlinx.rpc.krpc.client.InitializedKrpcClient
import kotlinx.rpc.krpc.rpcClientConfig
import kotlinx.rpc.krpc.rpcServerConfig
import kotlinx.rpc.krpc.serialization.json.json
import kotlinx.rpc.krpc.server.KrpcServer
import kotlinx.rpc.registerService
import kotlinx.rpc.withService
import kotlin.coroutines.CoroutineContext
import kotlin.test.*
import kotlin.time.Duration.Companion.seconds

@Rpc
interface ReconnectTestService {
    suspend fun echo(value: String): String

    suspend fun awaitRelease(): String
}

private class ReconnectTestServiceImpl : ReconnectTestService {
    val arrived = CompletableDeferred<Unit>()
    val release = CompletableDeferred<Unit>()

    override suspend fun echo(value: String): String = value

    override suspend fun awaitRelease(): String {
        arrived.complete(Unit)
        release.await()
        return "released"
    }
}

private class TestKtorClient(
    config: KrpcConfig.Client,
    transport: KtorTransport,
) : InitializedKrpcClient(config, transport)

private class TestKtorServer(
    config: KrpcConfig.Server,
    transport: KtorTransport,
) : KrpcServer(config, transport)

internal class FakeWebSocketSession(
    parentContext: CoroutineContext,
    val incomingChannel: Channel<Frame> = Channel(Channel.UNLIMITED),
    val outgoingChannel: Channel<Frame> = Channel(Channel.UNLIMITED),
) : WebSocketSession {
    override val coroutineContext: CoroutineContext = parentContext + Job(parentContext[Job])

    override var masking: Boolean = true
    override var maxFrameSize: Long = Long.MAX_VALUE

    override val incoming: ReceiveChannel<Frame> = incomingChannel
    override val outgoing: SendChannel<Frame> = outgoingChannel

    override val extensions: List<WebSocketExtension<*>> = emptyList()

    override suspend fun flush() {}

    @Deprecated(
        "Use cancel() instead.",
        ReplaceWith("cancel()", "kotlinx.coroutines.cancel"),
        level = DeprecationLevel.ERROR,
    )
    override fun terminate() {
        incomingChannel.cancel()
        outgoingChannel.cancel()
    }

    fun simulateJsRemoteClose(reason: CloseReason = CloseReason(CloseReason.Codes.GOING_AWAY, "Server restart")) {
        incomingChannel.trySend(Frame.Close(reason))
        incomingChannel.close()
        outgoingChannel.cancel()
    }

    fun simulateJsRemoteError(cause: Throwable) {
        incomingChannel.close(cause)
        outgoingChannel.cancel()
    }

    fun simulateIncomingCloseWithoutFrame() {
        incomingChannel.close()
    }

    fun simulateIncomingCancel() {
        incomingChannel.cancel()
    }

    fun simulateOutgoingCancel() {
        outgoingChannel.cancel()
    }
}

private fun createPairedSessions(parentContext: CoroutineContext): Pair<FakeWebSocketSession, FakeWebSocketSession> {
    val clientToServer = Channel<Frame>(Channel.UNLIMITED)
    val serverToClient = Channel<Frame>(Channel.UNLIMITED)
    val clientSession = FakeWebSocketSession(
        parentContext = parentContext,
        incomingChannel = serverToClient,
        outgoingChannel = clientToServer,
    )
    val serverSession = FakeWebSocketSession(
        parentContext = parentContext,
        incomingChannel = clientToServer,
        outgoingChannel = serverToClient,
    )
    return clientSession to serverSession
}

class KtorTransportCloseTest {
    @Test
    fun testTextAndBinaryFramesDeliveredWithoutCancellingSession() = runTest {
        val incoming = Channel<Frame>(Channel.UNLIMITED)
        val outgoing = Channel<Frame>(Channel.UNLIMITED)
        val session = FakeWebSocketSession(coroutineContext, incoming, outgoing)
        val transport = KtorTransport(session)

        incoming.send(Frame.Text("hello"))
        incoming.send(Frame.Binary(true, byteArrayOf(1, 2, 3)))

        val textMessage = assertIs<KrpcTransportMessage.StringMessage>(transport.receive())
        assertEquals("hello", textMessage.value)

        val binaryMessage = assertIs<KrpcTransportMessage.BinaryMessage>(transport.receive())
        assertContentEquals(byteArrayOf(1, 2, 3), binaryMessage.value)

        transport.send(KrpcTransportMessage.StringMessage("reply"))
        transport.send(KrpcTransportMessage.BinaryMessage(byteArrayOf(4, 5)))

        assertEquals("reply", assertIs<Frame.Text>(outgoing.receive()).readText())
        assertContentEquals(byteArrayOf(4, 5), assertIs<Frame.Binary>(outgoing.receive()).readBytes())

        assertTrue(session.coroutineContext.job.isActive)
        session.cancel()
    }

    @Test
    fun testUnsupportedFrameThrowsIllegalStateWithoutCancellingSession() = runTest {
        val incoming = Channel<Frame>(Channel.UNLIMITED)
        val session = FakeWebSocketSession(coroutineContext, incomingChannel = incoming)
        val transport = KtorTransport(session)

        incoming.send(Frame.Ping(byteArrayOf()))

        assertFailsWith<IllegalStateException> {
            transport.receive()
        }
        assertTrue(session.coroutineContext.job.isActive)
        session.cancel()
    }

    @Test
    fun testCallerCancellationDuringReceiveDoesNotCancelSession() = runTest {
        val session = FakeWebSocketSession(coroutineContext)
        val transport = KtorTransport(session)
        val entered = CompletableDeferred<Unit>()

        val reader = launch {
            entered.complete(Unit)
            transport.receive()
        }
        entered.await()
        reader.cancelAndJoin()

        assertTrue(session.coroutineContext.job.isActive)
        session.cancel()
    }

    @Test
    fun testCallerCancellationDuringSendDoesNotCancelSession() = runTest {
        val session = FakeWebSocketSession(
            parentContext = coroutineContext,
            outgoingChannel = Channel(Channel.RENDEZVOUS),
        )
        val transport = KtorTransport(session)
        val entered = CompletableDeferred<Unit>()

        val sender = launch {
            entered.complete(Unit)
            transport.send(KrpcTransportMessage.StringMessage("blocked"))
        }
        entered.await()
        sender.cancelAndJoin()

        assertTrue(session.coroutineContext.job.isActive)
        session.cancel()
    }
}

abstract class JsWasmKtorTransportCloseTestBase {
    private val clientConfig = rpcClientConfig {
        serialization {
            json()
        }
    }

    private val serverConfig = rpcServerConfig {
        serialization {
            json()
        }
    }

    @Test
    fun testCloseFrameCancelsTransportAndAllowsManualReconnect() = runTest {
        val (clientSession1, serverSession1) = createPairedSessions(coroutineContext)
        val server1 = TestKtorServer(serverConfig, KtorTransport(serverSession1))
        val impl1 = ReconnectTestServiceImpl()
        server1.registerService<ReconnectTestService> { impl1 }

        val client1 = TestKtorClient(clientConfig, KtorTransport(clientSession1))
        val service1 = client1.withService<ReconnectTestService>()

        assertEquals("before-restart", service1.echo("before-restart"))

        clientSession1.simulateJsRemoteClose()

        withTimeout(5.seconds) {
            client1.awaitCompletion()
        }
        assertTrue(clientSession1.coroutineContext.job.isCancelled)

        assertFailsWith<IllegalStateException> {
            withTimeout(5.seconds) {
                service1.echo("after-restart")
            }
        }

        val (clientSession2, serverSession2) = createPairedSessions(coroutineContext)
        val server2 = TestKtorServer(serverConfig, KtorTransport(serverSession2))
        val impl2 = ReconnectTestServiceImpl()
        server2.registerService<ReconnectTestService> { impl2 }

        val client2 = TestKtorClient(clientConfig, KtorTransport(clientSession2))
        val service2 = client2.withService<ReconnectTestService>()

        assertEquals("after-reconnect", service2.echo("after-reconnect"))

        client2.close()
        server2.close()
        server1.close()
        clientSession2.cancel()
        serverSession2.cancel()
        serverSession1.cancel()
    }

    @Test
    fun testCloseFrameCancelsInFlightClientCall() = runTest {
        val (clientSession, serverSession) = createPairedSessions(coroutineContext)
        val server = TestKtorServer(serverConfig, KtorTransport(serverSession))
        val impl = ReconnectTestServiceImpl()
        server.registerService<ReconnectTestService> { impl }

        val client = TestKtorClient(clientConfig, KtorTransport(clientSession))
        val service = client.withService<ReconnectTestService>()

        val callResult = async {
            assertFailsWith<CancellationException> {
                service.awaitRelease()
            }
            currentCoroutineContext().ensureActive()
            true
        }

        impl.arrived.await()
        clientSession.simulateJsRemoteClose()

        withTimeout(5.seconds) {
            assertTrue(callResult.await())
            client.awaitCompletion()
        }
        assertTrue(clientSession.coroutineContext.job.isCancelled)

        server.close()
        serverSession.cancel()
    }

    @Test
    fun testIncomingErrorCancelsTransportAndClient() = runTest {
        val (clientSession, serverSession) = createPairedSessions(coroutineContext)
        val server = TestKtorServer(serverConfig, KtorTransport(serverSession))
        val impl = ReconnectTestServiceImpl()
        server.registerService<ReconnectTestService> { impl }

        val client = TestKtorClient(clientConfig, KtorTransport(clientSession))
        val service = client.withService<ReconnectTestService>()

        assertEquals("ok", service.echo("ok"))

        clientSession.simulateJsRemoteError(RuntimeException("Connection lost"))

        withTimeout(5.seconds) {
            client.awaitCompletion()
        }
        assertTrue(clientSession.coroutineContext.job.isCancelled)

        assertFailsWith<IllegalStateException> {
            withTimeout(5.seconds) {
                service.echo("after-error")
            }
        }

        server.close()
        serverSession.cancel()
    }

    @Test
    fun testClosedIncomingWithoutCloseFrameCancelsTransport() = runTest {
        val session = FakeWebSocketSession(coroutineContext)
        val transport = KtorTransport(session)

        session.simulateIncomingCloseWithoutFrame()

        assertFailsWith<ClosedReceiveChannelException> {
            transport.receive()
        }
        assertTrue(session.coroutineContext.job.isCancelled)
    }

    @Test
    fun testCancelledIncomingCancelsTransport() = runTest {
        val session = FakeWebSocketSession(coroutineContext)
        val transport = KtorTransport(session)

        session.simulateIncomingCancel()

        assertFailsWith<CancellationException> {
            transport.receive()
        }
        currentCoroutineContext().ensureActive()
        assertTrue(session.coroutineContext.job.isCancelled)
    }

    @Test
    fun testCancelledOutgoingCancelsTransport() = runTest {
        val session = FakeWebSocketSession(coroutineContext)
        val transport = KtorTransport(session)

        session.simulateOutgoingCancel()

        assertFailsWith<CancellationException> {
            transport.send(KrpcTransportMessage.StringMessage("payload"))
        }
        currentCoroutineContext().ensureActive()
        assertTrue(session.coroutineContext.job.isCancelled)
    }
}

abstract class DefaultWebSocketHandshakeTestBase {
    @OptIn(InternalAPI::class)
    @Test
    fun testBackpressuredOutgoingCompletesGoingAwayCloseHandshake() = runTest {
        val rawSession = FakeWebSocketSession(
            parentContext = coroutineContext,
            incomingChannel = Channel(Channel.UNLIMITED),
            outgoingChannel = Channel(Channel.RENDEZVOUS),
        )
        val defaultSession = DefaultWebSocketSession(rawSession)
        defaultSession.start()
        val transport = KtorTransport(defaultSession)

        // Enqueue an outgoing frame that blocks runOutgoingProcessor on the backpressured rawOutgoing channel.
        transport.send(KrpcTransportMessage.StringMessage("in-flight"))

        val receiveResult = async {
            assertFailsWith<ClosedReceiveChannelException> {
                transport.receive()
            }
        }

        // Peer initiates close with GOING_AWAY while our writer is still backpressured.
        val expectedReason = CloseReason(CloseReason.Codes.GOING_AWAY, "Server restart")
        rawSession.incomingChannel.send(Frame.Close(expectedReason))

        // Ktor's incoming processor enqueues Frame.Close(GOING_AWAY) into outgoing and closes incoming immediately.
        withTimeout(5.seconds) {
            receiveResult.await()
        }

        // KtorTransport must not cancel the session before Ktor's outgoing processor sends the close reply.
        assertTrue(defaultSession.coroutineContext.job.isActive)

        // Drain the backpressured outgoing channel and verify the GOING_AWAY close reply is delivered.
        withTimeout(5.seconds) {
            val inFlightFrame = assertIs<Frame.Text>(rawSession.outgoingChannel.receive())
            assertEquals("in-flight", inFlightFrame.readText())

            val closeReply = assertIs<Frame.Close>(rawSession.outgoingChannel.receive())
            assertEquals(expectedReason, closeReply.readReason())
        }

        // Simulate the underlying socket writer closing after sending the close reply frame so
        // DefaultWebSocketSession's raw.close() completes and finishes the session job.
        rawSession.outgoingChannel.cancel()
        rawSession.incomingChannel.close()

        withTimeout(5.seconds) {
            defaultSession.coroutineContext.job.join()
        }
        assertTrue(defaultSession.coroutineContext.job.isCompleted)
        rawSession.cancel()
    }

    @Test
    fun testChannelFailureDoesNotForceCancelSession() = runTest {
        val closedIncomingSession = FakeWebSocketSession(coroutineContext)
        val closedIncomingTransport = KtorTransport(closedIncomingSession)
        closedIncomingSession.simulateIncomingCloseWithoutFrame()
        assertFailsWith<ClosedReceiveChannelException> {
            closedIncomingTransport.receive()
        }
        assertTrue(closedIncomingSession.coroutineContext.job.isActive)
        closedIncomingSession.cancel()

        val cancelledOutgoingSession = FakeWebSocketSession(coroutineContext)
        val cancelledOutgoingTransport = KtorTransport(cancelledOutgoingSession)
        cancelledOutgoingSession.simulateOutgoingCancel()
        assertFailsWith<CancellationException> {
            cancelledOutgoingTransport.send(KrpcTransportMessage.StringMessage("payload"))
        }
        currentCoroutineContext().ensureActive()
        assertTrue(cancelledOutgoingSession.coroutineContext.job.isActive)
        cancelledOutgoingSession.cancel()
    }
}
