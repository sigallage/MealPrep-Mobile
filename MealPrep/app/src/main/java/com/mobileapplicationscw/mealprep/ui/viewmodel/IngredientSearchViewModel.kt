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

class IngredientSearchViewModel(
    private val repository: MealRepository
) : ViewModel() {
    val query = mutableStateOf("")
    val isLoading = mutableStateOf(false)
    val message = mutableStateOf<String?>(null)
    val meals = mutableStateOf<List<MealEntity>>(emptyList())

    fun retrieveMeals() {
        if (isLoading.value) return
        isLoading.value = true
        message.value = null
        meals.value = emptyList()

        repository.fetchMealsByIngredient(query.value) { result ->
            isLoading.value = false
            result.fold(
                onSuccess = {
                    meals.value = it
                    message.value = if (it.isEmpty()) "No meals found." else "Retrieved ${it.size} meals."
                },
                onFailure = {
                    message.value = formatFailureMessage(it)
                }
            )
        }
    }

    fun saveMealsToDb() {
        if (isLoading.value) return
        if (meals.value.isEmpty()) {
            message.value = "Nothing to save yet. Retrieve meals first."
            return
        }
        isLoading.value = true
        message.value = null

        repository.saveMealsToDb(meals.value) { result ->
            isLoading.value = false
            message.value = result.fold(
                onSuccess = { "Saved $it meals to DB." },
                onFailure = ::formatFailureMessage
            )
        }
    }
}
