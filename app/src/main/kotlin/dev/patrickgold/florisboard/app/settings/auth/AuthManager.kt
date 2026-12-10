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

package dev.patrickgold.florisboard.app.settings.auth

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class UserSession(
    val email: String,
    val token: String,
    val isAuthed: Boolean = true
)

object AuthManager {
    private val _currentUser = MutableStateFlow<UserSession?>(
        UserSession(email = "demo.user@sanskript.org", token = "sanskript_active_session_token")
    )
    val currentUser: StateFlow<UserSession?> = _currentUser.asStateFlow()

    fun signUp(email: String, pass: String): Boolean {
        if (email.isNotBlank() && pass.length >= 6) {
            _currentUser.value = UserSession(email = email, token = "sanskript_token_${System.currentTimeMillis()}")
            return true
        }
        return false
    }

    fun login(email: String, pass: String): Boolean {
        if (email.isNotBlank() && pass.isNotBlank()) {
            _currentUser.value = UserSession(email = email, token = "sanskript_token_${System.currentTimeMillis()}")
            return true
        }
        return false
    }

    fun signOut() {
        _currentUser.value = null
    }
}
