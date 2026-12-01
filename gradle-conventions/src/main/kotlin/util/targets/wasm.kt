/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package util.targets

import org.gradle.kotlin.dsl.invoke
import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.plugin.KotlinTarget
import org.jetbrains.kotlin.gradle.targets.js.dsl.KotlinWasmWasiTargetDsl
import util.kmp
import util.other.libs
import util.setPublicArtifactId

@OptIn(ExperimentalWasmDsl::class)
fun KmpConfig.configureWasm() {
    fun KotlinTarget.configurePublication() {
        mavenPublication {
            setPublicArtifactId(project)
        }
    }

    kmp {
        if (wasmJs) {
            wasmJs {
                configureJsAndWasmJsTasks()

                if (!kotlinMasterBuild) {
                    browser()
                }

                nodejs()
                if (wasmJsD8) {
                    // this platform needs some care KRPC-210
//                    d8()
                }

                binaries.library()
            }.configurePublication()

            sourceSets {
                wasmJsMain {
                    dependencies {
                        implementation(libs.kotlinx.browser)
                    }
                }

                wasmJsTest {
                    puppeteer(libs.versions.puppeteer.get())
                }
            }
        }

        if (wasmWasi) {
            wasmWasi {
                if (kotlinVersion >= KotlinVersion(2, 5, 20)) {
                    // The 2.5.20 Kotlin Gradle plugin deprecates nodejs().
                    // Kotlin Gradle plugin <2.4.20 don't have wasmtime(), so we use reflection to avoid
                    // compilation issues for those versions.
                    KotlinWasmWasiTargetDsl::class.java.getMethod("wasmtime").invoke(this)
                } else {
                    nodejs()
                }

                binaries.library()
            }.configurePublication()
        }
    }
}
