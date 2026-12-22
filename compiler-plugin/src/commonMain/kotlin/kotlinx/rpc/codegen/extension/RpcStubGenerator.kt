/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.codegen.extension

import kotlinx.rpc.codegen.common.RpcClassId
import kotlinx.rpc.codegen.common.RpcNames
import org.jetbrains.kotlin.cli.common.messages.MessageCollector
import org.jetbrains.kotlin.descriptors.DescriptorVisibilities
import org.jetbrains.kotlin.descriptors.DescriptorVisibility
import org.jetbrains.kotlin.descriptors.Modality
import org.jetbrains.kotlin.ir.UNDEFINED_OFFSET
import org.jetbrains.kotlin.ir.builders.IrBlockBodyBuilder
import org.jetbrains.kotlin.ir.builders.IrBuilderWithScope
import org.jetbrains.kotlin.ir.builders.declarations.addBackingField
import org.jetbrains.kotlin.ir.builders.declarations.addConstructor
import org.jetbrains.kotlin.ir.builders.declarations.addFunction
import org.jetbrains.kotlin.ir.builders.declarations.addGetter
import org.jetbrains.kotlin.ir.builders.declarations.addProperty
import org.jetbrains.kotlin.ir.builders.declarations.addValueParameter
import org.jetbrains.kotlin.ir.builders.declarations.buildFun
import org.jetbrains.kotlin.ir.builders.irAnnotation
import org.jetbrains.kotlin.ir.builders.irAs
import org.jetbrains.kotlin.ir.builders.irBlockBody
import org.jetbrains.kotlin.ir.builders.irCall
import org.jetbrains.kotlin.ir.builders.irCallConstructor
import org.jetbrains.kotlin.ir.builders.irGet
import org.jetbrains.kotlin.ir.builders.irGetField
import org.jetbrains.kotlin.ir.builders.irReturn
import org.jetbrains.kotlin.ir.declarations.IrAnnotationContainer
import org.jetbrains.kotlin.ir.declarations.IrClass
import org.jetbrains.kotlin.ir.declarations.IrDeclarationOrigin
import org.jetbrains.kotlin.ir.declarations.IrFile
import org.jetbrains.kotlin.ir.declarations.IrFunction
import org.jetbrains.kotlin.ir.declarations.IrProperty
import org.jetbrains.kotlin.ir.declarations.IrSimpleFunction
import org.jetbrains.kotlin.ir.declarations.IrValueParameter
import org.jetbrains.kotlin.ir.declarations.createExpressionBody
import org.jetbrains.kotlin.ir.expressions.IrCall
import org.jetbrains.kotlin.ir.expressions.IrClassReference
import org.jetbrains.kotlin.ir.expressions.IrExpression
import org.jetbrains.kotlin.ir.expressions.IrStatementOrigin
import org.jetbrains.kotlin.ir.expressions.IrTypeOperator
import org.jetbrains.kotlin.ir.expressions.impl.IrCallImpl
import org.jetbrains.kotlin.ir.expressions.impl.IrClassReferenceImpl
import org.jetbrains.kotlin.ir.expressions.impl.IrConstImpl
import org.jetbrains.kotlin.ir.expressions.impl.IrConstructorCallImpl
import org.jetbrains.kotlin.ir.expressions.impl.IrFunctionExpressionImpl
import org.jetbrains.kotlin.ir.expressions.impl.IrGetObjectValueImpl
import org.jetbrains.kotlin.ir.expressions.impl.IrGetValueImpl
import org.jetbrains.kotlin.ir.expressions.impl.IrTypeOperatorCallImpl
import org.jetbrains.kotlin.ir.expressions.impl.IrVarargImpl
import org.jetbrains.kotlin.ir.expressions.putClassTypeArgument
import org.jetbrains.kotlin.ir.symbols.IrClassSymbol
import org.jetbrains.kotlin.ir.symbols.IrPropertySymbol
import org.jetbrains.kotlin.ir.symbols.IrTypeParameterSymbol
import org.jetbrains.kotlin.ir.symbols.IrValueSymbol
import org.jetbrains.kotlin.ir.types.IrSimpleType
import org.jetbrains.kotlin.ir.types.IrType
import org.jetbrains.kotlin.ir.types.classOrNull
import org.jetbrains.kotlin.ir.types.defaultType
import org.jetbrains.kotlin.ir.types.typeOrFail
import org.jetbrains.kotlin.ir.types.typeWith
import org.jetbrains.kotlin.ir.util.companionObject
import org.jetbrains.kotlin.ir.util.constructors
import org.jetbrains.kotlin.ir.util.copyTo
import org.jetbrains.kotlin.ir.util.copyTypeParametersFrom
import org.jetbrains.kotlin.ir.util.createDispatchReceiverParameterWithClassParent
import org.jetbrains.kotlin.ir.util.defaultType
import org.jetbrains.kotlin.ir.util.file
import org.jetbrains.kotlin.ir.util.functions
import org.jetbrains.kotlin.ir.util.getAnnotation
import org.jetbrains.kotlin.ir.util.getSimpleFunction
import org.jetbrains.kotlin.ir.util.parentAsClass
import org.jetbrains.kotlin.ir.util.properties
import org.jetbrains.kotlin.ir.util.isNullable
import org.jetbrains.kotlin.ir.util.substitute
import org.jetbrains.kotlin.name.Name
import org.jetbrains.kotlin.name.SpecialNames
import org.jetbrains.kotlin.types.Variance
import org.jetbrains.kotlin.util.OperatorNameConventions
import org.jetbrains.kotlin.utils.memoryOptimizedMap
import kotlin.properties.Delegates

internal object Stub {
    const val CALLER = "__rpc_caller"
    const val STUB_ID = "__rpc_stub_id"
}

internal object Factory {
    const val CREATE = "create"
}

internal object Descriptor {
    const val METHODS = "methods"

    // the kotlin class name
    const val FQ_NAME = "fqName"
    const val SIMPLE_NAME = "simpleName"
}

