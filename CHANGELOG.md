# Unreleased

## Migration from 0.11.0-grpc-190

### Oneof fields

The generated API for `oneof` declarations was changed. 

Every oneof member is now a flat, non-nullable property of the message with generated supporting declarations.

| Before | After |
|---|---|
| `payload = Event.Payload.Text("hi")` | `text = "hi"` |
| `(e.payload as Event.Payload.Text).value` | `e.text` or `e.textOrNull` |
| `when (val p = e.payload) { is Event.Payload.Text -> p.value }` | `e.whenPayload(text = { it }, ...)` or `when (e.payload) { EventPayloadCase.TEXT -> e.text }` |
| `e.payload == null` | `e.payload == EventPayloadCase.NOT_SET` |

`toString()` of a message now prints only the active member of a oneof, as `text=hi`.
The new `generateOneOfWhenFunctions` protoc option (`rpc.protoc.buf.generate.oneOfWhenFunctions` in Gradle,
default `true`) controls the `when<Oneof>` functions.

Read more in the docs: https://kotlin.github.io/kotlinx-rpc/grpc-generated-code.html#grpc-oneof-fields

### Custom gRPC marshallers

gRPC custom marshallers now implement `prepare(value): GrpcEncodedMessage` and
`decode(reader: GrpcMessageReader)`. The previous `encode(value): Source` and
`decode(source: Source)` methods have been removed. Use `StreamingGrpcMarshaller`
for formats that need buffering to determine size, and the `encodeToByteArray`,
`encodeToBuffer`, `decodeFromByteArray`, or `decodeFromSource` helpers outside
a gRPC runtime. Regenerate protobuf code with the updated protoc plugin.

### gRPC client fixes

* Unary and server-streaming calls fail with `INTERNAL` when an interceptor supplies no request or more than one.
* Re-collecting a response `Flow` uses fresh copies of the call headers and options, so interceptors never mutate the caller's instances.
* Metadata keys are case-insensitive on the JVM, and empty or bare `-bin` metadata names are rejected.
* On Kotlin/Native, `onHeaders` is always delivered before the first response message.

### gRPC client on Apple platforms

The gRPC clients on iOS, macOS, tvOS, and watchOS now use grpc-swift-2 with Network.framework instead of gRPC Core.
Minimum platform versions: iOS 18, macOS 15, tvOS 18, watchOS 11. They also require Swift tools 6.3 or newer and Xcode linkage setup in the consuming app.

Read more in the docs: https://kotlin.github.io/kotlinx-rpc/grpc-configuration.html#grpc-ios-xcode

### gRPC server lifecycle

`GrpcServer` is a server definition now, not a running server. Its suspend function `serve` starts a server
in the coroutine scope of the caller and returns after the server shuts down.
The `GrpcServer` interface with `start`, `shutdown`, `shutdownNow`, and `awaitTermination` is removed.

```kotlin
GrpcServer.serve {
    configuration {
        port = 8080
    }
    services {
        registerService<MyService> { MyServiceImpl() }
    }
}
```

| Before | After |
|---|---|
| `GrpcServer(8080) { ... }` | `GrpcServer { configuration { port = 8080 } }`. The default port is 50051. |
| `GrpcServer(builder) { ... }` on the JVM | `GrpcServer(builderFactory = { createBuilder() }) { ... }`. Return a new grpc-java builder from the factory for each run. |
| `credentials = ...`, `intercept(...)`, and the other options in the builder block | The same options in the `configuration { ... }` block |
| `GrpcServer(8080, parentContext) { ... }` | Call `serve` in the coroutine context that the server must use. |
| `server.start()`, then `server.awaitTermination()` | `GrpcServer.serve { ... }`, or `definition.serve { server -> ... }` to run code while the server runs |
| `server.shutdown()` | Cancel the coroutine scope of `serve`, or pass a `GrpcServerShutdownSignal` to `serve` and call `shutdown()` on it. |
| `server.shutdownNow()` | `shutdownSignal.shutdown(gracePeriod = Duration.ZERO)` |
| `server.port` and `server.listenAddresses` | The same properties of the `RunningGrpcServer` that the block of `serve` gets |
| `server.isShutdown`, `server.isTerminated` | Removed. `serve` returns after the server terminates. |
| `server.registerService` and `server.deregisterService` on a built server | Removed. Register all services in the `services { ... }` block. |

At shutdown, the server waits for active calls to finish, then cancels the calls that remain.
The new `defaultGracePeriod` option sets the time that the server waits. The default is 30 seconds.

With Ktor, `Application.grpc` is a suspend function that returns when the server listens:

| Before | After |
|---|---|
| `grpc(port = PORT) { ... }` | `grpc { configuration { port = PORT } }` |
| `application.attributes[GrpcServerKey]` | Removed. The server shuts down when the application stops. |

Read more in the docs: https://kotlin.github.io/kotlinx-rpc/grpc-server.html

### gRPC server on Kotlin/Native

The gRPC server supports the JVM only. The `kotlinx-rpc-grpc-server` and
`kotlinx-rpc-grpc-ktor-server` modules no longer publish Kotlin/Native artifacts.

### gRPC client on Linux

The Linux targets `linuxX64` and `linuxArm64` are removed from the `kotlinx-rpc-grpc-core`,
`kotlinx-rpc-grpc-client`, and `kotlinx-rpc-grpc-marshaller-kotlinx-serialization` modules.

