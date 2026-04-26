package com.mobileapplicationscw.mealprep.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mobileapplicationscw.mealprep.LocalMealRepository
import com.mobileapplicationscw.mealprep.data.db.MealEntity
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mobileapplicationscw.mealprep.ui.viewmodel.IngredientSearchViewModel
import com.mobileapplicationscw.mealprep.ui.viewmodel.MealViewModelFactory

@Composable
fun IngredientSearchScreen(onBack: () -> Unit) {
    val repository = LocalMealRepository.current
    val vm: IngredientSearchViewModel = viewModel(factory = MealViewModelFactory(repository))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Search Meals By Ingredient", style = MaterialTheme.typography.headlineSmall)

        Button(onClick = onBack) {
            Text("Back")
        }

        OutlinedTextField(
            value = vm.query.value,
            onValueChange = { vm.query.value = it },
            label = { Text("Ingredient") },
            singleLine = true
        )

        Button(
            onClick = {
                vm.retrieveMeals()
            },
            enabled = !vm.isLoading.value
        ) {
            Text("Retrieve Meals")
        }

        Button(
            onClick = {
                vm.saveMealsToDb()
            },
            enabled = !vm.isLoading.value
        ) {
            Text("Save meals to Database")
        }

        if (vm.isLoading.value) {
            CircularProgressIndicator()
        }

        if (vm.message.value != null) {
            Text(vm.message.value!!)
        }

        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(vm.meals.value) { meal ->
                MealDetailsBlock(meal)
            }
        }
    }
}

@Composable
private fun MealDetailsBlock(meal: MealEntity) {
    val lines = buildList {
        add("\"Meal\":\"${meal.strMeal}\"")
        add("\"DrinkAlternate\":\"${meal.strDrinkAlternate}\"")
        add("\"Category\":\"${meal.strCategory}\"")
        add("\"Area\":\"${meal.strArea}\"")
        add("\"Instructions\":\"${meal.strInstructions}\"")
        add("\"Tags\":\"${meal.strTags}\"")
        add("\"Youtube\":\"${meal.strYoutube}\"")

        val ingredients = listOf(
            meal.strIngredient1, meal.strIngredient2, meal.strIngredient3, meal.strIngredient4, meal.strIngredient5,
            meal.strIngredient6, meal.strIngredient7, meal.strIngredient8, meal.strIngredient9, meal.strIngredient10,
            meal.strIngredient11, meal.strIngredient12, meal.strIngredient13, meal.strIngredient14, meal.strIngredient15,
            meal.strIngredient16, meal.strIngredient17, meal.strIngredient18, meal.strIngredient19, meal.strIngredient20
        )
        ingredients.forEachIndexed { idx, value ->
            if (!value.isNullOrBlank()) add("\"Ingredient${idx + 1}\":\"$value\"")
        }

        val measures = listOf(
            meal.strMeasure1, meal.strMeasure2, meal.strMeasure3, meal.strMeasure4, meal.strMeasure5,
            meal.strMeasure6, meal.strMeasure7, meal.strMeasure8, meal.strMeasure9, meal.strMeasure10,
            meal.strMeasure11, meal.strMeasure12, meal.strMeasure13, meal.strMeasure14, meal.strMeasure15,
            meal.strMeasure16, meal.strMeasure17, meal.strMeasure18, meal.strMeasure19, meal.strMeasure20
        )
        measures.forEachIndexed { idx, value ->
            if (!value.isNullOrBlank()) add("\"Measure${idx + 1}\":\"$value\"")
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(meal.strMeal, style = MaterialTheme.typography.titleMedium)
        lines.forEach { Text(it, style = MaterialTheme.typography.bodySmall) }
    }
}
