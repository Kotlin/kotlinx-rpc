/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.codegen.extension

import kotlinx.rpc.codegen.FirGeneratedProtoEnumCompanionObjectKey
import kotlinx.rpc.codegen.FirGeneratedProtoEnumEntriesKey
import kotlinx.rpc.codegen.FirGeneratedProtoEnumSubtypeKey
import kotlinx.rpc.codegen.common.ProtoNames
import org.jetbrains.kotlin.GeneratedDeclarationKey
import org.jetbrains.kotlin.descriptors.DescriptorVisibilities
import org.jetbrains.kotlin.descriptors.Modality
import org.jetbrains.kotlin.ir.UNDEFINED_OFFSET
import org.jetbrains.kotlin.ir.builders.declarations.addBackingField
import org.jetbrains.kotlin.ir.builders.declarations.addFunction
import org.jetbrains.kotlin.ir.builders.declarations.addValueParameter
import org.jetbrains.kotlin.ir.builders.declarations.buildFun
import org.jetbrains.kotlin.ir.builders.irBlockBody
import org.jetbrains.kotlin.ir.builders.irCall
import org.jetbrains.kotlin.ir.builders.irConcat
import org.jetbrains.kotlin.ir.builders.irDelegatingConstructorCall
import org.jetbrains.kotlin.ir.builders.irEqeqeq
import org.jetbrains.kotlin.ir.builders.irEquals
import org.jetbrains.kotlin.ir.builders.irExprBody
import org.jetbrains.kotlin.ir.builders.irGet
import org.jetbrains.kotlin.ir.builders.irGetField
import org.jetbrains.kotlin.ir.builders.irGetObject
import org.jetbrains.kotlin.ir.builders.irIfThen
import org.jetbrains.kotlin.ir.builders.irImplicitCast
import org.jetbrains.kotlin.ir.builders.irInt
import org.jetbrains.kotlin.ir.builders.irNotIs
import org.jetbrains.kotlin.ir.builders.irReturn
import org.jetbrains.kotlin.ir.builders.irReturnFalse
import org.jetbrains.kotlin.ir.builders.irReturnTrue
import org.jetbrains.kotlin.ir.builders.irString
import org.jetbrains.kotlin.ir.builders.irVararg
import org.jetbrains.kotlin.ir.declarations.IrClass
import org.jetbrains.kotlin.ir.declarations.IrDeclarationOrigin
import org.jetbrains.kotlin.ir.declarations.IrField
import org.jetbrains.kotlin.ir.declarations.IrProperty
import org.jetbrains.kotlin.ir.declarations.IrSimpleFunction
import org.jetbrains.kotlin.ir.expressions.IrDelegatingConstructorCall
import org.jetbrains.kotlin.ir.expressions.IrExpression
import org.jetbrains.kotlin.ir.expressions.IrStatementOrigin
import org.jetbrains.kotlin.ir.expressions.addArgument
import org.jetbrains.kotlin.ir.expressions.impl.IrFunctionExpressionImpl
import org.jetbrains.kotlin.ir.expressions.impl.IrInstanceInitializerCallImpl
import org.jetbrains.kotlin.ir.types.IrType
import org.jetbrains.kotlin.ir.types.classOrNull
import org.jetbrains.kotlin.ir.types.typeWith
import org.jetbrains.kotlin.ir.util.companionObject
import org.jetbrains.kotlin.ir.util.copyTo
import org.jetbrains.kotlin.ir.util.defaultType
import org.jetbrains.kotlin.ir.util.isObject
import org.jetbrains.kotlin.ir.util.kotlinFqName
import org.jetbrains.kotlin.ir.util.nestedClasses
import org.jetbrains.kotlin.ir.util.primaryConstructor
import org.jetbrains.kotlin.ir.util.properties
import org.jetbrains.kotlin.ir.util.simpleFunctions
import org.jetbrains.kotlin.ir.util.statements
import org.jetbrains.kotlin.name.Name
import org.jetbrains.kotlin.name.SpecialNames
import org.jetbrains.kotlin.util.OperatorNameConventions

/**
 * Implements the declarations that [kotlinx.rpc.codegen.FirProtobufEnumGenerator] adds to an enum or oneof case type.
 *
 * In each enum:
 * ```kotlin
 * companion object {
 *     val entries: List<MyEnum> by lazy { listOf(UNKNOWN, ACTIVE) }
 * }
 * ```
 *
 * A non-exhaustive enum or oneof case type also gets a nested class.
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
 *
 * In a oneof case type:
 * ```kotlin
 * private class Else private constructor() : MyMessagePayloadCase()
 * ```
 */
