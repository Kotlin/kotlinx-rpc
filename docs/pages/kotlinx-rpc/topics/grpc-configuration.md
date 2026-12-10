<!-- Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license. -->

# Configuration

<tldr>

gRPC integration is published as a separate dev release in our [gRPC repository](https://redirector.kotlinlang.org/maven/kxrpc-grpc).
It currently has <b>no stability guarantees</b>: the Gradle DSL, generated code shape, and migration steps may
change between dev builds.

[![Latest dev version](https://img.shields.io/badge/dynamic/xml?url=https%3A%2F%2Fredirector.kotlinlang.org%2Fmaven%2Fkxrpc-grpc%2Forg%2Fjetbrains%2Fkotlinx%2Fkotlinx-rpc-core%2Fmaven-metadata.xml&query=%2F%2Fmetadata%2Fversioning%2Flatest&label=Latest%20dev%20version&color=forest-green&cacheSeconds=60)](https://redirector.kotlinlang.org/maven/kxrpc-grpc)

Feedback is very appreciated. Please report API friction, missing platform support, and generator issues in
[GitHub issues](https://github.com/Kotlin/kotlinx-rpc/issues).

</tldr>

The gRPC integration is schema-first: you define your services in <path>.proto</path> files,
and the Gradle plugin generates the Kotlin code for you.
Under the hood, the plugin uses the [Buf CLI](https://buf.build/docs/reference/cli/buf/generate)
to manage the protoc workspace and run code generation.

> If you use an IntelliJ-based IDE, install the
> [Kotlin External FIR Support (KEFS)](ide-plugin.md) plugin.
> The Gradle build does not depend on KEFS, but editor resolution of compiler-generated declarations does.
>
{style="note"}

> IDE version 2026.1 (261) has a
> [known issue (KT-84711)](https://youtrack.jetbrains.com/issue/KT-84711)
> where generated declarations may disappear after file changes.
> Use IDE versions 2025.1–2025.3 (251–253) until the fix ships (expected in 261.1).
>
{style="warning"}

> Do not apply the `com.google.protobuf` Gradle plugin or Buf's Gradle plugin to the same module.
> `kotlinx.rpc` manages the generated workspace, Buf invocation, and protoc plugins itself.
>
{style="warning"}

## Repositories {id="grpc-repositories"}

Both plugin resolution and dependency resolution must include the gRPC dev repository.

`settings.gradle.kts`:

```kotlin
pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
        maven("https://redirector.kotlinlang.org/maven/kxrpc-grpc")
    }
}

dependencyResolutionManagement {
    repositories {
        mavenCentral()
        maven("https://redirector.kotlinlang.org/maven/kxrpc-grpc")
    }
}
```

## Simple setups {id="grpc-simple-setups"}

<tabs group="grpc-setup">
<tab id="grpc-jvm-setup" title="Single-module JVM">

This layout keeps schemas, client code, and server code in the same JVM module.

```kotlin
plugins {
    kotlin("jvm") version "%kotlin-version%"
    id("org.jetbrains.kotlinx.rpc.plugin") version "<version>"
}

repositories {
    mavenCentral()
    maven("https://redirector.kotlinlang.org/maven/kxrpc-grpc")
}

dependencies {
    implementation("org.jetbrains.kotlinx:kotlinx-rpc-grpc-core:<version>")
    implementation("org.jetbrains.kotlinx:kotlinx-rpc-protobuf:<version>")
    implementation("org.jetbrains.kotlinx:kotlinx-rpc-grpc-client:<version>")
    implementation("org.jetbrains.kotlinx:kotlinx-rpc-grpc-server:<version>")
    implementation("io.grpc:grpc-netty:<grpc-java-version>")
}

rpc {
    protoc()
}
```

The default schema directories are <path>src/main/proto</path> and <path>src/test/proto</path>.
If the module only owns schemas, the client/server runtime dependencies can be moved to consumer
modules.

</tab>
<tab id="grpc-kmp-setup" title="Shared KMP schema module">

This layout keeps generated messages and service interfaces in a shared module.
Platform-specific modules add runtime dependencies where clients or servers are instantiated.

```kotlin
plugins {
    kotlin("multiplatform") version "%kotlin-version%"
    id("org.jetbrains.kotlinx.rpc.plugin") version "<version>"
}

kotlin {
    jvm()
    iosArm64()
    iosSimulatorArm64()

    sourceSets {
        commonMain.dependencies {
            api("org.jetbrains.kotlinx:kotlinx-rpc-grpc-core:<version>")
            api("org.jetbrains.kotlinx:kotlinx-rpc-protobuf:<version>")
        }

        jvmMain.dependencies {
            implementation("org.jetbrains.kotlinx:kotlinx-rpc-grpc-client:<version>")
            implementation("org.jetbrains.kotlinx:kotlinx-rpc-grpc-server:<version>")
            implementation("io.grpc:grpc-netty:<grpc-java-version>")
        }
    }
}

rpc {
    protoc()
}
```

The default shared schema directory is <path>src/commonMain/proto</path>.
Additional source sets such as `jvmMain`, `nativeMain`, or
`androidMain` can also own <path>.proto</path> files.

For an iOS client, also complete [](#grpc-ios-xcode).

</tab>
<tab id="grpc-android-setup" title="Android">

Android source sets are supported by the Gradle plugin, including AGP 9.x projects that use the
built-in Kotlin support.

```kotlin
plugins {
    id("com.android.application") version "<agp-version>"
    kotlin("android") version "%kotlin-version%"
    id("org.jetbrains.kotlinx.rpc.plugin") version "<version>"
}

android {
    namespace = "com.example.app"
    compileSdk = 34
}

dependencies {
    implementation("org.jetbrains.kotlinx:kotlinx-rpc-grpc-core:<version>")
    implementation("org.jetbrains.kotlinx:kotlinx-rpc-protobuf:<version>")
}

rpc {
    protoc()
}
```

The default schema directory is <path>src/main/proto</path>.
Variant-specific directories such as <path>src/debug/proto</path>, <path>src/release/proto</path>, <path>src/androidTest/proto</path>, or <path>src/testFixtures/proto</path> are also supported when
those source sets exist.

</tab>
</tabs>

Here `<version>` comes from here:

[![Latest dev version](https://img.shields.io/badge/dynamic/xml?url=https%3A%2F%2Fredirector.kotlinlang.org%2Fmaven%2Fkxrpc-grpc%2Forg%2Fjetbrains%2Fkotlinx%2Fkotlinx-rpc-core%2Fmaven-metadata.xml&query=%2F%2Fmetadata%2Fversioning%2Flatest&label=Latest%20dev%20version&color=forest-green&cacheSeconds=60)](https://redirector.kotlinlang.org/maven/kxrpc-grpc)

## iOS and Xcode integration {id="grpc-ios-xcode"}

The iOS gRPC client requires Kotlin 2.4.20 or newer and Xcode with Swift 6.3 or newer.
It supports the `iosArm64`, `iosSimulatorArm64`, and `iosX64` targets.

<procedure id="grpc-ios-xcode-setup" title="Configure the iOS app">
<step>

In Xcode, set the app target's <control>Minimum Deployments</control>
(`IPHONEOS_DEPLOYMENT_TARGET`) to iOS 18.0 or higher.

</step>
<step>

Build the Kotlin framework as a static framework (`isStatic = true`) to avoid the
[known SwiftPM import issues with dynamic frameworks](https://kotlinlang.org/docs/multiplatform/multiplatform-spm-import.html#known-limitations-with-dynamic-kotlin-native-frameworks).

</step>
<step>

Integrate the SwiftPM linkage package into the Xcode project once:

<tabs group="grpc-ios-setup">
<tab id="grpc-ios-preflight" title="IDE">

With the [Kotlin Multiplatform IDE plugin](https://kotlinlang.org/docs/multiplatform/quickstart.html)
installed, sync the Gradle project and open <control>Project Environment Preflight Checks</control>.
Use the SwiftPM integration setup action for your iOS app.

</tab>
<tab id="grpc-ios-cli" title="Command line">

Run from the Gradle project root:

```shell
XCODEPROJ_PATH='path/iosApp/iosApp.xcodeproj' \
    ./gradlew :<module>:integrateLinkagePackage
```

Replace `<module>` with the module that produces the Kotlin framework,
and supply the path to your <path>.xcodeproj</path> bundle.
The task adds a <path>KotlinMultiplatformLinkedPackage</path> directory next to the
Xcode project and links it into the app target.

> If the app target has no build phase that runs
> `embedAndSignAppleFrameworkForXcode`, for example because the app was not
> created with the Kotlin Multiplatform wizard, add it in the same run:
>
> ```shell
> XCODEPROJ_PATH='path/iosApp/iosApp.xcodeproj' \
> GRADLE_PROJECT_PATH=':<module>' \
>     ./gradlew :<module>:integrateEmbedAndSign :<module>:integrateLinkagePackage
> ```

</tab>
</tabs>

</step>
<step>

Commit the <path>KotlinMultiplatformLinkedPackage</path> directory, the changed Xcode project,
and the SwiftPM <path>Package.resolved</path> lock files.

</step>
</procedure>

For more details, see Kotlin's
[SwiftPM integration instructions](https://kotlinlang.org/docs/multiplatform/multiplatform-spm-import.html#run-the-swiftpm-integration-task).
For an existing CocoaPods integration, follow the
[CocoaPods-to-SwiftPM migration guide](https://kotlinlang.org/docs/multiplatform/multiplatform-cocoapods-spm-migration.html)
first.

## Protobuf runtime artifacts {id="grpc-protobuf-artifacts"}

The generated protobuf code needs a protobuf runtime on the classpath.
Two runtime artifacts are published, and they differ only in whether the Google
[Well-Known Types](https://protobuf.dev/reference/protobuf/google.protobuf/) (WKT,
such as `Any`, `Duration`, `Timestamp`, and `Struct`)
are bundled:

<deflist>
<def id="grpc-protobuf-artifact-full" title="kotlinx-rpc-protobuf">

The full runtime, used in the setups above. It aggregates the lite runtime, the generated
Well-Known Types, and the gRPC marshaller. This is the recommended default — use it unless you
have a specific reason not to, since most schemas (and the gRPC integration itself) rely on the
Well-Known Types.

</def>
<def id="grpc-protobuf-artifact-lite" title="kotlinx-rpc-protobuf-lite">

The bare runtime: wire encoders/decoders, the base message type, and the descriptor system, <b>without</b> the Well-Known Types. Depend on it only when your <path>.proto</path> files do not
use any Well-Known Type and you want to keep the dependency footprint minimal.

</def>
</deflist>

> If you choose `kotlinx-rpc-protobuf-lite` but your schemas import a Well-Known Type
> (for example <path>google/protobuf/timestamp.proto</path>), the generated code will not resolve those
> types. Either switch to `kotlinx-rpc-protobuf` or add the `kotlinx-rpc-protobuf-wkt`
> artifact, which supplies the Well-Known Types on top of the lite runtime.
>
{style="note"}

> Instead of adding `rpc { protoc() }` to each build script, you can enable protoc
> for all modules by setting the `kotlinx.rpc.protoc` Gradle property to `true`
> in your <path>gradle.properties</path> file:
>
> ```
> kotlinx.rpc.protoc=true
> ```
>
> The DSL form is still available for per-module configuration via `rpc { protoc { ... } }`.

## Source sets and tasks {id="grpc-source-sets-and-tasks"}

Once `protoc()` is enabled, the plugin creates matching proto source sets, a generated Buf
workspace, and code generation tasks.

- Every Kotlin/JVM source set, Kotlin Multiplatform source set, and supported Android source set gets a
  matching proto source set with the default directory <path>src/&lt;sourceSet>/proto</path>.
- KMP hierarchy source sets are supported.
  For example, `commonMain`, `jvmMain`, `nativeMain`,
  `appleMain`, `macosMain`, and Android KMP source sets all participate
  in the proto graph when present.
- Test-like source sets automatically import the corresponding main source set.
  Additional import graphs can be configured explicitly.

For each proto source set, the following tasks are generated:

- `generateBufYaml<SourceSet>` — writes <path>buf.yaml</path>.
- `generateBufGenYaml<SourceSet>` — writes <path>buf.gen.yaml</path>.
- `process<SourceSet>ProtoFiles` — copies the source set's own <path>.proto</path> files.
- `process<SourceSet>ProtoFilesImports` — copies imported <path>.proto</path> files.
- `bufLock<SourceSet>` — runs `buf deps update` or copies the defined <path>buf.lock</path>.
- `protobufGenerate<SourceSet>` generates code from the source set's <path>.proto</path> files.
  For `commonMain`, run `protobufGenerateCommonMain`.

Run `protobufGenerate` to generate code for all proto source sets in the project.

The generated workspace lives in <path>build/protoBuild/sourceSets/&lt;sourceSet></path>.
Generated Kotlin sources are written into <path>build/protoBuild/generated/&lt;sourceSet>/kotlin-multiplatform</path> and <path>build/protoBuild/generated/&lt;sourceSet>/grpc-kotlin-multiplatform</path>.
Outputs from additional protoc plugins are written to sibling directories named after the plugin.

## Supported platforms {id="grpc-supported-platforms"}

The gRPC integration supports the following platforms:

- JVM
- Android
- Apple

The full per-artifact matrix is listed on [](platforms.md).

## Protoc plugins {id="grpc-protoc-plugins"}

Every proto source set gets two built-in protoc plugins by default:

- `kotlin-multiplatform` — generates public protobuf declarations and internal protobuf support code.
- `grpc-kotlin-multiplatform` — generates public `@Grpc` service interfaces.

> Java, `grpc-java`, or official `grpc-kotlin` outputs are <b>not</b> wired by default in
> the current dev line.
> If you need them, register the corresponding protoc plugins explicitly.
>
{style="note"}

Additional local or remote plugins can be registered in `rpc.protoc.plugins` and attached
selectively per proto source set:

```kotlin
import kotlinx.rpc.protoc.*

rpc {
    protoc {
        plugins {
            create("myPlugin") {
                local {
                    executor("path", "to", "protoc-gen-myplugin.exe")
                }
                options.put("hello", "world")
                strategy.set(ProtocPlugin.Strategy.All)
                includeImports.set(true)
                includeWkt.set(false)
                types = listOf("my.type.Yay")
                excludeTypes = listOf("my.type.Nope")
            }

            create("myRemotePlugin") {
                remote {
                    locator = "my.remote.plugin"
                }
                options.put("hello", "world")
            }
        }
    }
}

kotlin.sourceSets {
    main.proto {
        plugin { getByName("myPlugin") }
        plugin({ options.put("only", "in main") }) { getByName("myRemotePlugin") }
    }

    test.proto {
        plugin({ options.put("only", "in test") }) { getByName("myRemotePlugin") }
    }
}
```

`ProtocPlugin` capabilities:

<deflist>
<def id="grpc-protoc-plugin-isJava" title="isJava">

Marks the plugin output as Java sources and wires the output directory into Java compilation.

</def>
<def id="grpc-protoc-plugin-isKotlin" title="isKotlin">

Marks the plugin output as Kotlin sources and wires the output directory into Kotlin compilation.

</def>
<def id="grpc-protoc-plugin-options" title="options">

Adds plugin-specific
[`opt`](https://buf.build/docs/configuration/v2/buf-gen-yaml#opt)
entries to <path>buf.gen.yaml</path>.

</def>
<def id="grpc-protoc-plugin-local" title="local">

Configures a
[local](https://buf.build/docs/configuration/v2/buf-gen-yaml#local)
plugin executable with `executor(...)` or `javaJar(...)`.
Local plugins can also declare `executableFiles` for Gradle task caching.

</def>
<def id="grpc-protoc-plugin-remote" title="remote">

Configures a
[remote](https://buf.build/docs/configuration/v2/buf-gen-yaml#remote)
Buf Schema Registry plugin using `locator`.

</def>
<def id="grpc-protoc-plugin-strategy" title="strategy">

Buf
[generation strategy](https://buf.build/docs/configuration/v2/buf-gen-yaml#strategy):
`Directory` (splits input by directory, default for local plugins) or
`All` (single invocation with all files, default for remote plugins).

</def>
<def id="grpc-protoc-plugin-include-imports" title="includeImports">

Also generate all
[imports](https://buf.build/docs/configuration/v2/buf-gen-yaml#include_imports)
except for Well-Known Types.

</def>
<def id="grpc-protoc-plugin-include-wkt" title="includeWkt">

Also generate
[Well-Known Types](https://buf.build/docs/configuration/v2/buf-gen-yaml#include_wkt).
Requires `includeImports` to be set to `true`.

</def>
<def id="grpc-protoc-plugin-types" title="types">

Restricts generation to specific fully qualified protobuf types.

</def>
<def id="grpc-protoc-plugin-exclude-types" title="excludeTypes">

Excludes specific fully qualified protobuf types from generation.

</def>
</deflist>

The built-in plugins are exposed as `plugins.kotlinMultiplatform` and
`plugins.grpcKotlinMultiplatform`.

## Proto source sets {id="grpc-proto-source-sets"}

Proto source sets can be configured either through the project-level `protoSourceSets` container or
through source-set-specific extensions such as `kotlin.sourceSets.commonMain.proto { ... }`.

```kotlin
import kotlinx.rpc.protoc.*

kotlin.sourceSets {
    commonMain.proto {
        include("public.proto")
        exclude("internal.proto")
        fileImports.from(layout.projectDirectory.file("schemas/health.proto"))

        plugin({ options.put("mode", "lite") }) {
            getByName("myPlugin")
        }

        bsrDeps {
            module("buf.build/googleapis/googleapis")
            lockFile = "path/to/buf.lock"
        }
    }
}
```

`ProtoSourceSet` capabilities:

<deflist>
<def id="grpc-proto-source-set-include-exclude" title="include / exclude">

Filter the <path>.proto</path> files that belong to the source set.

</def>
<def id="grpc-proto-source-set-plugin" title="plugin(...)">

Attaches a registered protoc plugin to the source set and optionally overrides its options just for that
source set.

</def>
<def id="grpc-proto-source-set-imports" title="importsFrom / importsAllFrom">

Makes proto files available as imports without generating code from them.

</def>
<def id="grpc-proto-source-set-file-imports" title="fileImports">

Adds standalone imported proto files that do not belong to another proto source set.

</def>
<def id="grpc-proto-source-set-extends-from" title="extendsFrom">

Reuses another proto source set as generation input and inherits its imports, plugins and bsr modules.

</def>
<def id="grpc-proto-source-set-bsrDeps-module" title="bsrDeps.module">

Adds a
[BSR module dependency](https://buf.build/docs/configuration/v2/buf-yaml/#deps)
to the generated <path>buf.yaml</path>.

</def>
<def id="grpc-proto-source-set-bsrDeps-lock-file" title="bsrDeps.lockFile">

Location of the persistent buf.lock file. Used as input if it exists, or generated here if it doesn't. Default: <path>buf/&lt;sourceSet>/buf.lock</path>.

</def>
</deflist>

## Buf {id="grpc-buf"}

`kotlinx.rpc` uses the Buf CLI to prepare the workspace and run generation.
Buf configuration lives under `rpc.protoc.buf`.

> The Buf CLI applies rate limits to public BSR modules. To increase your limits,
> see the [Buf documentation](https://buf.build/docs/bsr/rate-limits/#raising-your-limits).
>
{style="note"}

```kotlin
import kotlinx.rpc.buf.*
import kotlin.time.Duration.Companion.seconds
import java.io.File

rpc {
    protoc {
        buf {
            configFile = File("some.buf.yaml")
            logFormat = BufExtension.LogFormat.Json
            timeout = 60.seconds

            generate {
                includeImports = true
                includeWkt = true
                errorFormat = BufGenerateExtension.ErrorFormat.Json
                indentSize = 4
                optionalFieldOrNullGetters = true
                oneOfWhenFunctions = true
                camelCaseNames = true

                comments {
                    copyComments = true
                    includeFileLevelComments = true
                }
            }

            deps {
                module("buf.build/googleapis/googleapis")
            }
        }
    }
}
```

`BufExtension` capabilities:

<deflist>
<def id="grpc-buf-config-file" title="configFile">

Passes
[`--config`](https://buf.build/docs/reference/cli/buf/generate#config)
to Buf — a path to a custom <path>buf.yaml</path> file.

</def>
<def id="grpc-buf-log-format" title="logFormat">

Passes
[`--log-format`](https://buf.build/docs/reference/cli/buf/generate#log-format).
Supported values are `Text`, `Color`, and `Json`.

</def>
<def id="grpc-buf-timeout" title="timeout">

Passes
[`--timeout`](https://buf.build/docs/reference/cli/buf/generate#timeout).
Duration is converted to whole seconds. Setting it to zero means no timeout.

</def>
<def id="grpc-buf-generate-include-imports" title="generate.includeImports">

Passes
[`--include-imports`](https://buf.build/docs/reference/cli/buf/generate#include-imports)
— also generates all imports except for Well-Known Types.

</def>
<def id="grpc-buf-generate-include-wkt" title="generate.includeWkt">

Passes
[`--include-wkt`](https://buf.build/docs/reference/cli/buf/generate#include-wkt)
— also generates Well-Known Types. Cannot be set without `includeImports`.

</def>
<def id="grpc-buf-generate-error-format" title="generate.errorFormat">

Passes
[`--error-format`](https://buf.build/docs/reference/cli/buf/generate#error-format).
Supported values are `Text`, `Json`, `Msvs`,
`Junit`, and `GithubActions`.

</def>
<def id="grpc-buf-generate-indent-size" title="generate.indentSize">

Controls the indentation size used by the built-in Kotlin generators.
This is a `kotlinx.rpc`-specific option, not a Buf flag.

</def>
<def id="grpc-buf-generate-optional-field-or-null-getters" title="generate.optionalFieldOrNullGetters">

Generates additional `fooOrNull` accessors for optional protobuf fields.
The main generated property keeps returning the protobuf default value when the field is absent,
while the generated `OrNull` accessor returns `null` when the field is not present.
Default value: `false`. This is a `kotlinx.rpc`-specific option, not a Buf flag.

</def>
<def id="grpc-buf-generate-one-of-when-functions" title="generate.oneOfWhenFunctions">

Generates an exhaustive, typed `when<Oneof>` dispatch function for every
`oneof`, for example `event.whenPayload(text = { ... }, code = { ... }, notSet = { ... })`.
Default value: `true`. This is a `kotlinx.rpc`-specific option, not a Buf flag.

</def>
<def id="grpc-buf-generate-camel-case-names" title="generate.camelCaseNames">

Controls whether generated Kotlin declaration and member names are converted to camel case.
When enabled, the generated Kotlin code complies with
[Kotlin naming conventions](https://kotlinlang.org/docs/coding-conventions.html#naming-rules)
When disabled, proto names are preserved where Kotlin identifiers allow it.
Default value: `true`.
This is a `kotlinx.rpc`-specific option, not a Buf flag.

</def>
<def id="grpc-buf-generate-copy-comments" title="generate.comments.copyComments">

Controls whether comments from the original <path>.proto</path> files are copied to generated Kotlin
sources. This is a `kotlinx.rpc`-specific option, not a Buf flag.

</def>
<def id="grpc-buf-generate-file-comments" title="generate.comments.includeFileLevelComments">

Controls whether file-level comments are copied to generated Kotlin sources.
This is a `kotlinx.rpc`-specific option, not a Buf flag.

</def>
<def id="grpc-buf-deps-module" title="deps.module(name)">

Adds a
[BSR module dependency](https://buf.build/docs/configuration/v2/buf-yaml/#deps)
to the generated <path>buf.yaml</path>.

</def>
<def id="grpc-buf-deps-lock-file" title="deps.lockFile">

Location of the persistent buf.lock file. Used as input if it exists, or generated here if it doesn't. Default: <path>buf/&lt;sourceSet>/buf.lock</path>.

</def>
</deflist>

## Custom Buf tasks {id="grpc-custom-buf-tasks"}

Custom Buf tasks can be registered on top of the generated workspace.
The most convenient entry point is `rpc.protoc.buf.tasks.registerWorkspaceTask`:

```kotlin
import kotlinx.rpc.buf.tasks.*
import kotlinx.rpc.protoc.ProtoTask
import javax.inject.Inject

abstract class BufLintTask @Inject constructor(
    properties: ProtoTask.Properties,
) : BufExecTask(properties) {
    init {
        command.set("lint")
        args.set(emptyList())
    }
}

rpc {
    protoc {
        buf {
            tasks {
                registerWorkspaceTask<BufLintTask>("lint")
            }
        }
    }
}
```

If you need a plain Gradle task that only reuses the configured Buf executable and global Buf options,
use `Project.registerBufExecTask(...)` instead.
