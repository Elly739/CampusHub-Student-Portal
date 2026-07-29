package com.example.campushub.ui.courses

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.campushub.R
import com.example.campushub.databinding.FragmentCoursesBinding
import com.example.campushub.model.Course

class CoursesFragment : Fragment(R.layout.fragment_courses) {

    private var _binding: FragmentCoursesBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentCoursesBinding.bind(view)

        val courses = listOf(
            Course(
                "Software Engineering",
                "School of Computing",
                "Learn software design, development, testing and maintenance.",
                R.drawable.ic_school
            ),
            Course(
                "Computer Science",
                "School of Computing",
                "Study algorithms, programming and computing theory.",
                R.drawable.ic_school
            ),
            Course(
                "Cybersecurity",
                "School of Computing",
                "Protect systems and networks against digital threats.",
                R.drawable.ic_school
            ),
            Course(
                "Information Technology",
                "School of Computing",
                "Manage enterprise IT infrastructure and services.",
                R.drawable.ic_school
            ),
            Course(
                "Artificial Intelligence",
                "School of Computing",
                "Build intelligent systems using machine learning.",
                R.drawable.ic_school
            )
        )

        binding.recyclerCourses.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerCourses.adapter = CourseAdapter(courses)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
