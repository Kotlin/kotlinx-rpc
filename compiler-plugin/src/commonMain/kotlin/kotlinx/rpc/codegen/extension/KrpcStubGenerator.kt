/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */
package kotlinx.rpc.codegen.extension

import kotlinx.rpc.codegen.common.RpcClassId
import org.jetbrains.kotlin.cli.common.messages.MessageCollector
import org.jetbrains.kotlin.descriptors.DescriptorVisibilities
import org.jetbrains.kotlin.descriptors.Modality
import org.jetbrains.kotlin.ir.UNDEFINED_OFFSET
import org.jetbrains.kotlin.ir.builders.declarations.addBackingField
import org.jetbrains.kotlin.ir.builders.declarations.addProperty
import org.jetbrains.kotlin.ir.declarations.IrClass
import org.jetbrains.kotlin.ir.declarations.createExpressionBody
import org.jetbrains.kotlin.ir.expressions.IrClassReference
import org.jetbrains.kotlin.ir.expressions.IrExpression
import org.jetbrains.kotlin.ir.expressions.impl.IrConstructorCallImpl
import org.jetbrains.kotlin.ir.expressions.impl.IrGetObjectValueImpl
import org.jetbrains.kotlin.ir.types.IrType
import org.jetbrains.kotlin.ir.types.classOrNull
import org.jetbrains.kotlin.ir.types.defaultType
import org.jetbrains.kotlin.ir.types.makeNullable
import org.jetbrains.kotlin.ir.types.typeWith
import org.jetbrains.kotlin.ir.util.classId
import org.jetbrains.kotlin.ir.util.constructors
import org.jetbrains.kotlin.ir.util.dumpKotlinLike
import org.jetbrains.kotlin.ir.util.file
import org.jetbrains.kotlin.ir.util.isObject
import org.jetbrains.kotlin.ir.util.primaryConstructor
import org.jetbrains.kotlin.name.Name

private object KrpcDescriptor {
    const val SERIALIZERS = "serializers"
}

