/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.codegen.test.runners

//##csm JvmBoxTestBase
//##csm specific=[2.3.0...2.4.19]
typealias JvmBoxTestBase = org.jetbrains.kotlin.test.runners.codegen.AbstractFirBlackBoxCodegenTestBase
//##csm /specific
//##csm default
typealias JvmBoxTestBase = org.jetbrains.kotlin.test.runners.codegen.AbstractJvmBlackBoxCodegenTestBase
//##csm /default
//##csm /JvmBoxTestBase
