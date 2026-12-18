import org.gradle.testing.jacoco.tasks.JacocoReport
import org.jlleitschuh.gradle.ktlint.reporter.ReporterType

// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.android.test) apply false
    alias(libs.plugins.legacy.kapt) apply false
    alias(libs.plugins.jetbrains.compose)
    alias(libs.plugins.dokka)
    alias(libs.plugins.detekt)
    alias(libs.plugins.ktlint)
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.compose)
    id("jacoco")
}

val jacocoFileFilter = setOf(
    "**/R.class",
    "**/R\$*.class",
    "**/BuildConfig.*",
    "**/Manifest*.*",
    "**/*Test*.*",
    "android/**/*.*",
    "**/Lambda\$*.class",
    "**/Lambda.class",
    "**/*Lambda.class",
    "**/*Lambda*.class",
    "**/*_LifecycleAdapter.class",
    "**/androidx/databinding/*",
    "**/com/adham/weatherSample/DataBinderMapperImpl*.*",
    "**/com/adham/weatherSample/DataBindingInfo.*",
    "**/*JsonAdapter.*",
    "**/*_Factory.*",
    "**/*_MembersInjector.*",
    "**/*\$ViewInjector*.*",
    "**/*\$ViewBinder*.*",
    "**/*\$Companion*.*",
    "**/*\$Lambda\$*.*",
    "**/*BR*.*",
    "**/*_HiltModules*.*",
    "**/Hilt_*.*",
    "**/*_ProvideFieldDelegate.*"
)

extra.set("jacocoFileFilter", jacocoFileFilter)

subprojects {
    apply(plugin = "jacoco")
    apply(plugin = "org.jetbrains.dokka")
    apply(plugin = "io.gitlab.arturbosch.detekt")
    apply(plugin = "org.jlleitschuh.gradle.ktlint")

    ktlint {
        android = true
        ignoreFailures = false
        reporters {
            reporter(ReporterType.PLAIN)
            reporter(ReporterType.CHECKSTYLE)
        }
    }
    configure<org.jlleitschuh.gradle.ktlint.KtlintExtension> {
        android.set(true)
        ignoreFailures.set(false)
        reporters {
            reporter(ReporterType.PLAIN)
            reporter(ReporterType.CHECKSTYLE)
        }
    }

    detekt {
        config.setFrom(files("$rootDir/config/detekt/detekt.yml"))
        baseline = file("$rootDir/config/detekt/baseline.xml")
        buildUponDefaultConfig = true
        allRules = false
        autoCorrect = true

        reports {
            html.required.set(true)
            xml.required.set(true)
            txt.required.set(false)
        }
    }

    apply(from = "$rootDir/config/jacoco/jacoco.gradle.kts")
}

tasks.register<JacocoReport>("jacocoFullReport") {
    group = "Reporting"
    description = "Generate an aggregated Jacoco coverage report for all modules."

    reports {
        xml.required.set(true)
        html.required.set(true)
    }

    val fileFilter = project.extra["jacocoFileFilter"] as Set<String>

    val sourceDirs = mutableListOf<String>()
    val classDirs = mutableListOf<FileTree>()
    val execData = mutableListOf<FileTree>()

    subprojects {
        val proj = this
        sourceDirs.add("${proj.projectDir}/src/main/java")
        sourceDirs.add("${proj.projectDir}/src/main/kotlin")
        classDirs.add(proj.fileTree("${proj.layout.buildDirectory.get().asFile}/tmp/kotlin-classes/debug") {
            exclude(fileFilter)
        })
        execData.add(proj.fileTree(proj.layout.buildDirectory.get().asFile) {
            include("jacoco/testDebugUnitTest.exec", "outputs/unit_test_code_coverage/debugUnitTest/testDebugUnitTest.exec")
            include("outputs/code_coverage/debugAndroidTest/connected/*coverage.ec")
        })
    }

    sourceDirectories.setFrom(files(sourceDirs))
    classDirectories.setFrom(files(classDirs))
    executionData.setFrom(files(execData))
}

dokka {
    moduleName.set("WeatherSDK")
}
