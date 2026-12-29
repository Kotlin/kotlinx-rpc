/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring7

import kotlinx.coroutines.*
import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyWithoutEqualsHashCodeOrToString
import kotlinx.rpc.RpcServiceRegistry
import kotlinx.rpc.grpc.GrpcProtocol
import kotlinx.rpc.grpc.GrpcService
import kotlinx.rpc.grpc.annotations.Grpc
import kotlinx.rpc.grpc.server.GrpcServer
import kotlinx.rpc.grpc.server.GrpcServerShutdownSignal
import org.apache.commons.logging.Log
import org.apache.commons.logging.LogFactory
import org.springframework.aop.framework.AopProxyUtils
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory
import org.springframework.context.ApplicationEventPublisher
import org.springframework.context.SmartLifecycle
import java.lang.Runnable
import java.util.concurrent.Executors
import java.util.concurrent.atomic.AtomicReference
import kotlin.reflect.KClass

/**
 * Starts and stops a gRPC server in a Spring application context. Server call handlers run on [dispatcher].
 * When using the Spring Boot Starter this is [Dispatchers.Default] unless overridden.
 */
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.API_DESIGN)
public class GrpcServerLifecycle(
    private val beanFactory: ConfigurableListableBeanFactory,
    private val customizers: List<GrpcServerCustomizer>,
    private val dispatcher: CoroutineDispatcher = Dispatchers.Default,
    private val eventPublisher: ApplicationEventPublisher,
) : SmartLifecycle {
    private class ServerRun(
        // Represents the lifetime of the entire lifecycle, not only the server.
        // Only completes once both, the server and start() finish.
        // It guards against a start() while the previous start wasn't finished yet.
        val lifetime: CompletableJob,
        // The job of the server's `serve` itself.
        // It's completion marks the complete shutdown of the gRPC server.
        val serving: Job,
        // The binding signal during startup. If startup completes, it is completed with the bound port.
        // If startup failed, it is completed with an exception.
        val boundPort: CompletableDeferred<Int>,
        // The server's shutdown signal to trigger a shutdown on `stop()`.
        // We use it in favor of `serving.cancel()` to preserve exceptions during shutdown.
        val shutdownSignal: GrpcServerShutdownSignal,
    ) {
        fun requestStop(): Job {
            // If startup already completed, this is a no-op.
            boundPort.completeExceptionally(stoppedBeforeStartup())
            shutdownSignal.shutdown()
            return serving
        }
    }

    private val logger: Log = LogFactory.getLog(GrpcServerLifecycle::class.java)
    private val latestRun = AtomicReference<ServerRun?>(null)

    // Binds the serving job to its dispatched coroutines and threads.
    // This prevents joining serving in stop() from a thread that originates from serving itself,
    // which would cause a deadlock.
    private val servingJobOfCurrentThread = ThreadLocal<Job?>()

    /** The TCP port of the server. It is `-1` when the server doesn't run. */
    @OptIn(ExperimentalCoroutinesApi::class)
    public val port: Int
        get() {
            val run = latestRun.get() ?: return -1
            val bound = run.boundPort.isCompleted && !run.boundPort.isCancelled
            return if (bound && !run.serving.isCompleted) {
                run.boundPort.getCompleted()
            } else {
                -1
            }
        }

    override fun start() {
        val previous = latestRun.get()
        if (previous?.lifetime?.isCompleted == false) {
            return
        }
        val run = createRun()
        if (!latestRun.compareAndSet(previous, run)) {
            run.lifetime.cancel()
            return
        }

        try {
            run.serving.start()
            val port = runBlocking { run.boundPort.await() }
            logger.info("The gRPC server started on port $port.")
            eventPublisher.publishEvent(GrpcServerStartedEvent(this, port))
        } catch (cause: Throwable) {
            run.requestStop()
            runBlocking { run.serving.join() }
            throw cause
        } finally {
            // Triggers completion, but will only complete once the `serving` job completes.
            run.lifetime.complete()
        }
    }

    override fun stop() {
        val serving = requestStop() ?: return
        if (servingJobOfCurrentThread.get() !== serving) {
            runBlocking { serving.join() }
        }
    }

    override fun stop(callback: Runnable) {
        val serving = requestStop()
        if (serving == null) {
            callback.run()
        } else {
            serving.invokeOnCompletion { callback.run() }
        }
    }

    override fun isRunning(): Boolean = port >= 0

    override fun isAutoStartup(): Boolean = true

    override fun getPhase(): Int = SmartLifecycle.DEFAULT_PHASE

    private fun requestStop(): Job? = latestRun.get()?.requestStop()

    private fun createRun(): ServerRun {
        val lifetime = SupervisorJob()
        val boundPort = CompletableDeferred<Int>()
        val shutdownSignal = GrpcServerShutdownSignal()
        val serverDefinition = serverDefinition()

        val serverThread = Executors.newSingleThreadExecutor { task ->
            Thread(task, "kotlinx-rpc-grpc-server").apply { isDaemon = false }
        }.asCoroutineDispatcher()

        val serving = CoroutineScope(serverThread + lifetime).async(start = CoroutineStart.LAZY) {
            withContext(dispatcher + servingJobOfCurrentThread.asContextElement(coroutineContext.job)) {
                serverDefinition.serve(shutdownSignal) { server ->
                    if (boundPort.complete(server.port)) {
                        awaitCancellation()
                    }
                }
            }
        }

        serving.invokeOnCompletion { cause ->
            serverThread.close()
            boundPort.completeExceptionally(cause.asStartupFailure())
            if (!boundPort.isCancelled) {
                logTermination(cause)
            }
        }
        return ServerRun(lifetime, serving, boundPort, shutdownSignal)
    }

    private fun logTermination(cause: Throwable?) {
        if (cause == null) {
            logger.info("The gRPC server stopped.")
        } else {
            logger.error("The gRPC server failed after startup.", cause)
        }
    }

    private fun serverDefinition() = GrpcServer {
        configuration {
            customizers.forEach {
                with(it) {
                    this@configuration.customize()
                }
            }
        }

        val servicesByType = linkedMapOf<Class<*>, GrpcServiceBean>()
        for (service in discoverGrpcServices(beanFactory)) {
            val serviceInstance = beanFactory.getBean(service.beanName)
            val targetClass = AopProxyUtils.ultimateTargetClass(serviceInstance)
            if (targetClass.isGeneratedGrpcStubFor(service.serviceType)) {
                continue
            }
            val existing = servicesByType.putIfAbsent(service.serviceType, service)
            if (existing != null) {
                throw GrpcServerDiscoveryException(
                    "Beans '${existing.beanName}' and '${service.beanName}' both implement @Grpc service " +
                        "${service.serviceType.name}. Keep one bean for this service."
                )
            }
        }
        services {
            servicesByType.values.forEach { service ->
                registerSpringService<DiscoveredGrpcService>(beanFactory, service)
            }
        }
    }
}

private fun stoppedBeforeStartup(): GrpcServerStartupException = GrpcServerStartupException(
    "The gRPC server received a stop request before its startup finished, so it didn't start."
)

private fun Throwable?.asStartupFailure(): Throwable = when (this) {
    null, is CancellationException -> stoppedBeforeStartup()
    else -> this
}

@Grpc
private interface DiscoveredGrpcService

internal data class GrpcServiceBean(val serviceType: Class<*>, val beanName: String)

private fun <Service : GrpcService<Service>> RpcServiceRegistry<GrpcProtocol>.registerSpringService(
    beanFactory: ConfigurableListableBeanFactory,
    serviceBean: GrpcServiceBean,
) {
    @Suppress("UNCHECKED_CAST")
    val serviceType = serviceBean.serviceType.kotlin as KClass<Service>
    registerService(serviceType) {
        @Suppress("UNCHECKED_CAST")
        beanFactory.getBean(serviceBean.beanName) as Service
    }
}
