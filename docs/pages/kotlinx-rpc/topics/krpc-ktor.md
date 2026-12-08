<!-- Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license. -->

# Ktor

The `kotlinx.rpc` library provides integration with the [Ktor framework](https://ktor.io).
This includes both server and client APIs.
Under the hood, the library uses [WebSocket](https://ktor.io/docs/websocket.html) plugin
to create a `KrpcTransport` and send and receive messages through it.

## Client {id="client"}

`kotlinx.rpc` provides a way to plug-in into existing Ktor clients with your RPC services.
To do that, the following DSL can be used:

```kotlin
val ktorClient = HttpClient {
    installKrpc {
        serialization {
            json()
        }
    }
}

val rpcClient: KtorKrpcClient =
    ktorClient.rpc("ws://localhost:4242/services") {
        rpcConfig {
            serialization {
                protobuf()
            }
        }
    }

// get an RPC service
val myService: MyService = rpcClient.withService<MyService>()
```

> Note that in this example, only the latter defined `KrpcConfig` will be used.
>
{style="note"}

## Server {id="server"}

`kotlinx.rpc` provides a way to plug-in into existing server routing with your RPC
services.
To do that, the following DSL can be used:

```kotlin
fun Application.module() {
    install(Krpc) {
        serialization {
            json()
        }
    }

    routing {
        rpc("/services") {
            rpcConfig {
                serialization {
                    protobuf()
                }
            }

            registerService<MyService> { MyServiceImpl() }
            registerService<MyOtherService> { MyOtherServiceImpl() }
            // more services if needed
        }
    }
}
```

## Ktor application example {id="ktor-application-example"}

An example code for a Ktor web application may look like this:

In common code, shared classes and services are defined:

```kotlin
@Serializable
data class ProcessedImage(
    val url: String,
    val numberOfCats: Int,
    val numberOfDogs: Int
)

@Rpc
interface ImageService {
    suspend fun processImage(url: String): ProcessedImage
}
```

In client code, create an HTTP client and access the service on a the desired route:

```kotlin
val client = HttpClient {
    installKrpc {
        serialization {
            json()
        }
    }
}

val service = client
    .rpc("/image-recognizer")
    .withService<ImageService>()

service.processImage(url = "https://catsanddogs.com/cats/1")
```

In server code, provide an implementation of the `ImageService` and register it on a route:

```kotlin
class ImageServiceImpl : ImageService {
    // some user defined classes
    private val downloader = Downloader()
    private val recognizer = AnimalRecognizer()

    override suspend fun processImage(url: Srting): ProcessedImage {
        val image = downloader.loadImage(url)
        return ProcessedImage(
            url,
            recognizer.getNumberOfCatsOnImage(image),
            recognizer.getNumberOfDogsOnImage(image)
        )
    }
}

fun main() {
    embeddedServer(Netty, port = 8080) {
        install(Krpc) {
            serialization {
                json()
            }
        }

        routing {
            rpc("/image-recognizer") {
                registerService<ImageService> { ImageServiceImpl() }
            }
        }
    }.start(wait = true)
}
```

For more details and complete examples, see the [code samples](%repo-tree-path%/samples).
