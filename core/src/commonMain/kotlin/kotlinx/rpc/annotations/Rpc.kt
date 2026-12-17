/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.annotations

/**
 * The old annotation of an RPC service interface.
 *
 * The compiler plugin doesn't generate code for interfaces with this annotation.
 * Use `@Krpc` for a kRPC service and `@Grpc` for a gRPC service.
 */
@Deprecated(
    "The compiler plugin doesn't generate code for @Rpc. " +
            "Use @Krpc for a kRPC service and @Grpc for a gRPC service. " +
            "@Rpc will be removed in a later release.",
    ReplaceWith("Krpc", "kotlinx.rpc.krpc.annotations.Krpc"),
    level = DeprecationLevel.ERROR,
)
@Target(AnnotationTarget.CLASS, AnnotationTarget.ANNOTATION_CLASS, AnnotationTarget.TYPE_PARAMETER)
public annotation class Rpc
