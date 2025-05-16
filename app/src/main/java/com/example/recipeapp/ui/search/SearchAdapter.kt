// SearchAdapter.kt
package com.example.recipeapp.ui.search

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.recipeapp.databinding.ItemSearchBinding
import com.example.recipeapp.ui.ItemActivity
import com.example.recipeapp.ui.search.model.Results


class SearchAdapter(
    private val onItemClick: (Results) -> Unit
) : ListAdapter<Results, SearchAdapter.SearchViewHolder>(RecipeDiffCallback()) {

    inner class SearchViewHolder(val binding: ItemSearchBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SearchViewHolder {
        val binding = ItemSearchBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return SearchViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SearchViewHolder, position: Int) {
        val currentItem = getItem(position)

        holder.binding.apply {
            recipeTitle.text = currentItem.title

            Glide.with(root.context)
                .load(currentItem.image)
                .centerCrop()
                .into(recipeImage)

            searchedItem.setOnClickListener {
                onItemClick(currentItem)
            }
        }
    }

    class RecipeDiffCallback : DiffUtil.ItemCallback<Results>() {
        override fun areItemsTheSame(oldItem: Results, newItem: Results) =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: Results, newItem: Results) =
            oldItem == newItem
    }
}