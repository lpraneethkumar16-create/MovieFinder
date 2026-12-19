import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose) // Compose compiler (needed since Kotlin 2.0)
    alias(libs.plugins.ksp)            // annotation processing for Hilt (faster than kapt)
    alias(libs.plugins.hilt)           // Hilt Gradle plugin: rewrites @AndroidEntryPoint classes
    alias(libs.plugins.kotlin.serialization) // @Serializable navigation routes
}

// Read the OMDb API key from local.properties (git-ignored), so the secret never reaches GitHub.
// Interview point: this keeps the key out of source control. It is still inside the APK,
// so for a real product you'd proxy through your own backend; for a demo this is the standard approach.
val localProps = Properties().apply {
    val file = rootProject.file("local.properties")
    if (file.exists()) file.inputStream().use { load(it) }
}
val omdbApiKey: String = localProps.getProperty("OMDB_API_KEY") ?: ""

android {
    namespace = "com.praneeth.moviefinder"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.praneeth.moviefinder"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        // Becomes BuildConfig.OMDB_API_KEY, added to every request by an interceptor in Layer 2.
        buildConfigField("String", "OMDB_API_KEY", "\"$omdbApiKey\"")
    }

    buildTypes {
        release {
            isMinifyEnabled = false // we turn on R8 in Layer 8
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.lifecycle.runtime.compose)   // collectAsStateWithLifecycle()
    implementation(libs.androidx.hilt.navigation.compose)     // hiltViewModel()
    implementation(libs.coil.compose)                         // AsyncImage for posters
    implementation(libs.androidx.navigation.compose)          // NavHost, type-safe routes
    implementation(libs.kotlinx.serialization.json)

    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material.icons.core) // Search / Favorite icons for the bottom bar
    debugImplementation(libs.androidx.compose.ui.tooling)

    implementation(libs.gson)
    implementation(libs.retrofit)
    implementation(libs.retrofit.converter.gson)
    implementation(libs.okhttp.logging.interceptor)

    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)
    // Upgrades the metadata reader inside Hilt's processor so it understands Kotlin 2.5 classes.
    // Remove once a newer Hilt release ships an updated kotlin-metadata-jvm.
    ksp(libs.kotlin.metadata.jvm)
}
