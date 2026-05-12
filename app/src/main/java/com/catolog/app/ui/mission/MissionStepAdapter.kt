package com.catolog.ui.mission

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.catolog.app.R
import com.catolog.data.model.MissionStep
import com.catolog.app.databinding.ItemMissionStepBinding

class MissionStepAdapter(
    private val onStepComplete: (Int) -> Unit
) : ListAdapter<MissionStep, MissionStepAdapter.StepViewHolder>(StepDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StepViewHolder {
        val binding = ItemMissionStepBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return StepViewHolder(binding)
    }

    override fun onBindViewHolder(holder: StepViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class StepViewHolder(
        private val binding: ItemMissionStepBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(step: MissionStep) {
            val ctx = binding.root.context

            binding.tvStepNumber.text = (step.index + 1).toString()
            binding.tvStepInstruction.text = step.instruction
            binding.ivPhotoRequired.isVisible = step.photoRequired
            binding.btnCompleteStep.isVisible = !step.isCompleted

            if (step.isCompleted) {
                binding.tvStepNumber.setBackgroundResource(R.drawable.bg_step_complete)
                binding.tvStepNumber.text = "✓"
                binding.tvStepInstruction.setTextColor(ContextCompat.getColor(ctx, R.color.ink_40))
                binding.tvStepInstruction.paintFlags =
                    binding.tvStepInstruction.paintFlags or android.graphics.Paint.STRIKE_THRU_TEXT_FLAG
            } else {
                binding.tvStepNumber.setBackgroundResource(R.drawable.bg_step_number)
                binding.tvStepInstruction.setTextColor(ContextCompat.getColor(ctx, R.color.ink))
                binding.tvStepInstruction.paintFlags =
                    binding.tvStepInstruction.paintFlags and android.graphics.Paint.STRIKE_THRU_TEXT_FLAG.inv()
            }

            binding.btnCompleteStep.setOnClickListener {
                onStepComplete(step.index)
            }
        }
    }

    private class StepDiffCallback : DiffUtil.ItemCallback<MissionStep>() {
        override fun areItemsTheSame(old: MissionStep, new: MissionStep) = old.index == new.index
        override fun areContentsTheSame(old: MissionStep, new: MissionStep) = old == new
    }
}
