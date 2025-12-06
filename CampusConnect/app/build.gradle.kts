plugins {
    // ⚡ Plugin de Google Services (Firebase)
    id("com.google.gms.google-services")

    // Plugins estándar del proyecto
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.example.campusconnect"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.campusconnect"
        minSdk = 26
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

    // ------------------------------------------------------------
    // 📌 DEPENDENCIAS ESTÁNDAR (catálogo libs.*)
    // ------------------------------------------------------------
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)

    // ------------------------------------------------------------
    // 🎨 MATERIAL DESIGN 3 + UI MODERNA
    // ------------------------------------------------------------
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")

    // ------------------------------------------------------------
    // 🎬 LOTTIE (Animaciones: carga, éxito, pantallas)
    // ------------------------------------------------------------
    implementation("com.airbnb.android:lottie:6.3.0")

    // ------------------------------------------------------------
    // 🖼️ COIL (Carga moderna de imágenes)
    // ------------------------------------------------------------
    implementation("io.coil-kt:coil:2.5.0")

    // ------------------------------------------------------------
    // 🔥 FIREBASE AUTH + REALTIME DATABASE (con BOM)
    // ------------------------------------------------------------
    implementation(platform("com.google.firebase:firebase-bom:32.7.1"))
    implementation("com.google.firebase:firebase-auth-ktx")
    implementation("com.google.firebase:firebase-database-ktx")

    // ------------------------------------------------------------
    // 🌐 RETROFIT + GSON + COROUTINES
    // ------------------------------------------------------------
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")

    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")

    // ------------------------------------------------------------
    // 🧩 ANDROID UI EXTRA: FragmentKTX + RecyclerView
    // ------------------------------------------------------------
    implementation("androidx.fragment:fragment-ktx:1.6.2")
    implementation("androidx.recyclerview:recyclerview:1.3.2")

    // ------------------------------------------------------------
    // 🧪 TESTING
    // ------------------------------------------------------------
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}