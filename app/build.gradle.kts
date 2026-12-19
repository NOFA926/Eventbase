
plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.event_base"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.event_base"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {

    implementation("androidx.appcompat:appcompat:1.7.0")

    implementation("com.google.android.material:material:1.12.0")

    implementation("androidx.activity:activity:1.10.0")

    implementation("androidx.constraintlayout:constraintlayout:2.2.0")

    implementation("androidx.fragment:fragment:1.8.5")

    // Glide for online event pictures
    implementation("com.github.bumptech.glide:glide:4.16.0")
}
