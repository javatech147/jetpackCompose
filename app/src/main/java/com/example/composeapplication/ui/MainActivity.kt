package com.example.composeapplication.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.composeapplication.ui.meals.GetMealsCategories
import com.example.composeapplication.ui.meals.MealDetailsScreen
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
            GetMealsCategories(onCategoryItemClick = {
                navController.navigate(MEAL_DETAILS_SCREEN)
            })
        }
        composable(route = MEAL_DETAILS_SCREEN) {
            MealDetailsScreen(category = null)
        }
    }
}

const val MEALS_CATEGORIES_SCREEN = "meals_categories"
const val MEAL_DETAILS_SCREEN = "meal_details"
