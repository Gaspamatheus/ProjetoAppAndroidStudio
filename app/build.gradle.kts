plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.blocaodenotas"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.blocaodenotas"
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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation("androidx.appcompat:appcompat:1.7.1")
    implementation("com.google.android.material:material:1.13.0")
    // RecyclerView
    implementation ("androidx.recyclerview:recyclerview:1.3.2")
// Lifecycle
    implementation ("androidx.lifecycle:lifecycle-livedata:2.8.4")
    implementation ("androidx.lifecycle:lifecycle-viewmodel:2.8.4")
// Room (Java)
    implementation ("androidx.room:room-runtime:2.6.1")
    annotationProcessor ("androidx.room:room-compiler:2.6.1")
    implementation(libs.appcompat)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}