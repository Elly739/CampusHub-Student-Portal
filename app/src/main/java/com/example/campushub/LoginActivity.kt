package com.example.campushub

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.campushub.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnCancel.setOnClickListener {
            binding.textfieldName.text?.clear()
            binding.textfieldEmail.text?.clear()
            binding.textfieldPassword.text?.clear()
        }

        binding.btnSubmit.setOnClickListener {

            val name = binding.textfieldName.text.toString().trim()
            val email = binding.textfieldEmail.text.toString().trim()
            val password = binding.textfieldPassword.text.toString().trim()

            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {

                Toast.makeText(
                    this,
                    "Please fill in all fields.",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                Toast.makeText(
                    this,
                    "Welcome, $name 👋",
                    Toast.LENGTH_SHORT
                ).show()

                val intent = Intent(this, MainActivity::class.java).apply {
                    putExtra("STUDENT_NAME", name)
                }
                startActivity(intent)
                
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)

                finish()
            }
        }
    }
}
