/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.buf

import kotlinx.library.watchdog.ExemptionReason
import kotlinx.library.watchdog.IntentionallyExhaustive
import kotlinx.library.watchdog.IntentionallyMutableCollection
import kotlinx.library.watchdog.IntentionallyWithoutEqualsHashCodeOrToString
import kotlinx.rpc.buf.tasks.BufExecTask
import kotlinx.rpc.protoc.ProtoTasks
import kotlinx.rpc.protoc.ProtocPlugin
import kotlinx.rpc.protoc.protoTasks
import org.gradle.api.Action
import org.gradle.api.Project
import org.gradle.api.model.ObjectFactory
import org.gradle.api.provider.ListProperty
import org.gradle.api.provider.Property
import org.gradle.kotlin.dsl.listProperty
import org.gradle.kotlin.dsl.property
import java.io.File
import javax.inject.Inject
import kotlin.reflect.KClass
import kotlin.time.Duration

/**
 * Options for the Buf tasks.
 *
 * @see <a href="https://buf.build/docs/reference/cli/buf/">buf commands</a>
 */
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.API_DESIGN)
public open class BufExtension @Inject internal constructor(objects: ObjectFactory) {
    /**
     * `--config` argument value.
     *
     * @see <a href="https://buf.build/docs/reference/cli/buf/">buf commands</a>
     */
    public val configFile: Property<File> = objects.property<File>()

    /**
     * `--log-format` option.
     *
     * @see <a href="https://buf.build/docs/reference/cli/buf/#log-format">buf --log-format</a>
     */
    public val logFormat: Property<LogFormat> = objects.property<LogFormat>().convention(LogFormat.Default)

    /**
     * Possible values for `--log-format` [logFormat] option.
     */
    @IntentionallyExhaustive(reason = ExemptionReason.TODO, description = "review before 1.0")
    public enum class LogFormat {
        Text,
        Color,
        Json,

        /**
         * Buf's default value.
         */
        Default,
        ;
    }

    /**
     * `--timeout` option.
     *
     * Value to Buf is passed in seconds using [Duration.inWholeSeconds].
     *
     * @see <a href="https://buf.build/docs/reference/cli/buf/#timeout">buf --timeout</a>
     */
    public val timeout: Property<Duration> = objects.property<Duration>().convention(Duration.ZERO)

    /**
     * `buf generate` options.
     *
     * @see <a href="https://buf.build/docs/reference/cli/buf/generate/">"buf generate" command</a>
     * @see [BUF_GEN_YAML]
     * @see [BufGenerateExtension]
     */
    public val generate: BufGenerateExtension = objects.newInstance(BufGenerateExtension::class.java)

    /**
     * Configures the `buf generate` options.
     *
     * @see <a href="https://buf.build/docs/reference/cli/buf/generate/">"buf generate" command</a>
     * @see [BUF_GEN_YAML]
     * @see [BufGenerateExtension]
     */
    public fun generate(configure: Action<BufGenerateExtension>) {
        configure.execute(generate)
    }

    /**
     * Use this extension to register custom Buf tasks
     * that will operate on the generated workspace.
     */
    public val tasks: BufTasksExtension = objects.newInstance(BufTasksExtension::class.java)

    /**
     * Use this extension to register custom Buf tasks
     * that will operate on the generated workspace.
     */
    public fun tasks(configure: Action<BufTasksExtension>) {
        configure.execute(tasks)
    }

    /**
     * Configures BSR module dependencies for this workspace.
     *
     * @see [BufDepsExtension]
     */
    public val deps: BufDepsExtension = objects.newInstance(BufDepsExtension::class.java)

    /**
     * Configures BSR module dependencies for this workspace.
     *
     * @see [BufDepsExtension]
     */
    public fun deps(configure: Action<BufDepsExtension>) {
        configure.execute(deps)
    }
}

