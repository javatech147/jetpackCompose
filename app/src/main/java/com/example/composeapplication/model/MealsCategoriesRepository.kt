package com.example.composeapplication.model

import com.example.composeapplication.model.api.ApiClass
import com.example.composeapplication.model.response.Category
import com.example.composeapplication.model.response.MealsCategoriesResponse

class MealsCategoriesRepository(val api: ApiClass = ApiClass()) {

    var cachedMealsList = listOf<Category>()

    suspend fun getMealsCategories(): MealsCategoriesResponse {
        val response = api.apiService.getMealsCategory()
        cachedMealsList = response.categories
        return response
    }

    fun getMealCategoryById(categoryId: String): Category? {
        return cachedMealsList.firstOrNull { it.id == categoryId }
    }

    // Create Singleton object for MealsCategories Repository
    companion object {
        @Volatile
        private var instance: MealsCategoriesRepository? = null

        fun getInstance(): MealsCategoriesRepository {
            return instance ?: synchronized(this) {
                MealsCategoriesRepository().also { instance = it }
            }
        }
    }
}
