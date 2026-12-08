plugins { id("com.android.application") }
android {
    namespace = "com.example.moonnight"
    compileSdk = 34
    defaultConfig {
        applicationId = "com.example.moonnight"
        minSdk = 34
        targetSdk = 34
        versionCode = 4
        versionName = "1.3"
    }
    buildTypes {
        debug { isMinifyEnabled = true }
        release { isMinifyEnabled = true; isShrinkResources = false }
    }
}
