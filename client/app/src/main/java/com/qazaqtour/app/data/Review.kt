package com.qazaqtour.app.data

import androidx.compose.runtime.mutableStateListOf

data class Review(
    val placeId: String,
    val author: String,
    val date: String,
    val rating: Int,
    val text: String,
)

fun averageRating(reviews: List<Review>): Double =
    if (reviews.isEmpty()) 0.0 else reviews.sumOf { it.rating }.toDouble() / reviews.size

fun reviewWord(count: Int): String = when {
    count % 100 in 11..14 -> "отзывов"
    count % 10 == 1 -> "отзыв"
    count % 10 in 2..4 -> "отзыва"
    else -> "отзывов"
}

object ReviewStore {
    val reviews = mutableStateListOf<Review>().apply { addAll(DemoReviews.reviews) }

    fun forPlace(placeId: String): List<Review> = reviews.filter { it.placeId == placeId }

    fun add(review: Review) {
        reviews.add(0, review)
    }
}

object DemoReviews {
    val reviews = listOf(
        Review(
            "kolsai", "Айгерим", "август 2026", 5,
            "Верхнее озеро действительно бирюзовое. Тропа вдоль воды несложная, но лучше в трекинговых ботинках.",
        ),
        Review(
            "kolsai", "Дмитрий", "июль 2026", 4,
            "Красиво, но в выходные много машин. Приехали к 8 утра — парковка ещё была.",
        ),
        Review(
            "borovoe", "Марина", "июль 2026", 5,
            "Отличное место с детьми: пляж, сосны, катамараны. Вода прогрелась к обеду.",
        ),
        Review(
            "tamgaly", "Ерлан", "май 2026", 5,
            "Петроглифы впечатляют. Берите гида — без него половину рисунков не найти.",
        ),
        Review(
            "charyn", "Ольга", "сентябрь 2026", 5,
            "Долина замков на закате — лучшее, что мы видели в поездке. Вниз и обратно около 3 часов.",
        ),
        Review(
            "issyk", "Асель", "июнь 2026", 4,
            "Близко к городу, удобно на полдня. У озера прохладно даже в жару.",
        ),
        Review(
            "dune", "Тимур", "май 2026", 5,
            "Бархан огромный, песок действительно «поёт» под ногами. Ветер и солнце — берите воду и панамку.",
        ),
    )
}
