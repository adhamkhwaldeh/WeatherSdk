import shadow.bundletool.com.android.AndroidXConstants

plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.dokka)
    id("kotlin-parcelize")
    id("kotlin-kapt")
    id("maven-publish")
}

android {
    namespace = "com.sons.jawad.mainlibrary"
    compileSdk = 36

    defaultConfig {
        minSdk = 24
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    publishing {
        singleVariant("release") {
            withSourcesJar()
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android.txt"),
                "proguard-rules.pro",
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlin {
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
        }
    }

    java {
        toolchain {
            languageVersion.set(JavaLanguageVersion.of(17))
        }
    }

    buildFeatures {
        dataBinding = true
        resValues = true
        buildConfig = true
    }
}

dependencies {
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.recyclerview)
//    implementation "androidx.legacy:legacy-support-v4:${LEGACY_SUPPORT_VERSION}"
    implementation(libs.androidx.cardview)
//    implementation("androidx.percentlayout:percentlayout:$PERCENTLAYOUT_VERSION")

//    implementation "org.jetbrains.kotlin:kotlin-stdlib:${kotlin_version}"
//    implementation "org.jetbrains.kotlin:kotlin-reflect:${kotlin_version}"

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}

afterEvaluate {
    publishing {
        publications {
            create<MavenPublication>("release") {
                from(components["release"])
                groupId = "com.sons.jawad"
                artifactId = "mainlibrary"
                version = "1.0.0"
            }
        }
    }
}

dokka {
    moduleName.set("mainlibrary")
    dokkaPublications.html {
        outputDirectory.set(layout.buildDirectory.dir("dokkaDir"))
    }

    dokkaSourceSets.main {
        sourceRoots.from("src/main/java")
        skipEmptyPackages.set(true)
        reportUndocumented.set(true)
        skipDeprecated.set(true)
        jdkVersion.set(17)
    }
}
