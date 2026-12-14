/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.codegen.test.runners

import kotlinx.rpc.codegen.test.services.ExtensionRegistrarConfigurator
import kotlinx.rpc.codegen.test.services.RpcDirectives
import org.jetbrains.kotlin.compiler.plugin.devkit.services.configureTestDataLibrary
import org.jetbrains.kotlin.test.builders.TestConfigurationBuilder
import org.jetbrains.kotlin.test.directives.FirDiagnosticsDirectives
import org.jetbrains.kotlin.test.directives.JvmEnvironmentConfigurationDirectives
import org.jetbrains.kotlinx.rpc.TestDataLibraries

fun TestConfigurationBuilder.commonFirWithPluginFrontendConfiguration() {
    defaultDirectives {
        +FirDiagnosticsDirectives.ENABLE_PLUGIN_PHASES
        +FirDiagnosticsDirectives.FIR_DUMP

        +JvmEnvironmentConfigurationDirectives.FULL_JDK
        +ignoreDexingDirective
    }

    useConfigurators(
        ::ExtensionRegistrarConfigurator,
    )
    configureTestDataLibrary(TestDataLibraries.protobufGrpcMarshaller) { module ->
        RpcDirectives.WITHOUT_PROTOBUF_GRPC_MARSHALLER !in module.directives
    }
}
