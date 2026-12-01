package com.moviro.app

import com.lagradost.cloudstream3.plugins.BasePlugin
import com.moviro.app.ui.settings.appLanguages
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MovieRoIdentityTest {
    @Test
    fun `application uses MovieRo identity for every variant`() {
        val baseApplicationId = BuildConfig.APPLICATION_ID
            .removeSuffix(".debug")
            .removeSuffix(".prerelease")

        assertEquals("com.moviro.app", baseApplicationId)
    }

    @Test
    fun `UI language picker retains English and Indonesian`() {
        assertEquals(setOf("en", "in"), appLanguages.map { it.second }.toSet())
    }

    @Test
    fun `legacy provider plugin remains compatible with the new loader`() {
        val plugin = object : com.lagradost.cloudstream3.plugins.Plugin() {}

        assertTrue(plugin is com.moviro.app.plugins.Plugin)
        assertTrue(plugin is BasePlugin)
    }
}
