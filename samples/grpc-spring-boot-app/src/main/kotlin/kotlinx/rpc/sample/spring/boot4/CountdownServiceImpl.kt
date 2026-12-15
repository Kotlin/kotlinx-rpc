/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.sample.spring.boot4

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.map
import kotlinx.rpc.sample.grpc.CountdownReply
import kotlinx.rpc.sample.grpc.CountdownRequest
import kotlinx.rpc.sample.grpc.CountdownService
import org.springframework.stereotype.Service

@Service
class CountdownServiceImpl : CountdownService {
    override fun countdown(message: CountdownRequest): Flow<CountdownReply> =
        (message.start downTo 1).asFlow().map { remaining -> CountdownReply { value = remaining } }
}
