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

import java.util.UUID

enum class OmniWindowState {
    CLOSED,
    PEEK,
    EXPANDED,
    FOCUS,
    MINIMIZED
}

enum class OmniResultType {
    TEXT_ANSWER,
    CALCULATION,
    TRANSLATION,
    SELECTION_ACTION,
    CLIPBOARD_VIEW,
    SEARCH_RESULT,
    NOTES
}

data class OmniDiscussion(
    val discussionId: String = UUID.randomUUID().toString(),
    val title: String = "New Discussion",
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val isFreshDraft: Boolean = true,
    val isPinned: Boolean = false,
    val draftInput: String = "",
    val activeResultType: OmniResultType = OmniResultType.TEXT_ANSWER,
    val resultTitle: String = "",
    val resultBody: String = "",
    val sourceText: String = "",
    val targetText: String = ""
)
