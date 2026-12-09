import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
}

// Optional release signing: create keystore.properties in the project root (see keystore.properties.example).
// It is git-ignored, so no secrets live in the repository. Without it the release bundle is built unsigned
// and can be signed afterwards (Android Studio: Build > Generate Signed App Bundle, or jarsigner/bundletool).
val keystorePropsFile = rootProject.file("keystore.properties")
val keystoreProps = Properties().apply {
    if (keystorePropsFile.exists()) {
        keystorePropsFile.inputStream().use { load(it) }
    }
}

android {
    namespace = "com.evg.beatlab"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.evg.beatlab"
        minSdk = 23
        targetSdk = 36
        versionCode = 9
        versionName = "3.4"
    }

    signingConfigs {
        if (keystorePropsFile.exists()) {
            create("release") {
                storeFile = rootProject.file(keystoreProps.getProperty("storeFile"))
                storePassword = keystoreProps.getProperty("storePassword")
                keyAlias = keystoreProps.getProperty("keyAlias")
                keyPassword = keystoreProps.getProperty("keyPassword")
            }
        }
    }

    buildTypes {
        release {
            // R8 is off on purpose: the audio engine was verified in exactly this form and nothing needs shrinking.
            isMinifyEnabled = false
            isShrinkResources = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            if (keystorePropsFile.exists()) {
                signingConfig = signingConfigs.getByName("release")
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}
