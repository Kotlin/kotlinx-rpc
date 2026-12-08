<!-- Copyright 2023-2024 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license. -->

# Get started

<show-structure depth="3"/>

`kotlinx.rpc` is a multiplatform Kotlin library that provides its users with tools
to perform Remote Procedure Calls (RPC) using Kotlin language constructs with as easy setup as possible.
The library is transport agnostic by design,
so most transfer mechanisms can be used under the hood: WebSockets, HTTP Requests, gRPC, etc.

> If you are not familiar with RPC, we strongly recommend reading
> [Wikipedia's article on RPC](https://en.wikipedia.org/wiki/Remote_procedure_call)
> before proceeding with this document.

## What this library is and what it is not {id="what-this-library-is-and-what-it-is-not"}

It is important to understand that this library
is a set of tools and APIs gathered in one place
with a goal of providing a great user experience
when working with RPC systems in Kotlin Multiplatform projects.
`kotlinx.rpc` provides its own in-house new RPC protocol,
but it <control>is not</control>
a library solely focused on this protocol.

The combination of Kotlin Multiplatform technology and RPC concept
opens an opportunity to provide exceptional user experience while
creating client-server applications, and we will create technologies
that will embrace the concept in this library.
This will include our own in-house RPC protocol
with the focus on KMP projects,
as well as integrations with other technologies,
including but not limited to [gRPC](https://grpc.io).

## IDE Plugin {id="install-ide-plugin"}

Library uses a Kotlin compiler plugin to generate declarations.
To make those declarations visible in IntelliJ-based IDEs,
install the [Kotlin External FIR Support (KEFS)](https://plugins.jetbrains.com/plugin/26480-kotlin-external-fir-support?noRedirect=true) plugin.

> IDE version 2026.1 (261) has a
> [known issue (KT-84711)](https://youtrack.jetbrains.com/issue/KT-84711)
> where generated declarations may disappear after file changes.
> Use IDE versions 2025.1–2025.3 (251–253) until the fix ships (expected in 261.1).
>
{style="warning"}

To learn more, see [](ide-plugin.md) page

## Installation {id="installation"}

Before adding `kotlinx.rpc` dependencies, you need to configure your project with [Gradle](https://docs.gradle.org/current/userguide/userguide.html).

### Configure the repositories {id="configure-the-repositories"}

To be able to add dependencies for `kotlinx.rpc` artifacts,
you need to define a [repository](https://docs.gradle.org/current/userguide/declaring_repositories.html)
from which they will be consumed.

Add the following repository in your <path>build.gradle.kts</path> file:

```kotlin
repositories {
    mavenCentral()
}
```

### Add runtime dependencies {id="add-runtime-dependencies"}

`kotlinx.rpc` provides you with
runtime [dependencies](https://docs.gradle.org/current/userguide/declaring_dependencies.html)
(also called artifacts).
To use these dependencies, you first need to define them in your project's <path>build.gradle.kts</path> file:

<tabs group="project">
<tab id="kotlin-jvm-runtime" title="Kotlin/JVM" group-key="kotlin/jvm">

```kotlin
dependencies {
    // example kotlinx.rpc artifacts
    implementation("org.jetbrains.kotlinx:kotlinx-rpc-krpc-client:%kotlinx-rpc-version%")
    implementation("org.jetbrains.kotlinx:kotlinx-rpc-krpc-server:%kotlinx-rpc-version%")
}
```

This adds the APIs needed to work with both client and server code using `kotlinx.rpc`.

For a full example, see [the single-module Ktor app example](%repo-tree-path%/samples/simple-ktor-app).

</tab>
<tab id="kmp-runtime" title="Kotlin Multiplatform (KMP)" group-key="kmp">

```kotlin
kotlin {
    // source sets can be any other supported, ios and jvm are chosen just for an example
    sourceSets {
        iosMain {
            // let's say that we have code for the client in iosMain sources set
            implementation("org.jetbrains.kotlinx:kotlinx-rpc-krpc-client:%kotlinx-rpc-version%")
        }

        jvmMain {
            // let's say that we have code for the server in jvmMain sources set
            implementation("org.jetbrains.kotlinx:kotlinx-rpc-krpc-server:%kotlinx-rpc-version%")
        }
    }
}
```

Here we define dependencies for `iosMain` and `jvmMain` source sets,
but it can be [any other source set](https://kotlinlang.org/docs/multiplatform-discover-project.html)
that you may want to have.
Also, you may want to split your application into
[several modules](https://docs.gradle.org/current/userguide/intro_multi_project_builds.html),
so that you have a server in one module and a client in another.

For a full example, see the [Ktor web app example](%repo-tree-path%/samples/ktor-web-app)

</tab>
</tabs>

### Add plugin dependencies {id="add-gradle-plugin"}

To add a [Gradle plugin](plugins.md) to your project, you need to define the following in your <path>build.gradle.kts</path>:

```kotlin
plugins {
    id("org.jetbrains.kotlinx.rpc.plugin") version "%kotlinx-rpc-version%"
}
```

This will configure code generation for your project.

### Add serialization dependency {id="add-serialization-dependency"}

`kotlinx.rpc` requires you to add the
[kotlinx.serialization](https://github.com/Kotlin/kotlinx.serialization)
Gradle plugin to your project.

```kotlin
plugins {
    kotlin("jvm") version "%kotlin-version%"
    kotlin("plugin.serialization") version "%kotlin-version%"
}
```

To learn how to configure serialization in `kotlinx.rpc`, see
[](configuration.md#serialization-dsl).
