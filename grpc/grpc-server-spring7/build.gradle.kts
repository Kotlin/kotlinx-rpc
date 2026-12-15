/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

import util.useJUnit6

plugins {
    alias(libs.plugins.conventions.jvm)
    alias(libs.plugins.kotlinx.rpc)
}

useJUnit6()

dependencies {
    api(projects.grpc.grpcServer)
    api(libs.spring7.context)

    implementation(libs.kotlin.reflect)
    implementation(libs.coroutines.core)

    testImplementation(libs.grpc.netty)
    testImplementation(libs.spring7.test)
    testImplementation(projects.grpc.grpcClient)
    testImplementation(projects.tests.testGrpcProtos)
}