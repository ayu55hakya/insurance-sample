package com.example.insurancedemo.ui.policy

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.insurancedemo.databinding.FragmentPolicyDetailBinding

class PolicyDetailFragment : Fragment() {

    private var _binding: FragmentPolicyDetailBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPolicyDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Get the policy ID from navigation arguments
        val policyId = arguments?.getString("policyId")

        // TODO: Load policy details using policyId
        binding.tvPolicyId.text = "Policy ID: $policyId"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}