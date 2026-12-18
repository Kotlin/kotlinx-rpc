# gRPC Spring Security JPA sample

This standalone application uses Spring Data JPA to store gRPC greetings in an in-memory H2 database. Spring Security
loads users and roles from the database.

From the repository root, publish the local artifacts with `./scripts/publish_local.sh`. Then run the application from
this directory with `gradle bootRun`. gRPC listens on port `9090`.

The sample has two users. Both passwords are `password`.

| User | Roles | `SayHello` | `SayGoodbye` |
|---|---|---|---|
| `ada` | `USER`, `ADMIN` | Granted | Granted |
| `bob` | `USER` | Granted | `PERMISSION_DENIED` |
| No credentials | None | `UNAUTHENTICATED` | `UNAUTHENTICATED` |

`SayHello` stores a greeting in a transaction and returns the caller's greeting count. `SayGoodbye` needs the `ADMIN`
role and deletes greetings with the requested name.

The gRPC server uses a fixed thread pool with the `grpc-jpa-` prefix. The dispatcher runs both database authentication
and the service calls. The service methods use blocking JPA operations in non-suspending `@Transactional` functions.

The database is in memory. Its data resets when the application stops.

Call the gRPC service with `grpcurl`:

```shell
grpcurl -plaintext -H 'authorization: Basic YWRhOnBhc3N3b3Jk' -import-path src/main/proto -proto greeter.proto -d '{"name":"Ada"}' localhost:9090 greeter.GreeterService/SayHello
grpcurl -plaintext -H 'authorization: Basic Ym9iOnBhc3N3b3Jk' -import-path src/main/proto -proto greeter.proto -d '{"name":"Bob"}' localhost:9090 greeter.GreeterService/SayGoodbye
grpcurl -plaintext -H 'authorization: Basic YWRhOnBhc3N3b3Jk' -import-path src/main/proto -proto greeter.proto -d '{"name":"Ada"}' localhost:9090 greeter.GreeterService/SayGoodbye
grpcurl -plaintext -import-path src/main/proto -proto greeter.proto -d '{"name":"Ada"}' localhost:9090 greeter.GreeterService/SayHello
grpcurl -plaintext -H 'authorization: Basic Ym9iOndyb25n' -import-path src/main/proto -proto greeter.proto -d '{"name":"Bob"}' localhost:9090 greeter.GreeterService/SayHello
```