package com.mobileapplicationscw.mealprep.ui.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.mobileapplicationscw.mealprep.data.repo.MealRepository

class HomeViewModel(
    private val repository: MealRepository
) : ViewModel() {
    val count = mutableStateOf<Int?>(null)

    fun refreshCount() {
        repository.getMealCount { result ->
            count.value = result.getOrNull()
        }
    }
}
