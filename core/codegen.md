# Core codegen

What the compiler plugin generates for each interface with an RPC annotation.
An RPC annotation is an annotation class with `@RpcMeta`, such as `@Krpc` or `@Grpc`.
The protocol additions are in [kRPC codegen](../krpc/codegen.md) and [gRPC codegen](../grpc/codegen.md).

## Declarations (FIR)

`FirRpcServiceSuperTypeExtension` adds the supertype `RpcService<Protocol, MyService>`.
The `Protocol` type argument is the `protocolClass` of the `@RpcMeta` on the RPC annotation.

`FirRpcServiceGenerator` declares these declarations in each interface that `FirRpcPredicates.rpcMeta` matches:

```
@Krpc interface MyService
  ├─ val descriptor            override of RpcService.descriptor
  ├─ val factory               override of RpcService.factory
  └─ class $rpcServiceStub     key RpcGeneratedStubKey. public, final, @Deprecated(HIDDEN)
       └─ companion object     key FirRpcServiceStubCompanionObject
```

The stub has the type parameter `T`.
Its bounds are `RpcUnaryResponseCaller<Protocol>` when the service has a `suspend` function,
and `RpcFlowResponseCaller<Protocol>` when the service has a function that returns a `Flow`.

## Bodies (IR)

`RpcIrServiceProcessor` selects the generator by the annotation:

| Annotation | Generator |
|---|---|
| `@Krpc` | `KrpcStubGenerator` |
| `@Grpc` | `GrpcStubGenerator` |
| Another RPC annotation | `RpcStubGenerator` |

`KrpcStubGenerator` and `GrpcStubGenerator` extend `RpcStubGenerator`. `RpcStubGenerator` generates this code for each RPC annotation:

| Declaration | Generated code |
|---|---|
| `$rpcServiceStub` | Implements the service. Each function passes an `RpcCall` to the caller of the stub. |
| The companion | Implements `RpcServiceDescriptor<Protocol, MyService>`, with one `RpcMethodDescriptor` for each function in `methods`. Also implements the `RpcServiceStubFactory` subtype for the functions of the service: `UnaryResponse`, `FlowResponse`, or `EitherResponse`. |
| `descriptor`, `factory` | Getters that return the companion |
| The service interface | Gets the `@WithServiceCompanion($rpcServiceStub.Companion::class)` annotation |

```kotlin
class `$rpcServiceStub`<T>(private val __rpc_stub_id: Long, private val __rpc_caller: T) : MyService {
    final override suspend fun myMethod(arg1: Type1, arg2: Type2): ReturnType {
        return __rpc_caller.callWithUnaryResponse(RpcCall(
            descriptor = Companion,
            callableName = "myMethod",
            arguments = listOf(arg1, arg2),
            serviceId = __rpc_stub_id,
        ))
    }
}
```

A function that isn't `suspend` and returns a `Flow` calls `__rpc_caller.callWithFlowResponse` (`isNonSuspendingWithFlowReturn()`).

At runtime, `MyService::class.descriptor` returns the companion as the descriptor, and `MyService::class.factory` returns it as the factory.
`client.service<MyService>()` makes the stub through the companion as the factory, with the client as the caller.

## Diagnostics

`FirRpcServiceDeclarationChecker` and `FirRpcStrictModeClassChecker` check each interface with an RPC annotation:

| Diagnostic | Condition |
|---|---|
| `MULTIPLE_RPC_META_ANNOTATIONS_ON_INTERFACE` | The interface has more than one RPC annotation |
| `TYPE_PARAMETERS_IN_RPC_INTERFACE` | The interface has type parameters |
| `TYPE_PARAMETERS_IN_RPC_FUNCTION` | A function has type parameters |
| `NON_SUSPENDING_REQUEST_WITHOUT_STREAMING_RETURN_TYPE` | A function isn't `suspend` and doesn't return a `Flow` |
| `SUSPENDING_SERVER_STREAMING_IN_RPC_SERVICE` | A `suspend` function returns a `Flow` |
| `AD_HOC_POLYMORPHISM_IN_RPC_SERVICE` | Two functions have the same name |
| `FIELD_IN_RPC_SERVICE` | The interface has a property |
| `STATE_FLOW_IN_RPC_SERVICE`, `SHARED_FLOW_IN_RPC_SERVICE` | A function signature has a `StateFlow` or a `SharedFlow`, at any depth |
| `NESTED_STREAMING_IN_RPC_SERVICE` | A `Flow` is inside another `Flow` |
| `NON_TOP_LEVEL_SERVER_STREAMING_IN_RPC_SERVICE` | A `Flow` is inside a parameter type or a return type, not the return type itself |

`FirRpcAnnotationChecker` checks each class with an RPC annotation:

| Diagnostic | Condition |
|---|---|
| `WRONG_RPC_ANNOTATION_TARGET` | The class isn't an interface or an annotation class |
