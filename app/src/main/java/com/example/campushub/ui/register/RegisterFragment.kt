package com.example.campushub.ui.register

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.campushub.R
import com.example.campushub.databinding.FragmentRegisterBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class RegisterFragment : Fragment(R.layout.fragment_register) {

    private var _binding: FragmentRegisterBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentRegisterBinding.bind(view)

        binding.btnRegister.setOnClickListener {
            val name = binding.etFullName.text.toString().trim()
            val course = binding.etCourse.text.toString().trim()
            val age = binding.etAge.text.toString().trim()

            if (name.isEmpty() || course.isEmpty() || age.isEmpty()) {
                Toast.makeText(requireContext(), "Please complete all fields", Toast.LENGTH_SHORT).show()
            } else {
                MaterialAlertDialogBuilder(requireContext())
                    .setTitle("Registration Successful")
                    .setMessage("Student $name has been registered for $course.")
                    .setPositiveButton("OK") { dialog, _ ->
                        dialog.dismiss()
                        // Optional: Clear fields
                        binding.etFullName.text?.clear()
                        binding.etCourse.text?.clear()
                        binding.etAge.text?.clear()
                    }
                    .show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