### Protobuf Gradle tasks

Replace `bufGenerate<SourceSet>` with `protobufGenerate<SourceSet>` in Gradle build scripts.
In imports and type references, replace `BufGenerateTask` with `ProtobufGenerateTask`.

### Protobuf packages

Replace `kotlinx.rpc.protobuf` with `kotlinx.protobuf` in Kotlin and Java imports.
Replace `com.google.protobuf.kotlin` with `com.google.protobuf.kotlinx` for well-known types.
Regenerate your Protobuf and gRPC sources with the updated protoc plugins.

### Protobuf runtime

The protobuf runtime is pure Kotlin on all platforms:

* On the JVM, `protobuf-lite` doesn't depend on `protobuf-javalite`. On native, it doesn't depend on the protobuf native shim.
* The encoder writes a lone surrogate in a string as `?` on all platforms.
* The decoder reads the whole input of a message on all platforms.
* If a custom `GrpcMessageReader` reports a wrong `remaining` value, decoding fails with `ProtobufDecodingException`.
* If a custom `GrpcMessageWriter` reports a wrong `remaining` value, encoding fails with `ProtobufEncodingException`.

# 0.11.0-grpc-190
> Published 17 Sep 2026

## Migration from 0.10.0-grpc-189

Several things have changed in this release.
Please update your code accordingly.

### Method names

All gRPC method names and protobuf message fields are now generated in lowerCamelCase by default.
Use `rpc.buf.generate.camelCaseNames` property in Gradle DSL to disable this behavior.

## Changes

### Features 🎉
* "protoc-gen" Add an option to generate lowerCamelCase gRPC method names by @hondaya14 in https://github.com/Kotlin/kotlinx-rpc/pull/725
* KRPC-585: Define BSR in Gradle plugin by @eminasljivic in https://github.com/Kotlin/kotlinx-rpc/pull/739
* Update Kotlin to 2.4.0 by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/761

### Bug fixes 🐛
* Fix unhandled exception crash in NativeClientCall.runBatch on iOS by @ArturRahimzyanov in https://github.com/Kotlin/kotlinx-rpc/pull/750
* KXRPC-673: Import proto configurations from imported source set by @eminasljivic in https://github.com/Kotlin/kotlinx-rpc/pull/755
* KXRPC-679: Fix shim klib linking for Kotlin 2.4.20+ by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/762

### Infra 🚧
* docs ci fix by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/745
* Added intellij-dependencies Space repo to publication targets by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/758
* Add Github Stack Skill by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/764

### Other Changes 🧹
* Remove watchosArm32 target and adjust to new kotlin version by @eminasljivic in https://github.com/Kotlin/kotlinx-rpc/pull/751
* Fix compiler plugin compilation against Kotlin master 2.5.0 by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/757

## New Contributors
* @ArturRahimzyanov made their first contribution in https://github.com/Kotlin/kotlinx-rpc/pull/750
* @hondaya14 made their first contribution in https://github.com/Kotlin/kotlinx-rpc/pull/725

**Full Changelog**: https://github.com/Kotlin/kotlinx-rpc/compare/0.11.0-grpc-189...0.11.0-grpc-190

# 0.11.0-grpc-189
> Published 7 Jul 2026

## Migration from 0.10.0-grpc-188

Several things have changed in this release. 
Please update your code accordingly.

### Artifact names

`org.jetbrains.kotlinx:kotlinx-rpc-protobuf-api` was changed to `org.jetbrains.kotlinx:kotlinx-rpc-protobuf-lite`.
`org.jetbrains.kotlinx:kotlinx-rpc-protobuf-core` was changed to `org.jetbrains.kotlinx:kotlinx-rpc-protobuf`.

### Nullability

All Protobuf messages are not nullable any more. 
If the value was not set - the default will be returned. 
This aligns us with the core principles of Protobuf and explicit presence.
However, to ensure Kotlin's nullability is still used, we provide a way to generate nullable getters.
Use `rpc.protoc.buf.generate.optionalFieldOrNullGetters` property for this.
Read more in the docs: https://kotlin.github.io/kotlinx-rpc/grpc-generated-code.html#grpc-optional-fields-and-clearing

### Deprecated Apple Target

Apple Targets `macosX64`, `tvosX64`, and `watchosX64` were removed from publication.
They are officially deprecated in Kotlin.

### Other 

Exception `Message '<messageName>' is missing a required field: <fieldName>` 
is now `ProtobufException` instead of `ProtobufDecodingException`.

## Changes

### Features 🎉
* KRPC-238: Add proto and protoImport dependency configurations to Gradle plugin by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/679
* protoc-gen: Refactor optional field generation (KRPC-262) by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/644
* gRPC: Enable iOS targets for grpc-server by @mlilienberg in https://github.com/Kotlin/kotlinx-rpc/pull/741
* gRPC: Add channel-level userAgent configuration to client by @mlilienberg in https://github.com/Kotlin/kotlinx-rpc/pull/742

### Breaking Changes 🔴
* KRPC-598: Use RegularFileProperty/DirectoryProperty for buf task outputs by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/714
* Remove 2.1 Kotlin support and add 2.4 to docs by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/724
* KRPC-607 Updated protobuf dependency graph to make it light by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/738

