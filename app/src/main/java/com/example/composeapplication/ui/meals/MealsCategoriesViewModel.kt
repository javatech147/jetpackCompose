package com.example.composeapplication.ui.meals

import androidx.lifecycle.ViewModel
import com.example.composeapplication.model.MealsCategoriesRepository
import com.example.composeapplication.model.MealsCategoryState

class MealsCategoriesViewModel(
    val mealsCategoriesRepository: MealsCategoriesRepository = MealsCategoriesRepository()
) : ViewModel() {

    fun getMealsCategories(responseCallBack: (response: MealsCategoryState) -> Unit) {
        mealsCategoriesRepository.getMealsCategories(responseCallBack)
    }
}
