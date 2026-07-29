package com.example.campushub

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.campushub.databinding.ActivitySignupBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest

class SignUpActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySignupBinding
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        auth = FirebaseAuth.getInstance()
        binding = ActivitySignupBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSignUp.setOnClickListener {
            performSignUp()
        }

        binding.tvLoginLink.setOnClickListener {
            finish() // Returns to LoginActivity
        }
    }

    private fun performSignUp() {
        val name = binding.etFullName.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString().trim()
        val confirmPassword = binding.etConfirmPassword.text.toString().trim()

        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields.", Toast.LENGTH_SHORT).show()
            return
        }

        if (password.length < 6) {
            Toast.makeText(this, "Password must be at least 6 characters.", Toast.LENGTH_SHORT).show()
            return
        }

        if (password != confirmPassword) {
            Toast.makeText(this, "Passwords do not match.", Toast.LENGTH_SHORT).show()
            return
        }

        binding.btnSignUp.isEnabled = false
        Log.d("SignUp", "Attempting to create user: $email")

        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    Log.d("SignUp", "User created successfully")
                    val user = auth.currentUser
                    
                    val profileUpdates = UserProfileChangeRequest.Builder()
                        .setDisplayName(name)
                        .build()

                    user?.updateProfile(profileUpdates)
                        ?.addOnCompleteListener { profileTask ->
                            binding.btnSignUp.isEnabled = true
                            if (profileTask.isSuccessful) {
                                Log.d("SignUp", "Profile updated successfully")
                                Toast.makeText(this, "Account created! Welcome, $name", 
                                    Toast.LENGTH_SHORT).show()
                                
                                startActivity(Intent(this, MainActivity::class.java))
                                finishAffinity()
                            } else {
                                Log.e("SignUp", "Profile update failed: ${profileTask.exception?.message}")
                                Toast.makeText(this, "Profile error: ${profileTask.exception?.message}", 
                                    Toast.LENGTH_SHORT).show()
                            }
                        }
                } else {
                    binding.btnSignUp.isEnabled = true
                    Log.e("SignUp", "Registration failed", task.exception)
                    Toast.makeText(this, "Error: ${task.exception?.message}",
                        Toast.LENGTH_LONG).show()
                }
            }
    }
}
