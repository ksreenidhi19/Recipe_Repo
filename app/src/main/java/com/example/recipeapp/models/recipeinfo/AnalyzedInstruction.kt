package com.example.recipeapp.models.recipeinfo

data class AnalyzedInstruction(
    val name: String,
    val steps: List<Step>,
)
