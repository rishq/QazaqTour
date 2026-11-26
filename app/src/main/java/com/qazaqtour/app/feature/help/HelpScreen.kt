package com.qazaqtour.app.feature.help

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qazaqtour.app.core.ui.theme.MountainGreenPrimary
import com.qazaqtour.app.core.ui.theme.TextMuted

private data class EmergencyContact(val emoji: String, val title: String, val number: String)

private val EMERGENCY_CONTACTS = listOf(
    EmergencyContact("🚨", "Единый номер спасения", "112"),
    EmergencyContact("⛰️", "РОСО МЧС (горноспасатели Алматы)", "+7 727 372-15-60"),
    EmergencyContact("🚑", "Скорая медицинская помощь", "103"),
    EmergencyContact("🚓", "Полиция", "102"),
    EmergencyContact("🌲", "Лесная охрана (Иле-Алатау)", "+7 727 297-07-72")
)

private val VISIT_RULES = listOf(
    "Сообщите близким точный маршрут и время возвращения до выхода в горы.",
    "Скачайте GPX и карту маршрута заранее — в ущельях связь пропадает.",
    "Берите минимум 1.5–2 литра воды на человека, теплую куртку и пауэрбанк.",
    "Не сходите с маркированной тропы в сумерках и при ухудшении погоды.",
    "Уносите весь мусор с собой — берегите нацпарки Казахстана."
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HelpScreen(onBackClick: () -> Unit) {
    val context = LocalContext.current
    val call: (String) -> Unit = { number ->
        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$number"))
        runCatching { context.startActivity(intent) }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Помощь и SOS", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFB3402F))
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            "Если нужна экстренная помощь",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            "Единый номер спасения — 112. Работает без баланса и SIM-карты, звонок бесплатный.",
                            fontSize = 13.sp,
                            color = Color.White.copy(alpha = 0.92f)
                        )
                        Spacer(Modifier.height(6.dp))
                        Button(
                            onClick = { call("112") },
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.White,
                                contentColor = Color(0xFF8C2B1E)
                            )
                        ) {
                            Text("Позвонить 112", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            item {
                Text("Экстренные службы РК", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }

            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                        EMERGENCY_CONTACTS.forEachIndexed { idx, contact ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { call(contact.number) }
                                    .padding(vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(contact.emoji, fontSize = 20.sp)
                                Spacer(Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(contact.title, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                                    Text(contact.number, fontSize = 12.sp, color = TextMuted)
                                }
                                Text("Позвонить", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = MountainGreenPrimary)
                            }
                            if (idx < EMERGENCY_CONTACTS.lastIndex) {
                                HorizontalDivider(color = Color.Black.copy(alpha = 0.06f))
                            }
                        }
                    }
                }
            }

            item {
                Text("Правила безопасности в горах", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }

            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        VISIT_RULES.forEach { rule ->
                            Text("• $rule", fontSize = 13.sp, color = TextMuted, lineHeight = 19.sp)
                        }
                    }
                }
            }
        }
    }
}
