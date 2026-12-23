/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

rootProject.name = "grpc-spring-security-custom-interceptor-app"

pluginManagement {
    repositories {
        maven { url = uri("../../build/repo") }
        gradlePluginPortal()
        mavenCentral()
    }
}