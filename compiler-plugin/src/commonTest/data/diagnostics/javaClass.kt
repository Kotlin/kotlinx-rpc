/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

// RUN_PIPELINE_TILL: BACKEND

// FILE: JavaClass.java

public class JavaClass {
}

// FILE: main.kt

fun create(): JavaClass = JavaClass()

/* GENERATED_FIR_TAGS: functionDeclaration, javaFunction, javaType */
