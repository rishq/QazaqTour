package com.qazaqtour.app.core.domain.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ValidatorsTest {

    @Test
    fun `ProfileValidator validates length and control characters`() {
        assertEquals(ProfileValidationResult.NameTooShort, ProfileValidator.validate("a"))
        assertEquals(ProfileValidationResult.Valid, ProfileValidator.validate("Alikhan"))
        assertEquals(ProfileValidationResult.NameTooLong, ProfileValidator.validate("A".repeat(41)))
        assertEquals(ProfileValidationResult.NameHasControlChars, ProfileValidator.validate("Test\u0007Name"))

        assertEquals(ProfileValidationResult.BioTooLong, ProfileValidator.validate("Valid Name", bio = "B".repeat(201)))
        assertEquals(ProfileValidationResult.CityTooLong, ProfileValidator.validate("Valid Name", city = "C".repeat(61)))
        assertEquals(ProfileValidationResult.Valid, ProfileValidator.validate("Valid Name", bio = "B".repeat(200), city = "C".repeat(60)))
    }

    @Test
    fun `ListNameValidator checks empty whitespace length and case-insensitive duplicates`() {
        val existing = listOf("Favorites", "Weekend Hikes")

        assertEquals(ListNameValidationResult.Empty, ListNameValidator.validate("", existing))
        assertEquals(ListNameValidationResult.Empty, ListNameValidator.validate("   ", existing))
        assertEquals(ListNameValidationResult.TooLong, ListNameValidator.validate("L".repeat(41), existing))

        assertEquals(ListNameValidationResult.Duplicate, ListNameValidator.validate("favorites", existing))
        assertEquals(ListNameValidationResult.Duplicate, ListNameValidator.validate("  WEEKEND HIKES  ", existing))

        assertEquals(ListNameValidationResult.Valid, ListNameValidator.validate("New Custom List", existing))
    }

    @Test
    fun `ReviewValidator checks rating range and text length`() {
        assertEquals(ReviewValidationResult.InvalidRating, ReviewValidator.validate(0))
        assertEquals(ReviewValidationResult.InvalidRating, ReviewValidator.validate(6))
        assertEquals(ReviewValidationResult.Valid, ReviewValidator.validate(1))
        assertEquals(ReviewValidationResult.Valid, ReviewValidator.validate(5))

        assertEquals(ReviewValidationResult.TextTooLong, ReviewValidator.validate(5, text = "T".repeat(1001)))
        assertEquals(ReviewValidationResult.Valid, ReviewValidator.validate(5, text = "T".repeat(1000)))
    }
}
