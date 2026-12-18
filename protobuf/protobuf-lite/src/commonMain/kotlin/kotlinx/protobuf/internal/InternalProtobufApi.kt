/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.protobuf.internal

import kotlinx.library.watchdog.InternalAnnotationMarker

/** Marks Protobuf API that has no compatibility guarantees. */
@RequiresOptIn(
    message = "This is internal kotlinx.protobuf API with no compatibility guarantees.",
    level = RequiresOptIn.Level.ERROR,
)
@Target(
    AnnotationTarget.CLASS,
    AnnotationTarget.FUNCTION,
    AnnotationTarget.TYPEALIAS,
    AnnotationTarget.PROPERTY,
    AnnotationTarget.CONSTRUCTOR,
)
@InternalAnnotationMarker
public annotation class InternalProtobufApi
