package com.example.recipeapp.ui.adapters

import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.recipeapp.ui.favorite.FavoriteViewModel
import com.example.recipeapp.models.recipeinfo.Recipe
import com.example.recipeapp.R
import com.example.recipeapp.databinding.ItemRecipeBinding
import com.example.recipeapp.ui.ItemActivity
import com.example.recipeapp.ui.favorite.FavoriteRecipe
import com.google.firebase.auth.FirebaseAuth
import com.google.gson.Gson


class HomeItemAdapter(
    private var recipes: List<Recipe>,
    private val favoriteViewModel: FavoriteViewModel
) : RecyclerView.Adapter<HomeItemAdapter.ViewHolder>() {


    inner class ViewHolder(private val binding: ItemRecipeBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(recipe: Recipe) {
            // Set the recipe title
            binding.setFoodTitle.text = buildString {
                append(recipe.title)
            }
            binding.preparationTime.text = buildString {
                append(recipe.readyInMinutes)
                append(" min")
            }
            binding.setCuisine.text = buildString {
                append(recipe.cuisines.firstOrNull() ?: "Unknown Cuisine")
            }

            // Load the recipe image using Glide
            Glide.with(binding.setFoodImage.context)
                .load(recipe.image)
                .placeholder(R.drawable.dishlogo) // Add a placeholder image
                .into(binding.setFoodImage)

            // Set click listener for the card
            binding.foodcard.setOnClickListener {
                onItemClick(recipe)
            }

            val userEmail = getCurrentUserEmail()
            favoriteViewModel.isFavorite(userEmail, recipe.id.toInt()) { isFavorite ->
                binding.favoriteButton.setImageResource(
                    if (isFavorite) R.drawable.ic_favorite else R.drawable.ic_favorite_border
                )
            }

            // Set click listener for the favorite button
            binding.favoriteButton.setOnClickListener {
                favoriteViewModel.isFavorite(userEmail, recipe.id.toInt()) { isFavorite ->
                    val favorite = FavoriteRecipe(
                        recipeId = recipe.id.toInt(),
                        userEmail = userEmail,
                        recipe = recipe
                    )

                    if (isFavorite) {
                        favoriteViewModel.removeFavorite(favorite)
                        binding.favoriteButton.setImageResource(R.drawable.ic_favorite_border)
                    } else {
                        favoriteViewModel.addFavorite(favorite)
                        binding.favoriteButton.setImageResource(R.drawable.ic_favorite)
                    }
                }
            }
        }

        // Retrieve the logged-in user's email
        private fun getCurrentUserEmail(): String {
            val user = FirebaseAuth.getInstance().currentUser
            return user?.email ?: ""
        }

        fun onItemClick(recipe: Recipe){
            val gson = Gson()
            val recipeJson = gson.toJson(recipe)
            val intent = Intent(binding.root.context , ItemActivity::class.java)
            intent.putExtra("RECIPE_JSON", recipeJson)
            binding.root.context.startActivity(intent)
            Log.d("HomeItemAdapter", "Recipe clicked: $recipe")
        }
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding =
            ItemRecipeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(recipes[position])
    }

    override fun getItemCount(): Int = recipes.size

    fun updateRecipes(newRecipes: List<Recipe>) {
        Log.d("HomeItemAdapter", "Updating with ${newRecipes.size} recipes")
        recipes = newRecipes
        notifyDataSetChanged()
    }
}