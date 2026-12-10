<!-- Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license. -->

# Gradle plugin

The `kotlinx.rpc` library provides a Gradle plugin that applies the compiler-plugin artifacts and
exposes the `rpc` extension.
The extension covers compiler diagnostics, strict-mode reporting, and optional protoc-based code generation.

```kotlin
plugins {
    kotlin("jvm") version "%kotlin-version%"
    id("org.jetbrains.kotlinx.rpc.plugin") version "%kotlinx-rpc-version%"
}
```

> In multi-project builds, apply the plugin to every module that declares RPC services or consumes compiler-plugin
> generated declarations.
>
{style="note"}

The plugin exposes the `rpc` extension:

```kotlin
rpc {
    annotationTypeSafetyEnabled = true

    protoc {
        // gRPC / protobuf schema-first code generation
    }
}
```

Top-level capabilities:

<deflist>
<def id="plugins-annotationTypeSafetyEnabled" title="annotationTypeSafetyEnabled">

Controls annotation type-safety checks.
See [](annotation-type-safety.md).

</def>
<def id="plugins-strict" title="strict">

Configures strict-mode reporting for deprecated RPC patterns.
See [](strict-mode.md).

</def>
<def id="plugins-protoc" title="protoc() / protoc { ... }">

Enables Buf/protoc integration for schema-first protobuf and gRPC code generation.
Alternatively, set `kotlinx.rpc.protoc=true` in <path>gradle.properties</path>.
See [](grpc-configuration.md).

</def>
</deflist>
