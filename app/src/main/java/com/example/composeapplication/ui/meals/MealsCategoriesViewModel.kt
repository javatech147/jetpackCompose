package com.example.composeapplication.ui.meals

import androidx.lifecycle.ViewModel
import com.example.composeapplication.model.MealsCategoriesRepository
import com.example.composeapplication.model.response.Category

class MealsCategoriesViewModel(
    val mealsCategoriesRepository: MealsCategoriesRepository = MealsCategoriesRepository()
) : ViewModel() {

    suspend fun getMealsCategories(): MealsCategoryState {
        return MealsCategoryState.Success(categoryList = mealsCategoriesRepository.getMealsCategories().categories)
    }
}

sealed class MealsCategoryState {
    object Loading : MealsCategoryState()
    data class Success(val categoryList: List<Category>?) : MealsCategoryState()
    data class Error(val exception: Throwable) : MealsCategoryState()
}
