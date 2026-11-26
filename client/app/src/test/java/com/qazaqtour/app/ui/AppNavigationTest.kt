package com.qazaqtour.app.ui

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AppNavigationTest {
    @Test
    fun destinationsIncludeCardWithIdArgument() {
        assertEquals(
            listOf(
                "map", "list", "navigation", "profile",
                "card/{placeId}", "route/{routeId}", "help",
            ),
            AppDestination.entries.map { it.route },
        )
        assertTrue(AppDestination.CARD.route.contains("{placeId}"))
        assertTrue(AppDestination.ROUTE.route.contains("{routeId}"))
    }
}
