package com.qazaqtour.app.feature.advisor

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.qazaqtour.app.core.data.remote.GeminiApi
import com.qazaqtour.app.core.data.remote.GeminiContent
import com.qazaqtour.app.core.data.remote.GeminiPart
import com.qazaqtour.app.core.data.remote.GeminiRequest
import com.qazaqtour.app.core.data.repository.TrailRepository
import com.qazaqtour.app.core.domain.model.Trail
import com.qazaqtour.app.core.ui.theme.MountainGreenPrimary
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AiTrailAdvisor(
    private val api: GeminiApi,
    private val apiKey: String
) {
    suspend fun recommend(userQuery: String, catalog: List<Trail>): Result<String> = runCatching {
        if (apiKey.isBlank()) {
            return Result.success(fallbackOfflineRecommendation(userQuery, catalog))
        }

        val context = catalog.joinToString("\n") {
            "- ${it.name} (${it.region.displayName}): ${it.difficulty.displayName}, ${it.distanceKm} км, " +
                "${it.durationMinutes} мин, связь=${it.infrastructure.hasCellSignal}, туалеты=${it.infrastructure.hasRestrooms}, вода=${it.infrastructure.hasWaterSource}"
        }
        val prompt = """
            Ты — опытный горный гид QazaqTour по Казахстану.
            Подбери туристу 1-2 подходящих маршрута СТРОГО из списка ниже.
            Укажи ориентировочное время, уровень сложности, наличие связи и 2 коротких совета по безопасности/снаряжению.
            Отвечай дружелюбно, структурированно и кратко на русском языке. Не используй Markdown-разметку и звездочки (**).
            
            Каталог маршрутов:
            $context
            
            Запрос туриста: $userQuery
        """.trimIndent()

        val response = api.generateContent(
            apiKey = apiKey,
            body = GeminiRequest(listOf(GeminiContent(listOf(GeminiPart(prompt)))))
        )
        response.candidates.firstOrNull()?.content?.parts?.firstOrNull()?.text
            ?: fallbackOfflineRecommendation(userQuery, catalog)
    }.recover {
        fallbackOfflineRecommendation(userQuery, catalog)
    }

    private fun fallbackOfflineRecommendation(query: String, catalog: List<Trail>): String {
        val q = query.lowercase()
        val match = catalog.maxByOrNull { t ->
            var score = 0
            if (t.name.lowercase().contains(q) || t.region.displayName.lowercase().contains(q)) score += 10
            if (q.contains("легк") || q.contains("сем") || q.contains("дет")) {
                if (t.difficulty.name == "EASY") score += 5
            }
            if (q.contains("сложн") || q.contains("высок") || q.contains("пик")) {
                if (t.difficulty.name == "HARD") score += 5
            }
            if (q.contains("бураба") && t.region.name == "BURABAY") score += 8
            if ((q.contains("кольс") || q.contains("чарын")) && t.region.name == "KOLSAY") score += 8
            if (q.contains("алмат") && t.region.name == "ALMATY") score += 6
            score
        } ?: return "Маршруты временно недоступны."

        return """
            🏔️ Локальная рекомендация (Офлайн-режим):
            Рекомендуем: "${match.name}" (${match.region.displayName}).
            • Сложность: ${match.difficulty.displayName}
            • Дистанция: ${match.distanceKm} км (~${match.durationMinutes / 60} часов)
            • Мобильная связь: ${if (match.infrastructure.hasCellSignal) "Есть" else "Отсутствует (сохраните офлайн-карту!)"}
            
            💡 Совет: возьмите запас воды и удобную трекинговую обувь.
        """.trimIndent()
    }
}

data class AiAdvisorUiState(
    val query: String = "",
    val isLoading: Boolean = false,
    val recommendation: String? = null
)

class AiAdvisorViewModel(
    private val advisor: AiTrailAdvisor,
    private val trailRepository: TrailRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AiAdvisorUiState())
    val uiState: StateFlow<AiAdvisorUiState> = _uiState.asStateFlow()

    fun onQueryChanged(q: String) {
        _uiState.update { it.copy(query = q) }
    }

    fun askAdvisor(customPrompt: String? = null) {
        val queryText = customPrompt ?: _uiState.value.query
        if (queryText.isBlank()) return

        viewModelScope.launch {
            _uiState.update { it.copy(query = queryText, isLoading = true, recommendation = null) }
            val trails = trailRepository.allTrails.first()
            val result = advisor.recommend(queryText, trails)
            _uiState.update {
                it.copy(
                    isLoading = false,
                    recommendation = result.getOrDefault("Не удалось получить рекомендацию. Проверьте сеть.")
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun AiAdvisorSheet(
    viewModel: AiAdvisorViewModel,
    onDismiss: () -> Unit
) {
    val state by viewModel.uiState.collectAsState()

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = MountainGreenPrimary)
                Spacer(modifier = Modifier.size(8.dp))
                Text(
                    text = "AI Trail Advisor (Gemini 2.5)",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Умный подбор пеших маршрутов по уровню сложности, времени и инфраструктуре.",
                fontSize = 12.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Presets for demo
            Text("Популярные сценарии:", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(6.dp))
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                FilterChip(
                    selected = false,
                    onClick = { viewModel.askAdvisor("Легкий маршрут на 3 часа возле Алматы для семьи с детьми") },
                    label = { Text("Семейный на 3ч", fontSize = 11.sp) }
                )
                FilterChip(
                    selected = false,
                    onClick = { viewModel.askAdvisor("Красивый маршрут в Бурабае без сложного подъема") },
                    label = { Text("Бурабай без подъема", fontSize = 11.sp) }
                )
                FilterChip(
                    selected = false,
                    onClick = { viewModel.askAdvisor("Сложный хайкинг с набором высоты более 1000м") },
                    label = { Text("Высокогорный трек", fontSize = 11.sp) }
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = state.query,
                    onValueChange = viewModel::onQueryChanged,
                    placeholder = { Text("Спросите о маршруте...", fontSize = 13.sp) },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                )
                Spacer(modifier = Modifier.size(8.dp))
                Button(
                    onClick = { viewModel.askAdvisor() },
                    colors = ButtonDefaults.buttonColors(containerColor = MountainGreenPrimary),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Default.Send, contentDescription = "Отправить")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (state.isLoading) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CircularProgressIndicator(color = MountainGreenPrimary, modifier = Modifier.size(24.dp))
                    Spacer(modifier = Modifier.size(12.dp))
                    Text("AI анализирует маршруты...", fontSize = 13.sp)
                }
            }

            if (state.recommendation != null) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F8E9))
                ) {
                    Text(
                        text = formatAdvisorText(state.recommendation.orEmpty()),
                        fontSize = 13.sp,
                        lineHeight = 20.sp,
                        color = Color(0xFF1B5E20),
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

private fun formatAdvisorText(raw: String): AnnotatedString {
    val cleaned = raw
        .replace(Regex("(?m)^\\s*[*-]\\s+"), "• ")
        .replace(Regex("(?m)^#{1,3}\\s+"), "")
    return buildAnnotatedString {
        val parts = cleaned.split("**")
        parts.forEachIndexed { index, segment ->
            val text = segment.replace("*", "")
            if (index % 2 == 1) {
                withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
                    append(text)
                }
            } else {
                append(text)
            }
        }
    }
}