/**
 * Generates the RPC code of one service interface into the declarations that FIR adds to it:
 *
 * - The stub class `$rpcServiceStub`. It implements the service interface and sends each call to the caller.
 * - The companion object of the stub class. It is the descriptor and the factory of the service.
 * - The `@WithServiceCompanion` annotation on the service interface. It points to the companion object.
 *
 * ```kotlin
 * @WithServiceCompanion(MyService.`$rpcServiceStub`.Companion::class)
 * @MyRpc // has @RpcMeta(MyProtocol::class)
 * interface MyService : RpcService<MyProtocol, MyService> {
 *     suspend fun hello(name: String): String
 *     fun stream(): Flow<String>
 *
 *     class `$rpcServiceStub`<T>(private val __rpc_stub_id: Long, private val __rpc_caller: T) : MyService
 *         where T : RpcUnaryResponseCaller<MyProtocol>, T : RpcFlowResponseCaller<MyProtocol> {
 *
 *         override suspend fun hello(name: String): String = __rpc_caller.callWithUnaryResponse(RpcCall(...))
 *         override fun stream(): Flow<String> = __rpc_caller.callWithFlowResponse(RpcCall(...))
 *
 *         companion object :
 *             RpcServiceDescriptor<MyProtocol, MyService>,
 *             RpcServiceStubFactory.EitherResponse<MyProtocol, MyService> {
 *
 *             override val simpleName = "MyService"
 *             override val fqName = "my.pkg.MyService"
 *             override val methods = mapOf(...)
 *
 *             override fun <Caller> create(serviceId: Long, caller: Caller): MyService = `$rpcServiceStub`(serviceId, caller)
 *         }
 *     }
 * }
 * ```
 */
