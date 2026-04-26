package com.mobileapplicationscw.mealprep.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mobileapplicationscw.mealprep.LocalMealRepository
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mobileapplicationscw.mealprep.ui.viewmodel.AddMealsViewModel
import com.mobileapplicationscw.mealprep.ui.viewmodel.MealViewModelFactory

@Composable
fun AddMealsScreen(onBack: () -> Unit) {
    val repository = LocalMealRepository.current
    val vm: AddMealsViewModel = viewModel(factory = MealViewModelFactory(repository))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Add Meals to DB", style = MaterialTheme.typography.headlineSmall)

        Button(onClick = onBack) {
            Text("Back")
        }

        Button(
            onClick = {
                vm.importSeedMeals()
            },
            enabled = !vm.isLoading.value
        ) {
            Text("Download/Save meals to DB")
        }

        if (vm.isLoading.value) {
            CircularProgressIndicator()
        }

        if (vm.message.value != null) {
            Text(vm.message.value!!, style = MaterialTheme.typography.bodyMedium)
            Text(
                "Note: if the coursework meals.txt link changes again, the app falls back to a small built-in seed list.",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
