# Overview

The `grpc` modules have the gRPC protocol: Kotlin Multiplatform clients and a server.

| Target | Client | Server |
|---|---|---|
| JVM | gRPC Java | gRPC Java |
| Android | gRPC Java | None |
| iOS, macOS, tvOS, watchOS | grpc-swift-2 on Network.framework, through the [Swift bridge](https://github.com/Kotlin/kotlinx-rpc-grpc-swift) | None |
| JS, WASM, Linux, MinGW | None | None |

Generated services, protobuf messages, interceptors, and unary and streaming calls have one common API on all client targets.

```
grpc-ktor-server --> grpc-server --\
                                    --> grpc-core --> grpc-marshaller --> :core
                     grpc-client --/

grpc-server-spring7 --> grpc-server
grpc-server-spring-boot4-starter --> grpc-server-spring7
grpc-server-spring-security7 --> grpc-server-spring7
grpc-server-spring-boot4-security-starter --> grpc-server-spring-boot4-starter
grpc-server-spring-boot4-security-starter --> grpc-server-spring-security7

grpc-marshaller-kotlinx-serialization --> grpc-marshaller

grpc-client (appleMain) --> kotlinx-rpc-grpc-swift (SwiftPM) --> grpc-swift-2, grpc-swift-nio-transport
```

Generated code: [gRPC codegen](codegen.md) and [protoc-gen codegen](../protoc-gen/codegen.md).

## Spring server integration

| Module | Content |
|---|---|
| `grpc-server-spring7` | A gRPC server in the lifecycle of Spring Framework 7. Finds `@Grpc` service beans in the application context. |
| `grpc-server-spring-boot4-starter` | Spring Boot 4 auto-configuration for server properties, interceptor beans, and SSL bundles. |
| `grpc-server-spring-security7` | Spring Security 7 for gRPC calls: authentication, call rules, and the security context for method security. |
| `grpc-server-spring-boot4-security-starter` | Spring Boot 4 auto-configuration for `grpc-server-spring-security7`. |

Samples: [Spring Boot server](../samples/grpc-spring-boot-app/README.md).
Spring Security samples: [basic](../samples/grpc-spring-security-app/README.md),
[Spring MVC](../samples/grpc-spring-security-mvc-app/README.md),
[Spring WebFlux](../samples/grpc-spring-security-webflux-app/README.md),
[OAuth 2.0](../samples/grpc-spring-security-oauth-app/README.md),
[a custom interceptor](../samples/grpc-spring-security-custom-interceptor-app/README.md), and
[Spring Data JPA](../samples/grpc-spring-security-jpa-app/README.md).

## Tests

The tests of `grpc-core` and `grpc-client` use [grpc-test-server](../tests/grpc-test-server/README.md).
Gradle builds the server, starts it on a free port, and waits for the `[GRPC-TEST-SERVER] Server started` line
before the tests run.

## iOS integration

- The iOS client requires iOS 18 or newer, and Xcode with Swift tools 6.3 or newer.
- The Kotlin Gradle plugin finds the transitive SwiftPM dependencies, but the application must also configure the
  Xcode linkage. Use the setup action of the Project Environment Preflight Checks in the Kotlin Multiplatform IDE
  plugin, or run `integrateLinkagePackage` for the Gradle module that makes the framework.
- If the build phase of the Kotlin framework is missing, also run `integrateEmbedAndSign`.
- More: the [user setup guide](https://kotlin.github.io/kotlinx-rpc/grpc-configuration.html#grpc-ios-xcode)
  and the [bridge README](https://github.com/Kotlin/kotlinx-rpc-grpc-swift).
