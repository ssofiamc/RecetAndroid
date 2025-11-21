package com.example.recetandroid.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.OnConflictStrategy
import kotlinx.coroutines.flow.Flow
import com.example.recetandroid.database.entities.FavoriteMealEntity

@Dao
interface FavoriteMealDAO {
    @Query("SELECT * FROM favorite_meals")
    fun getFavorites(): Flow<List<FavoriteMealEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(Meal: FavoriteMealEntity)

    @Delete
    suspend fun deleteFavorite(Meal: FavoriteMealEntity)

}