package com.example.app.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.app.presentation.screen.SleepEditScreen
import com.example.app.presentation.screen.SleepListScreen
import com.example.app.presentation.viewmodel.SleepViewModel

sealed class Route(val route: String) {
    object SleepList : Route("sleep_list")
    object SleepEdit : Route("sleep_edit?sleepId={sleepId}") {
        fun createRoute(sleepId: Int? = null) = 
            if (sleepId != null) "sleep_edit?sleepId=$sleepId" else "sleep_edit"
    }
}

@Composable
fun AppNavigation(
    navController: NavHostController,
    viewModel: SleepViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Route.SleepList.route
    ) {
        composable(Route.SleepList.route) {
            SleepListScreen(
                viewModel = viewModel,
                onAddClick = {
                    navController.navigate(Route.SleepEdit.createRoute())
                },
                onItemClick = { sleepId ->
                    navController.navigate(Route.SleepEdit.createRoute(sleepId))
                }
            )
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
    }
}
