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

import kotlin.math.abs

/**
 * Dictionary-backed word completion, autocorrection, and spell-check suggestion engine.
 *
 * The engine is intentionally free of Android dependencies so it can be unit tested with a small
 * dictionary. Callers pass a frequency-sorted word list for best performance.
 */
internal object LatinWordEngine {
    data class Candidate(
        val word: String,
        val distance: Int,
        val score: Double,
    )

    fun normalize(word: String): String {
        return word.trim().lowercase().replace('’', '\'')
    }

    fun isWordLike(word: String): Boolean {
        return word.isNotEmpty() && word.all { it.isLetter() || it == '\'' }
    }

    fun applyCase(input: String, candidate: String): String {
        val letters = input.filter { it.isLetter() }
        return when {
            letters.length > 1 && letters.all { it.isUpperCase() } -> candidate.uppercase()
            input.firstOrNull()?.isUpperCase() == true -> candidate.replaceFirstChar { it.uppercaseChar() }
            else -> candidate
        }
    }

    fun suggest(
        inputRaw: String,
        words: List<Pair<String, Int>>,
        isKnownWord: Boolean,
        maxCount: Int,
    ): List<Candidate> {
        if (maxCount <= 0) return emptyList()
        val input = normalize(inputRaw)
        if (input.length !in 1..32 || !isWordLike(input)) return emptyList()

        val maxPrefixCount = maxOf(16, maxCount * 4)
        val maxDistance = maxDistanceFor(input.length)
        val candidates = ArrayList<Candidate>(64)
        var prefixCount = 0
        val includeCorrections = !isKnownWord

        for ((word, frequency) in words) {
            if (word == input) continue
            if (word.startsWith(input)) {
                if (prefixCount < maxPrefixCount) {
                    candidates += Candidate(word, distance = 0, score = completionScore(frequency))
                    prefixCount++
                }
                continue
            }
            if (!includeCorrections || abs(word.length - input.length) > maxDistance) continue
            val distance = damerauLevenshtein(input, word, maxDistance)
            if (distance in 1..maxDistance) {
                candidates += Candidate(
                    word = word,
                    distance = distance,
                    score = correctionScore(frequency, distance, firstCharMatches = word.first() == input.first()),
                )
            }
        }

        return candidates
            .asSequence()
            .sortedWith(compareByDescending<Candidate> { it.score }.thenBy { it.distance }.thenBy { it.word.length })
            .distinctBy { it.word }
            .take(maxCount)
            .toList()
    }

    fun corrections(
        inputRaw: String,
        words: List<Pair<String, Int>>,
        maxCount: Int,
    ): List<Candidate> {
        if (maxCount <= 0) return emptyList()
        val input = normalize(inputRaw)
        if (input.length < 3 || !isWordLike(input)) return emptyList()
        val maxDistance = maxDistanceFor(input.length)

        return words
            .asSequence()
            .filter { (word, _) -> word != input && abs(word.length - input.length) <= maxDistance }
            .map { (word, frequency) ->
                val distance = damerauLevenshtein(input, word, maxDistance)
                Candidate(
                    word = word,
                    distance = distance,
                    score = correctionScore(frequency, distance, firstCharMatches = word.first() == input.first()),
                )
            }
            .filter { it.distance in 1..maxDistance }
            .sortedWith(compareBy<Candidate> { it.distance }.thenByDescending { it.score })
            .distinctBy { it.word }
            .take(maxCount)
            .toList()
    }

    fun isHighConfidenceAutoCorrection(input: String, candidate: Candidate?): Boolean {
        if (candidate == null) return false
        return normalize(input).length >= 3 && candidate.distance == 1 && candidate.score >= 0.38
    }

    private fun completionScore(frequency: Int): Double {
        return 0.45 + frequencyScore(frequency) * 0.55
    }

    private fun correctionScore(frequency: Int, distance: Int, firstCharMatches: Boolean): Double {
        return 0.15 + frequencyScore(frequency) * 0.55 - distance * 0.22 +
            if (firstCharMatches) 0.03 else 0.0
    }

    private fun frequencyScore(frequency: Int): Double {
        return ((frequency - 128).coerceIn(0, 127)) / 127.0
    }

    private fun maxDistanceFor(length: Int): Int {
        return if (length <= 4) 1 else 2
    }

    /**
     * Optimal string alignment distance with an early exit once [maxDistance] is exceeded.
     */
    private fun damerauLevenshtein(a: String, b: String, maxDistance: Int): Int {
        val n = a.length
        val m = b.length
        if (abs(n - m) > maxDistance) return maxDistance + 1
        if (n == 0) return m
        if (m == 0) return n

        var prevPrev = IntArray(m + 1)
        var prev = IntArray(m + 1) { it }
        var curr = IntArray(m + 1)
        val unreachable = maxDistance + 1

        for (i in 1..n) {
            curr[0] = i
            var rowMin = curr[0]
            for (j in 1..m) {
                val cost = if (a[i - 1] == b[j - 1]) 0 else 1
                var value = minOf(
                    prev[j] + 1,
                    curr[j - 1] + 1,
                    prev[j - 1] + cost,
                )
                if (i > 1 && j > 1 && a[i - 1] == b[j - 2] && a[i - 2] == b[j - 1]) {
                    value = minOf(value, prevPrev[j - 2] + 1)
                }
                curr[j] = value
                if (value < rowMin) rowMin = value
            }
            if (rowMin > maxDistance) return unreachable
            val tmp = prevPrev
            prevPrev = prev
            prev = curr
            curr = tmp
        }
        return prev[m].coerceAtMost(unreachable)
    }
}
