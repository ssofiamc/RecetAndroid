package com.example.recetandroid.services.driversadapters

import com.example.recetandroid.services.endpoints.MealApiService
import com.example.recetandroid.services.models.Meal

class MealsDriverAdapter {
    private val mealsServices: MealApiService
    init {
        mealsServices = MealApiService()
    }

    fun queryProducts (
        load: (data: List<Meal>) -> Unit,
        catchError: (errorMessage: String) -> Unit
    ) {
        mealsServices.getRandomMeal(
            success = {load(it)},
            error = {
                catchError(it)
    }
        )
    }
    )


}