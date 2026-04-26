package com.mobileapplicationscw.mealprep.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.mobileapplicationscw.mealprep.data.repo.MealRepository

class MealViewModelFactory(
    private val repository: MealRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return when {
            modelClass.isAssignableFrom(HomeViewModel::class.java) -> HomeViewModel(repository) as T
            modelClass.isAssignableFrom(AddMealsViewModel::class.java) -> AddMealsViewModel(repository) as T
            modelClass.isAssignableFrom(IngredientSearchViewModel::class.java) -> IngredientSearchViewModel(repository) as T
            modelClass.isAssignableFrom(DbSearchViewModel::class.java) -> DbSearchViewModel(repository) as T
            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}
