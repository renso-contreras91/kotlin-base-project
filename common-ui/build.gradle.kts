import com.android.build.api.dsl.LibraryExtension
import module.PropertyLoader
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    id("com.android.library")
    id("kotlin-parcelize")
    id("org.jetbrains.kotlin.plugin.compose")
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
    namespace = "com.pe.common.ui"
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
    api(projects.common)
    implementation(Libraries.coreKtx)
    implementation(Libraries.appCompat)
    implementation(Libraries.material)
    implementation(Libraries.kotlinxImmutable)
    implementation(platform(notation = Libraries.composeBom))
    implementation(Libraries.composeUi)
    implementation(Libraries.composeUiGraphics)
    implementation(Libraries.composeUiToolingPreview)
    implementation(Libraries.composeMaterial3)
    implementation(Libraries.materialIcons)
    implementation(Libraries.constraintLayout)
    implementation(Libraries.foundationLayout)
    implementation(Libraries.lifecycleRuntimeCompose)
    debugImplementation(Libraries.composeUiTooling)
    implementation(Libraries.timber)
    implementation(Libraries.coilCompose)
    implementation(Libraries.coilGif)
    implementation(Libraries.coilNetworkOkhttp)
    implementation(Libraries.navigationCompose)
    implementation(Libraries.exifinterface)
    implementation(platform(notation = Libraries.firebaseBom))
}
