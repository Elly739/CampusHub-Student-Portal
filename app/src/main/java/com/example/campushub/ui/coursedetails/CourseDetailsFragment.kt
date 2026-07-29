package com.example.campushub.ui.coursedetails

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.example.campushub.R
import com.example.campushub.databinding.FragmentCourseDetailsBinding

class CourseDetailsFragment : Fragment(R.layout.fragment_course_details) {

    private var _binding: FragmentCourseDetailsBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentCourseDetailsBinding.bind(view)

        val title = arguments?.getString("courseTitle")
        val department = arguments?.getString("department")
        val description = arguments?.getString("description")

        binding.tvCourseTitle.text = title
        binding.tvDepartment.text = department
        binding.tvDescription.text = description
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
