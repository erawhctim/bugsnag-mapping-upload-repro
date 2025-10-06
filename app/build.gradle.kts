plugins {
    alias(libs.plugins.agpApp)
    id("kotlin-android")
    id("kotlin-parcelize")
    alias(libs.plugins.bugsnag)
    alias(libs.plugins.compose)
}

bugsnag { apiKey = "7668d1f65d2e008d835866efd222e6d1" }

android {
    namespace = "org.example"

    compileSdk = libs.versions.compileSdk.get().toInt()

    defaultConfig {
        applicationId = "org.example"
        minSdk = libs.versions.minSdk.get().toInt()
        targetSdk = libs.versions.targetSdk.get().toInt()
        versionCode = 1
        versionName = "1"

        vectorDrawables { useSupportLibrary = true }
        buildFeatures.buildConfig = true
    }

    flavorDimensions += "environment"
    productFlavors {
        create("dev") {
            applicationIdSuffix = ".dev"
            dimension = "environment"
            buildConfigField("String", "BUILD_ENVIRONMENT", "Dev")
        }
        create("staging") {
            applicationIdSuffix = ".staging"
            dimension = "environment"
            buildConfigField("String", "BUILD_ENVIRONMENT", "Staging")
        }
        create("production") {
            dimension = "environment"
            buildConfigField("String", "BUILD_ENVIRONMENT", "Production")
        }
    }

    bundle {
        language { enableSplit = true }
        density { enableSplit = true }
        abi { enableSplit = true }
    }

    buildFeatures {
        viewBinding = true
        compose = true
    }
}


dependencies {
    implementation(libs.bugsnagAndroid) {
        // No need to detect NDK crashes since we don't use the NDK
        exclude(group = "com.bugsnag", module = "bugsnag-plugin-android-ndk")
    }
}
