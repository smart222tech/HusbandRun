plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }

android {
    namespace = "com.pvul.husbandrun"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.pvul.husbandrun"
        minSdk = 24
        targetSdk = 36
        versionCode = 10
        versionName = "1.4.6"
    }

    signingConfigs {
        create("release") {
            // The keystore is supplied by GitHub Actions secrets at build time.
            val keystorePath = System.getenv("UPLOAD_KEYSTORE_PATH")
            if (!keystorePath.isNullOrBlank()) {
                storeFile = file(keystorePath)
            }
            storePassword = System.getenv("ANDROID_UPLOAD_KEYSTORE_PASSWORD") ?: ""
            keyAlias = System.getenv("ANDROID_UPLOAD_KEY_ALIAS") ?: ""
            keyPassword = System.getenv("ANDROID_UPLOAD_KEY_PASSWORD") ?: ""
        }
    }

    buildTypes {
        getByName("release") {
            if (!System.getenv("UPLOAD_KEYSTORE_PATH").isNullOrBlank()) {
                signingConfig = signingConfigs.getByName("release")
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}
