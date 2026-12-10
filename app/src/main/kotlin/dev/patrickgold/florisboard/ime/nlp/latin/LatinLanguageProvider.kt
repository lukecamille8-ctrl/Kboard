/*
 * Copyright (C) 2022-2026 The FlorisBoard Contributors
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

import android.content.Context
import dev.patrickgold.florisboard.appContext
import dev.patrickgold.florisboard.ime.core.Subtype
import dev.patrickgold.florisboard.ime.nlp.SpellingProvider
import dev.patrickgold.florisboard.ime.nlp.SpellingResult
import dev.patrickgold.florisboard.ime.nlp.SuggestionCandidate
import dev.patrickgold.florisboard.ime.nlp.SuggestionProvider
import dev.patrickgold.florisboard.ime.nlp.WordSuggestionCandidate
import dev.patrickgold.florisboard.lib.devtools.flogDebug
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.builtins.MapSerializer
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.json.Json
import org.florisboard.lib.android.readText
import org.florisboard.lib.kotlin.guardedByLock
import org.k3lp.runtime.K3Content

class LatinLanguageProvider(context: Context) : SpellingProvider, SuggestionProvider {
    companion object {
        // Default user ID used for all subtypes, unless otherwise specified.
        // See `ime/core/Subtype.kt` Line 210 and 211 for the default usage
        const val ProviderId = "org.florisboard.nlp.providers.latin"
    }

    private val appContext by context.appContext()

    private val wordData = guardedByLock { mutableMapOf<String, Int>() }
    private val wordDataSerializer = MapSerializer(String.serializer(), Int.serializer())

    /**
     * Frequency-sorted snapshot of [wordData], rebuilt lazily once the dictionary is loaded.
     * Guarded by [wordData]'s lock.
     */
    private var sortedWordsCache: List<Pair<String, Int>>? = null

    override val providerId = ProviderId

    override suspend fun create() {
        // Here we initialize our provider, set up all things which are not language dependent.
    }

    override suspend fun preload(subtype: Subtype) = withContext(Dispatchers.IO) {
        // Here we have the chance to preload dictionaries and prepare a neural network for a specific language.
        // Is kept in sync with the active keyboard subtype of the user, however a new preload does not necessary mean
        // the previous language is not needed anymore (e.g. if the user constantly switches between two subtypes)

        wordData.withLock { wordData ->
            if (wordData.isEmpty()) {
                // Here we use readText() because the test dictionary is a json dictionary
                val rawData = appContext.assets.readText("ime/dict/data.json")
                val jsonData = Json.decodeFromString(wordDataSerializer, rawData)
                wordData.putAll(jsonData)
            }
            sortedWordsCache = wordData.buildSortedWordsCache()
        }
    }

    override suspend fun spell(
        subtype: Subtype,
        word: String,
        precedingWords: List<String>,
        followingWords: List<String>,
        maxSuggestionCount: Int,
        allowPossiblyOffensive: Boolean,
        isPrivateSession: Boolean,
    ): SpellingResult = withContext(Dispatchers.Default) {
        if (!subtype.supportsLatinDictionary()) {
            return@withContext SpellingResult.unspecified()
        }
        val normalized = LatinWordEngine.normalize(word)
        if (normalized.length < 2 || !LatinWordEngine.isWordLike(normalized)) {
            return@withContext SpellingResult.validWord()
        }
        val isKnownWord = wordData.withLock { it.containsKey(normalized) }
        if (isKnownWord) {
            return@withContext SpellingResult.validWord()
        }
        if (normalized.length < 3) {
            // Avoid underlining short fragments, they are almost always intentional.
            return@withContext SpellingResult.validWord()
        }
        val corrections = LatinWordEngine.corrections(
            inputRaw = word,
            words = sortedWords(),
            maxCount = maxSuggestionCount,
        )
        val suggestions = corrections
            .map { LatinWordEngine.applyCase(word, it.word) }
            .toTypedArray()
        SpellingResult.typo(
            suggestions = suggestions,
            isHighConfidenceResult = corrections.firstOrNull()?.distance == 1,
        )
    }

    override suspend fun suggest(
        subtype: Subtype,
        content: K3Content,
        maxCandidateCount: Int,
        allowPossiblyOffensive: Boolean,
        isPrivateSession: Boolean,
    ): List<SuggestionCandidate> = withContext(Dispatchers.Default) {
        if (!subtype.supportsLatinDictionary()) {
            return@withContext emptyList()
        }
        val rawInput = content.compositionText ?: return@withContext emptyList()
        val normalized = LatinWordEngine.normalize(rawInput)
        if (normalized.length !in 1..32 || !LatinWordEngine.isWordLike(normalized)) {
            return@withContext emptyList()
        }
        val words = sortedWords()
        if (words.isEmpty()) {
            return@withContext emptyList()
        }
        val isKnownWord = wordData.withLock { it.containsKey(normalized) }
        val candidates = LatinWordEngine.suggest(
            inputRaw = rawInput,
            words = words,
            isKnownWord = isKnownWord,
            maxCount = maxCandidateCount,
        )
        if (candidates.isEmpty()) {
            return@withContext emptyList()
        }
        val autoCorrection = !isKnownWord &&
            LatinWordEngine.isHighConfidenceAutoCorrection(rawInput, candidates.first())
        candidates.mapIndexed { index, candidate ->
            WordSuggestionCandidate(
                text = LatinWordEngine.applyCase(rawInput, candidate.word),
                confidence = (0.95 - index * 0.07).coerceAtLeast(0.30),
                isEligibleForAutoCommit = autoCorrection && index == 0,
                sourceProvider = this@LatinLanguageProvider,
            )
        }
    }

    override suspend fun notifySuggestionAccepted(subtype: Subtype, candidate: SuggestionCandidate) {
        // We can use flogDebug, flogInfo, flogWarning and flogError for debug logging, which is a wrapper for Logcat
        flogDebug { candidate.toString() }
    }

    override suspend fun notifySuggestionReverted(subtype: Subtype, candidate: SuggestionCandidate) {
        flogDebug { candidate.toString() }
    }

    override suspend fun removeSuggestion(subtype: Subtype, candidate: SuggestionCandidate): Boolean {
        flogDebug { candidate.toString() }
        return false
    }

    override suspend fun getListOfWords(subtype: Subtype): List<String> {
        return sortedWords().map { it.first }
    }

    override suspend fun getFrequencyForWord(subtype: Subtype, word: String): Double {
        return wordData.withLock { it.getOrDefault(LatinWordEngine.normalize(word), 0) / 255.0 }
    }

    override suspend fun destroy() {
        wordData.withLock {
            it.clear()
            sortedWordsCache = null
        }
    }

    private suspend fun sortedWords(): List<Pair<String, Int>> {
        return wordData.withLock { wordData ->
            sortedWordsCache ?: wordData.buildSortedWordsCache().also { sortedWordsCache = it }
        }
    }

    private fun Map<String, Int>.buildSortedWordsCache(): List<Pair<String, Int>> {
        return entries
            .asSequence()
            .filter { (word, _) ->
                word.length in 2..32 && word.all { it.isLetter() || it == '\'' }
            }
            .sortedWith(
                compareByDescending<Map.Entry<String, Int>> { it.value }
                    .thenBy { it.key.length },
            )
            .map { it.key to it.value }
            .toList()
    }

    private fun Subtype.supportsLatinDictionary(): Boolean {
        return locales().any { it.language == "en" }
    }
}
