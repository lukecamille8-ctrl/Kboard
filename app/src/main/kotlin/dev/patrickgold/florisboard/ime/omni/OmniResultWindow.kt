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

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Undo
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun OmniResultWindow(
    visible: Boolean,
    onClose: () -> Unit,
    onInsertText: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var discussions = remember { mutableStateListOf(OmniDiscussion(title = "Welcome to Kboard Omni")) }
    var currentIndex by remember { mutableIntStateOf(0) }
    var promptInput by remember { mutableStateOf("") }

    val currentDiscussion = discussions.getOrNull(currentIndex) ?: OmniDiscussion()

    AnimatedVisibility(
        visible = visible,
        enter = slideInVertically(initialOffsetY = { it }),
        exit = slideOutVertically(targetOffsetY = { it }),
        modifier = modifier.fillMaxWidth()
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
                .heightIn(min = 140.dp, max = 260.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceContainerHighest
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
                    .pointerInput(Unit) {
                        detectHorizontalDragGestures { _, dragAmount ->
                            if (dragAmount > 50) {
                                // Swipe right -> previous discussion
                                if (currentIndex > 0) currentIndex--
                            } else if (dragAmount < -50) {
                                // Swipe left -> next discussion or create fresh discussion
                                if (currentIndex < discussions.lastIndex) {
                                    currentIndex++
                                } else {
                                    discussions.add(OmniDiscussion(title = "Discussion ${discussions.size + 1}", isFreshDraft = true))
                                    currentIndex = discussions.lastIndex
                                }
                            }
                        }
                    },
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Top bar / header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp), verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { if (currentIndex > 0) currentIndex-- }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Previous Discussion", modifier = Modifier.size(18.dp))
                        }
                        Text(
                            text = "${currentDiscussion.title} (${currentIndex + 1}/${discussions.size})",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold
                        )
                        IconButton(onClick = {
                            if (currentIndex < discussions.lastIndex) {
                                currentIndex++
                            } else {
                                discussions.add(OmniDiscussion(title = "Discussion ${discussions.size + 1}", isFreshDraft = true))
                                currentIndex = discussions.lastIndex
                            }
                        }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Next Discussion", modifier = Modifier.size(18.dp))
                        }
                    }
                    IconButton(onClick = onClose) {
                        Icon(Icons.Default.Close, contentDescription = "Close Omni Window", modifier = Modifier.size(18.dp))
                    }
                }

                // Content Area
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surface, shape = MaterialTheme.shapes.small)
                        .padding(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    if (currentDiscussion.isFreshDraft && currentDiscussion.resultBody.isEmpty()) {
                        Text(
                            text = "Ask Omni or type a calculation (e.g. 45+55) or summarize text...",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.outline
                        )
                    } else {
                        Text(
                            text = currentDiscussion.resultTitle.ifEmpty { "Result:" },
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = currentDiscussion.resultBody.ifEmpty { currentDiscussion.title },
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }

                // Follow-up input & Action buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = promptInput,
                        onValueChange = { promptInput = it },
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 40.dp),
                        placeholder = { Text("Ask Omni / Calculate...", fontSize = 12.sp) },
                        textStyle = MaterialTheme.typography.bodySmall,
                        singleLine = true
                    )
                    TextButton(onClick = {
                        if (promptInput.isNotBlank()) {
                            val computed = if (promptInput.any { it in "+-*/" }) {
                                OmniTools.calculate(promptInput)
                            } else {
                                OmniTools.summarize(promptInput)
                            }
                            discussions[currentIndex] = currentDiscussion.copy(
                                title = promptInput,
                                resultTitle = "Omni Answer",
                                resultBody = computed,
                                isFreshDraft = false
                            )
                            promptInput = ""
                        }
                    }) {
                        Text("Ask")
                    }
                    if (currentDiscussion.resultBody.isNotEmpty()) {
                        IconButton(onClick = { onInsertText(currentDiscussion.resultBody) }) {
                            Icon(Icons.Default.Done, contentDescription = "Insert", modifier = Modifier.size(20.dp))
                        }
                    }
                }
            }
        }
    }
}
