package com.example.recipeapp.ui.adapters

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.navigation.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.example.recipeapp.databinding.ItemCuisineBinding
import com.example.recipeapp.models.recipeinfo.Cuisine
import com.example.recipeapp.ui.cuisine.CuisineFragmentDirections
import com.example.recipeapp.ui.cuisine.CuisineViewModel

// CuisineAdapter.kt
class CuisineAdapter(private val viewModel: CuisineViewModel) : RecyclerView.Adapter<CuisineAdapter.CuisineViewHolder>() {

    private val cuisines = mutableListOf<Cuisine>()

    inner class CuisineViewHolder(private val binding: ItemCuisineBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(cuisine: Cuisine) {
            // In CuisineAdapter's bind function:
            Log.d("CuisineAdapter", "Binding cuisine: ${cuisine.name}")
            binding.cbCuisine.apply {
                text = cuisine.name
                setOnClickListener {
                    val selected = text.toString()
                    Log.d("CuisineFragment", "Selected cuisines: $selected")
                    val directions = CuisineFragmentDirections.actionCuisineFragmentToSelectedCuisineFragment(
                        selectedCuisines = selected
                    )
                    findNavController().navigate(directions)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CuisineViewHolder {
        val binding = ItemCuisineBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CuisineViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CuisineViewHolder, position: Int) {
        holder.bind(cuisines[position])
    }

    override fun getItemCount() = cuisines.size

    fun submitList(newList: List<Cuisine>) {
        cuisines.clear()
        cuisines.addAll(newList)
        notifyDataSetChanged()
    }
}