/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

// RUN_PIPELINE_TILL: FRONTEND

import kotlinx.rpc.RpcProtocol
import kotlinx.rpc.annotations.RpcMeta
import kotlinx.rpc.krpc.annotations.Krpc
import kotlinx.rpc.grpc.annotations.Grpc

<!MULTIPLE_RPC_META_ANNOTATIONS_ON_INTERFACE!>@Krpc<!>
<!MULTIPLE_RPC_META_ANNOTATIONS_ON_INTERFACE!>@Grpc<!>
interface MultipleMetaService

/* GENERATED_FIR_TAGS: interfaceDeclaration */
