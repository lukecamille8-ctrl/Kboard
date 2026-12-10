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

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class SymbolItem(
    val character: String,
    val name: String,
    val category: String,
    val tags: List<String> = emptyList()
)

object UniversalSymbolManager {
    val emojis = listOf(
        SymbolItem("😀", "Grinning Face", "Emoji", listOf("smile", "happy", "face")),
        SymbolItem("😂", "Face with Tears of Joy", "Emoji", listOf("laugh", "tears", "joy")),
        SymbolItem("🔥", "Fire", "Emoji", listOf("hot", "flame", "trending")),
        SymbolItem("❤️", "Red Heart", "Emoji", listOf("love", "heart", "romance")),
        SymbolItem("🚀", "Rocket", "Emoji", listOf("space", "launch", "fast")),
        SymbolItem("✨", "Sparkles", "Emoji", listOf("magic", "stars", "shine")),
        SymbolItem("👍", "Thumbs Up", "Emoji", listOf("approve", "good", "yes")),
        SymbolItem("🎉", "Party Popper", "Emoji", listOf("celebration", "party", "taadaa")),
        SymbolItem("💡", "Light Bulb", "Emoji", listOf("idea", "bright", "smart")),
        SymbolItem("🌟", "Glowing Star", "Emoji", listOf("star", "shine", "glow"))
    )

    val kaomojis = listOf(
        SymbolItem("(＾◡＾)", "Happy Face", "Kaomoji", listOf("happy", "smile", "friendly")),
        SymbolItem("(╯°□°)╯︵ ┻━┻", "Table Flip", "Kaomoji", listOf("angry", "rage", "flip")),
        SymbolItem("¯\\_(ツ)_/¯", "Shrug", "Kaomoji", listOf("shrug", "dunno", "whatever")),
        SymbolItem("(T_T)", "Crying", "Kaomoji", listOf("sad", "tears", "crying")),
        SymbolItem("(¬_¬)", "Side Eye", "Kaomoji", listOf("suspicious", "skeptical", "side eye")),
        SymbolItem("(づ｡◕‿‿◕｡)づ", "Hug", "Kaomoji", listOf("cute", "hug", "love")),
        SymbolItem("(o_O)", "Surprised", "Kaomoji", listOf("shocked", "surprised", "whoa")),
        SymbolItem("(^_~)", "Wink", "Kaomoji", listOf("wink", "flirt", "playful"))
    )

    val mathSymbols = listOf(
        SymbolItem("±", "Plus-Minus Sign", "Math", listOf("math", "plus", "minus")),
        SymbolItem("≈", "Almost Equal To", "Math", listOf("math", "approximate")),
        SymbolItem("≠", "Not Equal To", "Math", listOf("math", "inequality")),
        SymbolItem("≤", "Less-Than or Equal To", "Math", listOf("math", "le")),
        SymbolItem("≥", "Greater-Than or Equal To", "Math", listOf("math", "ge")),
        SymbolItem("÷", "Division Sign", "Math", listOf("math", "division")),
        SymbolItem("×", "Multiplication Sign", "Math", listOf("math", "multiply")),
        SymbolItem("∫", "Integral", "Math", listOf("calculus", "integral")),
        SymbolItem("∑", "Summation", "Math", listOf("math", "sum")),
        SymbolItem("√", "Square Root", "Math", listOf("math", "sqrt")),
        SymbolItem("∞", "Infinity", "Math", listOf("math", "infinity")),
        SymbolItem("∂", "Partial Differential", "Math", listOf("calculus", "partial"))
    )

    val currencySymbols = listOf(
        SymbolItem("$", "Dollar Sign", "Currency", listOf("usd", "dollar")),
        SymbolItem("€", "Euro Sign", "Currency", listOf("eur", "euro")),
        SymbolItem("£", "Pound Sign", "Currency", listOf("gbp", "pound")),
        SymbolItem("¥", "Yen / Yuan Sign", "Currency", listOf("jpy", "cny", "yen")),
        SymbolItem("₹", "Indian Rupee Sign", "Currency", listOf("inr", "rupee")),
        SymbolItem("₩", "Won Sign", "Currency", listOf("krw", "won")),
        SymbolItem("₽", "Ruble Sign", "Currency", listOf("rub", "ruble")),
        SymbolItem("₿", "Bitcoin Sign", "Currency", listOf("btc", "crypto", "bitcoin")),
        SymbolItem("¢", "Cent Sign", "Currency", listOf("cent")),
        SymbolItem("₴", "Hryvnia Sign", "Currency", listOf("uah", "hryvnia"))
    )

