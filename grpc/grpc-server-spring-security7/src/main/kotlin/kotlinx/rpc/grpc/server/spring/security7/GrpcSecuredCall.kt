/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.grpc.server.spring.security7

import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyWithoutEqualsHashCodeOrToString
import kotlinx.rpc.grpc.GrpcMetadata

/** The gRPC call that a [GrpcAuthenticationExtractor] or a call rule gets. */
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.API_DESIGN)
public class GrpcSecuredCall(
    /** The full gRPC method name in the form `package.Service/Method`. */
    public val fullMethodName: String,
    /** The request headers of the call. */
    public val requestHeaders: GrpcMetadata,
) {
    /** The full gRPC service name in the form `package.Service`. */
    public val serviceName: String
        get() = fullMethodName.substringBeforeLast('/', missingDelimiterValue = "")
}
