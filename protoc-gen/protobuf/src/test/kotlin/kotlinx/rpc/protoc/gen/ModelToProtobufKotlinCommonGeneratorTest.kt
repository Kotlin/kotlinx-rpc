/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.protoc.gen

import com.google.protobuf.DescriptorProtos.FileDescriptorProto
import kotlinx.rpc.protoc.gen.core.Config
import kotlinx.rpc.protoc.gen.core.GeneratedMetadata
import kotlinx.rpc.protoc.gen.core.Platform
import kotlinx.rpc.protoc.gen.fixture.proto.protobufProto
import kotlinx.rpc.protoc.gen.fixture.proto.toGeneratorModel
import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertEquals
import kotlin.test.assertFalse

class ModelToProtobufKotlinCommonGeneratorTest {
    @Test
    fun `camel case option converts protobuf declaration names`() {
        val generated = protobufProto {
            message("user_profile") {
                field("display_name")
                oneOf("contact_info") {
                    field("email_address")
                    field("phone_number")
                }
            }
            enumType(
                "account_state",
                "ACCOUNT_STATE_UNSPECIFIED",
                "ACCOUNT_STATE_ACTIVE",
            )
        }.generate().first()

        assertContains(
            generated,
            """
            @GeneratedProtoMessage
            interface UserProfile {
                val displayName: String
                val emailAddress: String
                val phoneNumber: String
            }
            """.trimIndent(),
        )
        assertContains(
            generated,
            """
            sealed class AccountState(open val number: Int) {
                data object UNSPECIFIED: AccountState(number = 0)

                data object ACTIVE: AccountState(number = 1)
            """.trimIndent(),
        )
    }

    @Test
    fun `enum values named UNRECOGNIZED do not collide with the generated UNRECOGNIZED entry`() {
        val (publicCode, _, internalCode) = protobufProto {
            enumType(
                "status",
                "UNRECOGNIZED",
                "UNRECOGNIZED_",
            )
        }.generate()

        assertContains(
            publicCode,
            """
            @GeneratedProtoEnum
            sealed class Status(open val number: Int) {
                data object UNRECOGNIZED: Status(number = 0)

                data object UNRECOGNIZED_: Status(number = 1)

                data class UNRECOGNIZED__(override val number: Int): Status(number)
            """.trimIndent(),
        )
        assertContains(internalCode, "Status.UNRECOGNIZED__(number)")
    }

    @Test
    fun `generated UNRECOGNIZED entry differs from the enum name and from entries in any letter case`() {
        val (enumWithSimilarName) = protobufProto { enumType("Unrecognized", "UNKNOWN") }.generate()
        val (enumWithSameName) = protobufProto { enumType("UNRECOGNIZED", "UNKNOWN") }.generate()
        val (entryWithSimilarName) = protobufProto { enumType("Status", "unrecognized") }.generate()

        assertContains(enumWithSimilarName, "data class UNRECOGNIZED(override val number: Int): Unrecognized(number)")
        assertContains(enumWithSameName, "data class UNRECOGNIZED_(override val number: Int): UNRECOGNIZED(number)")
        assertContains(entryWithSimilarName, "data class UNRECOGNIZED_(override val number: Int): Status(number)")
    }

    @Test
    fun `generated UNRECOGNIZED entry differs from aliases with exactly the same name`() {
        val (publicCode) = protobufProto {
            enumType("Mode", "UNKNOWN", aliasesOfFirstValue = listOf("UNRECOGNIZED", "unrecognized_"))
        }.generate()

        assertContains(publicCode, "data class UNRECOGNIZED_(override val number: Int): Mode(number)")
    }

    @Test
    fun `closed enum generates only declared values`() {
        val (publicCode, _, internalCode) = protobufProto {
            enumType("status", "UNRECOGNIZED", "ACTIVE")
        }.toBuilder().setSyntax("proto2").build().generate()

        assertContains(publicCode, "data object UNRECOGNIZED: Status(number = 0)")
        assertFalse(publicCode.contains("data class UNRECOGNIZED"))
        assertContains(internalCode, "fun Status.Companion.fromNumberOrNull(number: Int): Status?")
        assertContains(
            internalCode,
            "return Status.fromNumberOrNull(number) ?: " +
                "throw ProtobufException.unknownClosedEnumNumber(\"Status\", number)",
        )
    }

