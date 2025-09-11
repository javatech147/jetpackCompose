package com.example.composeapplication.ui.meals

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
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
    val mealsCategoryState: MealsCategoryState? =
        mealsCategoriesViewModel.mealsState.observeAsState().value
    when (mealsCategoryState) {
        is MealsCategoryState.Error -> {}
        MealsCategoryState.Loading -> {}
        is MealsCategoryState.Success -> {
            val mealCategoryList: List<Category> = mealsCategoryState.categoryList.orEmpty()
            LazyColumn {
                items(items = mealCategoryList) { mealItem ->
                    Text(text = mealItem.name)
                }
            }
        }

        null -> {}
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreviewMainActivity() {
    ComposeApplicationTheme {
        GetMealsCategories()
    }
}
