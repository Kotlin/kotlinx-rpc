/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

import util.optInForInternalProtobufApi

plugins {
    alias(libs.plugins.conventions.kmp)
}

kotlin {
    sourceSets {
        all { optInForInternalProtobufApi() }

        commonMain {
            dependencies {
                api(projects.grpc.grpcMarshaller)
                api(projects.protobuf.protobufLite)
            }
        }
        commonTest {
            dependencies {
                implementation(libs.kotlin.test)
                implementation(projects.tests.testProtos)
            }
        }
    }
}
