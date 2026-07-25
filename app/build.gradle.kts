plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.google.services)
}

val versionMajor = 1
val versionMinor = 3
val versionPatch = 0

android {
    namespace = "fr.smarquis.applinks"
    compileSdk = 37
    defaultConfig {
        applicationId = "fr.smarquis.applinks"
        minSdk = 24
        targetSdk = 37
        versionCode = versionMajor * 1000000 + versionMinor * 10000 + versionPatch
        versionName = "$versionMajor.$versionMinor.$versionPatch"
    }
    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation(platform(libs.firebase.bom))
    implementation(libs.androidx.coordinatorlayout)
    implementation(libs.androidx.transition.ktx)
    implementation(libs.firebase.dynamic.links)
    implementation(libs.firebase.analytics)
    implementation(libs.installreferrer)
    implementation(libs.localbroadcastmanager)
    testImplementation(libs.junit)
}
