package com.example.composeapplication.model

import com.example.composeapplication.model.api.ApiClass
import com.example.composeapplication.model.response.Category
import com.example.composeapplication.model.response.MealsCategoriesResponse

class MealsCategoriesRepository(val api: ApiClass = ApiClass()) {

    fun getMealsCategories(responseCallBack: (response: MealsCategoryState) -> Unit) {
        responseCallBack(MealsCategoryState.Loading)
        api.apiService.getMealsCategory()?.enqueue(
            object : retrofit2.Callback<MealsCategoriesResponse?> {
                override fun onResponse(
                    call: retrofit2.Call<MealsCategoriesResponse?>,
                    response: retrofit2.Response<MealsCategoriesResponse?>
                ) {
                    responseCallBack(MealsCategoryState.Success(response.body()?.categories))
                }

                override fun onFailure(
                    call: retrofit2.Call<MealsCategoriesResponse?>,
                    t: Throwable
                ) {
                    responseCallBack(MealsCategoryState.Error(t))
                }
            }
        )
    }
}

sealed class MealsCategoryState {
    object Loading : MealsCategoryState()
    data class Success(val data: List<Category>?) : MealsCategoryState()
    data class Error(val exception: Throwable) : MealsCategoryState()
}
