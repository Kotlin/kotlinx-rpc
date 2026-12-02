/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

import org.jetbrains.kotlin.gradle.dsl.*
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile
import util.csm.ProcessCsmTemplate
import util.kotlinVersionParsed
import java.nio.file.Path

plugins {
    java
    alias(libs.plugins.conventions.jvm)
}

// this setup – courtesy of https://github.com/demiurg906/kotlin-compiler-plugin-template/tree/master

sourceSets {
    test {
        java.srcDir("src/test-gen")
    }
}

val stagedCompilerVersion = providers.gradleProperty("kotlin.test.compiler").orNull
val testCompilerVersion = stagedCompilerVersion ?: libs.versions.kotlin.compiler.get()
val globalRootDir: String by extra

val processTestCsmTemplates = tasks.register<ProcessCsmTemplate>(
    "processTestCsmTemplates",
    testCompilerVersion,
    emptyMap<String, String>(),
    providers.provider { layout.projectDirectory.dir("src/test/templates").asFile.toPath() },
    layout.buildDirectory.dir("generated-sources/test-csm").map { it.asFile.toPath() },
)

kotlin {
    explicitApi = ExplicitApiMode.Disabled
    sourceSets.test {
        kotlin.srcDir(processTestCsmTemplates.map { it.sourcesDir })
    }
}

val testDataClasspath: Configuration by configurations.creating

val testArtifacts: Configuration by configurations.creating

if (stagedCompilerVersion != null) {
    repositories {
        maven {
            url = uri(Path.of(globalRootDir, "build", "repo"))
            content {
                includeModuleByRegex("org\\.jetbrains\\.kotlinx", "kotlinx-rpc-compiler-plugin-(cli|common|k2|backend)")
            }
        }
    }
}

dependencies {
    implementation(projects.core)
    implementation(projects.grpc.grpcCore)

    listOf<Provider<MinimalExternalModuleDependency>>(
        libs.kotlin.stdlib.asProvider(),
        libs.kotlin.stdlib.jdk8,
        libs.kotlin.reflect,
        libs.kotlin.test.asProvider(),
        libs.kotlin.script.runtime,
        libs.kotlin.annotations.jvm,
    ).forEach { artifact ->
        if (stagedCompilerVersion == null) {
            testArtifacts(artifact)
        } else {
            testArtifacts("${artifact.get().module}:$testCompilerVersion")
        }
    }

    // uncomment when serialization is needed for testing again
//    whenForIde {
//        testImplementation(libs.serialization.plugin.forIde) {
//            isTransitive = false
//        }
//    } otherwise {
//        testImplementation(libs.serialization.plugin)
//    }
//
//    testDataClasspath(libs.serialization.core)

    listOf(
        libs.compiler.plugin.common,
        libs.compiler.plugin.backend,
        libs.compiler.plugin.k2,
        libs.compiler.plugin.cli,
    ).forEach { plugin ->
        if (stagedCompilerVersion == null) {
            testImplementation(plugin)
        } else {
            val module = plugin.get().module
            testImplementation("${module.group}:kotlinx-rpc-${module.name}:$testCompilerVersion-${libs.versions.kotlinx.rpc.get()}")
        }
    }

    testImplementation("${libs.kotlin.reflect.get().module}:$testCompilerVersion")
    testImplementation("${libs.kotlin.compiler.asProvider().get().module}:$testCompilerVersion")
    testImplementation("${libs.kotlin.compiler.test.framework.get().module}:$testCompilerVersion")

    testImplementation(libs.junit4)

    testImplementation(platform(libs.junit5.bom))
    testImplementation(libs.junit5.jupiter)
    testImplementation(libs.junit5.platform.commons)
    testImplementation(libs.junit5.platform.launcher)
    testImplementation(libs.junit5.platform.runner)
    testImplementation(libs.junit5.platform.suite.api)

    testDataClasspath(projects.utils)
    testDataClasspath(projects.grpc.grpcMarshaller)
    testDataClasspath(projects.grpc.grpcCore)
    testDataClasspath(projects.protobuf.protobufLite)
    testDataClasspath(projects.tests.compilerPluginTests.compilerPluginProtos)
    testDataClasspath(libs.kotlinx.io.core)
    testDataClasspath(libs.coroutines.core)
}

