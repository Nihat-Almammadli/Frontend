package com.catolog.app.ui.mission

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.core.content.res.ResourcesCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.catolog.app.R
import com.catolog.data.model.*
import com.catolog.app.databinding.ItemMissionCardBinding

class MissionAdapter(
    private val onMissionClick: (Mission) -> Unit
) : ListAdapter<Mission, MissionAdapter.MissionViewHolder>(MissionDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MissionViewHolder {
        val binding = ItemMissionCardBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return MissionViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MissionViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class MissionViewHolder(
        private val binding: ItemMissionCardBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(mission: Mission) {
            val ctx = binding.root.context
            binding.tvEmoji.text = mission.emoji
            binding.tvMissionName.text = mission.title
            binding.tvLocation.text = "📍 ${mission.locationName} · ${mission.distanceKm}km"

            // Style card based on status
            when (mission.status) {
                MissionStatus.ACTIVE -> {
                    binding.root.setCardBackgroundColor(ContextCompat.getColor(ctx, R.color.orange_bg))
                    binding.root.strokeColor = ContextCompat.getColor(ctx, R.color.orange)
                }
                MissionStatus.LOCKED -> {
                    binding.root.alpha = 0.5f
                }
                MissionStatus.COMPLETED -> {
                    binding.root.setCardBackgroundColor(ContextCompat.getColor(ctx, R.color.green_bg))
                }
                else -> {
                    binding.root.alpha = 1f
                    binding.root.setCardBackgroundColor(ContextCompat.getColor(ctx, R.color.white))
                    binding.root.strokeColor = ContextCompat.getColor(ctx, R.color.ink_10)
                }
            }

            // Build chips
            binding.chipsContainer.removeAllViews()
            addChip(ctx, "${mission.points} xal", ChipType.ORANGE)
            addChip(ctx, mission.difficulty.toLabel(), mission.difficulty.toChipType())
            if (mission.status == MissionStatus.ACTIVE) addChip(ctx, "● Aktiv", ChipType.GREEN)
            if (mission.catCount > 0) addChip(ctx, "🐱 ${mission.catCount}", ChipType.MUTED)

            binding.root.setOnClickListener {
                if (mission.status != MissionStatus.LOCKED) onMissionClick(mission)
            }
        }

        private fun addChip(ctx: Context, text: String, type: ChipType) {
            val tv = TextView(ctx).apply {
                this.text = text
                textSize = 10f

                // Şrifti bu şəkildə təyin et:
                val myFont = ResourcesCompat.getFont(ctx, R.font.plus_jakarta_sans) // R.font.fayl_adi
                this.typeface = myFont

                setTextColor(ContextCompat.getColor(ctx, type.textColor))
                setBackgroundResource(type.bgDrawable)
                setPadding(dpToPx(ctx, 9), dpToPx(ctx, 3), dpToPx(ctx, 9), dpToPx(ctx, 3))
            }
            binding.chipsContainer.addView(tv)
        }

        private fun dpToPx(ctx: Context, dp: Int) =
            (dp * ctx.resources.displayMetrics.density).toInt()
    }

    private class MissionDiffCallback : DiffUtil.ItemCallback<Mission>() {
        override fun areItemsTheSame(old: Mission, new: Mission) = old.id == new.id
        override fun areContentsTheSame(old: Mission, new: Mission) = old == new
    }
}

enum class ChipType(val textColor: Int, val bgDrawable: Int) {
    ORANGE(R.color.orange_dk, R.drawable.chip_orange),
    GREEN(R.color.green, R.drawable.chip_green),
    AMBER(R.color.amber, R.drawable.chip_amber),
    MUTED(R.color.ink_60, R.drawable.chip_muted)
}

fun MissionDifficulty.toLabel() = when (this) {
    MissionDifficulty.EASY -> "Asan"
    MissionDifficulty.MEDIUM -> "Orta"
    MissionDifficulty.HARD -> "Çətin"
}

fun MissionDifficulty.toChipType() = when (this) {
    MissionDifficulty.EASY -> ChipType.GREEN
    MissionDifficulty.MEDIUM -> ChipType.AMBER
    MissionDifficulty.HARD -> ChipType.ORANGE
}
