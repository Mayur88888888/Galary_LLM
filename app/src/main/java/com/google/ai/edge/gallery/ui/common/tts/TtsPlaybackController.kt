/*
 * Copyright 2025 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.google.ai.edge.gallery.ui.common.tts

import android.content.Context
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow

interface TtsPlaybackController {
  val playbackStarts: SharedFlow<Unit>
  val activeMessageId: StateFlow<String?>
  val isAvailable: Boolean
  fun stop()
}

class DefaultTtsPlaybackController : TtsPlaybackController {
  override val playbackStarts: SharedFlow<Unit> = MutableSharedFlow()
  override val activeMessageId: StateFlow<String?> = MutableStateFlow(null)
  override val isAvailable: Boolean = false
  override fun stop() {}
}

fun rememberChatTtsController(context: Context): TtsPlaybackController {
  return DefaultTtsPlaybackController()
}
