package com.catolog.app.ui.mission

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.catolog.app.R
import com.catolog.app.databinding.FragmentMissionDetailBinding
import com.catolog.data.model.Mission
import com.catolog.data.model.MissionCategory
import com.catolog.data.model.MissionStatus
import com.catolog.app.ui.mission.MissionDetailViewModel
import com.catolog.ui.mission.MissionStepAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MissionDetailFragment : Fragment() {

    private var _binding: FragmentMissionDetailBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MissionDetailViewModel by viewModels()
    private val args: MissionDetailFragmentArgs by navArgs()
    private lateinit var stepsAdapter: MissionStepAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMissionDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupToolbar()
        setupStepsRecyclerView()
        setupClickListeners()
        observeViewModel()
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            findNavController().navigateUp()
        }
    }

    private fun setupStepsRecyclerView() {
        stepsAdapter = MissionStepAdapter { stepIndex ->
            viewModel.completeStep(stepIndex)
        }
        binding.rvSteps.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = stepsAdapter
            isNestedScrollingEnabled = false
        }
    }

    private fun setupClickListeners() {
        binding.btnStartMission.setOnClickListener {
            viewModel.mission.value?.let { mission ->
                if (mission.status != MissionStatus.ACTIVE) {
                    // Start via parent ViewModel — use shared ViewModel or navigate back
                }
                binding.timerCard.isVisible = true
                viewModel.startTimer()
                binding.btnStartMission.text = "Davam edir..."
                binding.btnStartMission.isEnabled = false
            }
        }

        binding.btnToggleTimer.setOnClickListener {
            if (viewModel.timerRunning.value) {
                viewModel.pauseTimer()
                binding.btnToggleTimer.setImageResource(R.drawable.ic_play)
            } else {
                viewModel.startTimer()
                binding.btnToggleTimer.setImageResource(R.drawable.ic_pause)
            }
        }

        binding.btnSubmitPhoto.setOnClickListener {
            val action = MissionDetailFragmentDirections
                .actionMissionDetailToAiCamera(args.missionId)
            findNavController().navigate(action)
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {

                launch {
                    viewModel.mission.collect { mission ->
                        mission?.let { bindMission(it) }
                    }
                }

                launch {
                    viewModel.timerDisplay.collect { display ->
                        binding.tvTimer.text = display
                    }
                }

                launch {
                    viewModel.timerProgress.collect { progress ->
                        binding.timerProgress.setProgressCompat(
                            (progress * 100).toInt(), true
                        )
                    }
                }

                launch {
                    viewModel.timerExpired.collect { expired ->
                        if (expired) {
                            binding.tvTimer.text = "00:00"
                            binding.tvTimer.setTextColor(
                                requireContext().getColor(R.color.red)
                            )
                            binding.btnToggleTimer.isEnabled = false
                        }
                    }
                }
            }
        }
    }

    private fun bindMission(mission: Mission) {
        binding.tvTitle.text = mission.title
        binding.tvLocationMeta.text = "📍 ${mission.locationName} · ${mission.distanceKm}km"
        binding.tvPoints.text = mission.points.toString()
        binding.tvDescription.text = mission.description
        binding.tvCategory.text = mission.category.toLabel()

        binding.timerCard.isVisible = mission.status == MissionStatus.ACTIVE
        if (mission.status == MissionStatus.ACTIVE) {
            binding.btnStartMission.text = "Davam edir..."
            binding.btnStartMission.isEnabled = false
            if (!viewModel.timerRunning.value) viewModel.startTimer()
        }

        stepsAdapter.submitList(mission.steps)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

fun MissionCategory.toLabel() = when (this) {
    MissionCategory.FEEDING -> "🍽 Qidalandırma"
    MissionCategory.HEALTH -> "💊 Sağlamlıq"
    MissionCategory.COLONY -> "🏘 Koloniya"
    MissionCategory.EMERGENCY -> "🚨 Fövqəladə"
}
