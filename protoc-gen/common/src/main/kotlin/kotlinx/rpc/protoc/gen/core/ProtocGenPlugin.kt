/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.protoc.gen.core

import ch.qos.logback.classic.Level
import ch.qos.logback.classic.LoggerContext
import ch.qos.logback.classic.encoder.PatternLayoutEncoder
import ch.qos.logback.classic.spi.ILoggingEvent
import ch.qos.logback.core.FileAppender
import com.google.protobuf.DescriptorProtos
import com.google.protobuf.compiler.PluginProtos.CodeGeneratorRequest
import com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse
import com.google.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Feature
import kotlinx.rpc.protoc.gen.core.model.FqName
import kotlinx.rpc.protoc.gen.core.model.Model
import kotlinx.rpc.protoc.gen.core.model.fullNestedNameAsList
import kotlinx.rpc.protoc.gen.core.model.packageName
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.slf4j.helpers.NOPLogger
import java.io.File

@Volatile
lateinit var globalLogger: Logger

class GeneratedMetadata {
    val protoNamesList = mutableListOf<FqName>()
}

class Config(
    val explicitApiModeEnabled: Boolean,
    val generateComments: Boolean,
    val generateFileLevelComments: Boolean,
    val generateOptionalFieldOrNullGetters: Boolean,
    val generateOneOfWhenFunctions: Boolean,
    val indentSize: Int,
    val platform: Platform,
    val protoNamesOutput: String?,
    val camelCaseNames: Boolean,
    val ignoreFiles: List<String>,
    val generateExhaustiveEnums: Boolean = true,
    val generateExhaustiveOneofs: Boolean = true,
)

abstract class ProtocGenPlugin {
    companion object {
        private const val DEBUG_OUTPUT_OPTION = "debugOutput"
        private const val PROTO_NAMES_OUTPUT_OPTION = "protoNamesOutput"
        private const val EXPLICIT_API_MODE_ENABLED_OPTION = "explicitApiModeEnabled"
        private const val GENERATE_COMMENTS_OPTION = "generateComments"
        private const val GENERATE_FILE_LEVEL_COMMENTS_OPTION = "generateFileLevelComments"
        private const val GENERATE_OPTIONAL_FIELD_OR_NULL_GETTERS = "generateOptionalFieldOrNullGetters"
        private const val GENERATE_ONE_OF_WHEN_FUNCTIONS = "generateOneOfWhenFunctions"
        private const val GENERATE_EXHAUSTIVE_ENUMS = "generateExhaustiveEnums"
        private const val GENERATE_EXHAUSTIVE_ONEOFS = "generateExhaustiveOneofs"
        private const val INDENT_SIZE_OPTION = "indentSize"
        private const val PLATFORM_OPTION = "platform"
        private const val CAMEL_CASE_NAMES = "camelCaseNames"
        private const val IGNORE_FILES = "ignoreFiles"
    }

    private var debugOutput: String? = null
    private val logger: Logger by lazy {
        val debugOutput = debugOutput ?: return@lazy NOPLogger.NOP_LOGGER

        val factory = LoggerFactory.getILoggerFactory()
        (factory.getLogger(Logger.ROOT_LOGGER_NAME) as ch.qos.logback.classic.Logger).apply {
            detachAndStopAllAppenders()

            val appender = FileAppender<ILoggingEvent>().apply {
                isAppend = true
                file = debugOutput
                encoder = PatternLayoutEncoder().apply {
                    pattern = "%d{YYYY-MM-dd HH:mm:ss.SSS} [%thread] %-5level %logger{36} - %msg%n"
                    context = factory as LoggerContext
                    start()
                }
                context = factory as LoggerContext
                start()
            }

            addAppender(appender)

            level = Level.ALL
            isAdditive = true
        }
    }

