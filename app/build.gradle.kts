plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.wuxuanan.interviewstockboardxml"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.wuxuanan.interviewstockboardxml"
        minSdk = 28
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    viewBinding {
        enable = true
    }
}

dependencies {
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    // Retrofit 本體（2.6.0+ 已原生支援 suspend 協程）
    implementation(libs.retrofit) //

    // JSON Converter（依專案選一種即可）
    implementation(libs.converter.gson) //

    // 除錯用：OkHttp Log 攔截器（選用）
    implementation(libs.logging.interceptor) //

    implementation(libs.navigation.fragment.ktx)
    implementation(libs.navigation.ui.ktx)
    implementation(libs.lifecycle.viewmodel.ktx)
    implementation(libs.lifecycle.runtime.ktx)
}
