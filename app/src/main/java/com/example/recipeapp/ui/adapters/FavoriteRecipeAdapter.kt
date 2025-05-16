package com.example.recipeapp.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.recipeapp.R
import com.example.recipeapp.databinding.ItemRecipeBinding
import com.example.recipeapp.ui.favorite.FavoriteRecipe

class FavoriteRecipeAdapter(
    private var favoriteRecipes: List<FavoriteRecipe> = listOf(),
    private val onItemClick: (FavoriteRecipe) -> Unit,
    private val onItemRemoved: (FavoriteRecipe) -> Unit // Callback for item removal
) : RecyclerView.Adapter<FavoriteRecipeAdapter.ViewHolder>() {

    inner class ViewHolder(private val binding: ItemRecipeBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(favoriteRecipe: FavoriteRecipe) {
            // Set the favorite recipe title
            binding.setFoodTitle.text = favoriteRecipe.recipe.title

            // Load the recipe image using Glide
            Glide.with(binding.setFoodImage.context)
                .load(favoriteRecipe.recipe.image)
                .placeholder(R.drawable.dishlogo) // Add a placeholder image
                .into(binding.setFoodImage)

            binding.preparationTime.text = buildString {
                append(favoriteRecipe.recipe.readyInMinutes)
                append(" min")
            }

            binding.setCuisine.text = buildString {
                append(favoriteRecipe.recipe.cuisines.firstOrNull() ?: "Unknown Cuisine")
            }

            // Set click listener for the card
            binding.foodcard.setOnClickListener {
                onItemClick(favoriteRecipe)
            }

            // Initialize favorite button state
            binding.favoriteButton.setImageResource(R.drawable.ic_favorite)

            binding.favoriteButton.setOnClickListener {
                val context = it.context
                AlertDialog.Builder(context)
                    .setMessage("Would you like to remove this recipe from your favorites?")
                    .setPositiveButton("Yes") { dialog, _ ->
                        onItemRemoved(favoriteRecipe) // Notify fragment about removal
                        dialog.dismiss()
                    }
                    .setNegativeButton("No") { dialog, _ ->
                        dialog.dismiss()
                    }
                    .show()
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding =
            ItemRecipeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(favoriteRecipes[position])
    }

    override fun getItemCount(): Int = favoriteRecipes.size

    // Update the list of favorite recipes dynamically
    fun submitList(newFavoriteRecipes: List<FavoriteRecipe>) {
        favoriteRecipes = newFavoriteRecipes
        notifyDataSetChanged()
    }
}