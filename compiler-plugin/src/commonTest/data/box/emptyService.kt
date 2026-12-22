/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

// RUN_PIPELINE_TILL: BACKEND

import kotlinx.rpc.krpc.annotations.Krpc
import kotlinx.rpc.codegen.test.TestRpcClient

@Krpc
interface BoxService

fun box(): String {
    TestRpcClient.service<BoxService>()

    return "OK"
}
