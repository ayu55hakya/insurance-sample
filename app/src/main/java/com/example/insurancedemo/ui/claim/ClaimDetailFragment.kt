package com.example.insurancedemo.ui.claim

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.insurancedemo.databinding.FragmentClaimDetailBinding

class ClaimDetailFragment : Fragment() {

    private var _binding: FragmentClaimDetailBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentClaimDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Get the claim ID from navigation arguments
        val claimId = arguments?.getString("claimId")

        // TODO: Load claim details using claimId
        binding.tvClaimId.text = "Claim ID: $claimId"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}