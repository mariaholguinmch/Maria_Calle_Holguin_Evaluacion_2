import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.example.maria_calle_holguin_evaluacion_2"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.maria_calle_holguin_evaluacion_2"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        viewBinding = true
    }

    // 🔹 Alinear Java (Android/Java) a 17
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    // 🔹 En Kotlin 2.x, NO uses jvmTarget aquí; está deprecado.
    kotlinOptions {
        // vacío a propósito
    }
}

// 🔹 Alinear Kotlin (Kotlin compiler) a 17 con la nueva DSL
tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_17)  // constante correcta en Kotlin 2.x
        // freeCompilerArgs.add("-Xjsr305=strict") // opcional
    }
}

dependencies {
    implementation("androidx.fragment:fragment-ktx:1.6.2")
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")
    implementation("androidx.constraintlayout:constraintlayout:2.2.0")
    testImplementation("junit:junit:4.13.2")

    // Navigation
    implementation("androidx.navigation:navigation-fragment-ktx:2.7.5")
    implementation("androidx.navigation:navigation-ui-ktx:2.7.5")

    // Lifecycle
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.4")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.4")

    // DataStore
    implementation("androidx.datastore:datastore-preferences:1.1.1")

    // Coroutines (recomendado para viewModelScope y collectLatest)
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")

}



