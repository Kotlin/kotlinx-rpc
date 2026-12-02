# Overview

This is the Kotlin compiler plugin for kotlinx-rpc. 
It runs in two phases: FIR (frontend diagnostics + declaration generation, uses K2) and IR (backend codegen).

## Build & Test

Use `assemble` task to do the basic check of the plugin.
Use `verify-compiler-plugin-compatibility` skill to check compilation on different versions of Kotlin.

Use `running_gradle_tests` skill for tests:
- All compiler plugin tests: `:tests:compiler-plugin-tests:test`
- Single box test (codegen): `:tests:compiler-plugin-tests:test --tests "*BoxTestGenerated.testSimple"`
- Single diagnostic test: `:tests:compiler-plugin-tests:test --tests "*DiagnosticTestGenerated.testRpcService"`
- Update expected `.fir.txt` and `.ir.txt` outputs after changing codegen: `:tests:compiler-plugin-tests:test -Pkotlin.test.update.test.data=true`

Test data lives in `tests/compiler-plugin-tests/src/testData/`:
- `box/*.kt` -- Black-box codegen tests. Must define `fun box(): String` returning `"OK"`. Paired with `.fir.txt` and `.ir.txt` expected outputs.
- `diagnostics/*.kt` -- FIR diagnostic tests. Use `<!DIAGNOSTIC_NAME!>code<!>` markers for expected errors. Paired with `.fir.txt` expected output.

Directives: `// RUN_PIPELINE_TILL: BACKEND` (full pipeline) or `// RUN_PIPELINE_TILL: FRONTEND` (FIR only).

## Generation References (detailed)

Protocol-specific codegen and diagnostics details live alongside each protocol module:
- [kRPC codegen](../krpc/codegen.md) -- stub class, companion descriptor, invokators
- [gRPC codegen](../grpc/codegen.md) -- gRPC-specific additions: `delegate()`, `MethodDescriptor`, streaming types
- [Protobuf codegen](../protobuf/codegen.md) -- `Builder` interface, `@WithProtoDescriptor`/`@WithGrpcMarshaller` annotations

## Generated test runners — Do not edit manually

`tests/compiler-plugin-tests/src/test-gen/` contains auto-generated Java test classes (`BoxTestGenerated.java`, `DiagnosticTestGenerated.java`). 
**Do not edit them manually.** Regenerate after adding, removing, or renaming test data files:
```
:tests:compiler-plugin-tests:generateTests
```

## Version Compatibility

See the `verify-compiler-plugin-compatibility` skill.

The gRPC release uses one set of four compiler plugin artifacts per Kotlin version.
Build and stage a set with `publishAllPublicationsToBuildRepoRepository` in the
`compiler-plugin` build. Set `-Pkotlin.compiler=<version>` to select the compiler.

Run `:tests:compiler-plugin-tests:test -Pkotlin.test.compiler=<version>` from
the root build to test a staged set with the matching Kotlin test framework.
The build reads the artifacts from `build/repo` and puts version-specific test
data in `tests/compiler-plugin-tests/build/test-workspaces/<version>`.

## Compiler internals investigation tip

When debugging issues involving the Kotlin compiler (compiler plugin code, FIR, IR),
**read the implementation of the API you're calling**, not just the signature. Compiler
APIs often have non-obvious side effects — e.g., a method named `addAnnotation` may
also validate argument types and modify the declaration's annotation list. Use
`searching_dependency_sources` to find the class, then `read_dependency_sources` to
read the actual method body. This prevents hours of guessing about behavior that is
plainly visible in the source.
