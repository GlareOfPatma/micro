description = "Application entrypoing"

plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.spring.boot)
    alias(libs.plugins.kotlin.spring)
}

dependencies {
    implementation(project(":application"))

    implementation(project(":adapters:api-adapter"))      // REST контроллер
    implementation(project(":adapters:kafka-adapter"))    // Kafka продюсер
}

repositories{
    mavenCentral()
    gradlePluginPortal()
}