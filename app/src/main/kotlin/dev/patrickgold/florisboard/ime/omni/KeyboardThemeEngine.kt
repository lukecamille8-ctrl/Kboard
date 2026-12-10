/*
 * Copyright (C) 2026 The OmniType & Kboard Contributors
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

package dev.patrickgold.florisboard.ime.omni

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

@Serializable
data class KeyboardTheme(
    val name: String,
    val keyboardBackground: String,
    val keyBackground: String,
    val keyText: String,
    val accent: String,
    val keyRadius: Int = 8
)

object KeyboardThemeEngine {
    private val defaultThemes = listOf(
        KeyboardTheme("System Default", "#121212", "#242424", "#FFFFFF", "#3DDC84", 8),
        KeyboardTheme("Light", "#F5F5F7", "#FFFFFF", "#1D1D1F", "#007AFF", 10),
        KeyboardTheme("Dark", "#000000", "#1C1C1E", "#FFFFFF", "#0A84FF", 10),
        KeyboardTheme("Midnight", "#0B0F19", "#1E293B", "#F8FAFC", "#38BDF8", 12),
        KeyboardTheme("Ocean", "#0A1628", "#1E3A5F", "#FFFFFF", "#00C2FF", 12),
        KeyboardTheme("Forest", "#0D1F12", "#1B3B22", "#ECFDF5", "#10B981", 10),
        KeyboardTheme("Sunset", "#2D1528", "#4A2342", "#FFF1F2", "#F43F5E", 14),
        KeyboardTheme("Pastel Pink", "#FFF5F7", "#FFE4E6", "#881337", "#FB7185", 16),
        KeyboardTheme("Neon", "#050505", "#121212", "#00FFCC", "#FF007F", 8),
        KeyboardTheme("High Contrast", "#000000", "#FFFFFF", "#000000", "#FFFF00", 4)
    )

    private val _currentTheme = MutableStateFlow(defaultThemes.first())
    val currentTheme: StateFlow<KeyboardTheme> = _currentTheme.asStateFlow()

    private val _availableThemes = MutableStateFlow(defaultThemes)
    val availableThemes: StateFlow<List<KeyboardTheme>> = _availableThemes.asStateFlow()

    fun setTheme(theme: KeyboardTheme) {
        _currentTheme.value = theme
    }

    fun createCustomTheme(name: String, bg: String, keyBg: String, accent: String, radius: Int = 10): KeyboardTheme {
        val theme = KeyboardTheme(
            name = name,
            keyboardBackground = bg,
            keyBackground = keyBg,
            keyText = "#FFFFFF", // Auto high-contrast
            accent = accent,
            keyRadius = radius
        )
        _availableThemes.value = _availableThemes.value + theme
        _currentTheme.value = theme
        return theme
    }

    fun exportToJson(theme: KeyboardTheme): String {
        return Json.encodeToString(KeyboardTheme.serializer(), theme)
    }

    fun importFromJson(jsonStr: String): Boolean {
        return try {
            val theme = Json.decodeFromString(KeyboardTheme.serializer(), jsonStr)
            _availableThemes.value = _availableThemes.value.filter { it.name != theme.name } + theme
            _currentTheme.value = theme
            true
        } catch (e: Exception) {
            false
        }
    }

    fun resetToDefault() {
        _currentTheme.value = defaultThemes.first()
    }
}
