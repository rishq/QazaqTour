package com.qazaqtour.app.core.domain.util

sealed interface ProfileValidationResult {
    data object Valid : ProfileValidationResult
    data object NameTooShort : ProfileValidationResult
    data object NameTooLong : ProfileValidationResult
    data object NameHasControlChars : ProfileValidationResult
    data object BioTooLong : ProfileValidationResult
    data object CityTooLong : ProfileValidationResult
}

object ProfileValidator {
    fun validate(name: String, bio: String = "", city: String = ""): ProfileValidationResult {
        val trimmedName = name.trim()
        if (trimmedName.length < 2) return ProfileValidationResult.NameTooShort
        if (trimmedName.length > 40) return ProfileValidationResult.NameTooLong
        if (trimmedName.any { it.isISOControl() }) return ProfileValidationResult.NameHasControlChars

        if (bio.length > 200) return ProfileValidationResult.BioTooLong
        if (city.length > 60) return ProfileValidationResult.CityTooLong

        return ProfileValidationResult.Valid
    }
}

sealed interface ListNameValidationResult {
    data object Valid : ListNameValidationResult
    data object Empty : ListNameValidationResult
    data object TooLong : ListNameValidationResult
    data object Duplicate : ListNameValidationResult
}

object ListNameValidator {
    fun validate(name: String, existingNames: Collection<String>): ListNameValidationResult {
        val trimmed = name.trim()
        if (trimmed.isEmpty()) return ListNameValidationResult.Empty
        if (trimmed.length > 40) return ListNameValidationResult.TooLong

        val isDuplicate = existingNames.any { it.trim().equals(trimmed, ignoreCase = true) }
        if (isDuplicate) return ListNameValidationResult.Duplicate

        return ListNameValidationResult.Valid
    }
}

sealed interface ReviewValidationResult {
    data object Valid : ReviewValidationResult
    data object InvalidRating : ReviewValidationResult
    data object TextTooLong : ReviewValidationResult
}

object ReviewValidator {
    fun validate(rating: Int, text: String = ""): ReviewValidationResult {
        if (rating !in 1..5) return ReviewValidationResult.InvalidRating
        if (text.length > 1000) return ReviewValidationResult.TextTooLong
        return ReviewValidationResult.Valid
    }
}
