package com.example.insurancedemo.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.insurancedemo.data.model.Policy
import com.example.insurancedemo.data.model.Claim
import com.example.insurancedemo.data.repository.InsuranceRepository

class MainViewModel : ViewModel() {
    
    private val repository = InsuranceRepository()
    
    private val _policies = MutableLiveData<List<Policy>>()
    val policies: LiveData<List<Policy>> = _policies
    
    private val _claims = MutableLiveData<List<Claim>>()
    val claims: LiveData<List<Claim>> = _claims
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    
    init {
        loadData()
    }
    
    private fun loadData() {
        _isLoading.value = true
        
        // Simulate network delay
        android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
            _policies.value = repository.getPolicies()
            _claims.value = repository.getClaims()
            _isLoading.value = false
        }, 1000)
    }
    
    fun getActivePolicies(): List<Policy> {
        return _policies.value?.filter { it.status == com.example.insurancedemo.data.model.PolicyStatus.ACTIVE } ?: emptyList()
    }
    
    fun getRecentClaims(): List<Claim> {
        return _claims.value?.take(3) ?: emptyList()
    }
    
    fun refreshData() {
        loadData()
    }
}
