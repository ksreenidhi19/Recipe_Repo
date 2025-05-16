package com.example.recipeapp.ui.search.model

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.recipeapp.R
import com.google.gson.Gson

class SearchActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_search)
        val recipe = intent.getStringExtra("RECIPE_JSON")
        // Handle the recipe data here
        val recipeData = Gson().fromJson(recipe, Results::class.java)
    }
}