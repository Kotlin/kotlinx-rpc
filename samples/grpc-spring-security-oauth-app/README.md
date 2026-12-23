# gRPC Spring Security OAuth sample

This standalone application issues OAuth 2.0 access tokens and validates them on gRPC calls. It uses the client
credentials grant.

From the repository root, publish the local artifacts with `./scripts/publish_local.sh`. Then run the application from
this directory with `gradle bootRun`. The authorization server listens on port `8080`. gRPC listens on port `9090`.

The client credentials are `greeter-client` and `secret`.

For gRPC calls, the access results are:

| Token scope | `SayHello` | `SayGoodbye` |
|---|---|---|
| `greeter.read` | Granted | `PERMISSION_DENIED` |
| `greeter.write` | `PERMISSION_DENIED` | Granted |
| No token | `UNAUTHENTICATED` | `UNAUTHENTICATED` |

`SayHello` needs `greeter.read`. `SayGoodbye` needs `greeter.write`.

Get a token with the `greeter.read` scope and call `SayHello`:

```shell
read_token=$(curl --fail --silent --show-error -u greeter-client:secret \
  -d grant_type=client_credentials -d scope=greeter.read \
  http://localhost:8080/oauth2/token | jq -r .access_token)
docker run --rm --add-host=host.docker.internal:host-gateway -v "$(pwd)/src/main/proto:/protos" fullstorydev/grpcurl \
  -plaintext -import-path /protos -proto greeter.proto \
  -H "authorization: Bearer $read_token" -d '{"name":"Ada"}' \
  host.docker.internal:9090 greeter.GreeterService/SayHello
docker run --rm --add-host=host.docker.internal:host-gateway -v "$(pwd)/src/main/proto:/protos" fullstorydev/grpcurl \
  -plaintext -import-path /protos -proto greeter.proto \
  -H "authorization: Bearer $read_token" -d '{"name":"Ada"}' \
  host.docker.internal:9090 greeter.GreeterService/SayGoodbye

write_token=$(curl --fail --silent --show-error -u greeter-client:secret \
  -d grant_type=client_credentials -d scope=greeter.write \
  http://localhost:8080/oauth2/token | jq -r .access_token)
docker run --rm --add-host=host.docker.internal:host-gateway -v "$(pwd)/src/main/proto:/protos" fullstorydev/grpcurl \
  -plaintext -import-path /protos -proto greeter.proto \
  -H "authorization: Bearer $write_token" -d '{"name":"Ada"}' \
  host.docker.internal:9090 greeter.GreeterService/SayGoodbye
docker run --rm --add-host=host.docker.internal:host-gateway -v "$(pwd)/src/main/proto:/protos" fullstorydev/grpcurl \
  -plaintext -import-path /protos -proto greeter.proto \
  -H "authorization: Bearer $write_token" -d '{"name":"Ada"}' \
  host.docker.internal:9090 greeter.GreeterService/SayHello
```

Run these commands from this directory. They need `curl`, `jq`, and Docker.

The authorization server generates a signing key at startup. Get a new token after each restart.