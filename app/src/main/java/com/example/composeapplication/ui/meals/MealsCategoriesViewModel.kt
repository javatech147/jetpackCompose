package com.example.composeapplication.ui.meals

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.composeapplication.model.MealsCategoriesRepository
import com.example.composeapplication.model.response.Category
import com.example.composeapplication.model.response.MealsCategoriesResponse
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class MealsCategoriesViewModel(
    val mealsCategoriesRepository: MealsCategoriesRepository = MealsCategoriesRepository()
) : ViewModel() {
    private val mealsJob = Job()
    private val _mealsState = MutableLiveData<MealsCategoryState>()
    val mealsState: LiveData<MealsCategoryState> = _mealsState

    init {
        getMealsCategories()
    }

    fun getMealsCategories() {
        val coroutineScope = CoroutineScope(context = mealsJob + Dispatchers.IO)
        coroutineScope.launch {
            val response: MealsCategoriesResponse = mealsCategoriesRepository.getMealsCategories()
            _mealsState.postValue(MealsCategoryState.Success(categoryList = response.categories))
        }
    }

    override fun onCleared() {
        mealsJob.cancel()
        super.onCleared()
    }
}

sealed class MealsCategoryState {
    object Loading : MealsCategoryState()
    data class Success(val categoryList: List<Category>?) : MealsCategoryState()
    data class Error(val exception: Throwable) : MealsCategoryState()
}
