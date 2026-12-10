/*
 * Copyright (C) 2021-2026 The FlorisBoard Contributors
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package dev.patrickgold.florisboard.app.apptheme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.materialkolor.PaletteStyle
import com.materialkolor.dynamiccolor.ColorSpec
import dev.patrickgold.florisboard.app.AppTheme
import dev.patrickgold.florisboard.app.FlorisPreferenceStore
import dev.patrickgold.jetpref.datastore.model.collectAsState
import org.florisboard.lib.snygg.color.neutralDynamicColorScheme
import org.florisboard.lib.snygg.color.systemAccentOrDefault

/**
 * Neutral surfaces modeled after the iOS system grouped palette. These intentionally
 * replace the generated Material neutrals while the accent-derived primary/secondary
 * colors keep following the user's chosen accent color.
 */
private object IosPalette {
    val LightGroupedBackground = Color(0xFFF2F2F7)
    val LightSurface = Color(0xFFFFFFFF)
    val LightSecondaryGroupedBackground = Color(0xFFF9F9FB)
    val LightTertiaryGroupedBackground = Color(0xFFECECF0)
    val LightQuaternaryGroupedBackground = Color(0xFFE5E5EA)
    val LightLabel = Color(0xFF000000)
    val LightSecondaryLabel = Color(0xFF6C6C70)
    val LightSeparator = Color(0xFFC7C7CC)
    val LightSeparatorVariant = Color(0xFFE5E5EA)

    val DarkGroupedBackground = Color(0xFF000000)
    val DarkSurface = Color(0xFF1C1C1E)
    val DarkSecondaryGroupedBackground = Color(0xFF141416)
    val DarkTertiaryGroupedBackground = Color(0xFF242426)
    val DarkQuaternaryGroupedBackground = Color(0xFF2C2C2E)
    val DarkLabel = Color(0xFFFFFFFF)
    val DarkSecondaryLabel = Color(0xFFAEAEB2)
    val DarkSeparator = Color(0xFF3A3A3C)
    val DarkSeparatorVariant = Color(0xFF2C2C2E)

    val AmoledSurface = Color(0xFF0A0A0A)
    val AmoledSecondaryGroupedBackground = Color(0xFF111111)
    val AmoledTertiaryGroupedBackground = Color(0xFF1A1A1A)
}

@Composable
fun getColorScheme(
    theme: AppTheme,
): ColorScheme {
    val prefs by FlorisPreferenceStore
    val accentColor by prefs.other.accentColor.collectAsState()
    val seedColor = systemAccentOrDefault(accentColor)
    val isDark = theme.isDark || theme.isAuto && isSystemInDarkTheme()
    val isAmoled = theme.isAmoled && isDark

    val baseScheme = neutralDynamicColorScheme(
        primary = seedColor,
        isDark = isDark,
        isAmoled = isAmoled,
        style = PaletteStyle.TonalSpot,
        specVersion = ColorSpec.SpecVersion.SPEC_2025,
    )

    if (isDark) {
        val surface = if (isAmoled) IosPalette.AmoledSurface else IosPalette.DarkSurface
        val surfaceLow = if (isAmoled) IosPalette.AmoledSecondaryGroupedBackground else IosPalette.DarkSecondaryGroupedBackground
        val surfaceHigh = if (isAmoled) IosPalette.AmoledTertiaryGroupedBackground else IosPalette.DarkTertiaryGroupedBackground
        val surfaceHighest = if (isAmoled) IosPalette.AmoledTertiaryGroupedBackground else IosPalette.DarkQuaternaryGroupedBackground
        return baseScheme.copy(
            background = IosPalette.DarkGroupedBackground,
            onBackground = IosPalette.DarkLabel,
            surface = surface,
            onSurface = IosPalette.DarkLabel,
            surfaceVariant = IosPalette.DarkQuaternaryGroupedBackground,
            onSurfaceVariant = IosPalette.DarkSecondaryLabel,
            surfaceDim = IosPalette.DarkGroupedBackground,
            surfaceBright = surfaceHighest,
            surfaceContainerLowest = IosPalette.DarkGroupedBackground,
            surfaceContainerLow = surfaceLow,
            surfaceContainer = IosPalette.DarkGroupedBackground,
            surfaceContainerHigh = surfaceHigh,
            surfaceContainerHighest = surfaceHighest,
            outline = IosPalette.DarkSeparator,
            outlineVariant = IosPalette.DarkSeparatorVariant,
            inverseSurface = Color(0xFFF2F2F7),
            inverseOnSurface = Color(0xFF1C1C1E),
            inversePrimary = Color(0xFF007AFF),
        )
    } else {
        return baseScheme.copy(
            background = IosPalette.LightGroupedBackground,
            onBackground = IosPalette.LightLabel,
            surface = IosPalette.LightSurface,
            onSurface = IosPalette.LightLabel,
            surfaceVariant = IosPalette.LightQuaternaryGroupedBackground,
            onSurfaceVariant = IosPalette.LightSecondaryLabel,
            surfaceDim = IosPalette.LightQuaternaryGroupedBackground,
            surfaceBright = IosPalette.LightSurface,
            surfaceContainerLowest = IosPalette.LightSurface,
            surfaceContainerLow = IosPalette.LightSecondaryGroupedBackground,
            surfaceContainer = IosPalette.LightGroupedBackground,
            surfaceContainerHigh = IosPalette.LightTertiaryGroupedBackground,
            surfaceContainerHighest = IosPalette.LightQuaternaryGroupedBackground,
            outline = IosPalette.LightSeparator,
            outlineVariant = IosPalette.LightSeparatorVariant,
            inverseSurface = Color(0xFF1C1C1E),
            inverseOnSurface = Color(0xFFF2F2F7),
            inversePrimary = Color(0xFF0A84FF),
        )
    }
}

@Composable
fun FlorisAppTheme(
    theme: AppTheme,
    content: @Composable () -> Unit,
) {
    val colorScheme = getColorScheme(theme = theme)

    val darkTheme = theme.isDark || theme.isAuto && isSystemInDarkTheme()
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = Shapes,
        content = content,
    )
}
