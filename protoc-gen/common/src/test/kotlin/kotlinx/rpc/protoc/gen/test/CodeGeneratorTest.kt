/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.protoc.gen.test

import kotlinx.rpc.protoc.gen.core.CodeGenerator
import kotlinx.rpc.protoc.gen.core.Comment
import kotlinx.rpc.protoc.gen.core.Config
import kotlinx.rpc.protoc.gen.core.FqNameTable
import kotlinx.rpc.protoc.gen.core.Platform
import kotlinx.rpc.protoc.gen.core.ProtoTypeResolver
import kotlinx.rpc.protoc.gen.core.merge
import kotlinx.rpc.protoc.gen.core.model.FqName
import kotlinx.rpc.protoc.gen.core.model.fq
import kotlinx.rpc.protoc.gen.core.model.fqDec
import kotlinx.rpc.protoc.gen.core.scoped
import kotlinx.rpc.protoc.gen.core.wrapIn
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class CodeGeneratorTest {
    @Test
    fun testString() = codeGeneratorTest {
        val (imports, generated) = generate {
            code("%T".scoped(FqName.Implicits.String))
        }

        assertEquals("String", generated)
        assertTrue { imports.isEmpty() }
    }

    @Test
    fun testStringShadow() = codeGeneratorTest { table ->
        table.register(fq("com.example", "String"))

        val (imports, generated) = generate {
            code("%T".scoped(FqName.Implicits.String))
        }

        assertEquals("kotlin.String", generated)
        assertTrue { imports.isEmpty() }
    }

    @Test
    fun testSimpleClass() = codeGeneratorTest { table ->
        val superName = fq("com.other", "Super")
        val myClassName = fq("com.example", "MyClass")

        table.register(superName)
        table.register(myClassName)
        table.register(FqName.Annotations.InternalProtobufApi)

        val (imports, generated) = generate {
            clazz(
                name = myClassName.simpleName,
                superTypes = listOf("%T".scoped(superName)),
                constructorArgs = listOf("val arg: %T".scoped(FqName.Implicits.String)),
                annotations = listOf(
                    "@%T(%T::class)".scoped(FqName.Implicits.OptIn, FqName.Annotations.InternalProtobufApi),
                ),
            ) {
                this.property(
                    name = "myProperty",
                    type = "%T".scoped(myClassName),
                )
            }
        }

        assertEquals(
            """
            @OptIn(InternalProtobufApi::class)
            class MyClass(val arg: String): Super {
                val myProperty: MyClass
            }
        """.trimIndent(), generated.trim()
        )

        assertEquals(
            expected = setOf(
                "kotlinx.protobuf.internal.InternalProtobufApi",
                "com.other.Super",
            ),
            actual = imports,
        )
    }

    @Test
    fun wrappingMerging() = codeGeneratorTest { table ->
        val scopedInt = FqName.Implicits.Int.scoped()
        val myClassName = fq("com.example", "Int")

        table.register(myClassName)

        val (imports, generated) = generate {
            clazz(name = "Int")

            function(
                name = "some",
                returnType = scopedInt,
            ) {
                code(myClassName.scoped().merge(scopedInt) { f, s -> "// not this $f, but this one $s" })
                code(scopedInt.wrapIn { "return $it.MAX_VALUE" })
            }
        }

        assertEquals(
            """
                class Int
    
                fun some(): kotlin.Int {
                    // not this Int, but this one kotlin.Int
                    return kotlin.Int.MAX_VALUE
                }
            """.trimIndent(), generated.trim()
        )

        assertEquals(emptySet(), imports)
    }

    @Test
    fun functionArgsFitOnOneLine() = codeGeneratorTest {
        val (imports, generated) = generate {
            function(
                name = "some",
                args = listOf(
                    "a: %T".scoped(FqName.Implicits.Int),
                    "b: %T = \"\"".scoped(FqName.Implicits.String),
                ),
                returnType = FqName.Implicits.Int.scoped(),
            ) {
                code("return a".scoped())
            }

            function(
                name = "abstract",
                modifiers = "abstract",
                args = listOf("a: %T".scoped(FqName.Implicits.Int)),
                returnType = FqName.Implicits.Unit.scoped(),
            )
        }

        assertEquals(
            """
                fun some(a: Int, b: String = ""): Int {
                    return a
                }

                abstract fun abstract(a: Int)
            """.trimIndent(),
            generated.trim(),
        )

        assertEquals(emptySet(), imports)
    }

    @Test
    fun functionArgsWrappedByLineLength() = codeGeneratorTest { table ->
        val receiver = fq("com.other", "SomeLongReceiverName")
        table.register(receiver)

        val (imports, generated) = generate {
            clazz(name = "Outer") {
                function(
                    name = "someLongFunctionName",
                    modifiers = "inline",
                    typeParameters = "R".scoped(),
                    contextReceiver = receiver.scoped(),
                    args = listOf(
                        "first: (%T) -> R".scoped(FqName.Implicits.Int),
                        "second: (%T) -> R".scoped(FqName.Implicits.String),
                    ),
                    returnType = "R".scoped(),
                ) {
                    code("return first(0)".scoped())
                }

                function(
                    name = "abstract",
                    modifiers = "abstract",
                    args = listOf(
                        "firstParameter: %T".scoped(FqName.Implicits.Int),
                        "secondParameter: %T".scoped(FqName.Implicits.String),
                        "thirdParameter: %T".scoped(FqName.Implicits.Boolean),
                        "fourthParameter: %T".scoped(FqName.Implicits.Long),
                    ),
                    returnType = FqName.Implicits.Unit.scoped(),
                )
            }
        }

        assertEquals(
            """
                class Outer {
                    inline fun <R> SomeLongReceiverName.someLongFunctionName(
                        first: (Int) -> R,
                        second: (String) -> R,
                    ): R {
                        return first(0)
                    }

                    abstract fun abstract(
                        firstParameter: Int,
                        secondParameter: String,
                        thirdParameter: Boolean,
                        fourthParameter: Long,
                    )
                }
            """.trimIndent(),
            generated.trim(),
        )

        assertEquals(setOf("com.other.SomeLongReceiverName"), imports)
    }

    @Test
    fun explicitApiModeSkipsMembersOfNonPublicDeclarations() = codeGeneratorTest(explicitApiModeEnabled = true) {
        val (_, generated) = generate {
            clazz(name = "Public") {
                property(name = "a", type = FqName.Implicits.Int.scoped(), value = "0".scoped())

                clazz(name = "Indices", modifiers = "internal", declarationType = CodeGenerator.DeclarationType.Object) {
                    property(name = "b", modifiers = "const", type = FqName.Implicits.Int.scoped(), value = "0".scoped())

                    function(name = "c", returnType = FqName.Implicits.Unit.scoped()) {
                        code("return".scoped())
                    }

                    clazz(name = "Nested", constructorArgs = listOf("val d: %T".scoped(FqName.Implicits.Int)))
                }
            }
        }

        assertEquals(
            """
                public class Public {
                    public val a: Int = 0

                    internal object Indices {
                        const val b: Int = 0

                        fun c() {
                            return
                        }

                        class Nested(val d: Int)
                    }
                }
            """.trimIndent(),
            generated.trim(),
        )
    }

    @Test
    fun testProperty() = codeGeneratorTest {
        val (imports, generated) = generate {
            property(
                name = "value",
                type = FqName.Implicits.String.scoped(),
            ) {
                scope(prefix = "buildString".scoped()) {
                    code("append(\"hello\")".scoped())
                }
            }
        }

        assertEquals(
            """
            val value: String = buildString {
                    append("hello")
                }
            """.trimIndent(),
            generated.trim(),
        )
        assertTrue { imports.isEmpty() }
    }

    @Test
    fun testFunctionCall() = codeGeneratorTest {
        val (imports, generated) = generate {
            functionCall(
                function = "createValue".scoped(),
                namedArgs = listOf(
                    "first" to "1".scoped(),
                    "second" to "\"two\"".scoped(),
                ),
            )
        }

        assertEquals(
            """
            createValue(
                first = 1,
                second = "two",
            )
            """.trimIndent(),
            generated.trim(),
        )
        assertTrue { imports.isEmpty() }
    }

    @Test
    fun testBlockCommentFormatting() = codeGeneratorTest(generateComments = true) {
        val (_, generated) = generate {
            appendComment(Comment.leading("A simple comment"))
        }

        assertEquals(
            """
            /**
             * A simple comment
             */
            """.trimIndent(),
            generated.trim(),
        )
    }

    @Test
    fun testBlankLineBeforePropertyWithComment() = codeGeneratorTest(generateComments = true) {
        val (_, generated) = generate {
            property(
                name = "name",
                comment = Comment.leading("file name, relative to root of source tree"),
                type = FqName.Implicits.String.scoped().wrapIn { "$it?" },
                needsNewLineAfterDeclaration = false,
            )
            property(
                name = "`package`",
                comment = Comment.leading("e.g. \"foo\", \"foo.bar\", etc."),
                type = FqName.Implicits.String.scoped().wrapIn { "$it?" },
                needsNewLineAfterDeclaration = true,
            )
        }

        assertEquals(
            """
            /**
             * file name, relative to root of source tree
             */
            val name: String?

            /**
             * e.g. "foo", "foo.bar", etc.
             */
            val `package`: String?
            """.trimIndent(),
            generated.trim(),
        )
    }

    @Test
    fun testMultiLineBlockCommentFormatting() = codeGeneratorTest(generateComments = true) {
        val (_, generated) = generate {
            appendComment(
                Comment.fromProto(
                    leadingDetached = listOf("Detached comment"),
                    leading = listOf("Leading comment"),
                    trailing = listOf("Trailing comment"),
                )
            )
        }

        assertEquals(
            """
            /**
             * Detached comment
             *
             * Leading comment
             *
             * Trailing comment
             */
            """.trimIndent(),
            generated.trim(),
        )
    }

    @Test
    fun testCommentWithTypeReference() = codeGeneratorTest(generateComments = true) { table ->
        val myClass = fqDec("com.example", "MyClass")
        table.register(myClass)

        val (imports, generated) = generate {
            appendComment(
                Comment.leading(myClass.scoped().wrapIn { "Returns a [$it] instance." })
            )
        }

        assertEquals(
            """
            /**
             * Returns a [MyClass] instance.
             */
            """.trimIndent(),
            generated.trim(),
        )
        assertTrue { imports.isEmpty() }
    }

    @Test
    fun testCommentWithTypeReferenceFromDifferentPackage() = codeGeneratorTest(generateComments = true) { table ->
        val otherType = fqDec("com.other", "OtherType")
        table.register(otherType)

        val (imports, generated) = generate {
            appendComment(
                Comment.leading(otherType.scoped().wrapIn { "See [$it] for details." })
            )
        }

        assertEquals(
            """
            /**
             * See [OtherType] for details.
             */
            """.trimIndent(),
            generated.trim(),
        )
        assertEquals(setOf("com.other.OtherType"), imports)
    }

    @Test
    fun testProtoCommentTypeResolution() = codeGeneratorTest(generateComments = true) { table ->
        val timestamp = fqDec("com.google.protobuf.kotlinx", "Timestamp")
        table.register(timestamp)

        val resolver = ProtoTypeResolver(
            fullNameMap = mapOf("google.protobuf.Timestamp" to timestamp),
            currentPackage = "my.package",
        )

        val (imports, generated) = generate {
            appendComment(
                Comment.fromProto(
                    leadingDetached = emptyList(),
                    leading = listOf("Example using [google.protobuf.Timestamp][] values."),
                    trailing = emptyList(),
                    resolver = resolver,
                )
            )
        }

        assertEquals(
            """
            /**
             * Example using [Timestamp] values.
             */
            """.trimIndent(),
            generated.trim(),
        )
        assertEquals(setOf("com.google.protobuf.kotlinx.Timestamp"), imports)
    }

    @Test
    fun testProtoCommentUnresolvableRefLeftAsIs() = codeGeneratorTest(generateComments = true) {
        val resolver = ProtoTypeResolver(
            fullNameMap = emptyMap(),
            currentPackage = "my.package",
        )

        val (_, generated) = generate {
            appendComment(
                Comment.fromProto(
                    leadingDetached = emptyList(),
                    leading = listOf("See [unknown_type][] and [just_text] for details."),
                    trailing = emptyList(),
                    resolver = resolver,
                )
            )
        }

        assertEquals(
            """
            /**
             * See [unknown_type] and [just_text] for details.
             */
            """.trimIndent(),
            generated.trim(),
        )
    }

    @Test
    fun testProtoCommentRelativeTypeResolution() = codeGeneratorTest(generateComments = true) { table ->
        val nestedMsg = fqDec("com.other", "NestedMessage")
        table.register(nestedMsg)

        val resolver = ProtoTypeResolver(
            fullNameMap = mapOf("my.package.NestedMessage" to nestedMsg),
            currentPackage = "my.package",
        )

        val (imports, generated) = generate {
            appendComment(
                Comment.fromProto(
                    leadingDetached = emptyList(),
                    leading = listOf("See [NestedMessage] for details."),
                    trailing = emptyList(),
                    resolver = resolver,
                )
            )
        }

        assertEquals(
            """
            /**
             * See [NestedMessage] for details.
             */
            """.trimIndent(),
            generated.trim(),
        )
        assertEquals(setOf("com.other.NestedMessage"), imports)
    }

    @Test
    fun testClassCommentResolvesInClassScope() = codeGeneratorTest(generateComments = true) { table ->
        val myClassName = fqDec("com.example", "MyClass")
        val helperName = fqDec("com.example", "MyClass.Helper")

        table.register(myClassName)
        table.register(helperName)

        val (imports, generated) = generate {
            clazz(
                name = "MyClass",
                comment = Comment.leading(helperName.scoped().wrapIn { "See [$it] for details." }),
            )
        }

        assertEquals(
            """
            /**
             * See [Helper] for details.
             */
            class MyClass
            """.trimIndent(),
            generated.trim(),
        )
        assertTrue { imports.isEmpty() }
    }

    @Test
    fun testClassCommentFqWhenShadowed() = codeGeneratorTest(generateComments = true) { table ->
        val outerString = fqDec("com.example", "MyClass.String")
        val myClassName = fqDec("com.example", "MyClass")

        table.register(outerString)
        table.register(myClassName)

        val (imports, generated) = generate {
            clazz(
                name = "MyClass",
                comment = Comment.leading(
                    FqName.Implicits.String.scoped().wrapIn { "Returns a [$it] value." }
                ),
            )
        }

        assertEquals(
            """
            /**
             * Returns a [kotlin.String] value.
             */
            class MyClass
            """.trimIndent(),
            generated.trim(),
        )
        assertTrue { imports.isEmpty() }
    }

    @Test
    fun testProtoCommentPercentEscaping() = codeGeneratorTest(generateComments = true) {
        val resolver = ProtoTypeResolver(
            fullNameMap = emptyMap(),
            currentPackage = "my.package",
        )

        val (_, generated) = generate {
            appendComment(
                Comment.fromProto(
                    leadingDetached = emptyList(),
                    leading = listOf("Increases throughput by 50%."),
                    trailing = emptyList(),
                    resolver = resolver,
                )
            )
        }

        assertEquals(
            """
            /**
             * Increases throughput by 50%.
             */
            """.trimIndent(),
            generated.trim(),
        )
    }

    // KRPC-261
    @Test
    fun testSimpleNameIsUsedWhenRootClashIsNotImported() = codeGeneratorTest(packageFqName = FqName.Package.fromString("other")) { nameTable ->
        val rootMessage = FqName.Declaration("Message", FqName.Package.Root)
        val testMessage = FqName.Declaration("Message", FqName.Package.fromString("test"))

        nameTable.register(rootMessage)
        nameTable.register(testMessage)

        val (imports, generated) = generate {
            clazz("Other", declarationType = CodeGenerator.DeclarationType.Interface) {
                property(
                    name = "message",
                    type = testMessage.scoped(),
                )
            }
        }

        assertEquals(
            """
            interface Other {
                val message: Message
            }
            """.trimIndent(),
            generated.trim(),
        )

        assertEquals(setOf("test.Message"), imports)
    }

    private class Env(
        private val generator: CodeGenerator,
    ) {
        fun generate(body: CodeGenerator.() -> Unit): Pair<Set<String>, String> {
            return generator.apply(body).run { __imports to build() }
        }
    }

    private fun codeGeneratorTest(
        packageFqName: FqName.Package = fq("com.example", "") as FqName.Package,
        platform: Platform = Platform.Common,
        generateComments: Boolean = false,
        explicitApiModeEnabled: Boolean = false,
        body: Env.(FqNameTable) -> Unit,
    ) {
        val nameTable = FqNameTable(platform)
        val generator = CodeGenerator(
            config = Config(
                explicitApiModeEnabled = explicitApiModeEnabled,
                generateComments = generateComments,
                generateFileLevelComments = false,
                generateOptionalFieldOrNullGetters = false,
                generateOneOfWhenFunctions = true,
                indentSize = 4,
                platform = platform,
                protoNamesOutput = null,
                camelCaseNames = true,
                ignoreFiles = emptyList(),
            ),
            nameTable = nameTable.scoped(packageFqName, mutableSetOf()),
            indent = "",
        )

        Env(generator).body(nameTable)
    }
}
