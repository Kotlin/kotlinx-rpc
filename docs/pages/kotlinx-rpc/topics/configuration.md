<!-- Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license. -->

# Configuration

`KrpcConfig` is a class used to configure `KrpcClient` and `KrpcServer`
(not to be confused with `RpcClient` and `RpcServer`).

It has two children: `KrpcConfig.Client` and `KrpcConfig.Server`.
`Client` and `Server` may have shared properties as well as distinct ones.
To create instances of these configurations, DSL builders are provided:

- `rpcClientConfig`
- `rpcServerConfig`

```kotlin
val config: KrpcConfig.Client = rpcClientConfig { // same for KrpcConfig.Server with rpcServerConfig
    // configuration here
}
```

The following configuration options are available:

## `serialization` DSL {id="serialization-dsl"}

This parameter defines how serialization should work in RPC services
and is present in both client and server configurations.

The serialization process is used to encode and decode data in RPC requests,
so that the data can be transferred through the network.

Currently only `StringFormat` and `BinaryFormat` from
[kotlinx.serialization](https://github.com/Kotlin/kotlinx.serialization) are supported,
and by default you can choose from Json, Protobuf or Cbor formats:

```kotlin
rpcClientConfig {
    serialization {
        json { /* this: JsonBuilder from kotlinx.serialization */ }
        cbor { /* this: CborBuilder from kotlinx.serialization */ }
        protobuf { /* this: ProtobufBuilder from kotlinx.serialization */ }
    }
}
```

Only last defined format will be used to serialize requests.
If no format is specified, a runtime error will be thrown.
You can also define a custom format.

## `connector` DSL {id="connector-dsl"}

Connector is a part of kRPC that is responsible for sending and receiving data over the network.
You can configure the following parameters:

- `waitTimeout` - timeout for waiting for a service to be registered.
  Sometimes services can be registered after the server starts,
  and after the first requests starts to arrive from a peer.
  This parameter defines how long the server will wait for a service to be registered. <br/>
  The default value is `Duration.INFINITE`. <br/>
  Also, available a value of `dontWait()`.
- `callTimeout` - timeout for processing one message. <br/>
  The default value is `Duration.INFINITE`.
- `perCallBufferSize` - size of the messages buffer for one call.
  The buffer ignores the size in bytes and only counts the number of messages.
  This effectively provides a backpressure mechanism.
  If a peer is slow to process the message during a call,
  the buffer will be filled up and
  the sender will wait before sending more messages. <br/>
  Note that this is <b>per call</b>, not per connection. <br/>
  The default value is `1000`.

Example:

```kotlin
rpcClientConfig {
    connector {
        waitTimeout = 10.seconds
        callTimeout = 60.seconds
        perCallBufferSize = 1000
    }
}
```
