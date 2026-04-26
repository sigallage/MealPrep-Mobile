package com.mobileapplicationscw.mealprep

import android.app.Application
import androidx.room.Room
import com.mobileapplicationscw.mealprep.data.db.AppDatabase
import com.mobileapplicationscw.mealprep.data.network.TheMealDbApi
import com.mobileapplicationscw.mealprep.data.repo.MealRepository

class MealPrepApplication : Application() {
    val database: AppDatabase by lazy {
        Room.databaseBuilder(this, AppDatabase::class.java, "mealprep.db")
            .fallbackToDestructiveMigration()
            .build()
    }

    val api: TheMealDbApi by lazy { TheMealDbApi() }

    val repository: MealRepository by lazy {
        MealRepository(
            mealDao = database.mealDao(),
            api = api
        )
    }
}
