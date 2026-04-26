package com.mobileapplicationscw.mealprep.ui.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.mobileapplicationscw.mealprep.data.db.MealEntity
import com.mobileapplicationscw.mealprep.data.repo.MealRepository

private fun formatFailureMessage(error: Throwable): String {
    val message = error.message ?: error.javaClass.simpleName
    return when {
        message.contains("Unable to resolve host", ignoreCase = true) -> {
            "Failed: cannot reach TheMealDB host. Check emulator/device internet access or DNS."
        }
        else -> "Failed: $message"
    }
}

class DbSearchViewModel(
    private val repository: MealRepository
) : ViewModel() {
    val query = mutableStateOf("")
    val isLoading = mutableStateOf(false)
    val message = mutableStateOf<String?>(null)
    val meals = mutableStateOf<List<MealEntity>>(emptyList())

    fun searchDb() {
        if (isLoading.value) return
        isLoading.value = true
        message.value = null

        repository.searchMealsInDb(query.value) { result ->
            isLoading.value = false
            result.fold(
                onSuccess = {
                    meals.value = it
                    message.value = "DB results: ${it.size}"
                },
                onFailure = {
                    message.value = formatFailureMessage(it)
                }
            )
        }
    }

    fun searchOnline() {
        if (isLoading.value) return
        isLoading.value = true
        message.value = null

        repository.fetchMealsByNameFromWeb(query.value) { result ->
            isLoading.value = false
            result.fold(
                onSuccess = {
                    meals.value = it
                    message.value = "Web results: ${it.size}"
                },
                onFailure = {
                    message.value = formatFailureMessage(it)
                }
            )
        }
    }
}
