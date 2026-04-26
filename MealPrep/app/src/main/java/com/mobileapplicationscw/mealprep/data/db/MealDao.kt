package com.mobileapplicationscw.mealprep.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface MealDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertMeals(meals: List<MealEntity>)

    @Query("SELECT COUNT(*) FROM meals")
    fun countMeals(): Int

    @Query("DELETE FROM meals")
    fun clearAll()

    @Query(
        """
        SELECT * FROM meals
        WHERE (
            LOWER(strMeal) LIKE '%' || LOWER(:q) || '%'
            OR LOWER(IFNULL(strIngredient1,'')) LIKE '%' || LOWER(:q) || '%'
            OR LOWER(IFNULL(strIngredient2,'')) LIKE '%' || LOWER(:q) || '%'
            OR LOWER(IFNULL(strIngredient3,'')) LIKE '%' || LOWER(:q) || '%'
            OR LOWER(IFNULL(strIngredient4,'')) LIKE '%' || LOWER(:q) || '%'
            OR LOWER(IFNULL(strIngredient5,'')) LIKE '%' || LOWER(:q) || '%'
            OR LOWER(IFNULL(strIngredient6,'')) LIKE '%' || LOWER(:q) || '%'
            OR LOWER(IFNULL(strIngredient7,'')) LIKE '%' || LOWER(:q) || '%'
            OR LOWER(IFNULL(strIngredient8,'')) LIKE '%' || LOWER(:q) || '%'
            OR LOWER(IFNULL(strIngredient9,'')) LIKE '%' || LOWER(:q) || '%'
            OR LOWER(IFNULL(strIngredient10,'')) LIKE '%' || LOWER(:q) || '%'
            OR LOWER(IFNULL(strIngredient11,'')) LIKE '%' || LOWER(:q) || '%'
            OR LOWER(IFNULL(strIngredient12,'')) LIKE '%' || LOWER(:q) || '%'
            OR LOWER(IFNULL(strIngredient13,'')) LIKE '%' || LOWER(:q) || '%'
            OR LOWER(IFNULL(strIngredient14,'')) LIKE '%' || LOWER(:q) || '%'
            OR LOWER(IFNULL(strIngredient15,'')) LIKE '%' || LOWER(:q) || '%'
            OR LOWER(IFNULL(strIngredient16,'')) LIKE '%' || LOWER(:q) || '%'
            OR LOWER(IFNULL(strIngredient17,'')) LIKE '%' || LOWER(:q) || '%'
            OR LOWER(IFNULL(strIngredient18,'')) LIKE '%' || LOWER(:q) || '%'
            OR LOWER(IFNULL(strIngredient19,'')) LIKE '%' || LOWER(:q) || '%'
            OR LOWER(IFNULL(strIngredient20,'')) LIKE '%' || LOWER(:q) || '%'
        )
        ORDER BY strMeal ASC
        """
    )
    fun searchMeals(q: String): List<MealEntity>

    @Query("SELECT * FROM meals ORDER BY strMeal ASC")
    fun getAllMeals(): List<MealEntity>
}
