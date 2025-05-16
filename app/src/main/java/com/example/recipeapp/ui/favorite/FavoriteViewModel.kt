package com.example.recipeapp.ui.favorite

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipeapp.repo.FavoriteRepository
import kotlinx.coroutines.launch

class FavoriteViewModel(private val repository: FavoriteRepository) : ViewModel() {

    private val _favorites = MutableLiveData<List<FavoriteRecipe>>()
    val favorites: LiveData<List<FavoriteRecipe>> get() = _favorites

    fun loadFavorites(userEmail: String) {
        viewModelScope.launch {
            try {
                _favorites.postValue(repository.getFavoritesByUser(userEmail).value)
            } catch (e: Exception) {
                Log.e("FavoriteViewModel", "Error loading favorites", e)
            }
        }
    }

    fun getFavoritesByUser(userEmail: String): LiveData<List<FavoriteRecipe>> {
        return repository.getFavoritesByUser(userEmail)
    }

    fun addFavorite(favorite: FavoriteRecipe) {
        viewModelScope.launch {
            repository.addFavorite(favorite)
        }
    }

    fun removeFavorite(favorite: FavoriteRecipe) {
        viewModelScope.launch {
            repository.removeFavorite(favorite)
        }
    }

    fun isFavorite(userEmail: String, recipeId: Int, callback: (Boolean) -> Unit) {
        viewModelScope.launch {
            try {
                callback(repository.isFavorite(userEmail, recipeId))
            } catch (e: Exception) {
                Log.e("FavoriteViewModel", "Error checking favorite", e)
                callback(false)
            }
        }
    }
}
