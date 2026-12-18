package com.example.uikit.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.uikit.theme.UiKitColors
import kotlinx.coroutines.delay

/**
 * Краткое описание: Кнопка UIKit с поддержкой состояний Primary, Secondary, Loading и Disabled.
 * Дата создания: 18-12-2026
 * Автор создания: Гусенков
 */
@Composable
fun UiKitButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isLoading: Boolean = false,
    isOutlined: Boolean = false
) {
    if (isOutlined) {
        OutlinedButton(
            onClick = onClick,
            enabled = enabled && !isLoading,
            border = BorderStroke(1.5.dp, if (enabled) UiKitColors.Primary else UiKitColors.Disabled),
            shape = RoundedCornerShape(50),
            modifier = modifier.fillMaxWidth().height(50.dp)
        ) {
            Text(text, color = if (enabled) UiKitColors.Primary else UiKitColors.Disabled)
        }
    } else {
        Button(
            onClick = onClick,
            enabled = enabled && !isLoading,
            colors = ButtonDefaults.buttonColors(containerColor = UiKitColors.Primary),
            shape = RoundedCornerShape(50),
            modifier = modifier.fillMaxWidth().height(50.dp)
        ) {
            if (isLoading) {
                CircularProgressIndicator(color = Color.White, modifier = Modifier.size(22.dp), strokeWidth = 2.dp)
            } else {
                Text(text, style = MaterialTheme.typography.labelLarge)
            }
        }
    }
}

@Composable
fun UiKitPagination(
    totalPages: Int,
    currentPage: Int,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        repeat(totalPages) { index ->
            val selected = index == currentPage
            Box(
                modifier = Modifier
                    .size(if (selected) 10.dp else 8.dp)
                    .clip(CircleShape)
                    .background(if (selected) UiKitColors.Primary else UiKitColors.PrimaryLight)
            )
        }
    }
}

@Composable
fun UiKitCard(
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth().clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = UiKitColors.Primary)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(text = title, style = MaterialTheme.typography.titleMedium, color = Color.White)
            Spacer(modifier = Modifier.height(6.dp))
            Text(text = subtitle, style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(alpha = 0.9f))
        }
    }
}

@Composable
fun UiKitBottomBar(
    onHomeClick: () -> Unit,
    onActionClick: () -> Unit,
    onStatsClick: () -> Unit
) {
    BottomAppBar(containerColor = UiKitColors.Primary) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onHomeClick) {
                Icon(Icons.Default.Home, contentDescription = "Home", tint = Color.White)
            }
            FloatingActionButton(
                onClick = onActionClick,
                containerColor = Color.White,
                contentColor = UiKitColors.Primary,
                shape = CircleShape
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
            IconButton(onClick = onStatsClick) {
                Icon(Icons.Default.BarChart, contentDescription = "Stats", tint = Color.White)
            }
        }
    }
}

@Composable
fun UiKitTimer(
    initialSeconds: Int,
    modifier: Modifier = Modifier
) {
    var secondsLeft by remember { mutableIntStateOf(initialSeconds) }

    LaunchedEffect(secondsLeft) {
        if (secondsLeft > 0) {
            delay(1000L)
            secondsLeft--
        }
    }

    val mins = secondsLeft / 60
    val secs = secondsLeft % 60
    Surface(
        color = UiKitColors.PrimaryLight,
        shape = RoundedCornerShape(12.dp),
        modifier = modifier
    ) {
        Text(
            text = String.format("%02d:%02d", mins, secs),
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )
    }
}
