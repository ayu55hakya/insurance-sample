package com.example.insurancedemo.ui.claim

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.viewModels
import com.example.insurancedemo.data.model.ClaimType
import com.example.insurancedemo.databinding.ActivityClaimBinding
import com.example.insurancedemo.ui.viewmodel.ClaimViewModel

class ClaimActivity : AppCompatActivity() {

    private lateinit var binding: ActivityClaimBinding
    private val viewModel: ClaimViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityClaimBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupClickListeners()
        observeViewModel()
    }

    private fun setupClickListeners() {
        binding.btnSubmitClaim.setOnClickListener {
            submitClaim()
        }
    }

    private fun submitClaim() {
        val policyNumber = binding.etPolicyNumber.text.toString()
        val claimTypeText = binding.etClaimType.text.toString()
        val claimAmountText = binding.etClaimAmount.text.toString()
        val description = binding.etClaimDescription.text.toString()

        if (policyNumber.isEmpty() || claimTypeText.isEmpty() || claimAmountText.isEmpty() || description.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        val claimAmount = claimAmountText.toDoubleOrNull()
        if (claimAmount == null) {
            Toast.makeText(this, "Please enter a valid amount", Toast.LENGTH_SHORT).show()
            return
        }

        val claimType = when (claimTypeText.lowercase()) {
            "accident" -> ClaimType.ACCIDENT
            "theft" -> ClaimType.THEFT
            "damage" -> ClaimType.DAMAGE
            "medical" -> ClaimType.MEDICAL
            else -> ClaimType.OTHER
        }

        viewModel.submitClaim(policyNumber, claimType, claimAmount, description)
    }

    private fun observeViewModel() {
        viewModel.isSubmitting.observe(this) { isSubmitting ->
            binding.btnSubmitClaim.isEnabled = !isSubmitting
            if (isSubmitting) {
                binding.btnSubmitClaim.text = "Submitting..."
            } else {
                binding.btnSubmitClaim.text = "Submit Claim"
            }
        }

        viewModel.submitResult.observe(this) { success ->
            if (success) {
                Toast.makeText(this, "Claim submitted successfully", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Failed to submit claim", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
