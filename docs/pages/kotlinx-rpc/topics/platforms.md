<!-- Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license. -->

# Platforms

`kotlinx.rpc` is a KMP library, so we aim to support all available platforms.
However, we are also a multi-module library, meaning that some modules may not support some platforms.
Current high-level status:

| Subsystem | Supported Platforms | Notes |
|---|---|---|
| Core | Jvm (incl. Android), Js, WasmJs, WasmWasi, Apple, Linux, Windows, Android Native |  |
| kRPC | Jvm (incl. Android), Js, WasmJs, Apple, Linux, Windows, Android Native | WasmWasi is blocked by [kotlin-logging](https://github.com/oshai/kotlin-logging/issues/433). |
| gRPC | Jvm, Android, Apple, Linux |  |

> <b>Android:</b>
> Core and kRPC modules publish Jvm artifacts that can be used as dependencies in Android projects.
> The gRPC subsystem additionally provides first-class Android integration through the Gradle plugin,
> including support for Android source sets, build variants, product flavors,
> and AGP 9.x projects with built-in Kotlin support.
> See [gRPC Configuration](grpc-configuration.md#grpc-android-setup)
> for Android setup details.
>
{style="note"}

The following table contains a list of all published modules and their supported platforms.

> Targets marked with the <b>[stub]</b> tag have published artifacts,
> but their runtime functionally is not supported.
> This is done to make sure that user projects sync without errors when some target is not present.
>
{style="note"}

<table>
    <tr>
        <td>Module</td>
        <td>Jvm</td>
        <td>Js</td>
        <td>Wasm</td>
        <td>Native</td>
    </tr>
    <!--   Don't delete comment tags, they are used for automated platforms table generation     -->
    <!--   Don't modify content in between the tags     -->
    <!--    PLATFORMS_TABLE_START    -->
<tr>
<td>core</td>
<td>jvm</td>
<td><list><li>browser</li><li>node</li></list></td>
<td><list><li>wasmJs<list><li>browser</li><li>node</li></list></li><li>wasmWasi<list><li>node</li></list></li></list></td>
<td><list><li>apple<list><li>ios<list><li>iosArm64</li><li>iosSimulatorArm64</li><li>iosX64</li></list></li><li>macos<list><li>macosArm64</li></list></li><li>watchos<list><li>watchosArm64</li><li>watchosDeviceArm64</li><li>watchosSimulatorArm64</li></list></li><li>tvos<list><li>tvosArm64</li><li>tvosSimulatorArm64</li></list></li></list></li><li>linux<list><li>linuxArm64</li><li>linuxX64</li></list></li><li>windows<list><li>mingwX64</li></list></li><li>androidNative<list><li>androidNativeArm32</li><li>androidNativeArm64</li><li>androidNativeX64</li><li>androidNativeX86</li></list></li></list></td>
</tr>
<tr>
<td>utils</td>
<td>jvm</td>
<td><list><li>browser</li><li>node</li></list></td>
<td><list><li>wasmJs<list><li>browser</li><li>node</li></list></li><li>wasmWasi<list><li>node</li></list></li></list></td>
<td><list><li>apple<list><li>ios<list><li>iosArm64</li><li>iosSimulatorArm64</li><li>iosX64</li></list></li><li>macos<list><li>macosArm64</li></list></li><li>watchos<list><li>watchosArm64</li><li>watchosDeviceArm64</li><li>watchosSimulatorArm64</li></list></li><li>tvos<list><li>tvosArm64</li><li>tvosSimulatorArm64</li></list></li></list></li><li>linux<list><li>linuxArm64</li><li>linuxX64</li></list></li><li>windows<list><li>mingwX64</li></list></li><li>androidNative<list><li>androidNativeArm32</li><li>androidNativeArm64</li><li>androidNativeX64</li><li>androidNativeX86</li></list></li></list></td>
</tr>
<tr>
<td>grpc-client</td>
<td>jvm</td>
<td>-</td>
<td>-</td>
<td><list><li>apple<list><li>ios<list><li>iosArm64</li><li>iosSimulatorArm64</li><li>iosX64</li></list></li><li>macos<list><li>macosArm64</li></list></li><li>watchos<list><li>watchosArm64</li><li>watchosDeviceArm64</li><li>watchosSimulatorArm64</li></list></li><li>tvos<list><li>tvosArm64</li><li>tvosSimulatorArm64</li></list></li></list></li></list></td>
</tr>
<tr>
<td>grpc-core</td>
<td>jvm</td>
<td>-</td>
<td>-</td>
<td><list><li>apple<list><li>ios<list><li>iosArm64</li><li>iosSimulatorArm64</li><li>iosX64</li></list></li><li>macos<list><li>macosArm64</li></list></li><li>watchos<list><li>watchosArm64</li><li>watchosDeviceArm64</li><li>watchosSimulatorArm64</li></list></li><li>tvos<list><li>tvosArm64</li><li>tvosSimulatorArm64</li></list></li></list></li></list></td>
</tr>
<tr>
<td>grpc-ktor-server</td>
<td>jvm</td>
<td>-</td>
<td>-</td>
<td>-</td>
</tr>
<tr>
<td>grpc-marshaller</td>
<td>jvm</td>
<td>-</td>
<td>-</td>
<td><list><li>apple<list><li>ios<list><li>iosArm64</li><li>iosSimulatorArm64</li><li>iosX64</li></list></li><li>macos<list><li>macosArm64</li></list></li><li>watchos<list><li>watchosArm64</li><li>watchosDeviceArm64</li><li>watchosSimulatorArm64</li></list></li><li>tvos<list><li>tvosArm64</li><li>tvosSimulatorArm64</li></list></li></list></li><li>linux<list><li>linuxArm64</li><li>linuxX64</li></list></li></list></td>
</tr>
<tr>
<td>grpc-marshaller-kotlinx-serialization</td>
<td>jvm</td>
<td>-</td>
<td>-</td>
<td><list><li>apple<list><li>ios<list><li>iosArm64</li><li>iosSimulatorArm64</li><li>iosX64</li></list></li><li>macos<list><li>macosArm64</li></list></li><li>watchos<list><li>watchosArm64</li><li>watchosDeviceArm64</li><li>watchosSimulatorArm64</li></list></li><li>tvos<list><li>tvosArm64</li><li>tvosSimulatorArm64</li></list></li></list></li></list></td>
</tr>
<tr>
<td>grpc-server</td>
<td>jvm</td>
<td>-</td>
<td>-</td>
<td>-</td>
</tr>
<tr>
<td>krpc-client</td>
<td>jvm</td>
<td><list><li>browser</li><li>node</li></list></td>
<td><list><li>wasmJs<list><li>browser</li><li>node</li></list></li><li>wasmWasi<list><li>node</li></list></li></list></td>
<td><list><li>apple<list><li>ios<list><li>iosArm64</li><li>iosSimulatorArm64</li><li>iosX64</li></list></li><li>macos<list><li>macosArm64</li></list></li><li>watchos<list><li>watchosArm64</li><li>watchosDeviceArm64</li><li>watchosSimulatorArm64</li></list></li><li>tvos<list><li>tvosArm64</li><li>tvosSimulatorArm64</li></list></li></list></li><li>linux<list><li>linuxArm64</li><li>linuxX64</li></list></li><li>windows<list><li>mingwX64</li></list></li><li>androidNative<list><li>androidNativeArm32</li><li>androidNativeArm64</li><li>androidNativeX64</li><li>androidNativeX86</li></list></li></list></td>
</tr>
<tr>
<td>krpc-core</td>
<td>jvm</td>
<td><list><li>browser</li><li>node</li></list></td>
<td><list><li>wasmJs<list><li>browser</li><li>node</li></list></li><li>wasmWasi<list><li>node</li></list></li></list></td>
<td><list><li>apple<list><li>ios<list><li>iosArm64</li><li>iosSimulatorArm64</li><li>iosX64</li></list></li><li>macos<list><li>macosArm64</li></list></li><li>watchos<list><li>watchosArm64</li><li>watchosDeviceArm64</li><li>watchosSimulatorArm64</li></list></li><li>tvos<list><li>tvosArm64</li><li>tvosSimulatorArm64</li></list></li></list></li><li>linux<list><li>linuxArm64</li><li>linuxX64</li></list></li><li>windows<list><li>mingwX64</li></list></li><li>androidNative<list><li>androidNativeArm32</li><li>androidNativeArm64</li><li>androidNativeX64</li><li>androidNativeX86</li></list></li></list></td>
</tr>
<tr>
<td>krpc-logging</td>
<td>jvm</td>
<td><list><li>browser</li><li>node</li></list></td>
<td><list><li>wasmJs<list><li>browser</li><li>node</li></list></li><li>wasmWasi<list><li>node</li></list></li></list></td>
<td><list><li>apple<list><li>ios<list><li>iosArm64</li><li>iosSimulatorArm64</li><li>iosX64</li></list></li><li>macos<list><li>macosArm64</li></list></li><li>watchos<list><li>watchosArm64</li><li>watchosDeviceArm64</li><li>watchosSimulatorArm64</li></list></li><li>tvos<list><li>tvosArm64</li><li>tvosSimulatorArm64</li></list></li></list></li><li>linux<list><li>linuxArm64</li><li>linuxX64</li></list></li><li>windows<list><li>mingwX64</li></list></li><li>androidNative<list><li>androidNativeArm32</li><li>androidNativeArm64</li><li>androidNativeX64</li><li>androidNativeX86</li></list></li></list></td>
</tr>
<tr>
<td>krpc-server</td>
<td>jvm</td>
<td><list><li>browser</li><li>node</li></list></td>
<td><list><li>wasmJs<list><li>browser</li><li>node</li></list></li><li>wasmWasi<list><li>node</li></list></li></list></td>
<td><list><li>apple<list><li>ios<list><li>iosArm64</li><li>iosSimulatorArm64</li><li>iosX64</li></list></li><li>macos<list><li>macosArm64</li></list></li><li>watchos<list><li>watchosArm64</li><li>watchosDeviceArm64</li><li>watchosSimulatorArm64</li></list></li><li>tvos<list><li>tvosArm64</li><li>tvosSimulatorArm64</li></list></li></list></li><li>linux<list><li>linuxArm64</li><li>linuxX64</li></list></li><li>windows<list><li>mingwX64</li></list></li><li>androidNative<list><li>androidNativeArm32</li><li>androidNativeArm64</li><li>androidNativeX64</li><li>androidNativeX86</li></list></li></list></td>
</tr>
<tr>
<td>protobuf</td>
<td>jvm</td>
<td>-</td>
<td>-</td>
<td><list><li>apple<list><li>ios<list><li>iosArm64</li><li>iosSimulatorArm64</li><li>iosX64</li></list></li><li>macos<list><li>macosArm64</li></list></li><li>watchos<list><li>watchosArm64</li><li>watchosDeviceArm64</li><li>watchosSimulatorArm64</li></list></li><li>tvos<list><li>tvosArm64</li><li>tvosSimulatorArm64</li></list></li></list></li><li>linux<list><li>linuxArm64</li><li>linuxX64</li></list></li></list></td>
</tr>
<tr>
<td>protobuf-lite</td>
<td>jvm</td>
<td>-</td>
<td>-</td>
<td><list><li>apple<list><li>ios<list><li>iosArm64</li><li>iosSimulatorArm64</li><li>iosX64</li></list></li><li>macos<list><li>macosArm64</li></list></li><li>watchos<list><li>watchosArm64</li><li>watchosDeviceArm64</li><li>watchosSimulatorArm64</li></list></li><li>tvos<list><li>tvosArm64</li><li>tvosSimulatorArm64</li></list></li></list></li><li>linux<list><li>linuxArm64</li><li>linuxX64</li></list></li></list></td>
</tr>
<tr>
<td>protobuf-wkt</td>
<td>jvm</td>
<td>-</td>
<td>-</td>
<td><list><li>apple<list><li>ios<list><li>iosArm64</li><li>iosSimulatorArm64</li><li>iosX64</li></list></li><li>macos<list><li>macosArm64</li></list></li><li>watchos<list><li>watchosArm64</li><li>watchosDeviceArm64</li><li>watchosSimulatorArm64</li></list></li><li>tvos<list><li>tvosArm64</li><li>tvosSimulatorArm64</li></list></li></list></li><li>linux<list><li>linuxArm64</li><li>linuxX64</li></list></li></list></td>
</tr>
<tr>
<td>krpc-ktor-client</td>
<td>jvm</td>
<td><list><li>browser</li><li>node</li></list></td>
<td><list><li>wasmJs<list><li>browser</li><li>node</li></list></li></list></td>
<td><list><li>apple<list><li>ios<list><li>iosArm64</li><li>iosSimulatorArm64</li><li>iosX64</li></list></li><li>macos<list><li>macosArm64</li></list></li><li>watchos<list><li>watchosArm64</li><li>watchosDeviceArm64</li><li>watchosSimulatorArm64</li></list></li><li>tvos<list><li>tvosArm64</li><li>tvosSimulatorArm64</li></list></li></list></li><li>linux<list><li>linuxArm64</li><li>linuxX64</li></list></li><li>windows<list><li>mingwX64</li></list></li><li>androidNative<list><li>androidNativeArm32</li><li>androidNativeArm64</li><li>androidNativeX64</li><li>androidNativeX86</li></list></li></list></td>
</tr>
<tr>
<td>krpc-ktor-core</td>
<td>jvm</td>
<td><list><li>browser</li><li>node</li></list></td>
<td><list><li>wasmJs<list><li>browser</li><li>node</li></list></li></list></td>
<td><list><li>apple<list><li>ios<list><li>iosArm64</li><li>iosSimulatorArm64</li><li>iosX64</li></list></li><li>macos<list><li>macosArm64</li></list></li><li>watchos<list><li>watchosArm64</li><li>watchosDeviceArm64</li><li>watchosSimulatorArm64</li></list></li><li>tvos<list><li>tvosArm64</li><li>tvosSimulatorArm64</li></list></li></list></li><li>linux<list><li>linuxArm64</li><li>linuxX64</li></list></li><li>windows<list><li>mingwX64</li></list></li><li>androidNative<list><li>androidNativeArm32</li><li>androidNativeArm64</li><li>androidNativeX64</li><li>androidNativeX86</li></list></li></list></td>
</tr>
<tr>
<td>krpc-ktor-server</td>
<td>jvm</td>
<td><list><li>browser</li><li>node</li></list></td>
<td><list><li>wasmJs<list><li>browser</li><li>node</li></list></li></list></td>
<td><list><li>apple<list><li>ios<list><li>iosArm64</li><li>iosSimulatorArm64</li><li>iosX64</li></list></li><li>macos<list><li>macosArm64</li></list></li><li>watchos<list><li>watchosArm64</li><li>watchosDeviceArm64</li><li>watchosSimulatorArm64</li></list></li><li>tvos<list><li>tvosArm64</li><li>tvosSimulatorArm64</li></list></li></list></li><li>linux<list><li>linuxArm64</li><li>linuxX64</li></list></li><li>windows<list><li>mingwX64</li></list></li><li>androidNative<list><li>androidNativeArm32</li><li>androidNativeArm64</li><li>androidNativeX64</li><li>androidNativeX86</li></list></li></list></td>
</tr>
<tr>
<td>krpc-serialization-cbor</td>
<td>jvm</td>
<td><list><li>browser</li><li>node</li></list></td>
<td><list><li>wasmJs<list><li>browser</li><li>node</li></list></li><li>wasmWasi<list><li>node</li></list></li></list></td>
<td><list><li>apple<list><li>ios<list><li>iosArm64</li><li>iosSimulatorArm64</li><li>iosX64</li></list></li><li>macos<list><li>macosArm64</li></list></li><li>watchos<list><li>watchosArm64</li><li>watchosDeviceArm64</li><li>watchosSimulatorArm64</li></list></li><li>tvos<list><li>tvosArm64</li><li>tvosSimulatorArm64</li></list></li></list></li><li>linux<list><li>linuxArm64</li><li>linuxX64</li></list></li><li>windows<list><li>mingwX64</li></list></li><li>androidNative<list><li>androidNativeArm32</li><li>androidNativeArm64</li><li>androidNativeX64</li><li>androidNativeX86</li></list></li></list></td>
</tr>
<tr>
<td>krpc-serialization-core</td>
<td>jvm</td>
<td><list><li>browser</li><li>node</li></list></td>
<td><list><li>wasmJs<list><li>browser</li><li>node</li></list></li><li>wasmWasi<list><li>node</li></list></li></list></td>
<td><list><li>apple<list><li>ios<list><li>iosArm64</li><li>iosSimulatorArm64</li><li>iosX64</li></list></li><li>macos<list><li>macosArm64</li></list></li><li>watchos<list><li>watchosArm64</li><li>watchosDeviceArm64</li><li>watchosSimulatorArm64</li></list></li><li>tvos<list><li>tvosArm64</li><li>tvosSimulatorArm64</li></list></li></list></li><li>linux<list><li>linuxArm64</li><li>linuxX64</li></list></li><li>windows<list><li>mingwX64</li></list></li><li>androidNative<list><li>androidNativeArm32</li><li>androidNativeArm64</li><li>androidNativeX64</li><li>androidNativeX86</li></list></li></list></td>
</tr>
<tr>
<td>krpc-serialization-json</td>
<td>jvm</td>
<td><list><li>browser</li><li>node</li></list></td>
<td><list><li>wasmJs<list><li>browser</li><li>node</li></list></li><li>wasmWasi<list><li>node</li></list></li></list></td>
<td><list><li>apple<list><li>ios<list><li>iosArm64</li><li>iosSimulatorArm64</li><li>iosX64</li></list></li><li>macos<list><li>macosArm64</li></list></li><li>watchos<list><li>watchosArm64</li><li>watchosDeviceArm64</li><li>watchosSimulatorArm64</li></list></li><li>tvos<list><li>tvosArm64</li><li>tvosSimulatorArm64</li></list></li></list></li><li>linux<list><li>linuxArm64</li><li>linuxX64</li></list></li><li>windows<list><li>mingwX64</li></list></li><li>androidNative<list><li>androidNativeArm32</li><li>androidNativeArm64</li><li>androidNativeX64</li><li>androidNativeX86</li></list></li></list></td>
</tr>
<tr>
<td>krpc-serialization-protobuf</td>
<td>jvm</td>
<td><list><li>browser</li><li>node</li></list></td>
<td><list><li>wasmJs<list><li>browser</li><li>node</li></list></li><li>wasmWasi<list><li>node</li></list></li></list></td>
<td><list><li>apple<list><li>ios<list><li>iosArm64</li><li>iosSimulatorArm64</li><li>iosX64</li></list></li><li>macos<list><li>macosArm64</li></list></li><li>watchos<list><li>watchosArm64</li><li>watchosDeviceArm64</li><li>watchosSimulatorArm64</li></list></li><li>tvos<list><li>tvosArm64</li><li>tvosSimulatorArm64</li></list></li></list></li><li>linux<list><li>linuxArm64</li><li>linuxX64</li></list></li><li>windows<list><li>mingwX64</li></list></li><li>androidNative<list><li>androidNativeArm32</li><li>androidNativeArm64</li><li>androidNativeX64</li><li>androidNativeX86</li></list></li></list></td>
</tr>
    <!--    PLATFORMS_TABLE_END    -->
</table>

We are working on making the library more portable so that it can be used on more platforms.
