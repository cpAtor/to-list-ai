plugins {
    id("com.android.application")
    id("com.google.devtools.ksp")
}

android {
    namespace = "ai.tolist.proof"
    compileSdk = 37

    defaultConfig {
        applicationId = "ai.tolist.proof"
        minSdk = 29
        targetSdk = 36
        versionCode = 2
        versionName = "0.2"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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

}

ksp {
    arg("appfunctions:aggregateAppFunctions", "true")
}

dependencies {
    implementation("androidx.core:core-ktx:1.19.0")
    implementation("androidx.appfunctions:appfunctions:1.0.0-alpha10")
    ksp("androidx.appfunctions:appfunctions-compiler:1.0.0-alpha10")
    testImplementation("junit:junit:4.13.2")
}
