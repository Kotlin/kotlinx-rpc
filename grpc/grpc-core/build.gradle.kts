/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */
import util.grpc.withGrpcClientTestServer
import util.optInForInternalProtobufApi

plugins {
    alias(libs.plugins.conventions.kmp)
    alias(libs.plugins.kotlinx.rpc)
    alias(libs.plugins.atomicfu)
    alias(libs.plugins.serialization) // for tests
}

// KXRPC-677: SwiftPM metadata from the grpc-client test dependency (via commonTest) is not discovered
// through Apple main compilations, so every Apple target's test compilation needs this manual wiring.
val appleTestSwiftPMMetadata = configurations.dependencyScope("appleTestSwiftPMMetadata")
dependencies {
    appleTestSwiftPMMetadata(projects.grpc.grpcClient)
}
configurations.matching { it.name == "swiftPMDependenciesMetadataClasspath" }.configureEach {
    extendsFrom(appleTestSwiftPMMetadata)
}

kotlin {
    compilerOptions {
        freeCompilerArgs.add("-Xexpect-actual-classes")
    }

    sourceSets {
        commonMain {
            dependencies {
                api(projects.core)
                api(projects.utils)
                api(libs.coroutines.core)
                api(projects.grpc.grpcMarshaller)
                api(libs.kotlinx.io.core)

                implementation(libs.atomicfu)
            }
        }

        commonTest {
            dependencies {
                implementation(libs.kotlin.test)
                implementation(libs.coroutines.test)
                implementation(libs.atomicfu)
                implementation(libs.serialization.json)

                implementation(projects.grpc.grpcMarshallerKotlinxSerialization)
                implementation(projects.grpc.grpcMarshallerProtobuf)
                implementation(projects.protobuf.protobufLite)
                implementation(projects.grpc.grpcClient)
                implementation(projects.tests.testGrpcProtos)
                implementation(projects.tests.testUtils)
            }
        }

        jvmMain {
            dependencies {
                api(libs.grpc.api)
                api(libs.grpc.util)
                api(libs.grpc.stub)
            }
        }

        jvmTest {
            optInForInternalProtobufApi()
            dependencies {
                implementation(projects.grpc.grpcServer)
                implementation(libs.grpc.core)
                implementation(libs.grpc.netty)
            }
        }
    }


    // configures linkReleaseTest task to build and link the test binary in RELEASE mode.
    // this can be useful for performance analysis.
    targets.withType<org.jetbrains.kotlin.gradle.plugin.mpp.KotlinNativeTarget>().configureEach {
        binaries {
            test(
                buildTypes = listOf(
                    org.jetbrains.kotlin.gradle.plugin.mpp.NativeBuildType.RELEASE
                )
            )
        }
    }
}

tasks.withType<AbstractTestTask>().configureEach {
    withGrpcClientTestServer()
}
