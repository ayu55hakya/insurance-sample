package com.example.insurancedemo.data.repository

import com.example.insurancedemo.data.model.*
import java.util.*

class InsuranceRepository {
    
    // Mock data for demonstration
    private val mockPolicies = listOf(
        Policy(
            id = "1",
            policyNumber = "POL-001-2024",
            policyType = PolicyType.AUTO,
            premiumAmount = 1200.0,
            coverageAmount = 50000.0,
            startDate = Date(),
            endDate = Date(System.currentTimeMillis() + 365 * 24 * 60 * 60 * 1000L),
            status = PolicyStatus.ACTIVE,
            description = "Comprehensive auto insurance coverage"
        ),
        Policy(
            id = "2",
            policyNumber = "POL-002-2024",
            policyType = PolicyType.HOME,
            premiumAmount = 800.0,
            coverageAmount = 300000.0,
            startDate = Date(),
            endDate = Date(System.currentTimeMillis() + 365 * 24 * 60 * 60 * 1000L),
            status = PolicyStatus.ACTIVE,
            description = "Home insurance with natural disaster coverage"
        ),
        Policy(
            id = "3",
            policyNumber = "POL-003-2024",
            policyType = PolicyType.LIFE,
            premiumAmount = 2000.0,
            coverageAmount = 1000000.0,
            startDate = Date(),
            endDate = Date(System.currentTimeMillis() + 365 * 24 * 60 * 60 * 1000L),
            status = PolicyStatus.PENDING,
            description = "Term life insurance policy"
        )
    )
    
    private val mockClaims = listOf(
        Claim(
            id = "1",
            claimNumber = "CLM-001-2024",
            policyId = "1",
            claimType = ClaimType.ACCIDENT,
            claimAmount = 5000.0,
            claimDate = Date(),
            status = ClaimStatus.APPROVED,
            description = "Rear-end collision accident"
        ),
        Claim(
            id = "2",
            claimNumber = "CLM-002-2024",
            policyId = "2",
            claimType = ClaimType.DAMAGE,
            claimAmount = 15000.0,
            claimDate = Date(System.currentTimeMillis() - 7 * 24 * 60 * 60 * 1000L),
            status = ClaimStatus.UNDER_REVIEW,
            description = "Water damage from burst pipe"
        ),
        Claim(
            id = "3",
            claimNumber = "CLM-003-2024",
            policyId = "1",
            claimType = ClaimType.THEFT,
            claimAmount = 3000.0,
            claimDate = Date(System.currentTimeMillis() - 14 * 24 * 60 * 60 * 1000L),
            status = ClaimStatus.REJECTED,
            description = "Stolen car stereo system"
        )
    )
    
    private val mockUser = User(
        id = "1",
        name = "John Doe",
        email = "john.doe@example.com",
        phone = "+1 (555) 123-4567",
        address = "123 Main Street, City, State 12345"
    )
    
    fun getPolicies(): List<Policy> {
        return mockPolicies
    }
    
    fun getPolicyById(id: String): Policy? {
        return mockPolicies.find { it.id == id }
    }
    
    fun getClaims(): List<Claim> {
        return mockClaims
    }
    
    fun getClaimById(id: String): Claim? {
        return mockClaims.find { it.id == id }
    }
    
    fun getUser(): User {
        return mockUser
    }
    
    fun submitClaim(claim: Claim): Boolean {
        // In a real app, this would make an API call
        return true
    }
    
    fun updateUser(user: User): Boolean {
        // In a real app, this would make an API call
        return true
    }
}
