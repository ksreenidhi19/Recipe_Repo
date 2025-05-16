package com.example.recipeapp.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.recipeapp.R
import com.example.recipeapp.databinding.ActivityItemBinding
import com.example.recipeapp.models.recipeinfo.Recipe
import com.google.gson.Gson
import androidx.core.net.toUri
import com.bumptech.glide.Glide

class ItemActivity : AppCompatActivity() {
    private lateinit var binding: ActivityItemBinding
    private lateinit var recipe: Recipe

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityItemBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Safely parse the recipe
        val record = intent.getStringExtra("RECIPE_JSON") ?: run {
            finish() // Close activity if no data
            return
        }

        recipe = Gson().fromJson(record, Recipe::class.java).apply {
            // Ensure collections are never null
            extendedIngredients = extendedIngredients ?: emptyList()
        }

        setupUI()
    }

    private fun setupUI() {
        binding.recipeTitle.text = recipe.title
        Glide.with(binding.recipeImage)
            .load(recipe.image)
            .into(binding.recipeImage)

        binding.toolbar.title = recipe.title

        // Safe handling of nullable numbers
        binding.cookingTimeText.text = "${recipe.readyInMinutes ?: 0} mins"
        binding.servingsText.text = "${recipe.servings ?: 1} servings"

        binding.viewSourceButton.setOnClickListener {
            recipe.sourceUrl?.let { url ->
                try {
                    startActivity(Intent(Intent.ACTION_VIEW, url.toUri()))
                } catch (e: Exception) {
                    // Handle invalid URL
                }
            }
        }

        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        // Safe ingredients list
        binding.ingredientsList.text = recipe.extendedIngredients
            .mapIndexed { index, ingredient ->
                "${index + 1}. ${ingredient.original}"
            }.joinToString("\n")
    }
}