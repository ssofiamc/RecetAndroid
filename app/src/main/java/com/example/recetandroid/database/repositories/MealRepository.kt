package com.example.recetandroid.database.repositories

import com.example.recetandroid.services.models.Meal
import com.example.recetandroid.database.dao.FavoriteMealDAO
import com.example.recetandroid.database.entities.FavoriteMealEntity
import com.example.recetandroid.services.endpoints.MealApiService

class MealRepository (private val api: MealApiService, private val dao: FavoriteMealDAO) {
    suspend fun getRandomMeal() = api.getRandomMeal().meals?.first()

    suspend fun getMealDetailById (id: String) = api.getMealById(id).meals?.first()

    suspend fun getMealDetailByName(name: String) = api.getMealByName(name).meals?.first()

    fun getFavorites () = dao.getFavorites()

    fun saveFavorite (meal: Meal) {
        dao.insertFavorite(
            FavoriteMealEntity(
                idMeal = meal.idMeal,
                name = meal.strMeal,
                thumb = meal.strMealThumb
            )
        )
    }

    suspend fun removeFavorite (entity: FavoriteMealEntity) {
        dao.deleteFavorite(entity)
    }
}