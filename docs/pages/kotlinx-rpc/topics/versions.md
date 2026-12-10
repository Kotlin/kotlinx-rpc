<!-- Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license. -->

# Versions

As `kotlinx.rpc` uses Kotlin compiler plugin,
we rely on internal functionality that may change over time with any new Kotlin version.
To prevent the library from breaking with an incompatible Kotlin version,
the code generation artifact has a separate build of its code for each supported Kotlin version.

We provide core version updates for all stable versions of <control>up to the last three</control>
major Kotlin releases.
So if the last stable Kotlin version is `%kotlin-version%`, as at the time of writing this guide,
the following versions of Kotlin are supported:

- 2.3.0, 2.3.10, 2.3.20, 2.3.21
- 2.4.0, 2.4.10, 2.4.20, 2.4.21

Our code generation will support these versions (See more on [code generation artifacts](#code-generation-artifacts)).
Runtime artifacts are configured with
[`language-version` and `api-version` parameters](https://kotlinlang.org/docs/compatibility-modes.html)
for the oldest supported minor version of Kotlin.

> The `kotlinx-rpc` library is currently <b>not stable</b>.
> As a result, we cannot guarantee compatibility with all Kotlin versions for our runtime dependencies at this
> time.
> However, we are committed to maintaining compatibility as much as possible.
> It is in our plans to ensure that all runtime dependencies are compatible with all supported Kotlin versions by
> the time of the stable release.
>
{style="warning"}

## Project configuration {id="project-configuration"}

To simplify project configuration, our [](plugins.md)
is able to set proper runtime dependencies versions automatically based
on the project's Kotlin version and the Gradle plugin version
which is used as a core library version.

```kotlin
plugins {
    // project's Kotlin plugin
    kotlin("jvm") version "%kotlin-version%"
    // kotlinx.rpc plugin
    id("org.jetbrains.kotlinx.rpc.plugin") version "%kotlinx-rpc-version%"
}

dependencies {
    // for kotlinx.rpc runtime dependencies,
    //  Gradle plugin sets version %kotlinx-rpc-version%
    implementation("org.jetbrains.kotlinx:kotlinx-rpc-krpc-client")
    implementation("org.jetbrains.kotlinx:kotlinx-rpc-krpc-server")
}
```

## Code generation artifacts {id="code-generation-artifacts"}

The compiler plugin is one artifact for all supported Kotlin versions.
It selects the code for the Kotlin version of the project.
For example, if a project has this setup:

```kotlin
plugins {
    kotlin("jvm") version "%kotlin-version%"
    id("org.jetbrains.kotlinx.rpc.plugin") version "%kotlinx-rpc-version%"
}
```

Our Gradle plugin adds this dependency to all applicable configurations:

```
org.jetbrains.kotlinx:kotlinx-rpc-compiler-plugin:%kotlinx-rpc-version%
```

The Gradle plugin manages this dependency. Don't declare it in the build script.

> With Maven, Bazel, or the `-Xplugin` compiler argument, use the artifact that has the JAR.
> Its name has a suffix, for example
> `org.jetbrains.kotlinx:kotlinx-rpc-compiler-plugin-k2420:%kotlinx-rpc-version%`.
>
> The suffix is the Kotlin version of the release build, so it can change with each release.
> [Kotlin/compiler-plugin-dev-kit#100](https://github.com/Kotlin/compiler-plugin-dev-kit/issues/100)
> tracks the removal of the suffix.
>
{style="note"}
