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

kover {
    reports {
        filters {
            excludes {
                annotatedBy("androidx.compose.runtime.Composable")
            }
        }
    }
}

sonarqube {
    properties {
        val koverReport = allprojects.mapNotNull { project ->
            val reportPath = "${project.projectDir}/build/reports/kover/report.xml"
            if (File(reportPath).exists()) reportPath else null
        }.joinToString(",")
        property("sonar.coverage.jacoco.xmlReportPaths", koverReport)
    }
}

tasks.named("sonar") {
    dependsOn(subprojects.map { it.tasks.named("koverXmlReport") })
}