package com.mardamshin.itcourses.presentation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs
import com.mardamshin.itcourses.R
import com.mardamshin.itcourses.databinding.FragmentCourseDetailBinding
import com.mardamshin.itcourses.domain.pojo.CourseInfo

class CourseDetailFragment : Fragment() {

    private val args by navArgs<CourseDetailFragmentArgs>()
    private var _binding: FragmentCourseDetailBinding? = null
    private val binding get() = _binding ?: error("FragmentCourseDetailBinding == null")


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        _binding = FragmentCourseDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bindViews()
        binding.btnBack.setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun bindViews() = with(binding) {
        ivCourseBig.setImageResource(getImageId(args.course.id))
        tvDetailTitle.text = args.course.title
        tvAbout.text = args.course.text
        tvDetailRate.text = args.course.rate
        tvDetailDate.text = args.course.startDate
        btnBookmarkDetail.setImageResource(
            if (args.course.hasLike) R.drawable.ic_bookmark_filled
            else R.drawable.ic_favorite_border
        )
    }

    private fun getImageId(courseId: Int): Int = when (courseId) {
        100 -> R.drawable.java_course
        101 -> R.drawable.cover_3d
        102 -> R.drawable.cover_python
        103 -> R.drawable.cover_system_analitic
        104 -> R.drawable.cover_analitic
        else -> throw RuntimeException("Unknown item.id")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}
