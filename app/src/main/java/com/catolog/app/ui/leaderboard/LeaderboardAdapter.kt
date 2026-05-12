package com.catolog.app.ui.leaderboard

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.catolog.app.R
import com.catolog.app.data.model.LeaderboardEntry
import com.catolog.app.databinding.ItemLeaderboardBinding

class LeaderboardAdapter : ListAdapter<LeaderboardEntry, LeaderboardAdapter.ViewHolder>(DIFF) {

    inner class ViewHolder(private val binding: ItemLeaderboardBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(entry: LeaderboardEntry) {
            binding.tvRank.text     = "#${entry.rank}"
            binding.tvUsername.text = entry.user.username
            binding.tvPoints.text   = "${entry.monthlyPoints} xal"
            binding.tvMissions.text = "${entry.missionsCompleted} missiya"

            Glide.with(binding.root)
                .load(entry.user.profilePhotoUrl)
                .placeholder(R.drawable.ic_profile)
                .circleCrop()
                .into(binding.ivAvatar)

            val (bgRes, rankColor) = when (entry.rank) {
                1 -> Pair(R.color.gold_bg, R.color.gold)
                2 -> Pair(R.color.ink_10, R.color.ink_60)
                3 -> Pair(R.color.orange_bg, R.color.orange_dk)
                else -> Pair(android.R.color.transparent, R.color.ink_60)
            }
            binding.root.setCardBackgroundColor(
                ContextCompat.getColor(binding.root.context, bgRes)
            )
            binding.tvRank.setTextColor(
                ContextCompat.getColor(binding.root.context, rankColor)
            )

            if (entry.rank <= 3) {
                binding.tvMedal.text = when (entry.rank) { 1 -> "🥇"; 2 -> "🥈"; else -> "🥉" }
                binding.tvMedal.visibility = android.view.View.VISIBLE
            } else {
                binding.tvMedal.visibility = android.view.View.GONE
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder =
        ViewHolder(ItemLeaderboardBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) =
        holder.bind(getItem(position))

    companion object {
        private val DIFF = object : DiffUtil.ItemCallback<LeaderboardEntry>() {
            override fun areItemsTheSame(a: LeaderboardEntry, b: LeaderboardEntry) = a.user.id == b.user.id
            override fun areContentsTheSame(a: LeaderboardEntry, b: LeaderboardEntry) = a == b
        }
    }
}
