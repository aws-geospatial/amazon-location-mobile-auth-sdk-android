// Consumer project for the e2e tests. It depends on the auth SDK the way an
// app does, so the tests exercise the SDK as customers get it:
//
//   - authSdkVersion unset: the library in the parent build (this commit),
//     substituted through a composite build, for the release gate.
//   - -PauthSdkVersion=<x.y.z>: that version from Maven Central, for the
//     post-release check and the daily canary.

pluginManagement {
  repositories {
    google()
    mavenCentral()
    gradlePluginPortal()
  }
}

dependencyResolutionManagement {
  repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
  repositories {
    google()
    mavenCentral()
  }
}

rootProject.name = "auth-sdk-e2e"
include("app")

if (providers.gradleProperty("authSdkVersion").orNull.isNullOrEmpty()) {
  includeBuild("..") {
    dependencySubstitution {
      substitute(module("software.amazon.location:auth")).using(project(":library"))
    }
  }
}
