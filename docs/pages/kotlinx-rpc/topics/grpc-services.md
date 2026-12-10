<!-- Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license. -->

# Services

gRPC is serialization-agnostic by design, and `kotlinx.rpc` follows this principle.
Protobuf is the most common choice, but you can use any serialization format
by providing a custom `GrpcMarshaller`.
`kotlinx.serialization` support is provided out of the box.

There are three ways to define a gRPC service, depending on how much code generation you need:

- [Full proto generation](#full-proto) — service and messages defined in <path>.proto</path> files
- [Partial proto generation](#partial-proto) — only messages from <path>.proto</path>, service interface written by hand
- [No proto](#no-proto) — everything hand-written, any serialization via marshallers

## Full proto generation {id="full-proto"}

This is the default path. You define both messages and the service in a <path>.proto</path> file,
and the Gradle plugin generates all Kotlin code.
You only need to implement the service interface.

Given the following schema:

```protobuf
syntax = "proto3";

package com.example;

message Image {
  bytes data = 1;
}

message RecogniseResult {
  int32 category = 1;
}

service ImageRecognizer {
  rpc recognize(Image) returns (RecogniseResult);
}
```

The plugin generates the `Image` and `RecogniseResult` message types and
the `ImageRecognizer` service interface annotated with `@Grpc`.
You implement the service:

```kotlin
class ImageRecognizerImpl : ImageRecognizer {
    override suspend fun recognize(image: Image): RecogniseResult {
        val byte = image.data[0].toInt()

        return RecogniseResult {
            category = if (byte == 0) 0 else 1
        }
    }
}
```

Register it on the server and call it from the client:

<tabs>
<tab title="Server">

```kotlin
GrpcServer.serve {
    configuration {
        port = 50051
    }
    services {
        registerService<ImageRecognizer> { ImageRecognizerImpl() }
    }
}
```

</tab>
<tab title="Client">

```kotlin
val client = GrpcClient("localhost", 50051) {
    credentials = plaintext()
}

val recognizer = client.withService<ImageRecognizer>()

val image = Image {
    data = ByteString(0, 1, 2, 3)
}
val result = recognizer.recognize(image)
println("Category: ${result.category}")
```

</tab>
</tabs>

For details on what the protoc plugins and the compiler plugin generate,
see [](grpc-codegen.md).

## Partial proto generation {id="partial-proto"}

In this mode you only define messages in a <path>.proto</path> file (no `service` block)
and write the `@Grpc` service interface yourself.
This gives you full control over the service contract while still using generated Protobuf types.

Given the following schema:

```protobuf
syntax = "proto3";

package com.example;

message Image {
  bytes data = 1;
}

message RecogniseResult {
  int32 category = 1;
}
```

Write the service interface by hand with the `@Grpc` annotation:

```kotlin
@Grpc
interface ImageRecognizer {
    suspend fun recognize(image: Image): RecogniseResult
}
```

The generated `Image` and `RecogniseResult` types already have built-in Protobuf
marshallers, so no additional marshaller configuration is needed.
The rest of the setup — implementation, server, and client — is identical
to [full proto generation](#full-proto).

## No proto {id="no-proto"}

You can skip <path>.proto</path> files entirely and write both the service interface and message types
in Kotlin. In this case you must provide a `GrpcMarshallerResolver` so the framework knows
how to serialize and deserialize your types over the wire.

### Using kotlinx.serialization {id="no-proto-kotlinx-serialization"}

The `grpc-marshaller-kotlinx-serialization` module provides a ready-made resolver
that works with any `kotlinx.serialization` format.
Add the dependency:

```kotlin
implementation("org.jetbrains.kotlinx:kotlinx-rpc-grpc-marshaller-kotlinx-serialization:<version>")
```

Define your types with `@Serializable` and your service with `@Grpc`:

```kotlin
@Serializable
data class EchoMessage(val text: String)

@Grpc
interface EchoService {
    suspend fun echo(message: EchoMessage): EchoMessage
}

class EchoServiceImpl : EchoService {
    override suspend fun echo(message: EchoMessage): EchoMessage {
        return EchoMessage("${message.text} ${message.text}")
    }
}
```

Pass the resolver when creating the server and client using `asMarshallerResolver()`:

<tabs>
<tab title="Server">

```kotlin
GrpcServer.serve {
    configuration {
        port = 50051
        messageMarshallerResolver = Json.asMarshallerResolver()
    }
    services {
        registerService<EchoService> { EchoServiceImpl() }
    }
}
```

</tab>
<tab title="Client">

```kotlin
val client = GrpcClient("localhost", 50051) {
    messageMarshallerResolver = Json.asMarshallerResolver()
    credentials = plaintext()
}

val service = client.withService<EchoService>()
val result = service.echo(EchoMessage("hello"))
```

</tab>
</tabs>

Any `StringFormat` (such as `Json`) or `BinaryFormat`
(such as `Cbor` or `ProtoBuf`) can be used.

### Custom marshallers {id="no-proto-custom-marshallers"}

For full control over serialization, implement `GrpcMarshaller` directly
and provide a `GrpcMarshallerResolver`:

```kotlin
val stringMarshaller = object : GrpcMarshaller<String> {
    override fun prepare(value: String, config: GrpcMarshallerConfig?): GrpcEncodedMessage =
        GrpcEncodedMessage.of(value.encodeToByteArray())

    override fun decode(reader: GrpcMessageReader, config: GrpcMarshallerConfig?): String =
        reader.readByteArray().decodeToString()
}

val resolver = GrpcMarshallerResolver { kType ->
    when (kType.classifier) {
        String::class -> stringMarshaller
        else -> null
    }
}
```

Pass the resolver to both server and client via `messageMarshallerResolver`,
as shown above.

Alternatively, you can annotate individual message types with `@WithGrpcMarshaller`
to bind a marshaller directly to a type. In this case no resolver is needed for that type:

```kotlin
@WithGrpcMarshaller(MyMessage.Marshaller::class)
class MyMessage(val value: String) {
    object Marshaller : GrpcMarshaller<MyMessage> {
        override fun prepare(value: MyMessage, config: GrpcMarshallerConfig?): GrpcEncodedMessage =
            GrpcEncodedMessage.of(value.value.encodeToByteArray())

        override fun decode(reader: GrpcMessageReader, config: GrpcMarshallerConfig?): MyMessage =
            MyMessage(reader.readByteArray().decodeToString())
    }
}
```
