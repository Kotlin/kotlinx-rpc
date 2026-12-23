/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.codegen.extension

import kotlinx.rpc.codegen.FirGeneratedProtoEnumSubtypeKey
import kotlinx.rpc.codegen.common.ProtoNames
import org.jetbrains.kotlin.descriptors.DescriptorVisibilities
import org.jetbrains.kotlin.descriptors.Modality
import org.jetbrains.kotlin.ir.builders.declarations.addFunction
import org.jetbrains.kotlin.ir.builders.declarations.addValueParameter
import org.jetbrains.kotlin.ir.builders.irBlockBody
import org.jetbrains.kotlin.ir.builders.irCall
import org.jetbrains.kotlin.ir.builders.irConcat
import org.jetbrains.kotlin.ir.builders.irDelegatingConstructorCall
import org.jetbrains.kotlin.ir.builders.irEqeqeq
import org.jetbrains.kotlin.ir.builders.irEquals
import org.jetbrains.kotlin.ir.builders.irGet
import org.jetbrains.kotlin.ir.builders.irIfThen
import org.jetbrains.kotlin.ir.builders.irImplicitCast
import org.jetbrains.kotlin.ir.builders.irInt
import org.jetbrains.kotlin.ir.builders.irNotIs
import org.jetbrains.kotlin.ir.builders.irReturn
import org.jetbrains.kotlin.ir.builders.irReturnFalse
import org.jetbrains.kotlin.ir.builders.irReturnTrue
import org.jetbrains.kotlin.ir.builders.irString
import org.jetbrains.kotlin.ir.declarations.IrClass
import org.jetbrains.kotlin.ir.declarations.IrDeclarationOrigin
import org.jetbrains.kotlin.ir.declarations.IrSimpleFunction
import org.jetbrains.kotlin.ir.expressions.addArgument
import org.jetbrains.kotlin.ir.expressions.impl.IrInstanceInitializerCallImpl
import org.jetbrains.kotlin.ir.types.IrType
import org.jetbrains.kotlin.ir.util.copyTo
import org.jetbrains.kotlin.ir.util.defaultType
import org.jetbrains.kotlin.ir.util.kotlinFqName
import org.jetbrains.kotlin.ir.util.primaryConstructor
import org.jetbrains.kotlin.ir.util.properties
import org.jetbrains.kotlin.ir.util.simpleFunctions
import org.jetbrains.kotlin.name.Name
import org.jetbrains.kotlin.util.OperatorNameConventions

/**
 * Implements the nested class that [kotlinx.rpc.codegen.FirProtobufEnumGenerator] declares in a non-exhaustive enum.
 *
 * In an open enum:
 * ```kotlin
 * private class UNRECOGNIZED(number: Int) : MyEnum(number) {
 *     override fun equals(other: Any?): Boolean {
 *         if (this === other) return true
 *         if (other !is UNRECOGNIZED) return false
 *         return number == other.number
 *     }
 *
 *     override fun hashCode(): Int = number
 *
 *     override fun toString(): String = "UNRECOGNIZED(number=$number)"
 * }
 * ```
 *
 * In a closed enum:
 * ```kotlin
 * private class Else private constructor() : MyEnum(number = 0)
 * ```
 */
