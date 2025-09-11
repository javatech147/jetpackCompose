package com.example.composeapplication.ui.meals

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.composeapplication.model.MealsCategoriesRepository
import com.example.composeapplication.model.response.Category
import com.example.composeapplication.ui.ARGUMENT_CATEGORY_ID

class MealDetailsViewModel(
    savedStateHandle: SavedStateHandle // to retrieve the passed argument from navigation
) : ViewModel() {

    private val mealsCategoriesRepository = MealsCategoriesRepository.getInstance()
    var mealCategoryState = mutableStateOf<Category?>(null)

    init {
        val categoryId = savedStateHandle.get<String>(ARGUMENT_CATEGORY_ID).orEmpty()
        getMealCategoryById(categoryId = categoryId)
    }

    fun getMealCategoryById(categoryId: String) {
        val category = mealsCategoriesRepository.getMealCategoryById(categoryId)
        mealCategoryState.value = category
    }
}
