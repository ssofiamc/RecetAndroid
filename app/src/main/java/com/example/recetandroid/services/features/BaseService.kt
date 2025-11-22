package com.example.recetandroid.services.features

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

abstract class BaseService {
    private val domain: String = "https://www.themealdb.com/api/json/v1/1/random.php"

    fun getRetrofit(): Retrofit {
        return Retrofit
            .Builder()
            .baseUrl(domain)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
}