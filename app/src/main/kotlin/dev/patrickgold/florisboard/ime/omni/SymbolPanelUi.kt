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

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Keyboard
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SymbolPanelUi(
    onSymbolSelected: (String) -> Unit,
    onReturnToKeyboard: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val activeTab by SymbolPanelManager.activeTab.collectAsState()
    val searchQuery by SymbolPanelManager.searchQuery.collectAsState()
    val favorites by UniversalSymbolManager.favorites.collectAsState()
    val recent by UniversalSymbolManager.recent.collectAsState()

    val displayItems = when {
        searchQuery.isNotBlank() -> UniversalSymbolManager.search(searchQuery)
        activeTab == SymbolTab.FAVORITES -> favorites
        activeTab == SymbolTab.RECENT -> recent
        activeTab == SymbolTab.EMOJI -> UniversalSymbolManager.emojis
        activeTab == SymbolTab.KAOMOJI -> UniversalSymbolManager.kaomojis
        activeTab == SymbolTab.MATH -> UniversalSymbolManager.mathSymbols
        activeTab == SymbolTab.CURRENCY -> UniversalSymbolManager.currencySymbols
        activeTab == SymbolTab.PUNCTUATION -> UniversalSymbolManager.punctuations
        activeTab == SymbolTab.OTHER -> UniversalSymbolManager.otherSymbols
        else -> recent
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Top Bar: Search & Return to Keyboard (⌨️)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onReturnToKeyboard) {
                Icon(Icons.Default.Keyboard, contentDescription = "Return to Keyboard")
            }
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { SymbolPanelManager.setSearchQuery(it) },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp),
                placeholder = { Text("Search symbols, emoji, kaomoji...", fontSize = 12.sp) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, modifier = Modifier.size(18.dp)) },
                singleLine = true,
                textStyle = MaterialTheme.typography.bodySmall
            )
        }

        // Top-Level Secondary Tabs (Favorites, Recent)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            ButtonDefaults.textButtonColors()
            androidx.compose.material3.TextButton(onClick = { SymbolPanelManager.setActiveTab(SymbolTab.FAVORITES) }) {
                Text("⭐ Favorites (${favorites.size})")
            }
            androidx.compose.material3.TextButton(onClick = { SymbolPanelManager.setActiveTab(SymbolTab.RECENT) }) {
                Text("🕐 Recent")
            }
        }

        // Symbol Grid Content
        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 48.dp),
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            items(displayItems) { item ->
                Column(
                    modifier = Modifier
                        .height(48.dp)
                        .background(MaterialTheme.colorScheme.surfaceContainerHighest, shape = MaterialTheme.shapes.small)
                        .clickable {
                            UniversalSymbolManager.addRecent(item)
                            onSymbolSelected(item.character)
                        },
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(text = item.character, fontSize = 22.sp)
                }
            }
        }

        // Bottom Category Tabs
        ScrollableTabRow(
            selectedTabIndex = activeTab.ordinal,
            modifier = Modifier.fillMaxWidth(),
            edgePadding = 0.dp
        ) {
            SymbolTab.entries.forEach { tab ->
                if (tab != SymbolTab.FAVORITES && tab != SymbolTab.RECENT) {
                    Tab(
                        selected = activeTab == tab,
                        onClick = { SymbolPanelManager.setActiveTab(tab) },
                        text = { Text(tab.name.lowercase().replaceFirstChar { it.uppercase() }) }
                    )
                }
            }
        }
    }
}
