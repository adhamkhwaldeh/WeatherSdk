import org.gradle.api.component.AdhocComponentWithVariants

plugins {
    alias(libs.plugins.android.library)
    id("maven-publish")
}

group = "com.github.adhamkhwaldeh.WeatherSdk"
version = "1.0.0"

android {
    namespace = "com.github.adhamkhwaldeh.commonorm"
    compileSdk =
        libs.versions.compileSdk
            .get()
            .toInt()
    buildToolsVersion = libs.versions.buildTools.get()

    defaultConfig {
        minSdk =
            libs.versions.minSdk
                .get()
                .toInt()
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    publishing {
        singleVariant("release") {
            withSourcesJar()
        }
    }
}

kotlin {
    jvmToolchain(17)
}

// Keep build-time and test dependencies on their own classpaths.
val roomCompiler by configurations.creating {
    isCanBeResolved = false
    attributes.attribute(Usage.USAGE_ATTRIBUTE, objects.named(Usage.JAVA_RUNTIME))
    outgoing.capability("${project.group}:CommonORM-room-compiler:${project.version}")
}

val roomTesting by configurations.creating {
    isCanBeResolved = false
    attributes.attribute(Usage.USAGE_ATTRIBUTE, objects.named(Usage.JAVA_RUNTIME))
    outgoing.capability("${project.group}:CommonORM-room-testing:${project.version}")
}

dependencies {
    api(libs.androidx.room.runtime)
    api(libs.androidx.room.ktx)
    api(libs.androidx.room.paging)
    roomCompiler(libs.androidx.room.compiler)
    roomTesting(libs.androidx.room.testing)
}

afterEvaluate {
    val release = components["release"] as AdhocComponentWithVariants
    listOf(roomCompiler, roomTesting).forEach { configuration ->
        release.addVariantsFromConfiguration(configuration) {
            mapToMavenScope("runtime")
            mapToOptional()
        }
    }
    publishing {
        publications {
            create<MavenPublication>("release") {
                from(release)
            }
        }
    }
}
