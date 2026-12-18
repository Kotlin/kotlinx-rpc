# gRPC Spring Security custom interceptor sample

This standalone application authenticates gRPC calls with an `x-api-key` header. It configures its own
`GrpcServerSecurityInterceptor` and doesn't use a Spring Security web stack.

From the repository root, publish the local artifacts with `./scripts/publish_local.sh`. Then run the application from
this directory with `gradle bootRun`. gRPC listens on port `9090`.

For gRPC calls, the access results are:

| API key | `SayHello` | `SayGoodbye` |
|---|---|---|
| `ada-key` | Granted | Granted |
| `bob-key` | Granted | `PERMISSION_DENIED` |
| No key | Granted | `UNAUTHENTICATED` |
| Invalid key | `UNAUTHENTICATED` | `UNAUTHENTICATED` |

Any caller can use `SayHello`. `SayGoodbye` needs the `ROLE_ADMIN` authority. The interceptor denies every other gRPC method.

Call the service with `grpcurl`:

```shell
grpcurl -plaintext -H 'x-api-key: ada-key' -import-path src/main/proto -proto greeter.proto -d '{"name":"Ada"}' localhost:9090 greeter.GreeterService/SayGoodbye
grpcurl -plaintext -H 'x-api-key: bob-key' -import-path src/main/proto -proto greeter.proto -d '{"name":"Bob"}' localhost:9090 greeter.GreeterService/SayGoodbye
grpcurl -plaintext -import-path src/main/proto -proto greeter.proto -d '{"name":"Ada"}' localhost:9090 greeter.GreeterService/SayHello
grpcurl -plaintext -import-path src/main/proto -proto greeter.proto -d '{"name":"Guest"}' localhost:9090 greeter.GreeterService/SayGoodbye
grpcurl -plaintext -H 'x-api-key: invalid' -import-path src/main/proto -proto greeter.proto -d '{"name":"Guest"}' localhost:9090 greeter.GreeterService/SayHello
```