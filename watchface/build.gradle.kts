plugins { id("com.android.application") }
android {
    namespace = "com.example.moonnight"
    compileSdk = 34
    defaultConfig {
        applicationId = "com.example.moonnight"
        minSdk = 34
        targetSdk = 34
        versionCode = 7
        versionName = "1.6"
    }
    buildTypes {
        debug { isMinifyEnabled = true }
        release { isMinifyEnabled = true; isShrinkResources = false }
    }
}
