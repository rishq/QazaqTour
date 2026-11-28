package com.qazaqtour.app.core.data.local

/**
 * Baseline (Russian) content for the demo reviews inserted on first launch.
 * Per-language wording lives in [ReviewSeedI18n] and is substituted at read time.
 */
data class SeedReview(
    val id: String,
    val trailId: String,
    val authorName: String,
    val rating: Int,
    val text: String,
    val createdAtMillis: Long
)

object ReviewSeed {
    val SEED_REVIEWS = listOf(
        SeedReview(
            id = "seed-1",
            trailId = "kolsay-lake-1-to-2",
            authorName = "Айгерим",
            rating = 5,
            text = "Верхнее озеро действительно бирюзовое. Тропа вдоль воды несложная, но лучше в трекинговых ботинках.",
            createdAtMillis = 1785628800000L
        ),
        SeedReview(
            id = "seed-2",
            trailId = "kolsay-lake-1-to-2",
            authorName = "Дмитрий",
            rating = 4,
            text = "Красиво, но в выходные много машин. Приехали к 8 утра — парковка ещё была.",
            createdAtMillis = 1782950400000L
        ),
        SeedReview(
            id = "seed-3",
            trailId = "burabay-okzhetpes",
            authorName = "Марина",
            rating = 5,
            text = "Отличное место с детьми: сосны, чистый воздух и красивые виды на скалу Жумбактас.",
            createdAtMillis = 1782950400000L
        ),
        SeedReview(
            id = "seed-4",
            trailId = "charyn-valley-of-castles",
            authorName = "Ольга",
            rating = 5,
            text = "Долина замков на закате — лучшее, что мы видели. Вниз и обратно около 2 часов.",
            createdAtMillis = 1788307200000L
        ),
        SeedReview(
            id = "seed-5",
            trailId = "trail_altyn_emel",
            authorName = "Тимур",
            rating = 5,
            text = "Бархан огромный, песок действительно поёт под ногами. Берите воду и головной убор.",
            createdAtMillis = 1777593600000L
        ),
        SeedReview(
            id = "seed-6",
            trailId = "bao-lake-trail",
            authorName = "Асель",
            rating = 5,
            text = "Невероятный бирюзовый цвет воды. Обязательно берите тёплую кофту даже летом.",
            createdAtMillis = 1780272000000L
        )
    )
}
