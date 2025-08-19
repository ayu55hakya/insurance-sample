package com.example.insurancedemo.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.insurancedemo.data.model.Claim
import com.example.insurancedemo.data.model.ClaimType
import com.example.insurancedemo.data.repository.InsuranceRepository
import java.util.*

class ClaimViewModel : ViewModel() {
    
    private val repository = InsuranceRepository()
    
    private val _claims = MutableLiveData<List<Claim>>()
    val claims: LiveData<List<Claim>> = _claims
    
    private val _selectedClaim = MutableLiveData<Claim>()
    val selectedClaim: LiveData<Claim> = _selectedClaim
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    
    private val _isSubmitting = MutableLiveData<Boolean>()
    val isSubmitting: LiveData<Boolean> = _isSubmitting
    
    private val _submitResult = MutableLiveData<Boolean>()
    val submitResult: LiveData<Boolean> = _submitResult
    
    init {
        loadClaims()
    }
    
    private fun loadClaims() {
        _isLoading.value = true
        
        // Simulate network delay
        android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
            _claims.value = repository.getClaims()
            _isLoading.value = false
        }, 1000)
    }
    
    fun selectClaim(claim: Claim) {
        _selectedClaim.value = claim
    }
    
    fun getClaimById(id: String): Claim? {
        return repository.getClaimById(id)
    }
    
    fun submitClaim(
        policyId: String,
        claimType: ClaimType,
        amount: Double,
        description: String
    ) {
        _isSubmitting.value = true
        
        val newClaim = Claim(
            id = UUID.randomUUID().toString(),
            claimNumber = "CLM-${System.currentTimeMillis()}",
            policyId = policyId,
            claimType = claimType,
            claimAmount = amount,
            claimDate = Date(),
            status = com.example.insurancedemo.data.model.ClaimStatus.PENDING,
            description = description
        )
        
        // Simulate API call
        android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
            val success = repository.submitClaim(newClaim)
            _submitResult.value = success
            _isSubmitting.value = false
            
            if (success) {
                loadClaims() // Refresh the list
            }
        }, 2000)
    }
    
    fun refreshClaims() {
        loadClaims()
    }
}
