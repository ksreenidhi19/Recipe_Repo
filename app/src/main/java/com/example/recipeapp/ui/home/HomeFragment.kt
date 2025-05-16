package com.example.recipeapp.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.example.recipeapp.R
import com.example.recipeapp.databinding.FragmentHomeBinding
import kotlinx.coroutines.launch
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.recipeapp.ui.favorite.FavoriteViewModelFactory
import com.example.recipeapp.ui.favorite.FavoriteViewModel
import com.example.recipeapp.repo.AppDatabase
import com.example.recipeapp.ui.adapters.HomeItemAdapter


class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val homeViewModel: HomeViewModel by viewModels()
    private val favoriteViewModel: FavoriteViewModel by viewModels {
        FavoriteViewModelFactory(AppDatabase.getDatabase(requireContext()))
    }
    private lateinit var homeItemAdapter: HomeItemAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    @RequiresApi(Build.VERSION_CODES.Q)
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize RecyclerView and ViewPager2 adapters
        homeItemAdapter = HomeItemAdapter(
            emptyList(),
            favoriteViewModel
        )

        binding.homeRecyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = homeItemAdapter
        }

        observeViewModel()
        fetchRecipes()
    }

    @RequiresApi(Build.VERSION_CODES.Q)
    private fun observeViewModel() {
        homeViewModel.recipes.observe(viewLifecycleOwner) { recipes ->
            if (recipes.isNotEmpty()) {
                val recyclerViewRecipes = recipes
                homeItemAdapter.updateRecipes(recyclerViewRecipes)
            }
        }
    }

    private fun fetchRecipes() {
        val apiKey = getString(R.string.apiKey)
        lifecycleScope.launch {
            homeViewModel.fetchRandomRecipes(apiKey)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
