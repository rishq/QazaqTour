package com.qazaqtour.app

import com.qazaqtour.app.core.data.local.ReviewSeed
import com.qazaqtour.app.core.data.local.ReviewSeedI18n
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Guards the demo reviews against the regression where the UI switched language but the review
 * text stayed Russian: every seeded review needs wording in all three app languages.
 */
class ReviewSeedI18nTest {

    private val languages = listOf("ru", "kk", "en")

    @Test
    fun `every seed review has non blank wording in all app languages`() {
        for (seed in ReviewSeed.SEED_REVIEWS) {
            for (language in languages) {
                val text = ReviewSeedI18n.forSeed(seed.id, language)
                assertNotNull("Missing $language wording for ${seed.id}", text)
                assertTrue("Blank author for ${seed.id} ($language)", text!!.authorName.isNotBlank())
                assertTrue("Blank text for ${seed.id} ($language)", text.text.isNotBlank())
            }
        }
    }

    @Test
    fun `kazakh and english wording differ from the russian baseline`() {
        for (seed in ReviewSeed.SEED_REVIEWS) {
            val ru = ReviewSeedI18n.forSeed(seed.id, "ru")!!
            val kk = ReviewSeedI18n.forSeed(seed.id, "kk")!!
            val en = ReviewSeedI18n.forSeed(seed.id, "en")!!
            assertNotEquals("kk text should be translated for ${seed.id}", ru.text, kk.text)
            assertNotEquals("en text should be translated for ${seed.id}", ru.text, en.text)
        }
    }

    @Test
    fun `russian baseline matches the rows written into the database`() {
        for (seed in ReviewSeed.SEED_REVIEWS) {
            val ru = ReviewSeedI18n.forSeed(seed.id, "ru")!!
            assertEquals("Author drifted for ${seed.id}", seed.authorName, ru.authorName)
            assertEquals("Text drifted for ${seed.id}", seed.text, ru.text)
        }
    }

    @Test
    fun `unsupported language falls back to the russian baseline`() {
        val seed = ReviewSeed.SEED_REVIEWS.first()
        assertEquals(
            ReviewSeedI18n.forSeed(seed.id, "ru"),
            ReviewSeedI18n.forSeed(seed.id, "fr")
        )
    }
}
