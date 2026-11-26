package com.qazaqtour.app.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.qazaqtour.app.R
import com.qazaqtour.app.data.PlaceRepository
import com.qazaqtour.app.ui.map.MapScreen
import com.qazaqtour.app.ui.place.PlaceCardScreen
import com.qazaqtour.app.ui.places.PlacesListScreen
import com.qazaqtour.app.ui.profile.ProfileScreen

enum class AppDestination(val route: String, val label: String) {
    MAP("map", "Карта"),
    LIST("list", "Места"),
    PROFILE("profile", "Профиль"),
    CARD("card/{placeId}", "Место"),
}

@Composable
fun AppNavigation() {
    val navController: NavHostController = rememberNavController()
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route
    val savedIds = remember { mutableStateListOf<String>() }
    val savedPlaces = PlaceRepository().all().filter { it.id in savedIds }

    Scaffold(
        bottomBar = {
            NavigationBar {
                listOf(AppDestination.MAP, AppDestination.LIST, AppDestination.PROFILE).forEach { destination ->
                    NavigationBarItem(
                        selected = currentRoute == destination.route,
                        onClick = {
                            navController.navigate(destination.route) {
                                popUpTo(AppDestination.MAP.route) { inclusive = false }
                                launchSingleTop = true
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = ImageVector.vectorResource(R.drawable.ic_place),
                                contentDescription = null,
                            )
                        },
                        label = { Text(destination.label) },
                    )
                }
            }
        },
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = AppDestination.MAP.route,
            modifier = Modifier.padding(padding),
        ) {
            composable(AppDestination.MAP.route) {
                MapScreen(onPlaceClick = { id ->
                    navController.navigate("card/$id")
                })
            }
            composable(AppDestination.LIST.route) {
                PlacesListScreen(onPlaceClick = { id ->
                    navController.navigate("card/$id")
                })
            }
            composable(AppDestination.PROFILE.route) {
                ProfileScreen(
                    savedPlaces = savedPlaces,
                    onPlaceClick = { id -> navController.navigate("card/$id") },
                )
            }
            composable(AppDestination.CARD.route) { entry ->
                val placeId = entry.arguments?.getString("placeId").orEmpty()
                PlaceCardScreen(
                    placeId = placeId,
                    onBack = { navController.popBackStack() },
                    onSavedChange = { saved ->
                        if (saved) {
                            if (placeId !in savedIds) savedIds.add(placeId)
                        } else {
                            savedIds.remove(placeId)
                        }
                    },
                )
            }
        }
    }
}
