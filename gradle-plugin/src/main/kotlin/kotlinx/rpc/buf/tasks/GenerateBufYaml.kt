/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.buf.tasks

import kotlinx.rpc.buf.BUF_YAML
import kotlinx.rpc.protoc.DefaultProtoTask
import kotlinx.rpc.protoc.PROTO_FILES_DIR
import kotlinx.rpc.protoc.PROTO_FILES_IMPORT_DIR
import kotlinx.rpc.protoc.ProtoTask
import org.gradle.api.Project
import org.gradle.api.file.ConfigurableFileCollection
import org.gradle.api.file.FileCollection
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.provider.ListProperty
import org.gradle.api.provider.Property
import org.gradle.api.provider.Provider
import org.gradle.api.tasks.CacheableTask
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.Internal
import org.gradle.api.tasks.OutputFile
import org.gradle.api.tasks.TaskAction
import org.gradle.api.tasks.TaskProvider
import org.gradle.kotlin.dsl.register
import java.io.File
import javax.inject.Inject

/**
 * Generates/updates a Buf `buf.yaml` file.
 */
// Maintainer notes:
// - Cache keys are kept unique per source set via the `sourceSetName` @Input. Without it,
//   source sets with coincidentally identical dir names and file sets would share a
//   cache entry and produce cross-source-set FROM_CACHE hits that are hard to reason about.
// - Any filesystem state read inside the @TaskAction MUST be declared as a task input.
//   Undeclared filesystem reads break cache correctness silently — Gradle will cache-hit
//   on stale output when the undeclared input changes.
@CacheableTask
public abstract class GenerateBufYaml @Inject internal constructor(
    properties: ProtoTask.Properties,
) : DefaultProtoTask(properties) {
    // Source set identity. Included as an @Input so each source set has a distinct cache key
    // even when its other inputs happen to coincide with another source set's.
    @get:Input
    internal abstract val sourceSetName: Property<String>

    @get:Input
    internal abstract val protoSourceDir: Property<String>

    @get:Input
    internal abstract val importSourceDir: Property<String>

    @get:Input
    internal abstract val withImport: Property<Boolean>

    // The copies of the proto sources under build/protoBuild. The file collections are resolved
    // during task execution, after the process-proto tasks have run, so that neither this task
    // nor the configuration cache reads the state of build/protoBuild during configuration.
    // Do not replace with a direct `File.exists()` call in the @TaskAction.
    @get:Internal
    internal abstract val protoSourceFiles: ConfigurableFileCollection

    @get:Internal
    internal abstract val importSourceFiles: ConfigurableFileCollection

    // The generated YAML depends only on whether each tree is empty, not on the file contents,
    // so the trees are declared @Internal above and their presence is exposed as boolean inputs,
    // evaluated after the process-proto tasks have run. Fingerprinting the contents would
    // needlessly re-run this task (breaking the UP_TO_DATE guarantees the cache tests assert)
    // whenever an existing proto file is edited in place.
    @get:Input
    internal val hasProtoSources: Boolean
        get() = !protoSourceFiles.isEmpty

    @get:Input
    internal val hasImportSources: Boolean
        get() = !importSourceFiles.isEmpty

    @get:Input
    internal abstract val deps: ListProperty<String>

    /**
     * The `buf.yaml` file to generate/update.
     */
    @get:OutputFile
    public abstract val bufFile: RegularFileProperty

    @TaskAction
    internal fun generate() {
        val file = bufFile.get().asFile
        file.parentFile.mkdirs()

        file.bufferedWriter().use { writer ->
            writer.appendLine("version: v2")
            writer.appendLine("lint:")
            writer.appendLine("  use:")
            writer.appendLine("    - STANDARD")
            writer.appendLine("breaking:")
            writer.appendLine("  use:")
            writer.appendLine("    - FILE")

            writer.appendLine("modules:")

            if (!protoSourceFiles.isEmpty) {
                writer.appendLine("  - path: ${protoSourceDir.get()}")
            }

            if (withImport.get() && !importSourceFiles.isEmpty) {
                writer.appendLine("  - path: ${importSourceDir.get()}")
            }

            val depsList = deps.get()
            if (depsList.isNotEmpty()) {
                writer.appendLine("deps:")
                depsList.forEach { writer.appendLine("  - $it") }
            }

            writer.flush()
        }
    }

    internal companion object {
        const val NAME_PREFIX: String = "generateBufYaml"
    }
}

internal fun Project.registerGenerateBufYamlTask(
    name: String,
    buildSourceSetsDir: File,
    protoSourceFiles: FileCollection,
    importSourceFiles: FileCollection,
    withImport: Provider<Boolean>,
    depModules: Provider<List<String>>,
    properties: ProtoTask.Properties,
    configure: GenerateBufYaml.() -> Unit = {},
): TaskProvider<GenerateBufYaml> {
    val task = tasks.register("${GenerateBufYaml.NAME_PREFIX}$name", GenerateBufYaml::class, properties)

    task.configure {
        sourceSetName.convention(name)
        protoSourceDir.convention(PROTO_FILES_DIR)
        importSourceDir.convention(PROTO_FILES_IMPORT_DIR)
        this.withImport.convention(withImport)

        this.protoSourceFiles.from(protoSourceFiles)
        this.importSourceFiles.from(importSourceFiles)

        deps.convention(depModules)

        bufFile.convention(project.layout.file(project.provider { buildSourceSetsDir.resolve(BUF_YAML) }))

        configure()
    }

    return task
}
