package com.artinc.workmatetest.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.artinc.workmatetest.presentation.screen.detail.UserDetailScreen
import com.artinc.workmatetest.presentation.screen.list.UserListScreen
import com.artinc.workmatetest.presentation.screen.main.MainScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Main.route
    ) {
        composable(Screen.Main.route) {
            MainScreen(
                onNavigateToDetail = { userId ->
                    navController.navigate(Screen.Detail.createRoute(userId))
                },
                onNavigateToList = {
                    navController.navigate(Screen.List.route)
                }
            )
        }
        
        composable(Screen.List.route) {
            UserListScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToDetail = { userId ->
                    navController.navigate(Screen.Detail.createRoute(userId))
                }
            )
        }
        
        composable(
            route = Screen.Detail.route,
            arguments = Screen.Detail.arguments
        ) { backStackEntry ->
            val userId = backStackEntry.arguments?.getString("userId") ?: ""
            UserDetailScreen(
                userId = userId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}

sealed class Screen(val route: String) {
    object Main : Screen("main")
    object List : Screen("list")
    object Detail : Screen("detail/{userId}") {
        fun createRoute(userId: String) = "detail/$userId"
        
        val arguments = listOf(
            navArgument("userId") {
                type = NavType.StringType
            }
        )
    }
}

