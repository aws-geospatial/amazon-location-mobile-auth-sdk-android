#!/usr/bin/env bash
# Copyright Amazon.com, Inc. or its affiliates. All Rights Reserved.
# SPDX-License-Identifier: Apache-2.0
#
# Runs the e2e tests in e2e/, a consumer Android project that depends on the
# auth SDK the way an app does, as instrumented tests on a connected device or
# emulator, against the live service.
#
# Usage: scripts/run-e2e.sh [version] [gradle options...]
#   version is "local" (default) to test the library in this checkout,
#   "latest" to test the newest release on Maven Central, or a released
#   version such as 1.1.2.
#
# Needs API_KEY, AWS_REGION, IDENTITY_POOL_ID and TRACKER_NAME, and a device
# that `adb devices` lists. Test reports are written to
# e2e/app/build/reports/androidTests/connected.

set -euo pipefail

REPO_ROOT="$(cd "$(dirname "$0")/.." && pwd)"
VERSION="${1:-local}"
shift || true

case "$VERSION" in
  local)
    SDK_VERSION=""
    echo "Testing the auth SDK in this checkout"
    ;;
  latest)
    SDK_VERSION="$(curl -fsS https://repo1.maven.org/maven2/software/amazon/location/auth/maven-metadata.xml |
      sed -n 's#.*<release>\(.*\)</release>.*#\1#p')"
    echo "Testing the latest release on Maven Central, $SDK_VERSION"
    ;;
  *)
    SDK_VERSION="$VERSION"
    echo "Testing release $SDK_VERSION from Maven Central"
    ;;
esac

# Pass the test values as Gradle project properties through the environment,
# so they never appear on a command line.
cd "$REPO_ROOT"
env \
  "ORG_GRADLE_PROJECT_android.testInstrumentationRunnerArguments.API_KEY=${API_KEY:-}" \
  "ORG_GRADLE_PROJECT_android.testInstrumentationRunnerArguments.AWS_REGION=${AWS_REGION:-}" \
  "ORG_GRADLE_PROJECT_android.testInstrumentationRunnerArguments.IDENTITY_POOL_ID=${IDENTITY_POOL_ID:-}" \
  "ORG_GRADLE_PROJECT_android.testInstrumentationRunnerArguments.TRACKER_NAME=${TRACKER_NAME:-}" \
  ./gradlew --no-daemon -p e2e :app:connectedDebugAndroidTest -PauthSdkVersion="$SDK_VERSION" "$@"
