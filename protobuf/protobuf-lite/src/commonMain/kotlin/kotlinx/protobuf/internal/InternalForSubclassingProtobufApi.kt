/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.protobuf.internal

/** Opt-in marker for subclassing types whose implementations the Protobuf runtime or generator provides. */
@Target(AnnotationTarget.CLASS)
@RequiresOptIn(
    message = "This Protobuf type is reserved for implementations provided by the runtime or code generator. " +
        "The runtime may rely on behavior specific to those implementations. " +
        "If you need to implement or extend this type, describe your use case at " +
        "https://github.com/Kotlin/kotlinx-rpc/issues/new?template=feature_request.md",
    level = RequiresOptIn.Level.ERROR,
)
public annotation class InternalForSubclassingProtobufApi
