package com.mardamshin.itcourses.presentation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.mardamshin.itcourses.databinding.FragmentHomeBinding
import com.mardamshin.itcourses.domain.pojo.CourseInfo
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class HomeFragment : Fragment() {

    private val viewModel: MainViewModel by activityViewModel()
    private lateinit var adapter: CoursesAdapter

    private var _binding: FragmentHomeBinding? = null
    private val binding: FragmentHomeBinding
        get() = _binding ?: error("FragmentHomeBinding == null")

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupObservers()
        setupListeners()
    }

    private fun setupRecyclerView() {
        adapter = CoursesAdapter(
            onLikeClicked = { course -> viewModel.toggleFavorite(course) },
            onNextClick = { course -> launchCourseDetailFragment(course) }
        )
        binding.rvCourses.layoutManager = LinearLayoutManager(requireContext())
        binding.rvCourses.adapter = adapter
    }

    private fun setupObservers() {
        viewModel.courseList.observe(viewLifecycleOwner) { list ->
            adapter.submitList(list)
        }
    }

    private fun setupListeners() {
        binding.btnSort.setOnClickListener {
            viewModel.sortByPublishDate()
        }

    }

    private fun launchCourseDetailFragment(course: CourseInfo) {
        findNavController().navigate(
            HomeFragmentDirections.actionHomeFragmentToCourseDetailFragment(course)
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}
