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

package com.google.ai.edge.gallery.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Color

object ThemeSettings {
  val themeOverride = mutableStateOf<Any?>(null)
}

@Immutable
data class VocabGamePalette(
  val isDark: Boolean = false,
  val chromeText: Color = Color(0xFF1F1F1F),
  val chromeDivider: Color = Color(0xFFE0E0E0),
  val chromePill: Color = Color(0xFFF2F2F2),
  val chromePillStroke: Color = Color(0xFFE0E0E0),
  val screenBackground: Color = Color(0xFFFFFFFF),
  val resultsBackgroundShapesAlpha: Float = 0.5f,
  val chromePrimaryValueText: Color = Color(0xFF1F1F1F),
  val resultsScoreBadgeFill: Color = Color(0xFFE8F0FE),
  val resultsScoreBadgeStroke: Color = Color(0xFFD2E3FC),
  val chromeTextMuted: Color = Color(0xFF757575),
  val newHighScoreBadgeFill: Color = Color(0xFFFEF7E0),
  val newHighScoreBadgeText: Color = Color(0xFFB06000),
  val scoreGold: Color = Color(0xFFF9AB00),
  val primaryCtaFill: Color = Color(0xFF1A73E8),
  val primaryCtaText: Color = Color.White,
  val secondaryCtaText: Color = Color(0xFF1A73E8),
  val secondaryCtaStroke: Color = Color(0xFF1A73E8),
  val container: Color = Color(0xFFF8F9FA),
  val button: Color = Color(0xFF1A73E8),
  val onButton: Color = Color.White,
  val green: Color = Color(0xFF34A853),
  val blue: Color = Color(0xFF4285F4),
  val pink: Color = Color(0xFFF439A0),
  val yellow: Color = Color(0xFFFBBC04),
  val successEdgeGlow: Color = Color(0xFF34A853),
  val urgentEdgeGlow: Color = Color(0xFFEA4335),
  val edgeGlowMaxAlpha: Float = 0.6f,
  val popGreen: Color = Color(0xFF1E8E3E),
  val urgentRed: Color = Color(0xFFD93025),
  val stickerFrameOutline: Color = Color(0xFFE0E0E0),
  val popBannerFill: Color = Color(0xFFE8F0FE),
  val popBannerStroke: Color = Color(0xFFD2E3FC),
  val interactivePillFill: Color = Color(0xFFF1F3F4),
  val interactivePillText: Color = Color(0xFF202124),
  val obstacleCardText: Color = Color(0xFF202124),
  val runnerTrackLine: Color = Color(0xFFBDC1C6),
  val runnerTrackDash: Color = Color(0xFF80868B),
  val obstacleCardDefaultBorder: Color = Color(0xFFDADCE0),
  val obstacleCardFill: Color = Color.White,
)

@Immutable
data class CustomColors(
  val errorTextColor: Color = Color(0xFFD93025),
  val errorContainerColor: Color = Color(0xFFFCE8E6),
  val linkColor: Color = Color(0xFF1A73E8),
  val positiveStrokeColor: Color = Color(0xFF34A853),
  val negativeStrokeColor: Color = Color(0xFFEA4335),
  val lassoStrokeColor: Color = Color(0xFF4285F4),
  val warningTextColor: Color = Color(0xFFE37400),
  val userBubbleBgColor: Color = Color(0xFFE8F0FE),
  val agentBubbleBgColor: Color = Color(0xFFF1F3F4),
  val recordButtonBgColor: Color = Color(0xFFEA4335),
  val waveFormBgColor: Color = Color(0xFF1A73E8),
  val successColor: Color = Color(0xFF1E8E3E),
  val bgStarColor: Color = Color(0xFFFBBC04),
  val tabHeaderBgColor: Color = Color(0xFFF1F3F4),
  val newFeatureContainerColor: Color = Color(0xFFE8F0FE),
  val newFeatureTextColor: Color = Color(0xFF1A73E8),
  val cameraHudGlowColor: Color = Color(0xFF4285F4),
  val onCameraHudGlowColor: Color = Color.White,
  val taskIconColors: List<Color> = listOf(
    Color(0xFF4285F4),
    Color(0xFF34A853),
    Color(0xFFFBBC05),
    Color(0xFFEA4335),
  ),
  val taskBgColors: List<Color> = listOf(
    Color(0xFFE8F0FE),
    Color(0xFFE6F4EA),
    Color(0xFFFEF7E0),
    Color(0xFFFCE8E6),
  ),
  val taskBgGradientColors: List<List<Color>> = listOf(
    listOf(Color(0xFFE8F0FE), Color(0xFFD2E3FC)),
    listOf(Color(0xFFE6F4EA), Color(0xFFCEEAD6)),
    listOf(Color(0xFFFEF7E0), Color(0xFFFEEFC3)),
    listOf(Color(0xFFFCE8E6), Color(0xFFFAD2CF)),
  ),
  val vocabGamePalette: VocabGamePalette = VocabGamePalette(),
)

val LocalCustomColors = staticCompositionLocalOf { CustomColors() }

val MaterialTheme.customColors: CustomColors
  @Composable
  @ReadOnlyComposable
  get() = LocalCustomColors.current

@Composable
fun GalleryTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  content: @Composable () -> Unit
) {
  val colorScheme = if (darkTheme) darkColorScheme() else lightColorScheme()
  val customColors = if (darkTheme) {
    CustomColors(
      userBubbleBgColor = Color(0xFF303134),
      agentBubbleBgColor = Color(0xFF202124),
      vocabGamePalette = VocabGamePalette(isDark = true, screenBackground = Color(0xFF121212), chromeText = Color.White),
    )
  } else {
    CustomColors()
  }

  CompositionLocalProvider(LocalCustomColors provides customColors) {
    MaterialTheme(
      colorScheme = colorScheme,
      content = content
    )
  }
}
