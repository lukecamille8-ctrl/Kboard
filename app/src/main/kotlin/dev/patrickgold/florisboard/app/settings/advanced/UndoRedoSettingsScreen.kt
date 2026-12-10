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

package dev.patrickgold.florisboard.app.settings.advanced

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.SegmentedListItem
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.patrickgold.florisboard.app.components.ScrollableScreenColumn
import dev.patrickgold.florisboard.app.components.SegmentedListColumn
import dev.patrickgold.florisboard.app.components.FlorisScreenNg
import dev.patrickgold.florisboard.ime.omni.UndoRedoMode
import dev.patrickgold.florisboard.ime.omni.UndoRedoSettingsManager

@Composable
fun UndoRedoSettingsScreen() {
    val currentMode by UndoRedoSettingsManager.mode.collectAsState()
    val haptic by UndoRedoSettingsManager.hapticFeedback.collectAsState()
    val previewPill by UndoRedoSettingsManager.undoPreviewPill.collectAsState()
    val shake by UndoRedoSettingsManager.shakeToUndo.collectAsState()
    val lockMode by UndoRedoSettingsManager.lockMode.collectAsState()

    FlorisScreenNg(
        title = "Undo, Redo & Arrows",
        previewFieldVisible = true,
    ) { contentPadding ->
        ScrollableScreenColumn(contentPadding) {
            // Live Preview Animation Card
            OutlinedCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("Live Preview (${currentMode.label})", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(
                        text = when (currentMode) {
                            UndoRedoMode.APPLE_MINIMAL -> "Spacebar hold = Trackpad cursor. 3-finger swipe = Undo/Redo."
                            UndoRedoMode.TOOLBAR_VISIBLE -> "Always visible toolbar above keyboard with edit buttons."
                            UndoRedoMode.GESTURES_ONLY -> "2-finger gestures and spacebar trackpad swipes active."
                            UndoRedoMode.CLASSIC_BUTTONS -> "Compact long-press buttons on bottom row next to spacebar."
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            SegmentedListColumn(title = "Mode Selector") {
                val modes = UndoRedoMode.entries
                modes.forEachIndexed { index, mode ->
                    val isSelected = currentMode == mode
                    SegmentedListItem(
                        onClick = { UndoRedoSettingsManager.setMode(mode) },
                        shapes = ListItemDefaults.segmentedShapes(index, modes.size),
                        content = {
                            Column {
                                Text(mode.label, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal)
                                Text(
                                    text = when (mode) {
                                        UndoRedoMode.APPLE_MINIMAL -> "Best for fast typists. Clean & accidental-proof."
                                        UndoRedoMode.TOOLBAR_VISIBLE -> "Always visible edit toolbar."
                                        UndoRedoMode.GESTURES_ONLY -> "Pure gesture control for power users."
                                        UndoRedoMode.CLASSIC_BUTTONS -> "Classic bottom row buttons with long-press guard."
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.outline
                                )
                            }
                        }
                    )
                }
            }

            SegmentedListColumn(title = "Extra Toggles") {
                val count = 4
                SegmentedListItem(
                    onClick = { UndoRedoSettingsManager.setHapticFeedback(!haptic) },
                    shapes = ListItemDefaults.segmentedShapes(0, count),
                    content = { Text("Haptic Feedback for Undo / Redo") },
                    trailingContent = { Switch(checked = haptic, onCheckedChange = { UndoRedoSettingsManager.setHapticFeedback(it) }) }
                )
                SegmentedListItem(
                    onClick = { UndoRedoSettingsManager.setUndoPreviewPill(!previewPill) },
                    shapes = ListItemDefaults.segmentedShapes(1, count),
                    content = { Text("Undo Preview Pill") },
                    trailingContent = { Switch(checked = previewPill, onCheckedChange = { UndoRedoSettingsManager.setUndoPreviewPill(it) }) }
                )
                SegmentedListItem(
                    onClick = { UndoRedoSettingsManager.setShakeToUndo(!shake) },
                    shapes = ListItemDefaults.segmentedShapes(2, count),
                    content = { Text("Shake to Undo") },
                    trailingContent = { Switch(checked = shake, onCheckedChange = { UndoRedoSettingsManager.setShakeToUndo(it) }) }
                )
                SegmentedListItem(
                    onClick = { UndoRedoSettingsManager.setLockMode(!lockMode) },
                    shapes = ListItemDefaults.segmentedShapes(3, count),
                    content = { Text("Lock Mode") },
                    trailingContent = { Switch(checked = lockMode, onCheckedChange = { UndoRedoSettingsManager.setLockMode(it) }) }
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Button(
                    onClick = { UndoRedoSettingsManager.resetToDefaults() },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Reset to Default (Apple Minimal)")
                }
            }
        }
    }
}
