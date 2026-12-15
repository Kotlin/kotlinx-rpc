/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring7

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyWithoutEqualsHashCodeOrToString
import kotlinx.rpc.RpcServer
import kotlinx.rpc.grpc.annotations.Grpc
import kotlinx.rpc.grpc.server.GrpcServer
import kotlinx.rpc.grpc.server.GrpcServerShutdownSignal
import kotlinx.rpc.internal.WithServiceDescriptor
import kotlinx.rpc.internal.utils.InternalRpcApi
import org.springframework.aop.framework.AopProxyUtils
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory
import org.springframework.context.ApplicationEventPublisher
import org.springframework.context.SmartLifecycle
import org.springframework.util.ClassUtils
import kotlin.reflect.KClass

/**
 * Starts and stops a gRPC server in a Spring application context. Server call handlers run on [Dispatchers.Default].
 */
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.API_DESIGN)
public class GrpcServerLifecycle(
    private val beanFactory: ConfigurableListableBeanFactory,
    private val customizers: List<GrpcServerCustomizer>,
    private val eventPublisher: ApplicationEventPublisher,
) : SmartLifecycle {
    private val lock: Any = Any()

    @Volatile
    private var running: Boolean = false

    @Volatile
    private var boundPort: Int = -1

    private var serverThread: Thread? = null
    private var shutdownSignal: GrpcServerShutdownSignal? = null
    private val stopCallbacks: MutableList<Runnable> = mutableListOf()

    /** The TCP port of the server. It is `-1` when the server doesn't run. */
    public val port: Int
        get() = boundPort

    override fun start(): Unit {
        val started = CompletableDeferred<Unit>()
        val signal = GrpcServerShutdownSignal()
        val thread = Thread({
            runBlocking {
                val serverContext = currentCoroutineContext()
                try {
                    withContext(Dispatchers.Default) {
                        serverDefinition().serve(signal) { server ->
                            withContext(serverContext.minusKey(Job)) {
                                synchronized(lock) {
                                    boundPort = server.port
                                    running = true
                                }
                                eventPublisher.publishEvent(
                                    GrpcServerStartedEvent(this@GrpcServerLifecycle, server.port)
                                )
                                started.complete(Unit)
                            }
                            awaitCancellation()
                        }
                    }
                } catch (cause: Throwable) {
                    val starting = started.completeExceptionally(cause)
                    if (!starting && cause !is CancellationException) {
                        System.getLogger(GrpcServerLifecycle::class.java.name).log(
                            System.Logger.Level.ERROR,
                            "The gRPC server stopped unexpectedly after startup.",
                            cause,
                        )
                    }
                } finally {
                    val callbacks = synchronized(lock) {
                        running = false
                        boundPort = -1
                        if (shutdownSignal === signal) {
                            shutdownSignal = null
                            serverThread = null
                        }
                        stopCallbacks.toList().also { stopCallbacks.clear() }
                    }
                    callbacks.forEach { it.run() }
                }
            }
        }, "kotlinx-rpc-grpc-server").apply {
            isDaemon = false
        }

        synchronized(lock) {
            if (running || serverThread != null) {
                return
            }
            shutdownSignal = signal
            serverThread = thread
        }

        try {
            thread.start()
        } catch (cause: Throwable) {
            val callbacks = synchronized(lock) {
                shutdownSignal = null
                serverThread = null
                stopCallbacks.toList().also { stopCallbacks.clear() }
            }
            started.completeExceptionally(cause)
            callbacks.forEach { it.run() }
        }

        runBlocking {
            started.await()
        }
    }

    override fun stop(): Unit {
        val thread = synchronized(lock) {
            shutdownSignal?.shutdown()
            serverThread
        }
        if (thread != null && thread !== Thread.currentThread()) {
            thread.join()
        }
    }

    override fun stop(callback: Runnable): Unit {
        val stopImmediately = synchronized(lock) {
            if (serverThread == null) {
                true
            } else {
                stopCallbacks.add(callback)
                shutdownSignal?.shutdown()
                false
            }
        }
        if (stopImmediately) {
            callback.run()
        }
    }

    override fun isRunning(): Boolean = running

    override fun isAutoStartup(): Boolean = true

    override fun getPhase(): Int = SmartLifecycle.DEFAULT_PHASE

    private fun serverDefinition() = GrpcServer {
        customizers.forEach { it.customize(this) }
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

@Grpc
private interface DiscoveredGrpcService

internal data class GrpcServiceBean(val serviceType: Class<*>, val beanName: String)

internal fun discoverGrpcServices(beanFactory: ConfigurableListableBeanFactory): List<GrpcServiceBean> {
    val services = mutableListOf<GrpcServiceBean>()
    val beanNames = linkedSetOf<String>().apply {
        addAll(beanFactory.beanDefinitionNames)
        addAll(beanFactory.singletonNames)
    }
    for (beanName in beanNames) {
        val beanType = beanFactory.getType(beanName, false) ?: continue
        val userType = ClassUtils.getUserClass(beanType)
        for (serviceType in ClassUtils.getAllInterfacesForClassAsSet(userType)) {
            if (!serviceType.isAnnotationPresent(Grpc::class.java)) {
                continue
            }
            if (!userType.isGeneratedGrpcStubFor(serviceType)) {
                services += GrpcServiceBean(serviceType, beanName)
            }
        }
    }
    return services
}

@OptIn(InternalRpcApi::class)
private fun Class<*>.isGeneratedGrpcStubFor(serviceType: Class<*>): Boolean {
    val descriptorType = serviceType.getAnnotation(WithServiceDescriptor::class.java)?.stub?.java ?: return false
    val stubType = descriptorType.enclosingClass ?: return false
    return stubType.isAssignableFrom(this)
}

private fun <@Grpc Service : Any> RpcServer.registerSpringService(
    beanFactory: ConfigurableListableBeanFactory,
    serviceBean: GrpcServiceBean,
): Unit {
    @Suppress("UNCHECKED_CAST")
    val serviceType = serviceBean.serviceType.kotlin as KClass<Service>
    registerService(serviceType) {
        @Suppress("UNCHECKED_CAST")
        beanFactory.getBean(serviceBean.beanName) as Service
    }
}