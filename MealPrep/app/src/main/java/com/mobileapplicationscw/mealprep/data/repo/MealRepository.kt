package com.mobileapplicationscw.mealprep.data.repo

import android.os.Handler
import android.os.Looper
import com.mobileapplicationscw.mealprep.data.db.MealDao
import com.mobileapplicationscw.mealprep.data.db.MealEntity
import com.mobileapplicationscw.mealprep.data.network.TheMealDbApi
import java.security.MessageDigest
import java.util.concurrent.Executors

class MealRepository(
    private val mealDao: MealDao,
    private val api: TheMealDbApi
) {
    private val io = Executors.newSingleThreadExecutor()
    private val main = Handler(Looper.getMainLooper())

    fun getMealCount(onResult: (Result<Int>) -> Unit) {
        io.execute {
            runCatching { mealDao.countMeals() }
                .also { result -> main.post { onResult(result) } }
        }
    }

    fun searchMealsInDb(query: String, onResult: (Result<List<MealEntity>>) -> Unit) {
        io.execute {
            runCatching {
                if (query.isBlank()) mealDao.getAllMeals() else mealDao.searchMeals(query)
            }.also { result -> main.post { onResult(result) } }
        }
    }

    fun saveMealsToDb(meals: List<MealEntity>, onResult: (Result<Int>) -> Unit) {
        io.execute {
            runCatching {
                mealDao.insertMeals(meals)
                meals.size
            }.also { result -> main.post { onResult(result) } }
        }
    }

    fun fetchMealsByIngredient(ingredient: String, maxMeals: Int = 10, onResult: (Result<List<MealEntity>>) -> Unit) {
        io.execute {
            val result = runCatching {
                val summaries = api.filterMealsByIngredient(ingredient).take(maxMeals)
                summaries.mapNotNull { api.lookupMealById(it.idMeal) }
            }
            main.post { onResult(result) }
        }
    }

    fun fetchMealsByNameFromWeb(query: String, maxMeals: Int = 10, onResult: (Result<List<MealEntity>>) -> Unit) {
        io.execute {
            val result = runCatching { api.searchMealsByNameSubstring(query).take(maxMeals) }
            main.post { onResult(result) }
        }
    }

    fun importSeedMeals(onResult: (Result<Int>) -> Unit) {
        io.execute {
            val result = runCatching {
                val seedUrl = "https://ddracopo.github.io/DOCUM/courses/5cosc023w/meals.txt"
                val text = runCatching { api.downloadSeedMealsText(seedUrl) }.getOrNull()
                val meals = SeedMealsParser.parse(text) ?: SeedMealsParser.fallbackMeals()
                mealDao.insertMeals(meals)
                meals.size
            }
            main.post { onResult(result) }
        }
    }

    private object SeedMealsParser {
        fun parse(text: String?): List<MealEntity>? {
            if (text.isNullOrBlank()) return null
            val tokenizer = LenientTokenizer(text)
            val meals = ArrayList<MealEntity>()
            var current = LinkedHashMap<String, String?>()

            fun normalizeKey(raw: String): String = raw.filterNot { it.isWhitespace() }

            fun normalizeMaybeUrl(raw: String?): String? {
                val v = raw?.trim()?.takeIf { it.isNotBlank() && it != "null" } ?: return null
                // URLs in the seed file sometimes include line breaks/spaces.
                return v.filterNot { it.isWhitespace() }
            }

            fun valueOrNull(map: Map<String, String?>, key: String): String? {
                return map[key]?.trim()?.takeIf { it.isNotBlank() && it != "null" }
            }

            fun instructions(map: Map<String, String?>): String? {
                return valueOrNull(map, "Instructions")
                    ?: valueOrNull(map, "Instuctions")
                    ?: valueOrNull(map, "Intructions")
            }

            fun flush() {
                if (current.isEmpty()) return
                val mealName = valueOrNull(current, "Meal").orEmpty()
                if (mealName.isBlank()) {
                    current = LinkedHashMap()
                    return
                }

                val id = valueOrNull(current, "idMeal") ?: stableIdFor(mealName)

                meals.add(
                    MealEntity(
                        idMeal = id,
                        strMeal = mealName,
                        strDrinkAlternate = valueOrNull(current, "DrinkAlternate"),
                        strCategory = valueOrNull(current, "Category"),
                        strArea = valueOrNull(current, "Area"),
                        strInstructions = instructions(current),
                        strTags = valueOrNull(current, "Tags"),
                        strYoutube = normalizeMaybeUrl(valueOrNull(current, "Youtube")),
                        strMealThumb = normalizeMaybeUrl(valueOrNull(current, "MealThumb")),

                        strIngredient1 = valueOrNull(current, "Ingredient1"),
                        strIngredient2 = valueOrNull(current, "Ingredient2"),
                        strIngredient3 = valueOrNull(current, "Ingredient3"),
                        strIngredient4 = valueOrNull(current, "Ingredient4"),
                        strIngredient5 = valueOrNull(current, "Ingredient5"),
                        strIngredient6 = valueOrNull(current, "Ingredient6"),
                        strIngredient7 = valueOrNull(current, "Ingredient7"),
                        strIngredient8 = valueOrNull(current, "Ingredient8"),
                        strIngredient9 = valueOrNull(current, "Ingredient9"),
                        strIngredient10 = valueOrNull(current, "Ingredient10"),
                        strIngredient11 = valueOrNull(current, "Ingredient11"),
                        strIngredient12 = valueOrNull(current, "Ingredient12"),
                        strIngredient13 = valueOrNull(current, "Ingredient13"),
                        strIngredient14 = valueOrNull(current, "Ingredient14"),
                        strIngredient15 = valueOrNull(current, "Ingredient15"),
                        strIngredient16 = valueOrNull(current, "Ingredient16"),
                        strIngredient17 = valueOrNull(current, "Ingredient17"),
                        strIngredient18 = valueOrNull(current, "Ingredient18"),
                        strIngredient19 = valueOrNull(current, "Ingredient19"),
                        strIngredient20 = valueOrNull(current, "Ingredient20"),

                        strMeasure1 = valueOrNull(current, "Measure1"),
                        strMeasure2 = valueOrNull(current, "Measure2"),
                        strMeasure3 = valueOrNull(current, "Measure3"),
                        strMeasure4 = valueOrNull(current, "Measure4"),
                        strMeasure5 = valueOrNull(current, "Measure5"),
                        strMeasure6 = valueOrNull(current, "Measure6"),
                        strMeasure7 = valueOrNull(current, "Measure7"),
                        strMeasure8 = valueOrNull(current, "Measure8"),
                        strMeasure9 = valueOrNull(current, "Measure9"),
                        strMeasure10 = valueOrNull(current, "Measure10"),
                        strMeasure11 = valueOrNull(current, "Measure11"),
                        strMeasure12 = valueOrNull(current, "Measure12"),
                        strMeasure13 = valueOrNull(current, "Measure13"),
                        strMeasure14 = valueOrNull(current, "Measure14"),
                        strMeasure15 = valueOrNull(current, "Measure15"),
                        strMeasure16 = valueOrNull(current, "Measure16"),
                        strMeasure17 = valueOrNull(current, "Measure17"),
                        strMeasure18 = valueOrNull(current, "Measure18"),
                        strMeasure19 = valueOrNull(current, "Measure19"),
                        strMeasure20 = valueOrNull(current, "Measure20")
                    )
                )

                current = LinkedHashMap()
            }

            while (true) {
                val token = tokenizer.nextKeyValue() ?: break
                val (rawKey, rawValue) = token
                val key = normalizeKey(rawKey)

                if (key == "Meal" && current.isNotEmpty()) {
                    flush()
                }
                current[key] = rawValue
            }
            flush()

            return meals.takeIf { it.isNotEmpty() }
        }

        private class LenientTokenizer(private val input: String) {
            private var i: Int = 0
            private val n: Int = input.length

            fun nextKeyValue(): Pair<String, String?>? {
                skipWhitespaceAndCommas()
                if (i >= n) return null

                val key = readKey() ?: return null
                skipWhitespace()
                if (i >= n || input[i] != ':') {
                    // Can't parse further.
                    return null
                }
                i++
                skipWhitespace()
                val value = readValue()
                return key to value
            }

            private fun readKey(): String? {
                skipWhitespaceAndCommas()
                if (i >= n) return null
                return if (input[i] == '"') {
                    readQuotedString()
                } else {
                    // Unexpected, but try reading until ':'
                    val start = i
                    while (i < n && input[i] != ':' && input[i] != '\n' && input[i] != '\r') i++
                    input.substring(start, i).trim().takeIf { it.isNotBlank() }
                }
            }

            private fun readValue(): String? {
                if (i >= n) return null
                return when (input[i]) {
                    '"' -> readQuotedString()
                    else -> readLiteral()
                }
            }

            private fun readLiteral(): String? {
                val start = i
                while (i < n) {
                    val c = input[i]
                    if (c == ',' || c == '\n' || c == '\r') break
                    i++
                }
                val raw = input.substring(start, i).trim()
                return when {
                    raw.isBlank() -> null
                    raw.equals("null", ignoreCase = true) -> null
                    else -> raw
                }
            }

            private fun readQuotedString(): String {
                // input[i] == '"'
                i++
                val sb = StringBuilder()
                while (i < n) {
                    val c = input[i]
                    when (c) {
                        '"' -> {
                            i++
                            return sb.toString()
                        }
                        '\\' -> {
                            if (i + 1 < n) {
                                val next = input[i + 1]
                                when (next) {
                                    'n' -> sb.append('\n')
                                    'r' -> sb.append('\r')
                                    't' -> sb.append('\t')
                                    '"' -> sb.append('"')
                                    '\\' -> sb.append('\\')
                                    else -> sb.append(next)
                                }
                                i += 2
                            } else {
                                i++
                            }
                        }
                        else -> {
                            // Allow literal newlines inside the quoted value/key
                            sb.append(c)
                            i++
                        }
                    }
                }
                return sb.toString()
            }

            private fun skipWhitespace() {
                while (i < n && input[i].isWhitespace()) i++
            }

            private fun skipWhitespaceAndCommas() {
                while (i < n) {
                    val c = input[i]
                    if (c.isWhitespace() || c == ',') {
                        i++
                        continue
                    }
                    break
                }
            }
        }

        fun fallbackMeals(): List<MealEntity> {
            // Minimal fallback (in case the seed URL changes). You can replace/extend this with the provided meals.txt content.
            return listOf(
                MealEntity(
                    idMeal = stableIdFor("Brown Stew Chicken"),
                    strMeal = "Brown Stew Chicken",
                    strDrinkAlternate = null,
                    strCategory = "Chicken",
                    strArea = "Jamaican",
                    strInstructions = "Squeeze lime over chicken and rub well...",
                    strTags = "Stew",
                    strYoutube = "https://www.youtube.com/watch?v=gFBfkNnXas",
                    strMealThumb = null,
                    strIngredient1 = "Chicken",
                    strIngredient2 = "Tomato",
                    strIngredient3 = "Onions",
                    strIngredient4 = "Garlic Clove",
                    strIngredient5 = "Red Pepper",
                    strIngredient6 = "Carrots",
                    strIngredient7 = "Lime",
                    strIngredient8 = "Thyme",
                    strIngredient9 = "Allspice",
                    strIngredient10 = "Soy Sauce",
                    strIngredient11 = "Cornstarch",
                    strIngredient12 = "Coconut Milk",
                    strIngredient13 = "Vegetable Oil",
                    strIngredient14 = null,
                    strIngredient15 = null,
                    strIngredient16 = null,
                    strIngredient17 = null,
                    strIngredient18 = null,
                    strIngredient19 = null,
                    strIngredient20 = null,
                    strMeasure1 = "1 whole",
                    strMeasure2 = "1 chopped",
                    strMeasure3 = "2 chopped",
                    strMeasure4 = "2",
                    strMeasure5 = "1 chopped",
                    strMeasure6 = "1 chopped",
                    strMeasure7 = "1",
                    strMeasure8 = "2 tsp",
                    strMeasure9 = "1 tsp",
                    strMeasure10 = "2 tbs",
                    strMeasure11 = "2 tsp",
                    strMeasure12 = "2 cups",
                    strMeasure13 = "1 tbs",
                    strMeasure14 = null,
                    strMeasure15 = null,
                    strMeasure16 = null,
                    strMeasure17 = null,
                    strMeasure18 = null,
                    strMeasure19 = null,
                    strMeasure20 = null
                )
            )
        }

        private fun stableIdFor(seed: String): String {
            val md = MessageDigest.getInstance("SHA-256")
            val bytes = md.digest(seed.toByteArray(Charsets.UTF_8))
            return bytes.take(8).joinToString("") { b -> "%02x".format(b) }
        }
    }
}