val testWorkspace = layout.buildDirectory.dir("test-workspaces/$testCompilerVersion")
val prepareCompilerTestData by tasks.registering(Sync::class) {
    into(testWorkspace)
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
    into("src/testData") {
        val compilerVersion = testCompilerVersion.kotlinVersionParsed()
        if (!compilerVersion.isAtLeast(2, 4)) {
            from("src/testDataVersions/2.3")
        }
        from("src/testData")
        if (!compilerVersion.isAtLeast(2, 4, 20)) {
            rename("(.*)\\.ir\\.txt", "$1.fir.ir.txt")
        }
    }
}

val updateTestData = (project.findProperty("kotlin.test.update.test.data") as? String) ?: "false"

tasks.test {
    val testJar = tasks.jar
    dependsOn(testJar)
    dependsOn(project(":core").tasks.getByName("jvmJar"))
    dependsOn(project(":utils").tasks.getByName("jvmJar"))
    dependsOn(project(":krpc:krpc-core").tasks.getByName("jvmJar"))
    dependsOn(project(":protobuf:protobuf-lite").tasks.getByName("jvmJar"))
    dependsOn(project(":tests:compiler-plugin-tests:compiler-plugin-protos").tasks.getByName("jvmJar"))
    if (stagedCompilerVersion == null) {
        dependsOn("generateTests")
    } else {
        dependsOn(prepareCompilerTestData)
        workingDir(testWorkspace)
        inputs.dir(prepareCompilerTestData.map { it.destinationDir })
            .ignoreEmptyDirectories()
            .withPathSensitivity(PathSensitivity.RELATIVE)
    }

    inputs.dir("src/testData")
        .ignoreEmptyDirectories()
        .normalizeLineEndings()
        .withPathSensitivity(PathSensitivity.RELATIVE)

    useJUnitPlatform()

    systemProperty("idea.ignore.disabled.plugins", "true")
    systemProperty("idea.home.path", rootDir)

    systemPropertyLogged("kotlinx.rpc.globalRootDir", globalRootDir)
    systemPropertyLogged("kotlinx.rpc.test.jar", testJar.get().archiveFile.get().asFile)
    systemPropertyLogged("kotlin.test.update.test.data", updateTestData)

    setJarPathAsProperty("org.jetbrains.kotlin.test.kotlin-stdlib", "kotlin-stdlib")
    setJarPathAsProperty("org.jetbrains.kotlin.test.kotlin-stdlib-jdk8", "kotlin-stdlib-jdk8")
    setJarPathAsProperty("org.jetbrains.kotlin.test.kotlin-reflect", "kotlin-reflect")
    setJarPathAsProperty("org.jetbrains.kotlin.test.kotlin-test", "kotlin-test")
    setJarPathAsProperty("org.jetbrains.kotlin.test.kotlin-script-runtime", "kotlin-script-runtime")
    setJarPathAsProperty("org.jetbrains.kotlin.test.kotlin-annotations-jvm", "kotlin-annotations-jvm")

    systemPropertyLogged(
        name = "kotlinx.rpc.test.data.classpath.dependencies",
        value = testDataClasspath.files.joinToString(File.pathSeparator) { it.absolutePath },
    )
}

tasks.withType<KotlinCompile>().configureEach {
    compilerOptions {
        optIn.add("org.jetbrains.kotlin.compiler.plugin.ExperimentalCompilerApi")
        optIn.add("org.jetbrains.kotlin.ir.symbols.UnsafeDuringIrConstructionAPI")
    }
}

val generateTests = tasks.register<JavaExec>("generateTests") {
    classpath = sourceSets.test.get().runtimeClasspath
    mainClass.set("kotlinx.rpc.codegen.test.GenerateTestsKt")
}

val isCI = System.getenv("TEAMCITY_VERSION") != null || System.getenv("GITHUB_ACTIONS") != null

tasks.named<KotlinCompile>("compileTestKotlin").configure {
    if (!isCI && stagedCompilerVersion == null) {
        finalizedBy(generateTests)
    }
}

fun Test.setJarPathAsProperty(
    propName: String,
    jarName: String,
) {
    val includedRegex = "$jarName-\\d.*jar".toRegex()

    val path = testArtifacts
        .files
        .firstOrNull { includedRegex.matches(it.name) }
        ?: run {
            logger.warn("Can't find $jarName in testRuntimeClasspath configuration")
            return
        }

    systemPropertyLogged(propName, path)
}

fun Test.systemPropertyLogged(name: String, value: Any) {
    logger.info("Setting test prop $name=$value")
    systemProperty(name, value)
}
