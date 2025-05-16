package com.example.recipeapp.models.recipeinfo

data class Step(
    val number: Long,
    val step: String,
    val ingredients: List<Ingredient>,
    val equipment: List<Equipment>,
    val length: Length?,
)
