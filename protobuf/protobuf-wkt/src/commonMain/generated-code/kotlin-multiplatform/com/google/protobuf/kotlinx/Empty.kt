@file:OptIn(InternalRpcApi::class)
@file:Suppress("ClassName")

package com.google.protobuf.kotlinx

import kotlinx.protobuf.internal.GeneratedProtoMessage
import kotlinx.rpc.internal.utils.InternalRpcApi

/**
 * A generic empty message that you can re-use to avoid defining duplicated
 * empty messages in your APIs. A typical example is to use it as the request
 * or the response type of an API method. For instance:
 * 
 *     service Foo {
 *       rpc Bar(google.protobuf.Empty) returns (google.protobuf.Empty);
 *     }
 */
@GeneratedProtoMessage
public interface Empty
