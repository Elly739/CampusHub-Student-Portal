package com.example.campushub

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.example.campushub.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    companion object {
        var studentName: String = "Student"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Retrieve Name from Login
        studentName = intent.getStringExtra("STUDENT_NAME") ?: "Student"

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set up the toolbar
        setSupportActionBar(binding.topAppBar)

        val navHostFragment =
            supportFragmentManager
                .findFragmentById(R.id.nav_host_fragment)
                    as NavHostFragment

        val navController =
            navHostFragment.navController

        // Connect Bottom Navigation with NavController
        binding.bottomNavigation.setupWithNavController(navController)
        
        // Connect Toolbar with NavController to show dynamic titles
        val appBarConfiguration = AppBarConfiguration(
            setOf(R.id.homeFragment, R.id.registerFragment, R.id.coursesFragment)
        )
        setupActionBarWithNavController(navController, appBarConfiguration)

        // Setup FAB
        binding.fabAction.setOnClickListener {
            Toast.makeText(this, "Quick Registration coming soon!", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.top_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_settings -> {
                Toast.makeText(this, "Settings clicked", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.action_logout -> {
                // Return to LoginActivity
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
