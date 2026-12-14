/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

import org.jetbrains.kotlin.gradle.dsl.KotlinCommonCompilerOptions
import org.jetbrains.kotlin.gradle.dsl.KotlinProjectExtension
import org.jetbrains.kotlin.gradle.dsl.KotlinVersion
import util.withKotlinJvmExtension
import util.withKotlinKmpExtension

val protobufOnlyTestProjects = setOf(
    ":tests:compiler-plugin-test-libs:compiler-plugin-protos",
    ":tests:protobuf-conformance",
    ":tests:protobuf-unittest",
    ":tests:test-protos",
)

fun KotlinProjectExtension.optInForRpcApi() {
    if (project.path.startsWith(":protobuf:") || project.path in protobufOnlyTestProjects) {
        return
    }

    // The opt-in markers are declared in the `:utils` project. Included builds, such as gradle-plugin,
    // don't have this project.
    if (rootProject.findProject(":utils") == null) {
        return
    }

    sourceSets.all {
        languageSettings.optIn("kotlinx.rpc.internal.utils.InternalRpcApi")
        languageSettings.optIn("kotlinx.rpc.internal.utils.ExperimentalRpcApi")
        languageSettings.optIn("kotlinx.rpc.internal.utils.InternalForSubclassingRpcApi")
    }
}

/**
 * Set the compatibility mode to the lower supported language version.
 *
 * This should be lined up with the minimal supported compiler plugin version.
 *
 * We update the language version only for the 'main' sources sets.
 * This makes our tests execute against the latest compiler plugin version (for example, with K2 instead of K1).
 */
fun KotlinCommonCompilerOptions.setProjectLanguageVersion() {
    languageVersion.set(KotlinVersion.KOTLIN_2_3)
    apiVersion.set(KotlinVersion.KOTLIN_2_3)
}

withKotlinJvmExtension {
    optInForRpcApi()
}

withKotlinKmpExtension {
    optInForRpcApi()

    // We don't use `compat-patrouille` here because it sets stdlib version, and that breaks WASM tests.
    compilerOptions.setProjectLanguageVersion()
}
