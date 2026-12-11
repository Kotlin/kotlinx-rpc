/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

// RUN_PIPELINE_TILL: FRONTEND

// MODULE: main
@file:OptIn(InternalRpcApi::class, ExperimentalRpcApi::class)

import kotlinx.rpc.protobuf.internal.GeneratedProtoMessage
import kotlinx.rpc.protobuf.internal.ProtoDescriptor
import kotlinx.rpc.internal.utils.InternalRpcApi
import kotlinx.rpc.internal.utils.ExperimentalRpcApi
import kotlinx.rpc.grpc.marshaller.GrpcMarshaller
import kotlinx.rpc.grpc.marshaller.GrpcEncodedMessage
import kotlinx.rpc.grpc.marshaller.GrpcMessageReader
import kotlinx.rpc.grpc.marshaller.GrpcMarshallerConfig

// valid, because there is a corresponding builder interface and internal class with DESCRIPTOR and MARSHALLER objects
@GeneratedProtoMessage
interface MyMessage1
class MyMessage1Internal : MyMessage1.Builder {
    object DESCRIPTOR: ProtoDescriptor<MyMessage1> {
        override val fullName: String = "fullName"
    }

    object MARSHALLER: GrpcMarshaller<MyMessage1> {
        override fun prepare(value: MyMessage1, config: GrpcMarshallerConfig?): GrpcEncodedMessage {
            TODO()
        }

        override fun decode(reader: GrpcMessageReader, config: GrpcMarshallerConfig?): MyMessage1 {
            TODO()
        }
    }
}

// no builder
<!PROTO_MESSAGE_IS_GENERATED_ONLY!>@GeneratedProtoMessage<!>
interface MyMessage9 { }
class MyMessage9Internal : MyMessage9 {
    object DESCRIPTOR: ProtoDescriptor<MyMessage9> {
        override val fullName: String = "fullName"
    }

    object MARSHALLER: GrpcMarshaller<MyMessage9> {
        override fun prepare(value: MyMessage9, config: GrpcMarshallerConfig?): GrpcEncodedMessage {
            TODO()
        }

        override fun decode(reader: GrpcMessageReader, config: GrpcMarshallerConfig?): MyMessage9 {
            TODO()
        }
    }
}

// invalid, because there message is class, not interface
<!PROTO_MESSAGE_IS_GENERATED_ONLY!>@GeneratedProtoMessage<!>
open class MyMessage2
class MyMessage2Internal : MyMessage2.<!UNRESOLVED_REFERENCE!>Builder<!> {
    object DESCRIPTOR: ProtoDescriptor<<!UPPER_BOUND_VIOLATED!>MyMessage2<!>> {
        override val fullName: String = "fullName"
    }
    object MARSHALLER: GrpcMarshaller<MyMessage2> {
        override fun prepare(value: MyMessage2, config: GrpcMarshallerConfig?): GrpcEncodedMessage {
            TODO()
        }

        override fun decode(reader: GrpcMessageReader, config: GrpcMarshallerConfig?): MyMessage2 {
            TODO()
        }
    }
}

// invalid, because there is no corresponding internal class
<!PROTO_MESSAGE_IS_GENERATED_ONLY!>@GeneratedProtoMessage<!>
interface MyMessage3

// invalid, because there internal class has no DESCRIPTOR object
<!PROTO_MESSAGE_IS_GENERATED_ONLY!>@GeneratedProtoMessage<!>
interface MyMessage4
class MyMessage4Internal : MyMessage4.Builder {
    object MARSHALLER: GrpcMarshaller<MyMessage4> {
        override fun prepare(value: MyMessage4, config: GrpcMarshallerConfig?): GrpcEncodedMessage {
            TODO()
        }

        override fun decode(reader: GrpcMessageReader, config: GrpcMarshallerConfig?): MyMessage4 {
            TODO()
        }
    }
}

// invalid, because there is the corresponding internal class doesn't implement the builder
<!PROTO_MESSAGE_IS_GENERATED_ONLY!>@GeneratedProtoMessage<!>
interface MyMessage5
class MyMessage5Internal: MyMessage5 {
    object DESCRIPTOR: ProtoDescriptor<MyMessage5> {
        override val fullName: String = "fullName"
    }

    object MARSHALLER: GrpcMarshaller<MyMessage5> {
        override fun prepare(value: MyMessage5, config: GrpcMarshallerConfig?): GrpcEncodedMessage {
            TODO()
        }

        override fun decode(reader: GrpcMessageReader, config: GrpcMarshallerConfig?): MyMessage5 {
            TODO()
        }
    }
}

// invalid, because there is the descriptor doesn't implement the ProtoDescriptor interface
<!PROTO_MESSAGE_IS_GENERATED_ONLY!>@GeneratedProtoMessage<!>
interface MyMessage6
class MyMessage6Internal: MyMessage6.Builder {
    object DESCRIPTOR {}

    object MARSHALLER: GrpcMarshaller<MyMessage6> {
        override fun prepare(value: MyMessage6, config: GrpcMarshallerConfig?): GrpcEncodedMessage {
            TODO()
        }

        override fun decode(reader: GrpcMessageReader, config: GrpcMarshallerConfig?): MyMessage6 {
            TODO()
        }
    }
}

// invalid, because there is the marshaller doesn't implement the GrpcMarshaller interface
<!PROTO_MESSAGE_IS_GENERATED_ONLY!>@GeneratedProtoMessage<!>
interface MyMessage7
class MyMessage7Internal: MyMessage7.Builder {
    object DESCRIPTOR: ProtoDescriptor<MyMessage7> {
        override val fullName: String = "fullName"
    }

    object MARSHALLER {}
}

// invalid, because there is no marshaller
<!PROTO_MESSAGE_IS_GENERATED_ONLY!>@GeneratedProtoMessage<!>
interface MyMessage8
class MyMessage8Internal: MyMessage8.Builder {
    object DESCRIPTOR: ProtoDescriptor<MyMessage8> {
        override val fullName: String = "fullName"
    }
}

/* GENERATED_FIR_TAGS: classDeclaration, interfaceDeclaration, nestedClass, objectDeclaration */
