plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.dokka)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.detekt)
    id("kotlin-kapt")
}
android {
    namespace = "com.adham.weatherSample"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.adham.weatherSample"
        minSdk = 30
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
        multiDexEnabled = true
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
            packagingOptions {
                jniLibs {
                    useLegacyPackaging = false
                }
            }
        }
        debug {
            enableUnitTestCoverage = true
            enableAndroidTestCoverage = true
            packagingOptions {
                jniLibs {
                    useLegacyPackaging = false
                }
            }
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
        compose = true
        buildConfig = true
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
            excludes += "META-INF/NOTICE.md"
            excludes += "META-INF/LICENSE.md"
            excludes += "META-INF/LICENSE-notice.md"
            excludes += "mockito-extensions/org.mockito.plugins.MemberAccessor"
        }
    }

//    lintOptions {
// //        abortOnError false
// //        disable 'UnusedResources' //
//    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(platform(libs.kotlin.bom))
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material.icons.extended)
    implementation(libs.androidx.compose.material3.adaptive.navigation.suite)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.androidx.compose.foundation)
    implementation(libs.androidx.compose.ui.ui)
    implementation(libs.androidx.compose.material3.material3)
    implementation(libs.androidx.compose.ui.ui.graphics)
    implementation(libs.androidx.compose.ui.ui.tooling.preview)

    implementation(libs.androidx.datastore)
    implementation(libs.androidx.datastore.preferences)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)

    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.ui.tooling)
    debugImplementation(libs.ui.test.manifest)
    debugImplementation(libs.leakcanary.android)

    implementation(libs.androidx.compose.runtime.livedata)

    //region Koin
    implementation(libs.koin.core)
    implementation(libs.koin.android)
    implementation(libs.koin.androidx.compose)

    implementation(libs.maps.compose)
    implementation(libs.play.services.maps)
    implementation(libs.play.services.location)
    implementation(libs.kotlinx.coroutines.play.services)

    implementation(libs.androidx.work.runtime.ktx)
    implementation(libs.koin.androidx.workmanager)

    api(project(":CommonLibrary"))
    api(project(":WeatherSDK"))
//    api(project(":billing-ads"))

    //region Testing package

    androidTestImplementation(libs.core.testing)
    androidTestImplementation(libs.core)
    testImplementation(libs.core)
    testImplementation(libs.kotlinx.coroutines.test)
    testImplementation(libs.core.testing)

    androidTestImplementation(libs.androidx.runner)
    androidTestUtil(libs.androidx.orchestrator)

    testImplementation(libs.hamcrest.all)
    testImplementation(libs.mockito.core)

    implementation(libs.mockk.mockk.android)
    testImplementation(libs.mockk)
    androidTestImplementation(libs.mockk.mockk.android)
    testImplementation(libs.truth)
    androidTestImplementation(libs.androidx.compose.ui.ui.test.junit4)
    androidTestImplementation(libs.androidx.uiautomator)
    testImplementation(libs.robolectric)

    detektPlugins(libs.detekt)

    // Documentation
    implementation(libs.dokka.gradle.plugin)
    dokkaPlugin(libs.android.documentation.plugin)
    dokkaPlugin(libs.mathjax.plugin)
    dokkaHtmlPlugin(libs.kotlin.as1.java.plugin)
    dokka(project(":WeatherSDK"))

    // Having the actual dependency helps, instead of removing it by accident
    // when adding the fix originally present, which is also not needed anymore.

//    testImplementation 'org.mockito.kotlin:mockito-kotlin:5.4.0'
//    androidTestImplementation 'org.mockito.kotlin:mockito-kotlin:5.4.0'

//    implementation "io.mockk:mockk:1.13.5"
//    implementation "org.mockito:mockito-core:5.15.2" // For pure unit tests
//    implementation "org.mockito:mockito-inline:5.2.0" // For final classes or static methods
//    implementation "org.mockito:mockito-android:5.15.2"
//    implementation("org.mockito:mockito-android:")

//    testImplementation "io.mockk:mockk:1.13.5"
//    testImplementation "org.mockito:mockito-core:5.15.2" // For pure unit tests
//    testImplementation "org.mockito:mockito-inline:5.2.0" // For final classes or static methods
//    testImplementation "org.mockito:mockito-android:5.5.0"
//    testImplementation "org.mockito:mockito-android:5.15.2"

//    androidTestImplementation "io.mockk:mockk:1.13.5"
//    androidTestImplementation "org.mockito:mockito-core:5.15.2" // For pure unit tests
//    androidTestImplementation "org.mockito:mockito-inline:5.2.0"
    // For final classes or static methods
//    androidTestImplementation "org.mockito:mockito-android:5.5.0"
//    androidTestImplementation "org.mockito:mockito-android:5.15.2"
//    androidTestImplementation 'com.squareup.retrofit2:retrofit-mock:2.11.0'

//    testImplementation ("org.mockito.kotlin:mockito-kotlin:$latest_version")
    // For Android instrumentation tests
//    implementation(libs.androidx.benchmark.macro)
//    androidTestImplementation(libs.androidx.benchmark.macro)
//    androidTestImplementation(libs.androidx.benchmark.junit4)
}

subprojects {
    apply(plugin = "org.jetbrains.dokka")
}

dokka {
    moduleName.set("App")
    dokkaPublications.html {
        outputDirectory.set(layout.buildDirectory.dir("dokkaDir"))
    }

    dokkaSourceSets.main {
        // Only set the actual Kotlin/Java dirs once
        sourceRoots.from("src/main/java")
//    dokkaSourceSets.named("main") {
        includes.from("IntegrationGuide.md")
        skipEmptyPackages.set(true)
//        includeNonPublic.set(false)
//        includes.from("IntegrationGuide.md")
        sourceLink {
//            localDirectory.set(file("src/main/java"))
            remoteUrl("https://github.com/adhamkhwaldeh/WeatherSdk/tree/main/app/src/main/java")
            remoteLineSuffix.set("#L")
        }

        reportUndocumented.set(true) // Warn about undocumented public APIs
        skipDeprecated.set(true) // Exclude deprecated elements
        suppress.set(false) // Include suppressed elements
        sourceRoots.from(file("src/main/java"))
        sourceRoots.from("src/main/java")
        jdkVersion.set(17)
    }
}
