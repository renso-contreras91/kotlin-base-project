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
    namespace = "com.pe.data"
    compileSdk = Config.compileSdkVersion
    defaultConfig {
        minSdk = Config.minSdkVersion
        testInstrumentationRunner = Config.testInstrumentationRunner
        vectorDrawables.useSupportLibrary = true
    }
    flavorDimensions.clear()
    flavorDimensions.add(Config.dimensionName)
    buildTypes {
        create("releaseDebuggable") {
            initWith(that = getByName("release"))
            matchingFallbacks += listOf("release")
            buildConfigField(
                type = "boolean",
                name = "ENABLE_LOGS",
                value = "true"
            )
        }
        debug {
            buildConfigField(
                type = "boolean",
                name = "ENABLE_LOGS",
                value = "true"
            )
        }
        release {
            buildConfigField(
                type = "boolean",
                name = "ENABLE_LOGS",
                value = "false"
            )
        }
    }
    productFlavors {
        BuildEnums.FlavorEnum.entries.forEach { flavorEnum ->
            val flavorName = flavorEnum.name
            create(flavorName) {
                dimension = Config.dimensionName
                buildConfigField(
                    type = "String",
                    name = "BASE_URL",
                    value = Environment.getBaseUrl(
                        flavorEnum = flavorEnum
                    )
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
tasks.matching { task ->
    task.name.startsWith(prefix = "merge", ignoreCase = true) &&
            task.name.endsWith(suffix = "Assets", ignoreCase = true) &&
            task.name.contains(other = "Release", ignoreCase = true)
}.configureEach {
    doLast {
        outputs.files.asFileTree
            .matching {
                include("**/*.json")
            }
            .forEach {
                it.delete()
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
    implementation(projects.common)
    implementation(projects.domain)
    // Libs
    implementation(Libraries.coreKtx)
    implementation(Libraries.appCompat)
    implementation(Libraries.material)
    implementation(Libraries.timber)
    implementation(Libraries.dateStorePreference)
    api(Libraries.roomRuntime)
    ksp(Libraries.roomCompilerKsp)
    implementation(Libraries.roomKtx)
    api(Libraries.retrofit)
    implementation(Libraries.converterGson)
    implementation(Libraries.gson)
    implementation(Libraries.loggingInterceptor)
    implementation(Libraries.daggerHiltAndroid)
    ksp(Libraries.daggerHiltCompilerKsp)
    implementation(platform(notation = Libraries.firebaseBom))
}