/**
 * Allows registering custom Buf tasks that can operate on the generated workspace.
 */
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.TODO, description = "review before 1.0")
public open class BufTasksExtension @Inject internal constructor(internal val project: Project) {
    /**
     * Registers a custom Buf task that operates on the generated workspace.
     *
     * Name conventions:
     * `lint` input for [name] will result in tasks
     * named 'bufLintMain' and 'bufLintTest' for Kotlin/JVM projects
     * and 'bufLintCommonMain', 'bufLintCommonTest', 'bufLintNativeMain', etc. for Kotlin/Multiplatform projects.
     */
    @IntentionallyMutableCollection(reason = ExemptionReason.API_DESIGN)
    public fun <T : BufExecTask> registerWorkspaceTask(
        name: String,
        kClass: KClass<T>,
        configure: Action<T> = Action {},
    ): ProtoTasks<T> {
        @Suppress("UNCHECKED_CAST")
        customTasks.add(Definition(name, kClass, configure))

        return project.protoTasks.matchingType(kClass)
    }

    /**
     * Registers a custom Buf task that operates on the generated workspace.
     *
     * Name conventions:
     * `lint` input for [name] will result in tasks
     * named 'bufLintMain' and 'bufLintTest' for Kotlin/JVM projects
     * and 'bufLintCommonMain', 'bufLintCommonTest', 'bufLintNativeMain', etc. for Kotlin/Multiplatform projects.
     */
    @IntentionallyMutableCollection(reason = ExemptionReason.API_DESIGN)
    public inline fun <reified T : BufExecTask> registerWorkspaceTask(
        name: String,
        configure: Action<T> = Action {},
    ): ProtoTasks<T> {
        return registerWorkspaceTask(name, T::class, configure)
    }

    internal val customTasks = project.objects.domainObjectContainer(Definition::class.java)

    internal class Definition<T : BufExecTask>(
        val name: String,
        val kClass: KClass<T>,
        val configure: Action<T>,
    )
}

/**
 * Options for the `buf generate` command.
 *
 * @see <a href="https://buf.build/docs/reference/cli/buf/generate/">"buf generate" command</a>
 * @see [BUF_GEN_YAML]
 */
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.TODO, description = "review before 1.0")
public open class BufGenerateExtension @Inject internal constructor(internal val project: Project) {
    /**
     * `--include-imports` option.
     *
     * @see <a href="https://buf.build/docs/reference/cli/buf/generate/#include-imports">
     *     buf generate --include-imports
     * </a>
     * @see [ProtocPlugin.includeImports]
     */
    public val includeImports: Property<Boolean> = project.objects.property<Boolean>().convention(false)

    /**
     * `--include-wkt` option.
     *
     * @see <a href="https://buf.build/docs/reference/cli/buf/generate/#include-wkt">buf generate --include-wkt</a>
     * @see [ProtocPlugin.includeWkt]
     */
    public val includeWkt: Property<Boolean> = project.objects.property<Boolean>().convention(false)

    /**
     * `--error-format` option.
     *
     * @see <a href="https://buf.build/docs/reference/cli/buf/generate/#error-format">buf generate --error-format</a>
     */
    public val errorFormat: Property<ErrorFormat> = project.objects.property<ErrorFormat>()
        .convention(ErrorFormat.Default)

    /**
     * Possible values for `--error-format` option.
     *
     * @see <a href="https://buf.build/docs/reference/cli/buf/generate/#error-format">buf generate --error-format</a>
     */
    @IntentionallyExhaustive(reason = ExemptionReason.TODO, description = "review before 1.0")
    public enum class ErrorFormat(internal val cliValue: String) {
        Text("text"),
        Json("json"),
        Msvs("msvs"),
        Junit("junit"),
        GithubActions("github-actions"),

        /**
         * Buf's default value.
         */
        Default(""),
        ;
    }

    /**
     * Option to configure the indent sized for the generated code.
     *
     * Default value: `4`.
     */
    public val indentSize: Property<Int> = project.objects.property<Int>().convention(4)

    /**
     * Whether to generate Kotlin names in camel case.
     *
     * Default value: `true`.
     */
    public val camelCaseNames: Property<Boolean> =
        project.objects.property<Boolean>().convention(true)

    /**
     * Extension for configuring comments in the generated code.
     *
     * @see [BufCommentsExtension].
     */
    public val comments: BufCommentsExtension = project.objects.newInstance(BufCommentsExtension::class.java)

    /**
     * Extension for configuring comments in the generated code.
     *
     * @see [BufCommentsExtension].
     */
    public fun comments(configure: Action<BufCommentsExtension>) {
        configure.execute(comments)
    }

