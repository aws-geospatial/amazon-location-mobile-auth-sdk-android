plugins {
  id("com.android.library")
  id("org.jetbrains.kotlin.android")
}

// A version is required to declare the dependency. When the parent build
// substitutes the library (see settings.gradle.kts), this value is ignored.
val authSdkVersion = providers.gradleProperty("authSdkVersion").orNull?.ifEmpty { null } ?: "local"

android {
  namespace = "software.amazon.location.auth.e2e"
  compileSdk = 34

  defaultConfig {
    minSdk = 24
    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
  }

  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_1_8
    targetCompatibility = JavaVersion.VERSION_1_8
  }

  kotlinOptions {
    jvmTarget = "1.8"
  }
}

dependencies {
  androidTestImplementation("software.amazon.location:auth:$authSdkVersion")
  // The SDK expects the app to bring the AWS SDK clients it uses.
  androidTestImplementation("aws.sdk.kotlin:geoplaces:1.3.65")
  androidTestImplementation("aws.sdk.kotlin:location:1.3.65")
  androidTestImplementation("androidx.test:runner:1.6.2")
  androidTestImplementation("androidx.test.ext:junit:1.2.1")
}
