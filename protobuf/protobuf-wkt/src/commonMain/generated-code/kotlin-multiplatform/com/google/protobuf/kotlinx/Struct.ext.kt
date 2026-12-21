@file:OptIn(InternalRpcApi::class)
@file:Suppress("unused")

package com.google.protobuf.kotlinx

import kotlinx.protobuf.internal.GeneratedProtoDeclaration
import kotlinx.rpc.internal.utils.InternalForSubclassingRpcApi
import kotlinx.rpc.internal.utils.InternalRpcApi

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    fields = ...
 * }
 * ```
 */
public fun Struct.copy(body: Struct.Builder.() -> Unit = {}): Struct {
    return this.asInternal().copyInternal(body)
}

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    nullValue = ...
 * }
 * ```
 */
public fun Value.copy(body: Value.Builder.() -> Unit = {}): Value {
    return this.asInternal().copyInternal(body)
}

/**
 * Returns the field-presence view for this [Value] instance.
 */
public val Value.presence: ValuePresence get() = this.asInternal()._presence

/**
 * Returns the value of the `nullValue` field if present, otherwise null.
 */
public val Value.nullValueOrNull: NullValue? get() = if (this.presence.hasNullValue) this.nullValue else null

/**
 * Returns the value of the `numberValue` field if present, otherwise null.
 */
public val Value.numberValueOrNull: Double? get() = if (this.presence.hasNumberValue) this.numberValue else null

/**
 * Returns the value of the `stringValue` field if present, otherwise null.
 */
public val Value.stringValueOrNull: String? get() = if (this.presence.hasStringValue) this.stringValue else null

/**
 * Returns the value of the `boolValue` field if present, otherwise null.
 */
public val Value.boolValueOrNull: Boolean? get() = if (this.presence.hasBoolValue) this.boolValue else null

/**
 * Returns the value of the `structValue` field if present, otherwise null.
 */
public val Value.structValueOrNull: Struct? get() = if (this.presence.hasStructValue) this.structValue else null

/**
 * Returns the value of the `listValue` field if present, otherwise null.
 */
public val Value.listValueOrNull: ListValue? get() = if (this.presence.hasListValue) this.listValue else null

/**
 * The active case of the `kind` oneof, or `null` if unset.
 */
public val Value.kind: ValueKindCase? get() = this.asInternal()._kindCase

/**
 * Copies the original message, including unknown fields.
 * ```
 * val copy = original.copy {
 *    values = ...
 * }
 * ```
 */
public fun ListValue.copy(body: ListValue.Builder.() -> Unit = {}): ListValue {
    return this.asInternal().copyInternal(body)
}

/**
 * Interface providing field-presence information for [Value] messages.
 * Retrieve it via the [Value.presence] extension property.
 */
@SubclassOptInRequired(InternalForSubclassingRpcApi::class)
public interface ValuePresence {
    public val hasNullValue: Boolean

    public val hasNumberValue: Boolean

    public val hasStringValue: Boolean

    public val hasBoolValue: Boolean

    public val hasStructValue: Boolean

    public val hasListValue: Boolean
}

/**
 * Cases of the `kind` oneof of [Value].
 * Use [Value.kind] to get the active case.
 * The kind of value.
 */
@GeneratedProtoDeclaration
public sealed class ValueKindCase {
    /**
     * Represents a JSON `null`.
     */
    public data object NULL_VALUE: ValueKindCase()

    /**
     * Represents a JSON number. Must not be `NaN`, `Infinity` or
     * `-Infinity`, since those are not supported in JSON. This also cannot
     * represent large Int64 values, since JSON format generally does not
     * support them in its number type.
     */
    public data object NUMBER_VALUE: ValueKindCase()

    /**
     * Represents a JSON string.
     */
    public data object STRING_VALUE: ValueKindCase()

    /**
     * Represents a JSON boolean (`true` or `false` literal in JSON).
     */
    public data object BOOL_VALUE: ValueKindCase()

    /**
     * Represents a JSON object.
     */
    public data object STRUCT_VALUE: ValueKindCase()

    /**
     * Represents a JSON array.
     */
    public data object LIST_VALUE: ValueKindCase()

    private data object ELSE: ValueKindCase()
}
