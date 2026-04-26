package com.mobileapplicationscw.mealprep.data.network

import com.mobileapplicationscw.mealprep.data.db.MealEntity
import org.json.JSONObject

internal object MealJsonParser {
    fun fromTheMealDbJson(obj: JSONObject): MealEntity {
        fun opt(key: String): String? = obj.optString(key).trim().takeIf { it.isNotBlank() && it != "null" }

        return MealEntity(
            idMeal = opt("idMeal") ?: obj.optString("idMeal", "0"),
            strMeal = opt("strMeal") ?: "",
            strDrinkAlternate = opt("strDrinkAlternate"),
            strCategory = opt("strCategory"),
            strArea = opt("strArea"),
            strInstructions = opt("strInstructions"),
            strTags = opt("strTags"),
            strYoutube = opt("strYoutube"),
            strMealThumb = opt("strMealThumb"),

            strIngredient1 = opt("strIngredient1"),
            strIngredient2 = opt("strIngredient2"),
            strIngredient3 = opt("strIngredient3"),
            strIngredient4 = opt("strIngredient4"),
            strIngredient5 = opt("strIngredient5"),
            strIngredient6 = opt("strIngredient6"),
            strIngredient7 = opt("strIngredient7"),
            strIngredient8 = opt("strIngredient8"),
            strIngredient9 = opt("strIngredient9"),
            strIngredient10 = opt("strIngredient10"),
            strIngredient11 = opt("strIngredient11"),
            strIngredient12 = opt("strIngredient12"),
            strIngredient13 = opt("strIngredient13"),
            strIngredient14 = opt("strIngredient14"),
            strIngredient15 = opt("strIngredient15"),
            strIngredient16 = opt("strIngredient16"),
            strIngredient17 = opt("strIngredient17"),
            strIngredient18 = opt("strIngredient18"),
            strIngredient19 = opt("strIngredient19"),
            strIngredient20 = opt("strIngredient20"),

            strMeasure1 = opt("strMeasure1"),
            strMeasure2 = opt("strMeasure2"),
            strMeasure3 = opt("strMeasure3"),
            strMeasure4 = opt("strMeasure4"),
            strMeasure5 = opt("strMeasure5"),
            strMeasure6 = opt("strMeasure6"),
            strMeasure7 = opt("strMeasure7"),
            strMeasure8 = opt("strMeasure8"),
            strMeasure9 = opt("strMeasure9"),
            strMeasure10 = opt("strMeasure10"),
            strMeasure11 = opt("strMeasure11"),
            strMeasure12 = opt("strMeasure12"),
            strMeasure13 = opt("strMeasure13"),
            strMeasure14 = opt("strMeasure14"),
            strMeasure15 = opt("strMeasure15"),
            strMeasure16 = opt("strMeasure16"),
            strMeasure17 = opt("strMeasure17"),
            strMeasure18 = opt("strMeasure18"),
            strMeasure19 = opt("strMeasure19"),
            strMeasure20 = opt("strMeasure20")
        )
    }
}
