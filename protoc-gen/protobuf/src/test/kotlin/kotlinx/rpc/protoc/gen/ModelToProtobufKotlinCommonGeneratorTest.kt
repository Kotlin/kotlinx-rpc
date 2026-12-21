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
            sealed class Status(open val number: Int) {
                data object UNRECOGNIZED: Status(number = 0)

                data object UNRECOGNIZED_: Status(number = 1)

                data class UNRECOGNIZED__(override val number: Int): Status(number)
            """.trimIndent(),
        )
        assertContains(internalCode, "Status.UNRECOGNIZED__(number)")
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
    fun `open non-exhaustive enum uses a private subtype for unknown numbers`() {
        val proto = protobufProto {
            enumType("Status", "_unrecognized", "_UNRECOGNIZED_", "UNRECOGNIZED", "ACTIVE")
        }
        val (publicCode, _, internalCode) = proto.generate(camelCaseNames = false, nonExhaustiveTypes = true)

        assertContains(publicCode, "data object UNRECOGNIZED: Status(number = 2)")
        assertContains(publicCode, "private data class _UNRECOGNIZED__(override val number: Int): Status(number)")
        assertContains(publicCode, "internal fun UNRECOGNIZED(number: Int): Status = _UNRECOGNIZED__(number)")
        assertContains(publicCode, "listOf(_unrecognized, _UNRECOGNIZED_, UNRECOGNIZED, ACTIVE)")
        assertContains(internalCode, "return Status.fromNumberOrNull(number) ?: Status.UNRECOGNIZED(number)")
    }

    @Test
    fun `closed non-exhaustive enum adds a private sentinel and keeps the lookup`() {
        val proto = protobufProto {
            enumType("Status", "else", "ACTIVE")
        }.toBuilder().setSyntax("proto2").build()
        val (_, _, defaultInternalCode) = proto.generate(camelCaseNames = false)
        val (publicCode, _, internalCode) = proto.generate(camelCaseNames = false, nonExhaustiveTypes = true)

        assertContains(publicCode, "data object `else`: Status(number = 0)")
        assertContains(publicCode, "private data object Else_: Status(number = 0)")
        assertContains(publicCode, "listOf(`else`, ACTIVE)")
        assertFalse(publicCode.contains("fun UNRECOGNIZED("))
        assertEquals(defaultInternalCode, internalCode)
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

    private fun FileDescriptorProto.generate(
        camelCaseNames: Boolean = true,
        nonExhaustiveTypes: Boolean = false,
    ): List<String> {
        val config = Config(
            explicitApiModeEnabled = false,
            generateComments = false,
            generateFileLevelComments = false,
            generateOptionalFieldOrNullGetters = false,
            generateOneOfWhenFunctions = true,
            generateNonExhaustiveTypes = nonExhaustiveTypes,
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
