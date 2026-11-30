/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc

import kotlinx.rpc.base.GrpcBaseTest
import org.junit.jupiter.api.TestFactory
import org.junit.jupiter.api.TestInstance
import kotlin.io.path.ExperimentalPathApi
import kotlin.io.path.deleteRecursively
import kotlin.test.assertFalse
import kotlin.test.assertTrue

@OptIn(ExperimentalPathApi::class)
@TestInstance(TestInstance.Lifecycle.PER_METHOD)
class ProtocConfigurationCacheTest : GrpcBaseTest() {
    override val type: Type = Type.Jvm

    @TestFactory
    fun `Configuration cache reuse after protoBuild cleanup`() = runGrpcTest {
        val bufYaml = generateBufYaml(mainSourceSet)
        val bufGenYaml = generateBufGenYaml(mainSourceSet)

        runGradle(bufYaml, bufGenYaml, "--configuration-cache")

        // The generated workspace under build/protoBuild can disappear between builds
        // (clean, buf clean, manual deletion). Configuration must not depend on it.
        protoBuildDirSourceSets.deleteRecursively()

        val result = runGradle(bufYaml, bufGenYaml, "--configuration-cache")

        assertFalse(
            "cannot be reused" in result.output,
            "Configuration cache must not track build/protoBuild, but it was invalidated:\n${result.output}",
        )

        assertTrue(
            "Reusing configuration cache" in result.output || "Configuration cache entry reused" in result.output,
            "Configuration cache entry was not reused:\n${result.output}",
        )
    }
}