internal class ProtoEnumIrGenerator(
    private val enumClass: IrClass,
    private val ctx: RpcIrContext,
) {
    fun generate() {
        val (subtypeClass, key) = enumClass.declarations
            .filterIsInstance<IrClass>()
            .firstNotNullOfOrNull { nested ->
                val pluginKey = (nested.origin as? IrDeclarationOrigin.GeneratedByPlugin)?.pluginKey
                    as? FirGeneratedProtoEnumSubtypeKey
                pluginKey?.let { nested to it }
            } ?: return

        implementSubtypeConstructor(subtypeClass, key.isOpen)

        if (key.isOpen) {
            val numberGetter = enumClass.properties
                .singleOrNull { it.name == ProtoNames.NUMBER_NAME }
                ?.getter
                ?: error("Expected `number` property getter on ${enumClass.kotlinFqName}.")

            implementEquals(subtypeClass, numberGetter)
            implementHashCode(subtypeClass, numberGetter)
            implementToString(subtypeClass, numberGetter)
        }
    }

    /**
     * In an open enum:
     * ```kotlin
     * private class UNRECOGNIZED(number: Int) : MyEnum(number)
     * ```
     *
     * In a closed enum:
     * ```kotlin
     * private class Else private constructor() : MyEnum(number = 0)
     * ```
     */
    private fun implementSubtypeConstructor(subtypeClass: IrClass, isOpen: Boolean) {
        val enumConstructor = enumClass.primaryConstructor
            ?: error("Expected primary constructor on ${enumClass.kotlinFqName}.")
        val subtypeConstructor = subtypeClass.primaryConstructor
            ?: error("Expected primary constructor on ${subtypeClass.kotlinFqName}.")

        subtypeConstructor.body = irBuilder(ctx.pluginContext, subtypeConstructor.symbol).irBlockBody {
            +irDelegatingConstructorCall(enumConstructor).apply {
                arguments[0] = if (isOpen) {
                    irGet(subtypeConstructor.regularParameters().single())
                } else {
                    irInt(0)
                }
            }
            +IrInstanceInitializerCallImpl(
                startOffset = startOffset,
                endOffset = endOffset,
                classSymbol = subtypeClass.symbol,
                type = ctx.irBuiltIns.unitType,
            )
        }
    }

    /**
     * Replaces the fake override of an `Any` function with a declaration that has no body:
     * ```kotlin
     * override fun <name>(<parameters>): <returnType>
     * ```
     */
    private fun replaceAnyOverride(
        subtypeClass: IrClass,
        name: Name,
        returnType: IrType,
        isOperator: Boolean = false,
        configure: IrSimpleFunction.() -> Unit = {},
    ): IrSimpleFunction {
        val fakeOverride = subtypeClass.simpleFunctions()
            .single { it.name == name && it.isFakeOverride }
        subtypeClass.declarations.remove(fakeOverride)

        return subtypeClass.addFunction {
            this.name = name
            this.visibility = DescriptorVisibilities.PUBLIC
            this.modality = Modality.FINAL
            this.isOperator = isOperator
            this.returnType = returnType
            this.origin = IrDeclarationOrigin.DEFINED
        }.apply {
            overriddenSymbols = fakeOverride.overriddenSymbols
            addDispatchReceiver(
                subtypeClass.thisReceiver?.copyTo(this, origin = IrDeclarationOrigin.DEFINED)
            )
            configure()
        }
    }

    /**
     * ```kotlin
     * override fun equals(other: Any?): Boolean {
     *     if (this === other) return true
     *     if (other !is UNRECOGNIZED) return false
     *     return number == other.number
     * }
     * ```
     */
    private fun implementEquals(subtypeClass: IrClass, numberGetter: IrSimpleFunction) {
        val equalsFun = replaceAnyOverride(
            subtypeClass = subtypeClass,
            name = OperatorNameConventions.EQUALS,
            returnType = ctx.irBuiltIns.booleanType,
            isOperator = true,
        ) {
            addValueParameter("other", ctx.irBuiltIns.anyNType)
        }
        val thisReceiver = equalsFun.dispatchReceiverParameter
            ?: error("Expected dispatch receiver on ${equalsFun.kotlinFqName}.")
        val otherParam = equalsFun.regularParameters().single()

        equalsFun.body = irBuilder(ctx.pluginContext, equalsFun.symbol).irBlockBody {
            +irIfThen(
                type = ctx.irBuiltIns.unitType,
                condition = irEqeqeq(irGet(thisReceiver), irGet(otherParam)),
                thenPart = irReturnTrue(),
            )
            +irIfThen(
                type = ctx.irBuiltIns.unitType,
                condition = irNotIs(irGet(otherParam), subtypeClass.defaultType),
                thenPart = irReturnFalse(),
            )
            val thisNumber = irCall(numberGetter).apply {
                arguments[0] = irGet(thisReceiver)
            }
            val otherNumber = irCall(numberGetter).apply {
                arguments[0] = irImplicitCast(irGet(otherParam), subtypeClass.defaultType)
            }
            +irReturn(irEquals(thisNumber, otherNumber))
        }
    }

    /**
     * ```kotlin
     * override fun hashCode(): Int = number
     * ```
     */
    private fun implementHashCode(subtypeClass: IrClass, numberGetter: IrSimpleFunction) {
        val hashCodeFun = replaceAnyOverride(
            subtypeClass = subtypeClass,
            name = OperatorNameConventions.HASH_CODE,
            returnType = ctx.irBuiltIns.intType,
        )
        val thisReceiver = hashCodeFun.dispatchReceiverParameter
            ?: error("Expected dispatch receiver on ${hashCodeFun.kotlinFqName}.")

        hashCodeFun.body = irBuilder(ctx.pluginContext, hashCodeFun.symbol).irBlockBody {
            val thisNumber = irCall(numberGetter).apply {
                arguments[0] = irGet(thisReceiver)
            }
            +irReturn(thisNumber)
        }
    }

    /**
     * ```kotlin
     * override fun toString(): String = "UNRECOGNIZED(number=$number)"
     * ```
     */
    private fun implementToString(subtypeClass: IrClass, numberGetter: IrSimpleFunction) {
        val toStringFun = replaceAnyOverride(
            subtypeClass = subtypeClass,
            name = OperatorNameConventions.TO_STRING,
            returnType = ctx.irBuiltIns.stringType,
        )
        val thisReceiver = toStringFun.dispatchReceiverParameter
            ?: error("Expected dispatch receiver on ${toStringFun.kotlinFqName}.")

        toStringFun.body = irBuilder(ctx.pluginContext, toStringFun.symbol).irBlockBody {
            val thisNumber = irCall(numberGetter).apply {
                arguments[0] = irGet(thisReceiver)
            }
            +irReturn(
                irConcat().apply {
                    addArgument(irString("${subtypeClass.name.asString()}(number="))
                    addArgument(thisNumber)
                    addArgument(irString(")"))
                }
            )
        }
    }
}
