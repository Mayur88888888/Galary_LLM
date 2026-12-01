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

package com.google.ai.edge.gallery.ui.llmchat

import androidx.lifecycle.viewModelScope
import com.google.ai.edge.gallery.agent.AgentRuntimeExecutor
import com.google.ai.edge.gallery.agent.sessions.LlmSessionManager
import com.google.ai.edge.gallery.data.DataStoreRepository
import com.google.ai.edge.gallery.data.Model
import com.google.ai.edge.gallery.data.SystemPromptRepository
import com.google.ai.edge.gallery.data.Task
import com.google.ai.edge.gallery.ui.common.chat.ChatMessage
import com.google.ai.edge.gallery.ui.common.chat.ChatViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.channels.SendChannel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
open class LlmChatViewModel @Inject constructor(
  private val systemPromptRepository: SystemPromptRepository,
  runtimeExecutor: AgentRuntimeExecutor,
  llmSessionManager: LlmSessionManager,
  dataStoreRepository: DataStoreRepository? = null,
) : ChatViewModel(
  runtimeExecutor = runtimeExecutor,
  llmSessionManager = llmSessionManager,
  dataStoreRepository = dataStoreRepository,
) {

  private val _uiSystemPrompt = MutableStateFlow("")
  val uiSystemPrompt: StateFlow<String> = _uiSystemPrompt.asStateFlow()

  fun loadSystemPrompt(task: Task) {
    viewModelScope.launch {
      systemPromptRepository.getCustomSystemPrompt(task.id).collect { prompt ->
        _uiSystemPrompt.value = prompt ?: task.defaultSystemPrompt
      }
    }
  }

  fun applySystemPromptChange(
    task: Task,
    model: Model,
    newPrompt: String,
    systemPromptUpdatedMessage: String,
  ) {
    _uiSystemPrompt.value = newPrompt
    viewModelScope.launch {
      systemPromptRepository.updateSystemPrompt(task.id, newPrompt)
    }
  }

  open fun resetSession(
    task: Task,
    model: Model,
    systemInstruction: String,
    actionChannel: SendChannel<Any>? = null,
    supportImage: Boolean = false,
    supportAudio: Boolean = false,
    onDone: () -> Unit = {},
    enableConversationConstrainedDecoding: Boolean = false,
    initialMessages: List<Any> = emptyList(),
    clearHistory: Boolean = true,
  ) {
    setIsResettingSession(true)
    if (clearHistory) {
      clearAllMessages(model)
    }
    setIsResettingSession(false)
    onDone()
  }

  open fun sendMessage(
    task: Task,
    model: Model,
    messages: List<ChatMessage>,
  ) {
    for (msg in messages) {
      addMessage(model, msg)
    }
  }

  open fun runAgain(
    task: Task,
    model: Model,
    message: ChatMessage,
  ) {}

  open fun benchmark(
    task: Task,
    model: Model,
    message: ChatMessage,
    promptTokens: Int,
    outputTokens: Int,
  ) {}
}
