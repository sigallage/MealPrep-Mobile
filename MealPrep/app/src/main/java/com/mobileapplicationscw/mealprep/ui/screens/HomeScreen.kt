package com.mobileapplicationscw.mealprep.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mobileapplicationscw.mealprep.LocalMealRepository
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mobileapplicationscw.mealprep.ui.viewmodel.HomeViewModel
import com.mobileapplicationscw.mealprep.ui.viewmodel.MealViewModelFactory

@Composable
fun HomeScreen(
    onAddMeals: () -> Unit,
    onSearchByIngredient: () -> Unit,
    onSearchDb: () -> Unit
) {
    val repository = LocalMealRepository.current
    val vm: HomeViewModel = viewModel(factory = MealViewModelFactory(repository))

    LaunchedEffect(Unit) {
        vm.refreshCount()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Meal Preparation", style = MaterialTheme.typography.headlineSmall)
        Text(
            text = "Meals in database: ${vm.count.value ?: "-"}",
            style = MaterialTheme.typography.bodyMedium
        )

        Button(onClick = onAddMeals, contentPadding = PaddingValues(14.dp)) {
            Text("Add Meals to DB")
        }
        Button(onClick = onSearchByIngredient, contentPadding = PaddingValues(14.dp)) {
            Text("Search for Meals By Ingredient")
        }
        Button(onClick = onSearchDb, contentPadding = PaddingValues(14.dp)) {
            Text("Search for Meals")
        }
    }
}
