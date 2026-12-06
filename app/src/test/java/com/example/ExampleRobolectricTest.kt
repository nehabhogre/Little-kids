package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.UserProgressManager
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `read string from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Little Champion", appName)
    }

    @Test
    fun `test user progress manager`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val manager = UserProgressManager(context)
        val profile = manager.profile.value
        assertNotNull(profile)
        assertEquals("Champion", profile.name)

        val level = manager.getCurrentLevel()
        assertEquals(1, level.levelNumber)
        assertEquals("Little Explorer", level.title)
    }
}
