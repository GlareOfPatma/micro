description = "Application module containing api-access"

plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.spring.boot)
    alias(libs.plugins.kotlin.spring)
}

dependencies {
    implementation(project(":application"))

    implementation(libs.spring.boot.starter.web)
}

repositories{
    gradlePluginPortal()
    mavenCentral()
}