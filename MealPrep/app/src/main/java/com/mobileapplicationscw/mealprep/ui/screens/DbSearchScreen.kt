package com.mobileapplicationscw.mealprep.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mobileapplicationscw.mealprep.LocalMealRepository
import com.mobileapplicationscw.mealprep.data.db.MealEntity
import com.mobileapplicationscw.mealprep.ui.components.NetworkImage
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mobileapplicationscw.mealprep.ui.viewmodel.DbSearchViewModel
import com.mobileapplicationscw.mealprep.ui.viewmodel.MealViewModelFactory

@Composable
fun DbSearchScreen(onBack: () -> Unit) {
    val repository = LocalMealRepository.current
    val vm: DbSearchViewModel = viewModel(factory = MealViewModelFactory(repository))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Search for Meals", style = MaterialTheme.typography.headlineSmall)

        Button(onClick = onBack) {
            Text("Back")
        }

        OutlinedTextField(
            value = vm.query.value,
            onValueChange = { vm.query.value = it },
            label = { Text("Search text") },
            singleLine = true
        )

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(
                onClick = {
                    vm.searchDb()
                },
                enabled = !vm.isLoading.value
            ) {
                Text("Search DB")
            }

            Button(
                onClick = {
                    vm.searchOnline()
                },
                enabled = !vm.isLoading.value
            ) {
                Text("Search Online")
            }
        }

        if (vm.isLoading.value) {
            CircularProgressIndicator()
        }
        if (vm.message.value != null) {
            Text(vm.message.value!!)
        }

        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(vm.meals.value) { meal ->
                DbMealRow(meal)
            }
        }
    }
}

@Composable
private fun DbMealRow(meal: MealEntity) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        NetworkImage(url = meal.strMealThumb, contentDescription = meal.strMeal)
        Column {
            Text(meal.strMeal, style = MaterialTheme.typography.titleMedium)
            Text(
                text = "Category: ${meal.strCategory ?: "-"}  Area: ${meal.strArea ?: "-"}",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