internal class KrpcStubGenerator(
    declaration: ServiceDeclaration,
    ctx: RpcIrContext,
    logger: MessageCollector,
) : RpcStubGenerator(declaration, ctx, logger) {
    override fun getAdditionalCompanionObjectSuperType(): IrType {
        return ctx.krpcServiceDescriptor.typeWith(declaration.serviceType)
    }

    override fun IrClass.generateAdditionalDescriptorContent() {
        generateSerializersProperty()
    }

    /**
     * Serializers from the `@Serializable(with = ...)` annotations
     * on the parameter and return types of the service's methods, mapped by the callable name.
     * A method without annotated types has no entry.
     *
     * ```kotlin
     * override val serializers: Map<String, KrpcCallableSerializers> = mapOf(
     *     Pair(
     *         "<callable-name>",
     *         KrpcCallableSerializers(
     *             parameters = listOf<KSerializer<Any?>?>(<serializer-instance-or-null>, ...), // or emptyList()
     *             returnType = <serializer-instance-or-null>,
     *         ),
     *     ),
     *     ...
     * )
     *
     * // when none:
     * override val serializers: Map<String, KrpcCallableSerializers> = emptyMap()
     * ```
     *
     * Where:
     *  - `<serializer-instance-or-null>` - for a type with `@Serializable(with = ...)`,
     *  the object itself or a call to the no-arg primary constructor. Else `null`.
     *  - `parameters` has one element for each parameter of the callable, in the same order.
     */
    private fun IrClass.generateSerializersProperty() {
        val interfaceProperty = ctx.properties.krpcServiceDescriptorSerializers
        val keyType = ctx.irBuiltIns.stringType
        val valueType = ctx.krpcCallableSerializers.defaultType
        val mapType = ctx.irBuiltIns.mapClass.typeWith(keyType, valueType)

        addProperty {
            name = Name.identifier(KrpcDescriptor.SERIALIZERS)
            visibility = DescriptorVisibilities.PUBLIC
            modality = Modality.FINAL
        }.apply {
            overriddenSymbols = listOf(interfaceProperty)

            addBackingField {
                visibility = DescriptorVisibilities.PRIVATE
                type = mapType
                isFinal = true
            }.apply {
                initializer = factory.createExpressionBody(
                    irMapOf(
                        keyType = keyType,
                        valueType = valueType,
                        elements = declaration.methods.mapNotNull { method ->
                            irCallableSerializersOrNull(method)?.let { stringConst(method.name) to it }
                        },
                    )
                )
            }

            addDefaultGetter(this@generateSerializersProperty, ctx.irBuiltIns) {
                visibility = DescriptorVisibilities.PUBLIC
                overriddenSymbols = listOf(interfaceProperty.owner.getterOrFail.symbol)
            }
        }
    }

    private fun irCallableSerializersOrNull(method: ServiceDeclaration.Method): IrExpression? {
        val parameterSerializerTypes = method.arguments.map { it.type.customSerializerClassTypeOrNull() }
        val returnTypeSerializerType = method.function.returnType.unwrapFlow().customSerializerClassTypeOrNull()

        if (parameterSerializerTypes.all { it == null } && returnTypeSerializerType == null) {
            return null
        }

        val serializerType = ctx.kSerializerAnyNullable(declaration.stubClass.file).makeNullable()

        return IrConstructorCallImpl(
            startOffset = UNDEFINED_OFFSET,
            endOffset = UNDEFINED_OFFSET,
            type = ctx.krpcCallableSerializers.defaultType,
            symbol = ctx.krpcCallableSerializers.constructors.single(),
            typeArgumentsCount = 0,
            constructorTypeArgumentsCount = 0,
        ).apply {
            arguments {
                values {
                    +irListOf(
                        valueType = serializerType,
                        elements = parameterSerializerTypes.map { it.irCreateInstanceOrNull(serializerType) },
                    )
                    +returnTypeSerializerType.irCreateInstanceOrNull(serializerType)
                }
            }
        }
    }

    private fun IrType.customSerializerClassTypeOrNull(): IrType? {
        val annotation = annotations.lastOrNull { it.type.isSerializableAnnotation() }
            ?: return null

        val reference = annotation.arguments.singleOrNull() as? IrClassReference
            ?: error("Expected single not null value parameter of KSerializer::class for @Serializable annotation on type '${dumpKotlinLike()}'")

        return reference.classType
    }

    private fun IrType?.irCreateInstanceOrNull(serializerType: IrType): IrExpression {
        return this?.irCreateInstance() ?: nullConst(serializerType)
    }

    private fun IrType.irCreateInstance(): IrExpression {
        val classSymbol =
            classOrNull ?: error("Expected class type for type to create instance '${dumpKotlinLike()}'")

        return if (classSymbol.owner.isObject) {
            IrGetObjectValueImpl(
                startOffset = UNDEFINED_OFFSET,
                endOffset = UNDEFINED_OFFSET,
                type = this,
                symbol = classSymbol,
            )
        } else {
            val constructor = classSymbol.owner.primaryConstructor
                ?: error("Expected primary constructor for a serializer '${dumpKotlinLike()}'")

            if (constructor.parameters.isNotEmpty()) {
                error(
                    "Primary constructor for a serializer '${dumpKotlinLike()}' can't have parameters: " +
                        constructor.parameters.joinToString { it.dumpKotlinLike() }
                )
            }

            IrConstructorCallImpl(
                startOffset = UNDEFINED_OFFSET,
                endOffset = UNDEFINED_OFFSET,
                type = this,
                symbol = constructor.symbol,
                typeArgumentsCount = constructor.typeParameters.size,
                constructorTypeArgumentsCount = constructor.typeParameters.size,
            ).apply {
                arguments {
                    types {
                        repeat(classSymbol.owner.typeParameters.size) {
                            +ctx.anyNullable
                        }
                    }
                }
            }
        }
    }

    private fun IrType.isSerializableAnnotation(): Boolean =
        classOrNull?.owner?.classId == RpcClassId.serializableAnnotation
}
