plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.bookexplorer"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.bookexplorer"
        minSdk = 33
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {

    // Core Android & Compose
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom)) // Manages Compose library versions
    implementation(libs.bundles.compose.essentials) // Core Compose libraries.ui
    implementation(libs.androidx.navigation.compose) // For Compose navigation
    implementation(libs.androidx.compose.material.icons.extended) // For icons


    // Coil (Image Loading)
    implementation(libs.coil.compose) // Core Coil library
    implementation(libs.coil.network) // Coil integration for Jetpack Compose


// Koin (Dependency Injection)
    implementation(libs.bundles.koin.main)
    implementation(libs.books) // Koin integration for Jetpack Compose

// Unit Testing
    testImplementation(libs.junit)                     // Core JUnit testing framework
    testImplementation(libs.bundles.koin.testing)         // Koin testing utilities for Android unit tests
    // Koin core testing utilities (if needed for pure JVM tests)

// Android Instrumented Testing (UI Tests)
    androidTestImplementation(platform(libs.androidx.compose.bom)) // Consistent Compose versions for tests
    androidTestImplementation(libs.androidx.junit)                 // AndroidX Test extensions for JUnit
    androidTestImplementation(libs.androidx.espresso.core)         // Espresso for UI testing
    androidTestImplementation(libs.androidx.ui.test.junit4)        // Compose UI testing rules

// Debugging & Tooling
    debugImplementation(libs.androidx.ui.tooling)            // For Compose Layout Inspector, etc.
    debugImplementation(libs.androidx.ui.test.manifest)      // Test manifest utilities for debug builds

}