package com.mobileapplicationscw.mealprep.ui.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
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

class AddMealsViewModel(
    private val repository: MealRepository
) : ViewModel() {
    val isLoading = mutableStateOf(false)
    val message = mutableStateOf<String?>(null)

    fun importSeedMeals() {
        if (isLoading.value) return
        isLoading.value = true
        message.value = null
        repository.importSeedMeals { result ->
            isLoading.value = false
            message.value = result.fold(
                onSuccess = { "Saved $it meals to database." },
                onFailure = ::formatFailureMessage
            )
        }
    }
}
