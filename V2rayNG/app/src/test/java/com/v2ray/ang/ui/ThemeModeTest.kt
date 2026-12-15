package com.v2ray.ang.ui

import android.os.Build
import com.v2ray.ang.ui.mobile.compose.isDarkMode
import com.v2ray.ang.ui.mobile.compose.isWarmMode
import com.v2ray.ang.ui.mobile.compose.shouldUseDynamicColor
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class ThemeModeTest {

    @Test
    fun isWarmMode_onlyMode3IsWarm() {
        assertTrue(isWarmMode("3"))
        assertFalse(isWarmMode("0"))
        assertFalse(isWarmMode("1"))
        assertFalse(isWarmMode("2"))
        assertFalse(isWarmMode(""))
    }

    @Test
    fun isDarkMode_mapsModesToLightOrDark() {
        assertFalse(isDarkMode("1", systemDark = true))
        assertTrue(isDarkMode("2", systemDark = false))
        // Warm mode is always light, even when the system is dark.
        assertFalse(isDarkMode("3", systemDark = true))
        assertFalse(isDarkMode("3", systemDark = false))
        assertTrue(isDarkMode("0", systemDark = true))
        assertFalse(isDarkMode("0", systemDark = false))
        assertTrue(isDarkMode("unknown", systemDark = true))
    }

    @Test
    fun shouldUseDynamicColor_warmModeOverridesDynamicColor() {
        val sdkS = Build.VERSION_CODES.S
        assertTrue(shouldUseDynamicColor("0", enabled = true, sdkInt = sdkS))
        assertTrue(shouldUseDynamicColor("1", enabled = true, sdkInt = sdkS))
        assertTrue(shouldUseDynamicColor("2", enabled = true, sdkInt = sdkS))
        // Selecting warm must stay warm; wallpaper colors never replace it.
        assertFalse(shouldUseDynamicColor("3", enabled = true, sdkInt = sdkS))
        assertFalse(shouldUseDynamicColor("0", enabled = false, sdkInt = sdkS))
        assertFalse(shouldUseDynamicColor("0", enabled = true, sdkInt = sdkS - 1))
    }
}
