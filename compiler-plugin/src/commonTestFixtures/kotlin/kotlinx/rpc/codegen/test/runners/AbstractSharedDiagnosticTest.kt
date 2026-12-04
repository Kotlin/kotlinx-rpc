/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.codegen.test.runners

import org.jetbrains.kotlin.compiler.plugin.devkit.TestDumpClassifier
import org.jetbrains.kotlin.compiler.plugin.devkit.TestDumpDirectives
import org.jetbrains.kotlin.compiler.plugin.devkit.TestDumpRoot
import org.jetbrains.kotlin.compiler.plugin.devkit.runners.BackportedFirPhasedDiagnosticTest
import org.jetbrains.kotlin.test.Constructor
import org.jetbrains.kotlin.test.FirParser
import org.jetbrains.kotlin.test.builders.TestConfigurationBuilder
import org.jetbrains.kotlin.test.directives.DiagnosticsDirectives
import org.jetbrains.kotlin.test.services.SourceFilePreprocessor

enum class ProtocolDumpClassifier : TestDumpClassifier<ProtocolDumpClassifier.Root> {
    Krpc,
    Grpc,
    ;

    override val compatibleWith: TestDumpClassifier<Root>? get() = null

    override val root: Root get() = Root

    companion object Root : TestDumpRoot<Root>("protocol") {
        override fun calculateClassifiers(): List<TestDumpClassifier<Root>> = ProtocolDumpClassifier.entries
    }
}

abstract class AbstractSharedDiagnosticTest(
    protocolImportPreprocessor: Constructor<SourceFilePreprocessor>,
    protocol: ProtocolDumpClassifier,
    vararg protocolConfig: TestConfigurationBuilder.() -> Unit,
) : BackportedFirPhasedDiagnosticTest(
    {
        commonFirWithPluginFrontendConfiguration()
        useSourcePreprocessor(protocolImportPreprocessor)

        defaultDirectives {
            TestDumpDirectives.DUMP_CLASSIFIER with protocol
        }
    },
    *protocolConfig,
    parser = FirParser.LightTree,
)

open class AbstractKrpcSharedDiagnosticTest : AbstractSharedDiagnosticTest(
    protocolImportPreprocessor = ::KrpcProtocolImportPreprocessor,
    protocol = ProtocolDumpClassifier.Krpc,
)

open class AbstractGrpcSharedDiagnosticTest : AbstractSharedDiagnosticTest(
    ::GrpcProtocolImportPreprocessor,
    ProtocolDumpClassifier.Grpc,
    {
        defaultDirectives {
            DiagnosticsDirectives.DIAGNOSTICS with listOf(
                "-MULTIPLE_PARAMETERS_IN_GRPC_SERVICE",
                "-NULLABLE_PARAMETER_IN_GRPC_SERVICE",
                "-NULLABLE_RETURN_TYPE_IN_GRPC_SERVICE",
                "-NON_TOP_LEVEL_CLIENT_STREAMING_IN_RPC_SERVICE",
            )
        }
    },
)
