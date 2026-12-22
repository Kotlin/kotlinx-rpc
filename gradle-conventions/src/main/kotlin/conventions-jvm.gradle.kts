/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

@file:OptIn(ExperimentalAbiValidation::class)

import compat.patrouille.configureJavaCompatibility
import compat.patrouille.configureKotlinCompatibility
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.abi.ExperimentalAbiValidation
import org.jetbrains.kotlin.gradle.tasks.KotlinJvmCompile
import util.apiWatchdogSkip
import util.configureAbiFilters
import util.enableAbiValidation
import util.other.isPublicModule
import util.other.jvmRelease
import util.other.libs
import util.targets.configureJvm

plugins {
    id("conventions-common")
    id("org.jetbrains.kotlin.jvm")
    id("org.jetbrains.kotlin.library.api-watchdog")
}

apiWatchdog {
    enabled = !apiWatchdogSkip && isPublicModule
    suggestAbiValidation = enableAbiValidation
    javaInterop {
        enabled = false
    }
}

java {
    withSourcesJar()
}

if (project.name != "gradle-plugin") {
    configureJavaCompatibility(jvmRelease)

    tasks.named<JavaCompile>("compileTestJava") {
        options.release = 17
    }

    tasks.named<KotlinJvmCompile>("compileTestKotlin") {
        compilerOptions {
            jvmTarget = JvmTarget.JVM_17
            // compat-patrouille adds `-Xjdk-release=8` to the options of all compilations.
            freeCompilerArgs = kotlin.compilerOptions.freeCompilerArgs.map { args ->
                args.map { if (it.startsWith("-Xjdk-release=")) "-Xjdk-release=17" else it }
            }
        }
    }
}

configureKotlinCompatibility(libs.versions.kotlin.min.get())

kotlin {
    explicitApi()

    if (enableAbiValidation) {
        abiValidation {
            configureAbiFilters()
        }
    }
}

configureJvm(isKmp = false)
