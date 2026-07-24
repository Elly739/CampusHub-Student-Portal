package com.example.campushub.ui.home

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.example.campushub.MainActivity
import com.example.campushub.R
import com.example.campushub.databinding.FragmentHomeBinding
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
        val name = MainActivity.studentName
        val dateFormat = SimpleDateFormat("EEEE, dd MMMM yyyy", Locale.getDefault())
        val dateString = dateFormat.format(Date())
        
        binding.tvHeader.text = "Welcome back, $name 👋\n$dateString"

        // 2. Build Branding Text (University Info)
        val brandingText = "ZETECH UNIVERSITY\n" +
                "Inventing the future\n" +
                "Empowering students through innovation, knowledge, and technology."
        
        binding.tvBranding.text = brandingText
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