### Bug fixes 🐛
* Fixed kotlin master builds and for-ide deps + master compat by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/723
* Fix compiler plugin compatibility with Kotlin 2.4.20 by @eminasljivic in https://github.com/Kotlin/kotlinx-rpc/pull/727
* Fix getValueArgumentVS by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/732
* KRPC-609 Apple OS min values by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/737
* gRPC: Race condition in requests; Request flow subscription fix by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/740

### Infra 🚧
* Updated actions by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/715
* Move around, rename, and fortify scripts by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/743

### Other Changes 🧹
* Use providers.gradleProperty for Gradle plugin property lookups by @nataphon-ktsystems in https://github.com/Kotlin/kotlinx-rpc/pull/726
* Remove depraceted targets + add androidNative to core and kRPC by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/731
* KRPC-620 Protobuf codegen fixes for small bugs and code smells by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/733
* Update grpc, protobuf, and buf versions, supported editions 2024 by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/736
* Fix logger memory leak from per-instance logger names by @nickjn92 in https://github.com/Kotlin/kotlinx-rpc/pull/734

## New Contributors
* @nataphon-ktsystems made their first contribution in https://github.com/Kotlin/kotlinx-rpc/pull/726
* @mlilienberg made their first contribution in https://github.com/Kotlin/kotlinx-rpc/pull/741

**Full Changelog**: https://github.com/Kotlin/kotlinx-rpc/compare/0.11.0-grpc-188...0.11.0-grpc-189

# 0.11.0-grpc-188
> Published 2 April 2026

### Features 🎉
* KRPC-239 Add option to disable default protoc plugins by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/649
* KRPC-254 Strip redundant enum value prefixes in protoc-gen by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/650
* KRPC-264 Add DSL builder for ProtoConfig by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/647
* KRPC-237: Add kotlinx.rpc.protoc Gradle property to enable protoc by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/653
* KRPC-533: Add SubclassOptInRequired to generated proto messages by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/656

### Bug fixes 🐛
* KRPC-245 Fix eager configuration resolution warning in Gradle 9.0 by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/651
* KRPC-275 Reject invalid UTF-8 in protobuf string extension fields by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/648
* KRPC-268: Fix missing leading space in generated KDoc block comments by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/654
* KRPC-266 Move ProtobufException classes to public package by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/655
* KRPC-274: Reject bad tag field numbers and overlong varints in protobuf parser by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/657
* KRPC-548: Fix flaky CancellationTest.testCancelServer on native by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/660
* KRPC-549: Fix flaky GrpcTimeoutTest by increasing server delay margin by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/658
* KRPC-556: Add markerClass parameter to SubclassOptInRequired annotations by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/659
* KRPC-267: Add blank line before properties with block comments in protoc-gen by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/667
* KRPC-560: Fix Native segfault in callables property itable dispatch by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/668
* KRPC-554: Reject bad tag field numbers and overlong varints in native protobuf parser by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/669
* KRPC-558: Reject invalid UTF-8 in protobuf string fields on native by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/666
* KRPC-564: Reject >10-byte varint tags in protobuf parser by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/672
* KRPC-562: Use ephemeral ports in gRPC integration tests by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/670
* KRPC-561: Explicit grpc_channel_destroy before grpc_shutdown in NativeManagedChannel by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/671
* KRPC-252: Support type resolution in comments for protoc-gen by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/673
* KRPC-567: Fix race in ServerStreamContext.removeCall causing flaky test by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/681
* KRPC-597: Fix grpc native release race conditions by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/711

### Documentation 📗
* KRPC-440: Clarify Android JVM support on platforms page by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/664

### Infra 🚧
* KRPC-555: Port protobuf conformance tests to Kotlin/Native by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/661
* KRPC-565: Fix deprecated abiValidation enabled API for Kotlin >= 2.4.0 by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/676
* KRPC-569: Exclude native conformance test when native targets are unavailable by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/680
* Add use-develocity skill for build scan analysis by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/683
* KRPC-571: Fix configuration cache misses on every local build by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/684
* KRPC-541: Align native shim versions with JVM catalog versions by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/678
* KRPC-577: Add .gradle-home to .gitignore for CI Docker cache by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/685
* KRPC-573: Remove hardcoded workers.max to scale with CPU cores by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/687
* KRPC-572: Enable local Gradle build cache alongside remote Develocity cache by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/689
* Add CI polling scripts for fix-issue skill by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/690
* KRPC-574: Make BufGenerateTask cacheable by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/691
* KRPC-583: Reduce configuration phase overhead from settings plugins by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/692
* KRPC-580: Make GenerateBufYaml cacheable by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/700
* KRPC-595: Make BufGenerateTask actually cacheable (remove overlapping outputs) by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/704
* KRPC-596: Make protobuf conformance tasks cacheable by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/705

### Other Changes 🧹
* KRPC-183 Add little-endian platform guard to native protobuf codec by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/646
* Add fix-issue skill for autonomous YT issue resolution by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/652
* KRPC-568: Skip testCancelServer on wasmWasi due to EAGAIN flakiness by @ai-agent-kxrpc[bot] in https://github.com/Kotlin/kotlinx-rpc/pull/677
* KRPC-584: Skip testClientCancellationCancelsStream on wasmWasi (flaky) by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/693
* Varoius fixes to AI automation by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/698
* Update commit requirements by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/701
* fix bot-pr-title.yml and skill by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/706

## New Contributors
* @ai-agent-kxrpc[bot] made their first contribution in https://github.com/Kotlin/kotlinx-rpc/pull/653

