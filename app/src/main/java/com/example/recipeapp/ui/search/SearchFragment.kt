// SearchFragment.kt
package com.example.recipeapp.ui.search

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.recipeapp.R
import com.example.recipeapp.databinding.FragmentSearchBinding
import com.example.recipeapp.ui.ItemActivity
import com.example.recipeapp.ui.search.model.Results
import com.example.recipeapp.utils.Resource
import com.google.android.material.snackbar.Snackbar
import com.google.gson.Gson

class SearchFragment : Fragment() {

    private lateinit var apiKey: String
    private var _binding: FragmentSearchBinding? = null
    private val binding get() = _binding!!
    private val viewModel: SearchViewModel by viewModels()
    private lateinit var searchAdapter: SearchAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        apiKey = getString(R.string.apiKey)
        _binding = FragmentSearchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupSortOptions()
        setupSearchView()
        observeSearchResults()
    }

    private fun itemClicked(recipe: Results) {
        viewModel.getRecipesById(recipe.id, apiKey)
        viewModel.randomRecipes.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Success -> {
                    resource.data?.let { recipeDetails ->
                        val recipe = recipeDetails.recipes
                        val intent = Intent(requireContext(), ItemActivity::class.java)
                        Log.d("SearchFragment", "Recipe JSON: ${recipe?.size}")
                        Log.d("SearchFragment", "Recipe JSON: $recipe")
                        intent.putExtra("recipe", Gson().toJson(recipe?.get(0)))
                        requireContext().startActivity(intent)
                        Log.d("SearchFragment", "Started")
                    }
                }
                is Resource.Error -> {
                    showError(resource.message ?: "Unknown error")
                }
                else -> {}
            }
        }
    }

    private fun setupRecyclerView() {
        searchAdapter = SearchAdapter(
            onItemClick = { recipe ->
                itemClicked(recipe)
            }
        )
        binding.searchRv.apply {
            adapter = searchAdapter
            layoutManager = LinearLayoutManager(requireContext())
            setHasFixedSize(true)
        }
    }

    private fun setupSortOptions() {
        // Sort Criteria
        val sortCriteria = resources.getStringArray(R.array.sort_criteria_options)
        val criteriaAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            sortCriteria
        ).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }
        binding.sortSpinner.adapter = criteriaAdapter

        // Sort Order
        val sortOrder = resources.getStringArray(R.array.sort_order_options)
        val orderAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            sortOrder
        ).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }
        binding.sortOrderSpinner.adapter = orderAdapter
    }

    private fun setupSearchView() {
        binding.searchView.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                val query = binding.searchView.text.toString().trim()
                if (query.isNotEmpty()) {
                    performSearch(query)
                }
                return@setOnEditorActionListener true
            }
            false
        }
    }

    private fun performSearch(query: String) {
        val sortBy = binding.sortSpinner.selectedItem.toString()
        val sortOrder = binding.sortOrderSpinner.selectedItem.toString()

        viewModel.searchRecipes(
            query = query.replace(" ","-"),
            sort = mapSortParams(sortBy, sortOrder),
            apiKey = apiKey
        )
    }

    private fun mapSortParams(sortBy: String, sortOrder: String): String {
        val field = when (sortBy) {
            "Health Score" -> "healthiness"
            "Calories (kcal)" -> "calories"
            "Popularity" -> "popularity"
            "Sugar (g)" -> "sugar"
            "Carbohydrates (g)" -> "carbohydrates"
            "Total Fat (g)" -> "total-fat"
            "Trans Fat (g)" -> "trans-fat"
            "Protein (g)" -> "protein"
            "Sodium (mg)" -> "sodium"
            else -> "popularity"
        }

        val order = if (sortOrder == "Low to High") "asc" else "desc"
        return field
    }

    private fun observeSearchResults() {
        viewModel.searchResults.observe(viewLifecycleOwner) { response ->
            when (response) {
                is Resource.Success -> {
                    hideProgressBar()
                    response.data?.let { results ->
                        searchAdapter.submitList(results.results)
                    }
                }
                is Resource.Error -> {
                    hideProgressBar()
                    response.message?.let { message ->
                        showError(message)
                    }
                }
                is Resource.Loading -> showProgressBar()
                is Resource.Idle -> null
            }
        }
    }

    private fun showProgressBar() {
        binding.progressBar.visibility = View.VISIBLE
    }

    private fun hideProgressBar() {
        binding.progressBar.visibility = View.GONE
    }

    private fun showError(message: String) {
        // Implement error handling (Snackbar/Toast)
        Snackbar.make(binding.root, message, Snackbar.LENGTH_LONG).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}