    fun run(input: CodeGeneratorRequest): CodeGeneratorResponse {
        val parameters = input.parameter.split(",").mapNotNull { parameter ->
            val parts = parameter.split("=", limit = 2)
            if (parts.size == 2) parts[0] to parts[1] else null
        }.toMap()

        debugOutput = parameters[DEBUG_OUTPUT_OPTION]
        val explicitApiModeEnabled = parameters[EXPLICIT_API_MODE_ENABLED_OPTION]?.toBooleanStrictOrNull() ?: false

        val generateComments = parameters[GENERATE_COMMENTS_OPTION]?.toBooleanStrictOrNull() ?: true
        val generateFileLevelComments = parameters[GENERATE_FILE_LEVEL_COMMENTS_OPTION]?.toBooleanStrictOrNull() ?: true
        val generateOptionalFieldOrNullGetters = parameters[GENERATE_OPTIONAL_FIELD_OR_NULL_GETTERS]?.toBooleanStrictOrNull() ?: false
        val generateOneOfWhenFunctions = parameters[GENERATE_ONE_OF_WHEN_FUNCTIONS]?.toBooleanStrictOrNull() ?: true
        val generateExhaustiveEnums = parameters[GENERATE_EXHAUSTIVE_ENUMS]?.toBooleanStrictOrNull() ?: true
        val generateExhaustiveOneofs = parameters[GENERATE_EXHAUSTIVE_ONEOFS]?.toBooleanStrictOrNull() ?: true

        val indentSize = parameters[INDENT_SIZE_OPTION]?.toIntOrNull() ?: 4

        val platform = parameters[PLATFORM_OPTION]?.takeIf { it.isNotBlank() } ?: "jvm"

        val protoNamesOutput = parameters[PROTO_NAMES_OUTPUT_OPTION]

        val camelCaseNames = parameters[CAMEL_CASE_NAMES]?.toBooleanStrictOrNull() ?: true

        val ignoreFiles = parameters[IGNORE_FILES]?.split("\u0000") ?: emptyList()

        val config = Config(
            explicitApiModeEnabled = explicitApiModeEnabled,
            generateComments = generateComments,
            generateFileLevelComments = generateFileLevelComments,
            generateOptionalFieldOrNullGetters = generateOptionalFieldOrNullGetters,
            generateOneOfWhenFunctions = generateOneOfWhenFunctions,
            generateExhaustiveEnums = generateExhaustiveEnums,
            generateExhaustiveOneofs = generateExhaustiveOneofs,
            indentSize = indentSize,
            platform = Platform.fromString(platform),
            protoNamesOutput = protoNamesOutput,
            camelCaseNames = camelCaseNames,
            ignoreFiles = ignoreFiles,
        )

        val generatedMetadata = GeneratedMetadata()
        val conflictCollector = NameConflictCollector()

        globalLogger = logger
        val files = input.runGeneration(config, generatedMetadata, conflictCollector)

        return CodeGeneratorResponse.newBuilder()
            .apply {
                if (conflictCollector.hasErrors()) {
                    error = conflictCollector.formatErrors()
                } else {
                    files.forEach(::addFile)
                }

                val features =
                    Feature.FEATURE_PROTO3_OPTIONAL_VALUE or
                            Feature.FEATURE_SUPPORTS_EDITIONS_VALUE

                minimumEdition = DescriptorProtos.Edition.EDITION_PROTO2_VALUE
                maximumEdition = DescriptorProtos.Edition.EDITION_MAX_VALUE

                supportedFeatures = features.toLong()
            }
            .build()
    }

    private fun CodeGeneratorRequest.runGeneration(
        config: Config,
        generatedMetadata: GeneratedMetadata,
        conflictCollector: NameConflictCollector,
    ): List<CodeGeneratorResponse.File?> {
        return try {
            val files = generateKotlinByModel(
                config = config,
                generatedMetadata = generatedMetadata,
                model = this.toModel(config),
                conflictCollector = conflictCollector,
            ).map { file ->
                CodeGeneratorResponse.File.newBuilder()
                    .apply {
                        val dir = file.packagePath
                            ?.takeIf { it.isNotEmpty() }
                            ?.replace('.', File.separatorChar)
                            ?.plus(File.separatorChar)
                            ?: ""

                        // some filename already contains package (true for Google's default .proto files)
                        val filename = file.filename?.removePrefix(dir) ?: error("File name can not be null")
                        name = "$dir$filename"
                        content = file.build()
                    }
                    .build()
            }

            if (config.protoNamesOutput != null) {
                val protoNames = generatedMetadata.protoNamesList.joinToString(System.lineSeparator()) {
                    "${it.packageName()} ${it.fullNestedNameAsList().joinToString(".")}"
                }

                try {
                    File(config.protoNamesOutput).writeText("""
# GENERATED METADATA FILE, DO NOT EDIT
                        
$protoNames
                    """.trimIndent())
                } catch (e: Exception) {
                    logger.error("Failed to write proto names to file", e)
                }
            }

            try {
                this.fileToGenerateList.forEach { protoFile ->
                    val file = File("protocInputFiles/$protoFile.txt")
                    file.parentFile?.mkdirs()
                    file.writeText(protoFile)
                }
            } catch (e: Exception) {
                logger.error("Failed to write protoc input files", e)
            }

            files
        } finally {
            (logger as? ch.qos.logback.classic.Logger)?.detachAndStopAllAppenders()
        }
    }

    protected abstract fun generateKotlinByModel(
        config: Config,
        model: Model,
        generatedMetadata: GeneratedMetadata,
        conflictCollector: NameConflictCollector,
    ): List<FileGenerator>
}