internal class ProtoEnumIrGenerator(
    private val enumClass: IrClass,
    private val ctx: RpcIrContext,
) {
    fun generate() {
        implementCompanionObject()
        implementSubtype()
    }

    private fun implementCompanionObject() {
        val companionObject = enumClass.companionObject() ?: return

        if (companionObject.origin.pluginKey == FirGeneratedProtoEnumCompanionObjectKey) {
            val constructor = companionObject.primaryConstructor
                ?: error("Expected primary constructor on ${companionObject.kotlinFqName}.")
            companionObject.addDefaultConstructor(ctx.pluginContext, constructor)
        }

        companionObject.properties
            .singleOrNull { it.origin.pluginKey == FirGeneratedProtoEnumEntriesKey }
            ?.let { implementEntries(it) }
    }

    /**
     * ```kotlin
     * val entries: List<MyEnum> by lazy { listOf(UNKNOWN, ACTIVE) }
     * ```
     *
     * The entries are in the order of their numbers.
     * The list is lazy, because an entry initializes the enum class, and an eager list then contains `null`.
     */
    private fun implementEntries(entriesProperty: IrProperty) {
        val listType = ctx.irBuiltIns.listClass.typeWith(enumClass.defaultType)
        val lazyType = ctx.lazyClass.typeWith(listType)

        val delegate = entriesProperty.addBackingField {
            name = Name.identifier("${entriesProperty.name}\$delegate")
            type = lazyType
            visibility = DescriptorVisibilities.PRIVATE
            origin = IrDeclarationOrigin.PROPERTY_DELEGATE
            isFinal = true
        }
        delegate.initializer = irBuilder(ctx.pluginContext, delegate.symbol).run {
            irExprBody(
                irCall(ctx.functions.lazy, lazyType).apply {
                    typeArguments[0] = listType
                    arguments[0] = entriesInitializer(delegate, listType)
                }
            )
        }

        val getter = entriesProperty.getterOrFail
        getter.origin = IrDeclarationOrigin.DELEGATED_PROPERTY_ACCESSOR
        val thisReceiver = getter.dispatchReceiverParameter
            ?: error("Expected dispatch receiver on ${getter.kotlinFqName}.")
        getter.body = irBuilder(ctx.pluginContext, getter.symbol).irBlockBody {
            +irReturn(
                irCall(ctx.properties.lazyValue.owner.getterOrFail.symbol, listType).apply {
                    arguments[0] = irGetField(irGet(thisReceiver), delegate)
                }
            )
        }
    }

    /**
     * ```kotlin
     * { listOf(UNKNOWN, ACTIVE) }
     * ```
     */
    private fun entriesInitializer(delegate: IrField, listType: IrType): IrExpression {
        val lambda = ctx.pluginContext.irFactory.buildFun {
            origin = IrDeclarationOrigin.LOCAL_FUNCTION_FOR_LAMBDA
            name = SpecialNames.ANONYMOUS
            visibility = DescriptorVisibilities.LOCAL
            returnType = listType
        }.apply {
            parent = delegate
        }

        lambda.body = irBuilder(ctx.pluginContext, lambda.symbol).irBlockBody {
            +irReturn(
                irCall(ctx.functions.listOf, listType).apply {
                    typeArguments[0] = enumClass.defaultType
                    arguments[0] = irVararg(
                        elementType = enumClass.defaultType,
                        values = entriesSortedByNumber().map { irGetObject(it.symbol) },
                    )
                }
            )
        }

        return IrFunctionExpressionImpl(
            startOffset = UNDEFINED_OFFSET,
            endOffset = UNDEFINED_OFFSET,
            type = ctx.irBuiltIns.functionN(0).typeWith(listType),
            origin = IrStatementOrigin.LAMBDA,
            function = lambda,
        )
    }

    private fun entriesSortedByNumber(): List<IrClass> {
        return enumClass.nestedClasses
            .filter { nested -> nested.isObject && nested.superTypes.any { it.classOrNull == enumClass.symbol } }
            .sortedBy { it.entryNumber() }
            .toList()
    }

    private fun IrClass.entryNumber(): Int {
        val enumConstructorCall = primaryConstructor?.body?.statements
            ?.firstNotNullOfOrNull { it as? IrDelegatingConstructorCall }

        return enumConstructorCall?.arguments?.firstOrNull()?.asConstValue(Int::class)
            ?: error("Expected a constant number in $kotlinFqName.")
    }

    private fun implementSubtype() {
        val (subtypeClass, key) = enumClass.declarations
            .filterIsInstance<IrClass>()
            .firstNotNullOfOrNull { nested ->
                val pluginKey = nested.origin.pluginKey as? FirGeneratedProtoEnumSubtypeKey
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
     *
     * In a oneof case type:
     * ```kotlin
     * private class Else private constructor() : MyMessagePayloadCase()
     * ```
     */
    private fun implementSubtypeConstructor(subtypeClass: IrClass, isOpen: Boolean) {
        val enumConstructor = enumClass.primaryConstructor
            ?: error("Expected primary constructor on ${enumClass.kotlinFqName}.")
        val subtypeConstructor = subtypeClass.primaryConstructor
            ?: error("Expected primary constructor on ${subtypeClass.kotlinFqName}.")

        subtypeConstructor.body = irBuilder(ctx.pluginContext, subtypeConstructor.symbol).irBlockBody {
            +irDelegatingConstructorCall(enumConstructor).apply {
                if (enumConstructor.regularParameters().isNotEmpty()) {
                    arguments[0] = if (isOpen) {
                        irGet(subtypeConstructor.regularParameters().single())
                    } else {
                        irInt(0)
                    }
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

private val IrDeclarationOrigin.pluginKey: GeneratedDeclarationKey?
    get() = (this as? IrDeclarationOrigin.GeneratedByPlugin)?.pluginKey
