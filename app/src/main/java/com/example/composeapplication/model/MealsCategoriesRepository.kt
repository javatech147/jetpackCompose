package com.example.composeapplication.model

import com.example.composeapplication.model.response.MealsCategoriesResponse

class MealsCategoriesRepository {

    fun getMealsCategories(): MealsCategoriesResponse {
        return MealsCategoriesResponse(categories = listOf())
    }
}