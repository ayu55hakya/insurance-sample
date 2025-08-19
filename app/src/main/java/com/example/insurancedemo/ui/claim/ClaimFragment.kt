package com.example.insurancedemo.ui.claim

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.insurancedemo.R
import com.example.insurancedemo.databinding.FragmentClaimBinding
import com.example.insurancedemo.ui.adapter.ClaimAdapter
import com.example.insurancedemo.ui.viewmodel.ClaimViewModel

class ClaimFragment : Fragment() {

    private var _binding: FragmentClaimBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: ClaimViewModel by viewModels()
    private lateinit var claimAdapter: ClaimAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentClaimBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()
        setupClickListeners()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        claimAdapter = ClaimAdapter { claim ->
            // Use direct navigation instead of directions
            val bundle = Bundle().apply {
                putString("claimId", claim.id)
            }
            findNavController().navigate(R.id.claim_detail_fragment, bundle)
        }
        binding.rvClaims.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = claimAdapter
        }
    }

    private fun setupClickListeners() {
        binding.fabAddClaim.setOnClickListener {
            findNavController().navigate(R.id.action_claim_to_claim_activity)
        }
    }

    private fun observeViewModel() {
        viewModel.claims.observe(viewLifecycleOwner) { claims ->
            claimAdapter.submitList(claims)
            updateEmptyState(claims.isEmpty())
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
