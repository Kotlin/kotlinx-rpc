/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.krpc.server.internal

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.Flow
import kotlinx.rpc.RpcService
import kotlinx.rpc.descriptor.RpcInvokator
import kotlinx.rpc.internal.utils.map.RpcInternalConcurrentHashMap
import kotlinx.rpc.krpc.KrpcConfig
import kotlinx.rpc.krpc.KrpcProtocol
import kotlinx.rpc.krpc.KrpcService
import kotlinx.rpc.krpc.descriptor.KrpcServiceDescriptor
import kotlinx.rpc.krpc.internal.*
import kotlinx.rpc.krpc.internal.logging.RpcInternalCommonLogger
import kotlinx.serialization.BinaryFormat
import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerialFormat
import kotlinx.serialization.StringFormat
import kotlinx.serialization.modules.SerializersModule
import kotlin.reflect.typeOf

internal class KrpcServerService<Service : KrpcService<Service>>(
    private val service: Service,
    private val descriptor: KrpcServiceDescriptor<Service>,
    private val config: KrpcConfig.Server,
    private val connector: KrpcServerConnector,
    private val serverScope: CoroutineScope,
    private val supportedPlugins: Set<KrpcPlugin>,
) {
    // Stable per-service-type name: logging backends cache one logger per name forever,
    // so the name must not contain per-instance identity (GitHub #541).
    private val logger = RpcInternalCommonLogger.logger("${KrpcServerService::class.simpleName}[${descriptor.fqName}]")

    private val requestMap = RpcInternalConcurrentHashMap<String, RpcRequest>()

    suspend fun accept(message: KrpcCallMessage) {
        val result = runCatching {
            processMessage(message)
        }

        if (result.isFailure) {
            val exception = result.exceptionOrNull()
                ?: error("Expected exception value")

            closeReceiving(
                callId = message.callId,
                message = "Cancelled after failed to process message: $message, error message: ${exception.message}",
                cause = exception,
            )

            if (exception is CancellationException) {
                currentCoroutineContext().ensureActive()
            }

            val serialized = serializeException(exception)
            val errorMessage = KrpcCallMessage.CallException(
                callId = message.callId,
                serviceType = message.serviceType,
                cause = serialized,
                connectionId = message.connectionId,
            )

            connector.sendMessageChecked(errorMessage) {
                // ignore, the client probably already disconnected
            }

            unsubscribeFromCallMessages(message.callId)
        }
    }

    private suspend fun processMessage(message: KrpcCallMessage) {
        logger.trace { "Incoming message $message" }

        when (message) {
            is KrpcCallMessage.CallData -> {
                handleCall(message)
            }

            is KrpcCallMessage.CallException -> {
                closeReceiving(
                    callId = message.callId,
                    message = "Cancelled after KrpcCallMessage.CallException received",
                    cause = message.cause.deserialize(),
                )
            }

            is KrpcCallMessage.CallSuccess -> {
                error("Unexpected success message: $message")
            }

            is KrpcCallMessage.StreamCancel -> {
                // if no stream is present, it probably was already canceled
                serverStreamContext.cancelStream(message)
            }

            is KrpcCallMessage.StreamFinished -> {
                // if no stream is present, it probably was already finished
                serverStreamContext.closeStream(message)
            }

            is KrpcCallMessage.StreamMessage -> {
                serverStreamContext.send(message, serialFormat)
            }
        }
    }

    private fun handleCall(callData: KrpcCallMessage.CallData) {
        val callId = callData.callId

        val isMethod = when (callData.callType) {
            KrpcCallMessage.CallType.Method -> true
            KrpcCallMessage.CallType.Field -> false
            else -> callData.callableName
                .endsWith("\$method") // compatibility with beta-4.2 clients
        }

        if (!isMethod) {
            error(
                "Service ${descriptor.fqName} doesn't support fields calls, " +
                        "but got a field call: ${callData.callableName} with callId $callId. " +
                        "Please, update the client version or change the call type to method."
            )
        }

        val callableName = callData.callableName
            .substringBefore('$') // compatibility with beta-4.2 clients

        val callable = descriptor.getCallable(callableName)

        if (callable == null || !isMethod) {
            val callType = if (isMethod) { "method" } else { "field" }
            error("Service ${descriptor.fqName} has no $callType '$callableName'")
        }

        val serializers = descriptor.serializers[callable.name]
        val paramsSerializer = CallableParametersSerializer(callable, serializers, serialFormat.serializersModule)

        val data = serverStreamContext.scoped(callId) {
            decodeMessageData(serialFormat, paramsSerializer, callData)
        }

        var failure: Throwable? = null
        val isNonSuspendFunction = callable.invokator is RpcInvokator.FlowResponse

        val requestJob = serverScope.launch(start = CoroutineStart.LAZY) {
            var startedCollecting = false
            try {
                val markedNonSuspending = callData.pluginParams.orEmpty()
                    .contains(KrpcPluginKey.NON_SUSPENDING_SERVER_FLOW_MARKER)

                if (isNonSuspendFunction && !markedNonSuspending) {
                    @Suppress("detekt.MaxLineLength")
                    error(
                        "Server flow returned from non-suspend function but marked so by a client: ${descriptor.fqName}::$callableName. " +
                                "Probable cause is outdated client version, that does not support non-suspending flows, " +
                                "but calls the function with the same name. Change the function name or update the client."
                    )
                }

                when (val invokator = callable.invokator) {
                    is RpcInvokator.UnaryResponse<KrpcProtocol, Service> -> {
                        val value = invokator.call(service, data).let { interceptedValue ->
                            // KRPC-173
                            if (callable.returnType.kType == unitKType) {
                                Unit
                            } else {
                                interceptedValue
                            }
                        }

                        val returnSerializer = serializers?.returnType ?: serialFormat.serializersModule.buildContextual(callable.returnType.kType)

                        sendMessageValue(serialFormat, returnSerializer, value, callData)
                    }

                    is RpcInvokator.FlowResponse<KrpcProtocol, Service> -> {
                        val value = invokator.call(service, data)

                        val returnSerializer = serializers?.returnType ?: serialFormat.serializersModule.buildContextual(callable.returnType.kType)

                        startedCollecting = true
                        sendFlowMessages(serialFormat, returnSerializer, value, callData)
                    }
                }
            } catch (cause: CancellationException) {
                serverScope.ensureActive()
                val request = requestMap[callId]
                if (request == null || request.serviceCancelled) {
                    throw cause
                }

                failure = cause

                throw cause
            } catch (cause: Throwable) {
                failure = cause
            } finally {
                val isNonSuspendFunction = callable.invokator is RpcInvokator.FlowResponse<KrpcProtocol, Service>

                if (failure != null) {
                    // flow cancellations are handled by the sendFlowMessages function
                    if (!startedCollecting || !isNonSuspendFunction) {
                        val serializedCause = serializeException(failure)
                        val exceptionMessage = KrpcCallMessage.CallException(
                            callId = callId,
                            serviceType = descriptor.fqName,
                            cause = serializedCause,
                            connectionId = callData.connectionId,
                            serviceId = callData.serviceId,
                        )

                        connector.sendMessageChecked(exceptionMessage) {
                            // ignore, the client probably already disconnected
                        }
                    }

                    closeReceiving(callId, "Server request failed", failure, fromJob = true)
                } else {
                    closeReceiving(callId, fromJob = true)
                }

                unsubscribeFromCallMessages(callId)
            }
        }

        requestMap[callId] = RpcRequest(requestJob, serverStreamContext)

        requestJob.start()
    }

    suspend fun unsubscribeFromCallMessages(callId: String) {
        connector.unsubscribeFromCallMessages(descriptor.fqName, callId)
    }

    private suspend fun sendMessageValue(
        serialFormat: SerialFormat,
        returnSerializer: KSerializer<Any?>,
        value: Any?,
        callData: KrpcCallMessage.CallData,
    ) {
        val result = when (serialFormat) {
            is StringFormat -> {
                val stringValue = serialFormat.encodeToString(returnSerializer, value)
                KrpcCallMessage.CallSuccessString(
                    callId = callData.callId,
                    serviceType = descriptor.fqName,
                    data = stringValue,
                    connectionId = callData.connectionId,
                    serviceId = callData.serviceId,
                )
            }

            is BinaryFormat -> {
                val binaryValue = serialFormat.encodeToByteArray(returnSerializer, value)
                KrpcCallMessage.CallSuccessBinary(
                    callId = callData.callId,
                    serviceType = descriptor.fqName,
                    data = binaryValue,
                    connectionId = callData.connectionId,
                    serviceId = callData.serviceId,
                )
            }

            else -> {
                unsupportedSerialFormatError(serialFormat)
            }
        }

        connector.sendMessage(result)
    }

    private suspend fun sendFlowMessages(
        serialFormat: SerialFormat,
        returnSerializer: KSerializer<Any?>,
        flow: Flow<Any?>,
        callData: KrpcCallMessage.CallData,
    ) {
        var failure: Throwable? = null
        try {
            flow.collect { value ->
                val result = when (serialFormat) {
                    is StringFormat -> {
                        val stringValue = serialFormat.encodeToString(returnSerializer, value)
                        KrpcCallMessage.StreamMessageString(
                            callId = callData.callId,
                            serviceType = descriptor.fqName,
                            data = stringValue,
                            connectionId = callData.connectionId,
                            serviceId = callData.serviceId,
                            streamId = SINGLE_STREAM_ID,
                        )
                    }

                    is BinaryFormat -> {
                        val binaryValue = serialFormat.encodeToByteArray(returnSerializer, value)
                        KrpcCallMessage.StreamMessageBinary(
                            callId = callData.callId,
                            serviceType = descriptor.fqName,
                            data = binaryValue,
                            connectionId = callData.connectionId,
                            serviceId = callData.serviceId,
                            streamId = SINGLE_STREAM_ID,
                        )
                    }

                    else -> {
                        unsupportedSerialFormatError(serialFormat)
                    }
                }

                connector.sendMessage(result)
            }

            connector.sendMessageChecked(
                KrpcCallMessage.StreamFinished(
                    callId = callData.callId,
                    serviceType = descriptor.fqName,
                    connectionId = callData.connectionId,
                    serviceId = callData.serviceId,
                    streamId = SINGLE_STREAM_ID,
                )
            ) {
                // do nothing
            }
        } catch (cause: CancellationException) {
            serverScope.ensureActive()
            val request = requestMap[callData.callId]
            if (request == null || request.serviceCancelled) {
                throw cause
            }

            failure = cause

            throw cause
        } catch (cause: Throwable) {
            failure = cause

            throw cause
        } finally {
            if (failure != null) {
                val serializedCause = serializeException(failure)
                connector.sendMessageChecked(
                    KrpcCallMessage.StreamCancel(
                        callId = callData.callId,
                        serviceType = descriptor.fqName,
                        connectionId = callData.connectionId,
                        serviceId = callData.serviceId,
                        streamId = SINGLE_STREAM_ID,
                        cause = serializedCause,
                    )
                ) {
                    // do nothing
                }
            }
        }
    }

    fun close() {
        requestMap.entries.forEach { (callId, request) -> request.cancelAndClose(callId) }
        requestMap.clear()
    }

    fun closeReceiving(
        callId: String,
        message: String? = null,
        cause: Throwable? = null,
        fromJob: Boolean = false,
    ) {
        requestMap.remove(callId)?.cancelAndClose(callId, message, cause, fromJob)
    }

    suspend fun cancelRequestWithOptionalAck(
        callId: String,
        message: String? = null,
        cause: Throwable? = null,
    ) {
        closeReceiving(callId, message, cause, fromJob = false)

        if (!supportedPlugins.contains(KrpcPlugin.NO_ACK_CANCELLATION)) {
            connector.sendMessageChecked(
                KrpcGenericMessage(
                    connectionId = null,
                    pluginParams = mapOf(
                        KrpcPluginKey.GENERIC_MESSAGE_TYPE to KrpcGenericMessage.CANCELLATION_TYPE,
                        KrpcPluginKey.CANCELLATION_TYPE to CancellationType.CANCELLATION_ACK.toString(),
                        KrpcPluginKey.CANCELLATION_ID to callId,
                    )
                )
            ) {
                // do nothing
            }
        }

        unsubscribeFromCallMessages(callId)
    }

    private val serverStreamContext: ServerStreamContext = ServerStreamContext()

    private val serialFormat: SerialFormat by lazy {
        val module = SerializersModule {
            contextual(Flow::class) {
                @Suppress("UNCHECKED_CAST")
                ServerStreamSerializer(serverStreamContext, it.first() as KSerializer<Any?>)
            }
        }

        config.serialFormatInitializer.applySerializersModuleAndBuild(module)
    }

    companion object {
        // streams in non-suspend server functions are unique in each call, so no separate is in needed
        // this one is provided as a way to interact with the old code around streams
        private const val SINGLE_STREAM_ID = "1"
    }
}

internal class RpcRequest(val handlerJob: Job, val streamContext: ServerStreamContext) {
    // not user cancelled
    var serviceCancelled: Boolean = false
        private set

    fun cancelAndClose(
        callId: String,
        message: String? = null,
        cause: Throwable? = null,
        fromJob: Boolean = false,
    ) {
        serviceCancelled = true

        if (!handlerJob.isCompleted && !fromJob) {
            when {
                message != null && cause != null -> handlerJob.cancel(message, cause)
                message != null -> handlerJob.cancel(message)
                else -> handlerJob.cancel()
            }
        }

        streamContext.removeCall(callId, cause)
    }
}

private  val unitKType = typeOf<Unit>()
