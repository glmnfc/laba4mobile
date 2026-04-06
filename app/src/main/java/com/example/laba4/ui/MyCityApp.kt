package com.example.laba4.ui

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.PermanentDrawerSheet
import androidx.compose.material3.PermanentNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.laba4.R
import com.example.laba4.data.cityCategories
import com.example.laba4.ui.navigation.BottomDestination
import com.example.laba4.ui.navigation.DrawerDestination
import com.example.laba4.ui.screens.AboutScreen
import com.example.laba4.ui.screens.CategoriesScreen
import com.example.laba4.ui.screens.DrawerPanel
import com.example.laba4.ui.screens.HomeScreen
import com.example.laba4.ui.screens.NotFoundScreen
import com.example.laba4.ui.screens.PlaceDetailsScreen
import com.example.laba4.ui.screens.RecommendationListScreen
import com.example.laba4.ui.screens.SettingsScreen
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyCityApp(cityUiViewModel: CityUiViewModel = viewModel()) {
    val navController = rememberNavController()
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val drawerShouldBeOpen by cityUiViewModel.drawerShouldBeOpen
    val scope = rememberCoroutineScope()
    val configuration = LocalConfiguration.current
    val isExpandedScreen = configuration.screenWidthDp >= 840

    val bottomDestinations = listOf(
        BottomDestination.Home,
        BottomDestination.Categories,
        BottomDestination.Settings
    )
    val drawerDestinations = listOf(
        DrawerDestination.Home,
        DrawerDestination.Categories,
        DrawerDestination.About,
        DrawerDestination.Settings
    )
    val selectedCategoryId = currentRoute
        ?.takeIf { it.startsWith("category/") }
        ?.substringAfter("category/")

    LaunchedEffect(drawerShouldBeOpen, isExpandedScreen) {
        if (isExpandedScreen) return@LaunchedEffect
        if (drawerShouldBeOpen && !drawerState.isOpen) drawerState.open()
        if (!drawerShouldBeOpen && drawerState.isOpen) drawerState.close()
    }
    LaunchedEffect(drawerState.isOpen, isExpandedScreen) {
        if (!isExpandedScreen) {
            cityUiViewModel.updateDrawerState(drawerState.isOpen)
        }
    }

    val drawerPanelContent: @Composable () -> Unit = {
        DrawerPanel(
            drawerDestinations = drawerDestinations,
            categories = cityCategories,
            selectedRoute = currentRoute,
            selectedCategoryId = selectedCategoryId,
            onNavigate = { route ->
                navController.navigate(route) {
                    launchSingleTop = true
                    restoreState = true
                    popUpTo(navController.graph.startDestinationId) {
                        saveState = true
                    }
                }
                scope.launch { drawerState.close() }
            },
            onCategoryClick = { categoryId ->
                navController.navigate("category/$categoryId")
                scope.launch { drawerState.close() }
            }
        )
    }

    val content: @Composable () -> Unit = {
        Surface(modifier = Modifier.fillMaxSize()) {
            val selectedBottomRoute = when {
                currentRoute == BottomDestination.Home.route -> BottomDestination.Home.route
                currentRoute == BottomDestination.Settings.route -> BottomDestination.Settings.route
                currentRoute?.startsWith("categories") == true -> BottomDestination.Categories.route
                currentRoute?.startsWith("category/") == true -> BottomDestination.Categories.route
                currentRoute?.startsWith("details/") == true -> BottomDestination.Categories.route
                else -> BottomDestination.Home.route
            }

            Scaffold(
                contentWindowInsets = WindowInsets.safeDrawing,
                topBar = {
                    TopAppBar(
                        title = {
                            Text(
                                text = if (currentRoute?.startsWith("details/") == true) {
                                    stringResource(id = R.string.place_details_title)
                                } else {
                                    stringResource(id = R.string.city_name)
                                }
                            )
                        },
                        navigationIcon = {
                            if (currentRoute?.startsWith("details/") == true) {
                                IconButton(onClick = { navController.popBackStack() }) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                        contentDescription = stringResource(id = R.string.back)
                                    )
                                }
                            } else if (!isExpandedScreen) {
                                IconButton(onClick = { cityUiViewModel.updateDrawerState(true) }) {
                                    Icon(
                                        imageVector = Icons.Default.Menu,
                                        contentDescription = stringResource(id = R.string.drawer_open)
                                    )
                                }
                            }
                        }
                    )
                },
                bottomBar = {
                    NavigationBar(windowInsets = WindowInsets.navigationBars) {
                        bottomDestinations.forEach { destination ->
                            NavigationBarItem(
                                selected = selectedBottomRoute == destination.route,
                                onClick = {
                                    navController.navigate(destination.route) {
                                        launchSingleTop = true
                                        restoreState = true
                                        popUpTo(navController.graph.startDestinationId) {
                                            saveState = true
                                        }
                                    }
                                },
                                icon = { Icon(destination.icon, contentDescription = null) },
                                label = { Text(stringResource(destination.titleRes)) }
                            )
                        }
                    }
                }
            ) { innerPadding ->
                NavHost(
                    navController = navController,
                    startDestination = BottomDestination.Home.route,
                    modifier = Modifier.padding(innerPadding)
                ) {
                    composable(BottomDestination.Home.route) {
                        HomeScreen(
                            categories = cityCategories,
                            onOpenCategory = { categoryId -> navController.navigate("category/$categoryId") }
                        )
                    }
                    composable(BottomDestination.Categories.route) {
                        CategoriesScreen(
                            categories = cityCategories,
                            onCategoryClick = { categoryId -> navController.navigate("category/$categoryId") }
                        )
                    }
                    composable(BottomDestination.Settings.route) { SettingsScreen() }
                    composable("about") { AboutScreen() }
                    composable(
                        route = "category/{categoryId}",
                        arguments = listOf(navArgument("categoryId") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val categoryId = backStackEntry.arguments?.getString("categoryId").orEmpty()
                        val category = cityCategories.firstOrNull { it.id == categoryId }
                        if (category != null) {
                            RecommendationListScreen(
                                category = category,
                                onPlaceClick = { placeId ->
                                    navController.navigate("details/${category.id}/$placeId")
                                }
                            )
                        } else {
                            NotFoundScreen()
                        }
                    }
                    composable(
                        route = "details/{categoryId}/{placeId}",
                        arguments = listOf(
                            navArgument("categoryId") { type = NavType.StringType },
                            navArgument("placeId") { type = NavType.StringType }
                        )
                    ) { backStackEntry ->
                        val categoryId = backStackEntry.arguments?.getString("categoryId").orEmpty()
                        val placeId = backStackEntry.arguments?.getString("placeId").orEmpty()
                        val category = cityCategories.firstOrNull { it.id == categoryId }
                        if (category != null) {
                            PlaceDetailsScreen(category = category, placeId = placeId)
                        } else {
                            NotFoundScreen()
                        }
                    }
                }
            }
        }
    }

    if (isExpandedScreen) {
        PermanentNavigationDrawer(
            drawerContent = {
                PermanentDrawerSheet {
                    drawerPanelContent()
                }
            },
            content = content
        )
    } else {
        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                ModalDrawerSheet {
                    drawerPanelContent()
                }
            },
            content = content
        )
    }
}
