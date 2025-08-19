package com.example.insurancedemo.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.insurancedemo.data.model.Policy
import com.example.insurancedemo.databinding.ItemPolicyBinding
import java.text.SimpleDateFormat
import java.util.*

class PolicyAdapter(
    private val onPolicyClick: (Policy) -> Unit
) : ListAdapter<Policy, PolicyAdapter.PolicyViewHolder>(PolicyDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PolicyViewHolder {
        val binding = ItemPolicyBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PolicyViewHolder(binding, onPolicyClick)
    }

    override fun onBindViewHolder(holder: PolicyViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class PolicyViewHolder(
        private val binding: ItemPolicyBinding,
        private val onPolicyClick: (Policy) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        private val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())

        fun bind(policy: Policy) {
            binding.root.setOnClickListener { onPolicyClick(policy) }
            
            binding.tvPolicyNumber.text = policy.policyNumber
            binding.tvPolicyType.text = policy.policyType.displayName
            binding.tvPremiumAmount.text = "$${policy.premiumAmount.toInt()}/year"
            binding.tvCoverageAmount.text = "$${policy.coverageAmount.toInt()}"
            
            binding.tvStatus.text = policy.status.displayName
            binding.tvStatus.setBackgroundResource(
                when (policy.status) {
                    com.example.insurancedemo.data.model.PolicyStatus.ACTIVE -> android.R.color.holo_green_light
                    com.example.insurancedemo.data.model.PolicyStatus.EXPIRED -> android.R.color.holo_red_light
                    com.example.insurancedemo.data.model.PolicyStatus.PENDING -> android.R.color.holo_orange_light
                }
            )
        }
    }

    private class PolicyDiffCallback : DiffUtil.ItemCallback<Policy>() {
        override fun areItemsTheSame(oldItem: Policy, newItem: Policy): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Policy, newItem: Policy): Boolean {
            return oldItem == newItem
        }
    }
}
