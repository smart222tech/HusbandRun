plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }

android {
    namespace = "com.pvul.husbandrun"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.pvul.husbandrun"
        minSdk = 23
        targetSdk = 36
        versionCode = 4
        versionName = "1.4"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}
