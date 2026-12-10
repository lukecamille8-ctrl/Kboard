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

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class TextShortcut(
    val shortcut: String,
    val expansion: String
)

object TextShortcutsManager {
    private val _shortcuts = MutableStateFlow(
        listOf(
            TextShortcut("omni", "OmniType Universal Keyboard"),
            TextShortcut("brb", "Be right back!"),
            TextShortcut("otw", "On my way right now."),
            TextShortcut("ty", "Thank you very much!")
        )
    )
    val shortcuts: StateFlow<List<TextShortcut>> = _shortcuts.asStateFlow()

    fun addShortcut(shortcut: String, expansion: String) {
        if (shortcut.isNotBlank() && expansion.isNotBlank()) {
            _shortcuts.value = _shortcuts.value.filter { it.shortcut != shortcut } + TextShortcut(shortcut, expansion)
        }
    }

    fun expand(word: String): String? {
        return _shortcuts.value.find { it.shortcut.equals(word, ignoreCase = true) }?.expansion
    }
}
