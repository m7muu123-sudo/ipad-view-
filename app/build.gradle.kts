plugins {
    id("com.android.application")
}

android {
    namespace = "com.ipadview.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.ipadview.app"
        minSdk = 24
        targetSdk = 28
        versionCode = 1
        versionName = "1.0"
    }
}

dependencies {
    implementation("dev.rikka.shizuku:api:13.1.5")
}
