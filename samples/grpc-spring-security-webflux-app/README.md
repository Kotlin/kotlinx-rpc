# gRPC Spring Security WebFlux sample

This standalone application uses Spring WebFlux for HTTP endpoints and gRPC for RPC calls. It applies reactive method
security to both protocols.

From the repository root, publish the local artifacts with `./scripts/publish_local.sh`. Then run the application from
this directory with `gradle bootRun`. HTTP listens on port `8080`. gRPC listens on port `9090`.

The application has two in-memory users. The password of both users is `password`.

For gRPC calls, the access results are:

| User | Roles | `SayHello` | `SayGoodbye` |
|---|---|---|---|
| `ada` | `USER`, `ADMIN` | Granted | Granted |
| `bob` | `USER` | Granted | `PERMISSION_DENIED` |
| No credentials | None | `UNAUTHENTICATED` | `UNAUTHENTICATED` |

`GreetingService.sayGoodbye` needs the `ADMIN` role. Both the HTTP controller and the gRPC service call this service.
The service reads the caller from `ReactiveSecurityContextHolder`.

WebFlux uses the reactive user store. The gRPC security starter uses the blocking `UserDetailsService` from the same
user list.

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