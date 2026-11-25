package com.qazaqtour.app.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qazaqtour.app.core.ui.theme.TextMuted

/**
 * Horizontal scrollable gallery showing preview cards for a trail.
 */
@Composable
fun TrailPhotoGallery(
    trailName: String,
    photoCount: Int = 4,
    modifier: Modifier = Modifier
) {
    val photoItems = listOf(
        "🏔️" to "Вид на маршрут",
        "🌲" to "Лесная тропа",
        "💧" to "Горный ручей",
        "🌅" to "Смотровая точка",
        "⛺" to "Место привала",
        "🦅" to "Дикая природа"
    )

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Фотогалерея",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "$photoCount фото",
                    fontSize = 12.sp,
                    color = TextMuted
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                for (i in 0 until photoCount.coerceAtMost(photoItems.size)) {
                    val (emoji, label) = photoItems[i]
                    Box(
                        modifier = Modifier
                            .width(140.dp)
                            .height(100.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(
                                when (i % 4) {
                                    0 -> Color(0xFFE8F5E9)
                                    1 -> Color(0xFFE3F2FD)
                                    2 -> Color(0xFFFFF3E0)
                                    else -> Color(0xFFF3E5F5)
                                }
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(8.dp)
                        ) {
                            Text(text = emoji, fontSize = 24.sp)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = label, fontSize = 10.sp, color = TextMuted)
                        }
                    }
                }
            }
        }
    }
}
