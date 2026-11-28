package com.qazaqtour.app.navigation

import com.qazaqtour.app.feature.achievements.notifyAchievement
import com.qazaqtour.app.feature.achievements.AchievementCelebration
import androidx.core.content.ContextCompat
import androidx.compose.runtime.mutableStateListOf
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.compose.rememberLauncherForActivityResult
import android.os.Build
import android.content.pm.PackageManager
import android.Manifest
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import com.qazaqtour.app.core.ui.components.HideOnScrollState
import com.qazaqtour.app.core.ui.components.LocalBottomBarPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.ui.unit.Dp
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.ui.semantics.Role
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.qazaqtour.app.core.data.local.UserPreferencesDataStore
import com.qazaqtour.app.core.ui.theme.MountainGreenPrimary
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
import com.qazaqtour.app.feature.help.HelpScreen
import com.qazaqtour.app.feature.map.MapScreen
import com.qazaqtour.app.feature.map.MapViewModel
import com.qazaqtour.app.feature.navigation.NavigationArgs
import com.qazaqtour.app.feature.navigation.NavigationScreen
import com.qazaqtour.app.feature.navigation.NavigationViewModel
import com.qazaqtour.app.feature.onboarding.OnboardingScreen
import com.qazaqtour.app.feature.profile.ProfileScreen
import com.qazaqtour.app.feature.profile.ProfileViewModel
import com.qazaqtour.app.feature.tracker.TrackerScreen
import com.qazaqtour.app.feature.tracker.TrackerViewModel
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel
import org.koin.compose.koinInject
import org.koin.core.parameter.parametersOf

import androidx.annotation.StringRes
import androidx.compose.ui.res.stringResource
import com.qazaqtour.app.R
import com.qazaqtour.app.core.domain.model.TravelMode

sealed class Screen(val route: String, @StringRes val titleRes: Int, val icon: ImageVector? = null) {
    data object Onboarding : Screen("onboarding", R.string.nav_onboarding)
    data object Auth : Screen("auth", R.string.nav_auth)
    data object Catalog : Screen("catalog", R.string.nav_catalog, Icons.AutoMirrored.Filled.List)
    data object Favorites : Screen("favorites", R.string.nav_favorites, Icons.Default.Bookmark)
    data object Map : Screen("map?trailId={trailId}", R.string.nav_map, Icons.Default.Map) {
        fun createRoute(trailId: String? = null): String =
            if (trailId != null) "map?trailId=$trailId" else "map"
    }
    data object Tracker : Screen("tracker", R.string.nav_tracker, Icons.Default.Timeline)
    data object Profile : Screen("profile", R.string.nav_profile, Icons.Default.AccountCircle)
    data object Help : Screen("help", R.string.nav_help)
    data object Detail : Screen("detail/{trailId}", R.string.nav_detail) {
        fun createRoute(trailId: String) = "detail/$trailId"
    }
    data object EditProfile : Screen("profile/edit", R.string.nav_edit_profile)
    data object Settings : Screen("settings", R.string.nav_settings)
    data object Achievements : Screen("achievements", R.string.nav_achievements)
    data object ActivityDetail : Screen("activity/{activityId}", R.string.activity_detail_title) {
        fun createRoute(activityId: Long) = "activity/$activityId"
    }
    data object TrailListDetail : Screen("list/{listId}", R.string.lists_title) {
        fun createRoute(listId: String) = "list/$listId"
    }
    data object Navigation : Screen(
        "navigation/{startLat}/{startLon}/{lat}/{lon}/{mode}?name={name}",
        R.string.navigation_title
    ) {
        fun createRoute(
            startLat: Double,
            startLon: Double,
            lat: Double,
            lon: Double,
            mode: TravelMode,
            name: String
        ): String = "navigation/$startLat/$startLon/$lat/$lon/${mode.name}?name=${android.net.Uri.encode(name)}"
    }
}

