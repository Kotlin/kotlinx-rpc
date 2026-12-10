/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.testing

import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.withContext
import kotlinx.rpc.grpc.client.GrpcClient

internal suspend fun <T> withServerClient(port: Int, block: suspend (GrpcClient) -> T): T =
    GrpcClient("127.0.0.1", port) { credentials = plaintext() }.useForTest(block)

internal suspend fun <T> GrpcClient.useForTest(block: suspend (GrpcClient) -> T): T {
    try {
        return block(this)
    } finally {
        withContext(NonCancellable) {
            shutdownNow()
            awaitTermination(TEARDOWN_STEP_TIMEOUT)
        }
    }
}
