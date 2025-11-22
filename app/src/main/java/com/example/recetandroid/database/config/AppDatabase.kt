package com.example.recetandroid.database.config

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.recetandroid.database.dao.FavoriteMealDAO
import com.example.recetandroid.database.entities.FavoriteMealEntity

@Database (
    entities = [FavoriteMealEntity::class],
    version = 1
)

abstract class AppDatabase: RoomDatabase() {
    abstract fun favoriteMealDao(): FavoriteMealDAO
}