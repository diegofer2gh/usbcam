import java.util.Properties

plugins {
    id("com.android.application")
}

val keystoreProperties = Properties().apply {
    val f = rootProject.file("keystore.properties")
    if (f.exists()) f.inputStream().use { load(it) }
}

android {
    // The decompiled sources still live in the original `com.ankai` packages because the
    // vendor's native library (libidvr.so) registers its JNI methods by those class names.
    namespace = "com.die2ff.usbcam"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.die2ff.usbcam"
        minSdk = 21
        targetSdk = 28
        versionCode = 50004
        versionName = "1.2.1"

        ndk {
            // The vendor only ships armeabi-v7a native code.
            abiFilters += "armeabi-v7a"
        }

        // In-app updater: latest published release of this project's own GitHub repository.
        buildConfigField(
            "String", "UPDATE_API_URL",
            "\"https://api.github.com/repos/diegofer2gh/usbcam/releases/latest\""
        )
        buildConfigField(
            "String", "ISSUE_URL",
            "\"https://github.com/diegofer2gh/usbcam/issues/new\""
        )
    }

    signingConfigs {
        // Force V1+V2+V3 signing so Android 10 file-manager sideloading works.
        named("debug") {
            enableV1Signing = true
            enableV2Signing = true
            enableV3Signing = true
        }
        if (keystoreProperties.getProperty("storeFile") != null) {
            create("release") {
                storeFile = file(keystoreProperties.getProperty("storeFile"))
                storePassword = keystoreProperties.getProperty("storePassword")
                keyAlias = keystoreProperties.getProperty("keyAlias")
                keyPassword = keystoreProperties.getProperty("keyPassword")
                enableV1Signing = true
                enableV2Signing = true
                enableV3Signing = true
            }
        }
    }

    buildTypes {
        debug {
            signingConfig = signingConfigs.getByName("debug")
        }
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            signingConfig = signingConfigs.findByName("release")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        buildConfig = true
        aidl = false
        renderScript = false
        shaders = false
    }

    // The vendor code relies on the old Android support APIs and on Java 8 desugaring.
    lint {
        abortOnError = false
        checkReleaseBuilds = false
    }

    packaging {
        jniLibs {
            // Keep the vendor .so uncompressed and page-aligned.
            useLegacyPackaging = false
        }
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }

    sourceSets {
        getByName("main") {
            java.srcDirs("src/main/java")
            res.srcDirs("src/main/res")
            assets.srcDirs("src/main/assets")
            jniLibs.srcDirs("src/main/jniLibs")
            manifest.srcFile("src/main/AndroidManifest.xml")
        }
    }
}

// The decompiled app is pure framework code (it ships its own FileProvider and its own
// AIDL stubs), so no AndroidX or support library is required.
dependencies {
    testImplementation("junit:junit:4.13.2")
    // Real org.json for the local unit tests (android.jar only ships stubs).
    testImplementation("org.json:json:20240303")
}
