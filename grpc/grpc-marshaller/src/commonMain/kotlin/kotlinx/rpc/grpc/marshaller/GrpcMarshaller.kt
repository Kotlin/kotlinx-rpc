/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.marshaller

import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyOpen
import kotlinx.rpc.internal.utils.ExperimentalRpcApi
import kotlinx.rpc.internal.utils.InternalRpcApi
import kotlin.reflect.KType

@IntentionallyOpen(reason = ExemptionReason.API_DESIGN)
@ExperimentalRpcApi
public fun interface GrpcMarshallerResolver {
    public fun resolveOrNull(kType: KType): GrpcMarshaller<*>?
}

@ExperimentalRpcApi
public object GrpcEmptyMarshallerResolver : GrpcMarshallerResolver {
    override fun resolveOrNull(kType: KType): GrpcMarshaller<*>? {
        return null
    }
}

@ExperimentalRpcApi
public operator fun GrpcMarshallerResolver.plus(other: GrpcMarshallerResolver): GrpcMarshallerResolver {
    return GrpcMarshallerResolver { kType ->
        this.resolveOrNull(kType) ?: other.resolveOrNull(kType)
    }
}

/**
 * Encodes and decodes messages for a gRPC method.
 *
 * Marshaller-specific configuration options control the behavior of message serialization and deserialization.
 * Each marshaller implementation can support different configuration options by defining its own configuration type.
 *
 * Configuration can be passed to marshallers in two ways:
 * - Per-operation: directly to [GrpcMarshaller.prepare] and [GrpcMarshaller.decode] methods
 * - As default: when retrieving a marshaller using [grpcMarshallerOf],
 *   which wraps the marshaller to use the config by default
 *
 * Example:
 * ```kotlin
 * // Per-operation config
 * val marshaller = grpcMarshallerOf<ChatEntry>()
 * val config = ChatConfig()
 * val encoded = marshaller.encodeToByteArray(chatEntry, config)
 *
 * // Default config
 * val marshallerWithConfig = grpcMarshallerOf<ChatEntry>(config)
 * val encodedWithDefault = marshallerWithConfig.encodeToByteArray(chatEntry) // uses the default config
 * ```
 *
 * @see grpcMarshallerOf
 */
@IntentionallyOpen(reason = ExemptionReason.API_DESIGN)
@ExperimentalRpcApi
public interface GrpcMarshaller<T> {
    /**
     * Prepares [value] for encoding and returns a message whose exact size is known.
     *
     * This method may run on a different thread from [GrpcEncodedMessage.writeTo].
     *
     * @param config Options specific to this marshaller. Pass `null` to use its defaults.
     */
    public fun prepare(value: T, config: Any? = null): GrpcEncodedMessage

    /**
     * Decodes one message from [reader].
     *
     * The reader is valid only for the duration of this call.
     *
     * @param config Options specific to this marshaller. Pass `null` to use its defaults.
     */
    public fun decode(reader: GrpcMessageReader, config: Any? = null): T
}

@InternalRpcApi
public object ThrowingGrpcMarshallerResolver : GrpcMarshallerResolver {
    override fun resolveOrNull(kType: KType): GrpcMarshaller<*> {
        error("No marshaller found for type $kType")
    }
}
