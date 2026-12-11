/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.protobuf

import kotlinx.rpc.grpc.marshaller.HasGrpcMarshaller
import kotlinx.rpc.internal.utils.DelicateRpcApi
import kotlinx.rpc.internal.utils.InternalForSubclassingRpcApi
import kotlinx.rpc.internal.utils.InternalRpcApi

/**
 * The supertype of each message class that the protobuf code generator generates from a `.proto` file.
 *
 * Don't implement it by hand.
 */
@DelicateRpcApi
@SubclassOptInRequired(InternalForSubclassingRpcApi::class)
public interface GeneratedProto : HasGrpcMarshaller
