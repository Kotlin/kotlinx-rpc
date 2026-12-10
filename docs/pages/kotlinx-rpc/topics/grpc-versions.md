<!-- Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license. -->

# gRPC and Protobuf versions

The `kotlinx.rpc` gRPC integration depends on several external libraries
for protocol buffer serialization, gRPC backends, and code generation.
This page lists the versions bundled with each `kotlinx.rpc` release
and notes compatibility constraints.

## Bundled versions {id="grpc-bundled-versions"}

The following table shows the third-party dependency versions used by `kotlinx.rpc`.
These versions are set internally and do not need to be specified in your build files,
except for `grpc-netty` which must be added explicitly as a runtime dependency on JVM.

| Dependency | Version | Notes |
|---|---|---|
| [gRPC Java](https://github.com/grpc/grpc-java) | 1.79.0 | JVM transport layer (`grpc-api`, `grpc-stub`, `grpc-netty`, `grpc-protobuf`) |
| [Protobuf Java](https://github.com/protocolbuffers/protobuf) | 4.34.0 | Protobuf runtime and utilities (`protobuf-java`, `protobuf-kotlin`) |
| [grpc-swift-2](https://github.com/grpc/grpc-swift-2) | 2.4.4 | iOS client backend, provided transitively by the Swift bridge |
| [grpc-swift-nio-transport](https://github.com/grpc/grpc-swift-nio-transport) | 2.12.0 | iOS HTTP/2 transport using SwiftNIO Transport Services and Apple's `Network.framework` |
| [Buf CLI](https://buf.build) | 1.66.0 | Manages the protoc workspace and runs code generation |

## grpc-netty {id="grpc-netty"}

The `grpc-netty` dependency provides the JVM network transport for gRPC and must be added
explicitly in your build file:

```kotlin
dependencies {
    implementation("io.grpc:grpc-netty:1.79.0")
}
```

Use the same gRPC Java version as listed in the table above to avoid version conflicts.

## Protobuf compatibility {id="grpc-protobuf-compat"}

The `kotlinx.rpc` code generator supports proto2, proto3, and editions 2023 syntax.
Well-Known Types (WKT) such as `google.protobuf.Timestamp` and `google.protobuf.Any`
are provided by the library's protobuf runtime module.

The code generator is a custom `kotlinx.rpc` protoc plugin
and does not depend on official `protoc-gen-java` or `protoc-gen-kotlin` outputs.
It produces Kotlin Multiplatform code directly from <path>.proto</path> files via Buf.

## Overriding versions {id="grpc-overriding-versions"}

The gRPC and protobuf dependency versions are managed by the library.
If you need to align with a specific version of `grpc-netty` or other gRPC artifacts
in your project, you can use Gradle's dependency resolution strategy:

```kotlin
configurations.all {
    resolutionStrategy {
        force("io.grpc:grpc-netty:1.79.0")
    }
}
```

> Overriding bundled versions may cause binary incompatibilities.
> Only override when you have verified compatibility with the specific `kotlinx.rpc` release.
>
{style="warning"}
