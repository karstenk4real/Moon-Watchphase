plugins { id("com.android.application") }
android {
    namespace = "com.example.moonnight"
    compileSdk = 34
    defaultConfig {
        applicationId = "com.example.moonnight"
        minSdk = 34
        targetSdk = 34
        versionCode = 3
        versionName = "1.2"
    }
    buildTypes {
        debug { isMinifyEnabled = true }
        release { isMinifyEnabled = true; isShrinkResources = false }
    }
}
