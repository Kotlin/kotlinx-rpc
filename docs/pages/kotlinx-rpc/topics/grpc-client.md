<!-- Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license. -->

# Client

`GrpcClient` connects to a gRPC server and provides service stubs via `withService`.

```kotlin
import kotlinx.io.bytestring.ByteString
import kotlinx.rpc.grpc.client.GrpcClient
import kotlinx.rpc.withService
import ImageRecognizer

val client = GrpcClient("localhost", 50051) {
    credentials = plaintext()
}

val recognizer = client.withService<ImageRecognizer>()

val image = Image {
    data = ByteString(0, 1, 2, 3)
}
val result = recognizer.recognize(image)
```

## Configuration {id="grpc-client-configuration"}

<deflist>
<def title="credentials">

Sets client credentials. Use `plaintext()` for insecure connections (testing only)
or `tls { ... }` for secure communication.
Default TLS credentials are used when not specified.
On iOS, `tls { ... }` can't set a custom trust root or client certificate
(see [](grpc-limitations.md#grpc-ios-limitations)).

</def>
<def title="messageMarshallerResolver">

A `GrpcMarshallerResolver` for custom serialization.
Not needed when using generated Protobuf types.
See [](grpc-services.md#no-proto).

</def>
<def title="overrideAuthority">

Overrides the authority used with TLS and HTTP virtual hosting.
Does not change the actual host the client connects to.

</def>
<def title="intercept(...)">

Adds client-side interceptors.
Interceptors are executed in the order they are added.

</def>
<def title="keepAlive { ... }">

Keep-alive ensures that the connection between the client and the server remains active.
It helps detect connection issues before a request is made and helps maintain long-lived
idle connections.
Pings are disabled by default, because `time` is `Duration.INFINITE`.

<deflist>
<def title="time">

Specifies the maximum amount of time the channel can remain idle before a keep-alive ping is
sent to the server to check the connection state.
The default value is `Duration.INFINITE`, which effectively disables keep-alive pings.
Finite values must be at least 10 seconds.

</def>
<def title="timeout">

Sets the amount of time to wait for a keep-alive ping response.
If the server does not respond within this timeout, the connection will be considered broken.
The default value is 20 seconds. With `Duration.INFINITE`, the client waits without limit.
Finite values must be at least 10 milliseconds.

</def>
<def title="withoutCalls">

Defines whether keep-alive pings will be sent even when there
are no active RPCs on the connection. If set to `true`, pings will be sent regardless
of ongoing calls; otherwise, pings are only sent during active RPCs.
The default value is `false`.

</def>
</deflist>

</def>
<def title="userAgent">

Sets an application user-agent prefix. The header has the form
`<userAgent> <backend-user-agent>`, with the backend portion formatted as follows:

- JVM and Android (gRPC Java): `grpc-java-<transport>/<grpc-java-version>`,
  where the transport is, for example, `netty` or `okhttp`.
- Apple (grpc-swift): `kotlinx-rpc-swift/<kotlinx-rpc-version>`.

If unset, only the backend's user-agent is sent.
Set this property instead of adding `user-agent` to call metadata.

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
<def title="idleTimeout">

The time with no active RPCs after which the client enters idle mode and closes its
connections. A new RPC takes the client out of idle mode.
`Duration.INFINITE` disables automatic idle mode.
Defaults to 30 minutes.

</def>
</deflist>

> Finite durations must be less than `Int.MAX_VALUE` milliseconds (about 24.8 days).
>
{style="note"}

## Call options {id="grpc-client-call-options"}

`GrpcCallOptions` configures each RPC.

<deflist>
<def title="timeout">

The maximum duration to wait for the RPC to complete, measured from the start of the call.
If the call exceeds its deadline, it fails with `DEADLINE_EXCEEDED`.
Defaults to `Duration.INFINITE`, which sets no per-call timeout.

</def>
<def title="waitForReady">

Sets what a call does when the client can't connect to the server:

- `false` (the default): the call fails immediately with `UNAVAILABLE`.
- `true`: the call waits until the client connects. It fails with
  `DEADLINE_EXCEEDED` when its deadline expires.

A call that starts while the client is connecting always waits for that connection attempt.

When `waitForReady` is `true`, set a finite timeout.
Without a deadline, the call can remain pending indefinitely.

[Wait-for-ready semantics](https://github.com/grpc/grpc/blob/master/doc/wait-for-ready.md)
describes the connection behavior.

</def>
</deflist>

## Lifecycle {id="grpc-client-lifecycle"}

Call `shutdown()` to stop accepting new calls and `awaitTermination()`
to wait for in-flight calls to complete.
Use `shutdownNow()` to cancel all calls immediately.
