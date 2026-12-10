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

object CursorTrackpadEngine {
    private var accumulatedDeltaX = 0f
    private val thresholdPx = 30f

    fun onTrackpadDrag(deltaX: Float): Int {
        accumulatedDeltaX += deltaX
        if (accumulatedDeltaX > thresholdPx) {
            accumulatedDeltaX = 0f
            return 1 // Move cursor right 1 char
        } else if (accumulatedDeltaX < -thresholdPx) {
            accumulatedDeltaX = 0f
            return -1 // Move cursor left 1 char
        }
        return 0
    }

    fun reset() {
        accumulatedDeltaX = 0f
    }
}
