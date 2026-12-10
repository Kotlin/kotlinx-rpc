/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.test.integration

import io.grpc.netty.NettyServerBuilder
import kotlinx.coroutines.test.runTest
import kotlinx.rpc.grpc.server.GrpcServer
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.nanoseconds
import kotlin.time.Duration.Companion.seconds

class GrpcConnectionManagementTest {
    @Test
    fun `connection limits are propagated to the runtime`() = runTest {
        val builder = NettyServerBuilder.forPort(0)
        GrpcServer(builderFactory = { builder }) {
            configuration {
                maxConnectionIdle = 5.seconds
                maxConnectionAge = 10.seconds
                maxConnectionAgeGrace = 2.seconds
            }
        }.serve {
            assertEquals(5.seconds, builder.getField<Long>("maxConnectionIdleInNanos").nanoseconds)
            assertEquals(10.seconds, builder.getField<Long>("maxConnectionAgeInNanos").nanoseconds)
            assertEquals(2.seconds, builder.getField<Long>("maxConnectionAgeGraceInNanos").nanoseconds)
        }
    }

    @Test
    fun `connection idle rejects values below one second`() {
        assertFailsWith<IllegalArgumentException> {
            GrpcServer { configuration { maxConnectionIdle = 999.milliseconds } }
        }
    }

    @Test
    fun `connection age rejects values below one second`() {
        assertFailsWith<IllegalArgumentException> {
            GrpcServer { configuration { maxConnectionAge = 999.milliseconds } }
        }
    }

    @Test
    fun `connection age grace rejects negative values`() {
        assertFailsWith<IllegalArgumentException> {
            GrpcServer { configuration { maxConnectionAgeGrace = (-1).milliseconds } }
        }
    }

    @Test
    fun `connection limits reject the native unlimited sentinel as finite`() {
        assertFailsWith<IllegalArgumentException> {
            GrpcServer { configuration { maxConnectionAge = Int.MAX_VALUE.milliseconds } }
        }
    }

    @Test
    fun `infinite connection limits are accepted`() = runTest {
        GrpcServer {
            configuration {
                maxConnectionIdle = Duration.INFINITE
                maxConnectionAge = Duration.INFINITE
                maxConnectionAgeGrace = Duration.INFINITE
            }
        }.serve { }
    }
}
