# Changelog

This page contains all changes throughout releases of the library.

## Unreleased

### Migration from 0.11.0-grpc-190 {id=Migration_from_0.11.0-grpc-190_Unreleased}

#### Oneof fields {id=Oneof_fields_Unreleased}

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

#### Custom gRPC marshallers {id=Custom_gRPC_marshallers_Unreleased}

gRPC custom marshallers now implement `prepare(value): GrpcEncodedMessage` and
`decode(reader: GrpcMessageReader)`. The previous `encode(value): Source` and
`decode(source: Source)` methods have been removed. Use `StreamingGrpcMarshaller`
for formats that need buffering to determine size, and the `encodeToByteArray`,
`encodeToBuffer`, `decodeFromByteArray`, or `decodeFromSource` helpers outside
a gRPC runtime. Regenerate protobuf code with the updated protoc plugin.

#### gRPC client fixes {id=gRPC_client_fixes_Unreleased}

* Unary and server-streaming calls fail with `INTERNAL` when an interceptor supplies no request or more than one.
* Re-collecting a response `Flow` uses fresh copies of the call headers and options, so interceptors never mutate the caller's instances.
* Metadata keys are case-insensitive on the JVM, and empty or bare `-bin` metadata names are rejected.
* On Kotlin/Native, `onHeaders` is always delivered before the first response message.

#### gRPC client on Apple platforms {id=gRPC_client_on_Apple_platforms_Unreleased}

The gRPC clients on iOS, macOS, tvOS, and watchOS now use grpc-swift-2 with Network.framework instead of gRPC Core.
Minimum platform versions: iOS 18, macOS 15, tvOS 18, watchOS 11. They also require Swift tools 6.3 or newer and Xcode linkage setup in the consuming app.

Read more in the docs: https://kotlin.github.io/kotlinx-rpc/grpc-configuration.html#grpc-ios-xcode

#### gRPC server lifecycle {id=gRPC_server_lifecycle_Unreleased}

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

#### gRPC server on Kotlin/Native {id=gRPC_server_on_Kotlin/Native_Unreleased}

The gRPC server supports the JVM only. The `kotlinx-rpc-grpc-server` and
`kotlinx-rpc-grpc-ktor-server` modules no longer publish Kotlin/Native artifacts.

#### gRPC client on Linux {id=gRPC_client_on_Linux_Unreleased}

The Linux targets `linuxX64` and `linuxArm64` are removed from the `kotlinx-rpc-grpc-core`,
`kotlinx-rpc-grpc-client`, and `kotlinx-rpc-grpc-marshaller-kotlinx-serialization` modules.

#### Protobuf Gradle tasks {id=Protobuf_Gradle_tasks_Unreleased}

Replace `bufGenerate<SourceSet>` with `protobufGenerate<SourceSet>` in Gradle build scripts.
In imports and type references, replace `BufGenerateTask` with `ProtobufGenerateTask`.

#### Protobuf packages {id=Protobuf_packages_Unreleased}

Replace `kotlinx.rpc.protobuf` with `kotlinx.protobuf` in Kotlin and Java imports.
Replace `com.google.protobuf.kotlin` with `com.google.protobuf.kotlinx` for well-known types.
Regenerate your Protobuf and gRPC sources with the updated protoc plugins.

#### Protobuf runtime {id=Protobuf_runtime_Unreleased}

The protobuf runtime is pure Kotlin on all platforms:

* On the JVM, `protobuf-lite` doesn't depend on `protobuf-javalite`. On native, it doesn't depend on the protobuf native shim.
* The encoder writes a lone surrogate in a string as `?` on all platforms.
* The decoder reads the whole input of a message on all platforms.
* If a custom `GrpcMessageReader` reports a wrong `remaining` value, decoding fails with `ProtobufDecodingException`.
* If a custom `GrpcMessageWriter` reports a wrong `remaining` value, encoding fails with `ProtobufEncodingException`.

## 0.11.0-grpc-190
> Published 17 Sep 2026

