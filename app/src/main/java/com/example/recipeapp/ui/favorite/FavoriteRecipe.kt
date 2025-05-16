package com.example.recipeapp.ui.favorite

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.recipeapp.models.recipeinfo.Recipe

@Entity(tableName = "favorite_recipes")
data class FavoriteRecipe(
    @PrimaryKey val recipeId: Int, // Unique identifier for the recipe
    val userEmail: String,        // Email of the user
    val recipe:Recipe   // Recipe preparation time
)