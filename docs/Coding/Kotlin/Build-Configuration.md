# Gradle Configurations

## 1 Root Level

```kotlin
// build.gradle.kts (root)

plugins {
    id("com.android.application") version "8.2.0" apply false
    kotlin("android") version "1.9.0" apply false
}

allprojects {
    repositories {
        google()
        mavenCentral()
    }
}

tasks.register("clean", Delete::class) {
    delete(rootProject.buildDir)
}
```

## 2 App Level

```kotlin
// build.gradle.kts
plugins {
    id("com.android.application")
    kotlin("android")
}

android {
    namespace = "com.example.pokemonengine"
    compileSdk = 34
    
    defaultConfig {
        applicationId = "com.example.pokemonengine"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    
    kotlinOptions {
        jvmTarget = "17"
        freeCompilerArgs += listOf(
            "-Xopt-in=kotlin.ExperimentalStdlibApi"
        )
    }
    
    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            // Strip debug symbols
            packagingOptions {
                exclude("**.so")
            }
        }

        debug {
            isMinifyEnabled = false
            debuggable = true
        }
    }

    packagingOptions {
        resources {
            excludes += listOf(
                "META-INF/LICENSE",
                "META-INF/NOTICE"
            )
        }
    }
}

dependencies {
    // Core Android
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("androidx.core:core-ktx:1.12.0")

    // FlatBuffers
    implementation("com.google.flatbuffers:flatbuffers-kotlin:24.0.0")

    // Testing
    testImplementation("junit:junit:4.13.2")
    testImplementation("org.mockito.kotlin:mockito-kotlin:5.0.0")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit:1.9.0")

    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
}

// ========== FlatBuffer Compilation Task ==========
tasks.register("compileFlatBuffers") {
    description = "Compile FlatBuffer schemas to Kotlin"
    group = "build"

    doLast {
        val schemaDir = file("${projectDir}/../../schemas")
        val outputDir = file("${projectDir}/src/main/java")

        if (!schemaDir.exists()) {
            println("Schema directory not found: ${schemaDir.absolutePath}")
            return@doLast
        }

        schemaDir.listFiles { file ->
            file.name.endsWith(".fbs")
        }?.forEach { schema ->
            println("Compiling ${schema.name}...")
            
            val cmd = arrayOf(
                "flatc",
                "--kotlin",
                "--binary",
                "-o", outputDir.absolutePath,
                schema.absolutePath
            )

            val process = ProcessBuilder(*cmd).start()
            val exitCode = process.waitFor()

            if (exitCode != 0) {
                val error = process.errorStream.bufferedReader().readText()
                throw GradleException("FlatBuffer compilation failed: $error")
            }
        }

        println("FlatBuffer compilation complete!")
    }
}

// Run FlatBuffer compilation before build
tasks.getByName("preBuild").dependsOn("compileFlatBuffers")

// ========== Asset Compression Task ==========
tasks.register("compressAssets") {
    description = "Compress map and audio assets"
    group = "build"

    doLast {
        val assetsDir = file("${projectDir}/src/main/assets")
        val mapsDir = file("${assetsDir}/maps")

        mapsDir.listFiles { file ->
            file.name.endsWith(".bin")
        }?.forEach { mapFile ->
            // Compress using zlib
            println("Compressing ${mapFile.name}...")
            // TODO: Implement compression
        }
    }
}
```
