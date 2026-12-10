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

package dev.patrickgold.florisboard.ime.omni.markdown

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

object MarkdownManager {
    private val _isMarkdownActive = MutableStateFlow(false)
    val isMarkdownActive: StateFlow<Boolean> = _isMarkdownActive.asStateFlow()

    private val _buffer = MutableStateFlow("")
    val buffer: StateFlow<String> = _buffer.asStateFlow()

    private val _enabledInSettings = MutableStateFlow(true)
    val enabledInSettings: StateFlow<Boolean> = _enabledInSettings.asStateFlow()

    private val _closeAfterInsert = MutableStateFlow(false)
    val closeAfterInsert: StateFlow<Boolean> = _closeAfterInsert.asStateFlow()

    fun toggleMarkdownMode(active: Boolean) {
        _isMarkdownActive.value = active
    }

    fun updateBuffer(newText: String) {
        _buffer.value = newText
    }

    fun appendText(text: String) {
        _buffer.value += text
    }

    fun backspace() {
        if (_buffer.value.isNotEmpty()) {
            _buffer.value = _buffer.value.dropLast(1)
        }
    }

    fun clearBuffer() {
        _buffer.value = ""
    }

    fun setEnabledInSettings(enabled: Boolean) {
        _enabledInSettings.value = enabled
    }

    fun setCloseAfterInsert(close: Boolean) {
        _closeAfterInsert.value = close
    }
}
