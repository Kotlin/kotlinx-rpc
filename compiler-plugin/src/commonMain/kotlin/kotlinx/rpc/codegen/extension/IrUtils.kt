/*
 * Copyright 2023-2025 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.codegen.extension

import org.jetbrains.kotlin.backend.common.extensions.IrPluginContext
import org.jetbrains.kotlin.backend.common.lower.DeclarationIrBuilder
import org.jetbrains.kotlin.descriptors.DescriptorVisibilities
import org.jetbrains.kotlin.ir.IrBuiltIns
import org.jetbrains.kotlin.ir.builders.declarations.addConstructor
import org.jetbrains.kotlin.ir.builders.declarations.addDefaultGetter
import org.jetbrains.kotlin.ir.builders.irBlockBody
import org.jetbrains.kotlin.ir.builders.irDelegatingConstructorCall
import org.jetbrains.kotlin.ir.declarations.*
import org.jetbrains.kotlin.ir.expressions.IrConst
import org.jetbrains.kotlin.ir.expressions.IrConstructorCall
import org.jetbrains.kotlin.ir.expressions.IrExpression
import org.jetbrains.kotlin.ir.expressions.impl.IrInstanceInitializerCallImpl
import org.jetbrains.kotlin.ir.symbols.IrClassifierSymbol
import org.jetbrains.kotlin.ir.symbols.IrSymbol
import org.jetbrains.kotlin.ir.types.IrType
import org.jetbrains.kotlin.ir.types.SimpleTypeNullability
import org.jetbrains.kotlin.ir.types.impl.IrSimpleTypeImpl
import org.jetbrains.kotlin.ir.types.impl.makeTypeProjection
import org.jetbrains.kotlin.ir.util.constructors
import org.jetbrains.kotlin.ir.util.dump
import org.jetbrains.kotlin.name.Name
import org.jetbrains.kotlin.types.Variance
import kotlin.reflect.KClass
import kotlin.reflect.safeCast

fun IrClassifierSymbol.typeWith(type: IrType, variance: Variance): IrType {
    return IrSimpleTypeImpl(
        classifier = this,
        nullability = SimpleTypeNullability.NOT_SPECIFIED,
        arguments = listOf(makeTypeProjection(type, variance)),
        annotations = emptyList(),
    )
}

val IrProperty.getterOrFail: IrSimpleFunction
    get() {
        return getter ?: error("'getter' should be present, but was null: ${dump()}")
    }

fun IrProperty.addDefaultGetter(
    parentClass: IrClass,
    builtIns: IrBuiltIns,
    configure: IrSimpleFunction.() -> Unit = {},
) {
    addDefaultGetter(parentClass, builtIns)

    getterOrFail.apply {
        dispatchReceiverParameter!!.origin = IrDeclarationOrigin.DEFINED

        configure()
    }
}

fun IrClass.generateCompanionObjectConstructor(pluginContext: IrPluginContext) {
    // default object constructor
    addConstructor {
        name = this@generateCompanionObjectConstructor.name
        isPrimary = true
        visibility = DescriptorVisibilities.PRIVATE
    }.apply {
        addDefaultConstructor(pluginContext, this)
    }
}

// default constructor implementation
fun IrClass.addDefaultConstructor(pluginContext: IrPluginContext, constructor: IrConstructor) {
    constructor.body = irBuilder(pluginContext, constructor.symbol).irBlockBody {
        +irDelegatingConstructorCall(context.irBuiltIns.anyClass.owner.constructors.single())
        +IrInstanceInitializerCallImpl(
            startOffset = startOffset,
            endOffset = endOffset,
            classSymbol = this@addDefaultConstructor.symbol,
            type = context.irBuiltIns.unitType,
        )
    }
}

fun irBuilder(pluginContext: IrPluginContext, symbol: IrSymbol): DeclarationIrBuilder =
    DeclarationIrBuilder(pluginContext, symbol, symbol.owner.startOffset, symbol.owner.endOffset)

fun IrFunction.regularParameters(): List<IrValueParameter> {
    return parameters.filter { it.kind == IrParameterKind.Regular }
}

/**
 * Adds [parameter] to the parameters of the function. A `null` value adds nothing.
 *
 * @param parameter the dispatch receiver. Call the function before you add other parameters.
 */
fun IrFunction.addDispatchReceiver(parameter: IrValueParameter?) {
    if (parameter != null) {
        parameters += parameter
    }
}

/**
 * Returns the argument of the constructor parameter with the name [name], or `null` when the call has no such
 * parameter or no argument for it.
 */
fun IrConstructorCall.valueArgumentByName(name: Name): IrExpression? {
    val parameterIndex = symbol.owner.parameters
        .firstOrNull { it.name == name }
        ?.indexInParameters
        ?: return null

    return arguments.getOrNull(parameterIndex)
}

fun <T : Any> IrExpression.asConstValue(clazz: KClass<T>): T? {
    return (this as? IrConst)?.value?.let { clazz.safeCast(it) }
}
