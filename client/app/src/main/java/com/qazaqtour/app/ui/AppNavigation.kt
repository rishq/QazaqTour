package com.qazaqtour.app.ui

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.qazaqtour.app.data.PlaceRepository
import com.qazaqtour.app.data.ReviewStore
import com.qazaqtour.app.data.SessionStore
import com.qazaqtour.app.ui.help.HelpScreen
import com.qazaqtour.app.ui.map.MapScreen
import com.qazaqtour.app.ui.navigation.NavigationScreen
import com.qazaqtour.app.ui.navigation.RouteDetailScreen
import com.qazaqtour.app.ui.place.PlaceCardScreen
import com.qazaqtour.app.ui.places.PlacesListScreen
import com.qazaqtour.app.ui.profile.ProfileScreen
import com.qazaqtour.app.ui.theme.Forest
import com.qazaqtour.app.ui.theme.ForestLight
import com.qazaqtour.app.ui.theme.TextSecondary

enum class AppDestination(
    val route: String,
    val label: String,
    val icon: ImageVector,
) {
    MAP("map", "Карта", Icons.Default.Place),
    LIST("list", "Места", Icons.Default.List),
    NAVIGATION("navigation", "Маршруты", Icons.Default.Send),
    PROFILE("profile", "Профиль", Icons.Default.Person),
    CARD("card/{placeId}", "Место", Icons.Default.Place),
    ROUTE("route/{routeId}", "Маршрут", Icons.Default.Send),
    HELP("help", "Помощь", Icons.Default.Info),
}

@Composable
fun AppNavigation() {
    val navController: NavHostController = rememberNavController()
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route
    val repository = remember { PlaceRepository() }
    var savedIds by rememberSaveable { mutableStateOf(emptyList<String>()) }
    val savedPlaces = remember(savedIds) {
        repository.all().filter { it.id in savedIds }
    }
    val viewedPlaces = SessionStore.viewedIds.mapNotNull { repository.byId(it) }
    val myReviewCount = ReviewStore.reviews.count { it.author == "Вы" }
    val openPlace: (String) -> Unit = { id ->
        repository.byId(id)?.let { SessionStore.view(it) }
        navController.navigate("card/$id")
    }
    val topLevelRoutes = listOf(
        AppDestination.MAP.route,
        AppDestination.LIST.route,
        AppDestination.NAVIGATION.route,
        AppDestination.PROFILE.route,
    )
    val showBottomBar = currentRoute == null || currentRoute in topLevelRoutes

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = Color.White,
                    tonalElevation = 0.dp,
                ) {
                    topLevelRoutes.forEach { route ->
                        val destination = AppDestination.entries.first { it.route == route }
                        NavigationBarItem(
                            selected = currentRoute == route,
                            onClick = {
                                navController.navigate(route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(destination.icon, contentDescription = null) },
                            label = { Text(destination.label) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Forest,
                                selectedTextColor = Forest,
                                indicatorColor = ForestLight,
                                unselectedIconColor = TextSecondary,
                                unselectedTextColor = TextSecondary,
                            ),
                        )
                    }
                }
            }
        },
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = AppDestination.MAP.route,
            modifier = Modifier.padding(padding),
            enterTransition = {
                slideInHorizontally(tween(280, easing = FastOutSlowInEasing)) { it / 6 } +
                    fadeIn(tween(200))
            },
            exitTransition = {
                slideOutHorizontally(tween(280, easing = FastOutSlowInEasing)) { -it / 12 } +
                    fadeOut(tween(160))
            },
            popEnterTransition = {
                slideInHorizontally(tween(280, easing = FastOutSlowInEasing)) { -it / 6 } +
                    fadeIn(tween(200))
            },
            popExitTransition = {
                slideOutHorizontally(tween(280, easing = FastOutSlowInEasing)) { it / 12 } +
                    fadeOut(tween(160))
            },
        ) {
            composable(AppDestination.MAP.route) {
                MapScreen(
                    onPlaceClick = openPlace,
                    onSearchClick = {
                        navController.navigate(AppDestination.LIST.route) {
                            launchSingleTop = true
                        }
                    },
                )
            }
            composable(AppDestination.LIST.route) {
                PlacesListScreen(onPlaceClick = openPlace)
            }
            composable(AppDestination.NAVIGATION.route) {
                NavigationScreen(
                    onRouteClick = { routeId -> navController.navigate("route/$routeId") },
                )
            }
            composable(AppDestination.ROUTE.route) { entry ->
                RouteDetailScreen(
                    routeId = entry.arguments?.getString("routeId").orEmpty(),
                    onBack = { navController.popBackStack() },
                )
            }
            composable(AppDestination.PROFILE.route) {
                ProfileScreen(
                    savedPlaces = savedPlaces,
                    viewedPlaces = viewedPlaces,
                    myReviewCount = myReviewCount,
                    onPlaceClick = openPlace,
                    onHelpClick = { navController.navigate(AppDestination.HELP.route) },
                )
            }
            composable(AppDestination.CARD.route) { entry ->
                val placeId = entry.arguments?.getString("placeId").orEmpty()
                PlaceCardScreen(
                    placeId = placeId,
                    isSaved = placeId in savedIds,
                    onBack = { navController.popBackStack() },
                    onSavedChange = { saved ->
                        savedIds = if (saved) {
                            savedIds + placeId
                        } else {
                            savedIds - placeId
                        }
                        repository.byId(placeId)?.let { SessionStore.save(it, saved) }
                    },
                    onHelpClick = { navController.navigate(AppDestination.HELP.route) },
                )
            }
            composable(AppDestination.HELP.route) {
                HelpScreen(onBack = { navController.popBackStack() })
            }
        }
    }
}