**Full Changelog**: [0.11.0-grpc-189...0.11.0-grpc-190](https://github.com/Kotlin/kotlinx-rpc/compare/0.11.0-grpc-189...0.11.0-grpc-190)

### Migration from 0.10.0-grpc-189 {id=Migration_from_0.10.0-grpc-189_0_11_0-grpc-190}

Several things have changed in this release.
Please update your code accordingly.

#### Method names {id=Method_names_0_11_0-grpc-190}

All gRPC method names and protobuf message fields are now generated in lowerCamelCase by default.
Use `rpc.buf.generate.camelCaseNames` property in Gradle DSL to disable this behavior.

### Changes {id=Changes_0_11_0-grpc-190}

#### Features 🎉 {id=Features_0_11_0-grpc-190}
* "protoc-gen" Add an option to generate lowerCamelCase gRPC method names by [@hondaya14](https://github.com/hondaya14) in [#725](https://github.com/Kotlin/kotlinx-rpc/pull/725)
* KRPC-585: Define BSR in Gradle plugin by [@eminasljivic](https://github.com/eminasljivic) in [#739](https://github.com/Kotlin/kotlinx-rpc/pull/739)
* Update Kotlin to 2.4.0 by [@Mr3zee](https://github.com/Mr3zee) in [#761](https://github.com/Kotlin/kotlinx-rpc/pull/761)

#### Bug fixes 🐛 {id=Bug_fixes_0_11_0-grpc-190}
* Fix unhandled exception crash in NativeClientCall.runBatch on iOS by [@ArturRahimzyanov](https://github.com/ArturRahimzyanov) in [#750](https://github.com/Kotlin/kotlinx-rpc/pull/750)
* KXRPC-673: Import proto configurations from imported source set by [@eminasljivic](https://github.com/eminasljivic) in [#755](https://github.com/Kotlin/kotlinx-rpc/pull/755)
* KXRPC-679: Fix shim klib linking for Kotlin 2.4.20+ by [@Jozott00](https://github.com/Jozott00) in [#762](https://github.com/Kotlin/kotlinx-rpc/pull/762)

#### Infra 🚧 {id=Infra_0_11_0-grpc-190}
* docs ci fix by [@Mr3zee](https://github.com/Mr3zee) in [#745](https://github.com/Kotlin/kotlinx-rpc/pull/745)
* Added intellij-dependencies Space repo to publication targets by [@Mr3zee](https://github.com/Mr3zee) in [#758](https://github.com/Kotlin/kotlinx-rpc/pull/758)
* Add Github Stack Skill by [@Jozott00](https://github.com/Jozott00) in [#764](https://github.com/Kotlin/kotlinx-rpc/pull/764)

#### Other Changes 🧹 {id=Other_Changes_0_11_0-grpc-190}
* Remove watchosArm32 target and adjust to new kotlin version by [@eminasljivic](https://github.com/eminasljivic) in [#751](https://github.com/Kotlin/kotlinx-rpc/pull/751)
* Fix compiler plugin compilation against Kotlin master 2.5.0 by [@Mr3zee](https://github.com/Mr3zee) in [#757](https://github.com/Kotlin/kotlinx-rpc/pull/757)

### New Contributors {id=New_Contributors_0_11_0-grpc-190}
* [@ArturRahimzyanov](https://github.com/ArturRahimzyanov) made their first contribution in [#750](https://github.com/Kotlin/kotlinx-rpc/pull/750)
* [@hondaya14](https://github.com/hondaya14) made their first contribution in [#725](https://github.com/Kotlin/kotlinx-rpc/pull/725)


## 0.11.0-grpc-189
> Published 7 Jul 2026

**Full Changelog**: [0.11.0-grpc-188...0.11.0-grpc-189](https://github.com/Kotlin/kotlinx-rpc/compare/0.11.0-grpc-188...0.11.0-grpc-189)

### Migration from 0.10.0-grpc-188 {id=Migration_from_0.10.0-grpc-188_0_11_0-grpc-189}

Several things have changed in this release. 
Please update your code accordingly.

#### Artifact names {id=Artifact_names_0_11_0-grpc-189}

`org.jetbrains.kotlinx:kotlinx-rpc-protobuf-api` was changed to `org.jetbrains.kotlinx:kotlinx-rpc-protobuf-lite`.
`org.jetbrains.kotlinx:kotlinx-rpc-protobuf-core` was changed to `org.jetbrains.kotlinx:kotlinx-rpc-protobuf`.

#### Nullability {id=Nullability_0_11_0-grpc-189}

All Protobuf messages are not nullable any more. 
If the value was not set - the default will be returned. 
This aligns us with the core principles of Protobuf and explicit presence.
However, to ensure Kotlin's nullability is still used, we provide a way to generate nullable getters.
Use `rpc.protoc.buf.generate.optionalFieldOrNullGetters` property for this.
Read more in the docs: https://kotlin.github.io/kotlinx-rpc/grpc-generated-code.html#grpc-optional-fields-and-clearing

#### Deprecated Apple Target {id=Deprecated_Apple_Target_0_11_0-grpc-189}

Apple Targets `macosX64`, `tvosX64`, and `watchosX64` were removed from publication.
They are officially deprecated in Kotlin.

#### Other  {id=Other_0_11_0-grpc-189}

Exception `Message '<messageName>' is missing a required field: <fieldName>` 
is now `ProtobufException` instead of `ProtobufDecodingException`.

### Changes {id=Changes_0_11_0-grpc-189}

#### Features 🎉 {id=Features_0_11_0-grpc-189}
* KRPC-238: Add proto and protoImport dependency configurations to Gradle plugin by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#679](https://github.com/Kotlin/kotlinx-rpc/pull/679)
* protoc-gen: Refactor optional field generation (KRPC-262) by [@Jozott00](https://github.com/Jozott00) in [#644](https://github.com/Kotlin/kotlinx-rpc/pull/644)
* gRPC: Enable iOS targets for grpc-server by [@mlilienberg](https://github.com/mlilienberg) in [#741](https://github.com/Kotlin/kotlinx-rpc/pull/741)
* gRPC: Add channel-level userAgent configuration to client by [@mlilienberg](https://github.com/mlilienberg) in [#742](https://github.com/Kotlin/kotlinx-rpc/pull/742)

#### Breaking Changes 🔴 {id=Breaking_Changes_0_11_0-grpc-189}
* KRPC-598: Use RegularFileProperty/DirectoryProperty for buf task outputs by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#714](https://github.com/Kotlin/kotlinx-rpc/pull/714)
* Remove 2.1 Kotlin support and add 2.4 to docs by [@Mr3zee](https://github.com/Mr3zee) in [#724](https://github.com/Kotlin/kotlinx-rpc/pull/724)
* KRPC-607 Updated protobuf dependency graph to make it light by [@Mr3zee](https://github.com/Mr3zee) in [#738](https://github.com/Kotlin/kotlinx-rpc/pull/738)

#### Bug fixes 🐛 {id=Bug_fixes_0_11_0-grpc-189}
* Fixed kotlin master builds and for-ide deps + master compat by [@Mr3zee](https://github.com/Mr3zee) in [#723](https://github.com/Kotlin/kotlinx-rpc/pull/723)
* Fix compiler plugin compatibility with Kotlin 2.4.20 by [@eminasljivic](https://github.com/eminasljivic) in [#727](https://github.com/Kotlin/kotlinx-rpc/pull/727)
* Fix getValueArgumentVS by [@Mr3zee](https://github.com/Mr3zee) in [#732](https://github.com/Kotlin/kotlinx-rpc/pull/732)
* KRPC-609 Apple OS min values by [@Mr3zee](https://github.com/Mr3zee) in [#737](https://github.com/Kotlin/kotlinx-rpc/pull/737)
* gRPC: Race condition in requests; Request flow subscription fix by [@Mr3zee](https://github.com/Mr3zee) in [#740](https://github.com/Kotlin/kotlinx-rpc/pull/740)

#### Infra 🚧 {id=Infra_0_11_0-grpc-189}
* Updated actions by [@Mr3zee](https://github.com/Mr3zee) in [#715](https://github.com/Kotlin/kotlinx-rpc/pull/715)
* Move around, rename, and fortify scripts by [@Mr3zee](https://github.com/Mr3zee) in [#743](https://github.com/Kotlin/kotlinx-rpc/pull/743)

#### Other Changes 🧹 {id=Other_Changes_0_11_0-grpc-189}
* Use providers.gradleProperty for Gradle plugin property lookups by [@nataphon-ktsystems](https://github.com/nataphon-ktsystems) in [#726](https://github.com/Kotlin/kotlinx-rpc/pull/726)
* Remove depraceted targets + add androidNative to core and kRPC by [@Mr3zee](https://github.com/Mr3zee) in [#731](https://github.com/Kotlin/kotlinx-rpc/pull/731)
* KRPC-620 Protobuf codegen fixes for small bugs and code smells by [@Mr3zee](https://github.com/Mr3zee) in [#733](https://github.com/Kotlin/kotlinx-rpc/pull/733)
* Update grpc, protobuf, and buf versions, supported editions 2024 by [@Mr3zee](https://github.com/Mr3zee) in [#736](https://github.com/Kotlin/kotlinx-rpc/pull/736)
* Fix logger memory leak from per-instance logger names by [@nickjn92](https://github.com/nickjn92) in [#734](https://github.com/Kotlin/kotlinx-rpc/pull/734)

### New Contributors {id=New_Contributors_0_11_0-grpc-189}
* [@nataphon-ktsystems](https://github.com/nataphon-ktsystems) made their first contribution in [#726](https://github.com/Kotlin/kotlinx-rpc/pull/726)
* [@mlilienberg](https://github.com/mlilienberg) made their first contribution in [#741](https://github.com/Kotlin/kotlinx-rpc/pull/741)


## 0.11.0-grpc-188
> Published 2 April 2026

**Full Changelog**: [0.11.0-grpc-187...0.11.0-grpc-188](https://github.com/Kotlin/kotlinx-rpc/compare/0.11.0-grpc-187...0.11.0-grpc-188)

#### Features 🎉 {id=Features_0_11_0-grpc-188}
* KRPC-239 Add option to disable default protoc plugins by [@Mr3zee](https://github.com/Mr3zee) in [#649](https://github.com/Kotlin/kotlinx-rpc/pull/649)
* KRPC-254 Strip redundant enum value prefixes in protoc-gen by [@Mr3zee](https://github.com/Mr3zee) in [#650](https://github.com/Kotlin/kotlinx-rpc/pull/650)
* KRPC-264 Add DSL builder for ProtoConfig by [@Mr3zee](https://github.com/Mr3zee) in [#647](https://github.com/Kotlin/kotlinx-rpc/pull/647)
* KRPC-237: Add kotlinx.rpc.protoc Gradle property to enable protoc by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#653](https://github.com/Kotlin/kotlinx-rpc/pull/653)
* KRPC-533: Add SubclassOptInRequired to generated proto messages by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#656](https://github.com/Kotlin/kotlinx-rpc/pull/656)

#### Bug fixes 🐛 {id=Bug_fixes_0_11_0-grpc-188}
* KRPC-245 Fix eager configuration resolution warning in Gradle 9.0 by [@Mr3zee](https://github.com/Mr3zee) in [#651](https://github.com/Kotlin/kotlinx-rpc/pull/651)
* KRPC-275 Reject invalid UTF-8 in protobuf string extension fields by [@Mr3zee](https://github.com/Mr3zee) in [#648](https://github.com/Kotlin/kotlinx-rpc/pull/648)
* KRPC-268: Fix missing leading space in generated KDoc block comments by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#654](https://github.com/Kotlin/kotlinx-rpc/pull/654)
* KRPC-266 Move ProtobufException classes to public package by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#655](https://github.com/Kotlin/kotlinx-rpc/pull/655)
* KRPC-274: Reject bad tag field numbers and overlong varints in protobuf parser by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#657](https://github.com/Kotlin/kotlinx-rpc/pull/657)
* KRPC-548: Fix flaky CancellationTest.testCancelServer on native by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#660](https://github.com/Kotlin/kotlinx-rpc/pull/660)
* KRPC-549: Fix flaky GrpcTimeoutTest by increasing server delay margin by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#658](https://github.com/Kotlin/kotlinx-rpc/pull/658)
* KRPC-556: Add markerClass parameter to SubclassOptInRequired annotations by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#659](https://github.com/Kotlin/kotlinx-rpc/pull/659)
* KRPC-267: Add blank line before properties with block comments in protoc-gen by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#667](https://github.com/Kotlin/kotlinx-rpc/pull/667)
* KRPC-560: Fix Native segfault in callables property itable dispatch by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#668](https://github.com/Kotlin/kotlinx-rpc/pull/668)
* KRPC-554: Reject bad tag field numbers and overlong varints in native protobuf parser by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#669](https://github.com/Kotlin/kotlinx-rpc/pull/669)
* KRPC-558: Reject invalid UTF-8 in protobuf string fields on native by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#666](https://github.com/Kotlin/kotlinx-rpc/pull/666)
* KRPC-564: Reject >10-byte varint tags in protobuf parser by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#672](https://github.com/Kotlin/kotlinx-rpc/pull/672)
* KRPC-562: Use ephemeral ports in gRPC integration tests by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#670](https://github.com/Kotlin/kotlinx-rpc/pull/670)
* KRPC-561: Explicit grpc_channel_destroy before grpc_shutdown in NativeManagedChannel by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#671](https://github.com/Kotlin/kotlinx-rpc/pull/671)
* KRPC-252: Support type resolution in comments for protoc-gen by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#673](https://github.com/Kotlin/kotlinx-rpc/pull/673)
* KRPC-567: Fix race in ServerStreamContext.removeCall causing flaky test by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#681](https://github.com/Kotlin/kotlinx-rpc/pull/681)
* KRPC-597: Fix grpc native release race conditions by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#711](https://github.com/Kotlin/kotlinx-rpc/pull/711)

#### Documentation 📗 {id=Documentation_0_11_0-grpc-188}
* KRPC-440: Clarify Android JVM support on platforms page by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#664](https://github.com/Kotlin/kotlinx-rpc/pull/664)

#### Infra 🚧 {id=Infra_0_11_0-grpc-188}
* KRPC-555: Port protobuf conformance tests to Kotlin/Native by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#661](https://github.com/Kotlin/kotlinx-rpc/pull/661)
* KRPC-565: Fix deprecated abiValidation enabled API for Kotlin >= 2.4.0 by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#676](https://github.com/Kotlin/kotlinx-rpc/pull/676)
* KRPC-569: Exclude native conformance test when native targets are unavailable by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#680](https://github.com/Kotlin/kotlinx-rpc/pull/680)
* Add use-develocity skill for build scan analysis by [@Mr3zee](https://github.com/Mr3zee) in [#683](https://github.com/Kotlin/kotlinx-rpc/pull/683)
* KRPC-571: Fix configuration cache misses on every local build by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#684](https://github.com/Kotlin/kotlinx-rpc/pull/684)
* KRPC-541: Align native shim versions with JVM catalog versions by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#678](https://github.com/Kotlin/kotlinx-rpc/pull/678)
* KRPC-577: Add .gradle-home to .gitignore for CI Docker cache by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#685](https://github.com/Kotlin/kotlinx-rpc/pull/685)
* KRPC-573: Remove hardcoded workers.max to scale with CPU cores by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#687](https://github.com/Kotlin/kotlinx-rpc/pull/687)
* KRPC-572: Enable local Gradle build cache alongside remote Develocity cache by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#689](https://github.com/Kotlin/kotlinx-rpc/pull/689)
* Add CI polling scripts for fix-issue skill by [@Mr3zee](https://github.com/Mr3zee) in [#690](https://github.com/Kotlin/kotlinx-rpc/pull/690)
* KRPC-574: Make BufGenerateTask cacheable by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#691](https://github.com/Kotlin/kotlinx-rpc/pull/691)
* KRPC-583: Reduce configuration phase overhead from settings plugins by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#692](https://github.com/Kotlin/kotlinx-rpc/pull/692)
* KRPC-580: Make GenerateBufYaml cacheable by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#700](https://github.com/Kotlin/kotlinx-rpc/pull/700)
* KRPC-595: Make BufGenerateTask actually cacheable (remove overlapping outputs) by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#704](https://github.com/Kotlin/kotlinx-rpc/pull/704)
* KRPC-596: Make protobuf conformance tasks cacheable by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#705](https://github.com/Kotlin/kotlinx-rpc/pull/705)

#### Other Changes 🧹 {id=Other_Changes_0_11_0-grpc-188}
* KRPC-183 Add little-endian platform guard to native protobuf codec by [@Mr3zee](https://github.com/Mr3zee) in [#646](https://github.com/Kotlin/kotlinx-rpc/pull/646)
* Add fix-issue skill for autonomous YT issue resolution by [@Mr3zee](https://github.com/Mr3zee) in [#652](https://github.com/Kotlin/kotlinx-rpc/pull/652)
* KRPC-568: Skip testCancelServer on wasmWasi due to EAGAIN flakiness by [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] in [#677](https://github.com/Kotlin/kotlinx-rpc/pull/677)
* KRPC-584: Skip testClientCancellationCancelsStream on wasmWasi (flaky) by [@Mr3zee](https://github.com/Mr3zee) in [#693](https://github.com/Kotlin/kotlinx-rpc/pull/693)
* Varoius fixes to AI automation by [@Mr3zee](https://github.com/Mr3zee) in [#698](https://github.com/Kotlin/kotlinx-rpc/pull/698)
* Update commit requirements by [@Mr3zee](https://github.com/Mr3zee) in [#701](https://github.com/Kotlin/kotlinx-rpc/pull/701)
* fix bot-pr-title.yml and skill by [@Mr3zee](https://github.com/Mr3zee) in [#706](https://github.com/Kotlin/kotlinx-rpc/pull/706)

### New Contributors {id=New_Contributors_0_11_0-grpc-188}
* [@ai-agent-kxrpc](https://github.com/ai-agent-kxrpc)[bot] made their first contribution in [#653](https://github.com/Kotlin/kotlinx-rpc/pull/653)


## 0.11.0-grpc-187
> Published 2 April 2026

**Full Changelog**: [0.11.0-grpc-186...0.11.0-grpc-187](https://github.com/Kotlin/kotlinx-rpc/compare/0.11.0-grpc-186...0.11.0-grpc-187)

#### Bug fixes 🐛 {id=Bug_fixes_0_11_0-grpc-187}
* pb: Add `this` qualifier for fields in generated `hashCode` methods by [@Jozott00](https://github.com/Jozott00) in [#642](https://github.com/Kotlin/kotlinx-rpc/pull/642)

#### Infra 🚧 {id=Infra_0_11_0-grpc-187}
* pb+grpc: Prebuild c-interop binaries by [@Jozott00](https://github.com/Jozott00) in [#635](https://github.com/Kotlin/kotlinx-rpc/pull/635)

#### Other Changes 🧹 {id=Other_Changes_0_11_0-grpc-187}
* Added AI guidelines for ... everything? (#640, KRPC-530, KRPC-529) by [@Mr3zee](https://github.com/Mr3zee) in [#640](https://github.com/Kotlin/kotlinx-rpc/pull/640)
* Updated Yarn deps for Kotlin/Js/Wasm by [@Mr3zee](https://github.com/Mr3zee) in [#641](https://github.com/Kotlin/kotlinx-rpc/pull/641)


## 0.11.0-grpc-186
> Published 27 March 2026

**Full Changelog**: [0.11.0-grpc-185...0.11.0-grpc-186](https://github.com/Kotlin/kotlinx-rpc/compare/0.11.0-grpc-185...0.11.0-grpc-186)

> **This is a development preview release.** APIs are subject to change and may break without notice in future versions.

#### Features 🎉 {id=Features_0_11_0-grpc-186}
* pb: Use ByteString for bytes field instead of ByteArray by [@Jozott00](https://github.com/Jozott00) in [#621](https://github.com/Kotlin/kotlinx-rpc/pull/621)
* pb: Use static defaults for generated protobuf messages (KRPC-520) by [@Jozott00](https://github.com/Jozott00) in [#629](https://github.com/Kotlin/kotlinx-rpc/pull/629)

#### Bug fixes 🐛 {id=Bug_fixes_0_11_0-grpc-186}
* protoc-gen: fix star imports issue by [@Mr3zee](https://github.com/Mr3zee) in [#624](https://github.com/Kotlin/kotlinx-rpc/pull/624)
* Fix dokka CC issues and xcode on CI by [@Mr3zee](https://github.com/Mr3zee) in [#637](https://github.com/Kotlin/kotlinx-rpc/pull/637)
* KRPC-522 Build is broken for AGP projects by [@Mr3zee](https://github.com/Mr3zee) in [#636](https://github.com/Kotlin/kotlinx-rpc/pull/636)

#### Documentation 📗 {id=Documentation_0_11_0-grpc-186}
* Add Gradle Plugin APIs to dokka by [@Mr3zee](https://github.com/Mr3zee) in [#628](https://github.com/Kotlin/kotlinx-rpc/pull/628)
* Add version notes to gRPC related APIs by [@Mr3zee](https://github.com/Mr3zee) in [#631](https://github.com/Kotlin/kotlinx-rpc/pull/631)
* Added imports to examples by [@Mr3zee](https://github.com/Mr3zee) in [#638](https://github.com/Kotlin/kotlinx-rpc/pull/638)

#### Infra 🚧 {id=Infra_0_11_0-grpc-186}
* Exporting issues to YT actions by [@Mr3zee](https://github.com/Mr3zee) in [#625](https://github.com/Kotlin/kotlinx-rpc/pull/625)
* Fix yt export by [@Mr3zee](https://github.com/Mr3zee) in [#626](https://github.com/Kotlin/kotlinx-rpc/pull/626)
* Add test retries plugin by [@Mr3zee](https://github.com/Mr3zee) in [#632](https://github.com/Kotlin/kotlinx-rpc/pull/632)


## 0.11.0-grpc-185
> Published 12 March 2026

**Full Changelog**: [0.10.2...0.11.0-grpc-185](https://github.com/Kotlin/kotlinx-rpc/compare/0.10.2...0.11.0-grpc-185)

> **This is a development preview release.** APIs are subject to change and may break without notice in future versions.

### Overview {id=Overview_0_11_0-grpc-185}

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

#### Features 🎉 {id=Features_0_11_0-grpc-185}
* gRPC initial implementation by [@Mr3zee](https://github.com/Mr3zee) in [#262](https://github.com/Kotlin/kotlinx-rpc/pull/262)
* Simplified gRPC Gradle configuration by [@Mr3zee](https://github.com/Mr3zee) in [#281](https://github.com/Kotlin/kotlinx-rpc/pull/281)
* Internal vs public codegen separation in gRPC (KRPC-162) by [@Mr3zee](https://github.com/Mr3zee) in [#285](https://github.com/Kotlin/kotlinx-rpc/pull/285)
* Reference types by [@Mr3zee](https://github.com/Mr3zee) in [#291](https://github.com/Kotlin/kotlinx-rpc/pull/291)
* Enum support by [@Mr3zee](https://github.com/Mr3zee) in [#294](https://github.com/Kotlin/kotlinx-rpc/pull/294)
* Optional types support (KRPC-142) by [@Mr3zee](https://github.com/Mr3zee) in [#295](https://github.com/Kotlin/kotlinx-rpc/pull/295)
* Repeated types (KRPC-143) by [@Mr3zee](https://github.com/Mr3zee) in [#328](https://github.com/Kotlin/kotlinx-rpc/pull/328)
* Nested types (KRPC-146) by [@Mr3zee](https://github.com/Mr3zee) in [#331](https://github.com/Kotlin/kotlinx-rpc/pull/331)
* OneOf types (KRPC-147) by [@Mr3zee](https://github.com/Mr3zee) in [#332](https://github.com/Kotlin/kotlinx-rpc/pull/332)
* Map types (KRPC-145) by [@Mr3zee](https://github.com/Mr3zee) in [#334](https://github.com/Kotlin/kotlinx-rpc/pull/334)
* Streaming support (unary, server, client, bidirectional) by [@Mr3zee](https://github.com/Mr3zee) in [#389](https://github.com/Kotlin/kotlinx-rpc/pull/389)
* gRPC Ktor server plugin by [@Mr3zee](https://github.com/Mr3zee) in [#393](https://github.com/Kotlin/kotlinx-rpc/pull/393)
* Native initial setup with C++/C/Kotlin interface by [@Jozott00](https://github.com/Jozott00) in [#400](https://github.com/Kotlin/kotlinx-rpc/pull/400)
* Wire format encoder and decoder by [@Jozott00](https://github.com/Jozott00) in [#412](https://github.com/Kotlin/kotlinx-rpc/pull/412)
* Proto generation for common (JVM and Native) by [@Jozott00](https://github.com/Jozott00) in [#415](https://github.com/Kotlin/kotlinx-rpc/pull/415)
* Common APIs for gRPC Services, Client, and Server by [@Mr3zee](https://github.com/Mr3zee) in [#419](https://github.com/Kotlin/kotlinx-rpc/pull/419)
* Field presence tracking, required field enforcing, and MessageCodec generation by [@Jozott00](https://github.com/Jozott00) in [#421](https://github.com/Kotlin/kotlinx-rpc/pull/421)
* Enum and oneof field generation by [@Jozott00](https://github.com/Jozott00) in [#426](https://github.com/Kotlin/kotlinx-rpc/pull/426)
* gRPC service generation in the compiler plugin by [@Mr3zee](https://github.com/Mr3zee) in [#428](https://github.com/Kotlin/kotlinx-rpc/pull/428)
* Sub-messages (recursive, nested, repeated) by [@Jozott00](https://github.com/Jozott00) in [#430](https://github.com/Kotlin/kotlinx-rpc/pull/430)
* Map support in protobuf codec by [@Jozott00](https://github.com/Jozott00) in [#434](https://github.com/Kotlin/kotlinx-rpc/pull/434)
* Exceptions and skip unknown fields by [@Jozott00](https://github.com/Jozott00) in [#437](https://github.com/Kotlin/kotlinx-rpc/pull/437)
* Native client calls support by [@Jozott00](https://github.com/Jozott00) in [#452](https://github.com/Kotlin/kotlinx-rpc/pull/452)
* iOS support (arm64, x64, simulatorArm64) by [@Jozott00](https://github.com/Jozott00) in [#458](https://github.com/Kotlin/kotlinx-rpc/pull/458)
* Linux support (arm64, x64) by [@Jozott00](https://github.com/Jozott00) in [#466](https://github.com/Kotlin/kotlinx-rpc/pull/466)
* Native server implementation by [@Jozott00](https://github.com/Jozott00) in [#469](https://github.com/Kotlin/kotlinx-rpc/pull/469)
* TLS credentials support (client and server) by [@Jozott00](https://github.com/Jozott00) in [#471](https://github.com/Kotlin/kotlinx-rpc/pull/471)
* Deprecated groups support by [@Jozott00](https://github.com/Jozott00) in [#472](https://github.com/Kotlin/kotlinx-rpc/pull/472)
* Enable all conformance tests by [@Jozott00](https://github.com/Jozott00) in [#473](https://github.com/Kotlin/kotlinx-rpc/pull/473)
* Client and server interceptor API by [@Jozott00](https://github.com/Jozott00) in [#484](https://github.com/Kotlin/kotlinx-rpc/pull/484)
* `Grpc.Method` annotation by [@Mr3zee](https://github.com/Mr3zee) in [#487](https://github.com/Kotlin/kotlinx-rpc/pull/487)
* Comments support in generated code by [@Mr3zee](https://github.com/Mr3zee) in [#488](https://github.com/Kotlin/kotlinx-rpc/pull/488)
* Deprecated options support by [@Mr3zee](https://github.com/Mr3zee) in [#489](https://github.com/Kotlin/kotlinx-rpc/pull/489)
* `hashCode`, `equals` and `toString` for generated messages by [@Mr3zee](https://github.com/Mr3zee) in [#490](https://github.com/Kotlin/kotlinx-rpc/pull/490)
* Call metadata — headers and trailers by [@Jozott00](https://github.com/Jozott00) in [#517](https://github.com/Kotlin/kotlinx-rpc/pull/517)
* Timeout support by [@Jozott00](https://github.com/Jozott00) in [#525](https://github.com/Kotlin/kotlinx-rpc/pull/525)
* gzip compression support by [@Jozott00](https://github.com/Jozott00) in [#527](https://github.com/Kotlin/kotlinx-rpc/pull/527)
* Keepalive support by [@Jozott00](https://github.com/Jozott00) in [#528](https://github.com/Kotlin/kotlinx-rpc/pull/528)
* Call credentials by [@Jozott00](https://github.com/Jozott00) in [#530](https://github.com/Kotlin/kotlinx-rpc/pull/530)
* Add missing Apple targets by [@Jozott00](https://github.com/Jozott00) in [#533](https://github.com/Kotlin/kotlinx-rpc/pull/533)
* Full KMP support for the Gradle Plugin by [@Mr3zee](https://github.com/Mr3zee) in [#534](https://github.com/Kotlin/kotlinx-rpc/pull/534)
* Status exception API refactoring by [@Jozott00](https://github.com/Jozott00) in [#536](https://github.com/Kotlin/kotlinx-rpc/pull/536)
* `copy` method for generated messages by [@Jozott00](https://github.com/Jozott00) in [#539](https://github.com/Kotlin/kotlinx-rpc/pull/539)
* Presence check support by [@Jozott00](https://github.com/Jozott00) in [#540](https://github.com/Kotlin/kotlinx-rpc/pull/540)
* Android source sets support by [@Mr3zee](https://github.com/Mr3zee) in [#542](https://github.com/Kotlin/kotlinx-rpc/pull/542)
* Unknown field propagation by [@Jozott00](https://github.com/Jozott00) in [#557](https://github.com/Kotlin/kotlinx-rpc/pull/557)
* Add `protoServiceName` to `[@Grpc](https://github.com/Grpc)` annotation by [@Jozott00](https://github.com/Jozott00) in [#563](https://github.com/Kotlin/kotlinx-rpc/pull/563)
* Add `CodecConfig` and `codec` function by [@Jozott00](https://github.com/Jozott00) in [#565](https://github.com/Kotlin/kotlinx-rpc/pull/565)
* `ProtobufConfig` with `discardUnknownFields` option by [@Jozott00](https://github.com/Jozott00) in [#569](https://github.com/Kotlin/kotlinx-rpc/pull/569)
* `[@GeneratedProtoMessage](https://github.com/GeneratedProtoMessage)` annotation and descriptor object by [@Jozott00](https://github.com/Jozott00) in [#572](https://github.com/Kotlin/kotlinx-rpc/pull/572)
* Shortest unambiguous names in generated code by [@Mr3zee](https://github.com/Mr3zee) in [#573](https://github.com/Kotlin/kotlinx-rpc/pull/573) and [#575](https://github.com/Kotlin/kotlinx-rpc/pull/575)
* Platform options for the Gradle plugin by [@Mr3zee](https://github.com/Mr3zee) in [#574](https://github.com/Kotlin/kotlinx-rpc/pull/574)
* Well-known `Any` extension functions by [@Jozott00](https://github.com/Jozott00) in [#577](https://github.com/Kotlin/kotlinx-rpc/pull/577)
* Companion object generation moved to the compiler plugin by [@Mr3zee](https://github.com/Mr3zee) in [#586](https://github.com/Kotlin/kotlinx-rpc/pull/586)
* Extensions support by [@Jozott00](https://github.com/Jozott00) in [#587](https://github.com/Kotlin/kotlinx-rpc/pull/587)
* MARSHALLER and DESCRIPTOR objects for group messages by [@Jozott00](https://github.com/Jozott00) in [#589](https://github.com/Kotlin/kotlinx-rpc/pull/589)
* Message recursion limit (KRPC-192) by [@Mr3zee](https://github.com/Mr3zee) in [#594](https://github.com/Kotlin/kotlinx-rpc/pull/594)
* `descriptor.proto` generation by [@Mr3zee](https://github.com/Mr3zee) in [#600](https://github.com/Kotlin/kotlinx-rpc/pull/600)

#### Bug fixes 🐛 {id=Bug_fixes_0_11_0-grpc-185}
* Fix JPMS for gRPC by [@Mr3zee](https://github.com/Mr3zee) in [#390](https://github.com/Kotlin/kotlinx-rpc/pull/390)
* Fix generation run for imported files by [@Mr3zee](https://github.com/Mr3zee) in [#409](https://github.com/Kotlin/kotlinx-rpc/pull/409)
* Tasks caching by [@Mr3zee](https://github.com/Mr3zee) in [#410](https://github.com/Kotlin/kotlinx-rpc/pull/410)
* Protobuf conformance fixes by [@Mr3zee](https://github.com/Mr3zee) in [#454](https://github.com/Kotlin/kotlinx-rpc/pull/454)
* Fix service names in the generated descriptor by [@Jozott00](https://github.com/Jozott00) in [#457](https://github.com/Kotlin/kotlinx-rpc/pull/457)
* Fix `onReady()` listener delegation — native server streaming fix (KRPC-220) by [@Jozott00](https://github.com/Jozott00) in [#477](https://github.com/Kotlin/kotlinx-rpc/pull/477)
* Fix 32-bit target APIs by [@Jozott00](https://github.com/Jozott00) in [#537](https://github.com/Kotlin/kotlinx-rpc/pull/537)
* Fix retry behavior for client RPC calls by [@Jozott00](https://github.com/Jozott00) in [#545](https://github.com/Kotlin/kotlinx-rpc/pull/545)
* Fix protobuf size calculation for repeated fields and maps by [@fabiocarneiro](https://github.com/fabiocarneiro) in [#566](https://github.com/Kotlin/kotlinx-rpc/pull/566)
* Add `grpc-marshaller` dependency to `protobuf-core` (KRPC-219) by [@Mr3zee](https://github.com/Mr3zee) in [#595](https://github.com/Kotlin/kotlinx-rpc/pull/595)
* AGP 9.0 support by [@Mr3zee](https://github.com/Mr3zee) in [#596](https://github.com/Kotlin/kotlinx-rpc/pull/596)
* Fix unknown fields in nested messages by [@Jozott00](https://github.com/Jozott00) in [#599](https://github.com/Kotlin/kotlinx-rpc/pull/599)

#### Documentation 📗 {id=Documentation_0_11_0-grpc-185}
* KMP sample project by [@Jozott00](https://github.com/Jozott00) in [#474](https://github.com/Kotlin/kotlinx-rpc/pull/474)
* gRPC and Protobuf documentation by [@Mr3zee](https://github.com/Mr3zee) in [#598](https://github.com/Kotlin/kotlinx-rpc/pull/598) and [#604](https://github.com/Kotlin/kotlinx-rpc/pull/604)

#### Infra 🚧 {id=Infra_0_11_0-grpc-185}
* Set up protobuf conformance tests by [@Mr3zee](https://github.com/Mr3zee) in [#447](https://github.com/Kotlin/kotlinx-rpc/pull/447)
* Pre-built gRPC library to avoid long compilation times by [@Jozott00](https://github.com/Jozott00) in [#461](https://github.com/Kotlin/kotlinx-rpc/pull/461)
* Splitting core module into client and server by [@Jozott00](https://github.com/Jozott00) in [#504](https://github.com/Kotlin/kotlinx-rpc/pull/504)
* Konan LLVM bundle resolution pinning by [@Jozott00](https://github.com/Jozott00) in [#579](https://github.com/Kotlin/kotlinx-rpc/pull/579)
* Gradle 9.4 support by [@Mr3zee](https://github.com/Mr3zee) in [#597](https://github.com/Kotlin/kotlinx-rpc/pull/597)

#### Other Changes 🧹 {id=Other_Changes_0_11_0-grpc-185}
* Protoc-gen-kotlin-multiplatform as an included build by [@Mr3zee](https://github.com/Mr3zee) in [#411](https://github.com/Kotlin/kotlinx-rpc/pull/411)
* Gradle plugin tests by [@Mr3zee](https://github.com/Mr3zee) in [#413](https://github.com/Kotlin/kotlinx-rpc/pull/413)
* Fix condition for non-JVM projects by [@Mr3zee](https://github.com/Mr3zee) in [#417](https://github.com/Kotlin/kotlinx-rpc/pull/417)
* Protoc-plugin intermediate model refactoring by [@Jozott00](https://github.com/Jozott00) in [#418](https://github.com/Kotlin/kotlinx-rpc/pull/418)
* Integration tests for gRPC + Protoc generated files by [@Mr3zee](https://github.com/Mr3zee) in [#444](https://github.com/Kotlin/kotlinx-rpc/pull/444)
* Remove `InputStream` abstraction in common by [@Jozott00](https://github.com/Jozott00) in [#571](https://github.com/Kotlin/kotlinx-rpc/pull/571)
* Konan LLVM bundle mapping update by [@Jozott00](https://github.com/Jozott00) in [#585](https://github.com/Kotlin/kotlinx-rpc/pull/585)


## 0.10.4
> Published 17 September 2026

**Full Changelog**: [0.10.3...0.10.4](https://github.com/Kotlin/kotlinx-rpc/compare/0.10.3...0.10.4)

#### Features 🎉 {id=Features_0_10_4}
* Update Kotlin to 2.4.0 by [@Mr3zee](https://github.com/Mr3zee) in [#761](https://github.com/Kotlin/kotlinx-rpc/pull/761)


## 0.10.3
> Published 23 June 2026

**Full Changelog**: [0.10.2...0.10.3](https://github.com/Kotlin/kotlinx-rpc/compare/0.10.2...0.10.3)

#### Bug fixes 🐛 {id=Bug_fixes_0_10_3}
* KRPC-560: Fix Native segfault in callables property itable dispatch (… by [@eminasljivic](https://github.com/eminasljivic) in [#728](https://github.com/Kotlin/kotlinx-rpc/pull/728)


## 0.10.2
> Published 15 February 2026

**Full Changelog**: [0.10.1...0.10.2](https://github.com/Kotlin/kotlinx-rpc/compare/0.10.1...0.10.2)

#### Features 🎉 {id=Features_0_10_2}
* Kotlin 2.3.0 and 2.3.20-Beta1 by [@Mr3zee](https://github.com/Mr3zee) in [#553](https://github.com/Kotlin/kotlinx-rpc/pull/553)

#### Bug fixes 🐛 {id=Bug_fixes_0_10_2}
* Hide compiler generated code by [@Mr3zee](https://github.com/Mr3zee) in [#555](https://github.com/Kotlin/kotlinx-rpc/pull/555)

#### Infra 🚧 {id=Infra_0_10_2}
* Fixes by [@Mr3zee](https://github.com/Mr3zee) in [#532](https://github.com/Kotlin/kotlinx-rpc/pull/532)
* Update space links by [@Mr3zee](https://github.com/Mr3zee) in [#554](https://github.com/Kotlin/kotlinx-rpc/pull/554)

#### Other Changes 🧹 {id=Other_Changes_0_10_2}
* Added KEFS xml to git by [@Mr3zee](https://github.com/Mr3zee) in [#531](https://github.com/Kotlin/kotlinx-rpc/pull/531)


## 0.10.1
> Published 27 October 2025

**Full Changelog**: [0.10.0...0.10.1](https://github.com/Kotlin/kotlinx-rpc/compare/0.10.0...0.10.1)

#### Features 🎉 {id=Features_0_10_1}
* Kotlin 2.2.21 Support by [@Mr3zee](https://github.com/Mr3zee) in [#519](https://github.com/Kotlin/kotlinx-rpc/pull/519) 
* Expose RpcServiceDescriptor.callables by [@rnett](https://github.com/rnett) in [#516](https://github.com/Kotlin/kotlinx-rpc/pull/516)
* Added watchosDeviceArm64 and watchosArm32 targets to kRPC by [@Mr3zee](https://github.com/Mr3zee) in [#513](https://github.com/Kotlin/kotlinx-rpc/pull/513)

#### Bug fixes 🐛 {id=Bug_fixes_0_10_1}
* Fix one more ClosedSendChannelException by [@Mr3zee](https://github.com/Mr3zee) in [#514](https://github.com/Kotlin/kotlinx-rpc/pull/514)
* Fix scope initialization on the kRPC Client by [@Mr3zee](https://github.com/Mr3zee) in [#505](https://github.com/Kotlin/kotlinx-rpc/pull/505)
* Fix wording for the `perCallBufferSize` docs by [@Mr3zee](https://github.com/Mr3zee) in [#500](https://github.com/Kotlin/kotlinx-rpc/pull/500)

#### Infra 🚧 {id=Infra_0_10_1}
* Added readme safeguard by [@Mr3zee](https://github.com/Mr3zee) in [#515](https://github.com/Kotlin/kotlinx-rpc/pull/515)
* Fixed kRPC compatibility tests by [@Mr3zee](https://github.com/Mr3zee) in [#518](https://github.com/Kotlin/kotlinx-rpc/pull/518)
* Update compiler tests infra by [@Mr3zee](https://github.com/Mr3zee) in [#510](https://github.com/Kotlin/kotlinx-rpc/pull/510)

### New Contributors {id=New_Contributors_0_10_1}
* [@rnett](https://github.com/rnett) made their first contribution in [#516](https://github.com/Kotlin/kotlinx-rpc/pull/516)


## 0.10.0
> Published 7 October 2025

**Full Changelog**: [0.9.1...0.10.0](https://github.com/Kotlin/kotlinx-rpc/compare/0.9.1...0.10.0)

### Overview {id=Overview_0_10_0}
This release brings a lot of changes, work:
- Kotlin 2.2.20 and 2.2.10 support
- kRPC: Backpressure

To read about the backpressure feature, 
see the updated [kRPC Configuration](https://kotlin.github.io/kotlinx-rpc/configuration.html#connector-dsl) page.

#### Breaking Changes 🔴 {id=Breaking_Changes_0_10_0}
* Allow suspend calls inside ktor rpc builder #433 by [@Mr3zee](https://github.com/Mr3zee) in [#439](https://github.com/Kotlin/kotlinx-rpc/pull/439)

#### Features 🎉 {id=Features_0_10_0}
* Kotlin 2.2.20 by [@Mr3zee](https://github.com/Mr3zee) in [#478](https://github.com/Kotlin/kotlinx-rpc/pull/478)
* Kotlin 2.2.10 by [@Mr3zee](https://github.com/Mr3zee) in [#456](https://github.com/Kotlin/kotlinx-rpc/pull/456)
* kRPC: Backpressure by [@Mr3zee](https://github.com/Mr3zee) in [#462](https://github.com/Kotlin/kotlinx-rpc/pull/462)
* Add support for Wasm/Wasi to krpc #465 by [@Mr3zee](https://github.com/Mr3zee) in [#480](https://github.com/Kotlin/kotlinx-rpc/pull/480)

#### Bug fixes 🐛 {id=Bug_fixes_0_10_0}
* Add collect once check for client streams by [@Mr3zee](https://github.com/Mr3zee) in [#431](https://github.com/Kotlin/kotlinx-rpc/pull/431)
* Fix diagnostic rendering for compiler plugins checkers by [@Mr3zee](https://github.com/Mr3zee) in [#432](https://github.com/Kotlin/kotlinx-rpc/pull/432)
* fix wrong unchecked null cast (potential NPE) by [@y9maly](https://github.com/y9maly) in [#445](https://github.com/Kotlin/kotlinx-rpc/pull/445)

#### Documentation 📗 {id=Documentation_0_10_0}
* Docs for gRPC with Ktor by [@Mr3zee](https://github.com/Mr3zee) in [#394](https://github.com/Kotlin/kotlinx-rpc/pull/394)
* Add a doc for KMP source sets with gRPC by [@Mr3zee](https://github.com/Mr3zee) in [#405](https://github.com/Kotlin/kotlinx-rpc/pull/405)
* Update strict-mode.topic by [@BierDav](https://github.com/BierDav) in [#440](https://github.com/Kotlin/kotlinx-rpc/pull/440)
* Update grpc-configuration.topic by [@flockbastian](https://github.com/flockbastian) in [#450](https://github.com/Kotlin/kotlinx-rpc/pull/450)
* Added docs for release by [@Mr3zee](https://github.com/Mr3zee) in [#482](https://github.com/Kotlin/kotlinx-rpc/pull/482)
* Fix typo in docs grpc-configuration.topic by [@sebaslogen](https://github.com/sebaslogen) in [#495](https://github.com/Kotlin/kotlinx-rpc/pull/495)

#### Infra 🚧 {id=Infra_0_10_0}
* Fix docs yaml and signing tasks by [@Mr3zee](https://github.com/Mr3zee) in [#404](https://github.com/Kotlin/kotlinx-rpc/pull/404)
* Fix jdk resolution problems on CI by [@Mr3zee](https://github.com/Mr3zee) in [#406](https://github.com/Kotlin/kotlinx-rpc/pull/406)
* Use compat-patrouille for compatibility settings by [@Mr3zee](https://github.com/Mr3zee) in [#438](https://github.com/Kotlin/kotlinx-rpc/pull/438)

#### Other Changes 🧹 {id=Other_Changes_0_10_0}
* Fix how we create 'publishMavenArtifact' tasks by [@Mr3zee](https://github.com/Mr3zee) in [#416](https://github.com/Kotlin/kotlinx-rpc/pull/416)
* Update grpc-sample app by [@Mr3zee](https://github.com/Mr3zee) in [#425](https://github.com/Kotlin/kotlinx-rpc/pull/425)
* Fix LV and signing by [@Mr3zee](https://github.com/Mr3zee) in [#424](https://github.com/Kotlin/kotlinx-rpc/pull/424)
* Update ktor-all-platforms-app sample to sync service creation by [@Mr3zee](https://github.com/Mr3zee) in [#455](https://github.com/Kotlin/kotlinx-rpc/pull/455)
* Added Ktor closure tests and Cancellation tests, + minor fixes  by [@Mr3zee](https://github.com/Mr3zee) in [#479](https://github.com/Kotlin/kotlinx-rpc/pull/479)
* Fix flaky tests by [@Mr3zee](https://github.com/Mr3zee) in [#481](https://github.com/Kotlin/kotlinx-rpc/pull/481)

### New Contributors {id=New_Contributors_0_10_0}
* [@flockbastian](https://github.com/flockbastian) made their first contribution in [#450](https://github.com/Kotlin/kotlinx-rpc/pull/450)
* [@y9maly](https://github.com/y9maly) made their first contribution in [#445](https://github.com/Kotlin/kotlinx-rpc/pull/445)
* [@sebaslogen](https://github.com/sebaslogen) made their first contribution in [#495](https://github.com/Kotlin/kotlinx-rpc/pull/495)


## 0.9.1
> Published 17 July 2025

**Full Changelog**: [0.8.1...0.9.1](https://github.com/Kotlin/kotlinx-rpc/compare/0.8.1...0.9.1)

#### Bug fixes 🐛 {id=Bug_fixes_0_9_1}
* Support nullable contextual serializers by [@yakivy](https://github.com/yakivy) in [#392](https://github.com/Kotlin/kotlinx-rpc/pull/392)
* Make WS plugin installation for Ktor server more flexible by [@Mr3zee](https://github.com/Mr3zee) in [#398](https://github.com/Kotlin/kotlinx-rpc/pull/398)
* Make KtorRpcClient inherit KrpcClient by [@Mr3zee](https://github.com/Mr3zee) in [#396](https://github.com/Kotlin/kotlinx-rpc/pull/396)

#### Documentation 📗 {id=Documentation_0_9_1}
* Update gRPC doc by [@Mr3zee](https://github.com/Mr3zee) in [#391](https://github.com/Kotlin/kotlinx-rpc/pull/391)
* Add stub targets tags for platforms table by [@Mr3zee](https://github.com/Mr3zee) in [#397](https://github.com/Kotlin/kotlinx-rpc/pull/397)

#### Infra 🚧 {id=Infra_0_9_1}
* Remove the monitor application by [@Mr3zee](https://github.com/Mr3zee) in [#388](https://github.com/Kotlin/kotlinx-rpc/pull/388)

#### Other Changes 🧹 {id=Other_Changes_0_9_1}
* Update version for 0.9.0-SNAPSHOT by [@Mr3zee](https://github.com/Mr3zee) in [#387](https://github.com/Kotlin/kotlinx-rpc/pull/387)


## 0.8.1
> Published 9 July 2025

**Full Changelog**: [0.8.0...0.8.1](https://github.com/Kotlin/kotlinx-rpc/compare/0.8.0...0.8.1)

#### Bug fixes 🐛 {id=Bug_fixes_0_8_1}
* Propagate transport coroutine context by [@yakivy](https://github.com/yakivy) in [#374](https://github.com/Kotlin/kotlinx-rpc/pull/374)
* Fix compiler bugs by [@Mr3zee](https://github.com/Mr3zee) in [#382](https://github.com/Kotlin/kotlinx-rpc/pull/382)
* kRPC client initialization is not single shot by [@Mr3zee](https://github.com/Mr3zee) in [#385](https://github.com/Kotlin/kotlinx-rpc/pull/385)

#### Documentation 📗 {id=Documentation_0_8_1}
* Grpc sample update by [@Mr3zee](https://github.com/Mr3zee) in [#371](https://github.com/Kotlin/kotlinx-rpc/pull/371)
* Fix dokka API button for all modules by [@Mr3zee](https://github.com/Mr3zee) in [#381](https://github.com/Kotlin/kotlinx-rpc/pull/381)

#### Infra 🚧 {id=Infra_0_8_1}
* Update pages publication and api link by [@Mr3zee](https://github.com/Mr3zee) in [#375](https://github.com/Kotlin/kotlinx-rpc/pull/375)
* Added artifacts validation by [@Mr3zee](https://github.com/Mr3zee) in [#377](https://github.com/Kotlin/kotlinx-rpc/pull/377)

#### Other Changes 🧹 {id=Other_Changes_0_8_1}
* Ci updates by [@Mr3zee](https://github.com/Mr3zee) in [#370](https://github.com/Kotlin/kotlinx-rpc/pull/370)
* Updated CSM sources for template generation by [@Mr3zee](https://github.com/Mr3zee) in [#372](https://github.com/Kotlin/kotlinx-rpc/pull/372)
* Update strict-mode.topic by [@BierDav](https://github.com/BierDav) in [#380](https://github.com/Kotlin/kotlinx-rpc/pull/380)
* Update Ktor to 3.2.1 and samples by [@Mr3zee](https://github.com/Mr3zee) in [#383](https://github.com/Kotlin/kotlinx-rpc/pull/383)

### New Contributors {id=New_Contributors_0_8_1}
* [@yakivy](https://github.com/yakivy) made their first contribution in [#374](https://github.com/Kotlin/kotlinx-rpc/pull/374)
* [@BierDav](https://github.com/BierDav) made their first contribution in [#380](https://github.com/Kotlin/kotlinx-rpc/pull/380)


## 0.8.0
> Published 30 June 2025

**Full Changelog**: [0.7.0...0.8.0](https://github.com/Kotlin/kotlinx-rpc/compare/0.7.0...0.8.0)

### Overview {id=Overview_0_8_0}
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

### Docs update {id=Docs_update_0_8_0}

We added three new documentation sections:
- [API Reference](https://kotlin.github.io/kotlinx-rpc/api/index.html) 
- [Platform compatibility overview](https://kotlin.github.io/kotlinx-rpc/platforms.html) 
- [Changelog](https://kotlin.github.io/kotlinx-rpc/changelog.html) in the web

#### Features 🎉 {id=Features_0_8_0}
* Serialization decoupling by [@Mr3zee](https://github.com/Mr3zee) in [#354](https://github.com/Kotlin/kotlinx-rpc/pull/354)
* Update Kotlin to 2.2.0 by [@Mr3zee](https://github.com/Mr3zee) in [#359](https://github.com/Kotlin/kotlinx-rpc/pull/359)

#### Breaking Changes 🔴 {id=Breaking_Changes_0_8_0}
* [Meta] Strict mode, deprecations, lifetime by [@Mr3zee](https://github.com/Mr3zee) in [#353](https://github.com/Kotlin/kotlinx-rpc/pull/353)

#### Bug fixes 🐛 {id=Bug_fixes_0_8_0}
* Fix compilation for standalone k2 module by [@Mr3zee](https://github.com/Mr3zee) in [#350](https://github.com/Kotlin/kotlinx-rpc/pull/350)
* Fix Pupperteer Version by [@Mr3zee](https://github.com/Mr3zee) in [#355](https://github.com/Kotlin/kotlinx-rpc/pull/355)

#### Documentation 📗 {id=Documentation_0_8_0}
* Platforms Table and docs by [@Mr3zee](https://github.com/Mr3zee) in [#356](https://github.com/Kotlin/kotlinx-rpc/pull/356)
* Dokka  by [@Mr3zee](https://github.com/Mr3zee) in [#357](https://github.com/Kotlin/kotlinx-rpc/pull/357)
* Add Changelog.md to Docs by [@Mr3zee](https://github.com/Mr3zee) in [#358](https://github.com/Kotlin/kotlinx-rpc/pull/358)
* Onboarding by [@Mr3zee](https://github.com/Mr3zee) in [#363](https://github.com/Kotlin/kotlinx-rpc/pull/363)

#### Other Changes 🧹 {id=Other_Changes_0_8_0}
* Advance version to 0.8.0-SNAPSHOT by [@Mr3zee](https://github.com/Mr3zee) in [#340](https://github.com/Kotlin/kotlinx-rpc/pull/340)
* Update README.md to use non-suspend flows by [@brokenhappy](https://github.com/brokenhappy) in [#342](https://github.com/Kotlin/kotlinx-rpc/pull/342)
* Fix kotlin master builds by [@Mr3zee](https://github.com/Mr3zee) in [#345](https://github.com/Kotlin/kotlinx-rpc/pull/345)
* Simplify Gradle Configs by [@Mr3zee](https://github.com/Mr3zee) in [#360](https://github.com/Kotlin/kotlinx-rpc/pull/360)

### New Contributors {id=New_Contributors_0_8_0}
* [@brokenhappy](https://github.com/brokenhappy) made their first contribution in [#342](https://github.com/Kotlin/kotlinx-rpc/pull/342)


## 0.7.0
> Published 13 May 2025

**Full Changelog**: [0.6.2...0.7.0](https://github.com/Kotlin/kotlinx-rpc/compare/0.6.2...0.7.0)

### Announcement {id=Announcement_0_7_0}
This release enforces ERROR as a default reporting level for APIs that are forbidden by the strict mode.
You can still change the level manually, but in `0.8.0` strict mode will be enforced irreversibly.

#### Breaking Changes 🔴 {id=Breaking_Changes_0_7_0}
* Change strict mode to level ERROR by default by [@Mr3zee](https://github.com/Mr3zee) in [#338](https://github.com/Kotlin/kotlinx-rpc/pull/338)

#### Other Changes 🧹 {id=Other_Changes_0_7_0}
* Update Kotlin to 2.1.21 by [@Mr3zee](https://github.com/Mr3zee) in [#337](https://github.com/Kotlin/kotlinx-rpc/pull/337)
* Version 0.7.0-SNAPSHOT by [@Mr3zee](https://github.com/Mr3zee) in [#325](https://github.com/Kotlin/kotlinx-rpc/pull/325)
* Samples: version 0.6.2 by [@Mr3zee](https://github.com/Mr3zee) in [#326](https://github.com/Kotlin/kotlinx-rpc/pull/326)
* 2.2.0 compiler migration by [@Mr3zee](https://github.com/Mr3zee) in [#335](https://github.com/Kotlin/kotlinx-rpc/pull/335)


## 0.6.2
> Published 17 April 2025

**Full Changelog**: [0.6.1...0.6.2](https://github.com/Kotlin/kotlinx-rpc/compare/0.6.1...0.6.2)

#### Bug fixes 🐛 {id=Bug_fixes_0_6_2}
* Fix flows that emit Units by [@Mr3zee](https://github.com/Mr3zee) in [#323](https://github.com/Kotlin/kotlinx-rpc/pull/323)


## 0.6.1
> Published 11 April 2025

**Full Changelog**: [0.6.0...0.6.1](https://github.com/Kotlin/kotlinx-rpc/compare/0.6.0...0.6.1)

#### Bug fixes 🐛 {id=Bug_fixes_0_6_1}
* Fix bidirectional flows in non-suspend streams by [@Mr3zee](https://github.com/Mr3zee) in [#316](https://github.com/Kotlin/kotlinx-rpc/pull/316)
* Fix KRPC-173 (#315) by [@Mr3zee](https://github.com/Mr3zee) in [#317](https://github.com/Kotlin/kotlinx-rpc/pull/317)


## 0.6.0
> Published 4 April 2025

**Full Changelog**: [0.5.1...0.6.0](https://github.com/Kotlin/kotlinx-rpc/compare/0.5.1...0.6.0)

#### Features 🎉 {id=Features_0_6_0}
* 2.1.20 by [@Mr3zee](https://github.com/Mr3zee) in [#309](https://github.com/Kotlin/kotlinx-rpc/pull/309)
* Non suspend flow by [@Mr3zee](https://github.com/Mr3zee) in [#299](https://github.com/Kotlin/kotlinx-rpc/pull/299)

#### Documentation 📗 {id=Documentation_0_6_0}
* Update gRPC Docs and Sample by [@Mr3zee](https://github.com/Mr3zee) in [#284](https://github.com/Kotlin/kotlinx-rpc/pull/284)

#### Infra 🚧 {id=Infra_0_6_0}
* Update monitior by [@Mr3zee](https://github.com/Mr3zee) in [#282](https://github.com/Kotlin/kotlinx-rpc/pull/282)
* Fix build config for for-ide builds by [@Mr3zee](https://github.com/Mr3zee) in [#287](https://github.com/Kotlin/kotlinx-rpc/pull/287)
* Update build for custom KC versions by [@Mr3zee](https://github.com/Mr3zee) in [#293](https://github.com/Kotlin/kotlinx-rpc/pull/293)
* Fix kotlin master compilation by [@Mr3zee](https://github.com/Mr3zee) in [#306](https://github.com/Kotlin/kotlinx-rpc/pull/306)

#### Other Changes 🧹 {id=Other_Changes_0_6_0}
* Upgrade Gradle to 8.12.1 by [@Mr3zee](https://github.com/Mr3zee) in [#286](https://github.com/Kotlin/kotlinx-rpc/pull/286)
* Version 0.6.0-SNAPSHOT by [@Mr3zee](https://github.com/Mr3zee) in [#283](https://github.com/Kotlin/kotlinx-rpc/pull/283)
* Update leftover sources from jvm-only to kmp by [@Mr3zee](https://github.com/Mr3zee) in [#300](https://github.com/Kotlin/kotlinx-rpc/pull/300)
* KRPC-129 Move compatibility tests from Toolbox to Kotlin RPC repo by [@Mr3zee](https://github.com/Mr3zee) in [#304](https://github.com/Kotlin/kotlinx-rpc/pull/304)
* Dependency bump by [@Mr3zee](https://github.com/Mr3zee) in [#303](https://github.com/Kotlin/kotlinx-rpc/pull/303)
* Better compiler error message for checked annotations by [@Mr3zee](https://github.com/Mr3zee) in [#302](https://github.com/Kotlin/kotlinx-rpc/pull/302)


## 0.5.1
> Published 12 February 2025

**Full Changelog**: [0.5.0...0.5.1](https://github.com/Kotlin/kotlinx-rpc/compare/0.5.0...0.5.1)

#### Features 🎉 {id=Features_0_5_1}
* 2.1.10 by [@Mr3zee](https://github.com/Mr3zee) in [#271](https://github.com/Kotlin/kotlinx-rpc/pull/271)

#### Documentation 📗 {id=Documentation_0_5_1}
* Fix typo in README.md by [@SebastianAigner](https://github.com/SebastianAigner) in [#266](https://github.com/Kotlin/kotlinx-rpc/pull/266)
* Added IDE plugin docs by [@Mr3zee](https://github.com/Mr3zee) in [#273](https://github.com/Kotlin/kotlinx-rpc/pull/273)

#### Infra 🚧 {id=Infra_0_5_1}
* Update for IDE configs by [@Mr3zee](https://github.com/Mr3zee) in [#272](https://github.com/Kotlin/kotlinx-rpc/pull/272)
* Added python deps automerge by [@Mr3zee](https://github.com/Mr3zee) in [#276](https://github.com/Kotlin/kotlinx-rpc/pull/276)

#### Other Changes 🧹 {id=Other_Changes_0_5_1}
* Update README.md by [@pambrose](https://github.com/pambrose) in [#268](https://github.com/Kotlin/kotlinx-rpc/pull/268)
* Added monitor app for deps publication by [@Mr3zee](https://github.com/Mr3zee) in [#265](https://github.com/Kotlin/kotlinx-rpc/pull/265)
* Fix kotlin master by [@Mr3zee](https://github.com/Mr3zee) in [#274](https://github.com/Kotlin/kotlinx-rpc/pull/274)
* Fix println tests by [@Mr3zee](https://github.com/Mr3zee) in [#277](https://github.com/Kotlin/kotlinx-rpc/pull/277)
* Update Python Monitor Dependencies by [@renovate](https://github.com/renovate) in [#278](https://github.com/Kotlin/kotlinx-rpc/pull/278)

### New Contributors {id=New_Contributors_0_5_1}
* [@SebastianAigner](https://github.com/SebastianAigner) made their first contribution in [#266](https://github.com/Kotlin/kotlinx-rpc/pull/266)
* [@pambrose](https://github.com/pambrose) made their first contribution in [#268](https://github.com/Kotlin/kotlinx-rpc/pull/268)


## 0.5.0
> Published 27 January 2025

**Full Changelog**: [0.4.0...0.5.0](https://github.com/Kotlin/kotlinx-rpc/compare/0.4.0...0.5.0)

#### Features 🎉 {id=Features_0_5_0}
* Update Service Descriptors Generation by [@Mr3zee](https://github.com/Mr3zee) in [#227](https://github.com/Kotlin/kotlinx-rpc/pull/227)
* Kotlin 2.1.0 by [@Mr3zee](https://github.com/Mr3zee) in [#244](https://github.com/Kotlin/kotlinx-rpc/pull/244)
* Added basic CheckedTypeAnnotation impl with compiler plugin check by [@Mr3zee](https://github.com/Mr3zee) in [#240](https://github.com/Kotlin/kotlinx-rpc/pull/240)
* Strict mode by [@Mr3zee](https://github.com/Mr3zee) in [#243](https://github.com/Kotlin/kotlinx-rpc/pull/243)

#### Breaking Changes 🔴 {id=Breaking_Changes_0_5_0}
* Api naming by [@Mr3zee](https://github.com/Mr3zee) in [#236](https://github.com/Kotlin/kotlinx-rpc/pull/236)
* Update Service Descriptors Generation by [@Mr3zee](https://github.com/Mr3zee) in [#227](https://github.com/Kotlin/kotlinx-rpc/pull/227)
* Added basic CheckedTypeAnnotation impl with compiler plugin check by [@Mr3zee](https://github.com/Mr3zee) in [#240](https://github.com/Kotlin/kotlinx-rpc/pull/240)

#### Deprecations ⚠️ {id=Deprecations_0_5_0}
* Api naming by [@Mr3zee](https://github.com/Mr3zee) in [#236](https://github.com/Kotlin/kotlinx-rpc/pull/236)
* Strict mode by [@Mr3zee](https://github.com/Mr3zee) in [#243](https://github.com/Kotlin/kotlinx-rpc/pull/243)

#### Infra 🚧 {id=Infra_0_5_0}
* Update the project structure to work with kotlin-master by [@Mr3zee](https://github.com/Mr3zee) in [#234](https://github.com/Kotlin/kotlinx-rpc/pull/234)
* Fixed version formatting with ENV vars by [@Mr3zee](https://github.com/Mr3zee) in [#235](https://github.com/Kotlin/kotlinx-rpc/pull/235)
* Fix Kotlin master compilation by [@Mr3zee](https://github.com/Mr3zee) in [#245](https://github.com/Kotlin/kotlinx-rpc/pull/245)
* Opt-out from annotations type safety analysis by [@Mr3zee](https://github.com/Mr3zee) in [#246](https://github.com/Kotlin/kotlinx-rpc/pull/246)

#### Other Changes 🧹 {id=Other_Changes_0_5_0}
* Added test for non-serializable params by [@Mr3zee](https://github.com/Mr3zee) in [#237](https://github.com/Kotlin/kotlinx-rpc/pull/237)
* Updated descriptor to use `RpcType` instead of `KType` directly by [@Mr3zee](https://github.com/Mr3zee) in [#239](https://github.com/Kotlin/kotlinx-rpc/pull/239)


## 0.4.0
> Published 5 November 2024

**Full Changelog**: [0.3.0...0.4.0](https://github.com/Kotlin/kotlinx-rpc/compare/0.3.0...0.4.0)

#### Features 🎉 {id=Features_0_4_0}
* Experimental support for: KRPC-125 Manual stream scope management by [@Mr3zee](https://github.com/Mr3zee) in [#214](https://github.com/Kotlin/kotlinx-rpc/pull/214)
* Introduce [@Rpc](https://github.com/Rpc) annotation by [@Mr3zee](https://github.com/Mr3zee) in [#216](https://github.com/Kotlin/kotlinx-rpc/pull/216)
* Support Kotlin 2.0.21 and 2.0.20 by [@Mr3zee](https://github.com/Mr3zee) in [#217](https://github.com/Kotlin/kotlinx-rpc/pull/217)

#### Breaking Changes 🔴 {id=Breaking_Changes_0_4_0}
* Introduce [@Rpc](https://github.com/Rpc) annotation by [@Mr3zee](https://github.com/Mr3zee) in [#216](https://github.com/Kotlin/kotlinx-rpc/pull/216)
* Remove support for Kotlin versions prior to 2.0 by [@Mr3zee](https://github.com/Mr3zee) in [#218](https://github.com/Kotlin/kotlinx-rpc/pull/218)

#### Infra 🚧 {id=Infra_0_4_0}
* Added proxy repository settings by [@Mr3zee](https://github.com/Mr3zee) in [#191](https://github.com/Kotlin/kotlinx-rpc/pull/191)
* Added Kotlin for ide configs to project by [@Mr3zee](https://github.com/Mr3zee) in [#219](https://github.com/Kotlin/kotlinx-rpc/pull/219)

#### Bug fixes 🐛 {id=Bug_fixes_0_4_0}
* Fix for KT-41082 by [@Mr3zee](https://github.com/Mr3zee) in [#225](https://github.com/Kotlin/kotlinx-rpc/pull/225)

#### Other Changes 🧹 {id=Other_Changes_0_4_0}
* Bump core deps by [@Mr3zee](https://github.com/Mr3zee) in [#220](https://github.com/Kotlin/kotlinx-rpc/pull/220)


## 0.3.0
> Published 1 October 2024

**Full Changelog**: [0.2.4...0.3.0](https://github.com/Kotlin/kotlinx-rpc/compare/0.2.4...0.3.0)

#### Features 🎉 {id=Features_0_3_0}
* Wasm Support by [@Mr3zee](https://github.com/Mr3zee) in [#190](https://github.com/Kotlin/kotlinx-rpc/pull/190)

#### Breaking Changes 🔴 {id=Breaking_Changes_0_3_0}
* Move kRPC declarations from core by [@Mr3zee](https://github.com/Mr3zee) in [#186](https://github.com/Kotlin/kotlinx-rpc/pull/186)

#### Bug fixes 🐛 {id=Bug_fixes_0_3_0}
* Fix kotlin/js code and samples by [@Mr3zee](https://github.com/Mr3zee) in [#179](https://github.com/Kotlin/kotlinx-rpc/pull/179)
* Fix regression of nested declarations in RPC interfaces by [@Mr3zee](https://github.com/Mr3zee) in [#181](https://github.com/Kotlin/kotlinx-rpc/pull/181)

#### Documentation 📗 {id=Documentation_0_3_0}
* Wording fixes by [@Mr3zee](https://github.com/Mr3zee) in [#175](https://github.com/Kotlin/kotlinx-rpc/pull/175)

#### Infra 🚧 {id=Infra_0_3_0}
* Infra enhancements by [@Mr3zee](https://github.com/Mr3zee) in [#206](https://github.com/Kotlin/kotlinx-rpc/pull/206)
* Fixed Wasm Publication by [@Mr3zee](https://github.com/Mr3zee) in [#208](https://github.com/Kotlin/kotlinx-rpc/pull/208)
* Update renovate configs by [@Mr3zee](https://github.com/Mr3zee) in [#185](https://github.com/Kotlin/kotlinx-rpc/pull/185)
* Configure JPMS checks by [@Mr3zee](https://github.com/Mr3zee) in [#187](https://github.com/Kotlin/kotlinx-rpc/pull/187)
* Update some ide configs by [@Mr3zee](https://github.com/Mr3zee) in [#188](https://github.com/Kotlin/kotlinx-rpc/pull/188)
* Added Gradle Doctor to the build by [@Mr3zee](https://github.com/Mr3zee) in [#189](https://github.com/Kotlin/kotlinx-rpc/pull/189)
* Added build cache and develocity plugin by [@Mr3zee](https://github.com/Mr3zee) in [#192](https://github.com/Kotlin/kotlinx-rpc/pull/192)
* Support variable Kotlin and project versions by [@Mr3zee](https://github.com/Mr3zee) in [#201](https://github.com/Kotlin/kotlinx-rpc/pull/201)
* Update renovate and some deps by [@Mr3zee](https://github.com/Mr3zee) in [#198](https://github.com/Kotlin/kotlinx-rpc/pull/198)

#### Other Changes 🧹 {id=Other_Changes_0_3_0}
* Bump version to 0.3.0-SNAPSHOT by [@Mr3zee](https://github.com/Mr3zee) in [#174](https://github.com/Kotlin/kotlinx-rpc/pull/174)
* Fix compiler tests after #172 by [@Mr3zee](https://github.com/Mr3zee) in [#180](https://github.com/Kotlin/kotlinx-rpc/pull/180)
* Remove unused and inactive annotation by [@kez-lab](https://github.com/kez-lab) in [#182](https://github.com/Kotlin/kotlinx-rpc/pull/182)
* Use built-in JsClass getter by [@Mr3zee](https://github.com/Mr3zee) in [#184](https://github.com/Kotlin/kotlinx-rpc/pull/184)
* Update actions/configure-pages action to v5 by [@renovate](https://github.com/renovate) in [#200](https://github.com/Kotlin/kotlinx-rpc/pull/200)
* Update Samples dependencies by [@renovate](https://github.com/renovate) in [#199](https://github.com/Kotlin/kotlinx-rpc/pull/199)
* Update Core dependencies (non-major) by [@renovate](https://github.com/renovate) in [#194](https://github.com/Kotlin/kotlinx-rpc/pull/194)
* Update Core dependencies (non-major) by [@renovate](https://github.com/renovate) in [#205](https://github.com/Kotlin/kotlinx-rpc/pull/205)

### New Contributors {id=New_Contributors_0_3_0}
* [@kez-lab](https://github.com/kez-lab) made their first contribution in [#182](https://github.com/Kotlin/kotlinx-rpc/pull/182)


## 0.2.4
> Published 20 August 2024

**Full Changelog**: [0.2.2...0.2.4](https://github.com/Kotlin/kotlinx-rpc/compare/0.2.2...0.2.4)

#### Features {id=Features_0_2_4}
* KRPC-18 Add K2 and IR code generation plugins, preserve KSP for K1 by [@Mr3zee](https://github.com/Mr3zee) in [#105](https://github.com/Kotlin/kotlinx-rpc/pull/105)
* Added 1.9.25 and 2.0.10 Kotlin Versions by [@Mr3zee](https://github.com/Mr3zee) in [#168](https://github.com/Kotlin/kotlinx-rpc/pull/168)

#### Bug fixes {id=Bug_fixes_0_2_4}
* KRPC-101 Check if the entire stream is not already closed. by [@pikinier20](https://github.com/pikinier20) in [#158](https://github.com/Kotlin/kotlinx-rpc/pull/158)
* KRPC-119 Exception Deserialization by [@Mr3zee](https://github.com/Mr3zee) in [#170](https://github.com/Kotlin/kotlinx-rpc/pull/170)
* Fix compilation on Kotlin/Native by [@Mr3zee](https://github.com/Mr3zee) in [#172](https://github.com/Kotlin/kotlinx-rpc/pull/172)

#### Infra {id=Infra_0_2_4}
* Add issue templates by [@Mr3zee](https://github.com/Mr3zee) in [#167](https://github.com/Kotlin/kotlinx-rpc/pull/167)

### New Contributors {id=New_Contributors_0_2_4}
* [@pikinier20](https://github.com/pikinier20) made their first contribution in [#158](https://github.com/Kotlin/kotlinx-rpc/pull/158)


## 0.2.2
> Published 5 August 2024

**Full Changelog**: [0.2.1...0.2.2](https://github.com/Kotlin/kotlinx-rpc/compare/0.2.1...0.2.2)

#### Bug fixes {id=Bug_fixes_0_2_2}
* Fix log error messages by [@Mr3zee](https://github.com/Mr3zee) in [#139](https://github.com/Kotlin/kotlinx-rpc/pull/139)
* KRPC-97 Race condition in stream cancellation locks the transport by [@Mr3zee](https://github.com/Mr3zee) in [#138](https://github.com/Kotlin/kotlinx-rpc/pull/138)
* Fix call cancellation by [@Mr3zee](https://github.com/Mr3zee) in [#141](https://github.com/Kotlin/kotlinx-rpc/pull/141)



## 0.2.1
> Published 1 July 2024

**Full Changelog**: [0.1.0...0.2.1](https://github.com/Kotlin/kotlinx-rpc/compare/0.1.0...0.2.1)

#### Breaking changes {id=Breaking_changes_0_2_1}
Release contains breaking changes, see the [migration guide](https://kotlin.github.io/kotlinx-rpc/0-2-0.html)

* Update the project structure to use a new versioning by [@Mr3zee](https://github.com/Mr3zee) in [#92](https://github.com/Kotlin/kotlinx-rpc/pull/92)
* Consistent module structure by [@Mr3zee](https://github.com/Mr3zee) in [#114](https://github.com/Kotlin/kotlinx-rpc/pull/114)
* KRPC-63 Reorganize modules into a logical structure by [@Mr3zee](https://github.com/Mr3zee) in [#110](https://github.com/Kotlin/kotlinx-rpc/pull/110)

#### Features {id=Features_0_2_1}
* KRPC-62 WebSocketSession KtorRPCClient by [@Mr3zee](https://github.com/Mr3zee) in [#107](https://github.com/Kotlin/kotlinx-rpc/pull/107)

#### Bug fixes {id=Bug_fixes_0_2_1}
* Fix typo by [@fatalistt](https://github.com/fatalistt) in [#76](https://github.com/Kotlin/kotlinx-rpc/pull/76)
* Fix README by [@Mr3zee](https://github.com/Mr3zee) in [#79](https://github.com/Kotlin/kotlinx-rpc/pull/79)
* Remove todos from repo links by [@Mr3zee](https://github.com/Mr3zee) in [#85](https://github.com/Kotlin/kotlinx-rpc/pull/85)
* Fix typo in README.md by [@zhelenskiy](https://github.com/zhelenskiy) in [#87](https://github.com/Kotlin/kotlinx-rpc/pull/87)
* Fix KDoc reference by [@Mr3zee](https://github.com/Mr3zee) in [#103](https://github.com/Kotlin/kotlinx-rpc/pull/103)
* Fix native targets compiler plugins (#93) by [@Mr3zee](https://github.com/Mr3zee) in [#112](https://github.com/Kotlin/kotlinx-rpc/pull/112)

#### Deprecations {id=Deprecations_0_2_1}
* KRPC-59 streamScoped has internal package by [@Mr3zee](https://github.com/Mr3zee) in [#104](https://github.com/Kotlin/kotlinx-rpc/pull/104)

#### Documentation {id=Documentation_0_2_1}
* Updated links on the docs website by [@Mr3zee](https://github.com/Mr3zee) in [#71](https://github.com/Kotlin/kotlinx-rpc/pull/71)
* Added search indexes publication to Algolia action by [@Mr3zee](https://github.com/Mr3zee) in [#73](https://github.com/Kotlin/kotlinx-rpc/pull/73)
* Fix algolia artifact in GH Actions by [@Mr3zee](https://github.com/Mr3zee) in [#80](https://github.com/Kotlin/kotlinx-rpc/pull/80)
* Docs: Add structure to existing content by [@vnikolova](https://github.com/vnikolova) in [#86](https://github.com/Kotlin/kotlinx-rpc/pull/86)
* Added build and test docs on PR by [@Mr3zee](https://github.com/Mr3zee) in [#97](https://github.com/Kotlin/kotlinx-rpc/pull/97)
* Fixed GH Actions for docs by [@Mr3zee](https://github.com/Mr3zee) in [#99](https://github.com/Kotlin/kotlinx-rpc/pull/99)
* Disable docs website autoupdate by [@Mr3zee](https://github.com/Mr3zee) in [#108](https://github.com/Kotlin/kotlinx-rpc/pull/108)
* KRPC-60 Update docs to match the new versioning scheme by [@Mr3zee](https://github.com/Mr3zee) in [#109](https://github.com/Kotlin/kotlinx-rpc/pull/109)

#### Infra {id=Infra_0_2_1}
* Update version to 0.1.1-SNAPSHOT by [@Mr3zee](https://github.com/Mr3zee) in [#64](https://github.com/Kotlin/kotlinx-rpc/pull/64)
* Version updates by [@Mr3zee](https://github.com/Mr3zee) in [#72](https://github.com/Kotlin/kotlinx-rpc/pull/72)
* Signing and Publication by [@Mr3zee](https://github.com/Mr3zee) in [#74](https://github.com/Kotlin/kotlinx-rpc/pull/74)
* IDEA. Issue links by [@turansky](https://github.com/turansky) in [#96](https://github.com/Kotlin/kotlinx-rpc/pull/96)
* IDEA. Vector icon by [@turansky](https://github.com/turansky) in [#98](https://github.com/Kotlin/kotlinx-rpc/pull/98)
* KRPC-71 Type-safe project accessors by [@Mr3zee](https://github.com/Mr3zee) in [#106](https://github.com/Kotlin/kotlinx-rpc/pull/106)

### New Contributors {id=New_Contributors_0_2_1}
* [@jvmusin](https://github.com/jvmusin) made their first contribution in [#69](https://github.com/Kotlin/kotlinx-rpc/pull/69)
* [@fatalistt](https://github.com/fatalistt) made their first contribution in [#76](https://github.com/Kotlin/kotlinx-rpc/pull/76)
* [@zhelenskiy](https://github.com/zhelenskiy) made their first contribution in [#87](https://github.com/Kotlin/kotlinx-rpc/pull/87)
* [@turansky](https://github.com/turansky) made their first contribution in [#96](https://github.com/Kotlin/kotlinx-rpc/pull/96)
* [@vnikolova](https://github.com/vnikolova) made their first contribution in [#86](https://github.com/Kotlin/kotlinx-rpc/pull/86)