    @Test
    fun `open non-exhaustive enum delegates subtype generation to compiler plugin`() {
        val proto = protobufProto {
            enumType("Status", "_unrecognized", "_UNRECOGNIZED_", "UNRECOGNIZED", "ACTIVE")
        }
        val (publicCode, _, internalCode) = proto.generate(camelCaseNames = false, exhaustiveEnums = false)

        assertContains(publicCode, "@GeneratedProtoEnum(exhaustive = false)")
        assertContains(publicCode, "data object UNRECOGNIZED: Status(number = 2)")
        assertFalse(publicCode.contains("data class UNRECOGNIZED"))
        assertFalse(publicCode.contains("private data class"))
        assertContains(publicCode, "fun UNRECOGNIZED(number: Int): Status {")
        assertContains(publicCode, "return Status.UNRECOGNIZED_(number)")
        assertContains(internalCode, "return Status.fromNumberOrNull(number) ?: Status.UNRECOGNIZED(number)")
    }

    @Test
    fun `closed non-exhaustive enum delegates sentinel generation to compiler plugin and keeps the lookup`() {
        val proto = protobufProto {
            enumType("Status", "else", "ACTIVE")
        }.toBuilder().setSyntax("proto2").build()
        val (_, _, defaultInternalCode) = proto.generate(camelCaseNames = false)
        val (publicCode, _, internalCode) = proto.generate(camelCaseNames = false, exhaustiveEnums = false)

        assertContains(publicCode, "@GeneratedProtoEnum(exhaustive = false)")
        assertContains(publicCode, "data object `else`: Status(number = 0)")
        assertFalse(publicCode.contains("private data object Else"))
        assertFalse(publicCode.contains("fun UNRECOGNIZED("))
        assertEquals(defaultInternalCode, internalCode)
    }

    @Test
    fun `each entry loses the enum name prefix on its own in exhaustive and non-exhaustive enums`() {
        val proto = protobufProto {
            enumType("Mode", "MODE_UNKNOWN", "MODE_ACTIVE", "LEGACY", "MODE_4K", "MODE_UNRECOGNIZED")
        }
        val (exhaustiveCode) = proto.generate()
        val (nonExhaustiveCode) = proto.generate(exhaustiveEnums = false)

        val expectedNames = listOf("UNKNOWN", "ACTIVE", "LEGACY", "MODE_4K", "MODE_UNRECOGNIZED")
        assertEquals(expectedNames, entryNames(exhaustiveCode))
        assertEquals(expectedNames, entryNames(nonExhaustiveCode))
    }

    @Test
    fun `enum declares a companion object only for aliases or the UNRECOGNIZED factory`() {
        val withoutAlias = protobufProto { enumType("Mode", "UNKNOWN", "ACTIVE") }
        val withAlias = protobufProto { enumType("Mode", "UNKNOWN", aliasesOfFirstValue = listOf("DEFAULT")) }

        val (exhaustiveCode) = withoutAlias.generate()
        val (nonExhaustiveCode) = withoutAlias.generate(exhaustiveEnums = false)
        val (aliasCode) = withAlias.generate()

        assertFalse(exhaustiveCode.contains("companion object"))
        assertContains(nonExhaustiveCode, "companion object")
        assertContains(aliasCode, "companion object")
        listOf(exhaustiveCode, nonExhaustiveCode, aliasCode).forEach { assertFalse(it.contains("entries")) }
    }

    @Test
    fun `entry keeps the enum name prefix if the short name is taken in any letter case`() {
        val (publicCode) = protobufProto {
            enumType(
                "Role",
                "ROLE_GUEST",
                "ROLE_ADMIN",
                "admin",
                "ROLE_COMPANION",
                "ROLE_unrecognized",
                "ROLE_OWNER",
            )
        }.generate()

        assertEquals(
            listOf("GUEST", "ROLE_ADMIN", "admin", "ROLE_COMPANION", "ROLE_unrecognized", "OWNER"),
            entryNames(publicCode),
        )
        assertContains(publicCode, "data class UNRECOGNIZED(override val number: Int): Role(number)")
    }

    @Test
    fun `alias with the same short name doesn't change the generated enum`() {
        val (withoutAlias) = protobufProto { enumType("State", "STATE_ACTIVE", "STATE_IDLE") }.generate()
        val (withShortAlias) = protobufProto {
            enumType("State", "STATE_ACTIVE", "STATE_IDLE", aliasesOfFirstValue = listOf("ACTIVE"))
        }.generate()
        val (withPrefixedAlias) = protobufProto {
            enumType("State", "ACTIVE", "STATE_IDLE", aliasesOfFirstValue = listOf("STATE_ACTIVE"))
        }.generate()

        assertEquals(listOf("ACTIVE", "IDLE"), entryNames(withoutAlias))
        assertEquals(withoutAlias, withShortAlias)
        assertEquals(withoutAlias, withPrefixedAlias)
    }

