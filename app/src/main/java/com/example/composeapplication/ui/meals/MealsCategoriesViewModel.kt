package com.example.composeapplication.ui.meals

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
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
    private val _mealsState = MutableLiveData<MealsCategoryState>()
    val mealsState: LiveData<MealsCategoryState> = _mealsState

    init {
        getMealsCategories()
    }

    fun getMealsCategories() {
        // When using viewModelScope then no need to create Job and clear it in onCleared
        viewModelScope.launch {
            val response: MealsCategoriesResponse = mealsCategoriesRepository.getMealsCategories()
            _mealsState.postValue(MealsCategoryState.Success(categoryList = response.categories))
        }
    }
}

sealed class MealsCategoryState {
    object Loading : MealsCategoryState()
    data class Success(val categoryList: List<Category>?) : MealsCategoryState()
    data class Error(val exception: Throwable) : MealsCategoryState()
}
