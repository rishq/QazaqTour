package com.qazaqtour.app.feature.tracker

import androidx.compose.foundation.layout.imePadding
import android.text.format.DateFormat
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ReportProblem
import androidx.compose.material.icons.filled.RoundaboutRight
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Straight
import androidx.compose.material.icons.filled.TurnLeft
import androidx.compose.material.icons.filled.TurnRight
import androidx.compose.material.icons.filled.TurnSharpLeft
import androidx.compose.material.icons.filled.TurnSharpRight
import androidx.compose.material.icons.filled.TurnSlightLeft
import androidx.compose.material.icons.filled.TurnSlightRight
import androidx.compose.material.icons.filled.UTurnLeft
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qazaqtour.app.R
import com.qazaqtour.app.core.domain.model.RouteStep
import com.qazaqtour.app.core.domain.model.TravelMode
import com.qazaqtour.app.core.domain.util.NavProgress
import com.qazaqtour.app.core.domain.util.UnitSystem
import com.qazaqtour.app.core.ui.components.LocalUnitSystem
import com.qazaqtour.app.core.ui.components.formatDistanceKm
import com.qazaqtour.app.core.ui.components.formatElevationMeters
import java.util.Date
import java.util.Locale
import kotlin.math.roundToInt

private val PanelColor = Color(0xF2141815)
private val PanelShape = RoundedCornerShape(24.dp)

@Composable
internal fun Panel(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Surface(
        modifier = modifier,
        shape = PanelShape,
        color = PanelColor,
        contentColor = Color(0xFFF1F4EF),
        border = BorderStroke(1.dp, Color(0x1FFFFFFF)),
        shadowElevation = 8.dp,
        content = content
    )
}

internal fun maneuverTextRes(step: RouteStep?): Int = when {
    step == null -> R.string.livenav_to_destination
    step.type == "roundabout" || step.type == "rotary" ->
        if (step.exit != null) R.string.livenav_roundabout_exit else R.string.livenav_roundabout
    else -> when (step.modifier) {
        "left" -> R.string.livenav_turn_left
        "right" -> R.string.livenav_turn_right
        "slight left" -> R.string.livenav_slight_left
        "slight right" -> R.string.livenav_slight_right
        "sharp left" -> R.string.livenav_sharp_left
        "sharp right" -> R.string.livenav_sharp_right
        "uturn" -> R.string.livenav_uturn
        else -> R.string.livenav_straight
    }
}

private fun maneuverIcon(step: RouteStep?): ImageVector = when {
    step == null -> Icons.Default.Flag
    step.type == "roundabout" || step.type == "rotary" -> Icons.Default.RoundaboutRight
    else -> when (step.modifier) {
        "left" -> Icons.Default.TurnLeft
        "right" -> Icons.Default.TurnRight
        "slight left" -> Icons.Default.TurnSlightLeft
        "slight right" -> Icons.Default.TurnSlightRight
        "sharp left" -> Icons.Default.TurnSharpLeft
        "sharp right" -> Icons.Default.TurnSharpRight
        "uturn" -> Icons.Default.UTurnLeft
        else -> Icons.Default.Straight
    }
}

