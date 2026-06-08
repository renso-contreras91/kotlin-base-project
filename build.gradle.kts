import com.github.benmanes.gradle.versions.updates.DependencyUpdatesTask

plugins {
    id("com.android.application") version "9.2.1" apply false
    id("com.android.library") version "9.2.1" apply false
    id("org.jetbrains.kotlin.plugin.serialization") version "2.3.21" apply false
    id("org.jetbrains.kotlin.plugin.compose") version "2.3.21" apply false
    id("com.google.devtools.ksp") version "2.3.7" apply false
    id("com.google.dagger.hilt.android") version "2.59.2" apply false
    id("com.google.firebase.crashlytics") version "3.0.7" apply false
    id("com.google.gms.google-services") version "4.4.4" apply false
    id("com.github.ben-manes.versions") version "0.54.0"
}
tasks.register<Delete>(name = "clean") {
    delete(rootProject.layout.buildDirectory)
}
tasks.withType<JavaCompile>().configureEach {
    options.isFork = true
}
tasks.withType<Test>().configureEach {
    reports.html.required.set(false)
    reports.junitXml.required.set(false)
}
tasks.wrapper {
    distributionType = Wrapper.DistributionType.BIN
}
tasks.named<DependencyUpdatesTask>(
    name = "dependencyUpdates"
).configure {
    rejectVersionIf {
        isNonStable(version = candidate.version)
    }
    checkForGradleUpdate = true
    outputFormatter = "html"
    outputDir = "build/dependencyUpdates"
    reportfileName = "report"
}
fun isNonStable(
    version: String
): Boolean {
    val stableKeyword = listOf("RELEASE", "FINAL", "GA")
        .any {
            version.uppercase().contains(other = it)
        }
    val regex = "^[0-9,.v-]+(-r)?$".toRegex()
    val isStable = stableKeyword || regex.matches(input = version)
    return isStable.not()
}
println("NUMBER_WORKERS " + project.gradle.startParameter.maxWorkerCount)