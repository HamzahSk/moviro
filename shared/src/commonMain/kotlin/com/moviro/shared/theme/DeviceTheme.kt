package com.moviro.shared.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable

internal expect object DeviceTheme {
    @Composable
    @ReadOnlyComposable
    fun resolveDynamicTheme(): CloudStreamColorScheme
}
