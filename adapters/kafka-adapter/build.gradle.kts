description = "Application module containing kafka adapter logic"

plugins {
    alias(libs.plugins.kotlin.jvm)
}

dependencies {
    implementation(project(":application"))

    implementation(libs.spring.boot.starter.kafka)
}

repositories{
    gradlePluginPortal()
    mavenCentral()
}