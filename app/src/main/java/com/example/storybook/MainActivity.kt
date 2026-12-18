package com.example.storybook

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.uikit.components.*
import com.example.uikit.theme.ImatchUiKitTheme

/**
 * Краткое описание: Демонстрационное приложение StoryBook для визуализации компонентов библиотеки UIKit.
 * Дата создания: 18-12-2026
 * Автор создания: Гусенков
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ImatchUiKitTheme {
                StoryBookScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoryBookScreen() {
    var normalText by remember { mutableStateOf("") }
    var errorText by remember { mutableStateOf("invalid_email") }
    var selectedCategory by remember { mutableStateOf("Image") }
    var isChecked by remember { mutableStateOf(true) }
    var isUnchecked by remember { mutableStateOf(false) }
    var currentPage by remember { mutableIntStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("UIKit StoryBook", style = MaterialTheme.typography.headlineMedium) }
            )
        },
        bottomBar = {
            UiKitBottomBar(
                onHomeClick = { currentPage = 0 },
                onActionClick = { currentPage = 1 },
                onStatsClick = { currentPage = 2 }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("1. Typography & Colors", style = MaterialTheme.typography.titleMedium)
            Text("Headline Medium (24sp Bold)", style = MaterialTheme.typography.headlineMedium)
            Text("Body Medium (14sp Regular)", style = MaterialTheme.typography.bodyMedium)

            HorizontalDivider()
            Text("2. Buttons (All States)", style = MaterialTheme.typography.titleMedium)
            UiKitButton(text = "Primary Active Button", onClick = {})
            UiKitButton(text = "Outlined Button", onClick = {}, isOutlined = true)
            UiKitButton(text = "Loading Button", onClick = {}, isLoading = true)
            UiKitButton(text = "Disabled Button", onClick = {}, enabled = false)
            HorizontalDivider()
            Text("3. TextFields (All States)", style = MaterialTheme.typography.titleMedium)
            UiKitTextField(
                value = normalText,
                onValueChange = { normalText = it },
                label = "Normal State (Enter text)"
            )
            UiKitTextField(
                value = errorText,
                onValueChange = { errorText = it },
                label = "Error State",
                errorMessage = "Некорректный формат ввода"
            )
            UiKitTextField(
                value = "Disabled value",
                onValueChange = {},
                label = "Disabled State",
                enabled = false
            )

            HorizontalDivider()
            Text("4. Select (BottomSheet)", style = MaterialTheme.typography.titleMedium)
            UiKitSelect(
                label = "Выберите категорию игры",
                options = listOf("Image", "Circle", "Tournament"),
                selectedOption = selectedCategory,
                onOptionSelected = { selectedCategory = it }
            )

            HorizontalDivider()
            Text("5. Checkboxes (All States)", style = MaterialTheme.typography.titleMedium)
            UiKitCheckbox(checked = isChecked, onCheckedChange = { isChecked = it }, label = "Checked State")
            UiKitCheckbox(checked = isUnchecked, onCheckedChange = { isUnchecked = it }, label = "Unchecked State")
            UiKitCheckbox(checked = true, onCheckedChange = {}, label = "Disabled State", enabled = false)

            HorizontalDivider()
            Text("6. Pagination & Timer", style = MaterialTheme.typography.titleMedium)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                UiKitPagination(totalPages = 3, currentPage = currentPage)
                UiKitTimer(initialSeconds = 90)
            }
            UiKitButton(
                text = "Next Page (${currentPage + 1}/3)",
                onClick = { currentPage = (currentPage + 1) % 3 },
                isOutlined = true
            )

            HorizontalDivider()
            Text("7. Card Component", style = MaterialTheme.typography.titleMedium)
            UiKitCard(
                title = "Schedule Combat",
                subtitle = "Пример переиспользуемой карточки из модуля :uikit",
                onClick = {}
            )
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
