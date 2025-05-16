// SearchViewModel.kt
package com.example.recipeapp.ui.search

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipeapp.responses.RandomRecipesResponse
import com.example.recipeapp.responses.SearchRecipeRespons
import com.example.recipeapp.services.RetrofitClient
import com.example.recipeapp.services.SpoonacularService
import com.example.recipeapp.utils.Resource
import kotlinx.coroutines.launch

class SearchViewModel() : ViewModel() {

    private val _searchResults = MutableLiveData<Resource<SearchRecipeRespons>>()
    val searchResults: LiveData<Resource<SearchRecipeRespons>> get() = _searchResults
    private val apiService: SpoonacularService = RetrofitClient.api
    private val _randomRecipes = MutableLiveData<Resource<RandomRecipesResponse>>()
    val randomRecipes: LiveData<Resource<RandomRecipesResponse>> get() = _randomRecipes

    fun searchRecipes(query: String, sort: String, apiKey: String) {
        _searchResults.postValue(Resource.Loading())

        viewModelScope.launch {
            try {
                val response = apiService.searchComplexRecipes(
                    query = query.lowercase().replace(" ", "").toString(),
                    sort = sort.lowercase(),
                    apiKey = apiKey
                )
                if (response.isSuccessful) {
                    Log.d("SearchViewModel", "Response: ${response.body()}")
                    _searchResults.postValue(Resource.Success(response.body()!!))
                } else {
                    Log.e("SearchViewModel", "Error: ${response.message()}")
                    _searchResults.postValue(Resource.Error("Error: ${response.message()}"))
                }
            } catch (e: Exception) {
                Log.e("SearchViewModel", "Exception: ${e.message}")
                _searchResults.postValue(Resource.Error("Error: ${e.message}"))
            }
        }
    }

    fun getRecipesById(id: Int, apiKey: String){
        _randomRecipes.postValue(Resource.Loading())
        viewModelScope.launch {
            try {
                val response = apiService.getRecipesById(
                    id = id,
                    apiKey = apiKey
                    )
                if (response.isSuccessful) {
                    Log.d("SearchViewModel", "Response: ${response.body()}")
                    _randomRecipes.postValue(Resource.Success(response.body()!!))
                } else {
                    Log.e("SearchViewModel", "Error: ${response.message()}")
                    _randomRecipes.postValue(Resource.Error("Error: ${response.message()}"))
                }
            } catch (e: Exception) {
                Log.e("SearchViewModel", "Exception: ${e.message}")
                _randomRecipes.postValue(Resource.Error("Error: ${e.message}"))
            }
                }
    }
}