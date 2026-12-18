# gRPC Spring Security sample

This standalone application protects a gRPC service with HTTP Basic authentication, a call rule, and method security.
It uses the `kotlinx-rpc-grpc-server-spring-boot4-security-starter`.
The starter version isn't published yet. The sample resolves it from the root build's local Maven repository.

From the repository root, publish the local artifacts with `./scripts/publish_local.sh`. Then run the application from
this directory with `gradle bootRun`. The server listens on port `8080` by default.

The application has two in-memory users. The password of both users is `password`.

| User | Roles | `SayHello` | `SayGoodbye` |
|---|---|---|---|
| `ada` | `USER`, `ADMIN` | Granted | Granted |
| `bob` | `USER` | Granted | `PERMISSION_DENIED` |
| No credentials | None | `UNAUTHENTICATED` | `UNAUTHENTICATED` |

Two layers decide access:

- The call rule in `GrpcSecurityConfiguration` requires the `USER` role for every method of `GreeterService`. It denies
  every other call.
- `@PreAuthorize` on `GreeterServiceImpl.sayGoodbye` requires the `ADMIN` role.

Use `grpcurl` with the sample proto to call the service:

```shell
# ada: granted
grpcurl -plaintext -H 'authorization: Basic YWRhOnBhc3N3b3Jk' -import-path src/main/proto -proto greeter.proto -d '{"name":"Ada"}' localhost:8080 greeter.GreeterService/SayGoodbye
# bob: PermissionDenied
grpcurl -plaintext -H 'authorization: Basic Ym9iOnBhc3N3b3Jk' -import-path src/main/proto -proto greeter.proto -d '{"name":"Bob"}' localhost:8080 greeter.GreeterService/SayGoodbye
# no credentials: Unauthenticated
grpcurl -plaintext -import-path src/main/proto -proto greeter.proto -d '{"name":"Ada"}' localhost:8080 greeter.GreeterService/SayHello
```

The starter uses the application's global authentication configuration. Its default interceptor uses HTTP Basic and
adds Bearer token authentication when `spring-security-oauth2-resource-server` is on the runtime classpath. An
application can declare a `GrpcServerSecurityInterceptor` bean to replace the default interceptor.

To use Bearer tokens in a custom interceptor, add `spring-security-oauth2-resource-server` and call `bearerToken()` in
the interceptor configuration. Add `spring-security-oauth2-jose` and a `JwtDecoder` for JWT validation. For opaque
tokens, declare an `OpaqueTokenIntrospector` bean.

To use `@PostAuthorize` on a `suspend` function, use `@EnableReactiveMethodSecurity` and add
`kotlinx-coroutines-reactor`. With `@EnableMethodSecurity`, the expression doesn't get the result of the function.