    @Test
    fun `aliases with the same short name become one property`() {
        val (publicCode) = protobufProto {
            enumType("State", "STATE_ACTIVE", aliasesOfFirstValue = listOf("STATE_RUNNING", "RUNNING"))
        }.generate()

        assertEquals(1, Regex("val RUNNING: State get\\(\\) = ACTIVE").findAll(publicCode).count())
        assertFalse(publicCode.contains("STATE_RUNNING"))
    }

    @Test
    fun `disabling camel case option preserves protobuf declaration names`() {
        val generated = protobufProto {
            message("user_profile") {
                field("display_name")
                field("_leading_name")
                field("trailing_name_")
                field("foo__bar")
                oneOf("contact_info") {
                    field("email_address")
                    field("phone_number")
                }
            }
            enumType(
                "account_state",
                "ACCOUNT_STATE_UNSPECIFIED",
                "ACCOUNT_STATE_ACTIVE",
            )
        }.generate(camelCaseNames = false).first()

        assertContains(
            generated,
            """
            @GeneratedProtoMessage
            interface user_profile {
                val display_name: String
                val _leading_name: String
                val trailing_name_: String
                val foo__bar: String
                val email_address: String
                val phone_number: String
            }
            """.trimIndent(),
        )
        assertContains(
            generated,
            """
            sealed class account_state(open val number: Int) {
                data object UNSPECIFIED: account_state(number = 0)

                data object ACTIVE: account_state(number = 1)
            """.trimIndent(),
        )
    }

    @Test
    fun `camel case option handles underscores and digits in protobuf declaration names`() {
        val generated = protobufProto {
            message("weird__message_2") {
                field("foo__bar")
                field("foo_1_bar")
                field("foo_2fa")
                field("foo2_bar")
                field("HTTP_status")
                field("_leading_name")
                field("__double_leading_name")
                field("_GetUser")
                field("__GetUser__")
                field("trailing_name_")
                field("double_trailing_name__")
                field("already_HTTP_2_response")
                oneOf("odd__choice_2") {
                    field("first__choice")
                    field("second_2_choice")
                }
            }
            enumType(
                "status__code_2",
                "STATUS__CODE_2_UNSPECIFIED",
                "STATUS__CODE_2_ACTIVE",
            )
        }.generate().first()

        assertContains(
            generated,
            """
            @GeneratedProtoMessage
            interface WeirdMessage2 {
                val fooBar: String
                val foo1Bar: String
                val foo2fa: String
                val foo2Bar: String
                val httpStatus: String
                val _leadingName: String
                val __doubleLeadingName: String
                val _getUser: String
                val __getUser__: String
                val trailingName_: String
                val doubleTrailingName__: String
                val alreadyHTTP2Response: String
                val firstChoice: String
                val second2Choice: String
            }
            """.trimIndent(),
        )
        assertContains(
            generated,
            """
            sealed class StatusCode2(open val number: Int) {
                data object UNSPECIFIED: StatusCode2(number = 0)

                data object ACTIVE: StatusCode2(number = 1)
            """.trimIndent(),
        )
    }

    private fun entryNames(publicCode: String): List<String> {
        return Regex("""data object (\w+): """).findAll(publicCode).map { it.groupValues[1] }.toList()
    }

    private fun FileDescriptorProto.generate(
        camelCaseNames: Boolean = true,
        exhaustiveEnums: Boolean = true,
    ): List<String> {
        val config = Config(
            explicitApiModeEnabled = false,
            generateComments = false,
            generateFileLevelComments = false,
            generateOptionalFieldOrNullGetters = false,
            generateOneOfWhenFunctions = true,
            generateExhaustiveEnums = exhaustiveEnums,
            indentSize = 4,
            platform = Platform.Jvm,
            protoNamesOutput = null,
            camelCaseNames = camelCaseNames,
            ignoreFiles = emptyList(),
        )
        return ModelToProtobufKotlinCommonGenerator(config, GeneratedMetadata(), toGeneratorModel(config))
            .generateKotlinFiles()
            .map { it.build() }
    }
}
