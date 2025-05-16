package com.example.recipeapp.ui.favorite

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager

import com.google.firebase.auth.FirebaseAuth

import com.example.recipeapp.databinding.FragmentFavoriteBinding
import com.example.recipeapp.ui.ItemActivity
import com.example.recipeapp.repo.AppDatabase
import com.example.recipeapp.ui.adapters.FavoriteRecipeAdapter
import com.google.gson.Gson

class FavoriteFragment : Fragment() {
    private var _binding: FragmentFavoriteBinding? = null
    private val binding get() = _binding!!

    private val favoriteViewModel: FavoriteViewModel by viewModels {
        FavoriteViewModelFactory(AppDatabase.getDatabase(requireContext()))
    }

    private lateinit var adapter: FavoriteRecipeAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavoriteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = FavoriteRecipeAdapter(
            onItemClick = { favoriteRecipe -> itemChoose(favoriteRecipe) },
            onItemRemoved = { favoriteRecipe -> removeFavorite(favoriteRecipe) }
        )

        binding.favRecyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@FavoriteFragment.adapter
        }

        val userEmail = getCurrentUserEmail()

        favoriteViewModel.getFavoritesByUser(userEmail).observe(viewLifecycleOwner) { favorites ->
            adapter.submitList(favorites) // Safe: favorites is never null
        }
    }

    private fun getCurrentUserEmail(): String {
        return FirebaseAuth.getInstance().currentUser?.email ?: ""
    }

    private fun itemChoose(recipe: FavoriteRecipe) {
        _binding?.root?.context?.let { context ->
            val intent = Intent(context, ItemActivity::class.java).apply {
                putExtra("RECIPE_JSON", Gson().toJson(recipe.recipe))
            }
            startActivity(intent)
        }
    }

    private fun removeFavorite(favoriteRecipe: FavoriteRecipe) {
        val userEmail = getCurrentUserEmail()
        favoriteViewModel.removeFavorite(favoriteRecipe)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}