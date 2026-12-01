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

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.google.ai.edge.gallery.data.BuiltInTaskId
import com.google.ai.edge.gallery.data.Category
import com.google.ai.edge.gallery.data.Model
import com.google.ai.edge.gallery.data.Task
import com.google.ai.edge.gallery.ui.common.chat.ChatMessage
import com.google.ai.edge.gallery.ui.common.chat.ChatView
import com.google.ai.edge.gallery.ui.common.chat.SendMessageTrigger
import com.google.ai.edge.gallery.ui.modelmanager.ModelManagerViewModel

@Composable
fun LlmChatScreen(
  modelManagerViewModel: ModelManagerViewModel,
  taskId: String,
  navigateUp: () -> Unit,
  viewModel: LlmChatViewModel,
  modifier: Modifier = Modifier,
  skillCount: Int = 0,
  mcpCount: Int = 0,
  mcpToolsCount: Int = 0,
  onFirstToken: (Model) -> Unit = {},
  onGenerateResponseDone: (Model) -> Unit = {},
  onResetSessionClickedOverride: ((Task, Model, List<ChatMessage>, Boolean) -> Unit)? = null,
  onSkillClicked: (() -> Unit)? = null,
  onMcpClicked: (() -> Unit)? = null,
  showImagePicker: Boolean = false,
  showAudioPicker: Boolean = false,
  showTextFilePicker: Boolean = false,
  getActiveSkills: (() -> List<String>)? = null,
  composableBelowMessageList: (@Composable (Model) -> Unit)? = null,
  allowEditingSystemPrompt: Boolean = false,
  curSystemPrompt: String = "",
  onSystemPromptChanged: ((String) -> Unit)? = null,
  emptyStateComposable: (@Composable (Model) -> Unit)? = null,
  sendMessageTrigger: SendMessageTrigger? = null,
) {
  val defaultTask = remember(taskId) {
    Task(
      id = taskId,
      label = "Agent Chat",
      category = Category.LLM,
      models = mutableListOf(),
    )
  }

  ChatView(
    task = defaultTask,
    viewModel = viewModel,
    modelManagerViewModel = modelManagerViewModel,
    onSendMessage = { model, messages ->
      viewModel.sendMessage(task = defaultTask, model = model, messages = messages)
    },
    onRunAgainClicked = { model, message ->
      viewModel.runAgain(task = defaultTask, model = model, message = message)
    },
    onBenchmarkClicked = { model, message, promptTokens, outputTokens ->
      viewModel.benchmark(
        task = defaultTask,
        model = model,
        message = message,
        promptTokens = promptTokens,
        outputTokens = outputTokens,
      )
    },
    navigateUp = navigateUp,
    modifier = modifier,
    skillCount = skillCount,
    mcpCount = mcpCount,
    onSkillClicked = { onSkillClicked?.invoke() },
    onMcpClicked = { onMcpClicked?.invoke() },
    showImagePicker = showImagePicker,
    showAudioPicker = showAudioPicker,
    showTextFilePicker = showTextFilePicker,
    composableBelowMessageList = { model ->
      composableBelowMessageList?.invoke(model)
    },
    emptyStateComposable = { model ->
      emptyStateComposable?.invoke(model)
    },
    allowEditingSystemPrompt = allowEditingSystemPrompt,
    curSystemPrompt = curSystemPrompt,
    onSystemPromptChanged = { onSystemPromptChanged?.invoke(it) },
    sendMessageTrigger = sendMessageTrigger,
  )
}
