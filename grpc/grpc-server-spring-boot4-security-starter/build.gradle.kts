/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

import util.useJUnit6

plugins {
    alias(libs.plugins.conventions.jvm)
}

useJUnit6()

dependencies {
    api(projects.grpc.grpcServerSpringBoot4Starter)
    api(projects.grpc.grpcServerSpringSecurity7)
    api(libs.spring.security7.config)

    implementation(libs.spring.boot4.autoconfigure)
    implementation(libs.spring.boot4.starter)
    compileOnly(libs.spring.security7.oauth2.jose)
    compileOnly(libs.spring.security7.oauth2.resource.server)

    testImplementation(libs.grpc.inprocess)
    testImplementation(libs.spring.boot4.starter.test)
    testImplementation(libs.spring.security7.oauth2.jose)
    testImplementation(libs.spring.security7.oauth2.resource.server)
    testImplementation(projects.grpc.grpcClient)
    testImplementation(projects.tests.testGrpcProtos)
}
