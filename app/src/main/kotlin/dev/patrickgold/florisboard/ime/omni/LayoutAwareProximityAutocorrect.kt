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

enum class KeyboardLayoutType {
    QWERTY,
    AZERTY,
    QWERTZ,
    DVORAK
}

data class KeyCoord(val row: Int, val col: Float)

object LayoutMaps {
    val qwerty = mapOf(
        'q' to KeyCoord(0, 0f), 'w' to KeyCoord(0, 1f), 'e' to KeyCoord(0, 2f), 'r' to KeyCoord(0, 3f), 't' to KeyCoord(0, 4f), 'y' to KeyCoord(0, 5f), 'u' to KeyCoord(0, 6f), 'i' to KeyCoord(0, 7f), 'o' to KeyCoord(0, 8f), 'p' to KeyCoord(0, 9f),
        'a' to KeyCoord(1, 0.2f), 's' to KeyCoord(1, 1.2f), 'd' to KeyCoord(1, 2.2f), 'f' to KeyCoord(1, 3.2f), 'g' to KeyCoord(1, 4.2f), 'h' to KeyCoord(1, 5.2f), 'j' to KeyCoord(1, 6.2f), 'k' to KeyCoord(1, 7.2f), 'l' to KeyCoord(1, 8.2f),
        'z' to KeyCoord(2, 0.5f), 'x' to KeyCoord(2, 1.5f), 'c' to KeyCoord(2, 2.5f), 'v' to KeyCoord(2, 3.5f), 'b' to KeyCoord(2, 4.5f), 'n' to KeyCoord(2, 5.5f), 'm' to KeyCoord(2, 6.5f)
    )

    val azerty = mapOf(
        'a' to KeyCoord(0, 0f), 'z' to KeyCoord(0, 1f), 'e' to KeyCoord(0, 2f), 'r' to KeyCoord(0, 3f), 't' to KeyCoord(0, 4f), 'y' to KeyCoord(0, 5f), 'u' to KeyCoord(0, 6f), 'i' to KeyCoord(0, 7f), 'o' to KeyCoord(0, 8f), 'p' to KeyCoord(0, 9f),
        'q' to KeyCoord(1, 0.2f), 's' to KeyCoord(1, 1.2f), 'd' to KeyCoord(1, 2.2f), 'f' to KeyCoord(1, 3.2f), 'g' to KeyCoord(1, 4.2f), 'h' to KeyCoord(1, 5.2f), 'j' to KeyCoord(1, 6.2f), 'k' to KeyCoord(1, 7.2f), 'l' to KeyCoord(1, 8.2f), 'm' to KeyCoord(1, 9.2f),
        'w' to KeyCoord(2, 0.5f), 'x' to KeyCoord(2, 1.5f), 'c' to KeyCoord(2, 2.5f), 'v' to KeyCoord(2, 3.5f), 'b' to KeyCoord(2, 4.5f), 'n' to KeyCoord(2, 5.5f)
    )

    val qwertz = mapOf(
        'q' to KeyCoord(0, 0f), 'w' to KeyCoord(0, 1f), 'e' to KeyCoord(0, 2f), 'r' to KeyCoord(0, 3f), 't' to KeyCoord(0, 4f), 'z' to KeyCoord(0, 5f), 'u' to KeyCoord(0, 6f), 'i' to KeyCoord(0, 7f), 'o' to KeyCoord(0, 8f), 'p' to KeyCoord(0, 9f),
        'a' to KeyCoord(1, 0.2f), 's' to KeyCoord(1, 1.2f), 'd' to KeyCoord(1, 2.2f), 'f' to KeyCoord(1, 3.2f), 'g' to KeyCoord(1, 4.2f), 'h' to KeyCoord(1, 5.2f), 'j' to KeyCoord(1, 6.2f), 'k' to KeyCoord(1, 7.2f), 'l' to KeyCoord(1, 8.2f),
        'y' to KeyCoord(2, 0.5f), 'x' to KeyCoord(2, 1.5f), 'c' to KeyCoord(2, 2.5f), 'v' to KeyCoord(2, 3.5f), 'b' to KeyCoord(2, 4.5f), 'n' to KeyCoord(2, 6.5f), 'm' to KeyCoord(2, 7.5f)
    )

    val dvorak = mapOf(
        'p' to KeyCoord(0, 3f), 'y' to KeyCoord(0, 4f), 'f' to KeyCoord(0, 5f), 'g' to KeyCoord(0, 6f), 'c' to KeyCoord(0, 7f), 'r' to KeyCoord(0, 8f), 'l' to KeyCoord(0, 9f),
        'a' to KeyCoord(1, 0f), 'o' to KeyCoord(1, 1f), 'e' to KeyCoord(1, 2f), 'u' to KeyCoord(1, 3f), 'i' to KeyCoord(1, 4f), 'd' to KeyCoord(1, 5f), 'h' to KeyCoord(1, 6f), 't' to KeyCoord(1, 7f), 'n' to KeyCoord(1, 8f), 's' to KeyCoord(1, 9f),
        'q' to KeyCoord(2, 1f), 'j' to KeyCoord(2, 2f), 'k' to KeyCoord(2, 3f), 'x' to KeyCoord(2, 4f), 'b' to KeyCoord(2, 5f), 'm' to KeyCoord(2, 6f), 'w' to KeyCoord(2, 7f), 'v' to KeyCoord(2, 8f), 'z' to KeyCoord(2, 9f)
    )

    fun getMap(type: KeyboardLayoutType): Map<Char, KeyCoord> {
        return when (type) {
            KeyboardLayoutType.QWERTY -> qwerty
            KeyboardLayoutType.AZERTY -> azerty
            KeyboardLayoutType.QWERTZ -> qwertz
            KeyboardLayoutType.DVORAK -> dvorak
        }
    }
}

object LayoutAwareProximityAutocorrect {
    private val dictionary = setOf(
        "sky", "hello", "come", "dog", "try", "awesome", "happy", "home", "school",
        "avec", "quoi", "zebra", "salut", "zeit", "zum", "haus", "the", "omnitype"
    )

    private fun getNeighbors(c: Char, layout: KeyboardLayoutType): List<Char> {
        val map = LayoutMaps.getMap(layout)
        val coord = map[c] ?: return emptyList()
        return map.filter { (otherChar, otherCoord) ->
            otherChar != c &&
                kotlin.math.abs(otherCoord.row - coord.row) <= 1 &&
                kotlin.math.abs(otherCoord.col - coord.col) <= 1.5f
        }.keys.toList()
    }

    fun autocorrect(typed: String, layout: KeyboardLayoutType): String {
        val t = typed.lowercase()
        if (dictionary.contains(t)) return typed

        // Check 1-substitution neighbor corrections
        for (i in t.indices) {
            val charAt = t[i]
            val neighbors = getNeighbors(charAt, layout)
            for (neighbor in neighbors) {
                val candidate = t.substring(0, i) + neighbor + t.substring(i + 1)
                if (dictionary.contains(candidate)) {
                    return candidate
                }
            }
        }
        return typed
    }
}
