package com.aniboxd.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.aniboxd.app.ui.screens.*

sealed class Screen(val route: String) {
    object Auth : Screen("auth")
    object Home : Screen("home")
    object Detail : Screen("detail/{animeId}") {
        fun createRoute(animeId: String) = "detail/$animeId"
    }
    object Profile : Screen("profile")
    object Form : Screen("form/{animeId}") {
        fun createRoute(animeId: String) = "form/$animeId"
    }
}

import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.aniboxd.app.ui.viewmodel.MainViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun AniBoxdNavGraph(
    navController: NavHostController = rememberNavController(),
    viewModel: MainViewModel = viewModel()
) {
    val isAuthenticated by viewModel.isAuthenticated.collectAsState()
    val startDestination = if (isAuthenticated) Screen.Home.route else Screen.Auth.route

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Auth.route) {
            AuthScreen(
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Auth.route) { inclusive = true }
                    }
                },
                viewModel = viewModel
            )
        }
        
        composable(Screen.Home.route) {
            HomeScreen(
                onAnimeClick = { animeId ->
                    navController.navigate(Screen.Detail.createRoute(animeId))
                },
                onProfileClick = {
                    navController.navigate(Screen.Profile.route)
                },
                viewModel = viewModel
            )
        }
        
        composable(
            route = Screen.Detail.route,
            arguments = listOf(navArgument("animeId") { type = NavType.StringType })
        ) { backStackEntry ->
            val animeId = backStackEntry.arguments?.getString("animeId") ?: return@composable
            DetailScreen(
                animeId = animeId,
                onBack = { navController.popBackStack() },
                onLogClick = { id ->
                    navController.navigate(Screen.Form.createRoute(id))
                }
            )
        }
        
        composable(Screen.Profile.route) {
            ProfileScreen(
                onAnimeClick = { animeId ->
                    navController.navigate(Screen.Detail.createRoute(animeId))
                },
                viewModel = viewModel
            )
        }
        
        composable(
            route = Screen.Form.route,
            arguments = listOf(navArgument("animeId") { type = NavType.StringType })
        ) { backStackEntry ->
            val animeId = backStackEntry.arguments?.getString("animeId") ?: return@composable
            FormScreen(
                animeId = animeId,
                onBack = { navController.popBackStack() },
                onSave = {
                    navController.popBackStack()
                }
            )
        }
    }
}
