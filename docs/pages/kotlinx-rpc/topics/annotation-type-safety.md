# Annotation type-safety

The library introduces a concept of annotation type-safety. Consider the following example:

```kotlin
@Rpc
interface MyService

class MyServiceImpl : MyService

fun <T> withService() {}
```

The compiler can't guarantee that the passed type parameter is the one for which the code generation was run:

```kotlin
withService<MyService>() // ok
withService<MyServiceImpl>() // compile time ok, runtime throws
```

The compiler plugin enforces annotation type-safety by requiring type parameters to have specific annotations,
like `@Rpc`.

```kotlin
@Rpc
interface MyService

class MyServiceImpl : MyService

fun <@Rpc T : Any> withService() {}
```

```kotlin
withService<MyService>() // ok
withService<MyServiceImpl>() // compile time error
```

> Annotation type safety only ensures that the resolved type parameters are annotated with the required
> annotation.
> The actual type of the passed argument may differ:
>
> ```kotlin
> fun <@Rpc T : Any> registerService(body: () -> T) {}
>
> // T is resolved to MyService,
> // but 'body' returns MyServiceImpl
> registerService<MyService> { MyServiceImpl() }
>
> // Error: T is resolved to MyServiceImpl
> registerService { MyServiceImpl() }
> ```
>
{style="note"}

Annotation type-safety can be enforced recursively:

```kotlin
@Rpc
annotation class Grpc

@Grpc
interface MyGrpcService

fun <@Rpc T> acceptAnyRpcType()
fun <@Grpc T> acceptOnlyGrpcType()

acceptAnyRpcType<MyService>() // OK
acceptAnyRpcType<MyGrpcService>() // OK

acceptOnlyGrpcType<MyService>() // Compiler time error
acceptOnlyGrpcType<MyGrpcService>() // OK
```

> This feature is highly experimental and may lead to unexpected behaviour. If you encounter any issues,
> please [report](https://github.com/Kotlin/kotlinx-rpc/issues/new?template=bug_report.md) them.
> To prevent critical bugs from affecting your app, you can disable this feature using the following
> configuration:
>
> ```kotlin
> // build.gradle.kts
> rpc {
>     annotationTypeSafetyEnabled = false // true by default
> }
> ```
>
{style="warning"}
