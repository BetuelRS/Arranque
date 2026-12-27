import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    // Aplica o plugin da Firebase nesta app. Sem versão: já foi declarada na raiz.
    alias(libs.plugins.google.services)
    // Aplica o KSP nesta app: gera o código da Room.
    alias(libs.plugins.ksp)
}

val localProperties = Properties().apply {
    load(rootProject.file("local.properties").inputStream())
}

android {
    namespace = "pt.betuel.arranque"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "pt.betuel.arranque"
        minSdk = 26
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        manifestPlaceholders["MAPS_API_KEY"] =
            localProperties.getProperty("MAPS_API_KEY") ?: ""
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)

    // Firebase: platform() diz ao Gradle que a BoM é uma lista de versões, não uma biblioteca.
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.auth)      // contas (registo e login)
    implementation(libs.firebase.firestore) // base de dados na nuvem

    // Google Maps
    implementation(libs.maps.compose)

    // Google Play services
    implementation(libs.play.services.location) // localização (Fused Location Provider)

    // Room (base de dados local)
    implementation(libs.androidx.room3.runtime)
    ksp(libs.androidx.room3.compiler) // só corre na compilação, não vai dentro da app
}