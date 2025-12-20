package com.example.app.presentation.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.navArgument
import com.example.app.presentation.screen.AboutScreen
import com.example.app.presentation.screen.RecommendationsScreen
import com.example.app.presentation.screen.RegistrationScreen
import com.example.app.presentation.screen.SleepEditScreen
import com.example.app.presentation.screen.SleepListScreen
import com.example.app.presentation.screen.SunPhaseScreen
import com.example.app.presentation.viewmodel.SleepViewModel

sealed class Route(val route: String) {
    object Login : Route("login")
    object Main : Route("main") // Wraps the bottom nav screens
    object SleepList : Route("sleep_list")
    object Recommendations : Route("recommendations")
    object SunPhase : Route("sun_phase")
    
    object SleepEdit : Route("sleep_edit?sleepId={sleepId}") {
        fun createRoute(sleepId: Int? = null) = 
            if (sleepId != null) "sleep_edit?sleepId=$sleepId" else "sleep_edit"
    }
    object About : Route("about")
}

sealed class BottomNavItem(val route: String, val title: String, val icon: ImageVector) {
    object Home : BottomNavItem(Route.SleepList.route, "Сон", Icons.Default.Home)
    object Recommendations : BottomNavItem(Route.Recommendations.route, "Советы", Icons.Default.Star)
    object SunPhase : BottomNavItem(Route.SunPhase.route, "Солнце", Icons.Default.Info)
}

@Composable
fun AppNavigation(
    navController: NavHostController,
    viewModel: SleepViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Route.Login.route
    ) {
        composable(Route.Login.route) {
            RegistrationScreen(
                onRegistrationSuccess = {
                    navController.navigate(Route.Main.route) {
                        popUpTo(Route.Login.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Route.Main.route) {
            MainScreen(navController = navController, viewModel = viewModel)
        }

        composable(
            Route.SleepEdit.route,
            arguments = listOf(
                navArgument("sleepId") {
                    type = NavType.IntType
                    defaultValue = -1
                }
            )
        ) { backStackEntry ->
            val sleepId = backStackEntry.arguments?.getInt("sleepId")
            SleepEditScreen(
                viewModel = viewModel,
                sleepId = if (sleepId == -1) null else sleepId,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Route.About.route) {
            AboutScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}

@Composable
fun MainScreen(navController: NavHostController, viewModel: SleepViewModel) {
    // Nested NavController for bottom navigation
    val bottomNavController = androidx.navigation.compose.rememberNavController()
    
    val items = listOf(
        BottomNavItem.Home,
        BottomNavItem.Recommendations,
        BottomNavItem.SunPhase
    )

    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by bottomNavController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                items.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = screen.title) },
                        label = { Text(screen.title) },
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = {
                            bottomNavController.navigate(screen.route) {
                                popUpTo(bottomNavController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = bottomNavController,
            startDestination = Route.SleepList.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Route.SleepList.route) {
                SleepListScreen(
                    viewModel = viewModel,
                    onAddClick = {
                        navController.navigate(Route.SleepEdit.createRoute())
                    },
                    onItemClick = { sleepId ->
                        navController.navigate(Route.SleepEdit.createRoute(sleepId))
                    },
                    onAboutClick = {
                        navController.navigate(Route.About.route)
                    }
                )
            }
            composable(Route.Recommendations.route) {
                RecommendationsScreen()
            }
            composable(Route.SunPhase.route) {
                SunPhaseScreen()
            }
        }
    }
}
