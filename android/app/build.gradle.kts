plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "tv.gliffy.deckdollar"
    compileSdk = 35
    defaultConfig {
        applicationId = "tv.gliffy.deckdollar"
        minSdk = 24
        targetSdk = 35
        versionCode = 12
        versionName = "4.2"
    }
    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}
dependencies {
    implementation("androidx.webkit:webkit:1.11.0")
}