internal open class RpcStubGenerator(
    protected val declaration: ServiceDeclaration,
    protected val ctx: RpcIrContext,
    @Suppress("unused")
    private val logger: MessageCollector,
) {
    protected var stubClass: IrClass by Delegates.notNull()

    protected var stubClassThisReceiver: IrValueParameter by Delegates.notNull()

    protected val protocolType: IrType by lazy {
        declaration.service.annotations.firstNotNullOfOrNull { annotation ->
            val annotationClass = annotation.symbol.owner.parentAsClass

            val rpcMeta = annotationClass.getAnnotation(RpcClassId.rpcMetaAnnotation.asSingleFqName())
                ?: return@firstNotNullOfOrNull null

            val protocolClass = rpcMeta.valueArgumentByName(RpcNames.RPC_META_PROTOCOL_CLASS) as? IrClassReference
                ?: return@firstNotNullOfOrNull null

            protocolClass.classType
        } ?: error("No RPC meta annotation found on ${declaration.service.symbol}")
    }

    /**
     * An additional supertype of the companion object, for example the descriptor type of the protocol.
     */
    protected open fun getAdditionalCompanionObjectSuperType(): IrType? = null

    /**
     * Generate additional descriptor content.
     */
    protected open fun IrClass.generateAdditionalDescriptorContent() {}

    fun generate() {
        generateStubClass()

        addWithServiceCompanionAnnotation()
    }

    private fun generateStubClass() {
        declaration.stubClass.apply {
            declarations.removeAll { it !is IrClass } // preserve the companion object and method classes
            annotations = emptyList()

            stubClass = this
            stubClassThisReceiver = thisReceiver
                ?: error("Declared stub class must have thisReceiver: ${stubClass.name.asString()}")

            superTypes = listOf(declaration.serviceType)

            generateStubConstructor()
            generateStubContent()
        }
    }

    private var callerValueParameter: IrValueParameter by Delegates.notNull()
    private var stubIdValueParameter: IrValueParameter by Delegates.notNull()

    /**
     * Constructor of a stub service:
     *
     * ```kotlin
     * class `$rpcServiceStub`<Caller>(private val __rpc_stub_id: Long, private val __rpc_caller: Caller) : MyService
     * ```
     */
    private fun IrClass.generateStubConstructor() {
        addConstructor {
            name = this@generateStubConstructor.name
            isPrimary = true
        }.apply {
            stubIdValueParameter = addValueParameter {
                name = Name.identifier(Stub.STUB_ID)
                type = ctx.irBuiltIns.longType
            }

            callerValueParameter = addValueParameter {
                name = Name.identifier(Stub.CALLER)
                type = declaration.stubClass.typeParameters[0].defaultType
            }

            addDefaultConstructor(ctx.pluginContext, this)
        }
    }

    private fun IrClass.generateStubContent() {
        generateProperties()

        generateMethods()

        generateCompanionObject()

        addServicePropertyOverrides()

        addAnyOverrides(declaration.service)
    }

    /**
     * Fake overrides of the `descriptor` and `factory` properties in the stub class.
     * The stub class inherits the getters that [RpcIrServiceProcessor] implements in the service interface.
     *
     * ```kotlin
     * class `$rpcServiceStub`<T>(...) : MyService {
     *     override val descriptor: RpcServiceDescriptor<MyProtocol, MyService>
     *     override val factory: RpcServiceStubFactory<MyProtocol, MyService>
     * }
     * ```
     */
    private fun IrClass.addServicePropertyOverrides() {
        setOf(
            RpcNames.SERVICE_DESCRIPTOR_PROPERTY_NAME,
            RpcNames.SERVICE_FACTORY_PROPERTY_NAME,
        ).forEach { propertyName ->
            val interfaceProperty = declaration.service.properties.singleOrNull {
                it.name == propertyName && !it.isFakeOverride
            } ?: error(
                "Expected a generated '$propertyName' property " +
                    "in ${declaration.service.name.asString()}"
            )

            val interfaceGetter = interfaceProperty.getterOrFail

            addProperty {
                name = propertyName
                visibility = DescriptorVisibilities.PUBLIC
                modality = Modality.OPEN
                origin = IrDeclarationOrigin.FAKE_OVERRIDE

                isFakeOverride = true
            }.apply {
                overriddenSymbols += interfaceProperty.symbol

                addGetter {
                    visibility = DescriptorVisibilities.PUBLIC
                    modality = Modality.OPEN
                    origin = IrDeclarationOrigin.FAKE_OVERRIDE

                    isFakeOverride = true
                    returnType = interfaceGetter.returnType
                }.apply {
                    overriddenSymbols += interfaceGetter.symbol

                    addDispatchReceiver(stubClassThisReceiver.copyTo(
                            this@apply,
                            origin = IrDeclarationOrigin.DEFINED,
                            type = stubClassThisReceiver.type
                    ))
                }
            }
        }
    }

    private fun IrClass.generateProperties() {
        stubIdProperty()

        callerProperty()
    }

    private var stubIdProperty: IrProperty by Delegates.notNull()

    /**
     * __rpc_stub_id property from the constructor
     *
     * ```kotlin
     * class `$rpcServiceStub`<Caller>(private val __rpc_stub_id: Long, private val __rpc_caller: Caller) : MyService
     * ```
     */
    private fun IrClass.stubIdProperty() {
        stubIdProperty = addConstructorProperty(Stub.STUB_ID, ctx.irBuiltIns.longType, stubIdValueParameter)
    }

    private var callerProperty: IrProperty by Delegates.notNull()

    /**
     * __rpc_caller property from the constructor
     *
     * ```kotlin
     * class `$rpcServiceStub`<T>(private val __rpc_stub_id: Long, private val __rpc_caller: T) : MyService
     *     where T : RpcUnaryResponseCaller<Protocol>, T : RpcFlowResponseCaller<Protocol> // bounds depend on methods
     * ```
     */
    private fun IrClass.callerProperty() {
        callerProperty = addConstructorProperty(
            Stub.CALLER,
            callerValueParameter.type,
            callerValueParameter
        )
    }

    private fun IrClass.addConstructorProperty(
        propertyName: String,
        propertyType: IrType,
        valueParameter: IrValueParameter,
        propertyVisibility: DescriptorVisibility = DescriptorVisibilities.PRIVATE,
    ): IrProperty {
        return addConstructorProperty(Name.identifier(propertyName), propertyType, valueParameter, propertyVisibility)
    }

    private fun IrClass.addConstructorProperty(
        propertyName: Name,
        propertyType: IrType,
        valueParameter: IrValueParameter,
        propertyVisibility: DescriptorVisibility = DescriptorVisibilities.PRIVATE,
    ): IrProperty {
        return addProperty {
            name = propertyName
            visibility = propertyVisibility
        }.apply {
            val field = addBackingField {
                visibility = DescriptorVisibilities.PRIVATE
                type = propertyType
                isFinal = true
            }.apply {
                initializer = factory.createExpressionBody(
                    IrGetValueImpl(
                        startOffset = UNDEFINED_OFFSET,
                        endOffset = UNDEFINED_OFFSET,
                        type = valueParameter.type,
                        symbol = valueParameter.symbol,
                        origin = IrStatementOrigin.INITIALIZE_PROPERTY_FROM_PARAMETER,
                    )
                )
            }

            // Can't use addDefaultGetter: class is generic (`$rpcServiceStub<T>`) and helper function is buggy
            addGetter {
                origin = IrDeclarationOrigin.DEFAULT_PROPERTY_ACCESSOR
                visibility = propertyVisibility
                returnType = propertyType
            }.apply {
                val receiver = createDispatchReceiverParameterWithClassParent(declarationOrigin = IrDeclarationOrigin.DEFINED).also {
                    addDispatchReceiver(it)
                }

                body = irBuilder(ctx.pluginContext, symbol).irBlockBody {
                    +irReturn(irGetField(irGet(receiver), field))
                }
            }
        }
    }

    private fun IrClass.generateMethods() {
        declaration.methods.forEach {
            generateRpcMethod(it)
        }
    }

    /**
     * RPC Methods generation
     *
     * All method classes MUST be already generated, so this plugin can use them.
     *
     * ```kotlin
     * final override suspend fun <method-name>(<method-args>): <return-type> {
     *     return __rpc_caller.callWithUnaryResponse(RpcCall(
     *         descriptor = Companion,
     *         callableName = "<method-name>",
     *         arguments = listOf(<method-args>),
     *         serviceId = __rpc_stub_id,
     *     ))
     * }
     * ```
     *
     * Where:
     *  - `<method-name>` - the name of the RPC method
     *  - `<method-args>` - the arguments for the method
     *  - `<return-type>` - the return type of the method
     */
    private fun IrClass.generateRpcMethod(method: ServiceDeclaration.Method) {
        addFunction {
            name = method.function.name
            visibility = method.function.visibility
            returnType = method.function.returnType
            modality = Modality.OPEN

            isSuspend = method.function.isSuspend
        }.apply {
            val functionThisReceiver = stubClassThisReceiver.copyTo(
                this@apply,
                origin = IrDeclarationOrigin.DEFINED,
                type = stubClassThisReceiver.type
            ).also {
                addDispatchReceiver(it)
            }

            val arguments = method.arguments.memoryOptimizedMap { arg ->
                addValueParameter {
                    name = arg.value.name
                    type = arg.type
                }
            }

            overriddenSymbols = listOf(method.function.symbol)

            body = irBuilder(ctx.pluginContext, symbol).irBlockBody {
                if (method.function.isNonSuspendingWithFlowReturn(declaration.stubClass.file)) {
                    +irReturn(
                        irRpcMethodCall(
                            method = method,
                            functionThisReceiver = functionThisReceiver,
                            arguments = arguments,
                        )
                    )

                    return@irBlockBody
                }

                val call = irRpcMethodCall(
                    method = method,
                    functionThisReceiver = functionThisReceiver,
                    arguments = arguments,
                )

                if (method.function.returnType == ctx.irBuiltIns.unitType) {
                    +call
                } else {
                    +irReturn(call)
                }
            }
        }
    }

    /**
     * Part of [generateRpcMethod] that generates next call:
     *
     * ```kotlin
     * __rpc_caller.callWith{Unary|Flow}Response<MyService, R | E>(RpcCall<Protocol, MyService>(
     *     descriptor = Companion,
     *     callableName = "<method-name>",
     *     arguments = listOf(<method-arg-0>, ...),
     *     serviceId = __rpc_stub_id,
     * ))
     * ```
     */
    private fun IrBlockBodyBuilder.irRpcMethodCall(
        method: ServiceDeclaration.Method,
        functionThisReceiver: IrValueParameter,
        arguments: List<IrValueParameter>,
    ): IrCall {
        val calleeFunction = if (method.function.isNonSuspendingWithFlowReturn(declaration.stubClass.file)) {
            ctx.functions.rpcFlowResponseCallerCall.symbol
        } else {
            ctx.functions.rpcUnaryResponseCallerCall.symbol
        }

        val call = irCall(
            callee = calleeFunction,
            type = method.function.returnType,
            typeArgumentsCount = 2,
        ).apply {
            val rpcCallConstructor = irCallConstructor(
                callee = ctx.rpcCall.constructors.single(),
                typeArguments = listOf(protocolType, declaration.serviceType),
            ).apply {
                type = ctx.rpcCall.typeWith(protocolType, declaration.serviceType)

                arguments {
                    values {
                        +irGetDescriptor()

                        +stringConst(method.function.name.asString())

                        +irListOf(ctx.anyNullable, arguments.memoryOptimizedMap { irGet(it) })

                        +irCallProperty(
                            clazz = stubClass,
                            property = stubIdProperty,
                            symbol = functionThisReceiver.symbol,
                        )
                    }
                }
            }

            arguments {
                dispatchReceiver = irCallProperty(
                    clazz = stubClass,
                    property = callerProperty,
                    symbol = functionThisReceiver.symbol,
                )

                types {
                    +declaration.serviceType
                    +method.function.returnType.unwrapFlow()
                }

                values {
                    +rpcCallConstructor
                }
            }
        }

        return call
    }

    private fun irGetDescriptor(): IrExpression {
        val companion = stubClass.companionObject()
            ?: error("Expected companion object in ${stubClass.name}")

        return IrGetObjectValueImpl(
            startOffset = UNDEFINED_OFFSET,
            endOffset = UNDEFINED_OFFSET,
            type = companion.symbol.defaultType,
            symbol = companion.symbol,
        )
    }

    private fun irCallProperty(
        clazz: IrClass,
        property: IrProperty,
        type: IrType? = null,
        symbol: IrValueSymbol? = null,
    ): IrCall {
        return irCallProperty(
            receiver = IrGetValueImpl(
                startOffset = UNDEFINED_OFFSET,
                endOffset = UNDEFINED_OFFSET,
                type = type ?: clazz.defaultType,
                symbol = symbol
                    ?: clazz.thisReceiver?.symbol
                    ?: error("Expected thisReceiver for ${clazz.name.asString()}"),
            ),
            property = property,
        )
    }

    protected fun irCallProperty(receiver: IrExpression, property: IrProperty): IrCall {
        val getter = property.getterOrFail

        return IrCallImpl(
            startOffset = UNDEFINED_OFFSET,
            endOffset = UNDEFINED_OFFSET,
            type = getter.returnType,
            symbol = getter.symbol,
            origin = IrStatementOrigin.GET_PROPERTY,
            typeArgumentsCount = getter.typeParameters.size,
        ).apply {
            arguments {
                dispatchReceiver = receiver
            }
        }
    }

    protected var stubCompanionObject: IrClassSymbol by Delegates.notNull()
    protected var stubCompanionObjectThisReceiver: IrValueParameter by Delegates.notNull()

    /**
     * Companion object for the RPC service stub.
     * The empty object should already be generated
     *
     * ```kotlin
     *  companion object : RpcServiceDescriptor<MyProtocol, MyService>
     * ```
     */
    private fun IrClass.generateCompanionObject() {
        companionObject()?.apply {
            // clearing previous declarations, as they may break with the ones added here
            declarations.clear()

            stubCompanionObject = symbol
            stubCompanionObjectThisReceiver = thisReceiver
                ?: error("Stub companion object expected to have thisReceiver: ${name.asString()}")

            superTypes = listOfNotNull(
                ctx.rpcServiceDescriptor.typeWith(protocolType, declaration.serviceType),
                getAdditionalCompanionObjectSuperType(),
            ) + factoryTypes().map { it.typeWith(protocolType, declaration.serviceType) }

            generateCompanionObjectConstructor(ctx.pluginContext)

            generateCompanionObjectContent()

            generateAdditionalDescriptorContent()

            addAnyOverrides(ctx.rpcServiceDescriptor.owner)
        } ?: error("Expected companion object to be present")
    }

    private fun IrClass.generateCompanionObjectContent() {
        generateSimpleName()

        generateFqName()

        generateInvokers()

        generateMethodsProperty()

        factoryTypes().forEach { generateCreateFunction(it) }
    }

    /**
     * The `create` function of [factoryType], a subtype of `RpcServiceStubFactory` from [factoryTypes].
     *
     * For `RpcServiceStubFactory.EitherResponse`:
     * ```kotlin
     * override fun <Caller> create(serviceId: Long, caller: Caller): MyService
     *     where Caller : RpcFlowResponseCaller<MyProtocol>, Caller : RpcUnaryResponseCaller<MyProtocol> {
     *     return `$rpcServiceStub`<Caller>(serviceId, caller)
     * }
     * ```
     *
     * For `RpcServiceStubFactory.UnaryResponse` or `RpcServiceStubFactory.FlowResponse`:
     * ```kotlin
     * override fun create(serviceId: Long, caller: Rpc(Unary/Flow)ResponseCaller<MyProtocol>): MyService {
     *     return `$rpcServiceStub`<Rpc(Unary/Flow)ResponseCaller<MyProtocol>>(serviceId, caller)
     * }
     * ```
     */
    private fun IrClass.generateCreateFunction(factoryType: IrClassSymbol) {
        val overriddenCreate = factoryType.getSimpleFunction(Factory.CREATE)?.owner
            ?: error("Expected '${Factory.CREATE}' function in ${factoryType.owner.name.asString()}")

        addFunction {
            name = Name.identifier(Factory.CREATE)
            visibility = DescriptorVisibilities.PUBLIC
            modality = Modality.OPEN
            returnType = declaration.serviceType
        }.apply {
            overriddenSymbols = listOf(overriddenCreate.symbol)

            addDispatchReceiver(stubCompanionObjectThisReceiver.copyTo(this@apply, origin = IrDeclarationOrigin.DEFINED))

            copyTypeParametersFrom(overriddenCreate)

            val substitution: Map<IrTypeParameterSymbol, IrType> =
                overriddenCreate.parentAsClass.typeParameters.map { it.symbol }
                    .zip(listOf(protocolType, declaration.serviceType)).toMap() +
                    overriddenCreate.typeParameters.map { it.symbol }.zip(typeParameters.map { it.defaultType })

            typeParameters.forEach { tp ->
                tp.superTypes = tp.superTypes.map { it.substitute(substitution) }
            }

            val (serviceId, caller) = overriddenCreate.regularParameters().map { param ->
                addValueParameter {
                    name = param.name
                    type = param.type.substitute(substitution)
                }
            }

            body = irBuilder(ctx.pluginContext, symbol).irBlockBody {
                +irReturn(
                    irCallConstructor(
                        callee = stubClass.constructors.single().symbol,
                        typeArguments = listOf(caller.type),
                    ).apply {
                        type = stubClass.typeWith(caller.type)
                        arguments {
                            values {
                                +irGet(serviceId)
                                +irGet(caller)
                            }
                        }
                    }
                )
            }
        }
    }

    /**
     * `simpleName` property of the descriptor.
     *
     * ```kotlin
     * override val simpleName = "MyService"
     * ```
     */
    private fun IrClass.generateSimpleName() {
        generateStringOverriddenProperty(
            propertyName = Descriptor.SIMPLE_NAME,
            propertySymbol = ctx.properties.rpcServiceDescriptorSimpleName,
            value = declaration.simpleName,
        )
    }

    /**
     * `fqName` property of the descriptor.
     *
     * ```kotlin
     * override val fqName = "my.pkg.MyService"
     * ```
     */
    private fun IrClass.generateFqName() {
        generateStringOverriddenProperty(
            propertyName = Descriptor.FQ_NAME,
            propertySymbol = ctx.properties.rpcServiceDescriptorFqName,
            value = declaration.fqName,
        )
    }

    private val invokers = mutableMapOf<String, IrProperty>()

    private fun IrClass.generateInvokers() {
        declaration.methods.forEach { method ->
            generateInvoker(method)
        }
    }

    /**
     * Generates an invoker (`RpcInvoker`) for this method.
     *
     * For suspend methods:
     * ```kotlin
     * private val <method-name>Invoker = RpcInvoker.UnaryResponse<MyProtocol, MyService> {
     *     service: MyService, arguments: List<Any?> ->
     *
     *     service.<method-name>(arguments[0] as<?> <argument-type-1>, ...)
     * }
     * ```
     *
     * For flow methods:
     * ```kotlin
     * private val <method-name>Invoker = RpcInvoker.FlowResponse<MyProtocol, MyService> {
     *     service: MyService, arguments: List<Any?> ->
     *
     *     service.<method-name>(arguments[0] as<?> <argument-type-1>, ...)
     * }
     * ```
     *
     * Difference is:
     * - for RpcInvoker.UnaryResponse the lambda is `suspend` and returns Any?
     * - for RpcInvoker.FlowResponse the lambda is not `suspend` and returns Flow<Any?>
     *
     * Where:
     *  - `<method-name>` - the name of the method
     *  - <argument-type-k> - type of the kth argument
     */
    private fun IrClass.generateInvoker(method: ServiceDeclaration.Method) {
        invokers[method.name] = addProperty {
            name = Name.identifier("${method.name}Invoker")
            visibility = DescriptorVisibilities.PRIVATE
        }.apply {
            val returnsFlow = !method.function.isSuspend

            val propertyType = when {
                returnsFlow -> ctx.rpcInvokerFlowResponse.typeWith(
                    protocolType,
                    declaration.serviceType
                )
                else -> ctx.rpcInvokerUnaryResponse.typeWith(
                    protocolType,
                    declaration.serviceType
                )
            }

            val resultType = when {
                returnsFlow -> ctx.flow(declaration.stubClass.file).typeWith(ctx.anyNullable)
                else -> ctx.anyNullable
            }

            addBackingField {
                visibility = DescriptorVisibilities.PRIVATE
                type = propertyType
                isFinal = true
            }.apply backingField@{
                val functionLambda = factory.buildFun {
                    origin = IrDeclarationOrigin.LOCAL_FUNCTION_FOR_LAMBDA
                    name = SpecialNames.ANONYMOUS
                    visibility = DescriptorVisibilities.LOCAL
                    modality = Modality.FINAL
                    returnType = resultType
                    if (!returnsFlow) {
                        isSuspend = true
                    }
                }.apply {
                    parent = this@backingField

                    val serviceParameter = addValueParameter {
                        name = Name.identifier("service")
                        type = declaration.serviceType
                    }

                    val argumentsParameter = addValueParameter {
                        name = Name.identifier("arguments")
                        type = ctx.listOfAnyNullable
                    }

                    body = irBuilder(ctx.pluginContext, symbol).irBlockBody {
                        val call = irCall(method.function).apply {
                            arguments {
                                dispatchReceiver = irGet(serviceParameter)

                                values {
                                    method.arguments.forEachIndexed { argIndex, arg ->
                                        val argument = irCall(
                                            callee = ctx.functions.listGet.symbol,
                                            type = ctx.anyNullable,
                                        ).apply {
                                            origin = IrStatementOrigin.GET_ARRAY_ELEMENT

                                            arguments {
                                                dispatchReceiver = irGet(argumentsParameter)

                                                values {
                                                    +intConst(argIndex)
                                                }
                                            }
                                        }

                                        if (arg.type.isNullable()) {
                                            +irSafeAs(argument, arg.type)
                                        } else {
                                            +irAs(argument, arg.type)
                                        }
                                    }
                                }
                            }
                        }

                        +irReturn(call)
                    }
                }

                val lambdaType = when {
                    returnsFlow -> ctx.irBuiltIns.functionN(2).typeWith(
                        declaration.serviceType, // service
                        ctx.listOfAnyNullable, // data
                        resultType, // returnType
                    )

                    else -> ctx.irBuiltIns.suspendFunctionN(2).typeWith(
                        declaration.serviceType, // service
                        ctx.listOfAnyNullable, // data
                        resultType, // returnType
                    )
                }

                val lambda = IrFunctionExpressionImpl(
                    startOffset = UNDEFINED_OFFSET,
                    endOffset = UNDEFINED_OFFSET,
                    type = lambdaType,
                    origin = IrStatementOrigin.LAMBDA,
                    function = functionLambda,
                )

                initializer = factory.createExpressionBody(
                    IrTypeOperatorCallImpl(
                        startOffset = UNDEFINED_OFFSET,
                        endOffset = UNDEFINED_OFFSET,
                        type = propertyType,
                        operator = IrTypeOperator.SAM_CONVERSION,
                        typeOperand = propertyType,
                        argument = lambda,
                    )
                )
            }

            addDefaultGetter(this@generateInvoker, ctx.irBuiltIns) {
                visibility = DescriptorVisibilities.PRIVATE
            }
        }
    }

    /**
     * The `methods` property of the descriptor.
     * It maps the name of each service function to its `RpcMethodDescriptor`.
     *
     * ```kotlin
     *  override val methods: Map<String, RpcMethodDescriptor<MyProtocol, MyService>> = mapOf(
     *      Pair("<method-name-1>", RpcMethodDescriptorDefault(...)),
     *      ...
     *      Pair("<method-name-n>", RpcMethodDescriptorDefault(...)),
     *  )
     *
     *  // when n=0:
     *  override val methods: Map<String, RpcMethodDescriptor<MyProtocol, MyService>> = emptyMap()
     * ```
     *
     * Where:
     *  - `<method-name-k>` - the name of the k-th function of the service
     */
    private fun IrClass.generateMethodsProperty() {
        val interfaceProperty = ctx.properties.rpcServiceDescriptorMethods

        generateMapProperty(
            propertyName = Descriptor.METHODS,
            values = declaration.methods.memoryOptimizedMap { method ->
                stringConst(method.name) to irRpcMethodDescriptor(method)
            },
            valueType = ctx.rpcMethodDescriptor.typeWith(
                protocolType,
                declaration.serviceType
            ),
            addDefaultGetter = false,
        ).apply {
            // The property must be PUBLIC to match the interface declaration.
            // On Kotlin/Native, a PRIVATE property with a PUBLIC getter does not get
            // a proper itable entry, causing a segfault on interface dispatch (KRPC-560).
            visibility = DescriptorVisibilities.PUBLIC
            overriddenSymbols = listOf(interfaceProperty)

            addDefaultGetter(this@generateMethodsProperty, ctx.irBuiltIns) {
                visibility = DescriptorVisibilities.PUBLIC
                overriddenSymbols = listOf(interfaceProperty.owner.getterOrFail.symbol)
            }
        }
    }

    /**
     * A call to constructor of the RpcMethodDescriptorDefault.
     *
     * ```kotlin
     * RpcMethodDescriptorDefault<MyProtocol, MyService>(
     *     name = "<method-name>",
     *     returnType = RpcCall(typeOf<<method-return-type>>()),
     *     invoker = <method-invoker>,
     *     parameters = listOf( // or emptyList()
     *         RpcParameter(
     *             "<method-parameter-name-1>",
     *             RpcCall(typeOf<<method-parameter-type-1>>(), <method-parameter-type-1>.annotations),
     *             <method-parameter-1-annotations-list>,
     *         ),
     *         ...
     *     ),
     * )
     *```
     *
     * Where:
     *  - `<method-name>` - the name of the method (field)
     *  - `<method-data-type>` - a method class for a method and `FieldDataObject` for fields
     *  - `<method-return-type>` - the return type for the method and the field type for a field.
     *  For a non-suspending flow the return type is its element type
     *  - `<method-invoker>` - an invoker, previously generated by [generateInvokers]
     *  - `<method-parameter-name-k>` - if a method, its k-th parameter name
     *  - `<method-parameter-type-k>` - if a method, its k-th parameter type
     */
    private fun irRpcMethodDescriptor(irRpcMethod: ServiceDeclaration.Method): IrExpression {
        return IrConstructorCallImpl(
            startOffset = UNDEFINED_OFFSET,
            endOffset = UNDEFINED_OFFSET,
            type = ctx.rpcMethodDescriptor.typeWith(
                protocolType,
                declaration.serviceType
            ),
            symbol = ctx.rpcMethodDescriptorDefault.constructors.single(),
            typeArgumentsCount = 2,
            constructorTypeArgumentsCount = 0
        ).apply {
            putClassTypeArgument(0, protocolType)
            putClassTypeArgument(1, declaration.serviceType)

            val invoker = invokers[irRpcMethod.name]
                ?: error("Expected invoker for ${irRpcMethod.name} in ${declaration.service.name}")

            val parameters = irRpcMethod.arguments.memoryOptimizedMap { parameter ->
                IrConstructorCallImpl(
                    startOffset = UNDEFINED_OFFSET,
                    endOffset = UNDEFINED_OFFSET,
                    type = ctx.rpcParameter.defaultType,
                    symbol = ctx.rpcParameterDefault.constructors.single(),
                    typeArgumentsCount = 0,
                    constructorTypeArgumentsCount = 0,
                ).apply {
                    arguments {
                        values {
                            +stringConst(parameter.value.name.asString())
                            +irRpcTypeCall(parameter.type)
                            +booleanConst(parameter.isOptional)
                            +irListOfAnnotations(parameter.value)
                        }
                    }
                }
            }

            arguments {
                values {
                    // name
                    +stringConst(irRpcMethod.name)

                    // returnType
                    +irRpcTypeCall(irRpcMethod.function.returnType.unwrapFlow())

                    // invoker
                    +irCallProperty(stubCompanionObject.owner, invoker)

                    // parameters
                    +irListOf(ctx.rpcParameter.defaultType, parameters)
                }
            }
        }
    }

    private fun irListOfAnnotations(container: IrAnnotationContainer): IrCallImpl {
        return irListOf(ctx.irBuiltIns.annotationType, container.annotations)
    }

    private fun IrSimpleFunction.isNonSuspendingWithFlowReturn(from: IrFile): Boolean {
        return returnType.classOrNull == ctx.flow(from) && !isSuspend
    }

    private fun addWithServiceCompanionAnnotation() {
        val service = declaration.service

        val annotation = irBuilder(ctx.pluginContext, service.symbol)
            .irAnnotation(ctx.withServiceCompanion.constructors.single())
            .apply {
                val companionObjectType = stubCompanionObject.defaultType
                arguments {
                    values {
                        +IrClassReferenceImpl(
                            startOffset = startOffset,
                            endOffset = endOffset,
                            type = ctx.irBuiltIns.kClassClass.typeWith(companionObjectType),
                            symbol = stubCompanionObject,
                            classType = companionObjectType,
                        )
                    }
                }
            }

        service.annotations += annotation
    }

    /**
     * IR call of the `RpcTypeDefault(KType, List<Annotation>)` constructor
     */
    private fun irRpcTypeCall(type: IrType): IrConstructorCallImpl {
        return IrConstructorCallImpl(
            startOffset = UNDEFINED_OFFSET,
            endOffset = UNDEFINED_OFFSET,
            type = ctx.rpcType.defaultType,
            symbol = ctx.rpcTypeDefault.constructors.single(),
            typeArgumentsCount = 0,
            constructorTypeArgumentsCount = 0,
        ).apply {
            arguments {
                values {
                    +irTypeOfCall(type)
                    +irListOfAnnotations(type)
                }
            }
        }
    }

    /**
     * IR call of the `typeOf<...>()` function
     */
    protected fun irTypeOfCall(type: IrType): IrCall {
        return IrCallImpl(
            startOffset = UNDEFINED_OFFSET,
            endOffset = UNDEFINED_OFFSET,
            type = ctx.kTypeClass.defaultType,
            symbol = ctx.functions.typeOf,
            typeArgumentsCount = 1,
        ).apply {
            arguments {
                types { +type }
            }
        }
    }

    protected fun irMapOf(
        keyType: IrType,
        valueType: IrType,
        elements: List<Pair<IrExpression, IrExpression>>,
        isEmpty: Boolean = elements.isEmpty(),
    ): IrCallImpl {
        return IrCallImpl(
            startOffset = UNDEFINED_OFFSET,
            endOffset = UNDEFINED_OFFSET,
            type = ctx.irBuiltIns.mapClass.typeWith(keyType, valueType),
            symbol = if (isEmpty) ctx.functions.emptyMap else ctx.functions.mapOf,
            typeArgumentsCount = 2,
        ).apply mapApply@{
            if (isEmpty) {
                arguments {
                    types {
                        +keyType
                        +valueType
                    }
                }

                return@mapApply
            }

            val pairType = ctx.pair.typeWith(keyType, valueType)

            val varargType = ctx.irBuiltIns.arrayClass.typeWith(pairType, Variance.OUT_VARIANCE)

            val vararg = IrVarargImpl(
                startOffset = UNDEFINED_OFFSET,
                endOffset = UNDEFINED_OFFSET,
                type = varargType,
                varargElementType = pairType,
                elements = elements.memoryOptimizedMap { (key, value) ->
                    IrCallImpl(
                        startOffset = UNDEFINED_OFFSET,
                        endOffset = UNDEFINED_OFFSET,
                        type = pairType,
                        symbol = ctx.functions.to,
                        typeArgumentsCount = 2,
                    ).apply {
                        arguments {
                            types {
                                +keyType
                                +valueType
                            }

                            extensionReceiver = key

                            values {
                                +value
                            }
                        }
                    }
                },
            )

            arguments {
                types {
                    +keyType
                    +valueType
                }

                values {
                    +vararg
                }
            }
        }
    }

    protected fun irListOf(
        valueType: IrType,
        elements: List<IrExpression>,
        isEmpty: Boolean = elements.isEmpty(),
    ): IrCallImpl {
        return IrCallImpl(
            startOffset = UNDEFINED_OFFSET,
            endOffset = UNDEFINED_OFFSET,
            type = ctx.irBuiltIns.listClass.typeWith(valueType),
            symbol = if (isEmpty) ctx.functions.emptyList else ctx.functions.listOf,
            typeArgumentsCount = 1,
        ).apply listApply@{
            if (isEmpty) {
                arguments {
                    types {
                        +valueType
                    }
                }

                return@listApply
            }

            val varargType = ctx.irBuiltIns.arrayClass.typeWith(valueType, Variance.OUT_VARIANCE)

            val vararg = IrVarargImpl(
                startOffset = UNDEFINED_OFFSET,
                endOffset = UNDEFINED_OFFSET,
                type = varargType,
                varargElementType = valueType,
                elements = elements,
            )

            arguments {
                types {
                    +valueType
                }

                values {
                    +vararg
                }
            }
        }
    }

    protected fun IrClass.generateStringOverriddenProperty(
        propertyName: String,
        propertySymbol: IrPropertySymbol,
        value: String,
    ) {
        addProperty {
            name = Name.identifier(propertyName)
            visibility = DescriptorVisibilities.PUBLIC
        }.apply {
            overriddenSymbols = listOf(propertySymbol)

            addBackingField {
                visibility = DescriptorVisibilities.PRIVATE
                type = ctx.irBuiltIns.stringType
                isFinal = true
            }.apply {
                initializer = factory.createExpressionBody(
                    stringConst(value)
                )
            }

            addDefaultGetter(this@generateStringOverriddenProperty, ctx.irBuiltIns) {
                visibility = DescriptorVisibilities.PUBLIC
                overriddenSymbols = listOf(propertySymbol.owner.getterOrFail.symbol)
            }
        }
    }

    private fun IrClass.generateMapProperty(
        propertyName: String,
        values: List<Pair<IrExpression, IrExpression>>,
        valueType: IrType,
        addDefaultGetter: Boolean = true,
    ): IrProperty {
        return addProperty {
            name = Name.identifier(propertyName)
            visibility = DescriptorVisibilities.PRIVATE
            modality = Modality.FINAL
        }.apply {
            val mapType = ctx.irBuiltIns.mapClass.typeWith(ctx.irBuiltIns.stringType, valueType)

            addBackingField {
                type = mapType
                isFinal = true
                visibility = DescriptorVisibilities.PRIVATE
            }.apply {
                val isEmpty = values.isEmpty()

                initializer = factory.createExpressionBody(
                    irMapOf(
                        keyType = ctx.irBuiltIns.stringType,
                        valueType = valueType,
                        elements = values,
                        isEmpty = isEmpty,
                    )
                )
            }

            if (addDefaultGetter) {
                addDefaultGetter(this@generateMapProperty, ctx.irBuiltIns) {
                    visibility = DescriptorVisibilities.PRIVATE
                }
            }
        }
    }

    // adds fake overrides for toString(), equals(), hashCode() for a class
    private fun IrClass.addAnyOverrides(parent: IrClass? = null) {
        val anyClass = ctx.irBuiltIns.anyClass.owner
        val overriddenClass = parent ?: anyClass

        addFunction {
            name = OperatorNameConventions.EQUALS
            visibility = DescriptorVisibilities.PUBLIC
            modality = Modality.OPEN
            origin = IrDeclarationOrigin.FAKE_OVERRIDE

            isOperator = true
            isFakeOverride = true
            returnType = ctx.irBuiltIns.booleanType
        }.apply {
            overriddenSymbols += overriddenClass.functions.single {
                it.name == OperatorNameConventions.EQUALS
            }.symbol

            addDispatchReceiver(anyClass.copyThisReceiver(this@apply))

            addValueParameter {
                name = Name.identifier("other")
                type = ctx.anyNullable
            }
        }

        addFunction {
            name = OperatorNameConventions.HASH_CODE
            visibility = DescriptorVisibilities.PUBLIC
            modality = Modality.OPEN
            origin = IrDeclarationOrigin.FAKE_OVERRIDE

            isFakeOverride = true
            returnType = ctx.irBuiltIns.intType
        }.apply {
            overriddenSymbols += overriddenClass.functions.single {
                it.name == OperatorNameConventions.HASH_CODE
            }.symbol

            addDispatchReceiver(anyClass.copyThisReceiver(this@apply))
        }

        addFunction {
            name = OperatorNameConventions.TO_STRING
            visibility = DescriptorVisibilities.PUBLIC
            modality = Modality.OPEN
            origin = IrDeclarationOrigin.FAKE_OVERRIDE

            isFakeOverride = true
            returnType = ctx.irBuiltIns.stringType
        }.apply {
            overriddenSymbols += overriddenClass.functions.single {
                it.name == OperatorNameConventions.TO_STRING
            }.symbol

            addDispatchReceiver(anyClass.copyThisReceiver(this@apply))
        }
    }

    private fun IrClass.copyThisReceiver(function: IrFunction) = thisReceiver?.copyTo(function, origin = IrDeclarationOrigin.DEFINED)

    protected fun stringConst(value: String) = IrConstImpl.string(
        startOffset = UNDEFINED_OFFSET,
        endOffset = UNDEFINED_OFFSET,
        type = ctx.irBuiltIns.stringType,
        value = value,
    )

    protected fun nullConst(type: IrType) = IrConstImpl.constNull(
        startOffset = UNDEFINED_OFFSET,
        endOffset = UNDEFINED_OFFSET,
        type = type,
    )

    protected fun intConst(value: Int) = IrConstImpl.int(
        startOffset = UNDEFINED_OFFSET,
        endOffset = UNDEFINED_OFFSET,
        type = ctx.irBuiltIns.intType,
        value = value,
    )

    protected fun booleanConst(value: Boolean) = IrConstImpl.boolean(
        startOffset = UNDEFINED_OFFSET,
        endOffset = UNDEFINED_OFFSET,
        type = ctx.irBuiltIns.booleanType,
        value = value,
    )

    protected fun IrType.unwrapFlow(): IrType {
        return if (classOrNull == ctx.flow(declaration.stubClass.file)) {
            (this as IrSimpleType).arguments[0].typeOrFail
        } else {
            this
        }
    }

    fun IrBuilderWithScope.irSafeAs(argument: IrExpression, type: IrType) =
        IrTypeOperatorCallImpl(startOffset, endOffset, type, IrTypeOperator.SAFE_CAST, type, argument)


    private fun factoryTypes(): List<IrClassSymbol> {
        val hasStreamingMethods = declaration.methods.any { !it.function.isSuspend }
        val hasSuspendingMethods = declaration.methods.any { it.function.isSuspend }

        return when {
            hasStreamingMethods && hasSuspendingMethods -> listOf(ctx.rpcServiceStubFactoryMixed)
            hasStreamingMethods -> listOf(ctx.rpcServiceStubFactoryStreaming)
            hasSuspendingMethods -> listOf(ctx.rpcServiceStubFactorySuspending)
            else -> listOf(ctx.rpcServiceStubFactorySuspending, ctx.rpcServiceStubFactoryStreaming)
        }
    }
}
