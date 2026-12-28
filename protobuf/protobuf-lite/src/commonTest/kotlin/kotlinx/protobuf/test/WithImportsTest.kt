/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.protobuf.test

import UseImported
import UseImportedEnums
import com.google.protobuf.kotlinx.Field
import com.google.protobuf.kotlinx.Syntax
import extensionSyntax
import kotlin.test.Test
import to.be.imported.IWantToBeImported
import kotlin.test.assertEquals

class WithImportsTest {
    @Test
    fun importedFromAnotherModule() {
        val mesasge = UseImported {
            import = IWantToBeImported {
                hello = "hello"
            }
        }

        assertEquals("hello", mesasge.import.hello)
    }

    @Test
    fun enumDefaultsFromModuleWithOtherGeneratorOptions() {
        val message = UseImportedEnums {}

        assertEquals(Syntax.PROTO2, message.syntax)
        assertEquals(Field.Cardinality.REPEATED, message.cardinality)
        assertEquals(Syntax.PROTO3, message.extensionSyntax)
    }
}
