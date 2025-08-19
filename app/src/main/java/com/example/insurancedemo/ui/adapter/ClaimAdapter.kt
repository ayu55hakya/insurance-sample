package com.example.insurancedemo.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.insurancedemo.data.model.Claim
import com.example.insurancedemo.databinding.ItemClaimBinding
import java.text.SimpleDateFormat
import java.util.*

class ClaimAdapter(
    private val onClaimClick: (Claim) -> Unit
) : ListAdapter<Claim, ClaimAdapter.ClaimViewHolder>(ClaimDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ClaimViewHolder {
        val binding = ItemClaimBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ClaimViewHolder(binding, onClaimClick)
    }

    override fun onBindViewHolder(holder: ClaimViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ClaimViewHolder(
        private val binding: ItemClaimBinding,
        private val onClaimClick: (Claim) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        private val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())

        fun bind(claim: Claim) {
            binding.root.setOnClickListener { onClaimClick(claim) }
            
            binding.tvClaimNumber.text = claim.claimNumber
            binding.tvClaimType.text = claim.claimType.displayName
            binding.tvClaimAmount.text = "$${claim.claimAmount.toInt()}"
            binding.tvClaimDate.text = dateFormat.format(claim.claimDate)
            binding.tvClaimDescription.text = claim.description
            
            binding.tvClaimStatus.text = claim.status.displayName
            binding.tvClaimStatus.setBackgroundResource(
                when (claim.status) {
                    com.example.insurancedemo.data.model.ClaimStatus.APPROVED -> android.R.color.holo_green_light
                    com.example.insurancedemo.data.model.ClaimStatus.REJECTED -> android.R.color.holo_red_light
                    com.example.insurancedemo.data.model.ClaimStatus.UNDER_REVIEW -> android.R.color.holo_orange_light
                    com.example.insurancedemo.data.model.ClaimStatus.PENDING -> android.R.color.holo_blue_light
                }
            )
        }
    }

    private class ClaimDiffCallback : DiffUtil.ItemCallback<Claim>() {
        override fun areItemsTheSame(oldItem: Claim, newItem: Claim): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Claim, newItem: Claim): Boolean {
            return oldItem == newItem
        }
    }
}
