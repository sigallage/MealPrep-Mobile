package com.mobileapplicationscw.mealprep.data.network

import android.net.Uri
import com.mobileapplicationscw.mealprep.data.db.MealEntity
import org.json.JSONArray
import org.json.JSONObject
import java.net.UnknownHostException

class TheMealDbApi(
    private val apiKey: String = "1"
) {
    private val baseUrls = listOf(
        "https://themealdb.com/api/json/v1/$apiKey",
        "https://www.themealdb.com/api/json/v1/$apiKey"
    )

    data class MealSummary(
        val idMeal: String,
        val strMeal: String,
        val strMealThumb: String?
    )

    fun searchMealsByNameSubstring(query: String): List<MealEntity> {
        val json = getFromTheMealDb("/search.php?s=${Uri.encode(query)}")
        return parseMealsFromSearchOrLookup(json)
    }

    fun filterMealsByIngredient(ingredient: String): List<MealSummary> {
        val json = getFromTheMealDb("/filter.php?i=${Uri.encode(ingredient)}")
        val root = JSONObject(json)
        val mealsArray: JSONArray? = root.optJSONArray("meals")
        if (mealsArray == null) return emptyList()

        val list = ArrayList<MealSummary>(mealsArray.length())
        for (i in 0 until mealsArray.length()) {
            val obj = mealsArray.getJSONObject(i)
            list.add(
                MealSummary(
                    idMeal = obj.optString("idMeal"),
                    strMeal = obj.optString("strMeal"),
                    strMealThumb = obj.optString("strMealThumb").takeIf { it.isNotBlank() }
                )
            )
        }
        return list
    }

    fun lookupMealById(idMeal: String): MealEntity? {
        val json = getFromTheMealDb("/lookup.php?i=${Uri.encode(idMeal)}")
        return parseMealsFromSearchOrLookup(json).firstOrNull()
    }

    fun downloadSeedMealsText(url: String): String = HttpClient.getString(url)

    private fun getFromTheMealDb(pathAndQuery: String): String {
        var lastFailure: Throwable? = null

        for (baseUrl in baseUrls) {
            try {
                return HttpClient.getString(baseUrl + pathAndQuery)
            } catch (error: Throwable) {
                lastFailure = error
                if (error !is UnknownHostException) {
                    throw error
                }
            }
        }

        throw lastFailure ?: UnknownHostException("Unable to resolve TheMealDB host")
    }

    private fun parseMealsFromSearchOrLookup(json: String): List<MealEntity> {
        val root = JSONObject(json)
        val mealsArray: JSONArray? = root.optJSONArray("meals")
        if (mealsArray == null) return emptyList()

        val list = ArrayList<MealEntity>(mealsArray.length())
        for (i in 0 until mealsArray.length()) {
            val obj = mealsArray.getJSONObject(i)
            list.add(MealJsonParser.fromTheMealDbJson(obj))
        }
        return list
    }
}
