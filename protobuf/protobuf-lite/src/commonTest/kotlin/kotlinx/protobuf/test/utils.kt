/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.protobuf.test

import kotlinx.protobuf.ProtoConfig
import kotlinx.protobuf.ProtoCodec
import kotlinx.io.Buffer
import kotlinx.io.bytestring.ByteString
import kotlin.test.assertContentEquals

internal fun <M : Any> M.encodeDecode(
    marshaller: ProtoCodec<M>,
): M {
    val source = marshaller.encodeToBuffer(this)
    return marshaller.decodeFromSource(source)
}

internal fun ByteArray.asByteString(): ByteString = ByteString(*this)

internal fun ByteString?.toByteList(): List<Byte>? = this?.toByteArray()?.toList()

internal fun assertByteStringContentEquals(expected: ByteArray, actual: ByteString?, message: String? = null) {
    assertContentEquals(expected, actual?.toByteArray(), message)
}

internal fun <T : Any> ProtoCodec<T>.encodeToBuffer(value: T, config: ProtoConfig? = null): Buffer =
    Buffer().also { encodeToSink(value, it, config) }
