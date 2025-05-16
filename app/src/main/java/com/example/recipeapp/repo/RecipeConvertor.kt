package com.example.recipeapp.repo

import androidx.room.TypeConverter
import com.example.recipeapp.models.recipeinfo.Recipe

import com.google.gson.Gson

class RecipeConverter {
    @TypeConverter
    fun fromRecipe(recipe: Recipe): String {
        return Gson().toJson(recipe)
    }

    @TypeConverter
    fun toRecipe(recipeString: String): Recipe {
        return Gson().fromJson(recipeString, Recipe::class.java)
    }
}
