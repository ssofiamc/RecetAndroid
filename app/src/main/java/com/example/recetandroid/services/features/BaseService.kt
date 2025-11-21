package com.example.recetandroid.services.features

abstract class BaseService {
    private val domain: String = "https://www.themealdb.com/api/json/v1/1/random.php"

    fun getRetrofit(): Retrofit {
        return Retrofit
            .Builder()
            .base
    }
}