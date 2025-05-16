package com.example.recipeapp.ui.cuisine

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.GridLayoutManager
import com.example.recipeapp.databinding.FragmentCuisineBinding
import com.example.recipeapp.ui.adapters.CuisineAdapter

class CuisineFragment : Fragment() {
    private var _binding: FragmentCuisineBinding? = null
    private val binding get() = _binding!!

    private val viewModel: CuisineViewModel by viewModels()
    private lateinit var adapter: CuisineAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCuisineBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupObservers()
    }


    private fun setupRecyclerView() {
        adapter = CuisineAdapter(viewModel)
        binding.rvCuisines.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            adapter = this@CuisineFragment.adapter
            setHasFixedSize(true) // Add this for better performance
        }
    }

    private fun setupObservers() {
        viewModel.cuisines.observe(viewLifecycleOwner) { cuisines ->
            adapter.submitList(cuisines)
            Log.d("CuisineFragment", "Loaded ${cuisines.size} cuisines")
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}