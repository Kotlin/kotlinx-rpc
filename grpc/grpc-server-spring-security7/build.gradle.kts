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
    api(projects.grpc.grpcServerSpring7)
    api(libs.spring.security7.core)

    implementation(libs.coroutines.core)
    compileOnly(libs.coroutines.reactor)
    compileOnly(libs.reactor.core)
    compileOnly(libs.spring.security7.oauth2.resource.server)

    testImplementation(libs.coroutines.reactor)
    testImplementation(libs.grpc.netty)
    testImplementation(libs.reactor.core)
    testImplementation(libs.spring.security7.config)
    testImplementation(libs.spring.security7.oauth2.jose)
    testImplementation(libs.spring.security7.oauth2.resource.server)
    testImplementation(libs.spring7.test)
    testImplementation(projects.grpc.grpcClient)
    testImplementation(projects.tests.testGrpcProtos)
}
