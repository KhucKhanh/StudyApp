package com.example.studyapp.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.studyapp.R
import com.example.studyapp.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnChangeGrade.setOnClickListener {
            Toast.makeText(requireContext(), "Đổi lớp clicked!", Toast.LENGTH_SHORT).show()
        }

        binding.mathImage.setOnClickListener {
            findNavController().navigate(R.id.lessonListFragment)
        }

        binding.literatureImage.setOnClickListener {
            Toast.makeText(requireContext(), "Vào môn Văn", Toast.LENGTH_SHORT).show()
        }

        binding.englishImage.setOnClickListener {
            Toast.makeText(requireContext(), "Vào môn Anh", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
