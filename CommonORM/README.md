# CommonORM

CommonORM is an Android library that provides `com.github.adhamkhwaldeh.commonorm.dao.BaseDao<T>` and manages the Room dependencies used by WeatherSDK. The base DAO provides single-entity and batch insert, update, and delete operations. Insert and update use Room's `REPLACE` conflict strategy.

## Use in another project

Add `google()` and `mavenCentral()` to dependency resolution, along with the Maven repository that hosts CommonORM. For a local release, run `./gradlew :CommonORM:publishToMavenLocal`, add `mavenLocal()`, and use the version in [the module build file](build.gradle.kts).

For JitPack, add the repository below to `dependencyResolutionManagement.repositories` in `settings.gradle.kts` and use the repository tag that contains CommonORM as `commonOrmVersion`.

```kotlin
maven("https://jitpack.io") {
    metadataSources {
        gradleMetadata()
        mavenPom()
    }
}
```

```kotlin
val commonOrmVersion = "1.0.0" // Local publication version. Use the repository tag for JitPack.
val commonOrm = "com.github.adhamkhwaldeh.WeatherSdk:CommonORM:$commonOrmVersion"

dependencies {
    implementation(commonOrm)
}
```

Room runtime, Kotlin extensions, and Paging integration are available through this dependency. To define a DAO, extend `BaseDao<YourEntity>` from an interface annotated with `@Dao`.

In a module that defines Room DAOs or databases, enable your processor and add the compiler variant. The example uses KSP. Use `kapt` for a module that uses KAPT, or `annotationProcessor` for Java. Add the test variant when you use Room's testing helpers. Both variants require a Maven repository that serves Gradle Module Metadata.

```kotlin
dependencies {
    ksp(commonOrm) {
        capabilities { requireCapability("com.github.adhamkhwaldeh.WeatherSdk:CommonORM-room-compiler") }
    }
    testImplementation(commonOrm) {
        capabilities { requireCapability("com.github.adhamkhwaldeh.WeatherSdk:CommonORM-room-testing") }
    }
}
```

## Update Room

Change `roomRuntime` in [the version catalog](../gradle/libs.versions.toml), then publish a new CommonORM version. Consumers update their `commonOrmVersion` to pick up the runtime, compiler, and test dependencies from that release.
