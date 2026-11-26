package com.qazaqtour.app.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Landscape
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import kotlinx.coroutines.launch
import org.koin.compose.koinInject
import com.qazaqtour.app.core.data.local.UserPreferencesDataStore
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.qazaqtour.app.feature.advisor.AiAdvisorSheet
import com.qazaqtour.app.feature.advisor.AiAdvisorViewModel
import com.qazaqtour.app.feature.auth.AuthScreen
import com.qazaqtour.app.feature.auth.AuthViewModel
import com.qazaqtour.app.feature.catalog.CatalogScreen
import com.qazaqtour.app.feature.catalog.CatalogViewModel
import com.qazaqtour.app.feature.detail.TrailDetailScreen
import com.qazaqtour.app.feature.detail.TrailDetailViewModel
import com.qazaqtour.app.feature.favorites.FavoritesScreen
import com.qazaqtour.app.feature.favorites.FavoritesViewModel
import com.qazaqtour.app.feature.map.MapScreen
import com.qazaqtour.app.feature.map.MapViewModel
import com.qazaqtour.app.feature.onboarding.OnboardingScreen
import com.qazaqtour.app.feature.profile.ProfileScreen
import com.qazaqtour.app.feature.profile.ProfileViewModel
import com.qazaqtour.app.feature.tracker.TrackerScreen
import com.qazaqtour.app.feature.tracker.TrackerViewModel
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf

sealed class Screen(val route: String, val title: String, val icon: androidx.compose.ui.graphics.vector.ImageVector? = null) {
    data object Onboarding : Screen("onboarding", "Добро пожаловать")
    data object Auth : Screen("auth", "Вход")
    data object Catalog : Screen("catalog", "Каталог", Icons.Default.Landscape)
    data object Favorites : Screen("favorites", "Сохраненные", Icons.Default.Bookmark)
    data object Map : Screen("map?trailId={trailId}", "Карта", Icons.Default.Map) {
        fun createRoute(trailId: String? = null): String =
            if (trailId != null) "map?trailId=$trailId" else "map"
    }
    data object Tracker : Screen("tracker", "Трекер", Icons.Default.Timeline)
    data object Profile : Screen("profile", "Профиль", Icons.Default.AccountCircle)
    data object Detail : Screen("detail/{trailId}", "Детали") {
        fun createRoute(trailId: String) = "detail/$trailId"
    }
}

val BottomNavItems = listOf(
    Screen.Catalog,
    Screen.Favorites,
    Screen.Map,
    Screen.Tracker,
    Screen.Profile
)

@Composable
fun QazaqTourAppNavigation(
    navController: NavHostController = rememberNavController()
) {
    val prefs: UserPreferencesDataStore = koinInject()
    val onboardingSeen by prefs.onboardingSeenFlow.collectAsState(initial = true)
    val scope = rememberCoroutineScope()
    var showAiAdvisor by remember { mutableStateOf(false) }
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    androidx.compose.runtime.LaunchedEffect(onboardingSeen) {
        if (!onboardingSeen && currentRoute == Screen.Catalog.route) {
            navController.navigate(Screen.Onboarding.route) {
                popUpTo(Screen.Catalog.route) { inclusive = true }
            }
        }
    }

    val showBottomBar = currentRoute in BottomNavItems.map { it.route }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    BottomNavItems.forEach { item ->
                        val selected = currentRoute == item.route
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                val targetRoute = if (item is Screen.Map) Screen.Map.createRoute() else item.route
                                navController.navigate(targetRoute) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { item.icon?.let { Icon(it, contentDescription = item.title) } },
                            label = { Text(item.title) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Catalog.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Onboarding.route) {
                OnboardingScreen(
                    onFinish = {
                        scope.launch { prefs.setOnboardingSeen() }
                        navController.navigate(Screen.Catalog.route) {
                            popUpTo(Screen.Onboarding.route) { inclusive = true }
                        }
                    }
                )
            }

            composable(Screen.Auth.route) {
                val authViewModel: AuthViewModel = koinViewModel()
                AuthScreen(
                    viewModel = authViewModel,
                    onNavigateToMain = {
                        navController.navigate(Screen.Catalog.route) {
                            popUpTo(Screen.Auth.route) { inclusive = true }
                        }
                    }
                )
            }

            composable(Screen.Catalog.route) {
                val catalogViewModel: CatalogViewModel = koinViewModel()
                CatalogScreen(
                    viewModel = catalogViewModel,
                    onTrailClick = { trailId ->
                        navController.navigate(Screen.Detail.createRoute(trailId))
                    },
                    onOpenAdvisor = { showAiAdvisor = true }
                )
            }

            composable(Screen.Favorites.route) {
                val favoritesViewModel: FavoritesViewModel = koinViewModel()
                FavoritesScreen(
                    viewModel = favoritesViewModel,
                    onTrailClick = { trailId ->
                        navController.navigate(Screen.Detail.createRoute(trailId))
                    }
                )
            }

            composable(
                route = Screen.Map.route,
                arguments = listOf(navArgument("trailId") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                })
            ) { backStackEntry ->
                val mapViewModel: MapViewModel = koinViewModel()
                val trailId = backStackEntry.arguments?.getString("trailId")
                androidx.compose.runtime.LaunchedEffect(trailId) {
                    if (trailId != null) {
                        mapViewModel.selectTrail(trailId)
                    }
                }
                MapScreen(viewModel = mapViewModel)
            }

            composable(Screen.Tracker.route) {
                val trackerViewModel: TrackerViewModel = koinViewModel()
                TrackerScreen(viewModel = trackerViewModel)
            }

            composable(Screen.Profile.route) {
                val profileViewModel: ProfileViewModel = koinViewModel()
                ProfileScreen(
                    viewModel = profileViewModel,
                    onTrailClick = { trailId ->
                        navController.navigate(Screen.Detail.createRoute(trailId))
                    }
                )
            }

            composable(
                route = Screen.Detail.route,
                arguments = listOf(navArgument("trailId") { type = NavType.StringType })
            ) { backStackEntry ->
                val trailId = backStackEntry.arguments?.getString("trailId") ?: ""
                val detailViewModel: TrailDetailViewModel = koinViewModel { parametersOf(trailId) }
                TrailDetailScreen(
                    viewModel = detailViewModel,
                    onBackClick = { navController.popBackStack() },
                    onOpenOnMap = { id ->
                        navController.navigate(Screen.Map.createRoute(id))
                    }
                )
            }
        }

        if (showAiAdvisor) {
            val advisorViewModel: AiAdvisorViewModel = koinViewModel()
            AiAdvisorSheet(
                viewModel = advisorViewModel,
                onDismiss = { showAiAdvisor = false }
            )
        }
    }
}
