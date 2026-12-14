/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

@file:OptIn(InternalRpcApi::class)

import kotlinx.rpc.internal.InternalRpcApi
import kotlinx.rpc.internal.configureLocalProtocGenDevelopmentDependency

plugins {
    alias(libs.plugins.conventions.kmp)
    alias(libs.plugins.kotlinx.rpc)
}

kotlin {
    sourceSets {
        commonMain {
            dependencies {
                api(projects.grpc.grpcServer)
                api(libs.ktor.server.core)
            }
        }

        commonTest {
            dependencies {
                implementation(kotlin("test"))
                implementation(projects.protobuf.protobufLite)
                implementation(projects.grpc.grpcClient)
                implementation(projects.grpc.grpcMarshallerProtobuf)
                implementation(projects.grpc.grpcKtorServer)

                implementation(libs.ktor.server.core)
                implementation(libs.ktor.server.test.host)
            }
        }

        jvmTest {
            dependencies {
                implementation(libs.coroutines.test)
                implementation(libs.grpc.netty)

                runtimeOnly(libs.logback.classic)
            }
        }
    }
}

configureLocalProtocGenDevelopmentDependency()
