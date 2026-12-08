# IDE plugin

<tldr>

Install the [Kotlin External FIR Support (KEFS)](https://plugins.jetbrains.com/plugin/26480-kotlin-external-fir-support?noRedirect=true) plugin if you use `kotlinx.rpc` from an IntelliJ-based IDE.
KEFS is what makes compiler-generated declarations visible to the IDE.

</tldr>

`kotlinx.rpc` relies on an external Kotlin compiler plugin.
Gradle builds work without any extra IDE setup, but IntelliJ-based IDEs do not understand those generated
declarations on their own.
KEFS bridges that gap and keeps editor analysis aligned with the Gradle build.

## Why it is needed {id="ide-plugin-why-needed"}

KEFS is especially important when working with declarations that exist only after compiler-plugin analysis.

- `@Rpc` and `@Grpc` service metadata used by `withService`,
  `registerService`, and `serviceDescriptorOf`.
- Generated protobuf message builders, companions, descriptor bindings, and marshaller bindings.
- Additional declarations synthesized by the compiler plugin but not present in the raw generated Kotlin
  source files.

Without KEFS, the project can still compile with Gradle, but the IDE may show unresolved members,
incomplete navigation, or incorrect highlighting around compiler-generated declarations.

## Installation {id="ide-plugin-installation"}

Install [Kotlin External FIR Support](https://plugins.jetbrains.com/plugin/26480-kotlin-external-fir-support?noRedirect=true) from the JetBrains Marketplace.

No additional project configuration is required after installation.

## Version compatibility {id="ide-plugin-version-compatibility"}

KEFS is built on experimental IDE functionality.
In practice this means that support tracks newer IntelliJ-based IDE builds more closely than older ones.
If the IDE and compiler plugin disagree, first update to a recent IDE version and the latest KEFS version
from the Marketplace page.

> IntelliJ-based IDEs version 2026.1 (261) have a
> [known issue (KT-84711)](https://youtrack.jetbrains.com/issue/KT-84711)
> where FIR plugin-generated declarations may disappear after file changes.
> Use IDE versions 2025.1–2025.3 (251–253) until the fix ships (expected in 261.1).
>
{style="warning"}

## Links {id="ide-plugin-links"}

- Marketplace page:
  [Kotlin External FIR Support](https://plugins.jetbrains.com/plugin/26480-kotlin-external-fir-support?noRedirect=true)
- Source code and issue tracker:
  [Mr3zee/kotlin-plugins](https://github.com/Mr3zee/kotlin-plugins)
