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

enum class KeyboardSizeMode {
    NORMAL,
    ONE_HANDED_LEFT,
    ONE_HANDED_RIGHT,
    FLOATING,
    SPLIT
}

object FloatingLayoutManager {
    private val _sizeMode = MutableStateFlow(KeyboardSizeMode.NORMAL)
    val sizeMode: StateFlow<KeyboardSizeMode> = _sizeMode.asStateFlow()

    private val _floatingScale = MutableStateFlow(1.0f)
    val floatingScale: StateFlow<Float> = _floatingScale.asStateFlow()

    fun setSizeMode(mode: KeyboardSizeMode) {
        _sizeMode.value = mode
    }

    fun setFloatingScale(scale: Float) {
        _floatingScale.value = scale.coerceIn(0.7f, 1.4f)
    }
}
