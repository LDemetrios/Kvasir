plugins {
    id("java")
    id("org.jetbrains.kotlin.jvm") version "2.3.0"
}

repositories {
    mavenCentral()
    mavenLocal()
}

dependencies {
    implementation("com.google.code.gson:gson:2.9.1")
}
