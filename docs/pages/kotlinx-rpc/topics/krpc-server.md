<!-- Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license. -->

# Server

## KrpcServer {id="krpc-server"}

`KrpcServer` abstract class implements `RpcServer`
and all the logic for processing RPC messages
and again leaves `KrpcTransport` methods for the specific implementations
(see [transports](transport.md)).

Example usage with custom transport:

```kotlin
// same MySimpleRpcTransport as in the client example above
class MySimpleRpcServer : KrpcServer(rpcServerConfig(), MySimpleRpcTransport())

val server = MySimpleRpcServer()
server.registerService<MyService> { MyServiceImpl() }
```

> Note that here we pass explicit `MyService` type parameter to the `registerService`
> method.
> You must explicitly specify the type of the service interface here,
> otherwise the server service will not be found.
>
> See [](annotation-type-safety.md) for more details.
>
{style="note"}
