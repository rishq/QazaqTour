package com.qazaqtour.app.feature.advisor

import androidx.lifecycle.SavedStateHandle
import androidx.compose.runtime.remember
import java.util.Locale
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.foundation.layout.imePadding
import androidx.compose.ui.text.style.TextOverflow
import com.qazaqtour.app.core.ui.theme.TextMuted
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
import androidx.compose.material.icons.automirrored.filled.Send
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
import androidx.compose.material3.Surface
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

data class AdvisorResponse(
    val text: String,
    val isOffline: Boolean
)

class AiTrailAdvisor(
    private val api: GeminiApi,
    private val apiKey: String,
    private val context: Context? = null
) {
    private fun str(resId: Int, vararg args: Any): String {
        return context?.getString(resId, *args) ?: when (resId) {
            R.string.advisor_offline_recommendation -> "[Offline Recommendation]:\nTrail: ${args.getOrNull(0)} (${args.getOrNull(1)}).\nDifficulty: ${args.getOrNull(2)}\nDistance: ${args.getOrNull(3)}\nCell: ${args.getOrNull(4)}"
            R.string.advisor_no_match -> "No matching trails found."
            R.string.trail_cell_yes -> "Yes"
            R.string.trail_cell_no -> "No"
            R.string.unit_format_distance_km -> "${args.getOrNull(0)} km"
            R.string.advisor_error_network -> "Failed to get recommendation. Check your network."
            R.string.advisor_kw_almaty -> "almat,\u0430\u043B\u043C\u0430\u0442"
            R.string.advisor_kw_burabay -> "bura,borov,\u0431\u0443\u0440\u0430,\u0431\u043E\u0440\u043E\u0432"
            R.string.advisor_kw_kolsay -> "kols,chary,\u043A\u043E\u043B\u044C\u0441,\u0448\u0430\u0440\u044B\u043D"
            R.string.advisor_kw_easy -> "eas,kid,fam,\u043B\u0435\u0433\u043A,\u0441\u0435\u043C"
            R.string.advisor_kw_hard -> "hard,tough,\u0441\u043B\u043E\u0436\u043D,\u043F\u0438\u043A"
            else -> ""
        }
    }

    suspend fun recommend(userQuery: String, catalog: List<Trail>): Result<AdvisorResponse> = try {
        if (apiKey.isBlank()) {
            Result.success(AdvisorResponse(fallbackOfflineRecommendation(userQuery, catalog), isOffline = true))
        } else {
            val langCode = AppLanguage.current().code
            val contextTrails = catalog.joinToString("\n") {
                val regName = str(it.region.labelRes)
                val diffName = str(it.difficulty.labelRes)
                val cellText = if (it.infrastructure.hasCellSignal) "yes" else "no"
                val waterText = if (it.infrastructure.hasWaterSource) "yes" else "no"
                val restroomsText = if (it.infrastructure.hasRestrooms) "yes" else "no"
                "- ${it.name} ($regName): $diffName, ${it.distanceKm} km, " +
                    "${it.durationMinutes} min, cell_signal=$cellText, restrooms=$restroomsText, water_source=$waterText"
            }
            // The resource has a language slot; reading it without the argument throws.
            val language = Locale(langCode).getDisplayLanguage(Locale.ENGLISH)
            val systemInstruction = str(R.string.advisor_system_instruction, language)
            val prompt = "$systemInstruction\n\nCatalog:\n$contextTrails\n\nQuery: $userQuery"

            val response = api.generateContent(
                apiKey = apiKey,
                body = GeminiRequest(listOf(GeminiContent(listOf(GeminiPart(prompt)))))
            )
            val rawText = response.candidates.firstOrNull()?.content?.parts?.firstOrNull()?.text
            if (rawText != null) {
                val cleanedText = rawText
                    .replace(Regex("""\s*\(?cell\s*=\s*(false|true)\)?|\s*\(?cell_signal\s*=\s*(no|yes)\)?""", RegexOption.IGNORE_CASE), "")
                    .trim()
                Result.success(AdvisorResponse(cleanedText, isOffline = false))
            } else {
                Result.success(AdvisorResponse(fallbackOfflineRecommendation(userQuery, catalog), isOffline = true))
            }
        }
    } catch (exception: CancellationException) {
        throw exception
    } catch (error: Throwable) {
        // Type only: a silent fallback hid a crash here, and messages may carry request data.
        runCatching { android.util.Log.w("AiTrailAdvisor", "Gemini request failed: ${error.javaClass.simpleName}") }
        Result.success(AdvisorResponse(fallbackOfflineRecommendation(userQuery, catalog), isOffline = true))
    }

    private fun fallbackOfflineRecommendation(query: String, catalog: List<Trail>): String {
        val q = query.lowercase()
        val easyKw = str(R.string.advisor_kw_easy).split(",").map { it.trim().lowercase() }.filter { it.isNotEmpty() }
        val hardKw = str(R.string.advisor_kw_hard).split(",").map { it.trim().lowercase() }.filter { it.isNotEmpty() }
        val buraKw = str(R.string.advisor_kw_burabay).split(",").map { it.trim().lowercase() }.filter { it.isNotEmpty() }
        val kolsKw = str(R.string.advisor_kw_kolsay).split(",").map { it.trim().lowercase() }.filter { it.isNotEmpty() }
        val almaKw = str(R.string.advisor_kw_almaty).split(",").map { it.trim().lowercase() }.filter { it.isNotEmpty() }

        var bestScore = 0
        var bestTrail: Trail? = null
        for (t in catalog) {
            var score = 0
            val regLabel = str(t.region.labelRes).lowercase()
            if (t.name.lowercase().contains(q) || regLabel.contains(q)) score += 10
            if (easyKw.any { q.contains(it) } && t.difficulty.name == "EASY") score += 5
            if (hardKw.any { q.contains(it) } && t.difficulty.name == "HARD") score += 5
            if (buraKw.any { q.contains(it) } && t.region.name == "BURABAY") score += 8
            if (kolsKw.any { q.contains(it) } && t.region.name == "KOLSAY") score += 8
            if (almaKw.any { q.contains(it) } && t.region.name == "ALMATY") score += 6

            if (score > bestScore) {
                bestScore = score
                bestTrail = t
            }
        }
        val match = if (bestScore > 0) bestTrail else null
        if (match == null) return str(R.string.advisor_no_match)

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
    val recommendation: String? = null,
    val isOffline: Boolean = false
)

class AiAdvisorViewModel(
    private val advisor: AiTrailAdvisor,
    private val trailRepository: TrailRepository,
    private val saved: SavedStateHandle = SavedStateHandle()
) : ViewModel() {

    private val _uiState = MutableStateFlow(AiAdvisorUiState(query = saved["query"] ?: ""))
    val uiState: StateFlow<AiAdvisorUiState> = _uiState.asStateFlow()
    private var askJob: Job? = null

    fun onQueryChanged(q: String) {
        saved["query"] = q
        _uiState.update { it.copy(query = q) }
    }

    fun askAdvisor(customPrompt: String? = null) {
        val queryText = customPrompt ?: _uiState.value.query
        if (queryText.isBlank()) return

        askJob?.cancel()
        askJob = viewModelScope.launch {
            _uiState.update { it.copy(query = queryText, isLoading = true, recommendation = null, isOffline = false) }
            val trails = trailRepository.allTrails.first()
            val result = advisor.recommend(queryText, trails)
            _uiState.update {
                it.copy(
                    isLoading = false,
                    recommendation = result.getOrNull()?.text ?: advisor.getNetworkErrorMessage(),
                    isOffline = result.getOrNull()?.isOffline ?: false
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
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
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
                color = TextMuted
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
                    placeholder = { Text(stringResource(R.string.advisor_hint), fontSize = 13.sp, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                    maxLines = 3,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                )
                Spacer(modifier = Modifier.size(8.dp))
                Button(
                    onClick = { viewModel.askAdvisor() },
                    colors = ButtonDefaults.buttonColors(containerColor = MountainGreenPrimary),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.AutoMirrored.Filled.Send, contentDescription = stringResource(R.string.advisor_send))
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
                    Column {
                        if (state.isOffline) {
                            Surface(
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.padding(start = 16.dp, top = 12.dp)
                            ) {
                                Text(
                                    text = stringResource(R.string.advisor_offline_mode_badge),
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                        }
                        Text(
                            text = remember(state.recommendation) { formatAdvisorText(state.recommendation.orEmpty()) },
                            fontSize = 13.sp,
                            lineHeight = 20.sp,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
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
