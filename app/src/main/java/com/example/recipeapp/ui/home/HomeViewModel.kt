package com.example.recipeapp.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch


import android.util.Log

import com.example.recipeapp.models.recipeinfo.Recipe
import com.example.recipeapp.services.RetrofitClient
import com.example.recipeapp.services.SpoonacularService

class HomeViewModel : ViewModel() {

    private val _recipes = MutableLiveData<List<Recipe>?>()
    val recipes: LiveData<List<Recipe>> get() = _recipes as LiveData<List<Recipe>>

    private val spoonacularService: SpoonacularService = RetrofitClient.api

    fun fetchRandomRecipes(apiKey: String) {
        viewModelScope.launch {
            try {
                val response = spoonacularService.getRandomRecipes(apiKey)
                if (response.isSuccessful) {
                    val responseBody = response.body()
                    if (responseBody != null) {
                        Log.d("HomeViewModel", "Fetched recipes: ${responseBody.recipes?.size}")
                        _recipes.value = responseBody.recipes
                        Log.d("HomeViewModel", "Recipes: ${_recipes.value}")
                    } else {
                        Log.e("HomeViewModel", "Response body is null")
                    }
                } else {
                    Log.e("HomeViewModel", "Error: ${response.code()} ${response.message()}")
                }
            } catch (e: Exception) {
                Log.e("HomeViewModel", "Exception: ${e.message}")
                e.printStackTrace()
            }
        }
    }


}
