plugins {
    alias(libs.plugins.android.application)
    // Reads app/google-services.json so the app knows which Firebase project to use
    alias(libs.plugins.google.services)
}

android {
    namespace = "com.uol.lostfound"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.uol.lostfound"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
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
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)

    // Lab 7 — list of cards
    implementation(libs.recyclerview)
    implementation(libs.cardview)

    // Lab 9 — Firebase Realtime Database through the Firebase BoM
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.database)
}
