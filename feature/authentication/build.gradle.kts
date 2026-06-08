import com.android.build.api.dsl.LibraryExtension
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    id("com.android.library")
    id("kotlin-parcelize")
    id("org.jetbrains.kotlin.plugin.compose")
    id("org.jetbrains.kotlin.plugin.serialization")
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
    namespace = "com.pe.authentication"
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
    buildFeatures {
        buildConfig = true
        compose = true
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
    implementation(projects.commonUi)
    implementation(projects.domain)
    implementation(projects.analytics)
    // Libs
    implementation(Libraries.coreKtx)
    implementation(Libraries.appCompat)
    implementation(Libraries.kotlinxImmutable)
    implementation(Libraries.material)
    implementation(platform(notation = Libraries.composeBom))
    implementation(Libraries.composeUi)
    implementation(Libraries.composeUiGraphics)
    implementation(Libraries.composeUiToolingPreview)
    debugImplementation(Libraries.composeUiTooling)
    implementation(Libraries.composeMaterial3)
    implementation(Libraries.materialIcons)
    implementation(Libraries.timber)
    implementation(Libraries.foundationLayout)
    implementation(Libraries.navigationCompose)
    implementation(Libraries.lifecycleViewModelCompose)
    implementation(Libraries.daggerHiltAndroid)
    implementation(Libraries.hiltNavigationCompose)
    ksp(Libraries.daggerHiltCompilerKsp)
    ksp(Libraries.hiltCompilerKsp)
    implementation(Libraries.kotlinxSerialization)
    implementation(platform(notation = Libraries.firebaseBom))
    implementation(Libraries.firebaseCrashlytics)
}