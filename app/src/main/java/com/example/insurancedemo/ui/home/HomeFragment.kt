package com.example.insurancedemo.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.insurancedemo.R
import com.example.insurancedemo.databinding.FragmentHomeBinding
import com.example.insurancedemo.ui.adapter.ClaimAdapter
import com.example.insurancedemo.ui.adapter.PolicyAdapter
import com.example.insurancedemo.ui.viewmodel.MainViewModel

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MainViewModel by viewModels()
    private lateinit var policyAdapter: PolicyAdapter
    private lateinit var claimAdapter: ClaimAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerViews()
        setupClickListeners()
        observeViewModel()
    }

    private fun setupRecyclerViews() {
        // Setup Policy RecyclerView
        policyAdapter = PolicyAdapter { policy ->
            // Use direct navigation instead of directions
            val bundle = Bundle().apply {
                putString("policyId", policy.id)
            }
            findNavController().navigate(R.id.policy_detail_fragment, bundle)
        }

        binding.rvActivePolicies.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = policyAdapter
        }

        // Setup Claim RecyclerView
        claimAdapter = ClaimAdapter { claim ->
            // Use direct navigation instead of directions
            val bundle = Bundle().apply {
                putString("claimId", claim.id)
            }
            findNavController().navigate(R.id.claim_detail_fragment, bundle)
        }

        binding.rvRecentClaims.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = claimAdapter
        }
    }

    private fun setupClickListeners() {
        binding.btnFileClaim.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_claim)
        }

        binding.btnViewPolicies.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_policies)
        }
    }

    private fun observeViewModel() {
        viewModel.policies.observe(viewLifecycleOwner) { policies ->
            val activePolicies = viewModel.getActivePolicies()
            policyAdapter.submitList(activePolicies)
        }

        viewModel.claims.observe(viewLifecycleOwner) { claims ->
            val recentClaims = viewModel.getRecentClaims()
            claimAdapter.submitList(recentClaims)
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            // Handle loading state if needed
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}