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
    val reviews = mutableStateListOf<TrailReview>().apply {
        addAll(ReviewSeed.SEED_REVIEWS.map {
            TrailReview(it.trailId, it.authorName, it.visitedMonthRu, it.rating, it.text)
        })
    }

    val activity = mutableStateListOf<ActivityLogItem>()

    fun reviewsFor(trailId: String): List<TrailReview> = reviews.filter { it.trailId == trailId }

    fun addReview(trailId: String, trailName: String, author: String, rating: Int, text: String) {
        reviews.add(0, TrailReview(trailId, author, "now", rating, text))
        log("⭐", "Review: $trailName ($rating/5)")
    }

    fun logView(trailName: String) {
        val msg = "View: $trailName"
        if (activity.none { it.text == msg }) {
            log("👀", msg)
        }
    }

    fun logSave(trailName: String, saved: Boolean) {
        log(if (saved) "🔖" else "🗑️", if (saved) "Saved: $trailName" else "Removed: $trailName")
    }

    fun logEcoReport() {
        log("⚠️", "Eco-report submitted")
    }

    private fun log(emoji: String, text: String) {
        activity.add(0, ActivityLogItem(emoji, text))
        if (activity.size > 30) activity.removeAt(activity.lastIndex)
    }
}
