/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

@file:Suppress("PropertyName")

import org.jetbrains.kotlin.buildtools.api.ExperimentalBuildToolsApi
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.ExplicitApiMode
import org.jetbrains.kotlin.gradle.dsl.KotlinVersion

plugins {
    alias(libs.plugins.conventions.jvm)
    alias(libs.plugins.atomicfu)
}

configurations.implementation {
    exclude(group = "org.jetbrains.kotlinx", module = "library-api-watchdog-plugin-annotations")
}

dependencies {
    compileOnly(libs.atomicfu)
    compileOnly(libs.coroutines.core)
}

kotlin {
    @OptIn(ExperimentalBuildToolsApi::class, ExperimentalKotlinGradlePluginApi::class)
    // THIS IS AUTO-GENERATED, DON'T MODIFY, BEGIN
    compilerVersion.set("2.2.0")
    coreLibrariesVersion = "2.2.0"
    // END

    explicitApi = ExplicitApiMode.Disabled

    // The Kotlin 2.2.0 compiler marks its output as pre-release for a language version above 2.2,
    // and the old library versions can't read such classes.
    compilerOptions {
        languageVersion = KotlinVersion.KOTLIN_2_2
        apiVersion = KotlinVersion.KOTLIN_2_2
    }
}

tasks.test {
    useJUnitPlatform()
}
