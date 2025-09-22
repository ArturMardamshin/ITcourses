package com.mardamshin.itcourses.presentation

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.net.toUri
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.mardamshin.itcourses.R
import com.mardamshin.itcourses.databinding.FragmentLoginBinding

class LoginFragment: Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding: FragmentLoginBinding
        get() = _binding ?: throw RuntimeException("FragmentLoginBinding == null")

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupListeners()
    }

    private fun setupListeners() {
        binding.btnLogin.setOnClickListener {
            launchHomeFragment()
        }
        binding.btnVK.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, "https://www.vk.com/".toUri())
            startActivity(intent)
        }
        binding.btnOK.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, "https://www.ok.ru/".toUri())
            startActivity(intent)
        }
    }

    private fun launchHomeFragment() {
        findNavController().navigate(R.id.action_loginFragment_to_homeFragment)
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}