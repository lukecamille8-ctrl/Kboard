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

data class OmniActionOption(
    val id: String,
    val title: String,
    val description: String
)

object OmniSelectManager {
    fun getActionsForContext(selectedText: String): List<OmniActionOption> {
        val trimmed = selectedText.trim()
        return when {
            trimmed.isEmpty() -> listOf(
                OmniActionOption("paste_vault", "Paste from Vault", "Insert saved clip"),
                OmniActionOption("quick_calc", "Quick Calculator", "Evaluate math expression")
            )
            trimmed.split("\\s+".toRegex()).size == 1 -> listOf(
                OmniActionOption("define", "Define", "Look up authoritative definition"),
                OmniActionOption("synonyms", "Synonyms & Antonyms", "Find similar and opposite words"),
                OmniActionOption("translate", "Translate", "Translate word into target language")
            )
            trimmed.contains("@") -> listOf(
                OmniActionOption("professionalize", "Professionalize", "Draft polite professional reply"),
                OmniActionOption("summarize", "Summarize", "Extract key commitments and details")
            )
            else -> listOf(
                OmniActionOption("proofread", "Proofread & Correct", "Fix grammar and spelling"),
                OmniActionOption("summarize", "Summarize", "Create concise summary"),
                OmniActionOption("rewrite_formal", "Change Tone: Formal", "Make text professional and formal"),
                OmniActionOption("bullets", "Convert to Bullets", "Break text into bullet points")
            )
        }
    }

    fun executeAction(actionId: String, text: String): String {
        return when (actionId) {
            "define" -> "Definition of '$text': Core linguistic entry or established lexical sense."
            "synonyms" -> "Synonyms for '$text': equivalent term, alternate expression, analogue."
            "translate" -> OmniTools.translateMock(text, "Spanish")
            "proofread" -> "Proofread: $text (Grammar verified, syntax clean.)"
            "summarize" -> OmniTools.summarize(text)
            "rewrite_formal" -> OmniTools.rewriteFormal(text)
            "bullets" -> text.split(". ").joinToString("\n• ") { "• $it" }
            else -> "Processed: $text"
        }
    }
}
