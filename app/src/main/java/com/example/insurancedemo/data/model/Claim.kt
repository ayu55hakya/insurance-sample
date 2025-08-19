package com.example.insurancedemo.data.model

import java.util.Date

data class Claim(
    val id: String,
    val claimNumber: String,
    val policyId: String,
    val claimType: ClaimType,
    val claimAmount: Double,
    val claimDate: Date,
    val status: ClaimStatus,
    val description: String = "",
    val documents: List<String> = emptyList(),
    val customerId: String = ""
)

enum class ClaimType(val displayName: String) {
    ACCIDENT("Accident"),
    THEFT("Theft"),
    DAMAGE("Damage"),
    MEDICAL("Medical"),
    OTHER("Other")
}

enum class ClaimStatus(val displayName: String, val color: Int) {
    APPROVED("Approved", android.graphics.Color.parseColor("#4CAF50")),
    REJECTED("Rejected", android.graphics.Color.parseColor("#F44336")),
    UNDER_REVIEW("Under Review", android.graphics.Color.parseColor("#FF9800")),
    PENDING("Pending", android.graphics.Color.parseColor("#2196F3"))
}
