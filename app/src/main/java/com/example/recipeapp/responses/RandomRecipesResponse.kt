package com.example.recipeapp.responses

import com.example.recipeapp.models.recipeinfo.Recipe

data class RandomRecipesResponse (
    val recipes: List<Recipe>? = null
)