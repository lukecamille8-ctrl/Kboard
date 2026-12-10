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

object TransliterationEngine {
    fun transliteratePhonetic(input: String, targetScript: String): String {
        return when (targetScript.lowercase()) {
            "devanagari" -> input.replace("aa", "आ").replace("ka", "क").replace("ki", "कि")
            "arabic" -> input.replace("salaam", "سلام").replace("shukran", "شكرا")
            "cyrillic" -> input.replace("privet", "привет").replace("spasibo", "спасибо")
            else -> input
        }
    }
}
