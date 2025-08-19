package com.example.insurancedemo.ui.policy

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.insurancedemo.R
import com.example.insurancedemo.databinding.FragmentPolicyBinding
import com.example.insurancedemo.ui.adapter.PolicyAdapter
import com.example.insurancedemo.ui.viewmodel.PolicyViewModel

class PolicyFragment : Fragment() {

    private var _binding: FragmentPolicyBinding? = null
    private val binding get() = _binding!!

    private val viewModel: PolicyViewModel by viewModels()
    private lateinit var policyAdapter: PolicyAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPolicyBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        policyAdapter = PolicyAdapter { policy ->
            // Use direct navigation instead of directions
            val bundle = Bundle().apply {
                putString("policyId", policy.id)
            }
            findNavController().navigate(R.id.policy_detail_fragment, bundle)
        }

        binding.rvPolicies.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = policyAdapter
        }
    }

    private fun observeViewModel() {
        viewModel.policies.observe(viewLifecycleOwner) { policies ->
            policyAdapter.submitList(policies)
            updateEmptyState(policies.isEmpty())
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }
    }

    private fun updateEmptyState(isEmpty: Boolean) {
        binding.tvEmpty.visibility = if (isEmpty) View.VISIBLE else View.GONE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}