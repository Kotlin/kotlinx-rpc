/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc

import org.jetbrains.kotlin.compiler.plugin.devkit.DevKitSupportPlugin

/**
 * Applies the kotlinx.rpc compiler plugin to every Kotlin compilation of the project.
 */
internal class RpcCompilerSupportPlugin : DevKitSupportPlugin(PluginInfo.PLUGIN_INFO)
