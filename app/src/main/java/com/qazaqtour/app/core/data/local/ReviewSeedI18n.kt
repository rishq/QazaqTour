package com.qazaqtour.app.core.data.local

/**
 * Localized wording for the seeded (demo) reviews.
 *
 * The seed rows are written into Room once, in the Russian baseline, because the review
 * table has no per-language columns. This table holds the Kazakh and English variants keyed
 * by seed id, so the wording can follow the app language at read time without a schema
 * migration. Reviews written by the user are never touched here.
 */
object ReviewSeedI18n {

    data class Text(val authorName: String, val text: String)

    private val BY_LANGUAGE: Map<String, Map<String, Text>> = mapOf(
        "ru" to mapOf(
            "seed-1" to Text(
                authorName = "Айгерим",
                text = "Верхнее озеро действительно бирюзовое. Тропа вдоль воды несложная, но лучше в трекинговых ботинках."
            ),
            "seed-2" to Text(
                authorName = "Дмитрий",
                text = "Красиво, но в выходные много машин. Приехали к 8 утра — парковка ещё была."
            ),
            "seed-3" to Text(
                authorName = "Марина",
                text = "Отличное место с детьми: сосны, чистый воздух и красивые виды на скалу Жумбактас."
            ),
            "seed-4" to Text(
                authorName = "Ольга",
                text = "Долина замков на закате — лучшее, что мы видели. Вниз и обратно около 2 часов."
            ),
            "seed-5" to Text(
                authorName = "Тимур",
                text = "Бархан огромный, песок действительно поёт под ногами. Берите воду и головной убор."
            ),
            "seed-6" to Text(
                authorName = "Асель",
                text = "Невероятный бирюзовый цвет воды. Обязательно берите тёплую кофту даже летом."
            )
        ),
        "kk" to mapOf(
            "seed-1" to Text(
                authorName = "Айгерім",
                text = "Жоғарғы көл шынымен көгілдір. Су жағасындағы соқпақ қиын емес, бірақ трекинг аяқ киімі дұрыс."
            ),
            "seed-2" to Text(
                authorName = "Дмитрий",
                text = "Әдемі, бірақ демалыс күндері көлік көп. Таңғы 8-де келдік — тұрақ әлі бос еді."
            ),
            "seed-3" to Text(
                authorName = "Марина",
                text = "Балалармен баруға тамаша жер: қарағайлар, таза ауа және Жұмбақтас жартасына әдемі көрініс."
            ),
            "seed-4" to Text(
                authorName = "Ольга",
                text = "Күн батқандағы Қамалдар алқабы — біз көрген ең әдемі жер. Төмен және кері шамамен 2 сағат."
            ),
            "seed-5" to Text(
                authorName = "Тимур",
                text = "Барқан алып, құм аяқ астында шынымен ән салады. Су мен бас киім алыңыз."
            ),
            "seed-6" to Text(
                authorName = "Әсел",
                text = "Судың керемет көгілдір түсі. Жазда да жылы киім алыңыз."
            )
        ),
        "en" to mapOf(
            "seed-1" to Text(
                authorName = "Aigerim",
                text = "The upper lake really is turquoise. The trail along the water is easy, but proper hiking boots help."
            ),
            "seed-2" to Text(
                authorName = "Dmitry",
                text = "Beautiful, but crowded with cars on weekends. We arrived at 8 a.m. and still found parking."
            ),
            "seed-3" to Text(
                authorName = "Marina",
                text = "Great place with kids: pine forest, fresh air and a beautiful view of the Zhumbaktas rock."
            ),
            "seed-4" to Text(
                authorName = "Olga",
                text = "The Valley of Castles at sunset is the best thing we saw. Down and back takes about 2 hours."
            ),
            "seed-5" to Text(
                authorName = "Timur",
                text = "The dune is huge and the sand really does sing underfoot. Bring water and a hat."
            ),
            "seed-6" to Text(
                authorName = "Assel",
                text = "Unbelievably turquoise water. Bring a warm layer even in summer."
            )
        )
    )

    /** Wording for [id] in [languageCode], falling back to the Russian baseline. */
    fun forSeed(id: String, languageCode: String): Text? {
        val language = when (languageCode.lowercase()) {
            "kk" -> "kk"
            "en" -> "en"
            else -> "ru"
        }
        return BY_LANGUAGE[language]?.get(id) ?: BY_LANGUAGE["ru"]?.get(id)
    }
}
