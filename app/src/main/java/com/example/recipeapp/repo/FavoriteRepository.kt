package com.example.recipeapp.repo

import androidx.lifecycle.LiveData
import com.example.recipeapp.ui.favorite.FavoriteRecipe
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class FavoriteRepository(private val favoriteDao: FavoriteDao) {

    suspend fun addFavorite(favorite: FavoriteRecipe) {
        try {
            withContext(Dispatchers.IO) {
                favoriteDao.addFavorite(favorite)
            }
        } catch (e: Exception) {
            // Log the exception or handle it based on your app's needs
            e.printStackTrace()
        }
    }

    suspend fun removeFavorite(favorite: FavoriteRecipe) {
        try {
            withContext(Dispatchers.IO) {
                favoriteDao.removeFavorite(favorite)
            }
        } catch (e: Exception) {
            // Log the exception or handle it based on your app's needs
            e.printStackTrace()
        }
    }

    fun getFavoritesByUser(userEmail: String): LiveData<List<FavoriteRecipe>> {
        return favoriteDao.getFavoritesByUser(userEmail)
    }

    suspend fun isFavorite(userEmail: String, recipeId: Int): Boolean {
        return try {
            withContext(Dispatchers.IO) {
                favoriteDao.isFavorite(userEmail, recipeId)
            }
        } catch (e: Exception) {
            // Log the exception or handle it based on your app's needs
            e.printStackTrace()
            false // Return a default value in case of failure
        }
    }
}
