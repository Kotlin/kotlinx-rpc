/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.protobuf

import kotlinx.io.Sink
import kotlinx.io.Source
import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyMutableCollection
import kotlinx.protobuf.internal.InternalForSubclassingProtobufApi

/**
 * Encodes and decodes one generated protobuf message type.
 * Import `codec` from the generated message's package and use `MyMessage.codec`.
 *
 * @param T The generated protobuf message type.
 */
@SubclassOptInRequired(InternalForSubclassingProtobufApi::class)
public interface ProtoCodec<T : Any> {
    /** Returns the exact size in bytes of the encoded [value]. */
    public fun encodedSize(value: T): Int

    /**
     * Encodes [value] to a byte array.
     *
     * @param config The codec configuration. `null` uses the defaults of [ProtoConfig].
     * @throws ProtobufEncodingException If encoding fails.
     */
    @IntentionallyMutableCollection(reason = ExemptionReason.TODO, description = "review before 1.0")
    public fun encodeToByteArray(value: T, config: ProtoConfig? = null): ByteArray

    /**
     * Encodes [value] and writes the bytes to [sink].
     * This function leaves [sink] open and doesn't flush it.
     *
     * @param config The codec configuration. `null` uses the defaults of [ProtoConfig].
     * @throws ProtobufEncodingException If encoding fails.
     */
    public fun encodeToSink(value: T, sink: Sink, config: ProtoConfig? = null): Unit

    /**
     * Decodes all [bytes] as one message.
     *
     * @param config The codec configuration. `null` uses the defaults of [ProtoConfig].
     * @throws ProtobufDecodingException If the wire data is invalid.
     * @throws ProtobufException If a required field is missing.
     */
    @IntentionallyMutableCollection(reason = ExemptionReason.TODO, description = "review before 1.0")
    public fun decodeFromByteArray(bytes: ByteArray, config: ProtoConfig? = null): T

    /**
     * Reads all remaining bytes from [source] and decodes them as one message.
     *
     * @param config The codec configuration. `null` uses the defaults of [ProtoConfig].
     * @throws ProtobufDecodingException If the wire data is invalid.
     * @throws ProtobufException If a required field is missing.
     */
    public fun decodeFromSource(source: Source, config: ProtoConfig? = null): T
}
