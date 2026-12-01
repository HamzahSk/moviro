package com.moviro.app.plugins

import android.content.Context
import com.lagradost.cloudstream3.plugins.BasePlugin
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test

class PluginCompatibilityTest {
    // Deliberately extends the old, fully qualified ABI name used in existing .cs3 dex files.
    class LegacyPlugin : com.lagradost.cloudstream3.plugins.Plugin() {
        var loads = 0
        override fun load() {
            loads++
        }
    }

    @Test
    fun `legacy manifest class instantiates as an Android plugin`() {
        val loader = LegacyPlugin::class.java.classLoader!!
        val instance = loader.loadClass(LegacyPlugin::class.java.name)
            .getDeclaredConstructor().newInstance()

        assertTrue(instance is BasePlugin)
        assertTrue(instance is Plugin)
        assertSame(
            com.lagradost.cloudstream3.plugins.Plugin::class.java,
            loader.loadClass("com.lagradost.cloudstream3.plugins.Plugin")
        )
        (instance as BasePlugin).load()
        assertEquals(1, (instance as LegacyPlugin).loads)
    }

    @Test
    fun `legacy Android ABI inherits resources settings and context load`() {
        val legacy = Class.forName("com.lagradost.cloudstream3.plugins.Plugin")
        assertEquals(Plugin::class.java, legacy.getMethod("load", Context::class.java).declaringClass)
        assertEquals(Plugin::class.java, legacy.getMethod("getResources").declaringClass)
        assertEquals(Plugin::class.java, legacy.getMethod("getOpenSettings").declaringClass)
    }
}
