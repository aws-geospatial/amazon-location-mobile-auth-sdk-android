// Copyright Amazon.com, Inc. or its affiliates. All Rights Reserved.
// SPDX-License-Identifier: Apache-2.0

package software.amazon.location.auth.e2e

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import aws.sdk.kotlin.services.geoplaces.GeoPlacesClient
import aws.sdk.kotlin.services.geoplaces.searchText
import aws.sdk.kotlin.services.location.LocationClient
import aws.sdk.kotlin.services.location.listDevicePositions
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import software.amazon.location.auth.AuthHelper

/**
 * E2E tests for the auth SDK against the live service, the way the README
 * uses it: build credentials with AuthHelper, pass the client config to an
 * AWS SDK client, and make a request. They run on a device or emulator and
 * read their configuration from instrumentation arguments (see
 * scripts/run-e2e.sh).
 */
@RunWith(AndroidJUnit4::class)
class AuthSdkE2ETest {
  private val context = InstrumentationRegistry.getInstrumentation().targetContext

  private fun arg(name: String): String =
    InstrumentationRegistry.getArguments().getString(name)?.takeIf { it.isNotEmpty() }
      ?: throw IllegalStateException("$name instrumentation argument must be provided")

  @Test
  fun withApiKeySearchText() = runBlocking {
    val authHelper = AuthHelper.withApiKey(arg("API_KEY"), arg("AWS_REGION"), context)

    GeoPlacesClient(authHelper.getGeoPlacesClientConfig()).use { client ->
      val response = client.searchText {
        queryText = "tacos"
        // [longitude, latitude] of downtown Austin, TX.
        biasPosition = listOf(-97.7431, 30.2672)
        maxResults = 5
      }
      assertTrue("expected SearchText to return places for tacos in Austin", response.resultItems.orEmpty().isNotEmpty())
    }
  }

  @Test
  fun withCognitoIdentityPoolListDevicePositions() = runBlocking {
    val authHelper = AuthHelper.withCognitoIdentityPool(arg("IDENTITY_POOL_ID"), context)

    LocationClient(authHelper.getLocationClientConfig()).use { client ->
      // The shared tracker is read-only and may be empty, so a successful,
      // signed response is the check: an unauthenticated request throws.
      val response = client.listDevicePositions { trackerName = arg("TRACKER_NAME") }
      assertNotNull("expected ListDevicePositions to return an entries list", response.entries)
    }
  }
}
