package com.example.recipeapp.repo

import androidx.lifecycle.LiveData
import androidx.room.*
import androidx.room.Dao

import com.example.recipeapp.ui.favorite.FavoriteRecipe

@Dao
interface FavoriteDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavorite(favorite: FavoriteRecipe)

    @Delete
    suspend fun removeFavorite(favorite: FavoriteRecipe)

    @Query("SELECT * FROM favorite_recipes WHERE userEmail = :userEmail")
    fun getFavoritesByUser(userEmail: String): LiveData<List<FavoriteRecipe>>

    @Query("SELECT EXISTS(SELECT 1 FROM favorite_recipes WHERE userEmail = :userEmail AND recipeId = :recipeId LIMIT 1)")
    suspend fun isFavorite(userEmail: String, recipeId: Int): Boolean
}