val BottomNavItems = listOf(
    Screen.Catalog,
    Screen.Map,
    Screen.Tracker,
    Screen.Profile
)

/** The only way to switch tabs; a plain navigate() would stack one tab inside another's saved state. */
private fun NavHostController.navigateToTab(route: String) = navigate(route) {
    popUpTo(Screen.Catalog.route) { saveState = true }
    launchSingleTop = true
    restoreState = true
}

@Composable
fun QazaqTourAppNavigation(
    navController: NavHostController = rememberNavController(),
    startDestination: String = Screen.Catalog.route
) {
    val prefs: UserPreferencesDataStore = koinInject()
    val achievementsRepository: com.qazaqtour.app.core.domain.repository.AchievementsRepository = koinInject()
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    var showAiAdvisor by rememberSaveable { mutableStateOf(false) }
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val currentRouteBase = currentRoute?.substringBefore("?")

    // Unlocked achievements wait here while their celebration is on screen.
    val celebrations = remember { mutableStateListOf<String>() }
    val awaitingPermission = remember { mutableStateListOf<String>() }
    val notificationPermission = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) awaitingPermission.forEach { notifyAchievement(context, it) }
        awaitingPermission.clear()
    }
    LaunchedEffect(Unit) {
        achievementsRepository.events.collect { unlocked ->
            val id = unlocked.achievementId
            celebrations += id
            val needsPermission = Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
            if (needsPermission) {
                // One dialog even when several achievements unlock at once.
                awaitingPermission += id
                if (awaitingPermission.size == 1) notificationPermission.launch(Manifest.permission.POST_NOTIFICATIONS)
            } else {
                notifyAchievement(context, id)
            }
        }
    }

    val isMapRoute = currentRouteBase?.let { it == "map" || it == "tracker" || it.startsWith("navigation") } == true
    val showBottomBar = BottomNavItems.any { it.route.substringBefore("?") == currentRouteBase }

    val barScroll = remember(scope) { HideOnScrollState(scope) }
    val density = LocalDensity.current
    val navigationBarHeight = WindowInsets.navigationBars.getBottom(density)
    // Space covered at the bottom: the floating bar (its height includes the navigation bar),
    // or just the navigation bar on screens without it.
    val barPadding = with(density) {
        (if (showBottomBar) maxOf(barScroll.hiddenOffset, navigationBarHeight) else navigationBarHeight).toDp()
    }
    // A new screen always starts with the bar in view.
    LaunchedEffect(currentRouteBase) { barScroll.show() }

    Box(modifier = Modifier.fillMaxSize()) {
    Scaffold(
        modifier = Modifier.nestedScroll(barScroll),
        // Edge-to-edge: every screen applies its own system bar insets.
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        snackbarHost = { SnackbarHost(snackbarHostState, Modifier.padding(bottom = barPadding)) }
    ) { innerPadding ->
        CompositionLocalProvider(LocalBottomBarPadding provides barPadding) {
        NavHost(
            navController = navController,
            startDestination = startDestination,
            modifier = Modifier
                .padding(innerPadding)
                // Side insets only (cutout, landscape navigation bar).
                .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal))
                // Wide windows: keep lists and forms readable; maps use the full width.
                .fillMaxWidth()
                .wrapContentWidth()
                .widthIn(max = if (isMapRoute) Dp.Unspecified else 640.dp)
        ) {
            composable(Screen.Onboarding.route) {
                OnboardingScreen(
                    onFinish = {
                        scope.launch { prefs.setOnboardingSeen() }
                        navController.navigate(Screen.Catalog.route) {
                            launchSingleTop = true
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
                            launchSingleTop = true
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
                        navController.navigate(Screen.Detail.createRoute(trailId)) { launchSingleTop = true }
                    },
                    onOpenAdvisor = { showAiAdvisor = true }
                )
            }

            composable(
                route = Screen.Favorites.route + "?offline={offline}",
                arguments = listOf(navArgument("offline") {
                    type = NavType.BoolType
                    defaultValue = false
                })
            ) { entry ->
                val favoritesViewModel: FavoritesViewModel = koinViewModel()
                FavoritesScreen(
                    viewModel = favoritesViewModel,
                    startOfflineOnly = entry.arguments?.getBoolean("offline") ?: false,
                    onBackClick = { navController.popBackStack() },
                    onTrailClick = { trailId ->
                        navController.navigate(Screen.Detail.createRoute(trailId)) { launchSingleTop = true }
                    },
                    onNavigateToList = { listId ->
                        navController.navigate(Screen.TrailListDetail.createRoute(listId)) { launchSingleTop = true }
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
                LaunchedEffect(trailId) {
                    if (trailId != null) {
                        mapViewModel.focusTrail(trailId)
                    }
                }
                MapScreen(
                    viewModel = mapViewModel,
                    onOpenTrail = { trailIdToOpen ->
                        navController.navigate(Screen.Detail.createRoute(trailIdToOpen)) { launchSingleTop = true }
                    },
                    onStartNavigation = { startLat, startLon, lat, lon, mode, name ->
                        navController.navigate(
                            Screen.Navigation.createRoute(startLat, startLon, lat, lon, mode, name)
                        ) { launchSingleTop = true }
                    }
                )
            }

            composable(
                route = Screen.Navigation.route,
                arguments = listOf(
                    navArgument("startLat") { type = NavType.FloatType },
                    navArgument("startLon") { type = NavType.FloatType },
                    navArgument("lat") { type = NavType.FloatType },
                    navArgument("lon") { type = NavType.FloatType },
                    navArgument("mode") { type = NavType.StringType },
                    navArgument("name") {
                        type = NavType.StringType
                        defaultValue = ""
                    }
                )
            ) { entry ->
                val args = entry.arguments
                val mode = runCatching {
                    TravelMode.valueOf(args?.getString("mode").orEmpty())
                }.getOrDefault(TravelMode.WALK)
                val navigationViewModel: NavigationViewModel = koinViewModel {
                    parametersOf(
                        NavigationArgs(
                            startLat = args?.getFloat("startLat")?.toDouble() ?: 0.0,
                            startLon = args?.getFloat("startLon")?.toDouble() ?: 0.0,
                            destinationLat = args?.getFloat("lat")?.toDouble() ?: 0.0,
                            destinationLon = args?.getFloat("lon")?.toDouble() ?: 0.0,
                            mode = mode,
                            destinationName = args?.getString("name").orEmpty()
                        )
                    )
                }
                NavigationScreen(
                    viewModel = navigationViewModel,
                    onExit = { navController.popBackStack() }
                )
            }

            composable(Screen.Tracker.route) {
                val trackerViewModel: TrackerViewModel = koinViewModel()
                TrackerScreen(
                    viewModel = trackerViewModel,
                    liveViewModel = koinViewModel(),
                    onNavigateToActivityDetail = { activityId ->
                        navController.navigate(Screen.ActivityDetail.createRoute(activityId)) { launchSingleTop = true }
                    }
                )
            }

            composable(Screen.Profile.route) {
                val profileViewModel: ProfileViewModel = koinViewModel()
                ProfileScreen(
                    viewModel = profileViewModel,
                    onNavigateToEditProfile = { navController.navigate(Screen.EditProfile.route) { launchSingleTop = true } },
                    onNavigateToSettings = { navController.navigate(Screen.Settings.route) { launchSingleTop = true } },
                    onNavigateToHelp = { navController.navigate(Screen.Help.route) { launchSingleTop = true } },
                    onNavigateToAchievements = { navController.navigate(Screen.Achievements.route) { launchSingleTop = true } },
                    onNavigateToActivityDetail = { activityId -> navController.navigate(Screen.ActivityDetail.createRoute(activityId)) { launchSingleTop = true } },
                    onNavigateToTrailDetail = { trailId -> navController.navigate(Screen.Detail.createRoute(trailId)) { launchSingleTop = true } },
                    onNavigateToListDetail = { listId -> navController.navigate(Screen.TrailListDetail.createRoute(listId)) { launchSingleTop = true } },
                    onNavigateToTracker = { navController.navigateToTab(Screen.Tracker.route) },
                    onNavigateToSaved = { navController.navigate(Screen.Favorites.route) { launchSingleTop = true } },
                    onNavigateToOfflineTrails = { navController.navigate("${Screen.Favorites.route}?offline=true") }
                )
            }

            composable(Screen.EditProfile.route) {
                val editProfileViewModel: com.qazaqtour.app.feature.profile.EditProfileViewModel = koinViewModel()
                com.qazaqtour.app.feature.profile.EditProfileScreen(
                    viewModel = editProfileViewModel,
                    onBackClick = { navController.popBackStack() }
                )
            }

            composable(Screen.Help.route) {
                HelpScreen(onBackClick = { navController.popBackStack() })
            }

            composable(Screen.Achievements.route) {
                val achievementsViewModel: com.qazaqtour.app.feature.achievements.AchievementsViewModel = koinViewModel()
                com.qazaqtour.app.feature.achievements.AchievementsScreen(
                    viewModel = achievementsViewModel,
                    onBackClick = { navController.popBackStack() }
                )
            }

            composable(Screen.Settings.route) {
                val settingsViewModel: com.qazaqtour.app.feature.settings.SettingsViewModel = koinViewModel()
                val deleteSuccessMessage = stringResource(R.string.settings_delete_all_success)
                com.qazaqtour.app.feature.settings.SettingsScreen(
                    viewModel = settingsViewModel,
                    onBackClick = { navController.popBackStack() },
                    onNavigateToHelp = { navController.navigate(Screen.Help.route) { launchSingleTop = true } },
                    onDataDeleted = {
                        com.qazaqtour.app.feature.tracker.TrackingForegroundService.stopService(context)
                        scope.launch {
                            snackbarHostState.showSnackbar(deleteSuccessMessage)
                        }
                        navController.popBackStack(Screen.Profile.route, inclusive = false)
                    }
                )
            }

            composable(
                route = Screen.ActivityDetail.route,
                arguments = listOf(navArgument("activityId") { type = NavType.LongType })
            ) { backStackEntry ->
                val activityId = backStackEntry.arguments?.getLong("activityId") ?: 0L
                val activityViewModel: com.qazaqtour.app.feature.activity.ActivityDetailViewModel = koinViewModel { parametersOf(activityId) }
                com.qazaqtour.app.feature.activity.ActivityDetailScreen(
                    viewModel = activityViewModel,
                    onBackClick = { navController.popBackStack() },
                    onNavigateToTrail = { trailId ->
                        navController.navigate(Screen.Detail.createRoute(trailId)) { launchSingleTop = true }
                    }
                )
            }

            composable(
                route = Screen.TrailListDetail.route,
                arguments = listOf(navArgument("listId") { type = NavType.StringType })
            ) { backStackEntry ->
                val listId = backStackEntry.arguments?.getString("listId") ?: ""
                val listViewModel: com.qazaqtour.app.feature.lists.TrailListDetailViewModel = koinViewModel { parametersOf(listId) }
                com.qazaqtour.app.feature.lists.TrailListDetailScreen(
                    viewModel = listViewModel,
                    onBackClick = { navController.popBackStack() },
                    onNavigateToTrail = { trailId ->
                        navController.navigate(Screen.Detail.createRoute(trailId)) { launchSingleTop = true }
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
                        navController.navigate(Screen.Map.createRoute(id)) { launchSingleTop = true }
                    }
                )
            }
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

    if (showBottomBar) {
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .onSizeChanged { barScroll.hiddenOffset = it.height }
                .graphicsLayer {
                    translationY = barScroll.offset.value
                    alpha = if (size.height > 0f) 1f - barScroll.offset.value / size.height else 1f
                }
        ) {
                FloatingIslandBottomBar(
                    items = BottomNavItems,
                    currentRouteBase = currentRouteBase,
                    onItemClick = { item ->
                        val targetRoute = if (item is Screen.Map) Screen.Map.createRoute() else item.route.substringBefore("?")
                        if (targetRoute != currentRouteBase) {
                            if (targetRoute == Screen.Catalog.route) {
                                if (!navController.popBackStack(Screen.Catalog.route, inclusive = false)) {
                                    navController.navigate(Screen.Catalog.route) {
                                        launchSingleTop = true
                                    }
                                }
                            } else {
                                navController.navigateToTab(targetRoute)
                            }
                        }
                    }
                )
        }
    }
    celebrations.firstOrNull()?.let { id ->
        AchievementCelebration(
            achievementId = id,
            onView = {
                celebrations.clear()
                navController.navigate(Screen.Achievements.route) { launchSingleTop = true }
            },
            onDismiss = { celebrations.remove(id) }
        )
    }
    }
}

@Composable
private fun FloatingIslandBottomBar(
    items: List<Screen>,
    currentRouteBase: String?,
    onItemClick: (Screen) -> Unit
) {
    val haptics = LocalHapticFeedback.current
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .windowInsetsPadding(
                WindowInsets.navigationBars.union(WindowInsets.displayCutout)
                    .only(WindowInsetsSides.Horizontal + WindowInsetsSides.Bottom)
            )
            .padding(start = 16.dp, end = 16.dp, bottom = 12.dp, top = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            modifier = Modifier.widthIn(max = 640.dp).fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.97f),
            shadowElevation = 10.dp,
            border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .selectableGroup()
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                items.forEach { item ->
                    val selected = item.route.substringBefore("?") == currentRouteBase
                    val title = stringResource(item.titleRes)
                    val pillColor by animateColorAsState(
                        targetValue = if (selected) MaterialTheme.colorScheme.secondaryContainer else Color.Transparent,
                        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
                        label = "pillColor"
                    )
                    val contentColor by animateColorAsState(
                        targetValue = if (selected) {
                            MaterialTheme.colorScheme.onSecondaryContainer
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        },
                        label = "contentColor"
                    )
                    val interaction = remember { MutableInteractionSource() }
                    val pressed by interaction.collectIsPressedAsState()
                    val scale by animateFloatAsState(
                        targetValue = if (pressed) 0.88f else if (selected) 1.05f else 1f,
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                            stiffness = Spring.StiffnessMedium
                        ),
                        label = "scale"
                    )

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .selectable(
                                selected = selected,
                                role = Role.Tab,
                                interactionSource = interaction,
                                indication = null
                            ) {
                                if (!selected) haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                onItemClick(item)
                            }
                            .padding(vertical = 4.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .height(30.dp)
                                .widthIn(max = 84.dp)
                                .fillMaxWidth(0.75f)
                                .clip(RoundedCornerShape(15.dp))
                                .background(pillColor),
                            contentAlignment = Alignment.Center
                        ) {
                            item.icon?.let { icon ->
                                Icon(
                                    imageVector = icon,
                                    // The label below already names the tab; avoid double announcement.
                                    contentDescription = null,
                                    tint = contentColor,
                                    modifier = Modifier
                                        .size(20.dp)
                                        .scale(scale)
                                    )
                            }
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = title,
                            fontSize = 10.sp,
                            lineHeight = 14.sp,
                            // Default tracking would truncate "Избранное" in a 1/5 slot at 320dp.
                            letterSpacing = 0.sp,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                            color = contentColor,
                            maxLines = 1,
                            softWrap = false,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}
