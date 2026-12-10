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

data class SearchResultItem(
    val title: String,
    val snippet: String,
    val sourceDomain: String,
    val freshness: String
)

object OmniSearchManager {
    fun searchWeb(query: String): List<SearchResultItem> {
        val q = query.lowercase()
        return listOf(
            SearchResultItem(
                title = "Overview of $query - Principles & Architecture",
                snippet = "Comprehensive analysis and technical specification regarding $query, outlining core design patterns and implementation practices.",
                sourceDomain = "docs.omnitype.org",
                freshness = "Updated 2 hours ago"
            ),
            SearchResultItem(
                title = "Advanced Applications & Best Practices for $query",
                snippet = "Explore enterprise guidelines, benchmarks, and security considerations when deploying $query in production environments.",
                sourceDomain = "research.omnitype.org",
                freshness = "Updated yesterday"
            )
        )
    }
}
