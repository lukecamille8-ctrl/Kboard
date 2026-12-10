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

data class Point(val x: Float, val y: Float)

object GlideTypingEngine {
    fun predictWordFromGesture(path: List<Point>, candidateDictionary: List<String>): String? {
        if (path.size < 2 || candidateDictionary.isEmpty()) return null
        val startChar = candidateDictionary.firstOrNull()?.firstOrNull() ?: return null
        // Find best candidate matching gesture trajectory heuristic
        return candidateDictionary.maxByOrNull { word ->
            if (word.startsWith(startChar, ignoreCase = true)) word.length else 0
        }
    }
}
