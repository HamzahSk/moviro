package com.lagradost.cloudstream4.theme

import android.os.Build

/** Maps the persisted theme value used by the legacy settings screen. */
fun perfToMode(perf: String?) = when (perf) {
    "System" -> CloudStreamThemeMode.FollowSystem
    "Black" -> CloudStreamThemeMode.Dark
    "Light" -> CloudStreamThemeMode.Light
    "Amoled" -> CloudStreamThemeMode.Amoled
    "AmoledLight" -> CloudStreamThemeMode.AmoledLight
    "Dracula" -> CloudStreamThemeMode.Dracula
    "Lavender" -> CloudStreamThemeMode.Lavender
    "SilentBlue" -> CloudStreamThemeMode.SilentBlue
    "Monet" -> if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        CloudStreamThemeMode.Dynamic
    } else {
        CloudStreamThemeMode.Dark
    }
    else -> CloudStreamThemeMode.Dark
}
