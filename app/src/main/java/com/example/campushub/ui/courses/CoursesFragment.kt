package com.example.campushub.ui.courses

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.example.campushub.R
import com.example.campushub.adapter.CourseAdapter
import com.example.campushub.databinding.FragmentCoursesBinding
import com.example.campushub.model.Course

class CoursesFragment : Fragment(R.layout.fragment_courses) {

    private var _binding: FragmentCoursesBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentCoursesBinding.bind(view)

        val courses = listOf(
            Course("Software Engineering", "Dept. of Computing", R.drawable.ic_school),
            Course("Computer Science", "Dept. of Computing", R.drawable.ic_school),
            Course("Cybersecurity", "Dept. of Engineering", R.drawable.ic_school),
            Course("Information Technology", "Dept. of Computing", R.drawable.ic_school),
            Course("Artificial Intelligence", "Dept. of Computing", R.drawable.ic_school)
        )

        val adapter = CourseAdapter(courses)
        binding.courseRecyclerView.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