**Full Changelog**: https://github.com/Kotlin/kotlinx-rpc/compare/0.11.0-grpc-187...0.11.0-grpc-188

# 0.11.0-grpc-187
> Published 2 April 2026

### Bug fixes 🐛
* pb: Add `this` qualifier for fields in generated `hashCode` methods by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/642

### Infra 🚧
* pb+grpc: Prebuild c-interop binaries by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/635

### Other Changes 🧹
* Added AI guidelines for ... everything? (#640, KRPC-530, KRPC-529) by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/640
* Updated Yarn deps for Kotlin/Js/Wasm by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/641

**Full Changelog**: https://github.com/Kotlin/kotlinx-rpc/compare/0.11.0-grpc-186...0.11.0-grpc-187

# 0.11.0-grpc-186
> Published 27 March 2026

> **This is a development preview release.** APIs are subject to change and may break without notice in future versions.

### Features 🎉
* pb: Use ByteString for bytes field instead of ByteArray by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/621
* pb: Use static defaults for generated protobuf messages (KRPC-520) by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/629

### Bug fixes 🐛
* protoc-gen: fix star imports issue by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/624
* Fix dokka CC issues and xcode on CI by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/637
* KRPC-522 Build is broken for AGP projects by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/636

### Documentation 📗
* Add Gradle Plugin APIs to dokka by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/628
* Add version notes to gRPC related APIs by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/631
* Added imports to examples by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/638

### Infra 🚧
* Exporting issues to YT actions by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/625
* Fix yt export by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/626
* Add test retries plugin by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/632

**Full Changelog**: https://github.com/Kotlin/kotlinx-rpc/compare/0.11.0-grpc-185...0.11.0-grpc-186

# 0.11.0-grpc-185
> Published 12 March 2026

> **This is a development preview release.** APIs are subject to change and may break without notice in future versions.

## Overview

This release introduces **gRPC and Protocol Buffers support** for kotlinx-rpc — a Kotlin Multiplatform
implementation of gRPC with native protobuf serialization.

Two approaches are supported:
- **Schema-first** — define services and messages in `.proto` files, and the Gradle plugin generates
  idiomatic Kotlin code with `suspend` functions, `Flow`-based streaming, and type-safe message builders.
  See the [gRPC configuration](https://kotlin.github.io/kotlinx-rpc/grpc-configuration.html) and
  [generated code](https://kotlin.github.io/kotlinx-rpc/grpc-generated-code.html) docs.
- **Proto-less** — write gRPC service interfaces directly in Kotlin with any serialization format
  (`kotlinx.serialization`, custom `GrpcMarshaller`, etc.), no `.proto` files needed.
  See the [gRPC services](https://kotlin.github.io/kotlinx-rpc/grpc-services.html) docs.

**Supported gRPC workflows:**
- Unary RPC (request-response)
- Server streaming (server returns `Flow`)
- Client streaming (client sends `Flow`)
- Bidirectional streaming (both sides use `Flow`)
- Client and server interceptors
- TLS encryption and call credentials
- Call metadata (headers and trailers)
- Timeout, gzip compression, and keepalive support
- Ktor server integration
- Status exception handling
- proto-less gRPC services

**Supported protobuf features:**
- Proto2, proto3, and editions 2023 syntax
- All scalar types, enums, repeated fields, maps, oneof, nested messages
- Optional types and field presence tracking
- Extensions and groups (deprecated proto2 feature)
- Well-Known Types (bundled with the runtime)
- Unknown field propagation
- Full protobuf conformance test compliance
- Custom serialization via `kotlinx.serialization` or custom `GrpcMarshaller`

**Supported platforms:** JVM, Android, iOS, macOS, Linux.

### Features 🎉
* gRPC initial implementation by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/262
* Simplified gRPC Gradle configuration by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/281
* Internal vs public codegen separation in gRPC (KRPC-162) by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/285
* Reference types by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/291
* Enum support by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/294
* Optional types support (KRPC-142) by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/295
* Repeated types (KRPC-143) by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/328
* Nested types (KRPC-146) by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/331
* OneOf types (KRPC-147) by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/332
* Map types (KRPC-145) by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/334
* Streaming support (unary, server, client, bidirectional) by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/389
* gRPC Ktor server plugin by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/393
* Native initial setup with C++/C/Kotlin interface by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/400
* Wire format encoder and decoder by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/412
* Proto generation for common (JVM and Native) by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/415
* Common APIs for gRPC Services, Client, and Server by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/419
* Field presence tracking, required field enforcing, and MessageCodec generation by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/421
* Enum and oneof field generation by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/426
* gRPC service generation in the compiler plugin by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/428
* Sub-messages (recursive, nested, repeated) by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/430
* Map support in protobuf codec by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/434
* Exceptions and skip unknown fields by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/437
* Native client calls support by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/452
* iOS support (arm64, x64, simulatorArm64) by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/458
* Linux support (arm64, x64) by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/466
* Native server implementation by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/469
* TLS credentials support (client and server) by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/471
* Deprecated groups support by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/472
* Enable all conformance tests by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/473
* Client and server interceptor API by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/484
* `Grpc.Method` annotation by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/487
* Comments support in generated code by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/488
* Deprecated options support by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/489
* `hashCode`, `equals` and `toString` for generated messages by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/490
* Call metadata — headers and trailers by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/517
* Timeout support by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/525
* gzip compression support by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/527
* Keepalive support by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/528
* Call credentials by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/530
* Add missing Apple targets by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/533
* Full KMP support for the Gradle Plugin by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/534
* Status exception API refactoring by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/536
* `copy` method for generated messages by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/539
* Presence check support by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/540
* Android source sets support by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/542
* Unknown field propagation by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/557
* Add `protoServiceName` to `@Grpc` annotation by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/563
* Add `CodecConfig` and `codec` function by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/565
* `ProtobufConfig` with `discardUnknownFields` option by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/569
* `@GeneratedProtoMessage` annotation and descriptor object by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/572
* Shortest unambiguous names in generated code by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/573 and https://github.com/Kotlin/kotlinx-rpc/pull/575
* Platform options for the Gradle plugin by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/574
* Well-known `Any` extension functions by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/577
* Companion object generation moved to the compiler plugin by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/586
* Extensions support by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/587
* MARSHALLER and DESCRIPTOR objects for group messages by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/589
* Message recursion limit (KRPC-192) by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/594
* `descriptor.proto` generation by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/600

### Bug fixes 🐛
* Fix JPMS for gRPC by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/390
* Fix generation run for imported files by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/409
* Tasks caching by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/410
* Protobuf conformance fixes by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/454
* Fix service names in the generated descriptor by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/457
* Fix `onReady()` listener delegation — native server streaming fix (KRPC-220) by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/477
* Fix 32-bit target APIs by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/537
* Fix retry behavior for client RPC calls by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/545
* Fix protobuf size calculation for repeated fields and maps by @fabiocarneiro in https://github.com/Kotlin/kotlinx-rpc/pull/566
* Add `grpc-marshaller` dependency to `protobuf-core` (KRPC-219) by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/595
* AGP 9.0 support by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/596
* Fix unknown fields in nested messages by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/599

### Documentation 📗
* KMP sample project by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/474
* gRPC and Protobuf documentation by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/598 and https://github.com/Kotlin/kotlinx-rpc/pull/604

### Infra 🚧
* Set up protobuf conformance tests by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/447
* Pre-built gRPC library to avoid long compilation times by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/461
* Splitting core module into client and server by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/504
* Konan LLVM bundle resolution pinning by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/579
* Gradle 9.4 support by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/597

### Other Changes 🧹
* Protoc-gen-kotlin-multiplatform as an included build by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/411
* Gradle plugin tests by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/413
* Fix condition for non-JVM projects by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/417
* Protoc-plugin intermediate model refactoring by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/418
* Integration tests for gRPC + Protoc generated files by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/444
* Remove `InputStream` abstraction in common by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/571
* Konan LLVM bundle mapping update by @Jozott00 in https://github.com/Kotlin/kotlinx-rpc/pull/585

**Full Changelog**: https://github.com/Kotlin/kotlinx-rpc/compare/0.10.2...0.11.0-grpc-185

# 0.10.4
> Published 17 September 2026

### Features 🎉
* Update Kotlin to 2.4.0 by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/761

**Full Changelog**: https://github.com/Kotlin/kotlinx-rpc/compare/0.10.3...0.10.4

# 0.10.3
> Published 23 June 2026

### Bug fixes 🐛
* KRPC-560: Fix Native segfault in callables property itable dispatch (… by @eminasljivic in https://github.com/Kotlin/kotlinx-rpc/pull/728

**Full Changelog**: https://github.com/Kotlin/kotlinx-rpc/compare/0.10.2...0.10.3

# 0.10.2
> Published 15 February 2026

### Features 🎉
* Kotlin 2.3.0 and 2.3.20-Beta1 by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/553

### Bug fixes 🐛
* Hide compiler generated code by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/555

### Infra 🚧
* Fixes by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/532
* Update space links by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/554

### Other Changes 🧹
* Added KEFS xml to git by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/531

**Full Changelog**: https://github.com/Kotlin/kotlinx-rpc/compare/0.10.1...0.10.2

# 0.10.1
> Published 27 October 2025

### Features 🎉
* Kotlin 2.2.21 Support by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/519 
* Expose RpcServiceDescriptor.callables by @rnett in https://github.com/Kotlin/kotlinx-rpc/pull/516
* Added watchosDeviceArm64 and watchosArm32 targets to kRPC by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/513

### Bug fixes 🐛
* Fix one more ClosedSendChannelException by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/514
* Fix scope initialization on the kRPC Client by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/505
* Fix wording for the `perCallBufferSize` docs by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/500

### Infra 🚧
* Added readme safeguard by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/515
* Fixed kRPC compatibility tests by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/518
* Update compiler tests infra by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/510

## New Contributors
* @rnett made their first contribution in https://github.com/Kotlin/kotlinx-rpc/pull/516

**Full Changelog**: https://github.com/Kotlin/kotlinx-rpc/compare/0.10.0...0.10.1

# 0.10.0
> Published 7 October 2025

## Overview
This release brings a lot of changes, work:
- Kotlin 2.2.20 and 2.2.10 support
- kRPC: Backpressure

To read about the backpressure feature, 
see the updated [kRPC Configuration](https://kotlin.github.io/kotlinx-rpc/configuration.html#connector-dsl) page.

### Breaking Changes 🔴
* Allow suspend calls inside ktor rpc builder #433 by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/439

### Features 🎉
* Kotlin 2.2.20 by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/478
* Kotlin 2.2.10 by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/456
* kRPC: Backpressure by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/462
* Add support for Wasm/Wasi to krpc #465 by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/480

### Bug fixes 🐛
* Add collect once check for client streams by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/431
* Fix diagnostic rendering for compiler plugins checkers by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/432
* fix wrong unchecked null cast (potential NPE) by @y9maly in https://github.com/Kotlin/kotlinx-rpc/pull/445

### Documentation 📗
* Docs for gRPC with Ktor by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/394
* Add a doc for KMP source sets with gRPC by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/405
* Update strict-mode.topic by @BierDav in https://github.com/Kotlin/kotlinx-rpc/pull/440
* Update grpc-configuration.topic by @flockbastian in https://github.com/Kotlin/kotlinx-rpc/pull/450
* Added docs for release by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/482
* Fix typo in docs grpc-configuration.topic by @sebaslogen in https://github.com/Kotlin/kotlinx-rpc/pull/495

### Infra 🚧
* Fix docs yaml and signing tasks by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/404
* Fix jdk resolution problems on CI by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/406
* Use compat-patrouille for compatibility settings by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/438

### Other Changes 🧹
* Fix how we create 'publishMavenArtifact' tasks by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/416
* Update grpc-sample app by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/425
* Fix LV and signing by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/424
* Update ktor-all-platforms-app sample to sync service creation by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/455
* Added Ktor closure tests and Cancellation tests, + minor fixes  by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/479
* Fix flaky tests by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/481

## New Contributors
* @flockbastian made their first contribution in https://github.com/Kotlin/kotlinx-rpc/pull/450
* @y9maly made their first contribution in https://github.com/Kotlin/kotlinx-rpc/pull/445
* @sebaslogen made their first contribution in https://github.com/Kotlin/kotlinx-rpc/pull/495

**Full Changelog**: https://github.com/Kotlin/kotlinx-rpc/compare/0.9.1...0.10.0

# 0.9.1
> Published 17 July 2025

### Bug fixes 🐛
* Support nullable contextual serializers by @yakivy in https://github.com/Kotlin/kotlinx-rpc/pull/392
* Make WS plugin installation for Ktor server more flexible by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/398
* Make KtorRpcClient inherit KrpcClient by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/396

### Documentation 📗
* Update gRPC doc by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/391
* Add stub targets tags for platforms table by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/397

### Infra 🚧
* Remove the monitor application by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/388

### Other Changes 🧹
* Update version for 0.9.0-SNAPSHOT by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/387

**Full Changelog**: https://github.com/Kotlin/kotlinx-rpc/compare/0.8.1...0.9.1

# 0.8.1
> Published 9 July 2025

### Bug fixes 🐛
* Propagate transport coroutine context by @yakivy in https://github.com/Kotlin/kotlinx-rpc/pull/374
* Fix compiler bugs by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/382
* kRPC client initialization is not single shot by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/385

### Documentation 📗
* Grpc sample update by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/371
* Fix dokka API button for all modules by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/381

### Infra 🚧
* Update pages publication and api link by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/375
* Added artifacts validation by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/377

### Other Changes 🧹
* Ci updates by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/370
* Updated CSM sources for template generation by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/372
* Update strict-mode.topic by @BierDav in https://github.com/Kotlin/kotlinx-rpc/pull/380
* Update Ktor to 3.2.1 and samples by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/383

## New Contributors
* @yakivy made their first contribution in https://github.com/Kotlin/kotlinx-rpc/pull/374
* @BierDav made their first contribution in https://github.com/Kotlin/kotlinx-rpc/pull/380

**Full Changelog**: https://github.com/Kotlin/kotlinx-rpc/compare/0.8.0...0.8.1

# 0.8.0
> Published 30 June 2025

## Overview
This release brings a lot of changes, including breaking changes:
- Kotlin 2.2.0 Update
- Decoupling of `kotlinx.serialization` from the core functionality
- Simplifying lifetime schema (services lost their `CoroutineScope`)
- Irreversible enforcement of the [strict mode](https://kotlin.github.io/kotlinx-rpc/strict-mode.html)

These changes significantly reduce the number of footguns and improve the overall usability of the library.

Additionally, the internal structure of kRPC protocol and our compiler plugin reduced its complexity. 
That allows us to provide better quality in future releases
(and this also applies to gRPC, even though in this particular release it was not a priority).

For the full list of changes that require migration,
see the [Migration Guide](https://kotlin.github.io/kotlinx-rpc/0-8-0.html).

## Docs update

We added three new documentation sections:
- [API Reference](https://kotlin.github.io/kotlinx-rpc/api/index.html) 
- [Platform compatibility overview](https://kotlin.github.io/kotlinx-rpc/platforms.html) 
- [Changelog](https://kotlin.github.io/kotlinx-rpc/changelog.html) in the web

### Features 🎉
* Serialization decoupling by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/354
* Update Kotlin to 2.2.0 by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/359

### Breaking Changes 🔴
* [Meta] Strict mode, deprecations, lifetime by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/353

### Bug fixes 🐛
* Fix compilation for standalone k2 module by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/350
* Fix Pupperteer Version by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/355

### Documentation 📗
* Platforms Table and docs by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/356
* Dokka  by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/357
* Add Changelog.md to Docs by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/358
* Onboarding by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/363

### Other Changes 🧹
* Advance version to 0.8.0-SNAPSHOT by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/340
* Update README.md to use non-suspend flows by @brokenhappy in https://github.com/Kotlin/kotlinx-rpc/pull/342
* Fix kotlin master builds by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/345
* Simplify Gradle Configs by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/360

## New Contributors
* @brokenhappy made their first contribution in https://github.com/Kotlin/kotlinx-rpc/pull/342

**Full Changelog**: https://github.com/Kotlin/kotlinx-rpc/compare/0.7.0...0.8.0

# 0.7.0
> Published 13 May 2025

## Announcement
This release enforces ERROR as a default reporting level for APIs that are forbidden by the strict mode.
You can still change the level manually, but in `0.8.0` strict mode will be enforced irreversibly.

### Breaking Changes 🔴
* Change strict mode to level ERROR by default by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/338

### Other Changes 🧹
* Update Kotlin to 2.1.21 by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/337
* Version 0.7.0-SNAPSHOT by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/325
* Samples: version 0.6.2 by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/326
* 2.2.0 compiler migration by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/335

**Full Changelog**: https://github.com/Kotlin/kotlinx-rpc/compare/0.6.2...0.7.0

# 0.6.2
> Published 17 April 2025

### Bug fixes 🐛
* Fix flows that emit Units by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/323

**Full Changelog**: https://github.com/Kotlin/kotlinx-rpc/compare/0.6.1...0.6.2

# 0.6.1
> Published 11 April 2025

### Bug fixes 🐛
* Fix bidirectional flows in non-suspend streams by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/316
* Fix KRPC-173 (#315) by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/317

**Full Changelog**: https://github.com/Kotlin/kotlinx-rpc/compare/0.6.0...0.6.1

# 0.6.0
> Published 4 April 2025

### Features 🎉
* 2.1.20 by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/309
* Non suspend flow by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/299

### Documentation 📗
* Update gRPC Docs and Sample by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/284

### Infra 🚧
* Update monitior by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/282
* Fix build config for for-ide builds by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/287
* Update build for custom KC versions by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/293
* Fix kotlin master compilation by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/306

### Other Changes 🧹
* Upgrade Gradle to 8.12.1 by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/286
* Version 0.6.0-SNAPSHOT by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/283
* Update leftover sources from jvm-only to kmp by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/300
* KRPC-129 Move compatibility tests from Toolbox to Kotlin RPC repo by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/304
* Dependency bump by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/303
* Better compiler error message for checked annotations by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/302

**Full Changelog**: https://github.com/Kotlin/kotlinx-rpc/compare/0.5.1...0.6.0

# 0.5.1
> Published 12 February 2025

### Features 🎉
* 2.1.10 by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/271

### Documentation 📗
* Fix typo in README.md by @SebastianAigner in https://github.com/Kotlin/kotlinx-rpc/pull/266
* Added IDE plugin docs by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/273

### Infra 🚧
* Update for IDE configs by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/272
* Added python deps automerge by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/276

### Other Changes 🧹
* Update README.md by @pambrose in https://github.com/Kotlin/kotlinx-rpc/pull/268
* Added monitor app for deps publication by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/265
* Fix kotlin master by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/274
* Fix println tests by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/277
* Update Python Monitor Dependencies by @renovate in https://github.com/Kotlin/kotlinx-rpc/pull/278

## New Contributors
* @SebastianAigner made their first contribution in https://github.com/Kotlin/kotlinx-rpc/pull/266
* @pambrose made their first contribution in https://github.com/Kotlin/kotlinx-rpc/pull/268

**Full Changelog**: https://github.com/Kotlin/kotlinx-rpc/compare/0.5.0...0.5.1

# 0.5.0
> Published 27 January 2025

### Features 🎉
* Update Service Descriptors Generation by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/227
* Kotlin 2.1.0 by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/244
* Added basic CheckedTypeAnnotation impl with compiler plugin check by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/240
* Strict mode by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/243

### Breaking Changes 🔴
* Api naming by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/236
* Update Service Descriptors Generation by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/227
* Added basic CheckedTypeAnnotation impl with compiler plugin check by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/240

### Deprecations ⚠️
* Api naming by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/236
* Strict mode by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/243

### Infra 🚧
* Update the project structure to work with kotlin-master by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/234
* Fixed version formatting with ENV vars by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/235
* Fix Kotlin master compilation by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/245
* Opt-out from annotations type safety analysis by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/246

### Other Changes 🧹
* Added test for non-serializable params by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/237
* Updated descriptor to use `RpcType` instead of `KType` directly by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/239

**Full Changelog**: https://github.com/Kotlin/kotlinx-rpc/compare/0.4.0...0.5.0

# 0.4.0
> Published 5 November 2024

### Features 🎉
* Experimental support for: KRPC-125 Manual stream scope management by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/214
* Introduce @Rpc annotation by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/216
* Support Kotlin 2.0.21 and 2.0.20 by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/217

### Breaking Changes 🔴
* Introduce @Rpc annotation by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/216
* Remove support for Kotlin versions prior to 2.0 by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/218

### Infra 🚧
* Added proxy repository settings by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/191
* Added Kotlin for ide configs to project by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/219

### Bug fixes 🐛
* Fix for KT-41082 by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/225

### Other Changes 🧹
* Bump core deps by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/220

**Full Changelog**: https://github.com/Kotlin/kotlinx-rpc/compare/0.3.0...0.4.0

# 0.3.0
> Published 1 October 2024

### Features 🎉
* Wasm Support by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/190

### Breaking Changes 🔴
* Move kRPC declarations from core by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/186

### Bug fixes 🐛
* Fix kotlin/js code and samples by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/179
* Fix regression of nested declarations in RPC interfaces by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/181

### Documentation 📗
* Wording fixes by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/175

### Infra 🚧
* Infra enhancements by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/206
* Fixed Wasm Publication by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/208
* Update renovate configs by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/185
* Configure JPMS checks by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/187
* Update some ide configs by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/188
* Added Gradle Doctor to the build by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/189
* Added build cache and develocity plugin by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/192
* Support variable Kotlin and project versions by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/201
* Update renovate and some deps by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/198

### Other Changes 🧹
* Bump version to 0.3.0-SNAPSHOT by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/174
* Fix compiler tests after #172 by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/180
* Remove unused and inactive annotation by @kez-lab in https://github.com/Kotlin/kotlinx-rpc/pull/182
* Use built-in JsClass getter by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/184
* Update actions/configure-pages action to v5 by @renovate in https://github.com/Kotlin/kotlinx-rpc/pull/200
* Update Samples dependencies by @renovate in https://github.com/Kotlin/kotlinx-rpc/pull/199
* Update Core dependencies (non-major) by @renovate in https://github.com/Kotlin/kotlinx-rpc/pull/194
* Update Core dependencies (non-major) by @renovate in https://github.com/Kotlin/kotlinx-rpc/pull/205

## New Contributors
* @kez-lab made their first contribution in https://github.com/Kotlin/kotlinx-rpc/pull/182

**Full Changelog**: https://github.com/Kotlin/kotlinx-rpc/compare/0.2.4...0.3.0

# 0.2.4
> Published 20 August 2024

### Features
* KRPC-18 Add K2 and IR code generation plugins, preserve KSP for K1 by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/105
* Added 1.9.25 and 2.0.10 Kotlin Versions by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/168

### Bug fixes
* KRPC-101 Check if the entire stream is not already closed. by @pikinier20 in https://github.com/Kotlin/kotlinx-rpc/pull/158
* KRPC-119 Exception Deserialization by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/170
* Fix compilation on Kotlin/Native by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/172

### Infra
* Add issue templates by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/167

## New Contributors
* @pikinier20 made their first contribution in https://github.com/Kotlin/kotlinx-rpc/pull/158

**Full Changelog**: https://github.com/Kotlin/kotlinx-rpc/compare/0.2.2...0.2.4

# 0.2.2
> Published 5 August 2024

### Bug fixes
* Fix log error messages by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/139
* KRPC-97 Race condition in stream cancellation locks the transport by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/138
* Fix call cancellation by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/141

**Full Changelog**: https://github.com/Kotlin/kotlinx-rpc/compare/0.2.1...0.2.2


# 0.2.1
> Published 1 July 2024

### Breaking changes
Release contains breaking changes, see the [migration guide](https://kotlin.github.io/kotlinx-rpc/0-2-0.html)

* Update the project structure to use a new versioning by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/92
* Consistent module structure by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/114
* KRPC-63 Reorganize modules into a logical structure by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/110

### Features
* KRPC-62 WebSocketSession KtorRPCClient by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/107

### Bug fixes
* Fix typo by @fatalistt in https://github.com/Kotlin/kotlinx-rpc/pull/76
* Fix README by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/79
* Remove todos from repo links by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/85
* Fix typo in README.md by @zhelenskiy in https://github.com/Kotlin/kotlinx-rpc/pull/87
* Fix KDoc reference by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/103
* Fix native targets compiler plugins (#93) by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/112

### Deprecations
* KRPC-59 streamScoped has internal package by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/104

### Documentation
* Updated links on the docs website by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/71
* Added search indexes publication to Algolia action by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/73
* Fix algolia artifact in GH Actions by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/80
* Docs: Add structure to existing content by @vnikolova in https://github.com/Kotlin/kotlinx-rpc/pull/86
* Added build and test docs on PR by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/97
* Fixed GH Actions for docs by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/99
* Disable docs website autoupdate by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/108
* KRPC-60 Update docs to match the new versioning scheme by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/109

### Infra
* Update version to 0.1.1-SNAPSHOT by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/64
* Version updates by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/72
* Signing and Publication by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/74
* IDEA. Issue links by @turansky in https://github.com/Kotlin/kotlinx-rpc/pull/96
* IDEA. Vector icon by @turansky in https://github.com/Kotlin/kotlinx-rpc/pull/98
* KRPC-71 Type-safe project accessors by @Mr3zee in https://github.com/Kotlin/kotlinx-rpc/pull/106

## New Contributors
* @jvmusin made their first contribution in https://github.com/Kotlin/kotlinx-rpc/pull/69
* @fatalistt made their first contribution in https://github.com/Kotlin/kotlinx-rpc/pull/76
* @zhelenskiy made their first contribution in https://github.com/Kotlin/kotlinx-rpc/pull/87
* @turansky made their first contribution in https://github.com/Kotlin/kotlinx-rpc/pull/96
* @vnikolova made their first contribution in https://github.com/Kotlin/kotlinx-rpc/pull/86

**Full Changelog**: https://github.com/Kotlin/kotlinx-rpc/compare/0.1.0...0.2.1
