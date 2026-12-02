package com.mparticle.kits

import android.content.Context
import com.urbanairship.push.PushProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import org.mockito.Mockito

class MParticlePushProviderTests {
    @Test
    fun returnsUpdatedRegistrationTokenFromAirshipCallback() =
        runBlocking {
            val provider = MParticlePushProvider.instance
            val airshipProvider: PushProvider = provider
            val context = Mockito.mock(Context::class.java)

            try {
                provider.setRegistrationToken("initial-token")
                assertEquals("initial-token", withContext(Dispatchers.Default) { airshipProvider.getRegistrationToken(context) })

                provider.setRegistrationToken("rotated-token")
                assertEquals("rotated-token", withContext(Dispatchers.Default) { airshipProvider.getRegistrationToken(context) })

                provider.setRegistrationToken(null)
                assertNull(withContext(Dispatchers.Default) { airshipProvider.getRegistrationToken(context) })
            } finally {
                provider.setRegistrationToken(null)
            }
        }
}
