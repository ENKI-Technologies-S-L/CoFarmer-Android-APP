package io.homeassistant.companion.android.settings

import android.app.Application
import android.content.Context
import androidx.test.core.app.ApplicationProvider
import io.homeassistant.companion.android.common.R as commonR
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/**
 * Google Play requires the privacy policy to be reachable from inside the app. Every in-app privacy link
 * (settings, About screen, location disclosure, Health Connect) reads this single string.
 */
@RunWith(RobolectricTestRunner::class)
@Config(application = Application::class)
class PrivacyPolicyUrlTest {

    @Test
    fun `privacy policy url points to the live CoFarmer policy`() {
        val url = ApplicationProvider.getApplicationContext<Context>().getString(commonR.string.privacy_url)

        assertEquals("https://cofarmer.ai/en/privacy/", url)
    }
}
