package com.example.recetandroid.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_meals")

data class FavoriteMealEntity(
    @PrimaryKey val idMeal: String,
    val name: String,
    val thumb: String?
)
