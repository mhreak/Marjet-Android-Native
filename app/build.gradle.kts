
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.hilt.android)
    id("org.jetbrains.kotlin.kapt")

//    alias(libs.plugins.ksp)

}


android {
    namespace = "com.hadiradan.marjet"
    compileSdk {
        version = release(35)
    }
    buildToolsVersion = "36.1.0"


    defaultConfig {
        applicationId = "com.hadiradan.marjet"
        minSdk = 26
        targetSdk = 35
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
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    kotlin {
        jvmToolchain(21)
    }

    buildFeatures {
        compose = true
    }

    splits {
        abi {
            isEnable = true
            reset()
            include("armeabi-v7a","arm64-v8a", "x86_64")
            isUniversalApk = false
        }
    }

}

dependencies {
    implementation(libs.androidx.core.ktx)
//    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)

    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    //navigation
    implementation(libs.androidx.navigation.compose)

    //DataStore
    implementation(libs.androidx.datastore.preferences)


    // Hilt core
    implementation(libs.hilt.android)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.compose.foundation.layout)
//    ksp(libs.hilt.compiler)   // ✅ جایگزین kapt

    kapt(libs.dagger.compiler)
    kapt(libs.hilt.compiler)
    // Hilt + Compose
    implementation(libs.hilt.navigation.compose)

    //icons

    implementation(libs.compose.material.icons.core)
    implementation(libs.compose.material.icons.extended)

    //Retrofit
    implementation(libs.retrofit)
    implementation(libs.retrofit.gson)

    // Paging 3
    implementation(libs.androidx.paging.runtime)
    implementation(libs.androidx.paging.compose)

    implementation(libs.logging.interceptor)


/*    implementation(libs.compose.material.icons.core)
    implementation(libs.compose.material.icons.extended)*/

    implementation (libs.androidx.constraintlayout)
    implementation (libs.play.services.location)
    implementation (libs.play.services.gcm)
    implementation (libs.bundles.neshan)

    //coil
    implementation (libs.coil.compose)
//    implementation("io.coil-kt:coil-compose:2.6.0")

    testImplementation(libs.junit)

    //reorderable
    implementation(libs.reorderable)
    implementation(libs.easyqrscan)

    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)

    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}