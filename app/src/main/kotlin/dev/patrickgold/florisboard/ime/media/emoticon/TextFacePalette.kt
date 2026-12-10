/*
 * Copyright (C) 2026 The FlorisBoard Contributors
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

package dev.patrickgold.florisboard.ime.media.emoticon

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import dev.patrickgold.florisboard.ime.keyboard3.LocalImeController
import dev.patrickgold.florisboard.ime.keyboard3.interaction.InteractionKind
import dev.patrickgold.florisboard.ime.keyboard3.interaction.LocalInteractionController
import dev.patrickgold.florisboard.ime.theme.FlorisImeUi
import kotlinx.coroutines.launch
import org.florisboard.lib.compose.florisScrollbar
import org.florisboard.lib.snygg.ui.SnyggBox
import org.florisboard.lib.snygg.ui.SnyggText
import org.k3lp.lib.text.asK3String

@Composable
fun TextFacePalette(
    layoutData: EmoticonLayoutData,
    modifier: Modifier = Modifier,
) {
    val imeController = LocalImeController.current
    val interactionController = LocalInteractionController.current
    val scope = rememberCoroutineScope()
    val gridState = rememberLazyGridState()
    val faces = remember(layoutData) { layoutData.arrangement.flatten() }
    val isAsciiArt = layoutData.type == "ascii_art"

    LazyVerticalGrid(
        modifier = modifier
            .fillMaxSize()
            .florisScrollbar(gridState),
        columns = GridCells.Adaptive(minSize = if (isAsciiArt) 136.dp else 68.dp),
        state = gridState,
    ) {
        items(faces, key = { it.icon }) { face ->
            SnyggBox(
                elementName = FlorisImeUi.MediaEmojiKey.elementName,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = if (isAsciiArt) 84.dp else 48.dp)
                    .padding(3.dp)
                    .pointerInput(face.icon) {
                        detectTapGestures(
                            onTap = {
                                interactionController.performFeedback(InteractionKind.KeyPress)
                                scope.launch {
                                    imeController.updateState {
                                        emitText(face.icon.asK3String())
                                    }
                                }
                            },
                        )
                    },
            ) {
                SnyggText(text = face.icon)
            }
        }
    }
}
