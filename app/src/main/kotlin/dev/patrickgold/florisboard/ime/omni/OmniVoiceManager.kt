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

data class VoiceNote(
    val id: String = java.util.UUID.randomUUID().toString(),
    val transcript: String,
    val timestamp: Long = System.currentTimeMillis(),
    val durationSeconds: Int
)

object OmniVoiceManager {
    private val _isRecording = MutableStateFlow(false)
    val isRecording: StateFlow<Boolean> = _isRecording.asStateFlow()

    private val _liveTranscript = MutableStateFlow("")
    val liveTranscript: StateFlow<String> = _liveTranscript.asStateFlow()

    private val _savedNotes = MutableStateFlow<List<VoiceNote>>(emptyList())
    val savedNotes: StateFlow<List<VoiceNote>> = _savedNotes.asStateFlow()

    fun startRecording() {
        _isRecording.value = true
        _liveTranscript.value = "Listening..."
    }

    fun stopRecording(simulatedTranscript: String = "Meeting notes recorded successfully with action items.") {
        _isRecording.value = false
        val note = VoiceNote(transcript = simulatedTranscript, durationSeconds = 14)
        _savedNotes.value = listOf(note) + _savedNotes.value
        _liveTranscript.value = simulatedTranscript
    }

    fun cancelRecording() {
        _isRecording.value = false
        _liveTranscript.value = ""
    }
}
