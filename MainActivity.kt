package com.brawlassistant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF151922)
private val Panel = Color(0xFF202633)
private val Accent = Color(0xFF6D9EFF)
private val Muted = Color(0xFF9AA6B8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { BrawlAssistantApp() }
    }
}

@Composable
fun BrawlAssistantApp() {
    var selected by remember { mutableStateOf(0) }
    var analysisRunning by remember { mutableStateOf(false) }
    var coachEnabled by remember { mutableStateOf(true) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Accent,
            background = Ink,
            surface = Panel,
            onBackground = Color.White,
            onSurface = Color.White
        )
    ) {
        Scaffold(
            containerColor = Ink,
            bottomBar = {
                NavigationBar(containerColor = Panel) {
                    NavigationBarItem(
                        selected == 0, { selected = 0 },
                        icon = { Icon(Icons.Default.CenterFocusStrong, null) },
                        label = { Text("Анализ") }
                    )
                    NavigationBarItem(
                        selected == 1, { selected = 1 },
                        icon = { Icon(Icons.Default.School, null) },
                        label = { Text("Тренер") }
                    )
                    NavigationBarItem(
                        selected == 2, { selected = 2 },
                        icon = { Icon(Icons.Default.EmojiEvents, null) },
                        label = { Text("Статистика") }
                    )
                    NavigationBarItem(
                        selected == 3, { selected = 3 },
                        icon = { Icon(Icons.Default.Settings, null) },
                        label = { Text("Настройки") }
                    )
                }
            }
        ) { padding ->
            Column(
                Modifier.fillMaxSize().padding(padding).padding(horizontal = 18.dp)
            ) {
                Header()
                when (selected) {
                    0 -> AnalysisScreen(analysisRunning) { analysisRunning = it }
                    1 -> CoachScreen(coachEnabled) { coachEnabled = it }
                    2 -> StatsScreen()
                    else -> SettingsScreen()
                }
            }
        }
    }
}

@Composable
private fun Header() {
    Row(
        Modifier.fillMaxWidth().padding(top = 22.dp, bottom = 22.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text("BRAWL ASSISTANT", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 19.sp)
            Text("Помощник для тренировок", color = Muted, fontSize = 12.sp)
        }
        Surface(color = Color(0xFF263B32), shape = RoundedCornerShape(50)) {
            Text("BETA", color = Color(0xFF8FE0B0), modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp), fontSize = 11.sp)
        }
    }
}

@Composable
private fun SectionTitle(title: String, subtitle: String) {
    Text(title, fontSize = 23.sp, fontWeight = FontWeight.Bold, color = Color.White)
    Spacer(Modifier.height(5.dp))
    Text(subtitle, color = Muted, fontSize = 13.sp)
    Spacer(Modifier.height(18.dp))
}

@Composable
private fun PanelCard(content: @Composable ColumnScope.() -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = Panel,
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(Modifier.padding(17.dp), content = content)
    }
}

@Composable
private fun AnalysisScreen(running: Boolean, onRunningChange: (Boolean) -> Unit) {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item { SectionTitle("Анализ экрана", "Подсказки по ситуации в матче") }
        item {
            PanelCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Visibility, null, tint = Accent, modifier = Modifier.size(28.dp))
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text("Распознавание ситуации", fontWeight = FontWeight.SemiBold)
                        Text("Демо-режим интерфейса", color = Muted, fontSize = 12.sp)
                    }
                    Switch(checked = running, onCheckedChange = onRunningChange)
                }
                Spacer(Modifier.height(14.dp))
                Text(
                    if (running) "Демо-анализ включён. Подключение к захвату экрана ещё не настроено."
                    else "Включи демо-режим, чтобы посмотреть состояние панели.",
                    color = Muted, fontSize = 13.sp
                )
            }
        }
        item {
            PanelCard {
                Text("Рекомендация", fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(8.dp))
                Text("Держись рядом с укрытием и не трать атаку без уверенной цели.", color = Color.White)
                Spacer(Modifier.height(6.dp))
                Text("Пример подсказки — не анализ реального матча.", color = Muted, fontSize = 11.sp)
            }
        }
        item {
            PanelCard {
                Text("Следующий этап", fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(6.dp))
                Text("Добавить добровольный захват экрана Android и распознавание элементов интерфейса. Управление игрой автоматически не выполняется.", color = Muted, fontSize = 13.sp)
            }
        }
    }
}

@Composable
private fun CoachScreen(enabled: Boolean, onEnabled: (Boolean) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        SectionTitle("Тренер", "Тактические подсказки и тренировочный режим")
        PanelCard {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("Тактические подсказки", fontWeight = FontWeight.SemiBold)
                    Text("Советы по позиционированию и выбору цели", color = Muted, fontSize = 12.sp)
                }
                Switch(enabled, onEnabled)
            }
        }
        PanelCard {
            Text("Тренировочный симулятор", fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(8.dp))
            Text("Здесь позже появится отдельная мини-среда, где бот сможет самостоятельно двигаться и выбирать действия без подключения к матчам Brawl Stars.", color = Muted, fontSize = 13.sp)
            Spacer(Modifier.height(12.dp))
            OutlinedButton(onClick = { }) { Text("Симулятор — следующий этап") }
        }
    }
}

@Composable
private fun StatsScreen() {
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        SectionTitle("Статистика", "Локальные тренировочные показатели")
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            StatCard("Матчи", "0", Modifier.weight(1f))
            StatCard("Победы", "0", Modifier.weight(1f))
            StatCard("Кубки", "—", Modifier.weight(1f))
        }
        PanelCard {
            Text("История", fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(8.dp))
            Text("Пока нет записей. После тренировок здесь можно вести заметки о результатах.", color = Muted, fontSize = 13.sp)
        }
    }
}

@Composable
private fun StatCard(label: String, value: String, modifier: Modifier = Modifier) {
    Surface(modifier, color = Panel, shape = RoundedCornerShape(16.dp)) {
        Column(Modifier.padding(13.dp)) {
            Text(value, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text(label, color = Muted, fontSize = 11.sp)
        }
    }
}

@Composable
private fun SettingsScreen() {
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        SectionTitle("Настройки", "Устройство и разрешения")
        PanelCard {
            Text("Устройство", fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(8.dp))
            Text("Realme C67 · Android 14–15", color = Muted, fontSize = 13.sp)
        }
        PanelCard {
            Text("Конфиденциальность", fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(8.dp))
            Text("Захват экрана, если он будет добавлен, будет запускаться только после явного разрешения Android. Приложение не читает пароль или данные аккаунта.", color = Muted, fontSize = 13.sp)
        }
        PanelCard {
            Text("Версия", fontWeight = FontWeight.SemiBold)
            Text("0.1.0 · стартовый макет", color = Muted, fontSize = 13.sp)
        }
    }
}
