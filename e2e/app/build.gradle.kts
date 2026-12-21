plugins {
  id("com.android.library")
}

// A version is required to declare the dependency. When the parent build
// substitutes the library (see settings.gradle.kts), this value is ignored.
val authSdkVersion = providers.gradleProperty("authSdkVersion").orNull?.ifEmpty { null } ?: "local"

android {
  namespace = "software.amazon.location.auth.e2e"
  compileSdk = 37

  defaultConfig {
    minSdk = 24
    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    // scripts/run-e2e.sh passes the test values as environment variables.
    // Gradle project properties with dots in their names can't go through the
    // environment on Linux, where /bin/sh drops such variables before
    // ./gradlew starts Java.
    for (name in listOf("API_KEY", "AWS_REGION", "IDENTITY_POOL_ID", "TRACKER_NAME")) {
      System.getenv(name)?.let { testInstrumentationRunnerArguments[name] = it }
    }
  }

  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_1_8
    targetCompatibility = JavaVersion.VERSION_1_8
  }

}

kotlin {
  compilerOptions {
    jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_1_8)
  }
}

dependencies {
  androidTestImplementation("software.amazon.location:auth:$authSdkVersion")
  // The SDK expects the app to bring the AWS SDK clients it uses.
  androidTestImplementation("aws.sdk.kotlin:geoplaces:1.9.61")
  androidTestImplementation("aws.sdk.kotlin:location:1.9.61")
  androidTestImplementation("androidx.test:runner:1.6.2")
  androidTestImplementation("androidx.test.ext:junit:1.2.1")
}
