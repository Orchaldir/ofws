plugins {
    // this is necessary to avoid the plugins to be loaded multiple times
    // in each subproject's classloader
    alias(libs.plugins.composeMultiplatform) apply false
    alias(libs.plugins.composeCompiler) apply false
    alias(libs.plugins.kotlinJvm) apply false
    alias(libs.plugins.kotlinMultiplatform) apply false
    alias(libs.plugins.ktor) apply false
    alias(libs.plugins.sonarqube) // Important: do not use apply false!
    id("org.jetbrains.kotlinx.kover") version "0.9.11"
}

sonarqube {
    properties {
        property("sonar.projectKey", "Orchaldir_ofws")
        property("sonar.organization", "orchaldir-github")
        property("sonar.host.url", "https://sonarcloud.io")
        property("sonar.language", "kotlin")
        property("sonar.sources", "src/main/kotlin")
        property("sonar.tests", "src/test/kotlin")
    }
}

tasks.named("sonar") {
    dependsOn(
        ":core:koverXmlReport",
        ":server:koverXmlReport",
        ":app:shared:koverXmlReport",
        ":app:desktopModManager:koverXmlReport",
    )
}