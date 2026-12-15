/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package util

import org.gradle.api.Project
import org.gradle.api.tasks.testing.Test
import org.gradle.kotlin.dsl.withType
import util.other.libs

fun Project.useJUnit6() {
    val junit6 = libs
    dependencies.add("testImplementation", dependencies.platform(junit6.junit6.bom))
    dependencies.add("testImplementation", junit6.kotlin.test.junit5)
    dependencies.add("testImplementation", junit6.junit6.jupiter)
    dependencies.add("testRuntimeOnly", junit6.junit6.platform.launcher)
    tasks.withType<Test>().configureEach {
        useJUnitPlatform()
    }
}