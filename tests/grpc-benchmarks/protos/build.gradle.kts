/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

@file:OptIn(InternalRpcApi::class, ExperimentalKotlinGradlePluginApi::class)

import kotlinx.rpc.internal.InternalRpcApi
import kotlinx.rpc.internal.configureLocalProtocGenDevelopmentDependency
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.ExplicitApiMode

plugins {
    alias(libs.plugins.conventions.kmp)
    alias(libs.plugins.kotlinx.rpc)
}

kotlin {
    sourceSets {
        commonMain {
            dependencies {
                api(projects.grpc.grpcCore)
                api(projects.grpc.grpcMarshallerProtobuf)
                api(projects.protobuf.protobuf)
            }
        }
    }

    explicitApi = ExplicitApiMode.Disabled
}

configureLocalProtocGenDevelopmentDependency("Main")
