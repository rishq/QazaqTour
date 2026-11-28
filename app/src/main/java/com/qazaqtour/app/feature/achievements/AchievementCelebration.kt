package com.qazaqtour.app.feature.achievements

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import com.qazaqtour.app.R
import com.qazaqtour.app.core.domain.util.AchievementEngine
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private const val CHANNEL_ID = "achievements"
private const val AUTO_DISMISS_MS = 5000L

/** Posts the system notification. Does nothing without the notification permission. */
fun notifyAchievement(context: Context, achievementId: String) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
        ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
    ) return

    context.getSystemService(NotificationManager::class.java).createNotificationChannel(
        NotificationChannel(CHANNEL_ID, context.getString(R.string.achievements_title), NotificationManager.IMPORTANCE_DEFAULT)
    )
    val open = context.packageManager.getLaunchIntentForPackage(context.packageName)?.let {
        PendingIntent.getActivity(context, 0, it, PendingIntent.FLAG_IMMUTABLE)
    }
    val notification = NotificationCompat.Builder(context, CHANNEL_ID)
        .setSmallIcon(R.drawable.ic_achievement)
        .setContentTitle(context.getString(R.string.achievements_new_title))
        .setContentText(context.getString(AchievementEngine.titleResFor(achievementId)))
        .setContentIntent(open)
        .setAutoCancel(true)
        .build()
    NotificationManagerCompat.from(context).notify(achievementId.hashCode(), notification)
}

private class Confetto(val angle: Float, val speed: Float, val color: Color, val size: Float, val spin: Float)

private val ConfettiColors = listOf(
    Color(0xFFFFC53D), Color(0xFF93D4AE), Color(0xFFFF6B5E), Color(0xFF5AA9FF), Color(0xFFFFFFFF)
)

/** Trophy card with a confetti burst. Tap anywhere, press back, or wait to close it. */
@Composable
fun AchievementCelebration(achievementId: String, onView: () -> Unit, onDismiss: () -> Unit) {
    val appear = remember(achievementId) { Animatable(0f) }
    val trophy = remember(achievementId) { Animatable(0f) }
    val burst = remember(achievementId) { Animatable(0f) }
    val confetti = remember(achievementId) {
        List(90) {
            Confetto(
                angle = Random.nextFloat() * 6.2832f,
                speed = 0.25f + Random.nextFloat() * 0.75f,
                color = ConfettiColors[it % ConfettiColors.size],
                size = 5f + Random.nextFloat() * 6f,
                spin = Random.nextFloat() * 720f - 360f
            )
        }
    }
    val haptics = LocalHapticFeedback.current
    val currentOnDismiss by rememberUpdatedState(onDismiss)
    val lifecycleOwner = LocalLifecycleOwner.current

    LaunchedEffect(achievementId) {
        haptics.performHapticFeedback(HapticFeedbackType.LongPress)
        launch { appear.animateTo(1f, spring(stiffness = Spring.StiffnessMediumLow)) }
        launch { trophy.animateTo(1f, spring(dampingRatio = 0.35f, stiffness = Spring.StiffnessLow)) }
        launch { burst.animateTo(1f, tween(1800, easing = LinearEasing)) }
    }
    // The timer restarts if a system dialog covered the card.
    LaunchedEffect(achievementId, lifecycleOwner) {
        lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED) {
            delay(AUTO_DISMISS_MS)
            currentOnDismiss()
        }
    }
    BackHandler(onBack = onDismiss)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .drawBehind { drawRect(Color.Black, alpha = 0.6f * appear.value.coerceIn(0f, 1f)) }
            .clickable(interactionSource = null, indication = null, onClick = onDismiss)
            .safeDrawingPadding()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            shape = RoundedCornerShape(28.dp),
            color = MaterialTheme.colorScheme.surface,
            shadowElevation = 12.dp,
            modifier = Modifier
                .widthIn(max = 360.dp)
                .fillMaxWidth()
                .graphicsLayer {
                    val scale = 0.85f + 0.15f * appear.value
                    scaleX = scale
                    scaleY = scale
                    alpha = appear.value.coerceIn(0f, 1f)
                }
                .semantics { liveRegion = LiveRegionMode.Polite }
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(96.dp)
                        .graphicsLayer {
                            scaleX = trophy.value
                            scaleY = trophy.value
                            rotationZ = (1f - trophy.value) * -40f
                        }
                        .background(MaterialTheme.colorScheme.primaryContainer, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.EmojiEvents,
                        contentDescription = null,
                        tint = Color(0xFFFFC53D),
                        modifier = Modifier.size(60.dp)
                    )
                }
                Text(
                    stringResource(R.string.achievements_new_title),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    stringResource(AchievementEngine.titleResFor(achievementId)),
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center
                )
                Text(
                    stringResource(AchievementEngine.descResFor(achievementId)),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
                Button(onClick = onView, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) {
                    Text(stringResource(R.string.achievements_view_btn))
                }
                TextButton(onClick = onDismiss, modifier = Modifier.heightIn(min = 48.dp)) {
                    Text(stringResource(R.string.common_close))
                }
            }
        }

        // Drawn above the card; a Canvas takes no touches.
        Canvas(Modifier.fillMaxSize()) {
            val t = burst.value
            if (t >= 1f) return@Canvas
            val origin = Offset(size.width / 2f, size.height * 0.34f)
            val reach = size.width * 0.75f
            confetti.forEach { piece ->
                val out = 1f - (1f - t) * (1f - t) // fast start, slow finish
                val position = origin + Offset(
                    cos(piece.angle) * piece.speed * reach * out,
                    sin(piece.angle) * piece.speed * reach * out + size.height * 0.35f * t * t
                )
                val side = piece.size.dp.toPx()
                rotate(piece.spin * t, position) {
                    drawRect(piece.color, position, Size(side, side * 0.55f), alpha = 1f - t * t)
                }
            }
        }
    }
}
