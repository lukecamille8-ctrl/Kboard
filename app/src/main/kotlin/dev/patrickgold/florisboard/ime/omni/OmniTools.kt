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

import kotlin.math.sqrt

object OmniTools {
    fun calculate(expression: String): String {
        return try {
            val cleanExpr = expression.replace("\\s+".toRegex(), "")
            // Basic deterministic math evaluator for +, -, *, /, sqrt
            when {
                cleanExpr.startsWith("sqrt(") && cleanExpr.endsWith(")") -> {
                    val num = cleanExpr.substring(5, cleanExpr.length - 1).toDouble()
                    sqrt(num).toString()
                }
                cleanExpr.contains("+") -> {
                    val parts = cleanExpr.split("+")
                    parts.sumOf { it.toDouble() }.toString()
                }
                cleanExpr.contains("-") -> {
                    val parts = cleanExpr.split("-")
                    if (parts.size == 2) (parts[0].toDouble() - parts[1].toDouble()).toString() else "Error"
                }
                cleanExpr.contains("*") -> {
                    val parts = cleanExpr.split("*")
                    if (parts.size == 2) (parts[0].toDouble() * parts[1].toDouble()).toString() else "Error"
                }
                cleanExpr.contains("/") -> {
                    val parts = cleanExpr.split("/")
                    if (parts.size == 2 && parts[1].toDouble() != 0.0) (parts[0].toDouble() / parts[1].toDouble()).toString() else "Error"
                }
                else -> {
                    cleanExpr.toDouble().toString()
                }
            }
        } catch (e: Exception) {
            "Invalid expression"
        }
    }

    fun summarize(text: String): String {
        val sentences = text.split(Regex("(?<=[.!?])\\s+"))
        return if (sentences.isNotEmpty()) {
            sentences.take(2).joinToString(" ")
        } else {
            text
        }
    }

    fun rewriteFormal(text: String): String {
        return "Regarding the aforementioned matter, " + text.replace("hey", "hello").replace("thanks", "thank you").replace("can't", "cannot")
    }

    fun translateMock(text: String, targetLang: String): String {
        return "[$targetLang translation] $text"
    }
}
