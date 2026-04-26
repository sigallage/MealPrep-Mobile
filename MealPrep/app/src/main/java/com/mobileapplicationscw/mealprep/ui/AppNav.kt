package com.mobileapplicationscw.mealprep.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mobileapplicationscw.mealprep.ui.screens.AddMealsScreen
import com.mobileapplicationscw.mealprep.ui.screens.DbSearchScreen
import com.mobileapplicationscw.mealprep.ui.screens.HomeScreen
import com.mobileapplicationscw.mealprep.ui.screens.IngredientSearchScreen

private object Routes {
    const val Home = "home"
    const val AddMeals = "add_meals"
    const val IngredientSearch = "ingredient_search"
    const val DbSearch = "db_search"
}

@Composable
fun AppNav() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.Home) {
        composable(Routes.Home) {
            HomeScreen(
                onAddMeals = { navController.navigate(Routes.AddMeals) },
                onSearchByIngredient = { navController.navigate(Routes.IngredientSearch) },
                onSearchDb = { navController.navigate(Routes.DbSearch) }
            )
        }
        composable(Routes.AddMeals) {
            AddMealsScreen(onBack = { navController.popBackStack() })
        }
        composable(Routes.IngredientSearch) {
            IngredientSearchScreen(onBack = { navController.popBackStack() })
        }
        composable(Routes.DbSearch) {
            DbSearchScreen(onBack = { navController.popBackStack() })
        }
    }
}
