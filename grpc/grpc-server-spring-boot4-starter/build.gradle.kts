/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinJvmCompile

plugins {
    alias(libs.plugins.conventions.jvm)
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

tasks.withType<JavaCompile>().configureEach {
    options.release = 17
}

tasks.withType<KotlinJvmCompile>().configureEach {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_17
        freeCompilerArgs = kotlin.compilerOptions.freeCompilerArgs.map { args ->
            args.map { if (it.startsWith("-Xjdk-release=")) "-Xjdk-release=17" else it }
        }
    }
}

dependencies {
    api(projects.grpc.grpcServerSpring7)

    implementation(libs.grpc.netty)
    implementation(libs.spring.boot4.autoconfigure)
    implementation(libs.spring.boot4.starter)

    testImplementation(libs.kotlin.test)
    testImplementation(libs.grpc.inprocess)
    testImplementation(libs.spring.boot4.starter.test)
    testImplementation(projects.grpc.grpcClient)
    testImplementation(projects.tests.testGrpcProtos)
}