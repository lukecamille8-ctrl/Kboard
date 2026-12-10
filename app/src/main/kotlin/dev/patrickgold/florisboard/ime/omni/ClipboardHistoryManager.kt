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

enum class RetentionDuration(val label: String, val millis: Long) {
    ONE_HOUR("1 Hour", 3600_000L),
    ONE_DAY("24 Hours", 86400_000L),
    SEVEN_DAYS("7 Days", 7 * 86400_000L),
    THIRTY_DAYS("30 Days", 30 * 86400_000L),
    ONE_YEAR("1 Year", 365 * 86400_000L),
    NEVER("Never Expire", Long.MAX_VALUE)
}

data class ClipboardHistoryItem(
    val id: String = java.util.UUID.randomUUID().toString(),
    val text: String,
    val title: String = "",
    val timestamp: Long = System.currentTimeMillis(),
    val isPinned: Boolean = false,
    val retention: RetentionDuration = RetentionDuration.THIRTY_DAYS
) {
    fun isExpired(): Boolean {
        if (isPinned || retention == RetentionDuration.NEVER) return false
        return System.currentTimeMillis() - timestamp > retention.millis
    }
}

object ClipboardHistoryManager {
    private val _history = MutableStateFlow<List<ClipboardHistoryItem>>(emptyList())
    val history: StateFlow<List<ClipboardHistoryItem>> = _history.asStateFlow()

    fun recordClip(text: String, title: String = "", retention: RetentionDuration = RetentionDuration.THIRTY_DAYS) {
        if (text.isBlank()) return
        val newItem = ClipboardHistoryItem(
            text = text,
            title = title.ifEmpty { text.take(24) },
            retention = retention
        )
        // Avoid duplicate top item
        val current = _history.value.toMutableList()
        current.removeAll { it.text == text }
        current.add(0, newItem)
        _history.value = current
    }

    fun togglePin(id: String) {
        _history.value = _history.value.map {
            if (it.id == id) it.copy(isPinned = !it.isPinned) else it
        }
    }

    fun setRetention(id: String, duration: RetentionDuration) {
        _history.value = _history.value.map {
            if (it.id == id) it.copy(retention = duration) else it
        }
    }

    fun deleteItem(id: String) {
        _history.value = _history.value.filter { it.id != id }
    }

    fun cleanupExpired() {
        _history.value = _history.value.filter { !it.isExpired() || it.isPinned }
    }
}
