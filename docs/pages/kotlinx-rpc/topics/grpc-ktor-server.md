<!-- Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license. -->

# Ktor Server

> Want to get started quickly?
> [Generate a gRPC + Ktor project](https://start.ktor.io/p/kotlinx-rpc-grpc)
> with the Ktor Project Generator.

Similarly to [](grpc-server.md),
you can use gRPC with Ktor:

```kotlin
suspend fun Application.module() {
    grpc {
        configuration {
            port = PORT
        }
        services {
            registerService<MyService> { MyServiceImpl() }
        }
    }
}
```

`grpc` is a suspend function. It returns as soon as the server is ready to accept requests.
If the server can't bind to the configured port, `grpc` throws a `java.io.IOException`.

The gRPC server runs in the coroutine scope of the Ktor application and shuts down when the application stops.
If the block doesn't set the port, the server uses the `ktor.deployment.grpcPort` property
of the application configuration. Otherwise it uses the default port 50051.

Add the Ktor dependency to your project:

```kotlin
implementation("org.jetbrains.kotlinx:kotlinx-rpc-grpc-ktor-server:<version>")
```

Version to use:

[![Latest dev version](https://img.shields.io/badge/dynamic/xml?url=https%3A%2F%2Fredirector.kotlinlang.org%2Fmaven%2Fkxrpc-grpc%2Forg%2Fjetbrains%2Fkotlinx%2Fkotlinx-rpc-core%2Fmaven-metadata.xml&query=%2F%2Fmetadata%2Fversioning%2Flatest&label=Latest%20dev%20version&color=forest-green&cacheSeconds=60)](https://redirector.kotlinlang.org/maven/kxrpc-grpc)
