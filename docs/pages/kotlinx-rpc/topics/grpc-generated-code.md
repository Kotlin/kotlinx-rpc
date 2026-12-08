<!-- Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license. -->

# Using generated code

This page shows how to work with the Kotlin types generated from <path>.proto</path> schemas.
For details on what the protoc plugins and the compiler plugin produce, see [](grpc-codegen.md).

> If you use an IntelliJ-based IDE, install the
> [Kotlin External FIR Support (KEFS)](ide-plugin.md) plugin so the editor can resolve
> compiler-generated declarations like `Companion` objects and `Builder` interfaces.
>
{style="note"}

## Building messages {id="grpc-building-messages"}

Every generated message has a builder DSL accessed through the extension `Companion.invoke` operator:

```kotlin
import com.example.HelloRequest

val request = HelloRequest {
    name = "kotlinx.rpc"
}
```

## Copying messages {id="grpc-copying-messages"}

Messages are immutable. Use `copy` extension to create a modified version:

```kotlin
import com.example.copy

val updated = request.copy {
    name = "grpc"
}
```

## Optional fields and clearing {id="grpc-optional-fields-and-clearing"}

Optional protobuf fields are generated as non-null Kotlin properties.
When such a field is absent, the generated property returns the protobuf default value for that field.
To check whether the field is actually present, use `presence.has<Field>`.
Generated builders and `copy { ... }` blocks also provide
`clear<Field>()`, which removes the field from the message instead of assigning its default value.

