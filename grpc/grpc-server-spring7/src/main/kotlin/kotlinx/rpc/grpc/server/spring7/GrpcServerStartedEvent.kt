/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring7

import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyWithoutEqualsHashCodeOrToString
import org.springframework.context.ApplicationEvent

/**
 * Reports the port after the gRPC server starts.
 *
 * @param source The lifecycle that started the server.
 * @property port The port that the server listens on.
 */
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.API_DESIGN)
public class GrpcServerStartedEvent(source: Any, public val port: Int) : ApplicationEvent(source)
