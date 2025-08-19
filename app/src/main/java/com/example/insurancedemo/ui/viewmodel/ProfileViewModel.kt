package com.example.insurancedemo.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.insurancedemo.data.model.User
import com.example.insurancedemo.data.repository.InsuranceRepository

class ProfileViewModel : ViewModel() {
    
    private val repository = InsuranceRepository()
    
    private val _user = MutableLiveData<User>()
    val user: LiveData<User> = _user
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    
    private val _isUpdating = MutableLiveData<Boolean>()
    val isUpdating: LiveData<Boolean> = _isUpdating
    
    private val _updateResult = MutableLiveData<Boolean>()
    val updateResult: LiveData<Boolean> = _updateResult
    
    init {
        loadUserProfile()
    }
    
    private fun loadUserProfile() {
        _isLoading.value = true
        
        // Simulate network delay
        android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
            _user.value = repository.getUser()
            _isLoading.value = false
        }, 1000)
    }
    
    fun updateUserProfile(
        name: String,
        email: String,
        phone: String,
        address: String
    ) {
        _isUpdating.value = true
        
        val updatedUser = _user.value?.copy(
            name = name,
            email = email,
            phone = phone,
            address = address
        ) ?: return
        
        // Simulate API call
        android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
            val success = repository.updateUser(updatedUser)
            _updateResult.value = success
            _isUpdating.value = false
            
            if (success) {
                _user.value = updatedUser
            }
        }, 2000)
    }
    
    fun refreshProfile() {
        loadUserProfile()
    }
}
