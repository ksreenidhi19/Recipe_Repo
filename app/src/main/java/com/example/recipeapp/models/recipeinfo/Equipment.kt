package com.example.recipeapp.models.recipeinfo

data class Equipment(
    val id: Long,
    val name: String,
    val localizedName: String,
    val image: String,
    val temperature: Temperature?,
)