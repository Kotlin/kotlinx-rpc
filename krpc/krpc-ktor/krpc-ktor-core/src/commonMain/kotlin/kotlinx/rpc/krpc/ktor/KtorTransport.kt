/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.krpc.ktor

import io.ktor.websocket.*
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.cancel
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.isActive
import kotlinx.rpc.internal.utils.InternalRpcApi
import kotlinx.rpc.krpc.KrpcTransport
import kotlinx.rpc.krpc.KrpcTransportMessage

@InternalRpcApi
public class KtorTransport(
    private val webSocketSession: WebSocketSession,
) : KrpcTransport, CoroutineScope by webSocketSession {

    /**
     * Sends a single encoded RPC message over a network (or any other medium) to a peer endpoint.
     *
     * @param message a message to send. Either of string or binary type.
     */
    override suspend fun send(message: KrpcTransportMessage) {
        try {
            when (message) {
                is KrpcTransportMessage.StringMessage -> {
                    webSocketSession.send(message.value)
                }

                is KrpcTransportMessage.BinaryMessage -> {
                    webSocketSession.send(message.value)
                }
            }
        } catch (e: CancellationException) {
            if (currentCoroutineContext().isActive) {
                webSocketSession.cancel(e)
            }
            throw e
        } catch (e: Exception) {
            webSocketSession.cancel("WebSocket send failed", e)
            throw e
        }
    }

    /**
     * Suspends until the next RPC message from a peer endpoint is received and then returns it.
     *
     * @return the received RPC message.
     */
    override suspend fun receive(): KrpcTransportMessage {
        val message = try {
            webSocketSession.incoming.receive()
        } catch (e: CancellationException) {
            if (currentCoroutineContext().isActive) {
                webSocketSession.cancel(e)
            }
            throw e
        } catch (e: Exception) {
            webSocketSession.cancel("WebSocket receive failed", e)
            throw e
        }

        return when (message) {
            is Frame.Text -> {
                KrpcTransportMessage.StringMessage(message.readText())
            }

            is Frame.Binary -> {
                KrpcTransportMessage.BinaryMessage(message.readBytes())
            }

            is Frame.Close -> {
                val reason = message.readReason()
                val cause = CancellationException("WebSocket closed: $reason")
                webSocketSession.cancel(cause)
                throw cause
            }

            else -> {
                error("Unsupported websocket frame type: ${message::class}. Expected Frame.Text or Frame.Binary")
            }
        }
    }
}
