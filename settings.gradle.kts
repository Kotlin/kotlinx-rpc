/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

rootProject.name = "kotlinx-rpc"

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
    includeBuild("gradle-conventions-settings")
    includeBuild("gradle-conventions")

    includeBuild("gradle-plugin")

    // The repositories for the settings plugins and for the projects. They follow `kotlinx.rpc.useProxyRepositories`.
    // The `conventions-repositories` plugin runs the same script, so the `plugins` block doesn't apply it.
    apply(from = "gradle-conventions-settings/src/main/kotlin/conventions-repositories.settings.gradle.kts")
}

plugins {
    id("conventions-version-resolution")
    id("conventions-develocity")
    id("krpc-compat-tests")
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

dependencyResolutionManagement {
    includeBuild("compiler-plugin")
    includeBuild("dokka-plugin")
    includeBuild("protoc-gen")
    includeBuild("gradle-plugin")
    // The tests of the compiler plugin depend on projects of this build.
    // An included build resolves them only when this build includes itself.
    includeBuild(".")
}

include(":protobuf")
includePublic(":protobuf:protobuf-lite")
includePublic(":protobuf:protobuf-wkt")
includePublic(":protobuf:protobuf")

include(":grpc")
includePublic(":grpc:grpc-core")
includePublic(":grpc:grpc-client")
includePublic(":grpc:grpc-server")
includePublic(":grpc:grpc-ktor-server")
includePublic(":grpc:grpc-server-spring7")
includePublic(":grpc:grpc-server-spring-boot4-starter")
includePublic(":grpc:grpc-server-spring-security7")
includePublic(":grpc:grpc-server-spring-boot4-security-starter")
includePublic(":grpc:grpc-marshaller")
includePublic(":grpc:grpc-marshaller-kotlinx-serialization")

includePublic(":bom")

includePublic(":utils")

includePublic(":core")

include(":krpc")
includePublic(":krpc:krpc-core")
includePublic(":krpc:krpc-client")
includePublic(":krpc:krpc-server")
includePublic(":krpc:krpc-logging")
include(":krpc:krpc-test")

include(":krpc:krpc-serialization")
includePublic(":krpc:krpc-serialization:krpc-serialization-core")
includePublic(":krpc:krpc-serialization:krpc-serialization-json")
includePublic(":krpc:krpc-serialization:krpc-serialization-cbor")
includePublic(":krpc:krpc-serialization:krpc-serialization-protobuf")

include(":krpc:krpc-ktor")
includePublic(":krpc:krpc-ktor:krpc-ktor-core")
includePublic(":krpc:krpc-ktor:krpc-ktor-server")
includePublic(":krpc:krpc-ktor:krpc-ktor-client")

include(":tests")
include(":tests:test-utils")
include(":tests:krpc-compatibility-tests")
include(":tests:krpc-protocol-compatibility-tests")
include(":tests:krpc-protocol-compatibility-tests:test-api")
include(":tests:test-protos")
include(":tests:test-grpc-protos")
include(":tests:grpc-test-server")
include(":tests:grpc-benchmarks")
include(":tests:grpc-benchmarks:protos")
include(":tests:grpc-benchmarks:kotlinx-rpc-client")
include(":tests:protobuf-benchmarks")
val onWindows = providers.systemProperty("os.name").get().contains("Windows", ignoreCase = true)
if (!onWindows) {
    // The protobuf-conformance configuration doesn't support windows, so we exclude it on Windows.
    include(":tests:protobuf-conformance")
}

include(":tests:protobuf-unittest")
include(":tests:protobuf-playground")

include(":tests:compiler-plugin-test-libs")
include(":tests:compiler-plugin-test-libs:compiler-plugin-protos")

include(":tests:functional-test-repository")

include(":jpms-check")
