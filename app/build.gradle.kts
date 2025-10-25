// build.gradle.kts (Module: app)

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.tecsup.servicios"
    compileSdk = 36 // Usando la variable 'release' de tu configuración


    defaultConfig {
        applicationId = "com.tecsup.servicios"
        minSdk = 24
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
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    // -------------------------------------------------------------------
    // 🔥 CORE: Usamos el BOM definido en el TOML (2024.09.00)
    // Esto asegura que todas las dependencias de Compose usen la misma versión.
    implementation(platform(libs.androidx.compose.bom))

    // Dependencia CLAVE para LazyColumn. Es vital que use el BOM.
    implementation("androidx.compose.foundation:foundation")
    // -------------------------------------------------------------------

    // Compose
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)

    // Activity Compose
    implementation(libs.androidx.activity.compose)

    // ViewModel Compose (Usamos la versión 2.9.4 del TOML para runtime-ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    // La dependencia de viewmodel-compose no estaba en el TOML, la mantenemos explícita
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")

    // Retrofit (Versiones actualizadas)
    implementation("com.squareup.retrofit2:retrofit:3.0.0")
    implementation("com.squareup.retrofit2:converter-gson:3.0.0")

    // Coroutines (Actualizadas)
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")

    // Core (Usamos la versión del TOML: 1.17.0)
    implementation(libs.androidx.core.ktx)

    // Testing
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}