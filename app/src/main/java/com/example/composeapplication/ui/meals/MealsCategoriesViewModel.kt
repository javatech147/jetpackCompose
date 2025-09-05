package com.example.composeapplication.ui.meals

import androidx.lifecycle.ViewModel
import com.example.composeapplication.model.MealsCategoriesRepository
import com.example.composeapplication.model.response.Category

class MealsCategoriesViewModel(
    val mealsCategoriesRepository: MealsCategoriesRepository = MealsCategoriesRepository()
) : ViewModel() {

    fun getMealsCategories(): List<Category> {
        return mealsCategoriesRepository.getMealsCategories().categories
    }
}
