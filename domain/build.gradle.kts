import com.android.build.api.dsl.LibraryExtension
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    id("com.android.library")
    id("kotlin-parcelize")
    id("dagger.hilt.android.plugin")
    id("com.google.devtools.ksp")
}
kotlin {
    jvmToolchain(jdkVersion = 17)
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_17)
    }
}
configure<LibraryExtension> {
    namespace = "com.pe.domain"
    compileSdk = Config.compileSdkVersion
    defaultConfig {
        minSdk = Config.minSdkVersion
        testInstrumentationRunner = Config.testInstrumentationRunner
        vectorDrawables.useSupportLibrary = true
    }
    flavorDimensions.clear()
    flavorDimensions.add(Config.dimensionName)
    productFlavors {
        BuildEnums.FlavorEnum.entries.forEach { flavorEnum ->
            val flavorName = flavorEnum.name
            create(flavorName) {
                dimension = Config.dimensionName
            }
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
androidComponents {
    val active = providers.gradleProperty("build.variant").orNull?.lowercase()
    beforeVariants { v ->
        val name = v.name.lowercase()
        v.enable = (active == null) || name == active || name.startsWith(prefix = active)
        if (name == active) logger.lifecycle("✓ Enabling ONLY variant: $name")
    }
}
dependencies {
    implementation(projects.commonModel)
    // Libs
    implementation(Libraries.coreKtx)
    implementation(Libraries.appCompat)
    implementation(Libraries.material)
    implementation(Libraries.timber)
    api(Libraries.roomRuntime)
    ksp(Libraries.roomCompilerKsp)
    implementation(Libraries.roomKtx)
    api(Libraries.retrofit)
    implementation(Libraries.converterGson)
    implementation(Libraries.loggingInterceptor)
    implementation(Libraries.gson)
    implementation(Libraries.daggerHiltAndroid)
    ksp(Libraries.daggerHiltCompilerKsp)
    implementation(platform(notation = Libraries.firebaseBom))
}