/*
 * Copyright 2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.protobuf.benchmark

import kotlinx.benchmark.Benchmark
import kotlinx.benchmark.Param
import kotlinx.benchmark.Scope
import kotlinx.benchmark.Setup
import kotlinx.benchmark.State
import kotlinx.io.Buffer
import kotlinx.io.Source
import kotlinx.rpc.grpc.marshaller.internal.AbstractGrpcMessageReader

@State(Scope.Benchmark)
open class ChunkedReaderBenchmark {
    @Param(SCALARS, UNKNOWN_FIELDS, STRINGS, BLOB, PACKED, TREE, LARGE)
    var case: String = ""

    private lateinit var benchmarkCase: BenchmarkCase<*>

    @Setup
    fun setup() {
        benchmarkCase = benchmarkCase(case)
    }

    @Benchmark
    fun decodeFromChunks(): Any? = benchmarkCase.decode(ChunkedMessageReader(benchmarkCase.bytes))
}

private class ChunkedMessageReader(private val bytes: ByteArray) : AbstractGrpcMessageReader(bytes.size) {
    private var position = 0

    override fun readByte(): Byte = recordRead(1) { bytes[position++] }

    override fun readTo(bytes: ByteArray, startIndex: Int, endIndex: Int) {
        val count = endIndex - startIndex
        recordRead(count) {
            val endPosition = position + count
            this.bytes.copyInto(bytes, startIndex, position, endPosition)
            position = endPosition
        }
    }

    override fun asSource(): Source = recordRead(remaining) {
        Buffer().apply {
            write(bytes, position, bytes.size)
            position = bytes.size
        }
    }
}
