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

enum class UndoRedoMode(val label: String) {
    APPLE_MINIMAL("Apple Minimal (Default)"),
    TOOLBAR_VISIBLE("Toolbar Always Visible"),
    GESTURES_ONLY("Gestures Only (No Buttons)"),
    CLASSIC_BUTTONS("Buttons On Keyboard (Classic)")
}

object UndoRedoSettingsManager {
    private val _mode = MutableStateFlow(UndoRedoMode.APPLE_MINIMAL)
    val mode: StateFlow<UndoRedoMode> = _mode.asStateFlow()

    private val _hapticFeedback = MutableStateFlow(true)
    val hapticFeedback: StateFlow<Boolean> = _hapticFeedback.asStateFlow()

    private val _undoPreviewPill = MutableStateFlow(true)
    val undoPreviewPill: StateFlow<Boolean> = _undoPreviewPill.asStateFlow()

    private val _shakeToUndo = MutableStateFlow(true)
    val shakeToUndo: StateFlow<Boolean> = _shakeToUndo.asStateFlow()

    private val _longPressDelayMs = MutableStateFlow(300)
    val longPressDelayMs: StateFlow<Int> = _longPressDelayMs.asStateFlow()

    private val _historyLimit = MutableStateFlow(20)
    val historyLimit: StateFlow<Int> = _historyLimit.asStateFlow()

    private val _lockMode = MutableStateFlow(false)
    val lockMode: StateFlow<Boolean> = _lockMode.asStateFlow()

    fun setMode(newMode: UndoRedoMode) {
        _mode.value = newMode
    }

    fun setHapticFeedback(enabled: Boolean) {
        _hapticFeedback.value = enabled
    }

    fun setUndoPreviewPill(enabled: Boolean) {
        _undoPreviewPill.value = enabled
    }

    fun setShakeToUndo(enabled: Boolean) {
        _shakeToUndo.value = enabled
    }

    fun setLongPressDelayMs(delay: Int) {
        _longPressDelayMs.value = delay.coerceIn(200, 600)
    }

    fun setHistoryLimit(limit: Int) {
        _historyLimit.value = limit
    }

    fun setLockMode(locked: Boolean) {
        _lockMode.value = locked
    }

    fun resetToDefaults() {
        _mode.value = UndoRedoMode.APPLE_MINIMAL
        _hapticFeedback.value = true
        _undoPreviewPill.value = true
        _shakeToUndo.value = true
        _longPressDelayMs.value = 300
        _historyLimit.value = 20
        _lockMode.value = false
    }
}
