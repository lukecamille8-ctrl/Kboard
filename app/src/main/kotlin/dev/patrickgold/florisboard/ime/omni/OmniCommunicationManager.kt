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

object OmniCommunicationManager {
    fun generateSmartReplies(message: String): List<String> {
        val m = message.lowercase()
        return when {
            m.contains("meeting") || m.contains("schedule") -> listOf(
                "Sounds good, I'll be there.",
                "Could we reschedule to later this week?",
                "Please send over the calendar invite."
            )
            m.contains("thank") || m.contains("thanks") -> listOf(
                "You're very welcome!",
                "Happy to help anytime.",
                "Anytime! Let me know if you need anything else."
            )
            else -> listOf(
                "Acknowledged, looking into it now.",
                "Thank you for the update.",
                "Will review and reply shortly."
            )
        }
    }

    fun expandSnippet(shortcut: String): String? {
        return when (shortcut.lowercase()) {
            "/address" -> "123 OmniType Plaza, Suite 400, San Francisco, CA"
            "/signature" -> "Best regards,\nOmniType Engineering Team\nhttps://omnitype.org"
            "/meeting" -> "Let's schedule a 30-minute sync to review progress and action items."
            "/invoice" -> "Invoice #2026-042 | Due in 30 days | Thank you for your business."
            else -> null
        }
    }
}
