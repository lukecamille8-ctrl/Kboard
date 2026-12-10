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

enum class ClipType {
    OTP_CODE,
    URL_LINK,
    PHONE_NUMBER,
    EMAIL_ADDRESS,
    PLAIN_TEXT
}

object ClipboardSmartManager {
    fun classifyClip(content: String): ClipType {
        val trimmed = content.trim()
        return when {
            trimmed.matches(Regex("\\d{4,6}")) -> ClipType.OTP_CODE
            trimmed.startsWith("http://") || trimmed.startsWith("https://") -> ClipType.URL_LINK
            trimmed.matches(Regex("\\+?[0-9\\-\\s()]{7,15}")) -> ClipType.PHONE_NUMBER
            trimmed.contains("@") && trimmed.contains(".") -> ClipType.EMAIL_ADDRESS
            else -> ClipType.PLAIN_TEXT
        }
    }
}
