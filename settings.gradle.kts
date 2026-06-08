pluginManagement {
    repositories {
        gradlePluginPortal()
        google()
        mavenCentral()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven {
            url = uri("https://cboost.jfrog.io/artifactory/chartboost-ads/")
        }
    }
}

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")
rootProject.name = "Yala"
include(
    ":app",
    ":common",
    ":common-ui",
    ":common-model",
    ":domain",
    ":data",
    ":analytics",
    ":feature:authentication",
    ":feature:home"
)
project(":feature:authentication").projectDir = file("feature/authentication")
project(":feature:home").projectDir = file("feature/home")