    val punctuations = listOf(
        SymbolItem("—", "Em Dash", "Punctuation", listOf("dash", "punctuation")),
        SymbolItem("–", "En Dash", "Punctuation", listOf("dash")),
        SymbolItem("…", "Horizontal Ellipsis", "Punctuation", listOf("dots", "ellipsis")),
        SymbolItem("“", "Left Double Quotation Mark", "Punctuation", listOf("quote")),
        SymbolItem("”", "Right Double Quotation Mark", "Punctuation", listOf("quote")),
        SymbolItem("‘", "Left Single Quotation Mark", "Punctuation", listOf("quote")),
        SymbolItem("’", "Right Single Quotation Mark", "Punctuation", listOf("quote")),
        SymbolItem("‹", "Single Left-Pointing Angle Quotation Mark", "Punctuation", listOf("angle")),
        SymbolItem("›", "Single Right-Pointing Angle Quotation Mark", "Punctuation", listOf("angle")),
        SymbolItem("«", "Left-Pointing Double Angle Quotation Mark", "Punctuation", listOf("angle")),
        SymbolItem("»", "Right-Pointing Double Angle Quotation Mark", "Punctuation", listOf("angle")),
        SymbolItem("¡", "Inverted Exclamation Mark", "Punctuation", listOf("exclamation")),
        SymbolItem("¿", "Inverted Question Mark", "Punctuation", listOf("question"))
    )

    val otherSymbols = listOf(
        SymbolItem("★", "Black Star", "Other", listOf("star", "shape")),
        SymbolItem("☆", "White Star", "Other", listOf("star")),
        SymbolItem("♠", "Spade Suit", "Other", listOf("card", "spade")),
        SymbolItem("♣", "Club Suit", "Other", listOf("card", "club")),
        SymbolItem("♥", "Heart Suit", "Other", listOf("card", "heart")),
        SymbolItem("♦", "Diamond Suit", "Other", listOf("card", "diamond")),
        SymbolItem("©", "Copyright Sign", "Other", listOf("legal", "copyright")),
        SymbolItem("®", "Registered Sign", "Other", listOf("legal", "registered")),
        SymbolItem("™", "Trade Mark Sign", "Other", listOf("legal", "trademark")),
        SymbolItem("§", "Section Sign", "Other", listOf("section")),
        SymbolItem("¶", "Pilcrow Sign", "Other", listOf("paragraph")),
        SymbolItem("†", "Dagger", "Other", listOf("dagger")),
        SymbolItem("‡", "Double Dagger", "Other", listOf("dagger"))
    )

    private val _favorites = MutableStateFlow<List<SymbolItem>>(listOf(emojis[0], emojis[3], mathSymbols[0], currencySymbols[0]))
    val favorites: StateFlow<List<SymbolItem>> = _favorites.asStateFlow()

    private val _recent = MutableStateFlow<List<SymbolItem>>(listOf(emojis[1], emojis[2], mathSymbols[1]))
    val recent: StateFlow<List<SymbolItem>> = _recent.asStateFlow()

    fun addRecent(item: SymbolItem) {
        val current = _recent.value.toMutableList()
        current.removeAll { it.character == item.character }
        current.add(0, item)
        if (current.size > 24) current.removeAt(current.size - 1)
        _recent.value = current
    }

    fun toggleFavorite(item: SymbolItem) {
        val current = _favorites.value.toMutableList()
        if (current.any { it.character == item.character }) {
            current.removeAll { it.character == item.character }
        } else {
            current.add(item)
        }
        _favorites.value = current
    }

    fun search(query: String): List<SymbolItem> {
        if (query.isBlank()) return emptyList()
        val q = query.lowercase()
        val all = emojis + kaomojis + mathSymbols + currencySymbols + punctuations + otherSymbols
        return all.filter {
            it.name.lowercase().contains(q) || it.tags.any { tag -> tag.contains(q) } || it.character.contains(q)
        }
    }
}
