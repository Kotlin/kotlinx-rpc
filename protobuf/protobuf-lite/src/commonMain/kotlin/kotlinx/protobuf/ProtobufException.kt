/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.protobuf

import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyOpen
import kotlinx.rpc.internal.utils.InternalRpcApi

/**
 * Base class for exceptions thrown during Protobuf encoding or decoding operations.
 */
@IntentionallyOpen(reason = ExemptionReason.TODO, description = "review before 1.0")
public open class ProtobufException : RuntimeException {
    protected constructor(message: String, cause: Throwable? = null) : super(message, cause)

    public companion object {
        @InternalRpcApi
        public fun missingRequiredField(messageName: String, fieldName: String): ProtobufException =
            ProtobufException("Message '$messageName' is missing a required field: $fieldName")

        @InternalRpcApi
        public fun unknownClosedEnumNumber(enumName: String, number: Int): ProtobufException =
            ProtobufException("Closed enum '$enumName' has no value with number $number")
    }
}

/**
 * Exception thrown when a Protobuf message cannot be decoded from wire format.
 *
 * Common causes include truncated messages, invalid tags, exceeding the recursion limit,
 * or missing required fields.
 */
public class ProtobufDecodingException : ProtobufException {
    public constructor(message: String, cause: Throwable? = null) : super(message, cause)

    public companion object Companion {
        internal fun negativeSize() = ProtobufDecodingException(
            "Decoder encountered an embedded string or message which claimed to have negative size."
        )

        internal fun invalidTag(tag: UInt = 0u) = ProtobufDecodingException(
            "Protocol message contained an invalid tag ($tag)."
        )

        internal fun truncatedMessage() = ProtobufDecodingException(
            ("While parsing a protocol message, the input ended unexpectedly "
                    + "in the middle of a field.  This could mean either that the "
                    + "input has been truncated or that an embedded message "
                    + "misreported its own length.")
        )

        internal fun malformedVarint() = ProtobufDecodingException("Decoder encountered a malformed varint.")

        internal fun genericParsingError() = ProtobufDecodingException("Failed to parse the message.")

        internal fun invalidUtf8() = ProtobufDecodingException("String field contains invalid UTF-8.")

        internal fun recursionLimitExceeded(limit: Int) = ProtobufDecodingException(
            "Protocol message had too many levels of nesting. May be malicious. " +
                "Use ProtoConfig.recursionLimit to increase the depth limit. Current limit: $limit"
        )
    }
}

/**
 * Exception thrown when a Protobuf message cannot be encoded to wire format.
 */
public class ProtobufEncodingException : ProtobufException {
    public constructor(message: String, cause: Throwable? = null) : super(message, cause)
}