@Composable
internal fun InstructionCard(
    state: LiveNavState,
    onRetry: () -> Unit,
    onStop: () -> Unit,
    modifier: Modifier = Modifier
) {
    val progress: NavProgress? = state.progress
    Panel(modifier.fillMaxWidth()) {
        Row(Modifier.padding(start = 16.dp, top = 12.dp, bottom = 12.dp, end = 4.dp), verticalAlignment = Alignment.CenterVertically) {
            val accent = MaterialTheme.colorScheme.primary
            if (progress == null) {
                if (state.isRouting || (!state.routeError && state.route == null)) {
                    CircularProgressIndicator(Modifier.size(32.dp), color = accent, strokeWidth = 3.dp)
                }
            } else {
                Icon(
                    if (progress.arrived) Icons.Default.Flag else maneuverIcon(progress.nextStep),
                    contentDescription = null,
                    modifier = Modifier.size(44.dp),
                    tint = accent
                )
            }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                when {
                    progress?.arrived == true -> Text(stringResource(R.string.livenav_arrived), fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    progress != null -> {
                        Text(formatDistanceKm(progress.distanceToNextMeters / 1000.0), fontSize = 26.sp, fontWeight = FontWeight.Bold)
                        val step = progress.nextStep
                        Text(
                            stringResource(maneuverTextRes(step), step?.exit ?: 0),
                            fontSize = 14.sp
                        )
                        val street = step?.name?.takeIf { it.isNotBlank() } ?: state.destination?.name.orEmpty()
                        Text(street, fontSize = 13.sp, color = accent, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                    state.routeError -> {
                        Text(stringResource(R.string.navigation_route_error), fontSize = 15.sp)
                        Text(
                            stringResource(R.string.common_retry),
                            color = accent,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.clickable(onClick = onRetry).padding(vertical = 8.dp)
                        )
                    }
                    state.location == null -> Text(stringResource(R.string.tracker_status_searching), fontSize = 15.sp)
                    else -> Text(stringResource(R.string.navigation_loading), fontSize = 15.sp)
                }
                if (progress?.offRoute == true) {
                    Text(stringResource(R.string.livenav_rerouting), fontSize = 12.sp, color = Color(0xFFFFB300))
                }
            }
            IconButton(onClick = onStop) {
                Icon(Icons.Default.Close, contentDescription = stringResource(R.string.livenav_stop))
            }
        }
    }
}

@Composable
internal fun StatusChip(text: String, warning: Boolean = false) {
    Panel {
        Text(
            text,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            color = if (warning) Color(0xFFFFB300) else Color(0xFFF1F4EF),
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
        )
    }
}

@Composable
private fun RoundControl(
    icon: ImageVector,
    description: String,
    onClick: () -> Unit,
    iconModifier: Modifier = Modifier,
    tint: Color = Color(0xFFF1F4EF)
) {
    Surface(shape = CircleShape, color = PanelColor, shadowElevation = 6.dp, border = BorderStroke(1.dp, Color(0x1FFFFFFF))) {
        IconButton(onClick = onClick, modifier = Modifier.size(48.dp)) {
            Icon(icon, contentDescription = description, tint = tint, modifier = iconModifier)
        }
    }
}

@Composable
private fun SpeedTile(speedMps: Float?) {
    val metric = LocalUnitSystem.current == UnitSystem.METRIC
    val value = speedMps?.let { (if (it < 0.5f) 0f else it) * if (metric) 3.6f else 2.23694f }
    Panel {
        Column(Modifier.size(56.dp).padding(4.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
            Text(value?.roundToInt()?.toString() ?: "—", fontSize = 20.sp, fontWeight = FontWeight.Bold, maxLines = 1)
            Text(stringResource(if (metric) R.string.unit_kmh else R.string.unit_mph), fontSize = 10.sp, maxLines = 1)
        }
    }
}

/** Road-sign style. A dash means the map data has no limit here. */
@Composable
private fun SpeedLimitSign(limitKmh: Int?) {
    val metric = LocalUnitSystem.current == UnitSystem.METRIC
    val label = limitKmh?.let { (if (metric) it else (it / 1.609344).roundToInt()).toString() }
    val description = label?.let { "${stringResource(R.string.livenav_speed_limit)}: $it" }
        ?: stringResource(R.string.livenav_speed_limit_unknown)
    Surface(
        shape = CircleShape,
        color = Color.White,
        border = BorderStroke(4.dp, if (label != null) Color(0xFFD32F2F) else Color(0xFF9E9E9E)),
        modifier = Modifier.size(52.dp).semantics { contentDescription = description }
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(label ?: "—", color = Color.Black, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
internal fun SpeedReadout(state: LiveNavState, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        if (state.destination != null && state.travelMode != TravelMode.WALK) SpeedLimitSign(state.speedLimitKmh)
        SpeedTile(state.location?.takeIf { it.hasSpeed() }?.speed)
    }
}

@Composable
internal fun SideControls(
    state: LiveNavState,
    controller: NavMapController,
    following: Boolean,
    onCompass: () -> Unit,
    onTilt: () -> Unit,
    onRecenter: () -> Unit,
    onReport: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.verticalScroll(rememberScrollState()).padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        RoundControl(
            Icons.Default.Navigation,
            stringResource(R.string.livenav_compass),
            onCompass,
            // Read inside graphicsLayer so rotating the map does not recompose.
            iconModifier = Modifier.graphicsLayer { rotationZ = -controller.bearing },
            tint = Color(0xFFFF6B5E)
        )
        Surface(shape = CircleShape, color = PanelColor, shadowElevation = 6.dp, border = BorderStroke(1.dp, Color(0x1FFFFFFF))) {
            val tiltLabel = stringResource(R.string.livenav_tilt)
            IconButton(onClick = onTilt, modifier = Modifier.size(48.dp).semantics { contentDescription = tiltLabel }) {
                Text(if (state.tilted) "2D" else "3D", color = Color(0xFFF1F4EF), fontWeight = FontWeight.Bold)
            }
        }
        RoundControl(Icons.Default.Add, stringResource(R.string.livenav_zoom_in), { controller.zoomBy(1.0) })
        RoundControl(Icons.Default.Remove, stringResource(R.string.livenav_zoom_out), { controller.zoomBy(-1.0) })
        RoundControl(Icons.Default.ReportProblem, stringResource(R.string.tracker_eco_report_btn), onReport, tint = Color(0xFFFFB300))
        if (!following) {
            RoundControl(Icons.Default.MyLocation, stringResource(R.string.livenav_recenter), onRecenter, tint = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
internal fun Stat(label: String, value: String, modifier: Modifier = Modifier) {
    Column(modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, fontSize = 20.sp, fontWeight = FontWeight.Bold, maxLines = 1)
        Text(label, fontSize = 11.sp, color = Color(0xFFA9B3A9), maxLines = 1, overflow = TextOverflow.Ellipsis)
    }
}

@Composable
internal fun NavigationStats(progress: NavProgress) {
    val context = LocalContext.current
    val minutes = (progress.remainingSeconds / 60).roundToInt()
    val left = if (minutes >= 60) {
        "${minutes / 60} ${stringResource(R.string.unit_h)} ${minutes % 60} ${stringResource(R.string.unit_min)}"
    } else {
        "$minutes ${stringResource(R.string.unit_min)}"
    }
    val arrival = DateFormat.getTimeFormat(context)
        .format(Date(System.currentTimeMillis() + (progress.remainingSeconds * 1000).toLong()))
    Row(Modifier.fillMaxWidth()) {
        Stat(stringResource(R.string.livenav_time_left), left, Modifier.weight(1f))
        Stat(stringResource(R.string.livenav_arrival), arrival, Modifier.weight(1f))
        Stat(stringResource(R.string.navigation_remaining), formatDistanceKm(progress.remainingMeters / 1000.0), Modifier.weight(1f))
    }
}

@Composable
private fun travelModeLabel(mode: TravelMode) = stringResource(
    when (mode) {
        TravelMode.WALK -> R.string.livenav_mode_walk
        TravelMode.BIKE -> R.string.livenav_mode_bike
        TravelMode.CAR -> R.string.livenav_mode_car
    }
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun SearchSheet(
    state: LiveNavState,
    onSearch: (String) -> Unit,
    onMode: (TravelMode) -> Unit,
    onPick: (Destination) -> Unit,
    onDismiss: () -> Unit
) {
    var query by rememberSaveable { mutableStateOf("") }
    val focus = LocalFocusManager.current
    val keyboard = LocalSoftwareKeyboardController.current
    // On short screens the keyboard would cover the results.
    val submit = {
        keyboard?.hide()
        focus.clearFocus()
        onSearch(query)
    }
    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            Modifier.fillMaxWidth().navigationBarsPadding().imePadding().padding(horizontal = 20.dp).padding(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                label = { Text(stringResource(R.string.livenav_search_hint)) },
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { submit() }),
                trailingIcon = {
                    IconButton(onClick = { submit() }) {
                        Icon(Icons.Default.Search, contentDescription = stringResource(R.string.livenav_search))
                    }
                }
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TravelMode.entries.forEach { mode ->
                    FilterChip(selected = state.travelMode == mode, onClick = { onMode(mode) }, label = { Text(travelModeLabel(mode)) })
                }
            }
            if (state.isSearching) CircularProgressIndicator(Modifier.align(Alignment.CenterHorizontally))
            if (state.searchFailed) Text(stringResource(R.string.livenav_search_empty))
            Column(Modifier.heightIn(max = 280.dp).verticalScroll(rememberScrollState())) {
                state.searchResults.forEach { place ->
                    Text(
                        place.name,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.fillMaxWidth().clickable { onPick(place) }.padding(vertical = 14.dp)
                    )
                }
            }
            Text(stringResource(R.string.livenav_search_longpress), fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun ToggleRow(label: String, checked: Boolean, onToggle: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().heightIn(min = 48.dp).clickable(onClick = onToggle),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, Modifier.weight(1f))
        Switch(checked = checked, onCheckedChange = { onToggle() })
    }
}

@Composable
private fun DataRow(label: String, value: String) {
    Row(Modifier.fillMaxWidth()) {
        Text(label, Modifier.weight(1f), color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, textAlign = TextAlign.End)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun SettingsSheet(
    state: LiveNavState,
    tracker: TrackerUiState,
    viewModel: LiveNavViewModel,
    onActivityType: (String) -> Unit,
    onDismiss: () -> Unit
) {
    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).navigationBarsPadding()
                .padding(horizontal = 20.dp).padding(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            if (!tracker.isRecording) {
                Text(stringResource(R.string.tracker_select_activity_type), style = MaterialTheme.typography.titleSmall)
                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(
                        "HIKE" to R.string.activity_type_hike,
                        "WALK" to R.string.activity_type_walk,
                        "RUN" to R.string.activity_type_run,
                        "BIKE" to R.string.activity_type_bike
                    ).forEach { (key, labelRes) ->
                        FilterChip(selected = tracker.activityType == key, onClick = { onActivityType(key) }, label = { Text(stringResource(labelRes)) })
                    }
                }
            }
            ToggleRow(stringResource(R.string.livenav_buildings), state.buildings3d, viewModel::toggleBuildings)
            ToggleRow(stringResource(R.string.livenav_terrain), state.terrain, viewModel::toggleTerrain)
            ToggleRow(stringResource(R.string.livenav_north_up), state.northUp, viewModel::toggleNorthUp)
            ToggleRow(stringResource(R.string.livenav_voice), state.voice, viewModel::toggleVoice)

            val fix = state.location ?: return@Column
            Spacer(Modifier.size(8.dp))
            Text(stringResource(R.string.livenav_stats), style = MaterialTheme.typography.titleSmall)
            DataRow(stringResource(R.string.livenav_coordinates), String.format(Locale.US, "%.5f, %.5f", fix.latitude, fix.longitude))
            DataRow(stringResource(R.string.livenav_accuracy), "±" + formatElevationMeters(fix.accuracy.toDouble()))
            DataRow(stringResource(R.string.livenav_altitude), if (fix.hasAltitude()) formatElevationMeters(fix.altitude) else "—")
            DataRow(stringResource(R.string.livenav_heading), if (fix.hasBearing()) "${fix.bearing.roundToInt()}°" else "—")
        }
    }
}
