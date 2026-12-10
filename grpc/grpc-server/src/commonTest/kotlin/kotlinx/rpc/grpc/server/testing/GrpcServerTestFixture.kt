/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.testing

import io.grpc.testing.integration.TestService
import io.grpc.testing.integration.UnimplementedService
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.test.TestResult
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import kotlinx.coroutines.withTimeoutOrNull
import kotlinx.rpc.RpcServer
import kotlinx.rpc.grpc.client.GrpcClient
import kotlinx.rpc.grpc.client.GrpcClientConfiguration
import kotlinx.rpc.grpc.server.GrpcServer
import kotlinx.rpc.grpc.server.GrpcServerConfiguration
import kotlinx.rpc.grpc.server.GrpcServerShutdownSignal
import kotlinx.rpc.registerService
import kotlinx.rpc.test.EventLog
import kotlinx.rpc.test.TestCleanup
import kotlinx.rpc.test.TestGate
import kotlinx.rpc.test.combineFailures
import kotlinx.rpc.test.runTestWithCoroutinesProbes
import kotlinx.rpc.withService
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.time.Duration

internal fun grpcServerTest(block: suspend GrpcServerTestFixture.() -> Unit): TestResult {
    val repeats = testRepeatCount()
    return runTestWithCoroutinesProbes(timeout = TEST_TIMEOUT * repeats) {
        repeat(repeats) {
            withContext(Dispatchers.Default) { runFixture(block) }
        }
    }
}

internal suspend fun runFixture(block: suspend GrpcServerTestFixture.() -> Unit) {
    val fixture = GrpcServerTestFixture()
    val testFailure = runCatching { fixture.block() }.exceptionOrNull()
    val cleanupFailure = withContext(NonCancellable) { fixture.close(testFailure) }
    combineFailures(testFailure, cleanupFailure)?.let { throw it }
}

/** Owns one server, one client, and the synchronization objects of a real-time test. */
internal class GrpcServerTestFixture {
    private val shutdownSignal = GrpcServerShutdownSignal()
    private val gates = mutableListOf<TestGate>()
    private var startAttempted = false
    private var shutdownRequestedByTest = false
    private var serving: Deferred<Unit>? = null
    private var fixtureClient: GrpcClient? = null
    private var fixtureTestService: TestService? = null
    private var fixtureUnimplementedService: UnimplementedService? = null

    val observer: ServerCallObserver = ServerCallObserver()
    val marks: EventLog<String> = EventLog()

    val isServerTerminated: Boolean get() = serving?.isCompleted == true
    val client: GrpcClient get() = checkNotNull(fixtureClient) { "Call start() before accessing the client" }
    val testService: TestService
        get() = checkNotNull(fixtureTestService) { "Call start() before accessing the service" }
    val unimplementedService: UnimplementedService
        get() = checkNotNull(fixtureUnimplementedService) { "Call start() before accessing the service" }

    /** Registers a gate for the teardown checks and cleanup. */
    fun registerNewGate(name: String): TestGate = TestGate(name).also { gates += it }

    suspend fun start(
        serverConfig: GrpcServerConfiguration.() -> Unit = {},
        clientConfig: GrpcClientConfiguration.() -> Unit = {},
        services: RpcServer.() -> Unit = {},
        service: ScriptedTestServiceBuilder.() -> Unit = {},
    ): Int {
        check(!startAttempted) { "The fixture can start only once" }
        startAttempted = true
        val handlers = ScriptedTestServiceBuilder().apply(service)
        val server = GrpcServer {
            configuration {
                port = null
                intercept(observer)
                serverConfig()
            }
            services {
                registerService<TestService> { ScriptedTestService(handlers) }
                services(this)
            }
        }
        val boundPort = CompletableDeferred<Int>()
        serving = CoroutineScope(Dispatchers.Default).async {
            server.serve(shutdownSignal) { runningServer ->
                boundPort.complete(runningServer.port)
                awaitCancellation()
            }
        }.also { serving ->
            serving.invokeOnCompletion { failure ->
                if (failure != null) {
                    boundPort.completeExceptionally(failure)
                }
            }
        }
        val port = withTimeout(AWAIT_TIMEOUT) { boundPort.await() }
        fixtureClient = GrpcClient("127.0.0.1", port) {
            credentials = plaintext()
            clientConfig()
        }
        fixtureTestService = client.withService<TestService>()
        fixtureUnimplementedService = client.withService<UnimplementedService>()
        return port
    }

    fun shutdownServer(gracePeriod: Duration? = null) {
        shutdownRequestedByTest = true
        shutdownSignal.shutdown(gracePeriod)
    }

    suspend fun awaitServerTermination() {
        withTimeout(AWAIT_TIMEOUT) {
            assertNotNull(serving, "Call start() before waiting for server termination").await()
        }
    }

    /** Attempts every cleanup step and returns its failures, with later failures suppressed. */
    suspend fun close(testFailure: Throwable?): Throwable? {
        val cleanup = TestCleanup(stepTimeout = TEARDOWN_STEP_TIMEOUT)

        if (testFailure == null) {
            cleanup.run("check gates") {
                gates.forEach { gate ->
                    assertFalse(
                        gate.hasWaiters,
                        "A coroutine waits at the gate '${gate.name}'. Open the gate in the test.",
                    )
                }
            }
        }
        cleanup.run("open gates") { gates.forEach { it.open() } }
        if (testFailure == null && !shutdownRequestedByTest) {
            cleanup.run("check observed calls") {
                observer.calls.forEach { it.awaitClose() }
            }
        }
        if (testFailure == null) {
            cleanup.run("check server call jobs") {
                val callJobs = observer.calls.map { it.job }
                val completed = withTimeoutOrNull(AWAIT_TIMEOUT) { callJobs.joinAll() }
                if (completed == null) {
                    val incompleteCount = callJobs.count { !it.isCompleted }
                    throw AssertionError("Server call jobs still incomplete after $AWAIT_TIMEOUT ($incompleteCount)")
                }
            }
        }
        cleanup.run("stop client") {
            fixtureClient?.let {
                it.shutdownNow()
                it.awaitTermination(TEARDOWN_STEP_TIMEOUT)
            }
        }
        cleanup.run("stop server") {
            shutdownSignal.shutdown(Duration.ZERO)
            serving?.await()
        }
        serving?.cancel()
        return cleanup.failure()
    }
}
