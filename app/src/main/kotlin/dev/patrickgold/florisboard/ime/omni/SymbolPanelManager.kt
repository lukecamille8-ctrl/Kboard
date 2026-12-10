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

enum class SymbolTab {
    FAVORITES,
    RECENT,
    EMOJI,
    KAOMOJI,
    MATH,
    CURRENCY,
    PUNCTUATION,
    OTHER
}

object SymbolPanelManager {
    private val _activeTab = MutableStateFlow(SymbolTab.RECENT)
    val activeTab: StateFlow<SymbolTab> = _activeTab.asStateFlow()

    private val _stayOpen = MutableStateFlow(false)
    val stayOpen: StateFlow<Boolean> = _stayOpen.asStateFlow()

    private val _showAllKaomoji = MutableStateFlow(false)
    val showAllKaomoji: StateFlow<Boolean> = _showAllKaomoji.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    fun setActiveTab(tab: SymbolTab) {
        _activeTab.value = tab
    }

    fun setStayOpen(enabled: Boolean) {
        _stayOpen.value = enabled
    }

    fun setShowAllKaomoji(enabled: Boolean) {
        _showAllKaomoji.value = enabled
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }
}
