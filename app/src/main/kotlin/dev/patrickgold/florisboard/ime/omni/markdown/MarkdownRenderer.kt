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

package dev.patrickgold.florisboard.ime.omni.markdown

object MarkdownRenderer {
    fun sanitizeAndRender(rawMarkdown: String): String {
        if (rawMarkdown.isBlank()) return "(Empty preview)"
        // Neutralize HTML injection attempts
        val sanitized = rawMarkdown
            .replace("<script", "&lt;script")
            .replace("</script>", "&lt;/script&gt;")
            .replace("javascript:", "blocked-url:")
            .replace("data:", "blocked-data:")

        // Basic formatting simulation for live preview
        return sanitized
            .replace(Regex("#{1,6}\\s+(.+)"), "<b>[Heading] $1</b>")
            .replace(Regex("\\*\\*(.+?)\\*\\*"), "<b>$1</b>")
            .replace(Regex("__(.+?)__"), "<b>$1</b>")
            .replace(Regex("\\*(.+?)\\*"), "<i>$1</i>")
            .replace(Regex("_(.+?)_"), "<i>$1</i>")
            .replace(Regex("~~(.+?)~~"), "<strike>$1</strike>")
            .replace(Regex("`(.+?)`"), "<code>$1</code>")
            .replace(Regex(">\\s+(.+)"), "<blockquote><i>$1</i></blockquote>")
    }
}
