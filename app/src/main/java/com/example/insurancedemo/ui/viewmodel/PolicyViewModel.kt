package com.example.insurancedemo.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.insurancedemo.data.model.Policy
import com.example.insurancedemo.data.repository.InsuranceRepository

class PolicyViewModel : ViewModel() {
    
    private val repository = InsuranceRepository()
    
    private val _policies = MutableLiveData<List<Policy>>()
    val policies: LiveData<List<Policy>> = _policies
    
    private val _selectedPolicy = MutableLiveData<Policy>()
    val selectedPolicy: LiveData<Policy> = _selectedPolicy
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    
    init {
        loadPolicies()
    }
    
    private fun loadPolicies() {
        _isLoading.value = true
        
        // Simulate network delay
        android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
            _policies.value = repository.getPolicies()
            _isLoading.value = false
        }, 1000)
    }
    
    fun selectPolicy(policy: Policy) {
        _selectedPolicy.value = policy
    }
    
    fun getPolicyById(id: String): Policy? {
        return repository.getPolicyById(id)
    }
    
    fun refreshPolicies() {
        loadPolicies()
    }
}
