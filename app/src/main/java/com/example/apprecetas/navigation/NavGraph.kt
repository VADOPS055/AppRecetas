package com.example.apprecetas.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.apprecetas.ui.screens.DetailScreen
import com.example.apprecetas.ui.screens.HomeScreen
import com.example.apprecetas.viewmodel.RecipeViewModel
import com.example.apprecetas.viewmodel.NavigationEvent

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Detail : Screen("detail/{recipeId}") {
        fun passRecipeId(recipeId: Int): String = "detail/$recipeId"
    }
}

@Composable
fun NavGraph(
    viewModel: RecipeViewModel = viewModel()
) {
    val navController = rememberNavController()
    val navigationEvent by viewModel.navigationEvent.collectAsState()

    LaunchedEffect(navigationEvent) {
        when (val event = navigationEvent) {
            is NavigationEvent.NavigateToDetail -> {
                val recipeId = event.recipeId
                navController.navigate(Screen.Detail.passRecipeId(recipeId))
                viewModel.clearNavigationEvent()
            }
            null -> { /* No hacer nada */ }
        }
    }

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                viewModel = viewModel,
                onRecipeClick = { recipeId ->
                    viewModel.selectRecipe(recipeId)
                }
            )
        }

        composable(
            route = Screen.Detail.route,
            arguments = listOf(
                navArgument("recipeId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val recipeId = backStackEntry.arguments?.getInt("recipeId") ?: 0
            DetailScreen(
                viewModel = viewModel,
                recipeId = recipeId
            )
        }
    }
}