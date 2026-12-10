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

enum class BackspaceMode {
    CHARACTER,
    WORD,
    SENTENCE
}

object SmartBackspaceEngine {
    fun calculateDeletion(currentText: String, mode: BackspaceMode): String {
        if (currentText.isEmpty()) return currentText
        return when (mode) {
            BackspaceMode.CHARACTER -> currentText.dropLast(1)
            BackspaceMode.WORD -> {
                val trimmed = currentText.trimEnd()
                val lastSpace = trimmed.lastIndexOf(' ')
                if (lastSpace >= 0) trimmed.substring(0, lastSpace + 1) else ""
            }
            BackspaceMode.SENTENCE -> {
                val lastPunct = maxOf(currentText.lastIndexOf('.'), currentText.lastIndexOf('?'), currentText.lastIndexOf('!'))
                if (lastPunct >= 0 && lastPunct < currentText.length - 1) {
                    currentText.substring(0, lastPunct + 2)
                } else {
                    ""
                }
            }
        }
    }
}
