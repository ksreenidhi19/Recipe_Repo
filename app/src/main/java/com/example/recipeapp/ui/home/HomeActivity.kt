package com.example.recipeapp.ui.home


import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.example.recipeapp.R
import com.example.recipeapp.auth.AuthActivity
import com.example.recipeapp.databinding.ActivityHomeBinding
import com.google.firebase.auth.FirebaseAuth

class HomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHomeBinding
    private lateinit var navController: NavController
    private lateinit var appBarConfiguration: AppBarConfiguration
    private var auth: FirebaseAuth = FirebaseAuth.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup Toolbar
        setSupportActionBar(binding.toolbar)

        // Setup Navigation
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController

        appBarConfiguration = AppBarConfiguration(
            setOf(
                R.id.homeFragment,
                R.id.favoritesFragment,
                R.id.searchFragment,
                R.id.cuisineFragment
            )
        )

        setupActionBarWithNavController(navController, appBarConfiguration)

        // Update toolbar title when destination changes
        navController.addOnDestinationChangedListener { _, destination, _ ->
            binding.toolbar.title = when(destination.id) {
                R.id.homeFragment -> getString(R.string.delishdish_recipes)
                R.id.favoritesFragment -> getString(R.string.my_favorites)
                R.id.searchFragment -> getString(R.string.search_recipes)
                R.id.cuisineFragment -> getString(R.string.world_cuisines)

                else -> ""
            }
            binding.bottomNavigation.visibility = when (destination.id) {
                R.id.homeFragment, R.id.favoritesFragment, R.id.searchFragment, R.id.cuisineFragment -> View.VISIBLE
                else -> View.GONE
            }
        }

        // Setup Bottom Navigation
        binding.bottomNavigation.setupWithNavController(navController)

        // FAB Click Listener
        binding.fabMain.setOnClickListener {
            navController.navigate(R.id.searchFragment)
        }

        // Logout Icon Click
        binding.logoutIcon.setOnClickListener {
            showLogoutConfirmation()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        return navController.navigateUp() || super.onSupportNavigateUp()
    }

    private fun showLogoutConfirmation() {
        AlertDialog.Builder(this)
            .setTitle("Logout")
            .setMessage("Are you sure you want to logout?")
            .setPositiveButton("Logout") { _, _ ->
                // Handle logout logic
                navigateToAuthScreen()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun navigateToAuthScreen() {
        auth.signOut()
        startActivity(Intent(this, AuthActivity::class.java))
        finish()
    }
}