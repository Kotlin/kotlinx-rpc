/*
 * Copyright 2026 JetBrains s.r.o. and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.protoc.gen.test

import org.junit.jupiter.api.io.TempDir
import java.nio.file.Path
import kotlin.io.path.writeText
import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertNotEquals

class EnumSchemaConformanceTest {
    @Test
    fun proto3CannotUseAProto2Enum(@TempDir directory: Path) {
        assertClosedEnumRejected(directory, """syntax = "proto2";""")
    }

    @Test
    fun proto3CannotUseAClosedEditionsEnum(@TempDir directory: Path) {
        assertClosedEnumRejected(directory, """edition = "2023"; option features.enum_type = CLOSED;""")
    }

    private fun assertClosedEnumRejected(directory: Path, providerHeader: String) {
        directory.resolve("provider.proto").writeText(
            """
            $providerHeader
            enum SampleEnum { SAMPLE_ENUM_UNSPECIFIED = 0; }
            """.trimIndent()
        )
        directory.resolve("consumer.proto").writeText(
            """
            syntax = "proto3";
            import "provider.proto";
            message Sample { SampleEnum value = 1; }
            """.trimIndent()
        )

        val process = ProcessBuilder(
            System.getenv("CONFORMANCE_PROTOC"),
            "--proto_path=$directory",
            "--descriptor_set_out=${directory.resolve("sample.pb")}",
            "consumer.proto",
        ).redirectErrorStream(true).start()
        val output = process.inputStream.bufferedReader().use { it.readText() }

        assertNotEquals(0, process.waitFor(), output)
        assertContains(output, "is not an open enum")
    }
}
