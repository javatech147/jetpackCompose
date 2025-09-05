package com.example.composeapplication.model.api

import com.example.composeapplication.model.response.MealsCategoriesResponse
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET


interface ApiService {
    @GET("categories.php")
    fun getMealsCategory(): Call<MealsCategoriesResponse?>?
}

//https://www.themealdb.com/api/json/v1/1/categories.php
class ApiClass {
    var apiService: ApiService

    companion object {
        private const val BASE_URL = "https://www.themealdb.com/api/json/v1/1/"
    }

    init {
        var retrofit: Retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        apiService = retrofit.create<ApiService>(ApiService::class.java)
    }
}
