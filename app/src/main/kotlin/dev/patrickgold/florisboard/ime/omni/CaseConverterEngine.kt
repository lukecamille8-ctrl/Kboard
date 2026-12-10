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

enum class CaseStyle {
    LOWERCASE,
    UPPERCASE,
    TITLE_CASE,
    TOGGLE_CASE
}

object CaseConverterEngine {
    fun convert(text: String, style: CaseStyle): String {
        if (text.isEmpty()) return text
        return when (style) {
            CaseStyle.LOWERCASE -> text.lowercase()
            CaseStyle.UPPERCASE -> text.uppercase()
            CaseStyle.TITLE_CASE -> text.split(" ").joinToString(" ") { it.replaceFirstChar { char -> char.uppercase() } }
            CaseStyle.TOGGLE_CASE -> text.map { if (it.isUpperCase()) it.lowercaseChar() else it.uppercaseChar() }.joinToString("")
        }
    }

    fun cycleNextStyle(currentStyle: CaseStyle): CaseStyle {
        return when (currentStyle) {
            CaseStyle.LOWERCASE -> CaseStyle.UPPERCASE
            CaseStyle.UPPERCASE -> CaseStyle.TITLE_CASE
            CaseStyle.TITLE_CASE -> CaseStyle.TOGGLE_CASE
            CaseStyle.TOGGLE_CASE -> CaseStyle.LOWERCASE
        }
    }
}
