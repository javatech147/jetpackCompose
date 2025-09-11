package com.example.composeapplication.model

import com.example.composeapplication.model.api.ApiClass
import com.example.composeapplication.model.response.MealsCategoriesResponse

class MealsCategoriesRepository(val api: ApiClass = ApiClass()) {

    suspend fun getMealsCategories(): MealsCategoriesResponse {
        return api.apiService.getMealsCategory()
    }
}
