package com.mobileapplicationscw.mealprep

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import com.mobileapplicationscw.mealprep.data.repo.MealRepository
import com.mobileapplicationscw.mealprep.ui.AppNav

val LocalMealRepository = staticCompositionLocalOf<MealRepository> {
    error("MealRepository not provided")
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val repository = (application as MealPrepApplication).repository

        setContent {
            CompositionLocalProvider(LocalMealRepository provides repository) {
                MaterialTheme {
                    Surface {
                        AppNav()
                    }
                }
            }
        }
    }
}
