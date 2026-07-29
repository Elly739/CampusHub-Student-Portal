package com.example.campushub.ui.home

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.campushub.R
import com.example.campushub.databinding.FragmentHomeBinding
import com.google.firebase.auth.FirebaseAuth
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class HomeFragment : Fragment(R.layout.fragment_home) {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentHomeBinding.bind(view)

        // 1. Build Header Text (Welcome + Date)
        val user = FirebaseAuth.getInstance().currentUser
        val name = user?.displayName ?: "Student"
        
        val dateFormat = SimpleDateFormat("EEEE, dd MMMM yyyy", Locale.getDefault())
        val dateString = dateFormat.format(Date())
        
        binding.tvHeader.text = "Welcome back, $name 👋\n$dateString"

        // 2. Build Branding Text (University Info)
        val brandingText = "ZETECH UNIVERSITY\n" +
                "Inventing the future\n" +
                "Empowering students through innovation, knowledge, and technology."
        
        binding.tvBranding.text = brandingText

        // 3. Setup Card Click Listeners
        binding.cardCourses.setOnClickListener {
            findNavController().navigate(R.id.coursesFragment)
        }

        binding.cardRegister.setOnClickListener {
            findNavController().navigate(R.id.registerFragment)
        }

        binding.cardNotices.setOnClickListener {
            Toast.makeText(requireContext(), "No new notices today", Toast.LENGTH_SHORT).show()
        }

        binding.cardEvents.setOnClickListener {
            Toast.makeText(requireContext(), "No upcoming events this week", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
