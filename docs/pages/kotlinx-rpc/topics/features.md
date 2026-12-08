<!-- Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license. -->

# Features

## Send and receive Flows {id="send-and-receive-flows"}

You can send and receive [Kotlin Flows](https://kotlinlang.org/docs/flow.html) in RPC
methods.
However, this only applies to the `Flow` type. `StateFlow` and `SharedFlow`
are not supported, and there are no plans to add support for them.

```kotlin
@Serializable
data class StreamRequest(
    @Contextual
    val innerFlow: Flow<Int>
)

@Rpc
interface MyService {
    fun sendStream(stream: Flow<Int>): Flow<String>

    suspend fun streamRequest(request: StreamRequest)
}
```

Another requirement is that server-side steaming (flows that are returned from a function),
must be the top-level type and the function must be non-suspending:

```kotlin
@Serializable
data class StreamResult(
    @Contextual
    val innerFlow: Flow<Int>
)

@Rpc
interface MyService {
    fun serverStream(): Flow<String> // ok
    suspend fun serverStream(): Flow<String> // not ok
    suspend fun serverStream(): StreamResult // not ok
}
```

> Note that flows that are declared in classes (like in `StreamRequest`) require a
> [Contextual](https://github.com/Kotlin/kotlinx.serialization/blob/master/docs/serializers.md#contextual-serialization)
> annotation.
>
{style="note"}
