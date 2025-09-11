package com.example.composeapplication.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.composeapplication.ui.meals.GetMealsCategories
import com.example.composeapplication.ui.meals.MealDetailsScreen
import com.example.composeapplication.ui.meals.MealDetailsViewModel
import com.example.composeapplication.ui.theme.ComposeApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ComposeApplicationTheme {
                NavigationComposeRoute()
            }
        }
    }
}

@Composable
fun NavigationComposeRoute() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = MEALS_CATEGORIES_SCREEN) {
        composable(route = MEALS_CATEGORIES_SCREEN) {
            GetMealsCategories(onCategoryItemClick = { categoryId ->
                navController.navigate("meal_details/${categoryId}")
            })
        }
        composable(
            route = "meal_details/{$ARGUMENT_CATEGORY_ID}", // category_id name should be same as passed in navArgument
            arguments = listOf(navArgument(ARGUMENT_CATEGORY_ID) { type = NavType.StringType })
        ) { backStackEntry ->
            val categoryId = backStackEntry.arguments?.getString(ARGUMENT_CATEGORY_ID).orEmpty()
            // val mealDetailViewModel = viewModel<MealDetailsViewModel>() // One way to instantiate ViewModel
            val mealDetailViewModel: MealDetailsViewModel = viewModel()    // Other way to instantiate ViewModel
            mealDetailViewModel.getMealCategoryById(categoryId = categoryId)
            val mealCategory = mealDetailViewModel.mealCategoryState.value
            MealDetailsScreen(category = mealCategory)
        }
    }
}

const val MEALS_CATEGORIES_SCREEN = "meals_categories"

const val ARGUMENT_CATEGORY_ID = "category_id"
