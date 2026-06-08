import com.android.build.api.dsl.LibraryExtension
import module.PropertyLoader
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    id("com.android.library")
    id("kotlin-parcelize")
    id("org.jetbrains.kotlin.plugin.serialization")
    id("com.google.devtools.ksp")
}
kotlin {
    jvmToolchain(jdkVersion = 17)
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_17)
    }
}
configure<LibraryExtension> {
    val keystoreProperties = PropertyLoader.loadProperties(
        file = rootProject.file(Config.filePropertiesName)
    )
    namespace = "com.pe.common"
    compileSdk = Config.compileSdkVersion
    defaultConfig {
        minSdk = Config.minSdkVersion
        testInstrumentationRunner = Config.testInstrumentationRunner
        vectorDrawables.useSupportLibrary = true
    }
    flavorDimensions.clear()
    flavorDimensions.add(Config.dimensionName)
    productFlavors {
        val mapCommonConfig = Environment.getModuleCommonConfig(
            keystoreProperties = keystoreProperties
        )
        BuildEnums.FlavorEnum.entries.forEach { flavorEnum ->
            val flavorName = flavorEnum.name
            val commonConfig = mapCommonConfig[flavorEnum] ?: error("Flavor: $flavorEnum not exists")
            create(flavorName) {
                dimension = Config.dimensionName
                buildConfigField(
                    type = "String",
                    name = "BASE_VERSION_NAME",
                    value = commonConfig.versionName
                )
                buildConfigField(
                    type = "String",
                    name = "BASE_VERSION_CODE",
                    value = commonConfig.versionCode
                )
                buildConfigField(
                    type = "String",
                    name = "SUPPORT_EMAIL",
                    value = commonConfig.supportEmail
                )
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
    api(projects.commonModel)
    implementation(Libraries.coreKtx)
    implementation(Libraries.timber)
    implementation(Libraries.kotlinxSerialization)
    implementation(platform(notation = Libraries.firebaseBom))
    implementation(Libraries.firebaseCrashlytics)
}