# gRPC Spring Boot 4 sample

This standalone application registers a `@Grpc` service bean with the `kotlinx-rpc-grpc-server-spring-boot4-starter`.
The starter version isn't published yet. The sample resolves it from the root build's local Maven repository.

From the repository root, publish the local artifacts with `./scripts/publish_local.sh`. Then run the application from
this directory with `gradle bootRun`. The server listens on port `8080` by default.

Use `grpcurl` with the sample proto to call the service:

```shell
grpcurl -plaintext -import-path src/main/proto -proto greeter.proto -d '{"name":"Ada"}' localhost:8080 greeter.GreeterService/SayHello
```

Spring finds the service implementation as a bean. You don't need to call `registerService`.