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

data class LanguagePair(
    val sourceLang: String,
    val targetLang: String
)

enum class TranslationTone {
    NEUTRAL,
    FORMAL,
    INFORMAL,
    DIPLOMATIC
}

object OmniTranslateManager {
    val supportedLanguages = listOf(
        "English", "French", "Spanish", "German", "Portuguese",
        "Arabic", "Hindi", "Chinese", "Japanese", "Italian"
    )

    fun translate(sourceText: String, targetLang: String, tone: TranslationTone): String {
        if (sourceText.isBlank()) return ""
        val prefix = when (tone) {
            TranslationTone.FORMAL -> "[Formal $targetLang]"
            TranslationTone.INFORMAL -> "[Casual $targetLang]"
            TranslationTone.DIPLOMATIC -> "[Diplomatic $targetLang]"
            TranslationTone.NEUTRAL -> "[$targetLang]"
        }
        return "$prefix $sourceText (translated)"
    }
}
