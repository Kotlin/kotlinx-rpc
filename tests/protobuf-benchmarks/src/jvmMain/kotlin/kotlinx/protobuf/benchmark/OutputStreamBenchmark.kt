/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.protobuf.benchmark

import kotlinx.benchmark.Benchmark
import kotlinx.benchmark.Param
import kotlinx.benchmark.Scope
import kotlinx.benchmark.Setup
import kotlinx.benchmark.State
import kotlinx.rpc.grpc.marshaller.internal.OutputStreamMessageWriter
import java.io.ByteArrayOutputStream

@State(Scope.Thread)
open class OutputStreamBenchmark {
    @Param(SCALARS, UNKNOWN_FIELDS, STRINGS, BLOB, PACKED, TREE, LARGE)
    var case: String = ""

    private lateinit var benchmarkCase: BenchmarkCase<*>
    private lateinit var output: ReusableByteArrayOutputStream

    @Setup
    fun setup() {
        benchmarkCase = benchmarkCase(case)
        output = ReusableByteArrayOutputStream(benchmarkCase.bytes.size)
    }

    @Benchmark
    fun encodeToOutputStream(): ByteArray {
        output.reset()
        val message = benchmarkCase.prepare()
        message.writeTo(OutputStreamMessageWriter(output, message.size))
        return output.bytes
    }
}

private class ReusableByteArrayOutputStream(size: Int) : ByteArrayOutputStream(size) {
    val bytes: ByteArray get() = buf
}
