package com.example.insurancedemo.data.model

import java.util.Date

data class Policy(
    val id: String,
    val policyNumber: String,
    val policyType: PolicyType,
    val premiumAmount: Double,
    val coverageAmount: Double,
    val startDate: Date,
    val endDate: Date,
    val status: PolicyStatus,
    val description: String = "",
    val customerId: String = ""
)

enum class PolicyType(val displayName: String) {
    AUTO("Auto Insurance"),
    HOME("Home Insurance"),
    LIFE("Life Insurance"),
    HEALTH("Health Insurance"),
    TRAVEL("Travel Insurance")
}

enum class PolicyStatus(val displayName: String, val color: Int) {
    ACTIVE("Active", android.graphics.Color.parseColor("#4CAF50")),
    EXPIRED("Expired", android.graphics.Color.parseColor("#F44336")),
    PENDING("Pending", android.graphics.Color.parseColor("#FF9800"))
}
