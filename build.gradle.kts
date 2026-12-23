plugins {
    kotlin("jvm") version "2.4.21"
}

group = "org.bread_experts_group"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.bread_experts_group:bread_systems_library:1.0-SNAPSHOT")
}

kotlin {
    jvmToolchain(25)
}