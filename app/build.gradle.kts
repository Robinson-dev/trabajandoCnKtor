plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    id("com.android.application")
    // ¡Esta es la CLAVE para que funcionen las data classes y Room!
    kotlin("kapt")
    kotlin("android")
}

android {
    namespace = "cl.arriagada.trabajandocnktor"
    compileSdk = 36

    defaultConfig {
        applicationId = "cl.arriagada.trabajandocnktor"
        minSdk = 28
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
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.room.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    // Ktor Core: El corazón de Ktor
    implementation("io.ktor:ktor-server-core:2.3.9") // ¡Verifica la última versión estable!

    // Ktor Netty: El motor que hará correr el servidor (el embeddedServer)
    implementation("io.ktor:ktor-server-netty:2.3.9")

    // Ktor Routing: Para manejar las rutas (el get("/") { ... })
    implementation("io.ktor:ktor-server-content-negotiation:2.3.9")

    // Opcional pero muy útil, para manejar JSON
    implementation("io.ktor:ktor-serialization-kotlinx-json:2.3.9")

    // Si usas el DSL de Kotlin para el archivo (build.gradle.

    // Room
    val room_version = "2.6.1" // Usa la versión estable actual
    implementation("androidx.room:room-runtime:$room_version")

    // **kapt** es donde Room genera el código de las Entidades y DAOs
    kapt("androidx.room:room-compiler:$room_version")

    // Soporte para Corrutinas y Flow (ESENCIAL en Kotlin moderno)
    implementation("androidx.room:room-ktx:$room_version")
}