# 2.0.0

### ⚠ Breaking changes

- Apps now need Kotlin 2.3 or later. The SDK is built with Kotlin 2.4.21, and so is the AWS SDK for Kotlin version it depends on.
- The minimum supported Android version is now Android 7.0 (API level 24), the AWS SDK for Kotlin's minimum. It was API level 21.
- Updated the AWS SDK for Kotlin dependencies (`cognitoidentity`, `location`, `geomaps`, `geoplaces`, `georoutes`) from `1.3.112` to `1.9.61`. The SDK's API uses AWS SDK types, such as the client config builders, `CredentialsProvider` and `Credentials`, so apps that use the AWS SDK for Kotlin should move to `1.9.61` or later.
- Updated OkHttp from `4.12.0` to `5.5.1`, the version the AWS SDK for Kotlin uses.

# 1.1.3

### ✨ Features and improvements

- Updated the AWS SDK for Kotlin dependencies (`cognitoidentity`, `location`, `geomaps`, `geoplaces`, `georoutes`) from `1.3.65` to `1.3.112`

# 1.1.2

### ✨ Features and improvements

- Several dependency version updates

- Add API key Android restrictions section to README
- Add Android headers to AwsSignerInterceptor and restore MapHttpClientProvider
- Add MapHttpClientProvider for MapLibre transform request support
- Add X-Android-Package and X-Android-Cert headers to API key requests
- Merge pull request #22 from aws-geospatial/feat/add-release-and-retry-workflows

# 1.1.1

### ✨ Features and improvements

- Several dependency updates.

# 1.1.0

### 🐞 Bug Fixes

- Reinstated the internal classes in the implementation like EncryptedSharedPreferences that are used by other SDKs, such as the Tracking SDK.

# 0.2.5

### ✨ Features and improvements

- Added authentication with custom credential provider and removed authentication with API key.

# 0.2.4

### ✨ Features and improvements

- Remove a dependency on AWS Amplify and introduce GitHub Actions CI/CD.

# 0.0.2

### ✨ Features and improvements

- Provide greater support to older Android versions. Minimum supported Android version is now Android 5 (API level 21).

# 0.0.1

### ✨ Features and improvements

- Create utilities to help authenticate into Amazon Location Service through using Amazon Cognito's Identity Pool ID or Amazon Location Service API keys.
