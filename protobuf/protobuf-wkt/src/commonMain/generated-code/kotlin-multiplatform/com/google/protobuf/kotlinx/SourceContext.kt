@file:OptIn(InternalProtobufApi::class)
@file:Suppress("ClassName")

package com.google.protobuf.kotlinx

import kotlinx.protobuf.internal.GeneratedProtoMessage
import kotlinx.protobuf.internal.InternalProtobufApi

/**
 * `SourceContext` represents information about the source of a
 * protobuf element, like the file in which it is defined.
 */
@GeneratedProtoMessage
public interface SourceContext {
    /**
     * The path-qualified name of the .proto file that contained the associated
     * protobuf element.  For example: `"google/protobuf/source_context.proto"`.
     */
    public val fileName: String
}
