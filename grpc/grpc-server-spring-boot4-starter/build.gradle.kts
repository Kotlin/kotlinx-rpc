/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

import util.useJUnit6

plugins {
    alias(libs.plugins.conventions.jvm)
}

useJUnit6()

dependencies {
    api(projects.grpc.grpcServerSpring7)

    implementation(libs.grpc.netty)
    implementation(libs.spring.boot4.autoconfigure)
    implementation(libs.spring.boot4.starter)

    testImplementation(libs.grpc.inprocess)
    testImplementation(libs.spring.boot4.starter.test)
    testImplementation(projects.grpc.grpcClient)
    testImplementation(projects.tests.testGrpcProtos)
}