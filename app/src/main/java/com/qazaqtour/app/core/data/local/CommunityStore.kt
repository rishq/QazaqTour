package com.qazaqtour.app.core.data.local

import androidx.compose.runtime.mutableStateListOf

data class TrailReview(
    val trailId: String,
    val author: String,
    val date: String,
    val rating: Int,
    val text: String
)

data class ActivityLogItem(
    val emoji: String,
    val text: String
)

/**
 * In-memory reactive store for trail reviews and user activity feed.
 */
object CommunityStore {
    val reviews = mutableStateListOf(
        TrailReview("kolsay-lake-1-to-2", "Айгерим", "август 2026", 5, "Верхнее озеро действительно бирюзовое. Тропа вдоль воды несложная, но лучше в трекинговых ботинках."),
        TrailReview("kolsay-lake-1-to-2", "Дмитрий", "июль 2026", 4, "Красиво, но в выходные много машин. Приехали к 8 утра — парковка ещё была."),
        TrailReview("burabay-okzhetpes", "Марина", "июль 2026", 5, "Отличное место с детьми: сосны, чистый воздух и красивые виды на скалу Жумбактас."),
        TrailReview("charyn-valley-of-castles", "Ольга", "сентябрь 2026", 5, "Долина замков на закате — лучшее, что мы видели. Вниз и обратно около 2 часов."),
        TrailReview("trail_altyn_emel", "Тимур", "май 2026", 5, "Бархан огромный, песок действительно поёт под ногами. Берите воду и головной убор."),
        TrailReview("bao-lake-trail", "Асель", "июнь 2026", 5, "Невероятный бирюзовый цвет воды. Обязательно берите теплую кофту даже летом.")
    )

    val activity = mutableStateListOf<ActivityLogItem>()

    fun reviewsFor(trailId: String): List<TrailReview> = reviews.filter { it.trailId == trailId }

    fun addReview(trailId: String, trailName: String, author: String, rating: Int, text: String) {
        reviews.add(0, TrailReview(trailId, author.ifBlank { "Турист" }, "сейчас", rating, text))
        log("⭐", "Ваш отзыв о «$trailName» ($rating/5)")
    }

    fun logView(trailName: String) {
        val msg = "Вы посмотрели «$trailName»"
        if (activity.none { it.text == msg }) {
            log("👀", msg)
        }
    }

    fun logSave(trailName: String, saved: Boolean) {
        log(if (saved) "🔖" else "🗑️", if (saved) "Сохранено оффлайн: «$trailName»" else "Удалено из оффлайн: «$trailName»")
    }

    fun logEcoReport() {
        log("⚠️", "Отправлен эко-сигнал с маршрута")
    }

    private fun log(emoji: String, text: String) {
        activity.add(0, ActivityLogItem(emoji, text))
        if (activity.size > 30) activity.removeAt(activity.lastIndex)
    }
}
