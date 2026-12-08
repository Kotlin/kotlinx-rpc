<!-- Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license. -->

# Server

Use `GrpcServer.serve { ... }` to configure and run a gRPC server in the current coroutine scope.

```kotlin
GrpcServer.serve {
    configuration {
        port = 50051
        defaultGracePeriod = 30.seconds
    }
    services {
        registerService<ImageRecognizer> { ImageRecognizerImpl() }
        registerService<EchoService> { EchoServiceImpl() }
    }
}
```

`defaultGracePeriod` sets how long the server waits for active RPCs to finish during shutdown.

Scope cancellation or a [shutdown signal](#grpc-server-shutdown-signal) starts shutdown.
Each call to `serve` starts a new server and suspends until
[shutdown](#grpc-server-shutdown) completes.

## Advanced usage {id="grpc-server-advanced-usage"}

To run code after the server starts, build a `GrpcServerDefinition` with
`GrpcServer { ... }` and call `serve` on that definition.
Once the server is ready, `serve` passes a `RunningGrpcServer` with the bound port
to the block. The server starts to shut down when the block completes.

```kotlin
GrpcServer {
    configuration {
        port = null
    }
    services {
        registerService<EchoService> { EchoServiceImpl() }
    }
}.serve { server ->
    println("Server running on port ${server.port}")
    awaitCancellation()
}
```

## Configuration {id="grpc-server-configuration"}

Set the options in the `configuration { ... }` block of the server builder.

<deflist>
<def title="port">

The port that the server listens on.
Defaults to 50051. With `null`, the server listens on any available port.
`RunningGrpcServer.port` returns the actual port.

</def>
<def title="defaultGracePeriod">

The time that the server waits for active calls to finish after a shutdown starts.
Defaults to 30 seconds. See [](#grpc-server-shutdown).

</def>
<def title="credentials">

Sets server credentials.
By default the server uses plaintext.
Use `tls(certificateChain, privateKey) { ... }` for secure communication.

</def>
<def title="messageMarshallerResolver">

A `GrpcMarshallerResolver` for custom serialization.
Not needed when using generated Protobuf types.
See [](grpc-services.md#no-proto).

</def>
<def title="intercept(...)">

Adds server-side interceptors for cross-cutting concerns like authentication,
logging, or metrics.

</def>
<def title="fallbackHandlerRegistry">

A custom `GrpcHandlerRegistry` for resolving services that were not
registered via `services { ... }`.
Unresolved services return `UNIMPLEMENTED` status by default.

</def>
<def title="maxInboundMessageSize">

The maximum size, in bytes, of an inbound message.
A larger message fails the call with `RESOURCE_EXHAUSTED`.
Defaults to 4 MiB (4,194,304 bytes).

</def>
<def title="maxInboundMetadataSize">

The maximum size, in bytes, of inbound metadata.
Defaults to 8 KiB (8,192 bytes).

</def>
<def title="keepAlive { ... }">

Configures server-side keep-alive pings to detect broken connections.
The server sends pings on all connections.

<deflist>
<def title="time">

The time without read activity after which the server sends a keepalive ping.
The default is two hours. With `Duration.INFINITE`, the server disables the pings.
Finite values must be at least 10 seconds.

</def>
<def title="timeout">

The time that the server waits for read activity after a keepalive ping.
Defaults to 20 seconds. With `Duration.INFINITE`, the server waits without limit.
Finite values must be at least 10 milliseconds.

</def>
</deflist>

</def>
<def title="maxConnectionIdle">

Sets the maximum connection idle time.
When a connection exceeds this idle time, the server begins to close it gracefully.
Defaults to `Duration.INFINITE` (no limit).

</def>
<def title="maxConnectionAge">

Sets the maximum connection age.
When a connection reaches this age, the server begins to close it gracefully.
Defaults to `Duration.INFINITE` (no limit).

</def>
<def title="maxConnectionAgeGrace">

Sets the grace time for the graceful connection termination.
Once the `maxConnectionAge` is reached, RPCs have the grace time to complete.
RPCs that do not complete in time will be cancelled, allowing the connection to terminate.
Defaults to `Duration.INFINITE`, which lets active RPCs run to completion.

</def>
</deflist>

Independent of `keepAlive`, the server limits how often a client can send keep-alive pings:

- On a connection with active calls: one ping every 5 minutes.
- On a connection without active calls: one ping every 2 hours on the JVM,
  and one every 5 minutes on Kotlin/Native.

These options are currently not configurable.

The limits restart each time the server sends response headers or data.
A client that repeatedly pings more often loses its connection.
The server sends `GOAWAY` with the debug data `too_many_pings`.

> On the JVM, the server provider must support `keepAlive`, `maxConnectionIdle`,
> `maxConnectionAge`, and `maxConnectionAgeGrace`.
> If the provider doesn't support these options, server creation throws a runtime exception.
> The Netty provider supports these options.
>
{style="note"}

> Finite durations must be less than `Int.MAX_VALUE` milliseconds (about 24.8 days).
>
{style="note"}

## Shutdown {id="grpc-server-shutdown"}

A server shuts down when one of these events occurs:

- The caller's coroutine scope is cancelled.
- The `serve { server -> ... }` block completes.
- A `GrpcServerShutdownSignal` that you pass to `serve` triggers.

At shutdown, the server rejects new calls and waits for active calls to finish during the grace period.
After the grace period, the server cancels the remaining calls.

Cancellation and the completion of the block use `defaultGracePeriod`.
If more than one shutdown starts, the server uses the shortest remaining grace period.

### Shutdown signal {id="grpc-server-shutdown-signal"}

A `GrpcServerShutdownSignal` starts a shutdown from outside the coroutine scope of the server.
`shutdown()` accepts a grace period which overwrites the `defaultGracePeriod`.

```kotlin
val shutdownSignal = GrpcServerShutdownSignal()

val serving = launch {
    GrpcServer.serve(shutdownSignal) {
        services {
            registerService<ImageRecognizer> { ImageRecognizerImpl() }
        }
    }
}

// Later, from any part of the application
shutdownSignal.shutdown(gracePeriod = 4.seconds)
serving.join()
```

If the signal triggers before `serve` starts, the server shuts down as soon as it starts.

## Custom grpc-java server builder {id="grpc-server-jvm-builder"}

On the JVM, `GrpcServer` accepts a factory for a grpc-java `io.grpc.ServerBuilder`.
Use it for an in-process server, a Unix domain socket, a custom transport,
or a grpc-java setting that `configuration` doesn't have.

Each call to `serve` calls the factory. Return a new builder each time.

```kotlin
val definition = GrpcServer(builderFactory = { InProcessServerBuilder.forName("my-server") }) {
    services {
        registerService<ImageRecognizer> { ImageRecognizerImpl() }
    }
}

definition.serve { server ->
    println("Listening on ${server.listenAddresses}")
    awaitCancellation()
}
```

- A setting that `configuration` doesn't have keeps the value of the builder.
- The configuration has no `port` and no credentials. Set them on the builder.
- `RunningGrpcServer.listenAddresses` lists the addresses of a server without a TCP port.
  For such a server, `port` is `-1`.
