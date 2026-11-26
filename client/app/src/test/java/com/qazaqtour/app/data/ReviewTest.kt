package com.qazaqtour.app.data

import org.junit.Assert.assertEquals
import org.junit.Test

class ReviewTest {
    private fun review(rating: Int) = Review("kolsai", "Гость", "сегодня", rating, "Текст")

    @Test
    fun emptyReviewsAverageToZero() {
        assertEquals(0.0, averageRating(emptyList()), 0.001)
    }

    @Test
    fun averageRatingSumsAllReviews() {
        assertEquals(4.5, averageRating(listOf(review(5), review(4))), 0.001)
    }

    @Test
    fun reviewWordUsesRussianPlural() {
        assertEquals("отзыв", reviewWord(1))
        assertEquals("отзыва", reviewWord(2))
        assertEquals("отзывов", reviewWord(5))
        assertEquals("отзывов", reviewWord(11))
        assertEquals("отзыв", reviewWord(21))
        assertEquals("отзыва", reviewWord(24))
        assertEquals("отзывов", reviewWord(111))
    }
}
