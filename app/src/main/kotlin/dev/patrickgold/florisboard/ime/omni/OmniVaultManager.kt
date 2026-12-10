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

data class OmniClipItem(
    val id: String = java.util.UUID.randomUUID().toString(),
    val title: String,
    val content: String,
    val timestamp: Long = System.currentTimeMillis(),
    val isPinned: Boolean = false,
    val category: String = "Recent"
)

object OmniVaultManager {
    private val _clips = MutableStateFlow<List<OmniClipItem>>(
        listOf(
            OmniClipItem(title = "Email Template", content = "Dear Customer, Thank you for your inquiry regarding our services."),
            OmniClipItem(title = "API Endpoint", content = "https://api.omnitype.org/v1/query", isPinned = true),
            OmniClipItem(title = "Meeting Notes", content = "Discussed Q2 roadmap, localization targets, and performance benchmarks.")
        )
    )
    val clips: StateFlow<List<OmniClipItem>> = _clips.asStateFlow()

    fun addClip(title: String, content: String, isPinned: Boolean = false) {
        val newItem = OmniClipItem(title = title, content = content, isPinned = isPinned)
        _clips.value = listOf(newItem) + _clips.value
    }

    fun togglePin(id: String) {
        _clips.value = _clips.value.map {
            if (it.id == id) it.copy(isPinned = !it.isPinned) else it
        }
    }

    fun deleteClip(id: String) {
        _clips.value = _clips.value.filter { it.id != id }
    }
}
