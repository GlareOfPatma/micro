plugins {
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.spring.boot) apply false
    alias(libs.plugins.kotlin.spring) apply false
}

group = "ru.luna"
version = "2.0.0"

repositories {
    gradlePluginPortal()
    mavenCentral()
}