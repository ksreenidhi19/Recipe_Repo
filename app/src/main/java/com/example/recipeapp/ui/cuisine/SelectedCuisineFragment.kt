package com.example.recipeapp.ui.cuisine

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.GridLayoutManager
import com.example.recipeapp.R
import com.example.recipeapp.databinding.ActivityHomeBinding
import com.example.recipeapp.databinding.FragmentSelectedCuisineBinding
import com.example.recipeapp.repo.AppDatabase
import com.example.recipeapp.services.RetrofitClient
import com.example.recipeapp.ui.adapters.HomeItemAdapter
import com.example.recipeapp.ui.favorite.FavoriteViewModel
import com.example.recipeapp.ui.favorite.FavoriteViewModelFactory
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch
import kotlin.getValue

// SelectedCuisineFragment.kt
class SelectedCuisineFragment : Fragment() {


    private var _binding: FragmentSelectedCuisineBinding? = null
    private val binding get() = _binding!!
    private val viewModel: SelectedCuisineViewModel by viewModels()
    private lateinit var adapter: HomeItemAdapter
    private val favoriteViewModel: FavoriteViewModel by viewModels {
        FavoriteViewModelFactory(AppDatabase.getDatabase(requireContext()))
    }
    private lateinit var selectedCuisines: String
    private lateinit var activityHomeBinding: ActivityHomeBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSelectedCuisineBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val args: SelectedCuisineFragmentArgs by navArgs()
        selectedCuisines = args.selectedCuisines.toString().lowercase()
        Log.d("Selected Cuisine","Selected cuisines: $selectedCuisines")
        activityHomeBinding = ActivityHomeBinding.inflate(layoutInflater)
        activityHomeBinding.toolbar.title = selectedCuisines
        setupRecyclerView()
        setupObservers()
        fetchRecipes()
    }


    private fun setupRecyclerView() {
        adapter = HomeItemAdapter(
            emptyList(),
            favoriteViewModel
        )

        binding.homeRecyclerView.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            adapter = this@SelectedCuisineFragment.adapter
            addItemDecoration(
                DividerItemDecoration(
                    requireContext(),
                    DividerItemDecoration.HORIZONTAL
                )
            )
        }
    }

    private fun setupObservers() {
        viewModel.recipes.observe(viewLifecycleOwner) { recipes ->
            adapter.updateRecipes(recipes)
        }
    }

    private fun fetchRecipes(){
        val apiKey = getString(R.string.apiKey)
        lifecycleScope.launch {
            viewModel.fetchRandomRecipes(apiKey,selectedCuisines)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}