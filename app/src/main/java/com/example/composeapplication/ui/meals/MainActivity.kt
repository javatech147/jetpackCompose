package com.example.composeapplication.ui.meals

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.composeapplication.model.response.Category
import com.example.composeapplication.ui.theme.ComposeApplicationTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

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
    val coroutineScope = rememberCoroutineScope()
    LaunchedEffect(key1 = "meals_key") {
        coroutineScope.launch(Dispatchers.IO) {
            val mealsCategoryState = mealsCategoriesViewModel.getMealsCategories()
            rememberMeals.value = when (mealsCategoryState) {
                is MealsCategoryState.Success -> mealsCategoryState.categoryList ?: emptyList()
                is MealsCategoryState.Error -> emptyList()
                MealsCategoryState.Loading -> emptyList()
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
