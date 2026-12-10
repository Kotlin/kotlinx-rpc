# Overview

The `:core` module is the protocol-agnostic runtime with the public API for RPC services.
It is a Kotlin Multiplatform module (JVM, JS, Native, WasmJS, WasmWasi).
The compiler plugin generates code against the interfaces of this module.

## Generated code

| Protocol | Reference |
|---|---|
| All RPC annotations | [core/codegen.md](codegen.md): stub class, companion descriptor and factory, invokators|
| kRPC | [krpc/codegen.md](../krpc/codegen.md): `KrpcServiceDescriptor`, `serializers` |
| gRPC | [grpc/codegen.md](../grpc/codegen.md): `delegate()`, `MethodDescriptor`, streaming types |
| Protobuf | [protobuf/codegen.md](../protobuf/codegen.md): `Builder` interface, `@WithProtoDescriptor` and `@WithGrpcMarshaller` |
