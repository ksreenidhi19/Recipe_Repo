package com.example.recipeapp.ui.cuisine

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipeapp.models.recipeinfo.Recipe
import com.example.recipeapp.services.RetrofitClient
import com.example.recipeapp.services.SpoonacularService
import kotlinx.coroutines.launch

// SelectedCuisineViewModel.kt
class SelectedCuisineViewModel() : ViewModel() {

    private val _recipes = MutableLiveData<List<Recipe>?>()
    val recipes: LiveData<List<Recipe>> get() = _recipes as LiveData<List<Recipe>>

    private val spoonacularService: SpoonacularService = RetrofitClient.api

    fun fetchRandomRecipes(apiKey: String,selectedCuisines: String) {
        viewModelScope.launch {
            try {
                Log.d("SelectedCuisineViewModel", "Fetching recipes for cuisine: $selectedCuisines")
                val response = spoonacularService.searchRecipes(apiKey = apiKey,
                    cuisine = selectedCuisines)
                if (response.isSuccessful) {
                    val responseBody = response.body()
                    if (responseBody != null) {
                        Log.d("SelectedCuisineViewModel", "Fetched recipes: ${responseBody.recipes?.size}")
                        _recipes.value = responseBody.recipes
                        Log.d("SelectedCuisineViewModel", "Recipes: ${_recipes.value}")
                    } else {
                        Log.e("SelectedCuisineViewModel", "Response body is null")
                    }
                } else {
                    Log.e("SelectedCuisineViewModel", "Error: ${response.code()} ${response.message()}")
                }
            } catch (e: Exception) {
                Log.e("SelectedCuisineViewModel", "Exception: ${e.message}")
                e.printStackTrace()
            }
        }
    }
}