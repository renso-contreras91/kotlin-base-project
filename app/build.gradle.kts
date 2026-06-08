import com.android.build.api.dsl.ApplicationExtension
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import java.util.Properties

plugins {
    id("com.android.application")
    id("kotlin-parcelize")
    id("org.jetbrains.kotlin.plugin.compose")
    id("org.jetbrains.kotlin.plugin.serialization")
    id("dagger.hilt.android.plugin")
    id("com.google.firebase.crashlytics")
    id("com.google.gms.google-services")
    id("com.google.devtools.ksp")
}
kotlin {
    jvmToolchain(jdkVersion = 17)
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_17)
    }
}
val localProps = Properties().apply {
    load(rootProject.file("local.properties").inputStream())
}
configure<ApplicationExtension> {
    namespace = "com.pe.yala"
    compileSdk = Config.compileSdkVersion
    defaultConfig {
        applicationId = "com.pe.yala"
        minSdk = Config.minSdkVersion
        targetSdk = Config.targetSdkVersion
        versionCode = Config.versionCode
        versionName = Config.versionName
        testInstrumentationRunner = Config.testInstrumentationRunner
        vectorDrawables.useSupportLibrary = true
    }
    signingConfigs {
        create("release") {
            storeFile = file(localProps["KEYSTORE_PATH"] as String)
            storePassword = localProps["KEYSTORE_PASSWORD"] as String
            keyAlias = localProps["KEY_ALIAS"] as String
            keyPassword = localProps["KEY_PASSWORD"] as String
        }
    }
    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("release")
            isMinifyEnabled = true
            isShrinkResources = true
            isDebuggable = false
            proguardFiles(
                getDefaultProguardFile(
                    name = Config.proguardFileName
                ),
                Config.proguardFileRules
            )
        }
        debug {
            isMinifyEnabled = false
            isShrinkResources = false
            isDebuggable = true
            proguardFiles(
                getDefaultProguardFile(
                    name = Config.proguardFileName
                ),
                Config.proguardFileRules
            )
        }
        create("releaseDebuggable") {
            initWith(that = getByName("release"))
            isDebuggable = true
            isMinifyEnabled = false
            isShrinkResources = false
            signingConfig = signingConfigs.getByName("debug")
            matchingFallbacks += listOf("release")
            resValue(
                type = "string",
                name = "app_name",
                value = "Yala [debug]"
            )
        }
        all {
            logger.lifecycle("BuildType: $name")
            logger.lifecycle("  isMinifyEnabled: $isMinifyEnabled")
            logger.lifecycle("  isShrinkResources: $isShrinkResources")
            logger.lifecycle("  isDebuggable: $isDebuggable")
        }
    }
    flavorDimensions.clear()
    flavorDimensions.add(Config.dimensionName)
    productFlavors {
        val mapAppConfig = Environment.getModuleAppConfig()
        BuildEnums.FlavorEnum.entries.forEach { flavorEnum ->
            val flavorName = flavorEnum.name
            val appConfig = mapAppConfig[flavorEnum] ?: error("Flavor: $flavorEnum not exists")
            create(flavorName) {
                dimension = Config.dimensionName
                applicationId = appConfig.applicationId
                resValue(
                    type = "string",
                    name = "app_name",
                    value = appConfig.appName
                )
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
        isCoreLibraryDesugaringEnabled = true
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
        resValues = true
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
    implementation(projects.common)
    implementation(projects.commonUi)
    implementation(projects.commonModel)
    implementation(projects.domain)
    implementation(projects.data)
    implementation(projects.analytics)
    implementation(projects.feature.authentication)
    implementation(projects.feature.home)
    // Libs
    implementation(Libraries.coreKtx)
    implementation(Libraries.appCompat)
    implementation(Libraries.kotlinxImmutable)
    implementation(Libraries.lifecycleRuntimeKtx)
    implementation(Libraries.activityCompose)
    implementation(platform(notation = Libraries.composeBom))
    implementation(Libraries.composeUi)
    implementation(Libraries.composeUiGraphics)
    implementation(Libraries.composeUiToolingPreview)
    implementation(Libraries.workRuntimeKtx)
    implementation(Libraries.hiltWork)
    debugImplementation(Libraries.composeUiTooling)
    implementation(Libraries.composeMaterial3)
    implementation(Libraries.materialIcons)
    implementation(Libraries.constraintLayout)
    implementation(Libraries.timber)
    implementation(Libraries.coilCompose)
    implementation(Libraries.navigationCompose)
    implementation(Libraries.lifecycleViewModelCompose)
    implementation(Libraries.daggerHiltAndroid)
    implementation(Libraries.hiltNavigationCompose)
    implementation(Libraries.kotlinxSerialization)
    implementation(Libraries.playServicesAuth)
    coreLibraryDesugaring(Libraries.desugarJdkLibs)
    ksp(Libraries.daggerHiltCompilerKsp)
    ksp(Libraries.hiltCompilerKsp)
    implementation(platform(notation = Libraries.firebaseBom))
    implementation(Libraries.firebaseAnalytics)
    implementation(Libraries.firebaseCrashlytics)
    implementation(Libraries.firebaseRemoteConfig)
    implementation(Libraries.firebaseMessaging)
}