package com.example.composeapplication.ui.meals

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.composeapplication.model.MealsCategoriesRepository
import com.example.composeapplication.model.response.Category

class MealDetailsViewModel(
    val mealsCategoriesRepository: MealsCategoriesRepository = MealsCategoriesRepository.getInstance()
) : ViewModel() {

    var mealCategoryState = mutableStateOf<Category?>(null)

    fun getMealCategoryById(categoryId: String) {
        val category = mealsCategoriesRepository.getMealCategoryById(categoryId)
        mealCategoryState.value = category
    }
}
