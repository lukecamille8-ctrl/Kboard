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

object AutomaticPunctuationEngine {
    fun handleSpaceDoubleTap(currentText: String): String {
        if (currentText.endsWith(" ") && !currentText.endsWith(". ") && !currentText.endsWith("? ") && !currentText.endsWith("! ")) {
            return currentText.dropLast(1) + ". "
        }
        return currentText + " "
    }

    fun shouldAutoCapitalize(currentText: String): Boolean {
        val trimmed = currentText.trimEnd()
        if (trimmed.isEmpty()) return true
        val lastChar = trimmed.last()
        return lastChar == '.' || lastChar == '?' || lastChar == '!' || lastChar == '\n'
    }
}
