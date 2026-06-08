import com.android.build.api.dsl.LibraryExtension
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    id("com.android.library")
    id("kotlin-parcelize")
    id("org.jetbrains.kotlin.plugin.compose")
    id("org.jetbrains.kotlin.plugin.serialization")
}
kotlin {
    jvmToolchain(jdkVersion = 17)
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_17)
    }
}
configure<LibraryExtension> {
    namespace = "com.pe.common.model"
    compileSdk = Config.compileSdkVersion
    defaultConfig {
        minSdk = Config.minSdkVersion
        vectorDrawables.useSupportLibrary = true
    }
    flavorDimensions.clear()
    flavorDimensions.add(Config.dimensionName)
    productFlavors {
        BuildEnums.FlavorEnum.entries.forEach { flavorEnum ->
            val flavorName = flavorEnum.name
            create(flavorName)
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    lint {
        abortOnError = false
        checkReleaseBuilds = false
        xmlReport = false
        htmlReport = false
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}
dependencies {
    implementation(platform(notation = Libraries.composeBom))
    implementation(Libraries.composeRuntime)        // solo @Immutable/@Stable
    implementation(Libraries.kotlinxSerialization)  // @Serializable para destination
}