/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.jpa)
    alias(libs.plugins.kotlin.spring)
    alias(libs.plugins.kotlinx.rpc)
    alias(libs.plugins.spring.boot4)
}

group = "kotlinx.rpc.sample"
version = "0.0.1"

repositories {
    maven { url = uri("../../build/repo") }
    mavenCentral()
}

kotlin {
    jvmToolchain(17)
}

allOpen {
    annotation("jakarta.persistence.Entity")
}

dependencies {
    implementation(libs.kotlinx.rpc.protobuf)
    implementation(libs.kotlinx.rpc.grpc.server.spring.boot4.security.starter)
    implementation(libs.spring.boot4.starter.data.jpa)
    implementation(libs.spring.boot4.starter.security)
    runtimeOnly(libs.h2)
}

rpc {
    protoc()
}

springBoot {
    mainClass.set("kotlinx.rpc.sample.spring.security.jpa.ApplicationKt")
}