package com.example.recetandroid.services.endpoints

import com.example.recetandroid.services.models.MealResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface MealApiService {
    @GET ("random.php")
    suspend fun getRandomMeal(): MealResponse

    @GET ("search.php")
    suspend fun getMealByName(@Query("s") name: String): MealResponse

    @GET ("lookup.php")
    suspend fun getMealById(@Query("i") id: String): MealResponse
}