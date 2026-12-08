<!-- Copyright 2023-2024 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license. -->

# RPC Clients

For each declared service, `kotlinx.rpc` will generate an actual client implementation
that can be used to send requests to a server. This generated instance is
commonly called a stub in RPC.

> Note that we talk about generated stubs (service interface implementations on the client side)
> that must not be called directly.
> There might be a case when the generated code is not a stub, but a service declaration itself
> (for example, the services generated from
> [.proto files](https://grpc.io/docs/what-is-grpc/core-concepts/#service-definition)).
> In this case, you can use the generated code.
> See [](grpc-codegen.md).

To be able to get an instance of your service, you need to have an `RpcClient`.
You can call the `withService()` method on your client:

```kotlin
val rpcClient: RpcClient

val myService: MyService = rpcClient.withService<MyService>()
```

> Note that the type parameter of `withService` must be annotated with `@Rpc` annotation.

Now you have your client instance that is able to send RPC requests to your server.
`RpcClient` can have multiple services that communicate through it.
Conceptually, `RpcClient` is an abstraction of a client,
that is able to convent service requests
(represented by the `RpcCall` class)
into actual network requests.

You can provide your own implementations of the `RpcClient`.
But `kotlinx.rpc` already provides one out-of-the-box solution that uses
in-house RPC protocol (called [kRPC](krpc-client.md)), and we are working on supporting more
protocols (see [](grpc-configuration.md)).
