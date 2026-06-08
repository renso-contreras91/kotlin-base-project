plugins {
    `kotlin-dsl`
}

repositories {
    mavenCentral()
    google()
}

kotlin {
    jvmToolchain(17)
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}