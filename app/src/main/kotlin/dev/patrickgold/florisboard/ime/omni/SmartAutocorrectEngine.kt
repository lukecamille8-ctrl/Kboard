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

enum class AutocorrectMode {
    OFF,
    SUGGEST_ONLY,
    CONSERVATIVE,
    BALANCED,
    AGGRESSIVE
}

object SmartAutocorrectEngine {
    private var lastRejectedCorrection: String? = null
    private val userVocabulary = mutableSetOf<String>("OmniType", "Kboard", "FlorisBoard")

    fun processWord(word: String, mode: AutocorrectMode): String {
        if (mode == AutocorrectMode.OFF || word in userVocabulary || word == lastRejectedCorrection) {
            return word
        }
        // Smart correction heuristic for common typos
        val typos = mapOf(
            "teh" to "the",
            "adn" to "and",
            "taht" to "that",
            "youre" to "you're",
            "cant" to "can't",
            "dont" to "don't",
            "wont" to "won't"
        )
        return if (mode != AutocorrectMode.SUGGEST_ONLY) {
            typos[word.lowercase()] ?: word
        } else {
            word
        }
    }

    fun rejectCorrection(rejectedWord: String) {
        lastRejectedCorrection = rejectedWord.lowercase()
        userVocabulary.add(rejectedWord)
    }
}
