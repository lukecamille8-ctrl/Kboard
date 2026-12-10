/*
 * Copyright (C) 2026 The FlorisBoard Contributors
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

package dev.patrickgold.florisboard.ime.nlp.latin

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.collections.shouldContain
import io.kotest.matchers.collections.shouldNotBeEmpty
import io.kotest.matchers.shouldBe

class LatinWordEngineTest : FunSpec({
    val words = listOf(
        "the" to 255,
        "of" to 250,
        "and" to 245,
        "help" to 230,
        "hello" to 220,
        "receive" to 210,
        "held" to 180,
        "hero" to 170,
        "receiver" to 160,
    )

    test("completes a partial word") {
        val suggestions = LatinWordEngine.suggest("hel", words, isKnownWord = false, maxCount = 5)

        suggestions.shouldNotBeEmpty()
        suggestions.map { it.word } shouldContain "help"
        suggestions.map { it.word } shouldContain "hello"
    }

    test("corrects a transposed typo and marks it for autocorrect") {
        val suggestions = LatinWordEngine.suggest("teh", words, isKnownWord = false, maxCount = 5)

        suggestions.first().word shouldBe "the"
        LatinWordEngine.isHighConfidenceAutoCorrection("teh", suggestions.first()) shouldBe true
    }

    test("returns spelling corrections for a misspelled word") {
        val corrections = LatinWordEngine.corrections("recieve", words, maxCount = 3)

        corrections.first().word shouldBe "receive"
        corrections.first().distance shouldBe 1
    }

    test("preserves capitalization") {
        LatinWordEngine.applyCase("Hel", "hello") shouldBe "Hello"
        LatinWordEngine.applyCase("HEL", "hello") shouldBe "HELLO"
        LatinWordEngine.applyCase("hel", "hello") shouldBe "hello"
    }

    test("ignores non-word input") {
        LatinWordEngine.suggest("hel1o", words, isKnownWord = false, maxCount = 5) shouldBe emptyList()
        LatinWordEngine.corrections("he!!o", words, maxCount = 5) shouldBe emptyList()
    }
})
