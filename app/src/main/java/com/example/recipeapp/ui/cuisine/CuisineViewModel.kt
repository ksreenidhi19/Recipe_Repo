package com.example.recipeapp.ui.cuisine

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.recipeapp.models.recipeinfo.Cuisine


class CuisineViewModel : ViewModel() {
    private val _cuisines = MutableLiveData<List<Cuisine>>()
    val cuisines: LiveData<List<Cuisine>> get() = _cuisines

    private val _selectedCuisines = MutableLiveData<String>("") // Initialize with empty set
    val selectedCuisines: LiveData<String> get() = _selectedCuisines

    init {
        loadCuisines()
    }

    private fun loadCuisines() {
        val cuisineList = listOf(
            "African", "Asian", "American", "British", "Cajun",
            "Caribbean", "Chinese", "Eastern European", "European",
            "French", "German", "Greek", "Indian", "Irish", "Italian",
            "Japanese", "Jewish", "Korean", "Latin American",
            "Mediterranean", "Mexican", "Middle Eastern", "Nordic",
            "Southern", "Spanish", "Thai", "Vietnamese"
        ).map { Cuisine(it) }

        _cuisines.value = cuisineList
        _selectedCuisines.value = "" // Explicitly initialize
    }

    fun updateSelection(cuisine: Cuisine, isSelected: Boolean) {
        val currentSelected = _selectedCuisines.value?.toString() ?: ""
        _selectedCuisines.value = currentSelected
    }
}