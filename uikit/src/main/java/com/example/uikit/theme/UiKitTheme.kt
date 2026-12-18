package com.example.uikit.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * Краткое описание: Единая цветовая палитра и типографика библиотеки UIKit.
 * Дата создания: 18-12-2026
 * Автор создания: Гусенков
 */
object UiKitColors {
    val Primary = Color(0xFFF84D6B)
    val PrimaryLight = Color(0xFFFFE8EC)
    val PrimaryDark = Color(0xFFD93855)
    val TextPrimary = Color(0xFF1E1E24)
    val TextSecondary = Color(0xFF7A7A85)
    val Border = Color(0xFFE2E2E8)
    val Error = Color(0xFFE53935)
    val Disabled = Color(0xFFBDBDBD)
    val Background = Color(0xFFFFFFFF)
}

val UiKitTypography = Typography(
    headlineMedium = TextStyle(fontSize = 24.sp, fontWeight = FontWeight.Bold, color = UiKitColors.Primary),
    titleMedium = TextStyle(fontSize = 18.sp, fontWeight = FontWeight.SemiBold, color = UiKitColors.TextPrimary),
    bodyMedium = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.Normal, color = UiKitColors.TextPrimary),
    labelLarge = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
)

@Composable
fun ImatchUiKitTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = UiKitColors.Primary,
            secondary = UiKitColors.PrimaryLight,
            error = UiKitColors.Error,
            background = UiKitColors.Background
        ),
        typography = UiKitTypography,
        content = content
    )
}
