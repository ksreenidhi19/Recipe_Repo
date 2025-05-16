package com.example.recipeapp.auth

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.recipeapp.utils.Resource
import com.google.android.material.snackbar.Snackbar
import androidx.lifecycle.lifecycleScope
import android.util.Patterns
import androidx.lifecycle.ViewModelProvider
import com.example.recipeapp.databinding.FragmentForgotPasswordBinding
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.launch


class ForgotPasswordFragment : Fragment() {
    private var _binding: FragmentForgotPasswordBinding? = null
    private val binding get() = _binding!!
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
    private lateinit var viewModel: AuthViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentForgotPasswordBinding.inflate(inflater, container, false)
        viewModel = ViewModelProvider(requireActivity(), AuthViewModelFactory(auth))
            .get(AuthViewModel::class.java)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnReset.setOnClickListener {
            val email = binding.etEmail.text.toString()
            if (validateEmail(email)) {
                viewModel.sendPasswordReset(email)
            }
        }

        binding.tvBackToLogin.setOnClickListener {
            findNavController().popBackStack()
        }

        observeResetState()
    }

    private fun observeResetState() {
        lifecycleScope.launch {
            viewModel.resetState.collect { state ->
                when (state) {
                    is Resource.Loading -> showProgress(true)
                    is Resource.Success -> {
                        showSuccess("Password reset link sent to your email")
                        findNavController().popBackStack()
                    }
                    is Resource.Error -> showError(state.message ?: "Failed to send reset email")
                    is Resource.Idle -> Unit // Do nothing
                }
            }
        }
    }

    private fun validateEmail(email: String): Boolean {
        if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            showError("Please enter a valid email")
            return false
        }
        return true
    }

    private fun showProgress(show: Boolean) {
        binding.progressBar.visibility = if (show) View.VISIBLE else View.GONE
    }

    private fun showError(message: String) {
        Snackbar.make(binding.root, message, Snackbar.LENGTH_LONG).show()
    }

    private fun showSuccess(message: String) {
        Snackbar.make(binding.root, message, Snackbar.LENGTH_LONG).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}