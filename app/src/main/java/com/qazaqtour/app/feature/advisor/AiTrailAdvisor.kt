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
import androidx.lifecycle.compose.collectAsStateWithLifecycle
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
import kotlinx.coroutines.Job
import kotlinx.coroutines.CancellationException

import android.content.Context
import androidx.compose.ui.res.stringResource
import com.qazaqtour.app.R
import com.qazaqtour.app.core.domain.util.AppLanguage
import com.qazaqtour.app.core.ui.model.labelRes

class AiTrailAdvisor(
    private val api: GeminiApi,
    private val apiKey: String,
    private val context: Context? = null
) {
    private fun str(resId: Int, vararg args: Any): String {
        return context?.getString(resId, *args) ?: when (resId) {
            R.string.advisor_offline_recommendation -> "\uD83C\uDFD4\uFE0F \u041B\u043E\u043A\u0430\u043B\u044C\u043D\u0430\u044F \u0440\u0435\u043A\u043E\u043C\u0435\u043D\u0434\u0430\u0446\u0438\u044F (\u041E\u0444\u043B\u0430\u0439\u043D-\u0440\u0435\u0436\u0438\u043C):\n\u0420\u0435\u043A\u043E\u043C\u0435\u043D\u0434\u0443\u0435\u043C: \u00AB${args.getOrNull(0)}\u00BB (${args.getOrNull(1)}).\n\u2022 \u0421\u043B\u043E\u0436\u043D\u043E\u0441\u0442\u044C: ${args.getOrNull(2)}\n\u2022 \u0414\u0438\u0441\u0442\u0430\u043D\u0446\u0438\u044F: ${args.getOrNull(3)}\n\u2022 \u041C\u043E\u0431\u0438\u043B\u044C\u043D\u0430\u044F \u0441\u0432\u044F\u0437\u044C: ${args.getOrNull(4)}"
            R.string.advisor_no_match -> "No matching trails found."
            R.string.trail_cell_yes -> "Yes"
            R.string.trail_cell_no -> "No"
            R.string.unit_format_distance_km -> "${args.getOrNull(0)} km"
            R.string.advisor_error_network -> "Failed to get recommendation. Check your network."
            else -> ""
        }
    }

    suspend fun recommend(userQuery: String, catalog: List<Trail>): Result<String> = try {
        if (apiKey.isBlank()) {
            Result.success(fallbackOfflineRecommendation(userQuery, catalog))
        } else {
            val langCode = AppLanguage.current().code
            val contextTrails = catalog.joinToString("\n") {
                val regName = str(it.region.labelRes)
                val diffName = str(it.difficulty.labelRes)
                "- ${it.name} ($regName): $diffName, ${it.distanceKm} km, " +
                    "${it.durationMinutes} min, cell=${it.infrastructure.hasCellSignal}, restrooms=${it.infrastructure.hasRestrooms}, water=${it.infrastructure.hasWaterSource}"
            }
            val systemInstruction = "${str(R.string.advisor_system_instruction)}\nRespond in language: $langCode."
            val prompt = "$systemInstruction\n\nCatalog:\n$contextTrails\n\nQuery: $userQuery"

            val response = api.generateContent(
                apiKey = apiKey,
                body = GeminiRequest(listOf(GeminiContent(listOf(GeminiPart(prompt)))))
            )
            Result.success(response.candidates.firstOrNull()?.content?.parts?.firstOrNull()?.text
                ?: fallbackOfflineRecommendation(userQuery, catalog)
            )
        }
    } catch (exception: CancellationException) {
        throw exception
    } catch (_: Throwable) {
        Result.success(fallbackOfflineRecommendation(userQuery, catalog))
    }

    private fun fallbackOfflineRecommendation(query: String, catalog: List<Trail>): String {
        val q = query.lowercase()
        val match = catalog.maxByOrNull { t ->
            var score = 0
            val regLabel = str(t.region.labelRes).lowercase()
            if (t.name.lowercase().contains(q) || regLabel.contains(q)) score += 10
            if (q.contains("eas") || q.contains("fam") || q.contains("kid") || q.contains("\u043B\u0435\u0433\u043A") || q.contains("\u0441\u0435\u043C") || q.contains("\u0431\u0430\u043B\u0430")) {
                if (t.difficulty.name == "EASY") score += 5
            }
            if (q.contains("hard") || q.contains("tough") || q.contains("\u0441\u043B\u043E\u0436\u043D") || q.contains("\u049B\u0438\u044B\u043D") || q.contains("\u043F\u0438\u043A")) {
                if (t.difficulty.name == "HARD") score += 5
            }
            if ((q.contains("bura") || q.contains("\u0431\u0443\u0440\u0430")) && t.region.name == "BURABAY") score += 8
            if ((q.contains("kols") || q.contains("chary") || q.contains("\u043A\u043E\u043B\u044C\u0441") || q.contains("\u0448\u0430\u0440\u044B\u043D")) && t.region.name == "KOLSAY") score += 8
            if ((q.contains("almat") || q.contains("\u0430\u043B\u043C\u0430\u0442")) && t.region.name == "ALMATY") score += 6
            score
        } ?: return str(R.string.advisor_no_match)

        val cellStatus = if (match.infrastructure.hasCellSignal) {
            str(R.string.trail_cell_yes)
        } else {
            str(R.string.trail_cell_no)
        }
        val distanceStr = str(R.string.unit_format_distance_km, match.distanceKm)
        val regStr = str(match.region.labelRes)
        val diffStr = str(match.difficulty.labelRes)

        return str(
            R.string.advisor_offline_recommendation,
            match.name,
            regStr,
            diffStr,
            distanceStr,
            cellStatus
        )
    }

    fun getNetworkErrorMessage(): String = str(R.string.advisor_error_network)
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
    private var askJob: Job? = null

    fun onQueryChanged(q: String) {
        _uiState.update { it.copy(query = q) }
    }

    fun askAdvisor(customPrompt: String? = null) {
        val queryText = customPrompt ?: _uiState.value.query
        if (queryText.isBlank()) return

        askJob?.cancel()
        askJob = viewModelScope.launch {
            _uiState.update { it.copy(query = queryText, isLoading = true, recommendation = null) }
            val trails = trailRepository.allTrails.first()
            val result = advisor.recommend(queryText, trails)
            _uiState.update {
                it.copy(
                    isLoading = false,
                    recommendation = result.getOrElse { advisor.getNetworkErrorMessage() }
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
    val state by viewModel.uiState.collectAsStateWithLifecycle()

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
            val context = androidx.compose.ui.platform.LocalContext.current
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = MountainGreenPrimary)
                Spacer(modifier = Modifier.size(8.dp))
                Text(
                    text = stringResource(R.string.advisor_title),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = stringResource(R.string.advisor_subtitle),
                fontSize = 12.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Presets for demo
            Text(stringResource(R.string.advisor_hint), fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(6.dp))
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                FilterChip(
                    selected = false,
                    onClick = { viewModel.askAdvisor(context.getString(R.string.advisor_chip_easy_family_prompt)) },
                    label = { Text(stringResource(R.string.advisor_chip_easy_family), fontSize = 11.sp) }
                )
                FilterChip(
                    selected = false,
                    onClick = { viewModel.askAdvisor(context.getString(R.string.advisor_chip_water_prompt)) },
                    label = { Text(stringResource(R.string.advisor_chip_water), fontSize = 11.sp) }
                )
                FilterChip(
                    selected = false,
                    onClick = { viewModel.askAdvisor(context.getString(R.string.advisor_chip_hard_prompt)) },
                    label = { Text(stringResource(R.string.advisor_chip_hard), fontSize = 11.sp) }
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
                    placeholder = { Text(stringResource(R.string.advisor_hint), fontSize = 13.sp) },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                )
                Spacer(modifier = Modifier.size(8.dp))
                Button(
                    onClick = { viewModel.askAdvisor() },
                    colors = ButtonDefaults.buttonColors(containerColor = MountainGreenPrimary),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Default.Send, contentDescription = stringResource(R.string.advisor_send))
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
                    Text(stringResource(R.string.common_loading), fontSize = 13.sp)
                }
            }

            if (state.recommendation != null) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
                ) {
                    Text(
                        text = formatAdvisorText(state.recommendation.orEmpty()),
                        fontSize = 13.sp,
                        lineHeight = 20.sp,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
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
