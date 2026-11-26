package com.qazaqtour.app.data

import androidx.compose.runtime.mutableStateListOf

data class ActivityItem(val emoji: String, val text: String)

object SessionStore {
    val viewedIds = mutableStateListOf<String>()
    val activity = mutableStateListOf<ActivityItem>()

    fun view(place: Place) {
        val firstView = place.id !in viewedIds
        viewedIds.remove(place.id)
        viewedIds.add(0, place.id)
        if (firstView) log("👀", "Вы посмотрели «${place.name}»")
    }

    fun save(place: Place, saved: Boolean) {
        log(
            if (saved) "🔖" else "🗑️",
            if (saved) "В избранном: «${place.name}»" else "Убрали из избранного: «${place.name}»",
        )
    }

    fun review(place: Place) = log("⭐", "Ваш отзыв о «${place.name}»")

    fun report(place: Place, type: String) = log("⚠️", "Проблема: «${place.name}» — $type")

    private fun log(emoji: String, text: String) {
        activity.add(0, ActivityItem(emoji, text))
        if (activity.size > 20) activity.removeAt(activity.lastIndex)
    }
}