If you enable
[`rpc.protoc.buf.generate.optionalFieldOrNullGetters`](grpc-configuration.md#grpc-buf-generate-optional-field-or-null-getters) ,
the generator also adds `<field>OrNull` accessors for optional fields.

```protobuf
package com.example;

message User {
  optional string nickname = 1;
}
```

```kotlin
import com.example.User
import com.example.copy

val original = User {
    nickname = "neo"
}

check(original.presence.hasNickname)
check(original.nickname == "neo")

val cleared = original.copy {
    clearNickname()
}

check(!cleared.presence.hasNickname)
check(cleared.nickname == "")

// Available only when optionalFieldOrNullGetters is enabled:
check(cleared.nicknameOrNull == null)
```

Clearing a field affects subsequent serialization as well: once cleared, the field is absent from newly
encoded data and stays absent after decode.

## Enums {id="grpc-enums"}

Proto enums become Kotlin sealed types. Unknown values received over the wire
are represented as `UNRECOGNIZED`:

```protobuf
package com.example;

enum Priority {
  PRIORITY_UNSPECIFIED = 0;
  HIGH = 1;
  LOW = 2;
}

message Task {
  required Priority priority = 1;
}
```

```kotlin
import com.example.Priority
import com.example.Task

val task = Task {
    priority = Priority.HIGH
}
```

## Repeated fields {id="grpc-repeated-fields"}

Repeated fields map to Kotlin `List`:

```protobuf
package com.example;

message Numbers {
  repeated int32 values = 1;
  repeated string labels = 2;
}
```

```kotlin
import com.example.Numbers
import com.example.copy

val numbers = Numbers {
    values = listOf(1, 2, 3)
    labels = listOf("a", "b", "c")
}

val extended = numbers.copy {
    values = values + 4
}
```

## Map fields {id="grpc-map-fields"}

Map fields map to Kotlin `Map`:

```protobuf
package com.example;

message Config {
  map<string, int64> settings = 1;
}
```

```kotlin
import com.example.Config
import com.example.copy

val config = Config {
    settings = mapOf("timeout" to 30L, "retries" to 3L)
}

val updated = config.copy {
    settings = settings + ("retries" to 5L)
}
```

## Oneof fields {id="grpc-oneof-fields"}

Every member of a `oneof` is a flat, non-nullable property of the message,
used exactly like a singular field of the same type.
Setting a member makes it the active case. All inactive members return their default values.
The enum case property is generated with the name of the oneof field. It hold currently active state or
`NOT_SET` if none.

```protobuf
package com.example;

message Event {
  oneof payload {
    string text = 1;
    int32 code = 2;
  }
}
```

```kotlin
import com.example.Event
import com.example.EventPayloadCase
import com.example.payload
import com.example.presence
import com.example.whenPayload

val event = Event {
    text = "hello"
}

event.payload                 // EventPayloadCase.TEXT
event.text                    // "hello"
event.code                    // 0, not the active case
event.presence.hasText        // true

// exhaustive and typed dispatch
val length = event.whenPayload(
    text = { it.length },
    code = { it },
    notSet = { 0 },
)

// exhaustive `when` over the case
when (event.payload) {
    EventPayloadCase.TEXT -> println(event.text)
    EventPayloadCase.CODE -> println(event.code)
    EventPayloadCase.NOT_SET -> println("not set")
}
```

Assigning another member in a builder or in `copy` switches the case.
`clear<Member>()` clears the oneof only if that member is the active case,
`clear<Oneof>()` clears it regardless of the active case:

```kotlin
import com.example.copy

val switched = event.copy { code = 5 }       // payload == EventPayloadCase.CODE, text == ""
val cleared = event.copy { clearPayload() }  // payload == EventPayloadCase.NOT_SET
val same = event.copy { clearCode() }        // no-op, TEXT is still the active case
```

With `generate.optionalFieldOrNullGetters` enabled, every member also gets a
`<member>OrNull` getter that returns `null` unless the member is the active case.
The `when<Oneof>` functions can be disabled with
`generate.oneOfWhenFunctions = false`.

## Nested messages {id="grpc-nested-messages"}

Nested message types are accessed through the parent type:

```protobuf
package com.example;

message Outer {
  message Inner {
    required int32 value = 1;
  }

  required Inner inner = 1;
}
```

```kotlin
import com.example.Outer

val outer = Outer {
    inner = Outer.Inner {
        value = 42
    }
}
```

## Streaming RPCs {id="grpc-streaming-rpcs"}

Streaming signatures use `Flow`.
Given the following schema:

```protobuf
service Echo {
  rpc ServerStream(EchoRequest) returns (stream EchoResponse);
  rpc ClientStream(stream EchoRequest) returns (EchoResponse);
  rpc BidiStream(stream EchoRequest) returns (stream EchoResponse);
}
```

The generated interface looks like this:

```kotlin
@Grpc
interface Echo {
    @Grpc.Method(name = "ServerStream")
    fun serverStream(message: EchoRequest): Flow<EchoResponse>

    @Grpc.Method(name = "ClientStream")
    suspend fun clientStream(message: Flow<EchoRequest>): EchoResponse

    @Grpc.Method(name = "BidiStream")
    fun bidiStream(message: Flow<EchoRequest>): Flow<EchoResponse>
}
```

Implementation:

```kotlin
class EchoImpl : Echo {
    override fun serverStream(message: EchoRequest): Flow<EchoResponse> {
        return flow {
            repeat(3) { emit(EchoResponse { text = message.text }) }
        }
    }

    override suspend fun clientStream(message: Flow<EchoRequest>): EchoResponse {
        return EchoResponse { text = message.last().text }
    }

    override fun bidiStream(message: Flow<EchoRequest>): Flow<EchoResponse> {
        return message.map { EchoResponse { text = it.text } }
    }
}
```

Client usage:

```kotlin
val echo = client.withService<Echo>()

// Server streaming
echo.serverStream(EchoRequest { text = "hello" }).collect {
    println(it.text)
}

// Client streaming
val result = echo.clientStream(flow {
    emit(EchoRequest { text = "one" })
    emit(EchoRequest { text = "two" })
})

// Bidirectional streaming
echo.bidiStream(flow {
    emit(EchoRequest { text = "ping" })
}).collect {
    println(it.text)
}
```
