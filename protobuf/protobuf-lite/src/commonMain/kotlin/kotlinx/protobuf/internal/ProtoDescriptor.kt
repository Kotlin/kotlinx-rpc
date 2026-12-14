/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.protobuf.internal

import kotlinx.protobuf.ProtobufException
import kotlinx.rpc.internal.utils.InternalRpcApi
import kotlin.reflect.KClass
import kotlin.reflect.KType

/**
 * Added by the compiler plugin to proto message classes to associate them with their descriptor.
 */
@InternalRpcApi
@Target(AnnotationTarget.CLASS)
public expect annotation class WithProtoDescriptor(
    @Suppress("unused")
    val descriptor: KClass<out ProtoDescriptor<*>>,
)

@InternalRpcApi
public interface ProtoDescriptor<@GeneratedProtoMessage Message: Any> {
    public val fullName: String
    public val codec: ProtoMessageCodec<Message, *>
}

@InternalRpcApi
public inline fun <@GeneratedProtoMessage reified T : Any> protoDescriptorOf(): ProtoDescriptor<T> =
    protoDescriptorOf(T::class)

@InternalRpcApi
public fun <@GeneratedProtoMessage T: Any> protoDescriptorOf(kType: KType): ProtoDescriptor<T> {
    val classifier = kType.classifier
        ?: throw ProtobufException.invalidDescriptor("Expected denotable type, found $kType")
    val classifierClass = classifier as? KClass<*>
        ?: throw ProtobufException.invalidDescriptor("Expected class type, found $kType")

    @Suppress("UNCHECKED_CAST")
    return protoDescriptorOf(classifierClass as KClass<T>)
}

@InternalRpcApi
public fun <@GeneratedProtoMessage T: Any> protoDescriptorOf(clazz: KClass<T>): ProtoDescriptor<T> {
    val maybeDescriptor = findProtoDescriptorOf(clazz)
        ?: throw ProtobufException.invalidDescriptor(
            "Unable to find a proto descriptor of the $clazz. " +
                "Check that you have applied the “kotlinx.rpc” plugin to your build module.",
        )
    if (maybeDescriptor is ProtoDescriptor<*>) {
        @Suppress("UNCHECKED_CAST")
        return maybeDescriptor as ProtoDescriptor<T>
    }

    throw ProtobufException.invalidDescriptor(
        "Located descriptor object is not of a desired type ${ProtoDescriptor::class}, " +
            "instead found $maybeDescriptor of the class ${maybeDescriptor::class}",
    )
}

@InternalRpcApi
public fun protoCodecOrNull(kClass: KClass<*>): ProtoMessageCodec<*, *>? =
    (findProtoDescriptorOf(kClass) as? ProtoDescriptor<*>)?.codec

internal expect fun <@GeneratedProtoMessage T: Any> findProtoDescriptorOf(kClass: KClass<T>): Any?

