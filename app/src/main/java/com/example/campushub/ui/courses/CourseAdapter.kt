package com.example.campushub.ui.courses

import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.navigation.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.example.campushub.R
import com.example.campushub.databinding.ItemCourseCardBinding
import com.example.campushub.model.Course

class CourseAdapter(
    private val courses: List<Course>
) : RecyclerView.Adapter<CourseAdapter.CourseViewHolder>() {

    inner class CourseViewHolder(
        val binding: ItemCourseCardBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CourseViewHolder {
        val binding = ItemCourseCardBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CourseViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: CourseViewHolder,
        position: Int
    ) {
        val course = courses[position]

        holder.binding.tvCourseTitle.text = course.title
        holder.binding.tvDepartment.text = course.department
        holder.binding.tvDescription.text = course.description
        holder.binding.imgCourse.setImageResource(course.icon)

        holder.itemView.setOnClickListener {
            val bundle = Bundle()
            bundle.putString("courseTitle", course.title)
            bundle.putString("department", course.department)
            bundle.putString("description", course.description)

            holder.itemView.findNavController().navigate(
                R.id.courseDetailsFragment,
                bundle
            )
        }
    }

    override fun getItemCount(): Int = courses.size
}
