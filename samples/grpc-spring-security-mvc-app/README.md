# gRPC Spring Security MVC sample

This standalone application uses Spring MVC for HTTP endpoints and gRPC for RPC calls. It applies the same method security
rules to both protocols.

From the repository root, publish the local artifacts with `./scripts/publish_local.sh`. Then run the application from
this directory with `gradle bootRun`. HTTP listens on port `8080`. gRPC listens on port `9090`.

The application has two in-memory users. The password of both users is `password`.

For gRPC calls, the access results are:

| User | Roles | `SayHello` | `SayGoodbye` |
|---|---|---|---|
| `ada` | `USER`, `ADMIN` | Granted | Granted |
| `bob` | `USER` | Granted | `PERMISSION_DENIED` |
| No credentials | None | `UNAUTHENTICATED` | `UNAUTHENTICATED` |

`GreetingService.sayGoodbye` needs the `ADMIN` role. Both the REST controller and the gRPC service call this service.

gRPC calls run on `Dispatchers.Default` unless the application has a `GrpcServerCoroutineDispatcherProvider` bean.
The sample uses `GreetingService` as an example of blocking code, such as a JDBC query. For that reason, the gRPC
service switches to `Dispatchers.IO` before it calls `GreetingService`.

The starter sets the caller in `SecurityContextHolder` on each thread that the call runs on. `@PreAuthorize` and
`GreetingService` get the same caller on the `Dispatchers.IO` thread.

For database authentication and `@Transactional` service methods on one custom gRPC thread pool, use the
[Spring Data JPA sample](../grpc-spring-security-jpa-app/README.md).

Call the HTTP endpoint with `curl`:

```shell
curl -u ada:password http://localhost:8080/greetings/hello/Ada
curl -i -u bob:password http://localhost:8080/greetings/goodbye/Bob
```

Call the gRPC service with `grpcurl`:

```shell
grpcurl -plaintext -H 'authorization: Basic YWRhOnBhc3N3b3Jk' -import-path src/main/proto -proto greeter.proto -d '{"name":"Ada"}' localhost:9090 greeter.GreeterService/SayGoodbye
grpcurl -plaintext -H 'authorization: Basic Ym9iOnBhc3N3b3Jk' -import-path src/main/proto -proto greeter.proto -d '{"name":"Bob"}' localhost:9090 greeter.GreeterService/SayGoodbye
```