    /**
     * Option to additionally generate nullable getters for optional message fields.
     *
     * Example:
     * ```proto
     * message Foo {
     *     optional string bar = 1;
     * }
     * ```
     * ```kotlin
     * val foo: Foo = ...
     * val bar: String? = foo.barOrNull
     * ```
     *
     * Default value: `false`.
     */
    public val optionalFieldOrNullGetters: Property<Boolean> = project.objects.property<Boolean>()
        .convention(false)

    /**
     * Generates a typed `when<OneOfName>` function for each `oneof` if [BufCompatExtension.exhaustiveOneofs] is `true`.
     *
     * Example:
     * ```proto
     * message Event {
     *     oneof payload {
     *         string text = 1;
     *         int32 code = 2;
     *     }
     * }
     * ```
     * ```kotlin
     * val event: Event = ...
     * val length = event.whenPayload(
     *     text = { it.length },
     *     code = { it },
     *     notSet = { 0 },
     * )
     * ```
     *
     * Default value: `true`.
     */
    public val oneOfWhenFunctions: Property<Boolean> = project.objects.property<Boolean>()
        .convention(true)

    /**
     * Kotlin source and binary compatibility options for generated Protobuf code.
     *
     * @see [BufCompatExtension]
     */
    public val compat: BufCompatExtension = project.objects.newInstance(BufCompatExtension::class.java)

    /**
     * Configures Kotlin source and binary compatibility options for generated Protobuf code.
     *
     * @see [BufCompatExtension]
     */
    public fun compat(configure: Action<BufCompatExtension>) {
        configure.execute(compat)
    }
}

/**
 * Extension for configuring comments in the generated code.
 */
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.TODO, description = "review before 1.0")
public open class BufCommentsExtension @Inject internal constructor(internal val project: Project) {
    /**
     * Whether to copy comments from the original source files.
     */
    public val copyComments: Property<Boolean> = project.objects.property<Boolean>().convention(true)

    /**
     * Whether to include file-level comments. This includes:
     * - Comments on the `package` declaration.
     * - Comments on the `syntax` declaration.
     * - Comments on the `editions` declaration.
     */
    public val includeFileLevelComments: Property<Boolean> = project.objects.property<Boolean>().convention(true)
}

/**
 * Kotlin source and binary compatibility options for generated Protobuf code.
 *
 * For generated Protobuf sources published as Kotlin artifacts, set these options to `false`.
 * New Protobuf entries then avoid source and binary breaking changes for consumers.
 */
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.TODO, description = "review before 1.0")
public open class BufCompatExtension @Inject internal constructor(internal val project: Project) {
    /**
     * Whether `when` expressions over generated Protobuf enums can be exhaustive without an `else` branch.
     *
     * For generated Protobuf sources published as Kotlin artifacts, set this option to `false`.
     * Consumers then need an `else` branch when they match all declared entries, so new enum values
     * don't break source or binary compatibility.
     *
     * Default is `true`.
     */
    public val exhaustiveEnums: Property<Boolean> = project.objects.property<Boolean>().convention(true)

    /**
     * Whether `when` expressions over generated `oneof` cases can be exhaustive without an `else` branch.
     *
     * For generated Protobuf sources published as Kotlin artifacts, set this option to `false`.
     * Consumers then need an `else` branch when they match all declared cases, so new `oneof` cases
     * don't break source or binary compatibility. The generator then omits `when<OneOfName>` functions.
     *
     * Default is `true`.
     */
    public val exhaustiveOneofs: Property<Boolean> = project.objects.property<Boolean>().convention(true)
}

/**
 * Extension for configuring BSR module dependencies.
 *
 * @see <a href="https://buf.build/docs/configuration/v2/buf-yaml/#deps">buf.yaml deps reference</a>
 */
@IntentionallyWithoutEqualsHashCodeOrToString(reason = ExemptionReason.TODO, description = "review before 1.0")
public open class BufDepsExtension @Inject internal constructor(
    internal val project: Project
) {
    /**
     * BSR modules defined by their name and optionally followed by a colon and either a commit id or tag.
     */
    public val modules: ListProperty<String> = project.objects.listProperty<String>()

    /**
     * BSR modules defined by their name and optionally followed by a colon and either a commit id or tag.
     */
    public fun module(module: String) {
        modules.add(module)
    }

    /**
     * Path to the buf.lock file. Used as input if it exists, or generated here if it doesn't.
     * Default: buf/<sourceSet>/buf.lock.
     */
    public val lockFile: Property<String> = project.objects.property<String>()
}
