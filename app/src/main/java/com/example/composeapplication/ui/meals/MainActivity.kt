package com.example.composeapplication.ui.meals

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.composeapplication.model.MealsCategoryState
import com.example.composeapplication.model.response.Category
import com.example.composeapplication.ui.theme.ComposeApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ComposeApplicationTheme {
                GetMealsCategories()
            }
        }
    }
}

@Composable
fun GetMealsCategories() {
    val mealsCategoriesViewModel = viewModel<MealsCategoriesViewModel>()
    val rememberMeals: MutableState<List<Category>> = remember { mutableStateOf(emptyList()) }
    mealsCategoriesViewModel.getMealsCategories {
        when (it) {
            is MealsCategoryState.Loading -> {
                // Show loading state
            }

            is MealsCategoryState.Success -> {
                val categories = it.data
                println("Fetched Categories: $categories")
                rememberMeals.value = categories ?: emptyList()
            }

            is MealsCategoryState.Error -> {
                // Handle error state
                println("Error: ${it.exception.message}")
            }
        }
    }
    LazyColumn {
        items(rememberMeals.value) { mealCategory ->
            Text(mealCategory.name)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreviewMainActivity() {
    ComposeApplicationTheme {
        GetMealsCategories()
    }
}
