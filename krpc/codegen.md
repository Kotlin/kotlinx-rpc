# kRPC codegen

What the compiler plugin adds for an `@Krpc` interface to the [core codegen](../core/codegen.md).

## Companion

`KrpcStubGenerator` adds the supertype `KrpcServiceDescriptor<MyService>` and the `serializers` property to the companion:

```kotlin
companion object : RpcServiceDescriptor<KrpcProtocol, MyService>, KrpcServiceDescriptor<MyService> {
    override val serializers: Map<String, KrpcCallableSerializers> = mapOf(
        "myMethod" to KrpcCallableSerializers(
            parameters = listOf(MyTypeSerializer, null),
            returnType = null,
        ),
    )
}
```

| Value | Source |
|---|---|
| Map key | The callable name. A function without a type with a serializer has no entry. |
| `parameters` | One serializer for each parameter, in declaration order, or `null` |
| `returnType` | The serializer of the return type, or `null`. `Flow<T>` becomes `T`. |

## Serialization

The generated code gets the serializer of a parameter type or a return type from a `@Serializable(with = ...)` type annotation in the function signature.
For example: `fun myMethod(arg: @Serializable(with = MyTypeSerializer::class) MyType)`.
The serializer is one of these:

- The serializer object, when the serializer is an object.
- A call of the primary constructor, when the serializer is a class. When the constructor has parameters, the compilation fails with an exception.
- `null`, when the type in the signature has no `@Serializable(with = ...)`.

## Diagnostics

kRPC adds no diagnostics to the diagnostics in [core codegen](../core/codegen.md#diagnostics).
